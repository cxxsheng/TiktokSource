package X;

import Y.ARunnableS363S0100000_27;
import com.bytedance.apm.thread.AsyncEventManager;
import com.bytedance.apm.trace.fps.FpsTracer;
import com.bytedance.scene.Scene;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* renamed from: X.0jYP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1289580jYP implements FpsTracer.IFPSCallBack, FpsTracer.IDropFrameCallback {
    public final String LIZ;
    public double LIZIZ;
    public long LIZJ;

    @Override // com.bytedance.apm.trace.fps.FpsTracer.IFPSCallBack
    public final void fpsCallBack(double d) {
        this.LIZIZ = d;
    }

    public C1289580jYP(String str) {
        this.LIZ = str;
    }

    @Override // com.bytedance.apm.trace.fps.FpsTracer.IDropFrameCallback
    public final void LIZ(final JSONObject jSONObject) {
        final String str = this.LIZ;
        final long j = this.LIZJ;
        final double d = this.LIZIZ;
        AsyncEventManager.getInstance().post(new Runnable() { // from class: X.0jYO
            @Override // java.lang.Runnable
            public final void run() throws NumberFormatException {
                String strValueOf;
                C1289580jYP c1289580jYP = this.a;
                String str2 = str;
                long j2 = j;
                double d2 = d;
                JSONObject jSONObject2 = jSONObject;
                c1289580jYP.getClass();
                HashMap map = new HashMap();
                map.put(Scene.SCENE_SERVICE, str2);
                map.put("duration", String.valueOf(j2));
                if (d2 > 60.0d) {
                    strValueOf = String.valueOf(60);
                } else {
                    strValueOf = String.valueOf(d2);
                }
                map.put("fps", strValueOf);
                if (jSONObject2 != null) {
                    Iterator<String> itKeys = jSONObject2.keys();
                    float f = C1289940jYz.LIZ;
                    int i = 0;
                    int i2 = 0;
                    int i3 = 0;
                    int i4 = 0;
                    int i5 = 0;
                    int i6 = 0;
                    int i7 = 0;
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        int i8 = Integer.parseInt(next);
                        int iOptInt = jSONObject2.optInt(next);
                        if (iOptInt > 0) {
                            if (i3 < i8) {
                                i3 = i8;
                            }
                            if (i8 >= 3) {
                                i2 += (int) (iOptInt * i8 * f);
                            } else {
                                if (i8 != 0) {
                                    if (i8 < 3) {
                                        i4 += iOptInt;
                                    }
                                }
                                i += iOptInt;
                            }
                            if (i8 < 7) {
                                i5 += iOptInt;
                            } else if (i8 < 14) {
                                i6 += iOptInt;
                            } else {
                                i7 += iOptInt;
                            }
                            i += iOptInt;
                        }
                    }
                    map.put("total_frame", String.valueOf(i));
                    map.put("block_duration", String.valueOf(i2));
                    map.put("drop_max", String.valueOf(i3));
                    map.put("weighted_drop_count", String.valueOf(0 + i5 + i6 + i7));
                    map.put("level_1", String.valueOf(i4));
                    map.put("level_2", String.valueOf(i5));
                    map.put("level_3", String.valueOf(i6));
                    map.put("level_4", String.valueOf(i7));
                }
                JSONObject jSONObject3 = new JSONObject(map);
                synchronized (c1289580jYP) {
                }
                C0H2B.LJI().post(new ARunnableS363S0100000_27(jSONObject3, 77));
            }
        });
        this.LIZJ = -1L;
        this.LIZIZ = -1.0d;
    }
}
