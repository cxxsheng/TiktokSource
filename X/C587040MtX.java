package X;

import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.card.event.ECEvent;
import com.bytedance.android.ec.hybrid.card.event.ECEventCenter;
import com.bytedance.android.shopping.mall.settings.MallRefreshGuideConfigKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0MtX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C587040MtX {
    public final String LIZ;
    public boolean LIZIZ;
    public int LIZJ;
    public Long LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public boolean LJII;
    public Integer LJIIIIZZ;
    public boolean LJIIIZ;
    public final Keva LJIIJ;

    public C587040MtX(String sceneID) {
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
        Intrinsics.checkNotNullParameter(sceneID, "sceneID");
        this.LIZ = sceneID;
        this.LJI = -1;
        try {
            kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ec_mall_refresh_guide_storage", 1);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.f.hel.RefreshGuideHelper", "<i", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e.getMessage());
            kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = null;
        }
        this.LJIIJ = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
    }

    public final void LIZ(String str) {
        boolean z;
        String str2;
        Long longOrNull;
        if (this.LJII) {
            return;
        }
        try {
            if (this.LJIIJ == null) {
                return;
            }
            long jLIZIZ = C583750MoE.LIZIZ();
            int i = 0;
            String[] stringArray = this.LJIIJ.getStringArray("show_time_array", new String[0]);
            Intrinsics.checkNotNull(stringArray);
            if (stringArray.length != 0) {
                z = false;
            } else {
                z = true;
            }
            if ((!z) && stringArray.length >= ((C587030MtW) MallRefreshGuideConfigKt.LIZ.getValue()).LIZIZ() && (str2 = (String) ArraysKt___ArraysKt.lastOrNull(stringArray)) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str2)) != null) {
                this.LJIIJ.storeLong("not_show_from", longOrNull.longValue());
                this.LJIIJ.storeStringArray("show_time_array", new String[0]);
            }
            long j = this.LJIIJ.getLong("not_show_from", 0L);
            if (j > 0 && jLIZIZ - j <= 1209600000) {
                return;
            }
            long j2 = this.LJIIJ.getLong("first_show_time", 0L);
            int i2 = this.LJIIJ.getInt("show_num_one_day", 0);
            if (jLIZIZ - j2 <= 86400000) {
                if (i2 >= ((C587030MtW) MallRefreshGuideConfigKt.LIZ.getValue()).LIZ()) {
                    return;
                } else {
                    i = i2;
                }
            } else {
                this.LJIIJ.storeLong("first_show_time", jLIZIZ);
            }
            ECEventCenter.enqueueEvent(new ECEvent(System.currentTimeMillis(), "ec.event.popupShowRefreshToast", this.LIZ, MapsKt__MapsJVMKt.mapOf(TuplesKt.to(MiPushCommandMessage.KEY_REASON, str)), false, false));
            this.LJII = true;
            this.LJIIJ.storeInt("show_num_one_day", i + 1);
            this.LJIIJ.storeStringArray("show_time_array", (String[]) ArraysKt___ArraysJvmKt.plus(stringArray, String.valueOf(jLIZIZ)));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.f.hel.RefreshGuideHelper", "tryShowRefreshGuide", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
