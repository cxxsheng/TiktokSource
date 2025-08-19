package X;

import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.room.api.playopt.topspeed.TopSpeedModeManager;
import com.bytedance.android.live.room.api.playopt.topspeed.TopSpeedModeUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0sBM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1621250sBM {
    public static final Keva LIZ = Keva.getRepo("play_opt_store");
    public static final PropertyOwner<Boolean> LIZIZ;
    public static final PropertyOwner LIZJ;
    public static final PropertyOwner<Boolean> LIZLLL;
    public static final PropertyOwner LJ;
    public static final PropertyOwner<Boolean> LJFF;
    public static final PropertyOwner LJI;

    static {
        long j = 86400000;
        PropertyOwner<Boolean> propertyOwner = new PropertyOwner<>(Boolean.valueOf(LIZ(TopSpeedModeUtils.LIZLLL().LJ() * j, "top_speed_switch")));
        LIZIZ = propertyOwner;
        LIZJ = propertyOwner;
        PropertyOwner<Boolean> propertyOwner2 = new PropertyOwner<>(Boolean.valueOf(LIZ(TopSpeedModeUtils.LIZLLL().LJ() * j, "picture_quality_switch")));
        LIZLLL = propertyOwner2;
        LJ = propertyOwner2;
        PropertyOwner<Boolean> propertyOwner3 = new PropertyOwner<>(Boolean.valueOf(LIZ(TopSpeedModeUtils.LIZLLL().LJ() * j, "base_function_switch")));
        LJFF = propertyOwner3;
        LJI = propertyOwner3;
    }

    public static void LIZIZ(boolean z) {
        LIZIZ.LIZJ(Boolean.valueOf(z));
        Keva keva = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(z);
        sb.append(',');
        sb.append(System.currentTimeMillis());
        keva.storeString("top_speed_switch", StringBuilderCache.release(sb));
        TopSpeedModeManager.LJIIIZ.LIZLLL();
    }

    public static boolean LIZ(long j, String switchKey) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(switchKey, "switchKey");
        String string = LIZ.getString(switchKey, "");
        Intrinsics.checkNotNull(string);
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) string, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
        boolean z = false;
        if (listSplit$default == null || listSplit$default.size() < 2 || 1 == 0) {
            return false;
        }
        try {
            objCreateFailure = Boolean.valueOf(Boolean.parseBoolean((String) listSplit$default.get(0)));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.r.api.playopt.ba.LivePlayOptSwitchStore", "parseSwitchEnable", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        if (!Intrinsics.areEqual(objCreateFailure, Boolean.TRUE)) {
            return false;
        }
        Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull((String) listSplit$default.get(1));
        if (longOrNull != null && longOrNull.longValue() > 0) {
            if (System.currentTimeMillis() - longOrNull.longValue() >= j) {
                z = true;
            }
        }
        return !z;
    }
}
