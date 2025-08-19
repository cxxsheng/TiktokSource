package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.player.ab.PlayerLaunchOpt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.01YU, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01YU {
    public static final boolean LIZ() {
        int iIntValue;
        long j;
        boolean z;
        boolean zContains;
        boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "enable_alog", 31744, true);
        C01YS c01ys = C01YS.LIZ;
        c01ys.getClass();
        if (C01EV.LIZ()) {
            iIntValue = 7;
        } else {
            iIntValue = c01ys.getValue().intValue();
        }
        long j2 = iIntValue * 86400000;
        String string = PlayerLaunchOpt.LIZJ().getString("__APP_LAST_VERSION__", "");
        C01YV c01yv = new AbstractC435801g1() { // from class: X.01YV
            @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
            public final String kevaKey() {
                return "alog_install_enable_versions";
            }

            @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
            public final String abValue() {
                String stringValue = ABManager.getInstance().getStringValue(true, "alog_install_enable_versions", 31744, "");
                Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
                return stringValue;
            }
        };
        c01yv.getClass();
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        String strValueOf = String.valueOf(appContextManager.getVersionCode());
        if (TextUtils.equals(string, strValueOf)) {
            j = PlayerLaunchOpt.LIZJ().getLong("__APP_LAST_VERSION_INSTALL_TIME__", C01YS.LIZJ);
        } else {
            Keva kevaLIZJ = PlayerLaunchOpt.LIZJ();
            j = C01YS.LIZJ;
            kevaLIZJ.storeLong("__APP_LAST_VERSION_INSTALL_TIME__", j);
            PlayerLaunchOpt.LIZJ().storeString("__APP_LAST_VERSION__", strValueOf);
        }
        if (C01YS.LIZJ < j2 + j) {
            z = true;
        } else {
            z = false;
        }
        try {
            zContains = StringsKt__StringsKt.split$default((CharSequence) c01yv.getValue(), new String[]{"_"}, false, 0, 6, (Object) null).contains(String.valueOf(appContextManager.getVersionCode()));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.alo8", "isvalve", "java/lang/Throwable", ProfileManager.VERSION);
            zContains = false;
        }
        if (booleanValue) {
            if (z || zContains) {
                return true;
            }
            return false;
        }
        return false;
    }
}
