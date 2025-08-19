package X;

import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lk2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1373670lk2 {
    public static final void LIZIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(8);
    }

    public static final void LIZJ(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(4);
    }

    public static final void LJI(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(0);
    }

    public static final float LIZ(Context context, float f) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return (f * context.getResources().getDisplayMetrics().density) + 0.5f;
    }

    public static final void LIZLLL(View view, final Function0<Unit> run) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(run, "run");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new AbstractViewOnClickListenerC693200R0x() { // from class: X.0lk4
            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final void LIZ(View view2) {
                run.invoke();
            }
        });
    }

    public static final void LJ(View view, final int i, final Function0<Unit> run) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(run, "run");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new AbstractViewOnClickListenerC1395280mIt(i) { // from class: X.0lk3
            @Override // X.AbstractViewOnClickListenerC1395280mIt
            public final void LIZ(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                run.invoke();
            }
        });
    }
}
