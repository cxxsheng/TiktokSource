package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.photodraweeview.IIndicatorView;
import com.bytedance.photodraweeview.OnPageSelectedListener;
import com.bytedance.photodraweeview.transition.TransitionPagerAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L26, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L26 extends LinearLayout implements IIndicatorView {
    public final DuxTextView a;
    public final DuxTextView b;
    public final LinearLayout c;
    public int d;
    public int e;
    public Function2<? super Integer, ? super String, Unit> f;
    public Function2<? super Integer, ? super SmartRoute, Unit> g;
    public List<C0L27> h;
    public String i;

    @Override // com.bytedance.photodraweeview.transition.TransitionListener
    public final void onTransitionChanged(int i, float f) {
    }

    @Override // com.bytedance.photodraweeview.OnPageSelectedListener
    public final void onPageUnselected(int i) {
        OnPageSelectedListener.DefaultImpls.onPageUnselected(this, i);
    }

    @Override // com.bytedance.photodraweeview.IIndicatorView
    public final void Ey(TransitionPagerAdapter adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.h = null;
    }

    @Override // com.bytedance.photodraweeview.transition.TransitionListener
    public final void onTransitionBegin(int i) {
        if (i != 0 && i != 2 && i != 3) {
            return;
        }
        setVisibility(8);
    }

    @Override // com.bytedance.photodraweeview.transition.TransitionListener
    public final void onTransitionEnd(int i) {
        if (i != 0 && i != 1) {
            return;
        }
        setVisibility(0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0L26(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2f95, this);
        this.a = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.wqe);
        this.b = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_title);
        this.c = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.pss);
    }

    @Override // com.bytedance.photodraweeview.IIndicatorView
    public final void Bg(TransitionPagerAdapter<?> adapter) {
        int size;
        C207603165m c207603165m;
        C207603165m c207603165m2;
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        boolean z = adapter instanceof C207603165m;
        List<C0L27> list = null;
        if (z && (c207603165m2 = (C207603165m) adapter) != null) {
            list = c207603165m2.k;
        }
        this.h = list;
        int i = 0;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        this.d = size;
        if (z && (c207603165m = (C207603165m) adapter) != null) {
            int i2 = c207603165m.q;
            if (i2 >= 0) {
                i = i2;
            }
            this.e = i;
        }
        List<C0L27> list2 = this.h;
        if (list2 != null) {
            LIZIZ(this.e, list2);
        }
    }

    public final String LIZ(int i) {
        String str = String.format(Locale.getDefault(), "%d/%d", Arrays.copyOf(new Object[]{Integer.valueOf(i + 1), Integer.valueOf(this.d)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final void LIZJ(C0L27 c0l27) {
        String str = c0l27.LIZLLL;
        if (str != null && str.length() != 0) {
            LinearLayout linearLayout = this.c;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
        } else {
            LinearLayout linearLayout2 = this.c;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(8);
            }
        }
        this.i = c0l27.LIZLLL;
    }

    @Override // com.bytedance.photodraweeview.OnPageSelectedListener
    public final void onPageSelected(int i) {
        int i2;
        C0L27 c0l27;
        DuxTextView duxTextView;
        int i3 = this.d;
        if (i3 <= 0) {
            setVisibility(8);
            return;
        }
        if (i >= 0) {
            i2 = i % i3;
        } else {
            i2 = 0;
        }
        DuxTextView duxTextView2 = this.a;
        if (duxTextView2 != null) {
            duxTextView2.setText(LIZ(i2));
        }
        this.e = i2;
        List<C0L27> list = this.h;
        if (list != null && (c0l27 = (C0L27) CollectionsKt___CollectionsKt.getOrNull(list, i2)) != null) {
            String str = c0l27.LIZJ;
            if (str != null && str.length() != 0 && (duxTextView = this.b) != null) {
                duxTextView.setText(str);
            }
            LIZJ(c0l27);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com3.gal.SearchGalleryIndicatorView", "com_ss_android_ugc_aweme_component_gallery_SearchGalleryIndicatorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.photodraweeview.OnPageSelectedListener
    public final void onPageSelected(int i, boolean z) {
        OnPageSelectedListener.DefaultImpls.onPageSelected(this, i, z);
    }

    @Override // com.bytedance.photodraweeview.IIndicatorView
    public final void Gp(int i, TransitionPagerAdapter<?> adapter) {
        int size;
        C207603165m c207603165m;
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        List<C0L27> list = null;
        if ((adapter instanceof C207603165m) && (c207603165m = (C207603165m) adapter) != null) {
            list = c207603165m.k;
        }
        this.h = list;
        int i2 = 0;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        this.d = size;
        if (i >= 0) {
            i2 = i;
        }
        this.e = i2;
        List<C0L27> list2 = this.h;
        if (list2 != null) {
            LIZIZ(i, list2);
        }
    }

    public final void LIZIZ(int i, List list) {
        String str;
        String str2;
        if (list.size() > 1) {
            DuxTextView duxTextView = this.a;
            if (duxTextView != null) {
                duxTextView.setVisibility(0);
            }
            DuxTextView duxTextView2 = this.a;
            if (duxTextView2 != null) {
                duxTextView2.setText(LIZ(i));
            }
        } else {
            DuxTextView duxTextView3 = this.a;
            if (duxTextView3 != null) {
                duxTextView3.setVisibility(8);
            }
            C0L27 c0l27 = (C0L27) CollectionsKt___CollectionsKt.getOrNull(list, 0);
            if (c0l27 == null || (((str = c0l27.LIZJ) == null || str.length() == 0) && ((str2 = c0l27.LIZLLL) == null || str2.length() == 0))) {
                setVisibility(8);
            }
        }
        C0L27 c0l272 = (C0L27) CollectionsKt___CollectionsKt.getOrNull(list, i);
        if (c0l272 != null) {
            DuxTextView duxTextView4 = this.b;
            if (duxTextView4 != null) {
                duxTextView4.setText(c0l272.LIZJ);
            }
            LIZJ(c0l272);
        }
    }
}
