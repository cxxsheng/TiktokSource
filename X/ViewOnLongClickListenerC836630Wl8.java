package X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewConfigurationCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.helios.statichook.window.WindowViewHook;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import t.TimonTransmit;

/* renamed from: X.0Wl8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class ViewOnLongClickListenerC836630Wl8 implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {
    public static ViewOnLongClickListenerC836630Wl8 j;
    public static ViewOnLongClickListenerC836630Wl8 k;
    public final View a;
    public final CharSequence b;
    public final int c;
    public final RunnableC836650WlA d = new Runnable() { // from class: X.0WlA
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() throws Resources.NotFoundException {
            this.a.LIZLLL(false);
        }
    };
    public final RunnableC836660WlB e = new Runnable() { // from class: X.0WlB
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            this.a.LIZIZ();
        }
    };
    public int f = UserPublishActiveness.INVALID_VALUE;
    public int g = UserPublishActiveness.INVALID_VALUE;
    public C836640Wl9 h;
    public boolean i;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    public final void LIZIZ() {
        if (k == this) {
            k = null;
            C836640Wl9 c836640Wl9 = this.h;
            if (c836640Wl9 != null) {
                c836640Wl9.LIZ();
                this.h = null;
                this.f = UserPublishActiveness.INVALID_VALUE;
                this.g = UserPublishActiveness.INVALID_VALUE;
                this.a.removeOnAttachStateChangeListener(this);
            }
        }
        if (j == this) {
            LIZJ(null);
        }
        TimonTransmit.android_view_View_removeCallbacks(this.a, this.e);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        LIZIZ();
    }

    public static void LIZJ(ViewOnLongClickListenerC836630Wl8 viewOnLongClickListenerC836630Wl8) {
        ViewOnLongClickListenerC836630Wl8 viewOnLongClickListenerC836630Wl82 = j;
        if (viewOnLongClickListenerC836630Wl82 != null) {
            TimonTransmit.android_view_View_removeCallbacks(viewOnLongClickListenerC836630Wl82.a, viewOnLongClickListenerC836630Wl82.d);
        }
        j = viewOnLongClickListenerC836630Wl8;
        if (viewOnLongClickListenerC836630Wl8 != null) {
            TimonTransmit.android_view_View_postDelayed(viewOnLongClickListenerC836630Wl8.a, viewOnLongClickListenerC836630Wl8.d, ViewConfiguration.getLongPressTimeout());
        }
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return LIZ(this, view);
        }
        OperateMonitor.onLongClick(view, ViewOnLongClickListenerC836630Wl8.class.getName());
        return LIZ(this, view);
    }

    public final void LIZLLL(boolean z) throws Resources.NotFoundException {
        int height;
        int i;
        int i2;
        long longPressTimeout;
        long j2;
        long j3;
        int dimensionPixelSize;
        if (!ViewCompat.isAttachedToWindow(this.a)) {
            return;
        }
        LIZJ(null);
        ViewOnLongClickListenerC836630Wl8 viewOnLongClickListenerC836630Wl8 = k;
        if (viewOnLongClickListenerC836630Wl8 != null) {
            viewOnLongClickListenerC836630Wl8.LIZIZ();
        }
        k = this;
        this.i = z;
        C836640Wl9 c836640Wl9 = new C836640Wl9(this.a.getContext());
        this.h = c836640Wl9;
        View view = this.a;
        int width = this.f;
        int i3 = this.g;
        boolean z2 = this.i;
        CharSequence charSequence = this.b;
        if (c836640Wl9.LIZIZ.getParent() != null) {
            c836640Wl9.LIZ();
        }
        c836640Wl9.LIZJ.setText(charSequence);
        WindowManager.LayoutParams layoutParams = c836640Wl9.LIZLLL;
        layoutParams.token = view.getApplicationWindowToken();
        int dimensionPixelOffset = c836640Wl9.LIZ.getResources().getDimensionPixelOffset(R.dimen.__res_0x7f070ace);
        if (view.getWidth() < dimensionPixelOffset) {
            width = view.getWidth() / 2;
        }
        if (view.getHeight() >= dimensionPixelOffset) {
            int dimensionPixelOffset2 = c836640Wl9.LIZ.getResources().getDimensionPixelOffset(R.dimen.__res_0x7f070acd);
            height = i3 + dimensionPixelOffset2;
            i = i3 - dimensionPixelOffset2;
        } else {
            height = view.getHeight();
            i = 0;
        }
        layoutParams.gravity = 49;
        Resources resources = c836640Wl9.LIZ.getResources();
        if (z2) {
            i2 = R.dimen.__res_0x7f070ad1;
        } else {
            i2 = R.dimen.__res_0x7f070ad0;
        }
        int dimensionPixelOffset3 = resources.getDimensionPixelOffset(i2);
        View rootView = view.getRootView();
        ViewGroup.LayoutParams layoutParams2 = rootView.getLayoutParams();
        if ((layoutParams2 instanceof WindowManager.LayoutParams) && ((WindowManager.LayoutParams) layoutParams2).type == 2) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(rootView, c836640Wl9.LJ);
            Rect rect = c836640Wl9.LJ;
            if (rect.left < 0 && rect.top < 0) {
                Resources resources2 = c836640Wl9.LIZ.getResources();
                int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources2, "status_bar_height", "dimen", "android");
                if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier != 0) {
                    dimensionPixelSize = resources2.getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
                } else {
                    dimensionPixelSize = 0;
                }
                DisplayMetrics displayMetrics = resources2.getDisplayMetrics();
                c836640Wl9.LJ.set(0, dimensionPixelSize, displayMetrics.widthPixels, displayMetrics.heightPixels);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(rootView, c836640Wl9.LJI);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, c836640Wl9.LJFF);
            int[] iArr = c836640Wl9.LJFF;
            int i4 = iArr[0];
            int[] iArr2 = c836640Wl9.LJI;
            int i5 = i4 - iArr2[0];
            iArr[0] = i5;
            iArr[1] = iArr[1] - iArr2[1];
            layoutParams.x = (i5 + width) - (rootView.getWidth() / 2);
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            c836640Wl9.LIZIZ.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            int measuredHeight = c836640Wl9.LIZIZ.getMeasuredHeight();
            int i6 = c836640Wl9.LJFF[1];
            int i7 = ((i + i6) - dimensionPixelOffset3) - measuredHeight;
            int i8 = i6 + height + dimensionPixelOffset3;
            if (z2) {
                if (i7 >= 0) {
                    layoutParams.y = i7;
                } else {
                    layoutParams.y = i8;
                }
            } else if (measuredHeight + i8 <= c836640Wl9.LJ.height()) {
                layoutParams.y = i8;
            } else {
                layoutParams.y = i7;
            }
        } else {
            Context context = view.getContext();
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    break;
                }
                if (context instanceof Activity) {
                    rootView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(((Activity) context).getWindow());
                    if (rootView != null) {
                        break;
                    }
                } else {
                    context = ((ContextWrapper) context).getBaseContext();
                }
            }
        }
        WindowManager windowManager = (WindowManager) c836640Wl9.LIZ.getSystemService("window");
        View view2 = c836640Wl9.LIZIZ;
        WindowManager.LayoutParams layoutParams3 = c836640Wl9.LIZLLL;
        WindowViewHook.onWindowViewAdded(new Object[]{view2, layoutParams3});
        windowManager.addView(view2, layoutParams3);
        this.a.addOnAttachStateChangeListener(this);
        if (this.i) {
            j3 = 2500;
        } else {
            if ((ViewCompat.getWindowSystemUiVisibility(this.a) & 1) == 1) {
                longPressTimeout = ViewConfiguration.getLongPressTimeout();
                j2 = PageSessionHandleDelay.DEFAULT;
            } else {
                longPressTimeout = ViewConfiguration.getLongPressTimeout();
                j2 = 15000;
            }
            j3 = j2 - longPressTimeout;
        }
        TimonTransmit.android_view_View_removeCallbacks(this.a, this.e);
        TimonTransmit.android_view_View_postDelayed(this.a, this.e, j3);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0WlA] */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0WlB] */
    public ViewOnLongClickListenerC836630Wl8(View view, CharSequence charSequence) {
        this.a = view;
        this.b = charSequence;
        this.c = ViewConfigurationCompat.getScaledHoverSlop(ViewConfiguration.get(view.getContext()));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(view, this);
        view.setOnHoverListener(this);
    }

    public static boolean LIZ(ViewOnLongClickListenerC836630Wl8 viewOnLongClickListenerC836630Wl8, View view) throws Resources.NotFoundException {
        String simpleName;
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(System.currentTimeMillis());
                sb.append(",3,");
                sb.append(viewOnLongClickListenerC836630Wl8.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(StringBuilderCache.release(sb));
            }
        } catch (Exception unused) {
        }
        viewOnLongClickListenerC836630Wl8.getClass();
        viewOnLongClickListenerC836630Wl8.f = view.getWidth() / 2;
        viewOnLongClickListenerC836630Wl8.g = view.getHeight() / 2;
        viewOnLongClickListenerC836630Wl8.LIZLLL(true);
        if (Boolean.TRUE != null) {
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View.OnHoverListener
    public final boolean onHover(View view, MotionEvent motionEvent) {
        if (this.h != null && this.i) {
            return false;
        }
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.a.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 7) {
            if (action == 10) {
                this.f = UserPublishActiveness.INVALID_VALUE;
                this.g = UserPublishActiveness.INVALID_VALUE;
                LIZIZ();
            }
        } else if (this.a.isEnabled() && this.h == null) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if (Math.abs(x - this.f) <= this.c && Math.abs(y - this.g) <= this.c) {
                return false;
            }
            this.f = x;
            this.g = y;
            LIZJ(this);
            return false;
        }
        return false;
    }
}
