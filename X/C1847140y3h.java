package X;

import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.share.ShareTipsCallBack;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.LongPressRealShareCompleteEvent;
import com.ss.android.ugc.aweme.im.service.model.ShareCompleteEvent;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;

/* renamed from: X.0y3h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1847140y3h extends C580370Mim<C579520MhP<BaseContent>> {
    public static final C1847140y3h LIZ = new C1847140y3h();

    @Override // X.C580370Mim
    public final void LIZIZ(C579520MhP<BaseContent> input, C1847130y3g shareContext) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        final SharePackage sharePackage = shareContext.LIZJ;
        String string = sharePackage.getExtras().getString("enter_method");
        final List<IMContact> list = shareContext.LJ;
        if (((ArrayList) C1748520vUd.LJFF((IMContact[]) list.toArray(new IMContact[0]))).size() > 1) {
            z = true;
        } else {
            z = false;
        }
        if (!TextUtils.equals(string, "publish_share")) {
            IMContact iMContact = null;
            if (sharePackage.getExtras().getBoolean("hideBottomTips", false)) {
                String string2 = sharePackage.getExtras().getString("aid");
                if (!list.isEmpty()) {
                    iMContact = list.get(0);
                }
                EventBus.getDefault().post(new LongPressRealShareCompleteEvent(list, iMContact, z, sharePackage.getItemType(), sharePackage.getExtras().getString("enter_from"), string, string2, null));
                return;
            }
            for (IImShareCallback iImShareCallback : shareContext.LJFF) {
                if (iImShareCallback instanceof ShareTipsCallBack) {
                    ((ShareTipsCallBack) iImShareCallback).onSendAfter(sharePackage, list);
                }
            }
            if (!TextUtils.equals(sharePackage.getExtras().getString("click_from"), "create_group") && !TextUtils.equals(sharePackage.getExtras().getString("is_with_create_group"), ProfileManager.VERSION)) {
                z2 = false;
            } else {
                z2 = true;
            }
            boolean z3 = sharePackage.getExtras().getBoolean("show_success_toast", false);
            sharePackage.getExtras().getBoolean("dismiss_im_share_toast_in_publish", false);
            String string3 = sharePackage.getExtras().getString("enter_from");
            String string4 = sharePackage.getExtras().getString("postscript_type");
            if (z3) {
                return;
            }
            String string5 = sharePackage.getExtras().getString("aid");
            if (!list.isEmpty()) {
                iMContact = list.get(0);
            }
            ShareCompleteEvent shareCompleteEvent = new ShareCompleteEvent(list, iMContact, z, sharePackage.getItemType(), string3, string, string5, z2, new InterfaceC20859116d8() { // from class: X.0e6a
                @Override // X.InterfaceC20859116d8
                public final void onClick() {
                    Object next;
                    String uid;
                    String string6;
                    SharePackage sharePackage2 = sharePackage;
                    List<IMContact> contactList = list;
                    Intrinsics.checkNotNullParameter(sharePackage2, "sharePackage");
                    Intrinsics.checkNotNullParameter(contactList, "contactList");
                    if (!contactList.isEmpty() && contactList.size() <= 1) {
                        Iterator<T> it = contactList.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (next instanceof IMUser) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        IMContact iMContact2 = (IMContact) next;
                        if (iMContact2 != null) {
                            uid = ((IMUser) iMContact2).getUid();
                        } else {
                            uid = null;
                        }
                        Map mutableMap = MapsKt__MapsKt.toMutableMap(C1848800y6N.LJI(sharePackage2, contactList, null));
                        Bundle extras = sharePackage2.getExtras();
                        if (extras != null && (string6 = extras.getString("vs_scene_source", null)) != null) {
                            mutableMap.put("vs_scene_source", string6);
                        }
                        mutableMap.put("vs_click_type", "to_chat");
                        if (uid == null) {
                            uid = GeckoXAdapter.INVALID_BUCKET_ID;
                        }
                        mutableMap.put("to_user_id", uid);
                        C1866710yZG.LJFF("vs_video_share_success_toast_click", mutableMap);
                    }
                }
            });
            shareCompleteEvent.canShowWhenCommentPanelShow = sharePackage.getExtras().getBoolean("show_share_tip_when_comment_show", false);
            shareCompleteEvent.enterMethod = string;
            shareCompleteEvent.postscriptType = string4;
            shareCompleteEvent.isFromSearchMore = sharePackage.getExtras().getBoolean("is_from_search_more");
            shareCompleteEvent.sharePackage = sharePackage;
            EventBus.getDefault().post(shareCompleteEvent);
        }
    }
}
