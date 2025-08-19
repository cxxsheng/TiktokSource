package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.share.ShareDependService;
import com.ss.android.ugc.aweme.share.ShareDependServiceImpl;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15tW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20705915tW implements SheetAction, InterfaceC20732315xm<Object> {
    public static final String c = ChannelKey.enterpriseTop.getValue();
    public final Aweme a;
    public SharePackage b;

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean badge() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean dismissForDisableAction() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String labelText() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String key() {
        return c;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int thinIconId() {
        return iconId();
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int labelId() {
        if (this.a.isTop()) {
            return R.string.__res_0x7f116344;
        }
        return R.string.__res_0x7f118cee;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean enable() {
        if (!C1083510eC2.LIZ || !C815490Vs8.LIZIZ() || !PrivacyPermissionService.LIZIZ.LIZ(this.a) || this.a.isTop()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int iconId() {
        if (!this.a.isTop()) {
            if (C1083510eC2.LIZ) {
                return R.drawable.__res_0x7f08593e;
            }
            return R.drawable.__res_0x7f083379;
        }
        if (C1083510eC2.LIZ) {
            return R.drawable.__res_0x7f08593f;
        }
        return R.drawable.__res_0x7f08337b;
    }

    @Override // X.InterfaceC20732315xm
    public final void LIZ() {
        int i;
        String uid;
        String string;
        String str;
        Bundle extras;
        Bundle extras2;
        Aweme aweme = this.a;
        aweme.setIsTop(!aweme.isTop() ? 1 : 0);
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        if (this.a.isTop()) {
            i = R.string.__res_0x7f118cf8;
        } else {
            i = R.string.__res_0x7f118cf1;
        }
        DmtToast.makePositiveToast(applicationContext, applicationContext.getString(i)).show();
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("group_id", this.a.getAid());
        User author = this.a.getAuthor();
        Object objValueOf = null;
        if (author != null) {
            uid = author.getUid();
        } else {
            uid = null;
        }
        eventMapBuilder.appendParam("author_id", uid);
        eventMapBuilder.appendParam("enter_from", "personal_homepage");
        SharePackage sharePackage = this.b;
        if (sharePackage != null && (extras2 = sharePackage.getExtras()) != null) {
            string = extras2.getString("enter_method");
        } else {
            string = null;
        }
        eventMapBuilder.appendParam("enter_method", string);
        if (this.a.isTop()) {
            str = "top";
        } else {
            str = "top_cancel";
        }
        eventMapBuilder.appendParam("final_status", str);
        SharePackage sharePackage2 = this.b;
        if (sharePackage2 != null && (extras = sharePackage2.getExtras()) != null) {
            objValueOf = Integer.valueOf(extras.getInt("is_meteormode", 0));
        }
        eventMapBuilder.appendParam("is_meteormode", objValueOf);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_video_top", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.refactor.douyin.share.improve.action.EnterpriseTopAction", "com.ss.android.ugc.aweme.refactor.douyin.share.improve.action.EnterpriseTopAction", "onComplete", "(Ljava/lang/String;Ljava/lang/Object;)V", "0");
        EventBusWrapper.post(new Object() { // from class: X.10S8
        });
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void setLabel(TextView textView) {
        C0M60.LIZ(this, textView);
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void onFirstVisibleToUser(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void onIconViewAttachedToWindow(ImageView iconView) {
        Intrinsics.checkNotNullParameter(iconView, "iconView");
    }

    public C20705915tW(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.a = aweme;
    }

    @Override // X.InterfaceC20732315xm
    public final void onError(Exception exc) {
        String uid;
        String str;
        Bundle extras;
        C819590Vyk.LJFF(AppContextManager.INSTANCE.getApplicationContext(), exc, R.string.network_unavailable);
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("group_id", this.a.getAid());
        User author = this.a.getAuthor();
        Integer numValueOf = null;
        if (author != null) {
            uid = author.getUid();
        } else {
            uid = null;
        }
        eventMapBuilder.appendParam("author_id", uid);
        eventMapBuilder.appendParam("enter_from", "personal_homepage");
        if (this.a.isTop()) {
            str = "top";
        } else {
            str = "top_cancel";
        }
        eventMapBuilder.appendParam("final_status", str);
        SharePackage sharePackage = this.b;
        if (sharePackage != null && (extras = sharePackage.getExtras()) != null) {
            numValueOf = Integer.valueOf(extras.getInt("is_meteormode", 0));
        }
        eventMapBuilder.appendParam("is_meteormode", numValueOf);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_video_top", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.refactor.douyin.share.improve.action.EnterpriseTopAction", "com.ss.android.ugc.aweme.refactor.douyin.share.improve.action.EnterpriseTopAction", "onError", "(Ljava/lang/Exception;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void execute(Context context, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        this.b = sharePackage;
        if (C815490Vs8.LIZIZ() && PrivacyPermissionService.LIZIZ.LIZ(this.a) && !this.a.isTop()) {
            Activity validTopActivity = ActivityStack.getValidTopActivity();
            if (validTopActivity != null) {
                DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                String string = context.getString(R.string.__res_0x7f11685f);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                duxToastV2.LJFF(validTopActivity, new DuxToastContent.DuxToastTextContent(string), null, new DuxToastCenterLocation(0, 0), 3000, true, false, false);
                return;
            }
            return;
        }
        ShareDependService shareDependServiceLJJLIIIJ = ShareDependServiceImpl.LJJLIIIJ();
        String aid = this.a.getAid();
        if (aid == null) {
            aid = "";
        }
        shareDependServiceLJJLIIIJ.LJJJJI(this, aid, true ^ this.a.isTop());
    }
}
