package X;

import android.app.Activity;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.android.livehostapi.business.depend.share.ShareSubScene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveAdapterChannelModel;
import com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveSharePackage;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.channel.ShareToDailyChannel;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15oX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20675015oX {
    public static final List<InterfaceC20675415ob> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC20675415ob[]{new InterfaceC20675415ob() { // from class: X.15oP
        @Override // X.InterfaceC20675415ob
        public final void LIZJ(C1087030eHi builder, C20675315oa commonModel, Activity activity, C14NT callback) {
            Intrinsics.checkNotNullParameter(builder, "builder");
            Intrinsics.checkNotNullParameter(commonModel, "commonModel");
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(callback, "callback");
        }

        @Override // X.InterfaceC20675415ob
        public final boolean LIZIZ(AbstractC1082920eB5 commonModel, Activity activity) {
            Intrinsics.checkNotNullParameter(commonModel, "commonModel");
            Intrinsics.checkNotNullParameter(activity, "activity");
            SharePackage sharePackageLIZIZ = commonModel.LIZIZ();
            Intrinsics.checkNotNull(sharePackageLIZIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveSharePackage");
            if (((LiveSharePackage) sharePackageLIZIZ).a.getShareSubScene() == ShareSubScene.LiveMatchMoment) {
                return true;
            }
            return false;
        }

        @Override // X.InterfaceC20675415ob
        public final void LIZ(C1087030eHi builder, C20675215oZ commonModel, Activity activity, C14NT callback) {
            Intrinsics.checkNotNullParameter(builder, "builder");
            Intrinsics.checkNotNullParameter(commonModel, "commonModel");
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(callback, "callback");
            C20673915oM.LIZLLL(builder, commonModel, callback);
            C20673915oM.LJFF(builder, commonModel, callback);
            C20673915oM.LJIILIIL(builder, commonModel, callback);
            C20673915oM.LJIIL(builder, commonModel, callback);
            C20673915oM.LJII(builder, commonModel, callback);
            C20673915oM.LJIIIZ(builder, commonModel, callback);
            C20673915oM.LJIILJJIL(builder, commonModel, callback);
            ShareChannelModel shareChannelModelLIZ = C1093430eS2.LIZ(commonModel, ChannelKey.download.getValue());
            if ((shareChannelModelLIZ instanceof ShareChannelModel) && shareChannelModelLIZ != null && shareChannelModelLIZ.LJI()) {
                builder.LIZJ(-1, shareChannelModelLIZ);
            }
            C20673915oM.LJI(builder, commonModel, callback, false);
        }
    }, new InterfaceC20675415ob() { // from class: X.15oT
        @Override // X.InterfaceC20675415ob
        public final void LIZJ(C1087030eHi builder, C20675315oa commonModel, Activity activity, C14NT callback) {
            Intrinsics.checkNotNullParameter(builder, "builder");
            Intrinsics.checkNotNullParameter(commonModel, "commonModel");
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(callback, "callback");
        }

        @Override // X.InterfaceC20675415ob
        public final boolean LIZIZ(AbstractC1082920eB5 commonModel, Activity activity) {
            Intrinsics.checkNotNullParameter(commonModel, "commonModel");
            Intrinsics.checkNotNullParameter(activity, "activity");
            SharePackage sharePackageLIZIZ = commonModel.LIZIZ();
            Intrinsics.checkNotNull(sharePackageLIZIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveSharePackage");
            ShareParams shareParams = ((LiveSharePackage) sharePackageLIZIZ).a;
            if (shareParams.getShareSubScene() != ShareSubScene.LiveQuickRecord && shareParams.getShareSubScene() != ShareSubScene.LiveQuickShot) {
                return false;
            }
            return true;
        }

        @Override // X.InterfaceC20675415ob
        public final void LIZ(C1087030eHi builder, C20675215oZ commonModel, Activity activity, C14NT callback) {
            Intrinsics.checkNotNullParameter(builder, "builder");
            Intrinsics.checkNotNullParameter(commonModel, "commonModel");
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(callback, "callback");
            C20673915oM.LIZLLL(builder, commonModel, callback);
            C20673915oM.LJFF(builder, commonModel, callback);
            C20673915oM.LJIILIIL(builder, commonModel, callback);
            C20673915oM.LJIIL(builder, commonModel, callback);
            C20673915oM.LJII(builder, commonModel, callback);
            C20673915oM.LJIIIZ(builder, commonModel, callback);
            C20673915oM.LJIILJJIL(builder, commonModel, callback);
        }
    }, new InterfaceC20675415ob() { // from class: X.15oS
        @Override // X.InterfaceC20675415ob
        public final void LIZJ(C1087030eHi builder, C20675315oa commonModel, Activity activity, C14NT callback) {
            Intrinsics.checkNotNullParameter(builder, "builder");
            Intrinsics.checkNotNullParameter(commonModel, "commonModel");
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(callback, "callback");
        }

        @Override // X.InterfaceC20675415ob
        public final boolean LIZIZ(AbstractC1082920eB5 commonModel, Activity activity) {
            Intrinsics.checkNotNullParameter(commonModel, "commonModel");
            Intrinsics.checkNotNullParameter(activity, "activity");
            if ((commonModel.LJI() != 35 && commonModel.LJI() != 49) || commonModel.LIZIZ().getExtras().getBoolean(ExtraKey.isLandscapeFirst.getValue(), false)) {
                return false;
            }
            return true;
        }

        @Override // X.InterfaceC20675415ob
        public final void LIZ(C1087030eHi builder, C20675215oZ commonModel, Activity activity, C14NT callback) {
            Intrinsics.checkNotNullParameter(builder, "builder");
            Intrinsics.checkNotNullParameter(commonModel, "commonModel");
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(callback, "callback");
            C20673915oM.LJFF(builder, commonModel, callback);
            C20673915oM.LJIILIIL(builder, commonModel, callback);
            C20673915oM.LJIIL(builder, commonModel, callback);
            C20673915oM.LJII(builder, commonModel, callback);
            C20673915oM.LJIIIZ(builder, commonModel, callback);
            C20673915oM.LJIILJJIL(builder, commonModel, callback);
            C20673915oM.LJI(builder, commonModel, callback, false);
            C20673915oM.LJIIIIZZ(builder, commonModel, callback);
            C20673915oM.LJ(builder, commonModel, activity, callback);
        }
    }, new InterfaceC20675415ob() { // from class: X.15oR
        @Override // X.InterfaceC20675415ob
        public final void LIZJ(C1087030eHi builder, C20675315oa commonModel, Activity activity, C14NT callback) {
            Intrinsics.checkNotNullParameter(builder, "builder");
            Intrinsics.checkNotNullParameter(commonModel, "commonModel");
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(callback, "callback");
        }

        @Override // X.InterfaceC20675415ob
        public final boolean LIZIZ(AbstractC1082920eB5 commonModel, Activity activity) {
            Intrinsics.checkNotNullParameter(commonModel, "commonModel");
            Intrinsics.checkNotNullParameter(activity, "activity");
            if ((commonModel.LJI() != 35 && commonModel.LJI() != 49) || !commonModel.LIZIZ().getExtras().getBoolean(ExtraKey.isLandscapeFirst.getValue(), false)) {
                return false;
            }
            return true;
        }

        @Override // X.InterfaceC20675415ob
        public final void LIZ(C1087030eHi builder, C20675215oZ commonModel, Activity activity, C14NT callback) {
            Intrinsics.checkNotNullParameter(builder, "builder");
            Intrinsics.checkNotNullParameter(commonModel, "commonModel");
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(callback, "callback");
            C20673915oM.LJFF(builder, commonModel, callback);
            C20673915oM.LJIILIIL(builder, commonModel, callback);
            C20673915oM.LJIIL(builder, commonModel, callback);
            C20673915oM.LJII(builder, commonModel, callback);
            C20673915oM.LJIIIZ(builder, commonModel, callback);
            C20673915oM.LJIILJJIL(builder, commonModel, callback);
            C20673915oM.LJIIIIZZ(builder, commonModel, callback);
            C20673915oM.LJI(builder, commonModel, callback, false);
            C20673915oM.LJ(builder, commonModel, activity, callback);
        }
    }, new InterfaceC20675415ob() { // from class: X.15oV
        @Override // X.InterfaceC20675415ob
        public final boolean LIZIZ(AbstractC1082920eB5 commonModel, Activity activity) {
            Intrinsics.checkNotNullParameter(commonModel, "commonModel");
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (commonModel.LJI() == 31) {
                return true;
            }
            return false;
        }

        @Override // X.InterfaceC20675415ob
        public final void LIZ(C1087030eHi builder, C20675215oZ commonModel, Activity activity, C14NT callback) {
            Intrinsics.checkNotNullParameter(builder, "builder");
            Intrinsics.checkNotNullParameter(commonModel, "commonModel");
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(callback, "callback");
            C20673915oM.LJFF(builder, commonModel, callback);
            C20673915oM.LJIILIIL(builder, commonModel, callback);
            C20673915oM.LJIIL(builder, commonModel, callback);
            C20673915oM.LJII(builder, commonModel, callback);
            C20673915oM.LJIIIZ(builder, commonModel, callback);
            C20673915oM.LJIILJJIL(builder, commonModel, callback);
            C20673915oM.LJIIJ(builder, commonModel, callback);
            C20673915oM.LJIIIIZZ(builder, commonModel, callback);
            C20673915oM.LJIIJJI(builder, commonModel, callback);
            C20673915oM.LIZJ(builder, commonModel, false);
        }

        @Override // X.InterfaceC20675415ob
        public final void LIZJ(C1087030eHi builder, C20675315oa commonModel, Activity activity, C14NT callback) {
            Intrinsics.checkNotNullParameter(builder, "builder");
            Intrinsics.checkNotNullParameter(commonModel, "commonModel");
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(callback, "callback");
            C20673915oM.LIZJ(builder, commonModel, true);
            builder.LIZ(-1, new LiveAdapterChannelModel(R.drawable.__res_0x7f086cca, R.drawable.__res_0x7f086ccb, new C1094670eU2(commonModel.LJIIIIZZ, commonModel)));
            C20673915oM.LJIIIIZZ(builder, commonModel, callback);
        }
    }, new InterfaceC20675415ob() { // from class: X.15oQ
        @Override // X.InterfaceC20675415ob
        public final boolean LIZIZ(AbstractC1082920eB5 commonModel, Activity activity) {
            Intrinsics.checkNotNullParameter(commonModel, "commonModel");
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (commonModel.LJI() == 5) {
                return true;
            }
            return false;
        }

        @Override // X.InterfaceC20675415ob
        public final void LIZJ(C1087030eHi builder, C20675315oa commonModel, Activity activity, C14NT callback) {
            Intrinsics.checkNotNullParameter(builder, "builder");
            Intrinsics.checkNotNullParameter(commonModel, "commonModel");
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(callback, "callback");
            C20673915oM.LIZJ(builder, commonModel, true);
            C20673915oM.LJI(builder, commonModel, callback, true);
            C20673915oM.LJIIIIZZ(builder, commonModel, callback);
        }

        @Override // X.InterfaceC20675415ob
        public final void LIZ(C1087030eHi builder, C20675215oZ commonModel, Activity activity, C14NT callback) {
            LiveSharePackage liveSharePackage;
            LiveSharePackage liveSharePackage2;
            ShareParams shareParams;
            ShareParams shareParams2;
            Intrinsics.checkNotNullParameter(builder, "builder");
            Intrinsics.checkNotNullParameter(commonModel, "commonModel");
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(callback, "callback");
            SharePackage sharePackageLIZIZ = commonModel.LIZIZ();
            if (sharePackageLIZIZ instanceof LiveSharePackage) {
                liveSharePackage = (LiveSharePackage) sharePackageLIZIZ;
            } else {
                liveSharePackage = null;
            }
            if ((liveSharePackage == null || (shareParams2 = liveSharePackage.a) == null || !shareParams2.isSubCamera()) && commonModel.LJIIIIZZ == 5) {
                SharePackage sharePackageLIZIZ2 = commonModel.LIZIZ();
                if ((sharePackageLIZIZ2 instanceof LiveSharePackage) && (liveSharePackage2 = (LiveSharePackage) sharePackageLIZIZ2) != null && (shareParams = liveSharePackage2.a) != null && shareParams.isNeedShareToDiary()) {
                    SharePackage sharePackageLIZIZ3 = commonModel.LIZIZ();
                    String string = commonModel.LIZIZ().getExtras().getString("enter_from", "");
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    C1087030eHi.LIZIZ(builder, new ShareToDailyChannel(sharePackageLIZIZ3, string));
                }
            }
            C20673915oM.LJFF(builder, commonModel, callback);
            C20673915oM.LJIILIIL(builder, commonModel, callback);
            C20673915oM.LJIIL(builder, commonModel, callback);
            C20673915oM.LJII(builder, commonModel, callback);
            C20673915oM.LJIIIZ(builder, commonModel, callback);
            C20673915oM.LJIILJJIL(builder, commonModel, callback);
            C20673915oM.LJI(builder, commonModel, callback, false);
            C20673915oM.LJIIJ(builder, commonModel, callback);
            C20673915oM.LJIIIIZZ(builder, commonModel, callback);
            C20673915oM.LJ(builder, commonModel, activity, callback);
            C20673915oM.LJIIJJI(builder, commonModel, callback);
            C20673915oM.LIZJ(builder, commonModel, false);
        }
    }, new InterfaceC20675415ob() { // from class: X.15oU
        @Override // X.InterfaceC20675415ob
        public final void LIZJ(C1087030eHi builder, C20675315oa commonModel, Activity activity, C14NT callback) {
            Intrinsics.checkNotNullParameter(builder, "builder");
            Intrinsics.checkNotNullParameter(commonModel, "commonModel");
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(callback, "callback");
        }

        @Override // X.InterfaceC20675415ob
        public final boolean LIZIZ(AbstractC1082920eB5 commonModel, Activity activity) {
            Intrinsics.checkNotNullParameter(commonModel, "commonModel");
            Intrinsics.checkNotNullParameter(activity, "activity");
            SharePackage sharePackageLIZIZ = commonModel.LIZIZ();
            Intrinsics.checkNotNull(sharePackageLIZIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveSharePackage");
            if (((LiveSharePackage) sharePackageLIZIZ).a.getShareSubScene() == ShareSubScene.LivePaidPackage) {
                return true;
            }
            return false;
        }

        @Override // X.InterfaceC20675415ob
        public final void LIZ(C1087030eHi builder, C20675215oZ commonModel, Activity activity, C14NT callback) {
            Intrinsics.checkNotNullParameter(builder, "builder");
            Intrinsics.checkNotNullParameter(commonModel, "commonModel");
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(callback, "callback");
            C20673915oM.LJFF(builder, commonModel, callback);
            C20673915oM.LJIILIIL(builder, commonModel, callback);
            C20673915oM.LJIIL(builder, commonModel, callback);
            C20673915oM.LJII(builder, commonModel, callback);
            C20673915oM.LJIIIZ(builder, commonModel, callback);
            C20673915oM.LJIILJJIL(builder, commonModel, callback);
        }
    }});
}
