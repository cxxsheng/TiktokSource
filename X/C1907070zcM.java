package X;

import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zcM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1907070zcM {
    public static final Field LJIILL;
    public static final Field LJIILLIIL;
    public static final Class<?> LJIIZILJ;
    public static final Field LJIJ;
    public static final Field LJIJI;
    public static final Field LJIJJ;
    public static final Field LJIJJLI;
    public static final Class<?> LJIL;
    public boolean LIZ;
    public Integer LIZJ;
    public Float LIZLLL;
    public Function0<Boolean> LJIIIIZZ;
    public Function1<? super String, Unit> LJIIIZ;
    public C1001060c33 LJIIJ;
    public boolean LJIIL;
    public boolean LJIILJJIL;
    public List<Rect> LIZIZ = CollectionsKt__CollectionsKt.emptyList();
    public final HashMap<String, String> LJ = new HashMap<>();
    public int LJFF = 3;
    public String LJI = "";
    public String LJII = "operation_on_poi_detail";
    public String LJIIJJI = "other";
    public final String LJIILIIL = "click_on_poi_detail";

    public final void LJI() {
        try {
            Function0<Boolean> function0 = this.LJIIIIZZ;
            if ((function0 != null && !function0.invoke().booleanValue()) || this.LIZ || this.LJI.length() == 0 || this.LJ.isEmpty()) {
                return;
            }
            this.LIZ = true;
            this.LJ.put("operation_type", this.LJI);
            C1001060c33 c1001060c33 = this.LJIIJ;
            if (c1001060c33 != null) {
                c1001060c33.LIZ(this.LJII, this.LJ);
            } else {
                C1002310c54.LIZJ(this.LJII, this.LJ);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.mob.pag4", "trm", "java/lang/Throwable", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(th);
        }
    }

    static {
        Object objCreateFailure;
        Object objCreateFailure2;
        Object objCreateFailure3;
        Object declaredField;
        Object objCreateFailure4;
        Object objCreateFailure5;
        Object objCreateFailure6;
        Object objCreateFailure7;
        try {
            objCreateFailure = ViewGroup.class.getDeclaredField("mFirstTouchTarget");
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.mob.pag4", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        Object obj = null;
        if (thM1869exceptionOrNullimpl != null) {
            CrashlyticsWrapper.logException(thM1869exceptionOrNullimpl);
            objCreateFailure = null;
        }
        LJIILL = (Field) objCreateFailure;
        try {
            objCreateFailure2 = View.class.getDeclaredField("mListenerInfo");
            Result.m1866constructorimpl(objCreateFailure2);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.p.mob.pag4", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure2 = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure2);
        }
        Throwable thM1869exceptionOrNullimpl2 = Result.m1869exceptionOrNullimpl(objCreateFailure2);
        if (thM1869exceptionOrNullimpl2 != null) {
            CrashlyticsWrapper.logException(thM1869exceptionOrNullimpl2);
            objCreateFailure2 = null;
        }
        LJIILLIIL = (Field) objCreateFailure2;
        try {
            objCreateFailure3 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.View$ListenerInfo");
            Result.m1866constructorimpl(objCreateFailure3);
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.p.mob.pag4", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure3 = ResultKt.createFailure(th3);
            Result.m1866constructorimpl(objCreateFailure3);
        }
        Throwable thM1869exceptionOrNullimpl3 = Result.m1869exceptionOrNullimpl(objCreateFailure3);
        if (thM1869exceptionOrNullimpl3 != null) {
            CrashlyticsWrapper.logException(thM1869exceptionOrNullimpl3);
            objCreateFailure3 = null;
        }
        Class<?> cls = (Class) objCreateFailure3;
        LJIIZILJ = cls;
        if (cls == null) {
            declaredField = null;
        } else {
            try {
                declaredField = cls.getDeclaredField("mOnTouchListener");
            } catch (Throwable th4) {
                CatcherTrace.reportThrowable(th4, "c.s.a.u.aw.p.mob.pag4", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
                declaredField = ResultKt.createFailure(th4);
                Result.m1866constructorimpl(declaredField);
            }
        }
        Result.m1866constructorimpl(declaredField);
        Throwable thM1869exceptionOrNullimpl4 = Result.m1869exceptionOrNullimpl(declaredField);
        if (thM1869exceptionOrNullimpl4 != null) {
            CrashlyticsWrapper.logException(thM1869exceptionOrNullimpl4);
            declaredField = null;
        }
        LJIJ = (Field) declaredField;
        try {
            Class<?> cls2 = LJIIZILJ;
            if (cls2 != null) {
                objCreateFailure4 = cls2.getDeclaredField("mOnClickListener");
            } else {
                objCreateFailure4 = null;
            }
            Result.m1866constructorimpl(objCreateFailure4);
        } catch (Throwable th5) {
            CatcherTrace.reportThrowable(th5, "c.s.a.u.aw.p.mob.pag4", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure4 = ResultKt.createFailure(th5);
            Result.m1866constructorimpl(objCreateFailure4);
        }
        Throwable thM1869exceptionOrNullimpl5 = Result.m1869exceptionOrNullimpl(objCreateFailure4);
        if (thM1869exceptionOrNullimpl5 != null) {
            CrashlyticsWrapper.logException(thM1869exceptionOrNullimpl5);
            objCreateFailure4 = null;
        }
        LJIJI = (Field) objCreateFailure4;
        try {
            Class<?> cls3 = LJIIZILJ;
            if (cls3 != null) {
                objCreateFailure5 = cls3.getDeclaredField("mOnLongClickListener");
            } else {
                objCreateFailure5 = null;
            }
            Result.m1866constructorimpl(objCreateFailure5);
        } catch (Throwable th6) {
            CatcherTrace.reportThrowable(th6, "c.s.a.u.aw.p.mob.pag4", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure5 = ResultKt.createFailure(th6);
            Result.m1866constructorimpl(objCreateFailure5);
        }
        Throwable thM1869exceptionOrNullimpl6 = Result.m1869exceptionOrNullimpl(objCreateFailure5);
        if (thM1869exceptionOrNullimpl6 != null) {
            CrashlyticsWrapper.logException(thM1869exceptionOrNullimpl6);
            objCreateFailure5 = null;
        }
        LJIJJ = (Field) objCreateFailure5;
        try {
            objCreateFailure6 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.ViewGroup$TouchTarget").getDeclaredField("child");
            Result.m1866constructorimpl(objCreateFailure6);
        } catch (Throwable th7) {
            CatcherTrace.reportThrowable(th7, "c.s.a.u.aw.p.mob.pag4", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure6 = ResultKt.createFailure(th7);
            Result.m1866constructorimpl(objCreateFailure6);
        }
        Throwable thM1869exceptionOrNullimpl7 = Result.m1869exceptionOrNullimpl(objCreateFailure6);
        if (thM1869exceptionOrNullimpl7 != null) {
            CrashlyticsWrapper.logException(thM1869exceptionOrNullimpl7);
            objCreateFailure6 = null;
        }
        LJIJJLI = (Field) objCreateFailure6;
        try {
            objCreateFailure7 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.lynx.tasm.LynxView");
            Result.m1866constructorimpl(objCreateFailure7);
        } catch (Throwable th8) {
            CatcherTrace.reportThrowable(th8, "c.s.a.u.aw.p.mob.pag4", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure7 = ResultKt.createFailure(th8);
            Result.m1866constructorimpl(objCreateFailure7);
        }
        Throwable thM1869exceptionOrNullimpl8 = Result.m1869exceptionOrNullimpl(objCreateFailure7);
        if (thM1869exceptionOrNullimpl8 == null) {
            obj = objCreateFailure7;
        } else {
            CrashlyticsWrapper.logException(thM1869exceptionOrNullimpl8);
        }
        LJIL = (Class) obj;
    }

    public static Object LIZIZ(Object obj) {
        Object obj2 = null;
        try {
            Field field = LJIILL;
            if (field != null) {
                field.setAccessible(true);
            }
            if (field == null) {
                return null;
            }
            obj2 = field.get(obj);
            return obj2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.mob.pag4", "gtotar", "java/lang/Throwable", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(th);
            return obj2;
        }
    }

    public final void LJFF(String str) {
        if (this.LJI.length() == 0) {
            this.LJI = str;
        }
        LJI();
        Function1<? super String, Unit> function1 = this.LJIIIZ;
        if (function1 != null) {
            function1.invoke(str);
        }
    }

    public static Object LIZJ(Object obj) {
        Object obj2;
        Object objLIZIZ;
        try {
            Field field = LJIJJLI;
            if (field != null) {
                field.setAccessible(true);
            }
            if (field == null) {
                obj2 = null;
            } else {
                obj2 = field.get(obj);
            }
            if ((obj2 instanceof ViewGroup) && (objLIZIZ = LIZIZ(obj2)) != null) {
                return LIZJ(objLIZIZ);
            }
            return obj2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.mob.pag4", "gtov", "java/lang/Throwable", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(th);
            return null;
        }
    }

    public static boolean LIZLLL(Object obj) {
        Object obj2;
        try {
            Field field = LJIILLIIL;
            if (field != null) {
                field.setAccessible(true);
                if (field != null && (obj2 = field.get(obj)) != null) {
                    Field field2 = LJIJ;
                    if (field2 != null) {
                        field2.setAccessible(true);
                        if (field2.get(obj2) != null) {
                            return true;
                        }
                    }
                    Field field3 = LJIJI;
                    if (field3 != null) {
                        field3.setAccessible(true);
                        if (field3.get(obj2) != null) {
                            return true;
                        }
                    }
                    Field field4 = LJIJJ;
                    if (field4 != null) {
                        field4.setAccessible(true);
                        if (field4.get(obj2) != null) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.mob.pag4", "halis", "java/lang/Throwable", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(th);
            return false;
        }
    }

    public final void LIZ(Window window, MotionEvent ev) {
        Class<?> cls;
        Float f;
        Intrinsics.checkNotNullParameter(window, "window");
        Intrinsics.checkNotNullParameter(ev, "ev");
        try {
            int action = ev.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action == 2 && (f = this.LIZLLL) != null) {
                        float fFloatValue = f.floatValue();
                        Integer num = this.LIZJ;
                        if (num != null) {
                            int iIntValue = num.intValue();
                            int i = this.LJFF;
                            if (i != 1) {
                                if (i != 2) {
                                    if (i == 3 && Math.abs(ev.getRawY() - fFloatValue) >= iIntValue) {
                                        LJFF("scroll");
                                        return;
                                    }
                                    return;
                                }
                                if (ev.getRawY() - fFloatValue >= iIntValue) {
                                    LJFF("scroll");
                                    return;
                                }
                                return;
                            }
                            if (ev.getRawY() - fFloatValue <= (-iIntValue)) {
                                LJFF("scroll");
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                Iterator<T> it = this.LIZIZ.iterator();
                while (it.hasNext()) {
                    if (((Rect) it.next()).contains((int) ev.getRawX(), (int) ev.getRawY())) {
                        return;
                    }
                }
                Float f2 = this.LIZLLL;
                if (f2 == null) {
                    return;
                }
                float fFloatValue2 = f2.floatValue();
                if (this.LIZJ != null) {
                    if (Math.abs(ev.getRawY() - fFloatValue2) >= r0.intValue()) {
                        this.LIZLLL = null;
                        return;
                    }
                }
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "getDecorView(...)");
                Object objLIZIZ = LIZIZ(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
                if (objLIZIZ != null) {
                    if (this.LJIILJJIL && !this.LJIIL && !this.LJ.isEmpty()) {
                        this.LJIIL = true;
                        C1001060c33 c1001060c33 = this.LJIIJ;
                        if (c1001060c33 != null) {
                            c1001060c33.LIZ(this.LJIILIIL, this.LJ);
                        } else {
                            C1002310c54.LIZJ(this.LJIILIIL, this.LJ);
                        }
                    }
                    Object objLIZJ = LIZJ(objLIZIZ);
                    if (objLIZJ != null && (objLIZJ instanceof ViewGroup) && (cls = LJIL) != null && !cls.isInstance(objLIZJ) && !LIZLLL(objLIZJ)) {
                        String str = this.LJIIJJI;
                        if (str == null) {
                            str = "other";
                        }
                        LJFF(str);
                        return;
                    }
                    LJFF("click");
                    return;
                }
                return;
            }
            this.LIZLLL = Float.valueOf(ev.getRawY());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.mob.pag4", "dis2toe", "java/lang/Throwable", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(th);
        }
    }

    public static void LJ(C1907070zcM c1907070zcM, Context context, List rects, int i, String eventName, Function0 function0, Function1 function1, C1001060c33 c1001060c33, String str, boolean z, int i2) {
        if ((i2 & 4) != 0) {
            i = 3;
        }
        if ((i2 & 8) != 0) {
            eventName = "operation_on_poi_detail";
        }
        if ((i2 & 32) != 0) {
            function0 = null;
        }
        if ((i2 & 64) != 0) {
            function1 = null;
        }
        if ((i2 & 128) != 0) {
            c1001060c33 = null;
        }
        if ((i2 & 256) != 0) {
            str = "other";
        }
        if ((i2 & 512) != 0) {
            z = false;
        }
        c1907070zcM.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rects, "rects");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        c1907070zcM.LIZIZ = rects;
        c1907070zcM.LIZJ = Integer.valueOf(ViewConfiguration.get(context).getScaledTouchSlop());
        c1907070zcM.LJFF = i;
        c1907070zcM.LJII = eventName;
        c1907070zcM.LJIIIIZZ = function0;
        c1907070zcM.LJIIIZ = function1;
        c1907070zcM.LJIIJ = c1001060c33;
        c1907070zcM.LJIIJJI = str;
        c1907070zcM.LJIILJJIL = z;
    }
}
