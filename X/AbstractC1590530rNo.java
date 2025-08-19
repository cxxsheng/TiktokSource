package X;

import com.bytedance.android.live.api.IBaseUseHonor;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0rNo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1590530rNo {
    public long LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public long LJI;
    public long LJII;
    public long LJIIIIZZ;
    public final DecimalFormat LJIILL;
    public final int LIZ = 1;
    public final int LIZIZ = 2;
    public final String LJIIIZ = "_pv";
    public final String LJIIJ = "_arrive_delay_time";
    public final String LJIIJJI = "_show_delay_time";
    public final String LJIIL = "_pv_male";
    public final String LJIILIIL = "_pv_female";
    public final String LJIILJJIL = "_pv_range_avg";

    public abstract void LIZIZ(Map<String, String> map);

    public void LIZLLL() {
    }

    public void LJ() {
        this.LIZJ = 0L;
        this.LIZLLL = 0L;
        this.LJ = 0L;
        this.LJI = 0L;
        this.LJFF = 0L;
        this.LJII = 0L;
        this.LJIIIIZZ = 0L;
    }

    public AbstractC1590530rNo() {
        DecimalFormat decimalFormat = new DecimalFormat("0.##");
        DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols();
        decimalFormatSymbols.setDecimalSeparator('.');
        decimalFormat.setDecimalFormatSymbols(decimalFormatSymbols);
        this.LJIILL = decimalFormat;
    }

    public void LIZ(AbstractC1587520rIx<?> abstractC1587520rIx) {
        int level;
        IBaseUseHonor userHonor;
        if (abstractC1587520rIx == null) {
            return;
        }
        this.LIZJ++;
        long j = this.LJFF;
        IBaseUser iBaseUserLJJIFFI = abstractC1587520rIx.LJJIFFI();
        if (iBaseUserLJJIFFI != null && (userHonor = iBaseUserLJJIFFI.getUserHonor()) != null) {
            level = userHonor.getLevel();
        } else {
            level = 0;
        }
        this.LJFF = j + level;
        IBaseUser iBaseUserLJJIFFI2 = abstractC1587520rIx.LJJIFFI();
        if (iBaseUserLJJIFFI2 != null) {
            int gender = iBaseUserLJJIFFI2.getGender();
            if (gender == this.LIZ) {
                this.LIZLLL++;
            }
            if (gender == this.LIZIZ) {
                this.LJ++;
            }
        }
        long j2 = this.LJI;
        Long arriveDelay = abstractC1587520rIx.LJIILJJIL;
        Intrinsics.checkNotNullExpressionValue(arriveDelay, "arriveDelay");
        this.LJI = j2 + arriveDelay.longValue();
        long j3 = this.LJII;
        Long showDelay = abstractC1587520rIx.LJIILL;
        Intrinsics.checkNotNullExpressionValue(showDelay, "showDelay");
        this.LJII = j3 + showDelay.longValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v3, types: [long] */
    public final float LIZJ(long j, long j2) throws NumberFormatException {
        long j3 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        float f = 0.0f;
        if (j3 != 0) {
            try {
                j3 = j;
                String str = this.LJIILL.format(Float.valueOf(((float) j3) / j2));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                f = Float.parseFloat(StringsKt__StringsJVMKt.replace$default(str, Constants.ACCEPT_TIME_SEPARATOR_SP, ".", false, 4, (Object) null));
                return f;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.ut.bas242", "gavg", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("get avg NumberFormat error,stat:");
                sb.append(j3);
                sb.append(" , pv:");
                sb.append(j2);
                ALogger.e("PublicScreenStatTrack", StringBuilderCache.release(sb));
            }
        }
        return f;
    }
}
