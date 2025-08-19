package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.bd.im.model.share.ShareFunctionKey;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feedliveshare.api.service.FlsExpService;
import com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedLiveShareService;
import com.ss.android.ugc.aweme.feedliveshare.impl.FeedLiveShareServiceImpl;
import com.ss.android.ugc.aweme.feedliveshare.impl.FlsExpServiceImpl;
import com.ss.android.ugc.aweme.share.ShareActionImpl;
import com.ss.android.ugc.aweme.sharePlatformApi.SceneType;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eIH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1087380eIH extends AbstractC1089880eMJ {
    public static final List<? extends InterfaceC1082590eAY> LJII = CollectionsKt__CollectionsKt.listOf((Object[]) new SceneType[]{SceneType.friendVisible, SceneType.forward, SceneType.longVideo, SceneType.privacyAwemeOrAuthor, SceneType.xiGua, SceneType.timerAweme, SceneType.others});

    @Override // X.AbstractC1089880eMJ
    public final Integer LJFF() {
        return Integer.valueOf(R.drawable.__res_0x7f082ed2);
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJII() {
        return ShareFunctionKey.PLAY_REMOTE.getFunctionKey();
    }

    @Override // X.AbstractC1089880eMJ
    public final Integer LJIIJ() {
        return Integer.valueOf(R.drawable.__res_0x7f082ed4);
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJI() {
        String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f1149e0);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LJIIJJI() {
        C1088100eJR c1088100eJR = this.LIZ;
        SharePackage sharePackage = c1088100eJR.LIZ;
        Context context = c1088100eJR.LIZIZ;
        if (sharePackage != null && context != null) {
            C1088740eKT c1088740eKTLJIIJ = ShareActionImpl.LJJJLIIL().LJIIJ(this.LIZ.LIZ(), LJIILJJIL(sharePackage));
            if (c1088740eKTLJIIJ != null) {
                c1088740eKTLJIIJ.execute(context, sharePackage);
                return true;
            }
            return true;
        }
        C559630LqQ.LJFF("PlayRemoteFunction context or sharePackage is null", false, false, false, 14);
        return false;
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LIZ() {
        FlsExpService flsExpServiceLJIIJ;
        Activity activity;
        String strLJIILJJIL = LJIILJJIL(this.LIZ.LIZ);
        Aweme awemeLIZ = this.LIZ.LIZ();
        if (!C1085300eEv.LIZ(LJII, this.LIZ.LIZIZ()) || (flsExpServiceLJIIJ = FlsExpServiceImpl.LJIIJ()) == null || !flsExpServiceLJIIJ.LIZLLL(awemeLIZ)) {
            return false;
        }
        IFeedLiveShareService iFeedLiveShareServiceLJIIL = FeedLiveShareServiceImpl.LJIIL();
        Context context = this.LIZ.LIZIZ;
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        if (iFeedLiveShareServiceLJIIL.LJII().LLLIILIL(activity)) {
            return false;
        }
        if (!ABManager.getInstance().getBooleanValue(true, "forward_post_play_support_feed_share", 31744, true) && C1093580eSH.LIZIZ.LIZIZ().LJIIIIZZ(awemeLIZ, strLJIILJJIL)) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC1089880eMJ
    public final void LJIILIIL() {
        String string;
        String str;
        Bundle extras;
        String curUserId = AccountService.LIZLLL().userService().getCurUserId();
        this.LIZ.LIZ().getAid();
        String strLJIILJJIL = LJIILJJIL(this.LIZ.LIZ);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", strLJIILJJIL);
        eventMapBuilderNewBuilder.appendParam("function_type", "co_play_watch");
        eventMapBuilderNewBuilder.appendParam("anchor_id", curUserId);
        SharePackage sharePackage = this.LIZ.LIZ;
        if (sharePackage != null && (extras = sharePackage.getExtras()) != null) {
            string = extras.getString("enter_method", "");
        } else {
            string = null;
        }
        if (Intrinsics.areEqual(string, "long_press")) {
            str = "trans_layer";
        } else {
            str = "share_panel";
        }
        eventMapBuilderNewBuilder.appendParam("event_page", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_co_play_icon_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.function.PlayRemoteFunction", "com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.function.PlayRemoteFunction", "onFunctionShow", "()V", "0");
    }

    public static String LJIILJJIL(SharePackage sharePackage) {
        Bundle extras;
        String string;
        String str = "";
        if (sharePackage != null && (extras = sharePackage.getExtras()) != null && (string = extras.getString(ExtraKey.enterFrom.getValue(), "")) != null) {
            str = string;
        }
        if (TextUtils.equals(str, "chat")) {
            return "chat_video";
        }
        return str;
    }
}
