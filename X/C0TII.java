package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.port.in.IPoiService;
import com.ss.android.ugc.aweme.shortvideo.PublishExternalModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.ugc.aweme.commerce.NearbyModel;
import com.ss.ugc.aweme.poi.POIModel;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TII, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TII {
    @JvmStatic
    public static boolean LIZIZ() {
        C2317371Fga.LJIILLIIL.getClass();
        boolean zLLLILZJ = C2401111IsM.LIZIZ.LLLILZJ();
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyPublishModule | isNearbyDistributionOn:");
        sb.append(zLLLILZJ);
        C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
        return zLLLILZJ;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZJ() {
        /*
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            X.0JWy r0 = r0.getAccountService()
            X.0TIK r0 = r0.getCurrentUser()
            if (r0 == 0) goto L2b
            boolean r0 = r0.isSecret()
            r3 = 1
            if (r0 != r3) goto L2b
        L15:
            X.0GHI r2 = X.C0GHI.LIZIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "NearbyPublishModule | isUserSecret:"
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1G59.LJIILIIL(r2, r0)
            return r3
        L2b:
            r3 = 0
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0TII.LIZJ():boolean");
    }

    @JvmStatic
    public static boolean LIZ(VideoPublishEditModel editModel) {
        boolean zAreEqual;
        boolean z;
        boolean zAreEqual2;
        Integer douyinNearbyPublishMode;
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        NearbyModel nearbyModel = editModel.nearbyModel;
        boolean z2 = false;
        if (nearbyModel != null) {
            zAreEqual = Intrinsics.areEqual(nearbyModel.getDistributedInNearbyFeed(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        NearbyModel nearbyModel2 = editModel.nearbyModel;
        if (nearbyModel2 != null && (douyinNearbyPublishMode = nearbyModel2.getDouyinNearbyPublishMode()) != null && douyinNearbyPublishMode.intValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        NearbyModel nearbyModel3 = editModel.nearbyModel;
        if (nearbyModel3 != null) {
            zAreEqual2 = Intrinsics.areEqual(nearbyModel3.getSyncToNearbyFeed(), Boolean.TRUE);
        } else {
            zAreEqual2 = false;
        }
        if (zAreEqual || z) {
            z2 = true;
        }
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyPublishModule | isLandingToNearbyAfterPublish:");
        sb.append(z2);
        sb.append(" isOpenNearbyRecommendSwitch:");
        sb.append(zAreEqual);
        sb.append(" isAllowNearbyPublish:");
        sb.append(zAreEqual2);
        sb.append(" isNearbyPublishPrefer:");
        sb.append(z);
        sb.append(' ');
        C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
        return z2;
    }

    @JvmStatic
    public static boolean LIZLLL(VideoPublishEditModel editModel) {
        C0TIK currentUser;
        int iIntValue;
        Integer nearbyPublishMode;
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        if (LIZ(editModel) || (currentUser = C2268221DjV.LIZ().getAccountService().getCurrentUser()) == null || currentUser.isSecret()) {
            return false;
        }
        C2317371Fga.LJIILLIIL.getClass();
        if (!C2401111IsM.LIZIZ.LLLILZJ() || currentUser.LIZLLL() || !C2317371Fga.LJI.checkLocationPermission() || !C2317371Fga.LJI.checkLocationSystemPermission()) {
            return false;
        }
        IPoiService iPoiService = C2317371Fga.LJIIJ;
        POIModel pOIModel = editModel.getPOIModel();
        if (pOIModel != null) {
            C20832416Xf.LIZIZ(pOIModel);
        }
        if (!iPoiService.LJIILIIL().booleanValue()) {
            return false;
        }
        PublishExternalModel publishExternalModel = editModel.publishExternalModel;
        if (publishExternalModel != null && (nearbyPublishMode = publishExternalModel.getNearbyPublishMode()) != null) {
            iIntValue = nearbyPublishMode.intValue();
        } else {
            iIntValue = 1;
        }
        if (editModel.isPrivate() != 0 || iIntValue == 0) {
            return false;
        }
        return true;
    }
}
