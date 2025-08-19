package X;

import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.view.ViewKt;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.05mH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1493805mH extends PopupWindow implements ByteXGenericLifecycleObserver {
    public static final /* synthetic */ int h = 0;
    public final Window a;
    public InterfaceC1493605mF b;
    public int c;
    public int d;
    public int e;
    public final View f;
    public final View g;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            onCreate();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        this.b = null;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public final void onCreate() {
        View view = this.g;
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.05mI
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View view2;
                    C1493805mH c1493805mH = this.a;
                    if (!c1493805mH.isShowing() && (view2 = c1493805mH.g) != null && view2.getWindowToken() != null) {
                        c1493805mH.setBackgroundDrawable(new ColorDrawable(0));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(c1493805mH, c1493805mH.g, 0, 0, 0);
                    }
                }
            });
        }
    }

    public C1493805mH(Window window) {
        Object next;
        super(window.getContext());
        this.a = window;
        this.c = -1;
        this.d = -1;
        this.e = Integer.MIN_VALUE;
        FrameLayout frameLayout = new FrameLayout(window.getContext());
        this.f = frameLayout;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -1));
        setContentView(frameLayout);
        setSoftInputMode(17);
        setInputMethodMode(1);
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "null cannot be cast to non-null type android.view.ViewGroup");
        Iterator<T> it = ViewKt.getChildren(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof ViewGroup) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        this.g = (View) next;
        setWidth(0);
        setHeight(-1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(this.f.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.05mG
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                C1493805mH c1493805mH = this.a;
                if (c1493805mH.g != null) {
                    Rect rect = new Rect();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(c1493805mH.f, rect);
                    int i = c1493805mH.a.getContext().getResources().getConfiguration().orientation;
                    int bottom = c1493805mH.g.getBottom() - rect.bottom;
                    int[] iArr = new int[2];
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(c1493805mH.f, iArr);
                    int height = iArr[1] + c1493805mH.f.getHeight();
                    if (bottom >= 0) {
                        if (i == 1) {
                            if (c1493805mH.d != bottom && c1493805mH.e != height) {
                                c1493805mH.d = bottom;
                                c1493805mH.e = height;
                                C1492905m8 c1492905m8 = new C1492905m8(bottom, height, i);
                                InterfaceC1493605mF interfaceC1493605mF = c1493805mH.b;
                                if (interfaceC1493605mF != null) {
                                    interfaceC1493605mF.LIZ(c1492905m8);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        if (c1493805mH.c == bottom || c1493805mH.e == height) {
                            return;
                        }
                        c1493805mH.c = bottom;
                        c1493805mH.e = height;
                        C1492905m8 c1492905m82 = new C1492905m8(bottom, height, i);
                        InterfaceC1493605mF interfaceC1493605mF2 = c1493805mH.b;
                        if (interfaceC1493605mF2 == null) {
                            return;
                        }
                        interfaceC1493605mF2.LIZ(c1492905m82);
                    }
                }
            }
        });
    }
}
