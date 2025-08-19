package X;

import Y.ACListenerS1S0400000_2;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QUp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C675440QUp extends RecyclerView.ViewHolder {
    public final DuxTextView a;
    public final C675430QUo b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C675440QUp(DuxTextView container, C675430QUo config, Function2<? super String, ? super Integer, Unit> function2) {
        super(container);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = container;
        this.b = config;
        C0QZ3 c0qz3 = new C0QZ3();
        c0qz3.LIZLLL(0);
        c0qz3.LIZIZ(config.LIZJ);
        c0qz3.LIZJ(DimensUtilKt.LIZ(Integer.valueOf(config.LIZ)));
        container.setBackground(c0qz3.LIZ());
        RecyclerView.LayoutParams layoutParams = new RecyclerView.LayoutParams(-2, -2);
        container.setGravity(16);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(container, layoutParams);
        container.setPadding(DimensUtilKt.LIZ(10), DimensUtilKt.LIZ(6), DimensUtilKt.LIZ(10), DimensUtilKt.LIZ(6));
        container.setIncludeFontPadding(false);
        container.setTextColor(config.LJ);
        container.setTextSize(1, 14.0f);
        if (C2268221DjV.LIZ().LJJLIIIJLJLI().isFontScaleMode()) {
            C0QX2.LIZIZ(container, Float.valueOf(1.15f));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(container, new ACListenerS1S0400000_2(container, container, this, function2, 8));
    }
}
