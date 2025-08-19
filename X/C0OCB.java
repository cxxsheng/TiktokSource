package X;

import android.content.res.Resources;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* renamed from: X.0OCB, reason: invalid class name */
/* loaded from: classes7.dex */
public class C0OCB implements Runnable {
    public CallbackRunnable _d_p;
    public final ViewPager a;

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, Resources.NotFoundException, SecurityException, IllegalArgumentException {
        try {
            Field declaredField = ViewPager.class.getDeclaredField("mFirstLayout");
            declaredField.setAccessible(true);
            declaredField.set(this.a, Boolean.FALSE);
            declaredField.setAccessible(false);
            Class cls = Integer.TYPE;
            Class cls2 = Boolean.TYPE;
            Method declaredMethod = ViewPager.class.getDeclaredMethod("setCurrentItemInternal", cls, cls2, cls2, cls);
            declaredMethod.setAccessible(true);
            ViewPager viewPager = this.a;
            Boolean bool = Boolean.TRUE;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, viewPager, new Object[]{Integer.valueOf(viewPager.getCurrentItem() + 1), bool, bool, 1});
            declaredMethod.setAccessible(false);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.f.ban.ban8", "ru", "java/lang/Exception", ProfileManager.VERSION);
            ViewPager viewPager2 = this.a;
            viewPager2.setCurrentItem(viewPager2.getCurrentItem() + 1);
        }
    }

    public C0OCB(ViewPager viewPager) {
        this.a = viewPager;
    }
}
