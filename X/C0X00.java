package X;

import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0X00, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X00 extends PopupWindow {
    public final ComponentActivity LIZ;
    public final Lazy LIZIZ;
    public final Rect LIZJ;
    public final HashSet<Function2<Integer, Boolean, Unit>> LIZLLL;
    public final LinearLayout LJ;
    public boolean LJFF;
    public final ViewTreeObserver.OnGlobalLayoutListener LJI;
    public final C845840Wzz LJII;

    public final void LIZ() {
        this.LIZ.getLifecycle().removeObserver(this.LJII);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.LJ.getViewTreeObserver(), this.LJI);
        this.LIZLLL.clear();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(this);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cla.note.ut.KeyboardHeightProvider", "des", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(th);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0Wzz] */
    public C0X00(final View parentView, FragmentActivity activity) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.LIZ = activity;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 178));
        this.LIZJ = new Rect();
        this.LIZLLL = new HashSet<>();
        LinearLayout linearLayout = new LinearLayout(activity);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(-1, -1));
        this.LJ = linearLayout;
        this.LJI = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0X01
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                C0X00 c0x00 = this.a;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(c0x00.LJ, c0x00.LIZJ);
                int iIntValue = ((Number) this.a.LIZIZ.getValue()).intValue();
                C0X00 c0x002 = this.a;
                Rect rect = c0x002.LIZJ;
                int i = iIntValue - (rect.bottom - rect.top);
                boolean z = false;
                if (i < 100) {
                    i = 0;
                } else {
                    z = true;
                }
                c0x002.LJFF = z;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("keyboardHeight ");
                sb.append(i);
                C844080Wx9.LIZ("KeyboardHeightProvider", StringBuilderCache.release(sb));
                C0X00 c0x003 = this.a;
                boolean z2 = c0x003.LJFF;
                if (!c0x003.LIZLLL.isEmpty()) {
                    Iterator<Function2<Integer, Boolean, Unit>> it = c0x003.LIZLLL.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    while (it.hasNext()) {
                        Function2<Integer, Boolean, Unit> next = it.next();
                        Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                        next.invoke(Integer.valueOf(i), Boolean.valueOf(z2));
                    }
                }
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(linearLayout.getViewTreeObserver(), this.LJI);
        setContentView(linearLayout);
        setSoftInputMode(21);
        setInputMethodMode(1);
        setWidth(0);
        setHeight(-1);
        setBackgroundDrawable(new ColorDrawable(0));
        TimonTransmit.android_view_View_post(parentView, new Runnable() { // from class: X.0Wzy
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C0X00 c0x00 = this.a;
                View view = parentView;
                if (!c0x00.isShowing() && view.getWindowToken() != null) {
                    try {
                        c0x00.setBackgroundDrawable(new ColorDrawable(0));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(c0x00, view, 0, 0, 0);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cla.note.ut.KeyboardHeightProvider", "st", "java/lang/Throwable", ProfileManager.VERSION);
                        EnsureManager.ensureNotReachHere(th);
                    }
                }
                C0X00 c0x002 = this.a;
                c0x002.LIZ.getLifecycle().addObserver(c0x002.LJII);
            }
        });
        this.LJII = new LifecycleEventObserver() { // from class: X.0Wzz
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(event, "event");
                if (Intrinsics.areEqual(source, this.a.LIZ) && event == Lifecycle.Event.ON_DESTROY) {
                    this.a.LIZ();
                }
            }
        };
    }
}
