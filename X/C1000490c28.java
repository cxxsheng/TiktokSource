package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.basic.experiment.DiamondPadConfig;
import com.ss.android.ugc.aweme.basic.utils.NearbyUtils;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonService;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;

@ABKey("groupon_pad_fold_adapt")
/* renamed from: X.0c28, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1000490c28 {
    public static final boolean LIZ = ABManager.getInstance().getBooleanValue(true, "groupon_pad_fold_adapt", 31744, false);

    public static boolean LIZ() {
        if (LIZJ() && IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ() {
        boolean zLIZIZ = NearbyUtils.LIZIZ();
        if ((IFoldCommonServiceDelegate.INSTANCE.isFoldDevice() && LIZ) || zLIZIZ) {
            return true;
        }
        return false;
    }

    public static boolean LIZLLL() {
        if (!LIZJ()) {
            return false;
        }
        IFoldCommonServiceDelegate iFoldCommonServiceDelegate = IFoldCommonServiceDelegate.INSTANCE;
        if (iFoldCommonServiceDelegate.isFoldDevice() && iFoldCommonServiceDelegate.getFoldStatusV2() <= 1) {
            return false;
        }
        return true;
    }

    public static String LIZIZ() {
        boolean z;
        boolean z2 = !C1007360cDD.LJ();
        if (LIZJ() && z2) {
            IPadCommonService iPadCommonServiceLIZJ = PadCommonServiceImpl.LIZJ();
            if (iPadCommonServiceLIZJ.isPad()) {
                return FormatExtensionKtKt.toJSONString(new DiamondPadConfig(true, iPadCommonServiceLIZJ.LIZIZ(), false));
            }
            if (IFoldCommonServiceDelegate.INSTANCE.getFoldStatusV2() > 1) {
                z = true;
            } else {
                z = false;
            }
            return FormatExtensionKtKt.toJSONString(new DiamondPadConfig(z, false, true));
        }
        return FormatExtensionKtKt.toJSONString(new DiamondPadConfig(false, false, false));
    }
}
