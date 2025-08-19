package X;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewParent;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS860S0100000_29;

/* renamed from: X.0mS9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class ViewOnTouchListenerC1401020mS9 implements View.OnTouchListener {
    public final Function0<Rect> a;
    public final Function0<Float> b;
    public final Function1<Integer, Unit> c;
    public final Function0<? extends C1655810t56> d = null;
    public final Function1<Boolean, Unit> e;
    public final Function0<Boolean> f;
    public float g;
    public float h;
    public float i;
    public float j;
    public final int k;
    public final float l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f3314m;
    public long n;
    public boolean o;
    public final RunnableC1401030mSA p;
    public final RunnableC1401040mSB q;
    public boolean r;
    public final Function0<Unit> s;

    /* JADX WARN: Removed duplicated region for block: B:95:0x0265  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouch(android.view.View r14, android.view.MotionEvent r15) {
        /*
            Method dump skipped, instructions count: 1121
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnTouchListenerC1401020mS9.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    public final void LIZ(View view, C1655810t56 c1655810t56, boolean z) {
        C1655810t56 c1655810t56Invoke;
        QLiveData<Boolean> qLiveData;
        ViewParent parent;
        MutableLiveData<Boolean> mutableLiveData;
        if (c1655810t56 != null && (mutableLiveData = c1655810t56.y) != null) {
            mutableLiveData.setValue(Boolean.valueOf(z));
        }
        if (view != null && (parent = view.getParent()) != null) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
        Function0<? extends C1655810t56> function0 = this.d;
        if (function0 != null && (c1655810t56Invoke = function0.invoke()) != null && (qLiveData = c1655810t56Invoke.Q) != null) {
            qLiveData.postValue(Boolean.valueOf(z));
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0mSB] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0mSA] */
    public ViewOnTouchListenerC1401020mS9(Function0 function0, Function0 function02, Function1 function1, Function1 function12, Function0 function03) {
        this.a = function0;
        this.b = function02;
        this.c = function1;
        this.e = function12;
        this.f = function03;
        InterfaceC1400940mS1.LLZL.getClass();
        this.k = (int) UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 18.0f);
        this.l = ((int) UIUtils.dip2Px(r2.getApplicationContext(), 18.0f)) + C1400970mS4.LIZIZ;
        this.p = new Runnable() { // from class: X.0mSA
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ViewOnTouchListenerC1401020mS9 viewOnTouchListenerC1401020mS9 = this.a;
                if (!viewOnTouchListenerC1401020mS9.f3314m && !viewOnTouchListenerC1401020mS9.o) {
                    Function1<Boolean, Unit> function13 = viewOnTouchListenerC1401020mS9.e;
                    if (function13 != null) {
                        function13.invoke(Boolean.TRUE);
                    }
                    this.a.f3314m = true;
                }
            }
        };
        this.q = new Runnable() { // from class: X.0mSB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Function1<Boolean, Unit> function13 = this.a.e;
                if (function13 != null) {
                    function13.invoke(Boolean.FALSE);
                }
                this.a.f3314m = false;
            }
        };
        this.s = new ALambdaS860S0100000_29(this, 155);
    }
}
