package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lif, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1372820lif extends PopupWindow {
    public final View LIZ;
    public Function0<Unit> LIZIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1372820lif(FragmentActivity activity) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        FrameLayout frameLayout = new FrameLayout(activity);
        this.LIZ = frameLayout;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -1));
        setContentView(frameLayout);
        setSoftInputMode(48);
        setInputMethodMode(2);
        setWidth(0);
        setHeight(-1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(frameLayout.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0lig
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                C1372820lif this$0 = this.a;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Function0<Unit> function0 = this$0.LIZIZ;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        });
    }
}
