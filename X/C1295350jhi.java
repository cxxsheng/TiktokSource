package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.feature.ab.PortraitsCenterOptConfig;
import com.ss.android.ugc.aweme.ml.common.MLConstants;
import com.ss.android.ugc.aweme.services.ServerPortraitCollections;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.aweme.video.simkit.picker.portrait.IServerPortraitService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jhi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1295350jhi {
    public static IServerPortraitService LIZ;
    public static boolean LIZIZ;
    public static boolean LIZJ;
    public static final boolean LIZLLL;
    public static final int LJ;
    public static final ConcurrentHashSet<String> LJFF;

    static {
        boolean z;
        PortraitsCenterOptConfig portraitsCenterOptConfig = C1295330jhg.LIZ;
        if ((portraitsCenterOptConfig.getOptCode() & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        LIZLLL = z;
        LJ = portraitsCenterOptConfig.getColdGap();
        LJFF = new ConcurrentHashSet<>();
    }

    public static IServerPortraitService LIZ() {
        if (LIZIZ) {
            return LIZ;
        }
        IServerPortraitService iServerPortraitServiceCreateIServerPortraitServicebyMonsterPlugin = ServerPortraitCollections.createIServerPortraitServicebyMonsterPlugin(false);
        LIZ = iServerPortraitServiceCreateIServerPortraitServicebyMonsterPlugin;
        LIZIZ = true;
        return iServerPortraitServiceCreateIServerPortraitServicebyMonsterPlugin;
    }

    public static boolean LIZLLL() {
        IServerPortraitService iServerPortraitServiceLIZ;
        if (LIZLLL && ((iServerPortraitServiceLIZ = LIZ()) == null || iServerPortraitServiceLIZ.portraitsStatus() == 0)) {
            long jLIZ = MLConstants.LIZ();
            if (1 <= jLIZ && jLIZ < LJ) {
                return true;
            }
        }
        return false;
    }

    public static JsonObject LJ() {
        JsonObject portraitMap;
        IServerPortraitService iServerPortraitServiceLIZ = LIZ();
        if (iServerPortraitServiceLIZ != null && (portraitMap = iServerPortraitServiceLIZ.getPortraitMap()) != null) {
            return portraitMap;
        }
        if (!LIZJ && !Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            LIZJ = true;
            IServerPortraitService iServerPortraitServiceLIZ2 = LIZ();
            if (iServerPortraitServiceLIZ2 != null) {
                return iServerPortraitServiceLIZ2.readLastStartupPortraits();
            }
            return null;
        }
        return null;
    }

    public static boolean LIZIZ(String str) {
        if (!Intrinsics.areEqual("__rule_config", str) && !Intrinsics.areEqual("__type_config", str) && !Intrinsics.areEqual("__src_config", str)) {
            return false;
        }
        return true;
    }

    public static String LIZJ(JsonElement jsonElement) {
        try {
            if (jsonElement.isJsonPrimitive()) {
                return jsonElement.getAsString();
            }
            if (jsonElement.isJsonObject()) {
                return jsonElement.toString();
            }
            if (jsonElement.isJsonArray()) {
                return jsonElement.toString();
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.fea.por.sol12.sol13", "jtstr", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }
}
