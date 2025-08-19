package X;

import com.bytedance.pia.core.setting.Settings;
import kotlin.Lazy;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12hv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19869612hv {
    @JvmStatic
    public static boolean LIZIZ() {
        int iIntValue;
        C19854212fR pIAConfig;
        Integer numLJ;
        InterfaceC19854112fQ interfaceC19854112fQ = C1GBB.LIZJ;
        if (interfaceC19854112fQ != null && (pIAConfig = interfaceC19854112fQ.getPIAConfig()) != null && (numLJ = pIAConfig.LJ()) != null) {
            iIntValue = numLJ.intValue();
        } else {
            iIntValue = 5000;
        }
        return C2065107wE.LIZ(iIntValue, "openManifestCacheInt");
    }

    @JvmStatic
    public static boolean LIZJ() {
        int iIntValue;
        C19854212fR pIAConfig;
        Integer numLJI;
        InterfaceC19854112fQ interfaceC19854112fQ = C1GBB.LIZJ;
        if (interfaceC19854112fQ != null && (pIAConfig = interfaceC19854112fQ.getPIAConfig()) != null && (numLJI = pIAConfig.LJI()) != null) {
            iIntValue = numLJI.intValue();
        } else {
            iIntValue = 5000;
        }
        return C2065107wE.LIZ(iIntValue, "openMultiThreadInt");
    }

    public static Settings LIZ() {
        Settings value;
        Lazy<Settings> lazy = Settings.LJJIII;
        if (!Settings.LJJIIJZLJL) {
            return Settings.LJJIIJ.getValue();
        }
        Settings settings = Settings.LJJIIZ;
        if (settings != null && !Intrinsics.areEqual(settings, Settings.LJJIII.getValue())) {
            return settings;
        }
        InterfaceC19854112fQ interfaceC19854112fQ = C1GBB.LIZJ;
        if (interfaceC19854112fQ == null || (value = (Settings) interfaceC19854112fQ.getValue("pia_global_config", Settings.class, Settings.LJJIII.getValue())) == null) {
            value = Settings.LJJIII.getValue();
        }
        Settings.LJJIIZ = value;
        return value;
    }
}
