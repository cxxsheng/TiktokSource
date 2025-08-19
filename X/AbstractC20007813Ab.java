package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ml.MLMonitor;
import com.ss.android.ml.Utils;
import com.ss.android.ml.process.bl.AfOPModel;
import com.ss.android.ml.process.bl.MLConfigModel;
import java.io.FileInputStream;
import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.13Ab, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public abstract class AbstractC20007813Ab implements AnonymousClass1392 {
    public MLConfigModel LIZ;
    public MappedByteBuffer LIZIZ;
    public float[][] LIZJ;
    public ByteBuffer LIZLLL;
    public MLMonitor LJII;
    public int LJ = -1;
    public final ArrayList<Float> LJFF = new ArrayList<>();
    public boolean LJI = false;
    public String LJIIIIZZ = "ml#evaluator";
    public Float LJIIIZ = null;

    public abstract void LIZLLL();

    public abstract boolean LJ(MappedByteBuffer mappedByteBuffer, MLConfigModel mLConfigModel);

    public abstract void LJII(ByteBuffer byteBuffer, float[][] fArr, MLConfigModel mLConfigModel);

    public final void LJIIJJI() {
        for (int i = 0; i < this.LIZJ.length; i++) {
            int i2 = 0;
            while (true) {
                float[][] fArr = this.LIZJ;
                if (i2 < fArr[0].length) {
                    fArr[i][i2] = 0.0f;
                    i2++;
                }
            }
        }
    }

    public final void LIZ(AfOPModel afOPModel, C20008213Af c20008213Af) {
        MLMonitor mLMonitor = this.LJII;
        if (mLMonitor != null && mLMonitor.LIZ) {
            mLMonitor.LJIILJJIL.LIZ = System.currentTimeMillis();
        }
        String operator = afOPModel.getOperator();
        InterfaceC20007913Ac interfaceC20007913Ac = C20008713Ak.LIZIZ.LIZ.get(operator);
        if (interfaceC20007913Ac == null) {
            if (!Utils.LIZ) {
                return;
            }
            new StringBuilder();
            throw new RuntimeException(O.C(operator, " don't support now"));
        }
        try {
            interfaceC20007913Ac.LIZ(c20008213Af);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.ml.PreProcessEngine", "afProcessing", "java/lang/Throwable", ProfileManager.VERSION);
            Utils.ensureNotReachHere(th);
        }
        MLMonitor mLMonitor2 = this.LJII;
        if (mLMonitor2 != null && mLMonitor2.LIZ) {
            mLMonitor2.LJIILJJIL.LIZIZ = System.currentTimeMillis();
        }
    }

    public final void LJIIIIZZ(FileInputStream fileInputStream, MLConfigModel mLConfigModel) {
        int size1D;
        int size2D;
        this.LIZ = mLConfigModel;
        FileChannel channel = fileInputStream.getChannel();
        this.LIZIZ = channel.map(FileChannel.MapMode.READ_ONLY, channel.position(), channel.size());
        AfOPModel afOPModel = mLConfigModel.output;
        if (afOPModel != null) {
            size1D = afOPModel.getSize1D();
            size2D = mLConfigModel.output.getSize2D();
        } else {
            size1D = 1;
            size2D = 1;
        }
        this.LIZJ = (float[][]) Array.newInstance((Class<?>) Float.TYPE, size1D, size2D);
        LJIIJJI();
        this.LJI = LJ(this.LIZIZ, mLConfigModel);
    }

    public final void LJIIJ(List<? extends InterfaceC20010213Az> list, HashMap<String, Object> map) {
        List<String> list2;
        if (list != null && !list.isEmpty()) {
            MLMonitor mLMonitor = this.LJII;
            if (mLMonitor != null && mLMonitor.LIZ) {
                mLMonitor.LJIIL.LIZ = System.currentTimeMillis();
            }
            MLConfigModel mLConfigModel = this.LIZ;
            if (mLConfigModel != null) {
                list2 = mLConfigModel.feature_list;
            } else {
                list2 = null;
            }
            for (InterfaceC20010213Az interfaceC20010213Az : list) {
                C20008213Af c20008213Af = new C20008213Af(map, interfaceC20010213Az, list2);
                String operator = interfaceC20010213Az.getOperator();
                InterfaceC20007913Ac interfaceC20007913Ac = C20008713Ak.LIZIZ.LIZ.get(operator);
                if (interfaceC20007913Ac != null) {
                    try {
                        interfaceC20007913Ac.LIZ(c20008213Af);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.ml.PreProcessEngine", "preProcessing", "java/lang/Throwable", ProfileManager.VERSION);
                        Utils.ensureNotReachHere(th);
                    }
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(operator);
                    sb.append(" don't support now");
                    throw new RuntimeException(StringBuilderCache.release(sb));
                }
            }
            MLMonitor mLMonitor2 = this.LJII;
            if (mLMonitor2 != null && mLMonitor2.LIZ) {
                mLMonitor2.LJIIL.LIZIZ = System.currentTimeMillis();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x0240  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(java.util.List<java.lang.String> r13, java.util.HashMap<java.lang.String, java.lang.Object> r14) {
        /*
            Method dump skipped, instructions count: 796
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC20007813Ab.LJI(java.util.List, java.util.HashMap):void");
    }

    public final void LJFF(AfOPModel afOPModel, Map map, float[][] fArr) {
        if (afOPModel.getLabels() != null && !afOPModel.getLabels().isEmpty()) {
            List<String> labels = afOPModel.getLabels();
            int size = labels.size();
            if (size == 2) {
                HashMap map2 = (HashMap) map;
                map2.put(labels.get(0), Float.valueOf(1.0f - fArr[0][0]));
                map2.put(labels.get(1), Float.valueOf(fArr[0][0]));
                this.LJIIIZ = Float.valueOf(fArr[0][0]);
            } else {
                if (size != fArr[0].length) {
                    return;
                }
                Iterator<String> it = labels.iterator();
                int i = 0;
                while (it.hasNext()) {
                    int i2 = i + 1;
                    ((HashMap) map).put(it.next(), Float.valueOf(fArr[0][i]));
                    i = i2;
                }
            }
            if (Utils.LIZ) {
                map.toString();
            }
        }
    }

    public final float LIZIZ(Map map, List list, AfOPModel afOPModel, List list2) throws Throwable {
        MLMonitor mLMonitor = this.LJII;
        if (mLMonitor != null && mLMonitor.LIZ) {
            mLMonitor.LJIIJJI.LIZ = System.currentTimeMillis();
        }
        boolean z = false;
        try {
            LJIIJJI();
            HashMap<String, Object> map2 = new HashMap<>((Map<? extends String, ? extends Object>) map);
            LJIIJ(list, map2);
            LJI(list2, map2);
            MLMonitor mLMonitor2 = this.LJII;
            if (mLMonitor2 != null && mLMonitor2.LIZ) {
                mLMonitor2.LJIILIIL.LIZ = System.currentTimeMillis();
            }
            ByteBuffer byteBuffer = this.LIZLLL;
            if (byteBuffer != null) {
                LJII(byteBuffer, this.LIZJ, this.LIZ);
            }
            MLMonitor mLMonitor3 = this.LJII;
            if (mLMonitor3 != null && mLMonitor3.LIZ) {
                mLMonitor3.LJIILIIL.LIZIZ = System.currentTimeMillis();
            }
            if (afOPModel != null) {
                LIZ(afOPModel, new C20008213Af(this.LIZJ[0], (List) null, afOPModel));
            }
            try {
                float f = this.LIZJ[0][0];
                MLMonitor mLMonitor4 = this.LJII;
                if (mLMonitor4 != null && mLMonitor4.LIZ) {
                    mLMonitor4.LJIIJJI.LIZIZ = System.currentTimeMillis();
                    mLMonitor4.LJIILL = true;
                    mLMonitor4.LJIIZILJ = Float.valueOf(f);
                }
                return f;
            } catch (Throwable th) {
                th = th;
                z = true;
                MLMonitor mLMonitor5 = this.LJII;
                if (mLMonitor5 != null && mLMonitor5.LIZ) {
                    mLMonitor5.LJIIJJI.LIZIZ = System.currentTimeMillis();
                    mLMonitor5.LJIILL = z;
                    mLMonitor5.LJIIZILJ = Float.valueOf(0.0f);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final JSONObject LJIIIZ(Map map, List list, AfOPModel afOPModel, List list2) {
        JSONObject jSONObject;
        MLMonitor mLMonitor = this.LJII;
        if (mLMonitor != null && mLMonitor.LIZ) {
            mLMonitor.LJIIJJI.LIZ = System.currentTimeMillis();
        }
        try {
            LJIIJJI();
            HashMap<String, Object> map2 = new HashMap<>((Map<? extends String, ? extends Object>) map);
            LJIIJ(list, map2);
            LJI(list2, map2);
            MLMonitor mLMonitor2 = this.LJII;
            if (mLMonitor2 != null && mLMonitor2.LIZ) {
                mLMonitor2.LJIILIIL.LIZ = System.currentTimeMillis();
            }
            ByteBuffer byteBuffer = this.LIZLLL;
            if (byteBuffer != null) {
                LJII(byteBuffer, this.LIZJ, this.LIZ);
            }
            MLMonitor mLMonitor3 = this.LJII;
            if (mLMonitor3 != null && mLMonitor3.LIZ) {
                mLMonitor3.LJIILIIL.LIZIZ = System.currentTimeMillis();
            }
            if (afOPModel != null) {
                jSONObject = new JSONObject();
                LIZ(afOPModel, new C20008213Af(this.LIZJ, jSONObject, afOPModel, map2));
            } else {
                jSONObject = null;
            }
            return jSONObject;
        } finally {
            MLMonitor mLMonitor4 = this.LJII;
            if (mLMonitor4 != null && mLMonitor4.LIZ) {
                mLMonitor4.LJIIJJI.LIZIZ = System.currentTimeMillis();
                mLMonitor4.LJIILL = false;
            }
        }
    }

    public final List LIZJ(Map map, List list, AfOPModel afOPModel, List list2, Map map2) throws Throwable {
        MLMonitor mLMonitor = this.LJII;
        if (mLMonitor != null && mLMonitor.LIZ) {
            mLMonitor.LJIIJJI.LIZ = System.currentTimeMillis();
        }
        String str = "";
        boolean z = false;
        float fFloatValue = -1.0f;
        try {
            LJIIJJI();
            HashMap<String, Object> map3 = new HashMap<>((Map<? extends String, ? extends Object>) map);
            LJIIJ(list, map3);
            LJI(list2, map3);
            MLMonitor mLMonitor2 = this.LJII;
            if (mLMonitor2 != null && mLMonitor2.LIZ) {
                mLMonitor2.LJIILIIL.LIZ = System.currentTimeMillis();
            }
            ByteBuffer byteBuffer = this.LIZLLL;
            if (byteBuffer != null) {
                LJII(byteBuffer, this.LIZJ, this.LIZ);
            }
            MLMonitor mLMonitor3 = this.LJII;
            if (mLMonitor3 != null && mLMonitor3.LIZ) {
                mLMonitor3.LJIILIIL.LIZIZ = System.currentTimeMillis();
            }
            ArrayList arrayList = new ArrayList();
            if (afOPModel != null) {
                LIZ(afOPModel, new C20008213Af(this.LIZJ[0], arrayList, afOPModel));
            }
            LJFF(afOPModel, map2, this.LIZJ);
            try {
                if (arrayList.size() > 0) {
                    String str2 = (String) arrayList.get(0);
                    try {
                        Float f = (Float) ((HashMap) map2).get(str2);
                        if (f != null) {
                            fFloatValue = f.floatValue();
                        }
                        str = str2;
                    } catch (Throwable th) {
                        th = th;
                        z = true;
                        str = str2;
                        MLMonitor mLMonitor4 = this.LJII;
                        if (mLMonitor4 != null && mLMonitor4.LIZ) {
                            mLMonitor4.LJIIJJI.LIZIZ = System.currentTimeMillis();
                            mLMonitor4.LJIILL = z;
                            mLMonitor4.LJIILLIIL = str;
                            mLMonitor4.LJIIZILJ = Float.valueOf(fFloatValue);
                        }
                        throw th;
                    }
                }
                MLMonitor mLMonitor5 = this.LJII;
                if (mLMonitor5 != null && mLMonitor5.LIZ) {
                    mLMonitor5.LJIIJJI.LIZIZ = System.currentTimeMillis();
                    mLMonitor5.LJIILL = true;
                    mLMonitor5.LJIILLIIL = str;
                    mLMonitor5.LJIIZILJ = Float.valueOf(fFloatValue);
                }
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                z = true;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
