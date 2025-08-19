package X;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zcO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1907090zcO {
    public static final Field LJIILLIIL;
    public static final Field LJIIZILJ;
    public static final Class<?> LJIJ;
    public static final Field LJIJI;
    public static final Field LJIJJ;
    public static final Field LJIJJLI;
    public static final Field LJIL;
    public static final Class<?> LJJ;
    public boolean LIZ;
    public Integer LIZJ;
    public Float LIZLLL;
    public Function0<Boolean> LJIIIZ;
    public Function1<? super String, Unit> LJIIJ;
    public C1015720cQh LJIIJJI;
    public boolean LJIILIIL;
    public boolean LJIILL;
    public List<Rect> LIZIZ = CollectionsKt__CollectionsKt.emptyList();
    public final HashMap<String, String> LJ = new HashMap<>();
    public int LJFF = 3;
    public String LJI = "";
    public String LJII = "";
    public String LJIIIIZZ = "operation_on_poi_detail";
    public String LJIIL = "other";
    public final String LJIILJJIL = "click_on_poi_detail";

    public final void LJI() {
        try {
            Function0<Boolean> function0 = this.LJIIIZ;
            if ((function0 != null && !function0.invoke().booleanValue()) || this.LIZ || this.LJI.length() == 0 || this.LJ.isEmpty()) {
                return;
            }
            this.LIZ = true;
            this.LJ.put("operation_type", this.LJI);
            this.LJ.put("click_node_tag", this.LJII);
            C1015720cQh c1015720cQh = this.LJIIJJI;
            if (c1015720cQh != null) {
                c1015720cQh.LIZ(this.LJIIIIZZ, this.LJ);
                if (Unit.INSTANCE != null) {
                    return;
                }
            }
            C1015280cPz.LIZJ(this.LJIIIIZZ, this.LJ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.biz.com.ope12.pag4", "trm", "java/lang/Throwable", ProfileManager.VERSION);
            HostServiceUtilsKt.LIZ().LIZ(th);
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
            CatcherTrace.reportThrowable(th, "c.b.lo.biz.com.ope12.pag4", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        Object obj = null;
        if (thM1869exceptionOrNullimpl != null) {
            HostServiceUtilsKt.LIZ().LIZ(thM1869exceptionOrNullimpl);
            objCreateFailure = null;
        }
        LJIILLIIL = (Field) objCreateFailure;
        try {
            objCreateFailure2 = View.class.getDeclaredField("mListenerInfo");
            Result.m1866constructorimpl(objCreateFailure2);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.lo.biz.com.ope12.pag4", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure2 = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure2);
        }
        Throwable thM1869exceptionOrNullimpl2 = Result.m1869exceptionOrNullimpl(objCreateFailure2);
        if (thM1869exceptionOrNullimpl2 != null) {
            HostServiceUtilsKt.LIZ().LIZ(thM1869exceptionOrNullimpl2);
            objCreateFailure2 = null;
        }
        LJIIZILJ = (Field) objCreateFailure2;
        try {
            objCreateFailure3 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.View$ListenerInfo");
            Result.m1866constructorimpl(objCreateFailure3);
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.b.lo.biz.com.ope12.pag4", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure3 = ResultKt.createFailure(th3);
            Result.m1866constructorimpl(objCreateFailure3);
        }
        Throwable thM1869exceptionOrNullimpl3 = Result.m1869exceptionOrNullimpl(objCreateFailure3);
        if (thM1869exceptionOrNullimpl3 != null) {
            HostServiceUtilsKt.LIZ().LIZ(thM1869exceptionOrNullimpl3);
            objCreateFailure3 = null;
        }
        Class<?> cls = (Class) objCreateFailure3;
        LJIJ = cls;
        if (cls == null) {
            declaredField = null;
        } else {
            try {
                declaredField = cls.getDeclaredField("mOnTouchListener");
            } catch (Throwable th4) {
                CatcherTrace.reportThrowable(th4, "c.b.lo.biz.com.ope12.pag4", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
                declaredField = ResultKt.createFailure(th4);
                Result.m1866constructorimpl(declaredField);
            }
        }
        Result.m1866constructorimpl(declaredField);
        Throwable thM1869exceptionOrNullimpl4 = Result.m1869exceptionOrNullimpl(declaredField);
        if (thM1869exceptionOrNullimpl4 != null) {
            HostServiceUtilsKt.LIZ().LIZ(thM1869exceptionOrNullimpl4);
            declaredField = null;
        }
        LJIJI = (Field) declaredField;
        try {
            Class<?> cls2 = LJIJ;
            if (cls2 != null) {
                objCreateFailure4 = cls2.getDeclaredField("mOnClickListener");
            } else {
                objCreateFailure4 = null;
            }
            Result.m1866constructorimpl(objCreateFailure4);
        } catch (Throwable th5) {
            CatcherTrace.reportThrowable(th5, "c.b.lo.biz.com.ope12.pag4", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure4 = ResultKt.createFailure(th5);
            Result.m1866constructorimpl(objCreateFailure4);
        }
        Throwable thM1869exceptionOrNullimpl5 = Result.m1869exceptionOrNullimpl(objCreateFailure4);
        if (thM1869exceptionOrNullimpl5 != null) {
            HostServiceUtilsKt.LIZ().LIZ(thM1869exceptionOrNullimpl5);
            objCreateFailure4 = null;
        }
        LJIJJ = (Field) objCreateFailure4;
        try {
            Class<?> cls3 = LJIJ;
            if (cls3 != null) {
                objCreateFailure5 = cls3.getDeclaredField("mOnLongClickListener");
            } else {
                objCreateFailure5 = null;
            }
            Result.m1866constructorimpl(objCreateFailure5);
        } catch (Throwable th6) {
            CatcherTrace.reportThrowable(th6, "c.b.lo.biz.com.ope12.pag4", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure5 = ResultKt.createFailure(th6);
            Result.m1866constructorimpl(objCreateFailure5);
        }
        Throwable thM1869exceptionOrNullimpl6 = Result.m1869exceptionOrNullimpl(objCreateFailure5);
        if (thM1869exceptionOrNullimpl6 != null) {
            HostServiceUtilsKt.LIZ().LIZ(thM1869exceptionOrNullimpl6);
            objCreateFailure5 = null;
        }
        LJIJJLI = (Field) objCreateFailure5;
        try {
            objCreateFailure6 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.ViewGroup$TouchTarget").getDeclaredField("child");
            Result.m1866constructorimpl(objCreateFailure6);
        } catch (Throwable th7) {
            CatcherTrace.reportThrowable(th7, "c.b.lo.biz.com.ope12.pag4", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure6 = ResultKt.createFailure(th7);
            Result.m1866constructorimpl(objCreateFailure6);
        }
        Throwable thM1869exceptionOrNullimpl7 = Result.m1869exceptionOrNullimpl(objCreateFailure6);
        if (thM1869exceptionOrNullimpl7 != null) {
            HostServiceUtilsKt.LIZ().LIZ(thM1869exceptionOrNullimpl7);
            objCreateFailure6 = null;
        }
        LJIL = (Field) objCreateFailure6;
        try {
            objCreateFailure7 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.lynx.tasm.LynxView");
            Result.m1866constructorimpl(objCreateFailure7);
        } catch (Throwable th8) {
            CatcherTrace.reportThrowable(th8, "c.b.lo.biz.com.ope12.pag4", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure7 = ResultKt.createFailure(th8);
            Result.m1866constructorimpl(objCreateFailure7);
        }
        Throwable thM1869exceptionOrNullimpl8 = Result.m1869exceptionOrNullimpl(objCreateFailure7);
        if (thM1869exceptionOrNullimpl8 == null) {
            obj = objCreateFailure7;
        } else {
            HostServiceUtilsKt.LIZ().LIZ(thM1869exceptionOrNullimpl8);
        }
        LJJ = (Class) obj;
    }

    public final void LJFF(String str) {
        if (this.LJI.length() == 0) {
            this.LJI = str;
        }
        LJI();
        Function1<? super String, Unit> function1 = this.LJIIJ;
        if (function1 != null) {
            function1.invoke(str);
        }
    }

    public static Object LIZIZ(Object obj) {
        Object obj2 = null;
        try {
            Field field = LJIILLIIL;
            if (field != null) {
                field.setAccessible(true);
            }
            if (field == null) {
                return null;
            }
            obj2 = field.get(obj);
            return obj2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.biz.com.ope12.pag4", "gtotar", "java/lang/Throwable", ProfileManager.VERSION);
            HostServiceUtilsKt.LIZ().LIZ(th);
            return obj2;
        }
    }

    public static Object LIZJ(Object obj) {
        Object obj2;
        Object objLIZIZ;
        try {
            Field field = LJIL;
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
            CatcherTrace.reportThrowable(th, "c.b.lo.biz.com.ope12.pag4", "gtov", "java/lang/Throwable", ProfileManager.VERSION);
            HostServiceUtilsKt.LIZ().LIZ(th);
            return null;
        }
    }

    public static boolean LIZLLL(Object obj) {
        Object obj2;
        try {
            Field field = LJIIZILJ;
            if (field != null) {
                field.setAccessible(true);
                if (field != null && (obj2 = field.get(obj)) != null) {
                    Field field2 = LJIJI;
                    if (field2 != null) {
                        field2.setAccessible(true);
                        if (field2.get(obj2) != null) {
                            return true;
                        }
                    }
                    Field field3 = LJIJJ;
                    if (field3 != null) {
                        field3.setAccessible(true);
                        if (field3.get(obj2) != null) {
                            return true;
                        }
                    }
                    Field field4 = LJIJJLI;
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
            CatcherTrace.reportThrowable(th, "c.b.lo.biz.com.ope12.pag4", "halis", "java/lang/Throwable", ProfileManager.VERSION);
            HostServiceUtilsKt.LIZ().LIZ(th);
            return false;
        }
    }

    public static BaseDitoView LIZ(View view, float f, float f2, int[] iArr) {
        if (view.getVisibility() != 0) {
            return null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        int width = view.getWidth() + i;
        int height = view.getHeight() + i2;
        if (f >= i && f <= width && f2 >= i2 && f2 <= height) {
            if (view instanceof BaseDitoView) {
                return (BaseDitoView) view;
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int childCount = viewGroup.getChildCount() - 1; -1 < childCount; childCount--) {
                    View childView = viewGroup.getChildAt(childCount);
                    Intrinsics.checkNotNullExpressionValue(childView, "childView");
                    BaseDitoView baseDitoViewLIZ = LIZ(childView, f, f2, iArr);
                    if (baseDitoViewLIZ != null) {
                        return baseDitoViewLIZ;
                    }
                }
            }
        }
        return null;
    }

    public static void LJ(C1907090zcO c1907090zcO, Context context, List rects, int i, String eventName, Function0 function0, Function1 function1, C1015720cQh c1015720cQh, boolean z) {
        c1907090zcO.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rects, "rects");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        c1907090zcO.LIZIZ = rects;
        c1907090zcO.LIZJ = Integer.valueOf(ViewConfiguration.get(context).getScaledTouchSlop());
        c1907090zcO.LJFF = i;
        c1907090zcO.LJIIIIZZ = eventName;
        c1907090zcO.LJIIIZ = function0;
        c1907090zcO.LJIIJ = function1;
        c1907090zcO.LJIIJJI = c1015720cQh;
        c1907090zcO.LJIIL = "other";
        c1907090zcO.LJIILL = z;
    }
}
