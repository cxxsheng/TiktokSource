package X;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import androidx.core.view.ViewCompat;
import androidx.core.widget.PopupWindowCompat;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.Method;

/* renamed from: X.1CJk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2232531CJk implements C1CK5 {
    public static final Method A;
    public static final Method B;
    public static final Method z;
    public final Context a;
    public ListAdapter b;
    public C1CJ0 c;
    public int f;
    public int g;
    public boolean i;
    public boolean j;
    public boolean k;
    public int l;
    public C1CK0 n;
    public View o;
    public AdapterView.OnItemClickListener p;
    public final TransmitHandler u;
    public Rect w;
    public boolean x;
    public final C0WHE y;
    public final int d = -2;
    public int e = -2;
    public final int h = 1002;

    /* renamed from: m, reason: collision with root package name */
    public final int f4632m = UserPublishActiveness.INVALID_VALUE;
    public final RunnableC2232581CJp q = new RunnableC2232581CJp(this);
    public final ViewOnTouchListenerC2232551CJm r = new View.OnTouchListener() { // from class: X.1CJm
        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if (action == 0) {
                C0WHE c0whe = this.a.y;
                if (c0whe != null && c0whe.isShowing() && x >= 0 && x < this.a.y.getWidth() && y >= 0 && y < this.a.y.getHeight()) {
                    C2232531CJk c2232531CJk = this.a;
                    c2232531CJk.u.postDelayed(c2232531CJk.q, 250L);
                    return false;
                }
                return false;
            }
            if (action != 1) {
                return false;
            }
            C2232531CJk c2232531CJk2 = this.a;
            QmiHandler.removeCallbacks2(c2232531CJk2.u, c2232531CJk2.q);
            return false;
        }
    };
    public final C2232591CJq s = new AbsListView.OnScrollListener() { // from class: X.1CJq
        @Override // android.widget.AbsListView.OnScrollListener
        public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public final void onScrollStateChanged(AbsListView absListView, int i) {
            if (i == 1 && this.a.y.getInputMethodMode() != 2 && this.a.y.getContentView() != null) {
                C2232531CJk c2232531CJk = this.a;
                QmiHandler.removeCallbacks2(c2232531CJk.u, c2232531CJk.q);
                this.a.q.run();
            }
        }
    };

    /* renamed from: t, reason: collision with root package name */
    public final C1CJ9 f4633t = new Runnable() { // from class: X.1CJ9
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            C1CJ0 c1cj0 = this.a.c;
            if (c1cj0 != null) {
                c1cj0.setListSelectionHidden(true);
                c1cj0.requestLayout();
            }
        }
    };
    public final Rect v = new Rect();

    @Override // X.C1CK5
    public final C1CJ0 LJIJI() {
        return this.c;
    }

    public final int V8() {
        return this.f;
    }

    public final Drawable getBackground() {
        return this.y.getBackground();
    }

    @Override // X.C1CK5
    public final boolean isShowing() {
        return this.y.isShowing();
    }

    public final int P8() {
        if (!this.i) {
            return 0;
        }
        return this.g;
    }

    @Override // X.C1CK5
    public final void dismiss() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(this.y);
        this.y.setContentView(null);
        this.c = null;
        QmiHandler.removeCallbacks2(this.u, this.q);
    }

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                z = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
            }
            try {
                B = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
            }
        }
        if (Build.VERSION.SDK_INT <= 23) {
            try {
                A = PopupWindow.class.getDeclaredMethod("getMaxAvailableHeight", View.class, Integer.TYPE, Boolean.TYPE);
            } catch (NoSuchMethodException unused3) {
            }
        }
    }

    @Override // X.C1CK5
    public final void show() {
        int paddingTop;
        boolean z2;
        int maxAvailableHeight;
        boolean z3;
        C1CJ0 c1cj0;
        int i;
        int iMakeMeasureSpec;
        if (this.c == null) {
            C1CJ0 c1cj0LIZJ = LIZJ(this.a, !this.x);
            this.c = c1cj0LIZJ;
            c1cj0LIZJ.setAdapter(this.b);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnItemClickListener(this.c, this.p);
            this.c.setFocusable(true);
            this.c.setFocusableInTouchMode(true);
            this.c.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: X.1CJ8
                @Override // android.widget.AdapterView.OnItemSelectedListener
                public final void onNothingSelected(AdapterView<?> adapterView) {
                }

                @Override // android.widget.AdapterView.OnItemSelectedListener
                public final void onItemSelected(AdapterView<?> adapterView, View view, int i2, long j) {
                    C1CJ0 c1cj02;
                    if (i2 != -1 && (c1cj02 = this.a.c) != null) {
                        c1cj02.setListSelectionHidden(false);
                    }
                }
            });
            this.c.setOnScrollListener(this.s);
            this.y.setContentView(this.c);
        } else {
            this.y.getContentView();
        }
        Drawable background = this.y.getBackground();
        int i2 = 0;
        if (background != null) {
            background.getPadding(this.v);
            Rect rect = this.v;
            int i3 = rect.top;
            paddingTop = rect.bottom + i3;
            if (!this.i) {
                this.g = -i3;
            }
        } else {
            this.v.setEmpty();
            paddingTop = 0;
        }
        if (this.y.getInputMethodMode() == 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        View view = this.o;
        int i4 = this.g;
        if (Build.VERSION.SDK_INT <= 23) {
            Method method = A;
            if (method != null) {
                try {
                    maxAvailableHeight = ((Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.y, new Object[]{view, Integer.valueOf(i4), Boolean.valueOf(z2)})).intValue();
                } catch (Exception unused) {
                }
            } else {
                maxAvailableHeight = this.y.getMaxAvailableHeight(view, i4);
            }
        } else {
            maxAvailableHeight = this.y.getMaxAvailableHeight(view, i4, z2);
        }
        if (this.d != -1) {
            int i5 = this.e;
            if (i5 != -2) {
                if (i5 != -1) {
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i5, 1073741824);
                } else {
                    int i6 = this.a.getResources().getDisplayMetrics().widthPixels;
                    Rect rect2 = this.v;
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i6 - (rect2.left + rect2.right), 1073741824);
                }
            } else {
                int i7 = this.a.getResources().getDisplayMetrics().widthPixels;
                Rect rect3 = this.v;
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i7 - (rect3.left + rect3.right), Integer.MIN_VALUE);
            }
            maxAvailableHeight = this.c.LIZ(iMakeMeasureSpec, maxAvailableHeight);
            if (maxAvailableHeight > 0) {
                paddingTop += this.c.getPaddingTop() + this.c.getPaddingBottom();
            } else {
                paddingTop = 0;
            }
        }
        int i8 = maxAvailableHeight + paddingTop;
        if (this.y.getInputMethodMode() == 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        C1CK2.LIZLLL(this.y, this.h);
        if (this.y.isShowing()) {
            if (!ViewCompat.isAttachedToWindow(this.o)) {
                return;
            }
            int width = this.e;
            if (width == -1) {
                width = -1;
            } else if (width == -2) {
                width = this.o.getWidth();
            }
            int i9 = this.d;
            if (i9 == -1) {
                if (z3) {
                    C0WHE c0whe = this.y;
                    if (this.e == -1) {
                        i = -1;
                    } else {
                        i = 0;
                    }
                    c0whe.setWidth(i);
                    this.y.setHeight(0);
                } else {
                    i8 = -1;
                    C0WHE c0whe2 = this.y;
                    if (this.e == -1) {
                        i2 = -1;
                    }
                    c0whe2.setWidth(i2);
                    this.y.setHeight(-1);
                }
            } else if (i9 != -2) {
                i8 = i9;
            }
            this.y.setOutsideTouchable(true);
            C0WHE c0whe3 = this.y;
            View view2 = this.o;
            int i10 = this.f;
            int i11 = this.g;
            if (width < 0) {
                width = -1;
            }
            if (i8 < 0) {
                i8 = -1;
            }
            c0whe3.update(view2, i10, i11, width, i8);
            return;
        }
        int width2 = this.e;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = this.o.getWidth();
        }
        int i12 = this.d;
        if (i12 == -1) {
            i8 = -1;
        } else if (i12 != -2) {
            i8 = i12;
        }
        this.y.setWidth(width2);
        this.y.setHeight(i8);
        if (Build.VERSION.SDK_INT <= 28) {
            Method method2 = z;
            if (method2 != null) {
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method2, this.y, new Object[]{Boolean.TRUE});
                } catch (Exception unused2) {
                }
            }
        } else {
            this.y.setIsClippedToScreen(true);
        }
        this.y.setOutsideTouchable(true);
        this.y.setTouchInterceptor(this.r);
        if (this.k) {
            C1CK2.LIZJ(this.y, this.j);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method3 = B;
            if (method3 != null) {
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method3, this.y, new Object[]{this.w});
                } catch (Exception unused3) {
                }
            }
        } else {
            this.y.setEpicenterBounds(this.w);
        }
        PopupWindowCompat.showAsDropDown(this.y, this.o, this.f, this.g, this.l);
        this.c.setSelection(-1);
        if ((!this.x || this.c.isInTouchMode()) && (c1cj0 = this.c) != null) {
            c1cj0.setListSelectionHidden(true);
            c1cj0.requestLayout();
        }
        if (!this.x) {
            this.u.post(this.f4633t);
        }
    }

    public final void T8(int i) {
        this.f = i;
    }

    public final void Q8(int i) {
        this.g = i;
        this.i = true;
    }

    public final void setBackgroundDrawable(Drawable drawable) {
        this.y.setBackgroundDrawable(drawable);
    }

    public final void LIZLLL(int i) {
        Drawable background = this.y.getBackground();
        if (background != null) {
            background.getPadding(this.v);
            Rect rect = this.v;
            this.e = rect.left + rect.right + i;
            return;
        }
        this.e = i;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.1CK0] */
    public void W8(ListAdapter listAdapter) {
        C1CK0 c1ck0 = this.n;
        if (c1ck0 == null) {
            this.n = new DataSetObserver() { // from class: X.1CK0
                @Override // android.database.DataSetObserver
                public final void onInvalidated() {
                    this.LIZ.dismiss();
                }

                @Override // android.database.DataSetObserver
                public final void onChanged() {
                    if (this.LIZ.isShowing()) {
                        this.LIZ.show();
                    }
                }
            };
        } else {
            ListAdapter listAdapter2 = this.b;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(c1ck0);
            }
        }
        this.b = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.n);
        }
        C1CJ0 c1cj0 = this.c;
        if (c1cj0 != null) {
            c1cj0.setAdapter(this.b);
        }
    }

    public C1CJ0 LIZJ(Context context, boolean z2) {
        return new C1CJ0(context, z2);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.1CJm] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.1CJq] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.1CJ9] */
    public C2232531CJk(Context context, AttributeSet attributeSet, int i, int i2) {
        this.a = context;
        TransmitHandler transmitHandler = new TransmitHandler(context.getMainLooper());
        QmiHandler.setName2(transmitHandler, "ListPopupWindow_<init>_mHandler");
        this.u = transmitHandler;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.dropDownHorizontalOffset, R.attr.dropDownVerticalOffset}, i, i2);
        this.f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.g = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.i = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        C0WHE c0whe = new C0WHE(context, attributeSet, i, i2);
        this.y = c0whe;
        c0whe.setInputMethodMode(1);
    }
}
