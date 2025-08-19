package X;

import com.bytedance.android.livehostapi.platform.IHostPerformanceMonitor;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.landscapeslide.LiveRoomOrientation;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0AtP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C281200AtP {
    public JSONObject LIZIZ;
    public Double LIZJ;
    public long LIZLLL;
    public long LJ;
    public boolean LJFF;
    public IHostPerformanceMonitor LJIIIIZZ;
    public final int LJIIIZ;
    public int LJIIJ;
    public int LIZ = -1;
    public int LJI = -1;
    public int LJII = -1;

    public C281200AtP() {
        Integer value = C1131404Nx.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        this.LJIIIZ = value.intValue();
        this.LJIIJ = -1;
    }

    public final void LIZ(int i, LiveRoomOrientation orientation) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        if (C281180AtN.LIZ() && orientation.getValue() != null) {
            Integer value = orientation.getValue();
            if (value != null) {
                iIntValue = value.intValue();
            } else {
                iIntValue = 1;
            }
            this.LJIIJ = iIntValue;
            String str = "live_landscape";
            String str2 = "live_portrait";
            if (i == 1) {
                if (this.LIZ != 1) {
                    Integer value2 = orientation.getValue();
                    if (value2 != null && value2.intValue() == 0) {
                        int i2 = this.LJI;
                        if (i2 <= this.LJIIIZ && i2 != -1) {
                            this.LJI = i2 + 1;
                            return;
                        }
                        this.LJI = 0;
                    } else {
                        int i3 = this.LJII;
                        if (i3 <= this.LJIIIZ * 2 && i3 != -1) {
                            this.LJII = i3 + 1;
                            return;
                        }
                        this.LJII = 0;
                    }
                    this.LJFF = false;
                    Integer value3 = orientation.getValue();
                    if (value3 != null && value3.intValue() == 0) {
                        str2 = "live_landscape";
                    }
                    if (this.LJIIIIZZ == null) {
                        this.LJIIIIZZ = ((C1486070ofK) TTLiveSDKContext.getHostService()).LIZ.LIZJ();
                    }
                    this.LIZLLL = System.currentTimeMillis();
                    IHostPerformanceMonitor iHostPerformanceMonitor = this.LJIIIIZZ;
                    if (iHostPerformanceMonitor != null) {
                        iHostPerformanceMonitor.startFpsTracer(str2);
                    }
                }
            } else if (i == 0 && this.LIZ != 0) {
                Integer value4 = orientation.getValue();
                if (value4 == null || value4.intValue() != 0) {
                    str = "live_portrait";
                }
                IHostPerformanceMonitor iHostPerformanceMonitor2 = this.LJIIIIZZ;
                if (iHostPerformanceMonitor2 != null) {
                    iHostPerformanceMonitor2.stopFpsTracer(str, new InterfaceC1288380jWT() { // from class: X.0AtR
                        @Override // X.InterfaceC1288380jWT
                        public final void LIZ(double d, JSONObject jSONObject) throws NumberFormatException {
                            double dDoubleValue;
                            C281200AtP c281200AtP = this.LIZ;
                            c281200AtP.LIZIZ = jSONObject;
                            c281200AtP.LIZJ = Double.valueOf(d);
                            C281200AtP c281200AtP2 = this.LIZ;
                            JSONObject jSONObject2 = c281200AtP2.LIZIZ;
                            if (jSONObject2 != null && c281200AtP2.LIZJ != null) {
                                if (!c281200AtP2.LJFF) {
                                    c281200AtP2.LIZIZ = null;
                                    c281200AtP2.LIZJ = null;
                                    return;
                                }
                                float fLIZ = C0BSE.LIZ();
                                Iterator<String> itKeys = jSONObject2.keys();
                                Intrinsics.checkNotNull(itKeys);
                                float f = 0.0f;
                                float f2 = 0.0f;
                                float f3 = 0.0f;
                                int i4 = 0;
                                int iMax = 0;
                                int i5 = 0;
                                int i6 = 0;
                                int i7 = 0;
                                int i8 = 0;
                                while (itKeys.hasNext()) {
                                    String next = itKeys.next();
                                    Intrinsics.checkNotNull(next);
                                    int i9 = Integer.parseInt(next);
                                    int iOptInt = jSONObject2.optInt(next);
                                    if (i9 == 0) {
                                        i4 += iOptInt;
                                    } else if (1 <= i9) {
                                        if (i9 < 3) {
                                            i8 += iOptInt;
                                        } else if (i9 < 7) {
                                            i5 += iOptInt;
                                            f += iOptInt * i9 * fLIZ;
                                        } else if (7 <= i9) {
                                            if (i9 < 14) {
                                                i6 += iOptInt;
                                                f2 += iOptInt * i9 * fLIZ;
                                            } else {
                                                i7 += iOptInt;
                                                f3 += iOptInt * i9 * fLIZ;
                                            }
                                        }
                                    }
                                    iMax = Math.max(iMax, i9);
                                }
                                int i10 = i5 + i6 + i7;
                                Double d2 = c281200AtP2.LIZJ;
                                if (d2 != null) {
                                    dDoubleValue = d2.doubleValue();
                                } else {
                                    dDoubleValue = 0.0d;
                                }
                                long j = c281200AtP2.LJ - c281200AtP2.LIZLLL;
                                int i11 = i4 + i8 + i5 + i6 + i7;
                                float f4 = f2 + f + f3;
                                int i12 = c281200AtP2.LJIIJ;
                                new Object(i10, dDoubleValue, j, i11, iMax, i8, i5, i6, i7, f4, i12) { // from class: X.01Ff
                                    public final int LIZ;
                                    public final double LIZIZ;
                                    public final long LIZJ;
                                    public final int LIZLLL;
                                    public final int LJ;
                                    public final int LJFF;
                                    public final int LJI;
                                    public final int LJII;
                                    public final int LJIIIIZZ;
                                    public final float LJIIIZ;
                                    public final int LJIIJ;

                                    public final Object[] LIZ() {
                                        return new Object[]{Integer.valueOf(this.LIZ), Double.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI), Integer.valueOf(this.LJII), Integer.valueOf(this.LJIIIIZZ), Float.valueOf(this.LJIIIZ), Integer.valueOf(this.LJIIJ)};
                                    }

                                    public final boolean equals(Object obj) {
                                        if (this == obj) {
                                            return true;
                                        }
                                        if (obj instanceof C344401Ff) {
                                            return CheckNpe.checkEqual(((C344401Ff) obj).LIZ(), LIZ());
                                        }
                                        return false;
                                    }

                                    public final int hashCode() {
                                        return Objects.hash(LIZ());
                                    }

                                    public final String toString() {
                                        return CheckNpe.toStringFormat("FluencyInfo:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
                                    }

                                    {
                                        this.LIZ = i10;
                                        this.LIZIZ = dDoubleValue;
                                        this.LIZJ = j;
                                        this.LIZLLL = i11;
                                        this.LJ = iMax;
                                        this.LJFF = i8;
                                        this.LJI = i5;
                                        this.LJII = i6;
                                        this.LJIIIIZZ = i7;
                                        this.LJIIIZ = f4;
                                        this.LJIIJ = i12;
                                    }
                                };
                                C281190AtO c281190AtOLIZLLL = C281180AtN.LIZLLL();
                                if (c281190AtOLIZLLL != null) {
                                    HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("drop_x_count", String.valueOf(i10)), TuplesKt.to("ui_fps", String.valueOf(dDoubleValue)), TuplesKt.to("duration", String.valueOf(j)), TuplesKt.to("all_frame", String.valueOf(i11)), TuplesKt.to("drop_max", String.valueOf(iMax)), TuplesKt.to("level_1", String.valueOf(i8)), TuplesKt.to("level_2", String.valueOf(i5)), TuplesKt.to("level_3", String.valueOf(i6)), TuplesKt.to("level_4", String.valueOf(i7)), TuplesKt.to("block_duration", String.valueOf(f4)), TuplesKt.to("orientation", String.valueOf(i12)));
                                    Function2<? super String, ? super HashMap<String, String>, Unit> function2 = c281190AtOLIZLLL.j;
                                    if (function2 != null) {
                                        function2.invoke("livesdk_landscape_live_fluency", mapHashMapOf);
                                    }
                                }
                                c281200AtP2.LIZIZ = null;
                                c281200AtP2.LIZJ = null;
                            }
                        }
                    }, new InterfaceC1288390jWU() { // from class: X.0AtQ
                        @Override // X.InterfaceC1288390jWU
                        public final void LIZIZ(int i4, long j, long j2) {
                        }
                    });
                }
                this.LJ = System.currentTimeMillis();
            }
            this.LIZ = i;
        }
    }
}
