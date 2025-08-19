package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.vlayout.ExposeLinearLayoutManagerEx;
import com.bytedance.android.ec.vlayout.VirtualLayoutManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;

/* renamed from: X.0OBi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public class C619470OBi {
    public Object LIZ;
    public Method LIZIZ;
    public Field LIZJ;
    public Object LIZLLL;
    public Method LJ;
    public final Field LJFF;
    public List LJI;
    public final RecyclerView.LayoutManager LJII;
    public final Object[] LJIIIIZZ = new Object[1];
    public final /* synthetic */ ExposeLinearLayoutManagerEx LJIIIZ;

    public final void LIZ() {
        try {
            if (this.LIZ == null) {
                Object obj = this.LJFF.get(this.LJII);
                this.LIZ = obj;
                if (obj == null) {
                    return;
                }
                Class<?> cls = obj.getClass();
                Method declaredMethod = cls.getDeclaredMethod("hide", View.class);
                this.LIZIZ = declaredMethod;
                declaredMethod.setAccessible(true);
                try {
                    Class<?> cls2 = Integer.TYPE;
                    cls.getDeclaredMethod("findHiddenNonRemovedView", cls2, cls2).setAccessible(true);
                } catch (NoSuchMethodException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.e.vlayout.ExposeLinearLayoutManagerEx$ChildHelperWrapper", "ensureChildHelper", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
                    cls.getDeclaredMethod("findHiddenNonRemovedView", Integer.TYPE).setAccessible(true);
                }
                cls.getDeclaredMethod("isHidden", View.class).setAccessible(true);
                Field declaredField = cls.getDeclaredField("mBucket");
                declaredField.setAccessible(true);
                Object obj2 = declaredField.get(this.LIZ);
                this.LIZLLL = obj2;
                Method declaredMethod2 = obj2.getClass().getDeclaredMethod("clear", Integer.TYPE);
                this.LJ = declaredMethod2;
                declaredMethod2.setAccessible(true);
                Field declaredField2 = cls.getDeclaredField("mHiddenViews");
                this.LIZJ = declaredField2;
                declaredField2.setAccessible(true);
                this.LJI = (List) this.LIZJ.get(this.LIZ);
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.e.vlayout.ExposeLinearLayoutManagerEx$ChildHelperWrapper", "ensureChildHelper", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
    }

    public final void LIZIZ(View view) {
        try {
            LIZ();
            if (this.LJI.indexOf(view) < 0) {
                Object[] objArr = this.LJIIIIZZ;
                objArr[0] = view;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.LIZIZ, this.LIZ, objArr);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.vlayout.ExposeLinearLayoutManagerEx$ChildHelperWrapper", "hi", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public C619470OBi(VirtualLayoutManager virtualLayoutManager, VirtualLayoutManager virtualLayoutManager2) throws NoSuchFieldException, SecurityException {
        this.LJIIIZ = virtualLayoutManager;
        this.LJII = virtualLayoutManager2;
        try {
            Field declaredField = RecyclerView.LayoutManager.class.getDeclaredField("mChildHelper");
            this.LJFF = declaredField;
            declaredField.setAccessible(true);
            LIZ();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.vlayout.ExposeLinearLayoutManagerEx$ChildHelperWrapper", "<i", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
