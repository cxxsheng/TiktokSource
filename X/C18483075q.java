package X;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.math.BigDecimal;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.075q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C18483075q implements C1GPB {
    public final DataCenter LIZ;
    public final View LIZIZ;
    public final InterfaceC1162204Zt<Boolean> LIZJ;
    public final Map<String, String> LIZLLL;
    public Map<String, Float> LJ;
    public int LJFF;
    public Long LJI;

    public final Map<String, Float> LJ() {
        return MapsKt__MapsKt.mapOf(TuplesKt.to("scale", Float.valueOf(this.LIZIZ.getScaleX())), TuplesKt.to("translationX", Float.valueOf(this.LIZIZ.getTranslationX())), TuplesKt.to("translationY", Float.valueOf(this.LIZIZ.getTranslationY())));
    }

    @Override // X.C1GPB
    public final void LIZIZ(Function1 sp, boolean z) {
        Intrinsics.checkNotNullParameter(sp, "sp");
        InterfaceC1162204Zt<Boolean> interfaceC1162204Zt = this.LIZJ;
        if (interfaceC1162204Zt != null) {
            interfaceC1162204Zt.setValue(Boolean.valueOf(z));
        }
    }

    @Override // X.C1GPB
    public final boolean LIZJ(String resetType, Function1<? super String, Boolean> sp) {
        Intrinsics.checkNotNullParameter(resetType, "resetType");
        Intrinsics.checkNotNullParameter(sp, "sp");
        Map<String, Float> mapLJ = LJ();
        boolean zBooleanValue = sp.invoke(resetType).booleanValue();
        if (!zBooleanValue) {
            return false;
        }
        LJI(resetType, mapLJ);
        return zBooleanValue;
    }

    public final Map<String, Float> LIZLLL(Map<String, Float> map, Map<String, Float> map2) {
        float fFloatValue;
        float fFloatValue2;
        float fFloatValue3;
        float fFloatValue4;
        Float f = map.get("translationX");
        float fFloatValue5 = 0.0f;
        Float fValueOf = Float.valueOf(0.0f);
        if (f != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        Float f2 = map.get("translationY");
        if (f2 != null) {
            fFloatValue2 = f2.floatValue();
        } else {
            fFloatValue2 = 0.0f;
        }
        Float f3 = map.get("scale");
        float fFloatValue6 = 1.0f;
        if (f3 != null) {
            fFloatValue3 = f3.floatValue();
        } else {
            fFloatValue3 = 1.0f;
        }
        if (map2 != null) {
            Float f4 = map2.get("translationX");
            if (f4 != null) {
                fFloatValue4 = f4.floatValue();
            } else {
                fFloatValue4 = 0.0f;
            }
            fFloatValue = fFloatValue4 - fFloatValue;
            Float f5 = map2.get("translationY");
            if (f5 != null) {
                fFloatValue5 = f5.floatValue();
            }
            fFloatValue2 = fFloatValue5 - fFloatValue2;
            Float f6 = map2.get("scale");
            if (f6 != null) {
                fFloatValue6 = f6.floatValue();
            }
            fFloatValue3 = fFloatValue6;
        }
        try {
            return MapsKt__MapsKt.mapOf(TuplesKt.to("x", Float.valueOf((fFloatValue / fFloatValue3) / this.LIZIZ.getWidth())), TuplesKt.to("y", Float.valueOf((fFloatValue2 / fFloatValue3) / this.LIZIZ.getHeight())));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.ch.vs.ges.vsg2", "gmovdis5", "java/lang/Throwable", ProfileManager.VERSION);
            ALogger.e("getMoveDistance", th);
            return MapsKt__MapsKt.mapOf(TuplesKt.to("x", fValueOf), TuplesKt.to("y", fValueOf));
        }
    }

    public final void LJFF(Map<String, Float> map, Map<String, Float> map2) {
        float fFloatValue;
        Object objValueOf;
        Object objValueOf2;
        Long l = this.LJI;
        long jLongValue = 0;
        if (l != null && l.longValue() > 0) {
            Map<String, Float> mapLIZLLL = LIZLLL(map, map2);
            DataCenter dataCenter = this.LIZ;
            Pair[] pairArr = new Pair[4];
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long l2 = this.LJI;
            if (l2 != null) {
                jLongValue = l2.longValue();
            }
            pairArr[0] = TuplesKt.to("enlarge_duartion", String.valueOf(jCurrentTimeMillis - jLongValue));
            Float f = map.get("scale");
            if (f != null) {
                fFloatValue = f.floatValue();
            } else {
                fFloatValue = 1.0f;
            }
            pairArr[1] = TuplesKt.to("previous_enlarge_ratio", String.valueOf(Math.abs(fFloatValue)));
            Float f2 = mapLIZLLL.get("x");
            if (f2 != null) {
                objValueOf = new BigDecimal(String.valueOf(f2.floatValue()));
            } else {
                objValueOf = Float.valueOf(0.0f);
            }
            pairArr[2] = TuplesKt.to("move_distance_x", objValueOf.toString());
            Float f3 = mapLIZLLL.get("y");
            if (f3 != null) {
                objValueOf2 = new BigDecimal(String.valueOf(f3.floatValue()));
            } else {
                objValueOf2 = Float.valueOf(0.0f);
            }
            pairArr[3] = TuplesKt.to("move_distance_y", objValueOf2.toString());
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            mapMutableMapOf.putAll(this.LIZLLL);
            LJII(dataCenter, "livesdk_vs_enlarge_duration", mapMutableMapOf);
            this.LJI = Long.valueOf(System.currentTimeMillis());
            return;
        }
        this.LJI = Long.valueOf(System.currentTimeMillis());
    }

    public final void LJI(String str, Map<String, Float> map) {
        float fFloatValue;
        Object objValueOf;
        Object objValueOf2;
        if (map.hashCode() == this.LJFF) {
            return;
        }
        Map<String, Float> mapLIZLLL = LIZLLL(map, null);
        DataCenter dataCenter = this.LIZ;
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("restore_type", str);
        Float f = map.get("scale");
        if (f != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        pairArr[1] = TuplesKt.to("previous_enlarge_ratio", String.valueOf(Math.abs(fFloatValue)));
        Float f2 = mapLIZLLL.get("x");
        if (f2 != null) {
            objValueOf = new BigDecimal(String.valueOf(f2.floatValue()));
        } else {
            objValueOf = Float.valueOf(0.0f);
        }
        pairArr[2] = TuplesKt.to("move_distance_x", objValueOf.toString());
        Float f3 = mapLIZLLL.get("y");
        if (f3 != null) {
            objValueOf2 = new BigDecimal(String.valueOf(f3.floatValue()));
        } else {
            objValueOf2 = Float.valueOf(0.0f);
        }
        pairArr[3] = TuplesKt.to("move_distance_y", objValueOf2.toString());
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        mapMutableMapOf.putAll(this.LIZLLL);
        LJII(dataCenter, "livesdk_vs_enlarge_restore", mapMutableMapOf);
        LJFF(map, null);
    }

    @Override // X.C1GPB
    public final boolean LIZ(MotionEvent event, Function1<? super MotionEvent, Boolean> sp) {
        Float f;
        Object objValueOf;
        Object objValueOf2;
        float fFloatValue;
        Float f2;
        Float f3;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(sp, "sp");
        if (event.getAction() == 0) {
            this.LJ = LJ();
            return sp.invoke(event).booleanValue();
        }
        float fFloatValue2 = 1.0f;
        if (event.getAction() != 1 && event.getAction() != 3) {
            boolean zBooleanValue = sp.invoke(event).booleanValue();
            Map<String, Float> mapLJ = LJ();
            Float f4 = this.LJ.get("scale");
            if ((f4 == null || f4.floatValue() >= 1.0f) && (((f2 = mapLJ.get("scale")) == null || f2.floatValue() >= 1.0f) && (f3 = this.LJ.get("scale")) != null && f3.floatValue() != 1.0f)) {
                Float f5 = mapLJ.get("scale");
                if (f5 == null || f5.floatValue() == 1.0f) {
                    LJI("finger", this.LJ);
                    this.LJFF = this.LJ.hashCode();
                    return zBooleanValue;
                }
                return zBooleanValue;
            }
            return zBooleanValue;
        }
        boolean zBooleanValue2 = sp.invoke(event).booleanValue();
        Map<String, Float> mapLJ2 = LJ();
        Float f6 = this.LJ.get("scale");
        if ((f6 != null && f6.floatValue() < 1.0f) || (((f = mapLJ2.get("scale")) != null && f.floatValue() < 1.0f) || (Intrinsics.areEqual(this.LJ.get("scale"), 1.0f) && Intrinsics.areEqual(mapLJ2.get("scale"), 1.0f)))) {
            return zBooleanValue2;
        }
        if (!Intrinsics.areEqual(mapLJ2.get("scale"), this.LJ.get("scale"))) {
            if (Intrinsics.areEqual(mapLJ2.get("scale"), 1.0f)) {
                LJI("finger", this.LJ);
                return zBooleanValue2;
            }
            Map<String, Float> map = this.LJ;
            DataCenter dataCenter = this.LIZ;
            Pair[] pairArr = new Pair[1];
            Float f7 = mapLJ2.get("scale");
            if (f7 != null) {
                fFloatValue = f7.floatValue();
            } else {
                fFloatValue = 1.0f;
            }
            pairArr[0] = TuplesKt.to("enlarge_ratio", String.valueOf(Math.abs(fFloatValue)));
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            mapMutableMapOf.putAll(this.LIZLLL);
            LJII(dataCenter, "livesdk_vs_enlarge", mapMutableMapOf);
            if (!Intrinsics.areEqual(map.get("scale"), 1.0f)) {
                LJFF(map, mapLJ2);
                return zBooleanValue2;
            }
            this.LJI = Long.valueOf(System.currentTimeMillis());
            return zBooleanValue2;
        }
        if (!Intrinsics.areEqual(mapLJ2.get("translationX"), this.LJ.get("translationX")) || !Intrinsics.areEqual(mapLJ2.get("translationY"), this.LJ.get("translationY"))) {
            Map<String, Float> map2 = this.LJ;
            Map<String, Float> mapLIZLLL = LIZLLL(map2, mapLJ2);
            DataCenter dataCenter2 = this.LIZ;
            Pair[] pairArr2 = new Pair[3];
            Float f8 = mapLJ2.get("scale");
            if (f8 != null) {
                fFloatValue2 = f8.floatValue();
            }
            pairArr2[0] = TuplesKt.to("enlarge_ratio", String.valueOf(Math.abs(fFloatValue2)));
            Float f9 = mapLIZLLL.get("x");
            if (f9 != null) {
                objValueOf = new BigDecimal(String.valueOf(f9.floatValue()));
            } else {
                objValueOf = Float.valueOf(0.0f);
            }
            pairArr2[1] = TuplesKt.to("move_distance_x", objValueOf.toString());
            Float f10 = mapLIZLLL.get("y");
            if (f10 != null) {
                objValueOf2 = new BigDecimal(String.valueOf(f10.floatValue()));
            } else {
                objValueOf2 = Float.valueOf(0.0f);
            }
            pairArr2[2] = TuplesKt.to("move_distance_y", objValueOf2.toString());
            Map mapMutableMapOf2 = MapsKt__MapsKt.mutableMapOf(pairArr2);
            mapMutableMapOf2.putAll(this.LIZLLL);
            LJII(dataCenter2, "livesdk_vs_enlarge_move", mapMutableMapOf2);
            LJFF(map2, mapLJ2);
            return zBooleanValue2;
        }
        return zBooleanValue2;
    }

    public C18483075q(DataCenter dataCenter, View targetView, InterfaceC1162204Zt<Boolean> interfaceC1162204Zt) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        this.LIZ = dataCenter;
        this.LIZIZ = targetView;
        this.LIZJ = interfaceC1162204Zt;
        Map<String, String> mapLIZLLL = AnonymousClass0701.LJIIJJI().LIZLLL(dataCenter);
        this.LIZLLL = mapLIZLLL;
        mapLIZLLL.put("vs_screen_type", "landscape");
        this.LJ = MapsKt__MapsKt.emptyMap();
        this.LJFF = -1;
        this.LJI = 0L;
    }

    public static void LJII(DataCenter dataCenter, String str, Map map) {
        ReplayDataContext.Q.getClass();
        if (C1704406f9.LIZIZ(dataCenter) == null) {
            map.put("is_replay", "0");
            AnonymousClass0701.LJIIJJI().sendLog(str, map, IRoom.class);
        } else {
            map.put("is_replay", ProfileManager.VERSION);
            C1721806hx.LIZ(dataCenter).LJ(str, map, new Object[0]);
        }
    }
}
