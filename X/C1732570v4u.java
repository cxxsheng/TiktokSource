package X;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.im.core.model.Message;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SharePhotosContent;
import java.util.HashMap;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v4u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1732570v4u {
    @JvmStatic
    public static final void LIZIZ(ShareAwemeContent shareAwemeContent) {
        if (shareAwemeContent == null) {
            return;
        }
        String user = shareAwemeContent.getUser();
        String secUid = shareAwemeContent.getSecUid();
        if (!TextUtils.isEmpty(shareAwemeContent.getProfileUid())) {
            user = shareAwemeContent.getProfileUid();
            secUid = shareAwemeContent.getProfileSecUid();
        }
        if (!TextUtils.isEmpty(user)) {
            new C1854550yFe();
            C1854550yFe.LJIJ(user, shareAwemeContent.getItemId(), "others");
            new C1854550yFe().LJIILIIL(user, "chat", "click_head");
            C1748700vUv.LIZ.LIZIZ(null, user, secUid);
        }
    }

    @JvmStatic
    public static final Bundle LIZ(Message currentMessage, ShareAwemeContent shareAwemeContent) {
        String str;
        List<String> urlList;
        Intrinsics.checkNotNullParameter(currentMessage, "currentMessage");
        Bundle bundle = null;
        if (shareAwemeContent == null) {
            return null;
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        InterfaceC1849290y7A shopping = platformAbility.getShopping();
        String ecomShareTrackParams = shareAwemeContent.getEcomShareTrackParams();
        platformAbility.getShopping().LJIJJ();
        String strLJJIIJ = shopping.LJJIIJ(currentMessage.getConversationType(), ecomShareTrackParams, UGCMonitor.TYPE_VIDEO, null, Long.valueOf(currentMessage.getSender()));
        if (strLJJIIJ != null && strLJJIIJ.length() > 0) {
            bundle = new Bundle();
            platformAbility.getShopping().LJJ();
            bundle.putString("ecom_share_track_params", strLJJIIJ);
        }
        if (!TextUtils.isEmpty(shareAwemeContent.getProfileUid())) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putString("profile_uid", shareAwemeContent.getProfileUid());
            bundle.putString("profile_sec_uid", shareAwemeContent.getProfileSecUid());
        }
        if (shareAwemeContent instanceof SharePhotosContent) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            UrlModel coverUrlV2 = ((SharePhotosContent) shareAwemeContent).getCoverUrlV2();
            if (coverUrlV2 != null && (urlList = coverUrlV2.getUrlList()) != null && urlList.size() > 0) {
                bundle.putSerializable("cover_model_url", coverUrlV2);
            }
        }
        ShareAwemeContent.PoiTrackParams poiTrackParams = shareAwemeContent.getPoiTrackParams();
        if (poiTrackParams != null && (str = poiTrackParams.lifeShareExt) != null && StringUtilKt.isNotNullOrEmpty(str)) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            C16DW c16dw = new C16DW();
            HashMap trackerData = MapsKt__MapsKt.hashMapOf(TuplesKt.to("life_share_ext", str));
            Intrinsics.checkNotNullParameter(trackerData, "trackerData");
            c16dw.LJJLIIIJ = trackerData;
            bundle.putSerializable("poi_feed_param", c16dw.LIZIZ());
        }
        return bundle;
    }

    @JvmStatic
    public static final void LIZJ(View view, String str, Message message, SessionInfo sessionInfo, AbstractC1714740uc9 abstractC1714740uc9, AdapterController<Message> adapterController, Bundle bundle, InterfaceC1732470v4k interfaceC1732470v4k) {
        List<Message> listEmptyList;
        Intrinsics.checkNotNullParameter(view, "view");
        if (!TextUtils.isEmpty(str) && message != null) {
            C1732450v4i c1732450v4i = new C1732450v4i();
            c1732450v4i.LIZJ = interfaceC1732470v4k;
            if (adapterController == null || (listEmptyList = adapterController.LJIILLIIL(AdapterController.TypeEnum.IN_MEMORY)) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            C1732430v4g.LJFF(view, message, str, true, abstractC1714740uc9, sessionInfo, listEmptyList, bundle, false, false, c1732450v4i);
            return;
        }
        if (interfaceC1732470v4k != null) {
            interfaceC1732470v4k.onFailed("null_error");
        }
    }
}
