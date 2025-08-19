package X;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Efw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2291491Efw {
    public static Method LIZ;
    public static Field LIZIZ;
    public static Field LIZJ;
    public static Field LIZLLL;
    public static Field LJ;
    public static Method LJFF;
    public static Method LJI;
    public static Method LJII;
    public static Method LJIIIIZZ;

    public static final RecyclerView.Recycler LIZJ(RecyclerView recyclerView) throws IllegalAccessException, IllegalArgumentException {
        Object obj;
        Intrinsics.checkNotNullParameter(recyclerView, "<this>");
        if (LIZIZ == null) {
            LIZIZ = C704002iB.LIZ(recyclerView, "mRecycler");
        }
        Field field = LIZIZ;
        if (field != null) {
            obj = field.get(recyclerView);
        } else {
            obj = null;
        }
        if (!(obj instanceof RecyclerView.Recycler)) {
            return null;
        }
        return (RecyclerView.Recycler) obj;
    }

    public static final boolean LJ(RecyclerView.ViewHolder viewHolder) {
        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
        Intrinsics.checkNotNullParameter(viewHolder, "<this>");
        if (LJIIIIZZ == null) {
            LJIIIIZZ = C704002iB.LIZIZ(viewHolder, "isInvalid", new Class[0]);
        }
        Method method = LJIIIIZZ;
        if (method != null) {
            objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, viewHolder, new Object[0]);
        } else {
            objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = null;
        }
        Intrinsics.checkNotNull(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, "null cannot be cast to non-null type kotlin.Boolean");
        return ((Boolean) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke).booleanValue();
    }

    public static final void LJFF(int i, RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "<this>");
        if (LIZLLL == null) {
            LIZLLL = C704002iB.LIZ(viewHolder, "mPosition");
        }
        Field field = LIZLLL;
        if (field != null) {
            field.set(viewHolder, Integer.valueOf(i));
        }
    }

    public static final boolean LIZ(RecyclerView recyclerView, ViewGroup.LayoutParams lp) {
        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
        Intrinsics.checkNotNullParameter(recyclerView, "<this>");
        Intrinsics.checkNotNullParameter(lp, "lp");
        if (LJII == null) {
            LJII = C704002iB.LIZIZ(recyclerView, "checkLayoutParams", ViewGroup.LayoutParams.class);
        }
        Method method = LJII;
        if (method != null) {
            objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, recyclerView, new Object[]{lp});
        } else {
            objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = null;
        }
        Intrinsics.checkNotNull(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, "null cannot be cast to non-null type kotlin.Boolean");
        return ((Boolean) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke).booleanValue();
    }

    public static final RecyclerView.LayoutParams LIZIZ(RecyclerView recyclerView, ViewGroup.LayoutParams lp) {
        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
        Intrinsics.checkNotNullParameter(recyclerView, "<this>");
        Intrinsics.checkNotNullParameter(lp, "lp");
        if (LJI == null) {
            LJI = C704002iB.LIZIZ(recyclerView, "generateLayoutParams", ViewGroup.LayoutParams.class);
        }
        Method method = LJI;
        if (method != null) {
            objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, recyclerView, new Object[]{lp});
        } else {
            objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = null;
        }
        if (!(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke instanceof RecyclerView.LayoutParams)) {
            return null;
        }
        return (RecyclerView.LayoutParams) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
    }

    public static final RecyclerView.ViewHolder LIZLLL(int i, RecyclerView.Recycler recycler) throws NoSuchMethodException, SecurityException {
        Intrinsics.checkNotNullParameter(recycler, "<this>");
        if (LIZ == null) {
            try {
                Method declaredMethod = RecyclerView.Recycler.class.getDeclaredMethod("getScrapOrHiddenOrCachedHolderForPosition", Integer.TYPE, Boolean.TYPE);
                LIZ = declaredMethod;
                if (declaredMethod != null) {
                    declaredMethod.setAccessible(true);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.u.a.cac.com.asy.ut.rec56", "gscr4orhidorcacholfopos", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        Method method = LIZ;
        if (method != null) {
            try {
                Intrinsics.checkNotNull(method);
                return (RecyclerView.ViewHolder) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, recycler, new Object[]{Integer.valueOf(i), Boolean.TRUE});
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.u.a.cac.com.asy.ut.rec56", "gscr4orhidorcacholfopos", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return null;
    }
}
