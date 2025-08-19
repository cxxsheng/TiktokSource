package X;

import android.content.Context;
import android.widget.Scroller;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.memories.player.MemoriesViewPager;
import com.ss.android.ugc.effectmanager.common.ConcurrentHashSet;
import java.lang.reflect.Field;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m71, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1387920m71 extends Scroller {
    public final C1665690tL2 LIZ;
    public final int LIZIZ;
    public boolean LIZJ;

    public C1387920m71(Context context, final MemoriesViewPager pager) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        C1665690tL2 c1665690tL2 = new C1665690tL2();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pager, "pager");
        super(context, c1665690tL2);
        this.LIZ = c1665690tL2;
        this.LIZIZ = 700;
        try {
            Field declaredField = ViewPager.class.getDeclaredField("mScroller");
            declaredField.setAccessible(true);
            declaredField.set(pager, this);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mem1.pl.mem26", "<i", "java/lang/Exception", ProfileManager.VERSION);
        }
        pager.setOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.0m72
            public boolean a;

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
                boolean z;
                if (!this.a) {
                    if (i == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.a = z;
                }
                if (this.a && i == 0) {
                    this.a = false;
                } else if (i == 1) {
                    pager.getCurrentItem();
                }
                ConcurrentHashSet<InterfaceC1387950m74> concurrentHashSet = C1387940m73.LIZ;
                pager.getCurrentItem();
                Iterator<InterfaceC1387950m74> it = C1387940m73.LIZ.iterator();
                while (it.hasNext()) {
                    it.next().LIZ();
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
                ConcurrentHashSet<InterfaceC1387950m74> concurrentHashSet = C1387940m73.LIZ;
                Iterator<InterfaceC1387950m74> it = C1387940m73.LIZ.iterator();
                while (it.hasNext()) {
                    it.next().onPageScrolled();
                }
            }
        });
    }

    @Override // android.widget.Scroller
    public final void startScroll(int i, int i2, int i3, int i4, int i5) {
        if (this.LIZJ) {
            super.startScroll(i, i2, i3, i4, this.LIZIZ);
        } else {
            super.startScroll(i, i2, i3, i4, 700);
        }
    }
}
