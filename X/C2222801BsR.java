package X;

import com.bytedance.bdp.app.miniapp.reader.util.PerformanceMonitor;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1BsR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2222801BsR {
    public final long LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public final long LJ;
    public final long LJFF;
    public final long LJI;
    public final long LJII;
    public final long LJIIIIZZ;
    public final long LJIIIZ;
    public final long LJIIJ;
    public final int LJIIJJI;
    public final int LJIIL;
    public final PerformanceMonitor.Type LJIILIIL;

    /* JADX WARN: Illegal instructions before constructor call */
    public C2222801BsR() {
        long j = 0;
        this(j, j, j, j, null, 16383);
    }

    public final Object[] LIZIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Long.valueOf(this.LJ), Long.valueOf(this.LJFF), Long.valueOf(this.LJI), Long.valueOf(this.LJII), Long.valueOf(this.LJIIIIZZ), Long.valueOf(this.LJIIIZ), Long.valueOf(this.LJIIJ), Integer.valueOf(this.LJIIJJI), Integer.valueOf(this.LJIIL), this.LJIILIIL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2222801BsR) {
            return CheckNpe.checkEqual(((C2222801BsR) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PerformanceData:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZIZ());
    }

    public final JSONObject LIZJ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("insert_native_start", this.LIZ);
            jSONObject.put("update_config_native_start", this.LIZIZ);
            jSONObject.put("update_content_native_start", this.LIZJ);
            jSONObject.put("read_data_start", this.LIZLLL);
            jSONObject.put("loading_data_start", this.LJ);
            jSONObject.put("loading_data_end", this.LJFF);
            jSONObject.put("read_data_end", this.LJI);
            jSONObject.put("layout_data_start", this.LJII);
            jSONObject.put("layout_data_end", this.LJIIIIZZ);
            jSONObject.put("render_data_start", this.LJIIIZ);
            jSONObject.put("render_data_end", this.LJIIJ);
            jSONObject.put("offset_start", this.LJIIJJI);
            jSONObject.put("offset_end", this.LJIIL);
            int i = C2222891Bsa.LIZ[this.LJIILIIL.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            jSONObject.put("type", "native_read");
                        }
                    } else {
                        jSONObject.put("type", "update");
                    }
                } else {
                    jSONObject.put("type", "first");
                }
            } else {
                jSONObject.put("type", "rerender");
            }
            jSONObject.put("offset_start", this.LJIIJJI);
            jSONObject.put("offset_end", this.LJIIL);
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.rea1.dom.mo.PerformanceData", "tj", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("PerformanceMonitor", e);
            return jSONObject;
        }
    }

    public /* synthetic */ C2222801BsR(long j, long j2, long j3, long j4, PerformanceMonitor.Type type, int i) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? 0L : j2, (i & 4) != 0 ? 0L : j3, (i & 8) != 0 ? 0L : j4, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0, 0, (i & 8192) != 0 ? PerformanceMonitor.Type.NOT_STARTED : type);
    }

    public static C2222801BsR LIZ(C2222801BsR c2222801BsR, long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, int i, int i2, PerformanceMonitor.Type type, int i3) {
        long j9;
        long j10;
        int i4 = i;
        long j11 = j8;
        long j12 = j7;
        long j13 = j6;
        int i5 = i2;
        long j14 = j5;
        long j15 = j2;
        PerformanceMonitor.Type type2 = type;
        long j16 = j4;
        long j17 = j3;
        long j18 = j;
        long j19 = 0;
        if ((i3 & 1) != 0) {
            j9 = c2222801BsR.LIZ;
        } else {
            j9 = 0;
        }
        if ((i3 & 2) != 0) {
            j10 = c2222801BsR.LIZIZ;
        } else {
            j10 = 0;
        }
        if ((i3 & 4) != 0) {
            j19 = c2222801BsR.LIZJ;
        }
        if ((i3 & 8) != 0) {
            j18 = c2222801BsR.LIZLLL;
        }
        if ((i3 & 16) != 0) {
            j15 = c2222801BsR.LJ;
        }
        if ((i3 & 32) != 0) {
            j17 = c2222801BsR.LJFF;
        }
        if ((i3 & 64) != 0) {
            j16 = c2222801BsR.LJI;
        }
        if ((i3 & 128) != 0) {
            j14 = c2222801BsR.LJII;
        }
        if ((i3 & 256) != 0) {
            j13 = c2222801BsR.LJIIIIZZ;
        }
        if ((i3 & 512) != 0) {
            j12 = c2222801BsR.LJIIIZ;
        }
        if ((i3 & 1024) != 0) {
            j11 = c2222801BsR.LJIIJ;
        }
        if ((i3 & 2048) != 0) {
            i4 = c2222801BsR.LJIIJJI;
        }
        if ((i3 & 4096) != 0) {
            i5 = c2222801BsR.LJIIL;
        }
        if ((i3 & 8192) != 0) {
            type2 = c2222801BsR.LJIILIIL;
        }
        Intrinsics.checkNotNullParameter(type2, "type");
        return new C2222801BsR(j9, j10, j19, j18, j15, j17, j16, j14, j13, j12, j11, i4, i5, type2);
    }

    public C2222801BsR(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, int i, int i2, PerformanceMonitor.Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = j3;
        this.LIZLLL = j4;
        this.LJ = j5;
        this.LJFF = j6;
        this.LJI = j7;
        this.LJII = j8;
        this.LJIIIIZZ = j9;
        this.LJIIIZ = j10;
        this.LJIIJ = j11;
        this.LJIIJJI = i;
        this.LJIIL = i2;
        this.LJIILIIL = type;
    }
}
