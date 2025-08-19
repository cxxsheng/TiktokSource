package X;

import android.content.Context;
import android.content.res.Resources;
import android.database.DataSetObserver;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1ECv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public abstract class AbstractC2281781ECv extends FrameLayout {
    public final ArrayList<View> a;
    public float b;
    public float c;
    public int d;
    public float e;
    public boolean f;
    public int g;
    public float h;
    public InterfaceC2281811ECy i;

    public abstract void LIZ(int i);

    public abstract C2281791ECw LIZIZ();

    public abstract void LIZJ(int i);

    public abstract void LJI();

    public final boolean getDotsClickable() {
        return this.f;
    }

    public final int getDotsColor() {
        return this.d;
    }

    public final float getDotsCornerRadius() {
        return this.e;
    }

    public final float getDotsSize() {
        return this.b;
    }

    public final float getDotsSpacing() {
        return this.c;
    }

    public final int getDotsStrokeColor() {
        return this.g;
    }

    public final float getDotsStrokeWidth() {
        return this.h;
    }

    public final InterfaceC2281811ECy getPager() {
        return this.i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        LIZLLL();
    }

    public final void LIZLLL() {
        if (this.i == null) {
            return;
        }
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.1ECx
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AbstractC2281781ECv abstractC2281781ECv = this.a;
                InterfaceC2281811ECy interfaceC2281811ECy = abstractC2281781ECv.i;
                if (interfaceC2281811ECy != null) {
                    int i = 0;
                    if (abstractC2281781ECv.a.size() < interfaceC2281811ECy.getCount()) {
                        int count = interfaceC2281811ECy.getCount() - abstractC2281781ECv.a.size();
                        while (i < count) {
                            abstractC2281781ECv.LIZ(i);
                            i++;
                        }
                    } else if (abstractC2281781ECv.a.size() > interfaceC2281811ECy.getCount()) {
                        int size = abstractC2281781ECv.a.size() - interfaceC2281811ECy.getCount();
                        while (i < size) {
                            abstractC2281781ECv.LJI();
                            i++;
                        }
                    }
                }
                this.a.LJ();
                this.a.LJFF();
                AbstractC2281781ECv abstractC2281781ECv2 = this.a;
                InterfaceC2281811ECy interfaceC2281811ECy2 = abstractC2281781ECv2.i;
                if (interfaceC2281811ECy2 != null && interfaceC2281811ECy2.LIZ()) {
                    interfaceC2281811ECy2.LIZIZ();
                    C2281791ECw c2281791ECwLIZIZ = abstractC2281781ECv2.LIZIZ();
                    interfaceC2281811ECy2.LIZJ(c2281791ECwLIZIZ);
                    c2281791ECwLIZIZ.LIZIZ(0.0f, interfaceC2281811ECy2.getCurrentItem());
                }
            }
        });
    }

    public final void LJ() {
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            LIZJ(i);
        }
    }

    public final void LJFF() {
        InterfaceC2281811ECy interfaceC2281811ECy = this.i;
        if (interfaceC2281811ECy == null) {
            return;
        }
        int currentItem = interfaceC2281811ECy.getCurrentItem();
        for (int i = 0; i < currentItem; i++) {
            View view = this.a.get(i);
            Intrinsics.checkNotNullExpressionValue(view, "get(...)");
            C653730Pdo.LIZ(view, (int) this.b);
        }
    }

    public final void setDotsClickable(boolean z) {
        this.f = z;
    }

    public final void setPager(InterfaceC2281811ECy interfaceC2281811ECy) {
        this.i = interfaceC2281811ECy;
    }

    public final void setDotsColor(int i) {
        if (this.d != i) {
            this.d = i;
            LJ();
        }
    }

    public final void setDotsCornerRadius(float f) {
        if (this.e != f) {
            this.e = f;
            LJ();
        }
    }

    public final void setDotsSize(float f) {
        if (this.b != f) {
            this.b = f;
            LJFF();
        }
    }

    public final void setDotsStrokeColor(int i) {
        if (this.g != i) {
            this.g = i;
            LJ();
        }
    }

    public final void setDotsStrokeWidth(float f) {
        if (this.h != f) {
            this.h = f;
            LJ();
        }
    }

    public final void setViewPager(final ViewPager viewPager) {
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        PagerAdapter adapter = viewPager.getAdapter();
        if (adapter == null) {
            return;
        }
        adapter.registerDataSetObserver(new DataSetObserver() { // from class: X.1ECz
            @Override // android.database.DataSetObserver
            public final void onChanged() {
                super.onChanged();
                this.LIZ.LIZLLL();
            }
        });
        this.i = new InterfaceC2281811ECy() { // from class: X.1ECS
            public C1288840jXD LIZ;

            @Override // X.InterfaceC2281811ECy
            public final int getCurrentItem() {
                return viewPager.getCurrentItem();
            }

            @Override // X.InterfaceC2281811ECy
            public final void LIZIZ() {
                C1288840jXD c1288840jXD = this.LIZ;
                if (c1288840jXD != null) {
                    viewPager.removeOnPageChangeListener(c1288840jXD);
                }
            }

            @Override // X.InterfaceC2281811ECy
            public final int getCount() {
                PagerAdapter adapter2 = viewPager.getAdapter();
                if (adapter2 != null) {
                    return adapter2.getCount();
                }
                return 0;
            }

            @Override // X.InterfaceC2281811ECy
            public final boolean LIZ() {
                ViewPager viewPager2 = viewPager;
                Intrinsics.checkNotNullParameter(viewPager2, "<this>");
                PagerAdapter adapter2 = viewPager2.getAdapter();
                if (adapter2 == null || adapter2.getCount() <= 0) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC2281811ECy
            public final void setCurrentItem(int i) throws Resources.NotFoundException {
                viewPager.setCurrentItem(i, true);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v0, types: [X.0jXD, androidx.viewpager.widget.ViewPager$OnPageChangeListener] */
            @Override // X.InterfaceC2281811ECy
            public final void LIZJ(final AbstractC1251790iZS onPageChangeListenerHelper) {
                Intrinsics.checkNotNullParameter(onPageChangeListenerHelper, "onPageChangeListenerHelper");
                ?? r1 = new ViewPager.OnPageChangeListener() { // from class: X.0jXD
                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageScrollStateChanged(int i) {
                    }

                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageSelected(int i) {
                    }

                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageScrolled(int i, float f, int i2) {
                        onPageChangeListenerHelper.LIZIZ(f, i);
                    }
                };
                this.LIZ = r1;
                viewPager.addOnPageChangeListener(r1);
            }
        };
        LIZLLL();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.api.highlight.ind1.DuxBaseIndicator", "com_bytedance_android_livesdk_interactivity_api_highlight_indicator_DuxBaseIndicator_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setDotsSpacing(float f) {
        FrameLayout.LayoutParams layoutParams;
        if (this.c != f) {
            this.c = f;
            InterfaceC2281811ECy interfaceC2281811ECy = this.i;
            if (interfaceC2281811ECy != null) {
                int currentItem = interfaceC2281811ECy.getCurrentItem();
                for (int i = 0; i < currentItem; i++) {
                    View view = this.a.get(i);
                    Intrinsics.checkNotNullExpressionValue(view, "get(...)");
                    View view2 = view;
                    int i2 = (int) this.c;
                    Intrinsics.checkNotNullParameter(view2, "<this>");
                    ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                    if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                        layoutParams.leftMargin = i2;
                        layoutParams.rightMargin = i2;
                        view2.requestLayout();
                    }
                }
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractC2281781ECv(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC2281781ECv(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new ArrayList<>();
        this.b = UtilityKotlinExtentionsKt.LJIIIZ(4);
        float f = 2;
        this.c = UtilityKotlinExtentionsKt.LJIIIZ(f);
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80FFFFFF");
        this.e = this.b / f;
        this.f = true;
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0F161823");
        this.h = UtilityKotlinExtentionsKt.LJIIIZ(0.5f);
    }
}
