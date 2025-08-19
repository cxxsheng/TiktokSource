package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.photo.publish.PermissionWrapper;
import com.ss.android.ugc.aweme.poi.model.Address;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.ugc.aweme.commerce.NearbyModel;
import com.ss.ugc.aweme.poi.POIModel;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TIH, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TIH {
    public static final /* synthetic */ int LIZLLL = 0;
    public final Fragment LIZ;
    public final VideoPublishEditModel LIZIZ;
    public final String LIZJ;

    public final String LIZ() {
        NearbyModel nearbyModel = this.LIZIZ.nearbyModel;
        if (nearbyModel != null) {
            return nearbyModel.getNearbyPublishInputGuide();
        }
        return null;
    }

    public final void LIZJ() {
        NearbyModel nearbyModel;
        NearbyModel nearbyModel2;
        if (!C0TII.LIZIZ() || C0TII.LIZJ()) {
            NearbyModel nearbyModel3 = this.LIZIZ.nearbyModel;
            if (nearbyModel3 != null && Intrinsics.areEqual(nearbyModel3.getDistributedInNearbyFeed(), Boolean.TRUE) && (nearbyModel2 = this.LIZIZ.nearbyModel) != null) {
                nearbyModel2.setDistributedInNearbyFeed(Boolean.FALSE);
            }
            NearbyModel nearbyModel4 = this.LIZIZ.nearbyModel;
            if (nearbyModel4 != null && Intrinsics.areEqual(nearbyModel4.getSyncToNearbyFeed(), Boolean.TRUE) && (nearbyModel = this.LIZIZ.nearbyModel) != null) {
                nearbyModel.setSyncToNearbyFeed(Boolean.FALSE);
            }
        }
    }

    @JvmStatic
    public static final String LIZLLL(VideoPublishEditModel editModel) {
        Address addressLIZ;
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        POIModel pOIModel = editModel.getPOIModel();
        if (pOIModel != null && (addressLIZ = C20832416Xf.LIZ(pOIModel)) != null) {
            String strLJIIJJI = C2317371Fga.LJIIJ.LJIIJJI(addressLIZ);
            Intrinsics.checkNotNullExpressionValue(strLJIIJJI, "poiAddressToString(...)");
            return strLJIIJJI;
        }
        return "";
    }

    public final void LIZIZ(Function0<Unit> nextStep) {
        NearbyModel nearbyModel;
        Intrinsics.checkNotNullParameter(nextStep, "nextStep");
        NearbyModel nearbyModel2 = this.LIZIZ.nearbyModel;
        if (((nearbyModel2 != null && Intrinsics.areEqual(nearbyModel2.getDistributedInNearbyFeed(), Boolean.TRUE)) || ((nearbyModel = this.LIZIZ.nearbyModel) != null && Intrinsics.areEqual(nearbyModel.getSyncToNearbyFeed(), Boolean.TRUE))) && !C0TII.LIZIZ()) {
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this.LIZ.getContext(), "aweme://privacy/setting");
            smartRouteBuildRoute.withParam(this.LIZJ, true);
            smartRouteBuildRoute.open(2333);
            return;
        }
        nextStep.invoke();
    }

    public C0TIH(List<C746740TAv> publishSettingModels, View rootView, View publishSettingBtn, MutableLiveData<Pair<PermissionWrapper, C1FTD>> permissionLiveData, Fragment fragment, VideoPublishEditModel editModel, C769960U2d hashTagsModule) {
        Intrinsics.checkNotNullParameter(publishSettingModels, "publishSettingModels");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(publishSettingBtn, "publishSettingBtn");
        Intrinsics.checkNotNullParameter(permissionLiveData, "permissionLiveData");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        Intrinsics.checkNotNullParameter(hashTagsModule, "hashTagsModule");
        this.LIZ = fragment;
        this.LIZIZ = editModel;
        C2317371Fga.LJIILLIIL.getClass();
        this.LIZJ = "key_show_nearby_dispatch_bubble";
        C2317371Fga.LJIILLIIL.getClass();
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyPublishModule | nearbyPublishSwitchStyle:");
        sb.append((Object) null);
        C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
    }
}
