package X;

import Y.ACListenerS35S0300000_36;
import android.content.Context;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.services.DiskCacheService;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xe3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1831240xe3 extends AbstractC2246591Cpi implements ByteXGenericLifecycleObserver {
    public final Function0<Unit> i;
    public final Context j;
    public final View k;
    public final boolean l;

    @Override // X.AbstractC2246591Cpi
    public final void LJIIIIZZ() {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_STOP) {
            onActivityStop();
        }
    }

    @Override // X.AbstractC2246591Cpi
    public final View LIZIZ() {
        return this.k;
    }

    @Override // X.AbstractC2246591Cpi
    public final boolean LIZLLL() {
        return this.l;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onActivityStop() {
        LIZ(true);
    }

    @Override // X.AbstractC2246591Cpi
    public final void LJIIJ() {
        this.b = true;
        this.i.invoke();
    }

    @Override // X.AbstractC2246591Cpi
    public final void LJIIIZ() {
        super.LJIIIZ();
        Object obj = this.j;
        if (obj instanceof LifecycleOwner) {
            ((LifecycleOwner) obj).getLifecycle().removeObserver(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1831240xe3(Context context, Function0 showCallback) throws Throwable {
        super("TopRemindDialog");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(showCallback, "showCallback");
        this.i = showCallback;
        this.j = context;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d4410, new FrameLayout(context), false);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._3te_res_0x7f0ac16d);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._3td_res_0x7f0ac16c);
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.nv2);
        Map<String, String> map = C1831250xe4.LIZ;
        C1831260xe5 c1831260xe5 = new C1831260xe5(R.string.__res_0x7f11b502, "top_dialog_title");
        Intrinsics.checkNotNull(textView);
        C1831250xe4.LIZ(c1831260xe5, textView);
        C1831260xe5 c1831260xe52 = new C1831260xe5(R.string.__res_0x7f11b501, "top_dialog_text");
        Intrinsics.checkNotNull(textView2);
        C1831250xe4.LIZ(c1831260xe52, textView2);
        C1831260xe5 c1831260xe53 = new C1831260xe5(R.string.__res_0x7f11b503, "top_dialog_jump_text");
        Intrinsics.checkNotNull(textView3);
        C1831250xe4.LIZ(c1831260xe53, textView3);
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.TextReverse));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS35S0300000_36(context, DiskCacheService.LJII(), this, 0));
        textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView3.getResources(), R.color.__res_0x7f060941));
        textView3.setTypeface(Typeface.DEFAULT_BOLD);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "apply(...)");
        this.k = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.l = true;
        if (context instanceof LifecycleOwner) {
            ((LifecycleOwner) context).getLifecycle().addObserver(this);
        }
    }
}
