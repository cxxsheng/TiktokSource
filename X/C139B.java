package X;

import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feature.api.PitayaFeatureCenterService;
import com.ss.android.ugc.aweme.ml.api.SmartOHRService;
import com.ss.android.ugc.aweme.ml.impl.ohr.SmartOHRServiceImpl;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* renamed from: X.139B, reason: invalid class name */
/* loaded from: classes36.dex */
public abstract class C139B implements InterfaceC200058139h {
    public boolean LIZ;
    public C139I LIZIZ;

    @Override // X.InterfaceC200058139h
    public final boolean isStarted() {
        return this.LIZ;
    }

    public C139B() {
        new C139E(-1);
    }

    @Override // X.InterfaceC200058139h
    public final void start() {
        if (this.LIZ) {
            return;
        }
        ((AnonymousClass1394) this).LIZIZ();
        this.LIZ = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, com.ss.ugc.clientai.core.api.SmartInputData] */
    @Override // X.InterfaceC200058139h
    public final void LIZ(C139L input) {
        Intrinsics.checkNotNullParameter(input, "input");
        if (!this.LIZ) {
            return;
        }
        final AnonymousClass1394 anonymousClass1394 = (AnonymousClass1394) this;
        float[] fArr = (float[]) input.LIZ;
        anonymousClass1394.LIZIZ();
        SmartService smartService = anonymousClass1394.LJ;
        if (smartService != null && smartService.enable() && fArr.length != 0) {
            final Ref.LongRef longRef = new Ref.LongRef();
            longRef.element = System.currentTimeMillis();
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ?? smartInputData = new SmartInputData(0, 1, null);
            objectRef.element = smartInputData;
            if (anonymousClass1394.LJFF) {
                smartInputData.LIZLLL().put("inputParams", fArr);
            } else {
                smartInputData.LIZLLL().put("ohr-inputs", fArr);
            }
            smartService.runAsync((SmartInputData) objectRef.element, new SmartService.Callback() { // from class: X.139C
                @Override // com.ss.ugc.clientai.core.api.SmartService.Callback
                public final void onSmartResult(SmartOutputData smartOutputData) throws JSONException {
                    int errorCode;
                    boolean zSuccess;
                    String label;
                    Map<String, Float> map;
                    int i;
                    float fFloatValue;
                    Float fValueOf;
                    Float fValueOf2;
                    Float fValueOf3;
                    C959780ayT c959780ayTLJIIJ;
                    SmartOutputData smartOutputDataLJI;
                    SmartOutputData smartOutputDataLJI2;
                    String label2;
                    Map<String, Float> map2;
                    String label3;
                    Map<String, Float> map3;
                    int i2;
                    float fFloatValue2;
                    float fFloatValue3;
                    C139G c139g;
                    long jCurrentTimeMillis = System.currentTimeMillis() - longRef.element;
                    if (smartOutputData != null) {
                        errorCode = smartOutputData.getErrorCode();
                    } else {
                        errorCode = -4;
                    }
                    if (smartOutputData != null) {
                        zSuccess = smartOutputData.success();
                    } else {
                        zSuccess = false;
                    }
                    String str = anonymousClass1394.LJI;
                    if (C139D.LIZ && (c139g = C139D.LIZLLL) != null) {
                        c139g.LJFF = errorCode;
                        c139g.LIZLLL = jCurrentTimeMillis;
                    }
                    AnonymousClass1394 anonymousClass13942 = anonymousClass1394;
                    int i3 = 2;
                    if (anonymousClass13942.LIZJ.taskMode == 2) {
                        if (smartOutputData != null) {
                            smartOutputDataLJI = smartOutputData.LJI("ohr_prediction_cur");
                            smartOutputDataLJI2 = smartOutputData.LJI("whr_prediction_cur");
                        } else {
                            smartOutputDataLJI = null;
                            smartOutputDataLJI2 = null;
                        }
                        AnonymousClass1394 anonymousClass13943 = anonymousClass1394;
                        if (smartOutputDataLJI != null) {
                            label2 = smartOutputDataLJI.getLabel();
                            map2 = smartOutputDataLJI.LIZIZ;
                        } else {
                            label2 = null;
                            map2 = null;
                        }
                        if (smartOutputDataLJI2 != null) {
                            label3 = smartOutputDataLJI2.getLabel();
                            map3 = smartOutputDataLJI2.LIZIZ;
                        } else {
                            label3 = null;
                            map3 = null;
                        }
                        anonymousClass13943.getClass();
                        SystemClock.uptimeMillis();
                        if (zSuccess && label2 != null && map2 != null && label3 != null && map3 != null) {
                            C139E c139e = new C139E(0);
                            C139E c139e2 = new C139E(0);
                            for (String str2 : map2.keySet()) {
                                if (Intrinsics.areEqual(str2, "left")) {
                                    i3 = 1;
                                } else if (!Intrinsics.areEqual(str2, "right")) {
                                    i3 = 0;
                                }
                                Float f = map2.get(str2);
                                if (f != null) {
                                    fFloatValue3 = f.floatValue();
                                } else {
                                    fFloatValue3 = 0.0f;
                                }
                                c139e.LIZ(new C139F(i3, str2, fFloatValue3));
                                i3 = 2;
                            }
                            for (String str3 : map3.keySet()) {
                                if (Intrinsics.areEqual(str3, "dry")) {
                                    i2 = 1;
                                } else if (Intrinsics.areEqual(str3, "wet")) {
                                    i2 = 2;
                                } else {
                                    i2 = 0;
                                }
                                Float f2 = map3.get(str3);
                                if (f2 != null) {
                                    fFloatValue2 = f2.floatValue();
                                } else {
                                    fFloatValue2 = 0.0f;
                                }
                                c139e2.LIZ(new C139F(i2, str3, fFloatValue2));
                            }
                            long jUptimeMillis = SystemClock.uptimeMillis();
                            C139F c139f = c139e.LIZIZ;
                            int i4 = c139f.LIZ;
                            float f3 = c139f.LIZJ;
                            C139F c139f2 = c139e2.LIZIZ;
                            C139D.LIZ(0, i4, f3, c139f2.LIZ, c139f2.LIZJ, jUptimeMillis);
                            Iterator it = ((ArrayList) c139e2.LIZJ).iterator();
                            while (it.hasNext()) {
                                c139e.LIZ((C139F) it.next());
                            }
                            C139I c139i = anonymousClass13943.LIZIZ;
                            if (c139i != null) {
                                c139i.LIZ(c139e);
                            }
                        } else {
                            C139D.LIZ(-1, 0, 0.0f, 0, 0.0f, SystemClock.uptimeMillis());
                        }
                    } else {
                        if (smartOutputData != null) {
                            label = smartOutputData.getLabel();
                            map = smartOutputData.LIZIZ;
                        } else {
                            label = null;
                            map = null;
                        }
                        SystemClock.uptimeMillis();
                        if (zSuccess && map != null && label != null) {
                            C139E c139e3 = new C139E(0);
                            for (String str4 : map.keySet()) {
                                if (Intrinsics.areEqual(str4, "left")) {
                                    i = 1;
                                } else if (Intrinsics.areEqual(str4, "right")) {
                                    i = 2;
                                } else {
                                    i = 0;
                                }
                                Float f4 = map.get(str4);
                                if (f4 != null) {
                                    fFloatValue = f4.floatValue();
                                } else {
                                    fFloatValue = 0.0f;
                                }
                                c139e3.LIZ(new C139F(i, str4, fFloatValue));
                            }
                            long jUptimeMillis2 = SystemClock.uptimeMillis();
                            C139F c139f3 = c139e3.LIZIZ;
                            C139D.LIZ(0, c139f3.LIZ, c139f3.LIZJ, 0, 0.0f, jUptimeMillis2);
                            C139I c139i2 = anonymousClass13942.LIZIZ;
                            if (c139i2 != null) {
                                c139i2.LIZ(c139e3);
                            }
                        } else {
                            C139D.LIZ(-1, 0, 0.0f, 0, 0.0f, SystemClock.uptimeMillis());
                        }
                    }
                    if (C00FZ.LIZ != 0) {
                        SmartOHRService smartOHRService = C1212510hY6.LIZ;
                        if (smartOHRService != null && (c959780ayTLJIIJ = smartOHRService.LJIIJ()) != null) {
                            fValueOf = Float.valueOf(c959780ayTLJIIJ.LIZ);
                            fValueOf2 = Float.valueOf(c959780ayTLJIIJ.LIZIZ);
                            fValueOf3 = Float.valueOf(c959780ayTLJIIJ.LIZJ);
                        } else {
                            fValueOf = null;
                            fValueOf2 = null;
                            fValueOf3 = null;
                        }
                        PitayaFeatureCenterService.Companion.getClass();
                        C199947135a.LIZ.onSlideSpeedUpdate(fValueOf, fValueOf2, fValueOf3);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("slide speed velocity=");
                        sb.append(fValueOf);
                        sb.append(" slide speed velocityX=");
                        sb.append(fValueOf2);
                        sb.append(" slide speed velocityY=");
                        sb.append(fValueOf3);
                        StringBuilderCache.release(sb);
                    }
                }
            });
            ConcurrentHashSet<C139A> concurrentHashSet = SmartOHRServiceImpl.LJIIL;
            if (concurrentHashSet != null) {
                Iterator<C139A> it = concurrentHashSet.iterator();
                while (it.hasNext()) {
                    it.next().LIZ(longRef.element, fArr);
                }
            }
        }
    }
}
