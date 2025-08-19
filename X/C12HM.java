package X;

import X.C12HM;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS138S0101000_39;
import kotlin.jvm.internal.ALambdaS52S0001000_39;
import kotlin.jvm.internal.ALambdaS87S0201000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12HM, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12HM {
    public final C12HN LIZ = new C12HN();

    public final void LJ() {
        C19770212Gr.LIZ(this, new ALambdaS138S0101000_39(R.layout.__res_0x7f0d0b9c, new InterfaceC1244704nC() { // from class: X.04nA
            @Override // X.InterfaceC1244704nC
            public final void LIZ(View view, C1244604nB c1244604nB, InterfaceC1244304n8 dialogInteractListener) {
                int i;
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(dialogInteractListener, "dialogInteractListener");
                if (c1244604nB == null) {
                    return;
                }
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v02);
                textView.setText(c1244604nB.LIZ);
                String str = c1244604nB.LIZ;
                int i2 = 0;
                if (str != null && str.length() != 0) {
                    i = 0;
                } else {
                    i = 8;
                }
                textView.setVisibility(i);
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gfd)).setText(c1244604nB.LIZIZ);
                TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3vg_res_0x7f0ac1c0);
                textView2.setText(view.getContext().getString(R.string.__res_0x7f114fd4));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS40S0100000_2(dialogInteractListener, 4356));
                TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ehv);
                textView3.setText(c1244604nB.LIZIZ);
                String str2 = c1244604nB.LIZIZ;
                if (str2 == null || str2.length() == 0) {
                    i2 = 8;
                }
                textView3.setVisibility(i2);
                TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n_l_res_0x7f0a5f38);
                textView4.setText(view.getContext().getString(R.string.__res_0x7f114fd6));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView4, new ACListenerS40S0100000_2(dialogInteractListener, 4357));
            }
        }, 1));
    }

    public static void LIZJ(C12HM c12hm) {
        C19770212Gr.LIZ(c12hm, new ALambdaS87S0201000_39(R.layout.__res_0x7f0d4413, new InterfaceC1244704nC() { // from class: X.04n9
            @Override // X.InterfaceC1244704nC
            public final void LIZ(View view, C1244604nB c1244604nB, InterfaceC1244304n8 dialogInteractListener) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(dialogInteractListener, "dialogInteractListener");
                Context context = view.getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                ((Activity) context).getWindow().setLayout(-1, -1);
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hor)).setText(view.getContext().getString(R.string.__res_0x7f1165db));
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kcy)).setText(view.getContext().getString(R.string.__res_0x7f1165da));
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kcn);
                textView.setText(view.getContext().getString(R.string.__res_0x7f1165d8));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(dialogInteractListener, 4358));
                TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kdn);
                textView2.setText(view.getContext().getString(R.string.__res_0x7f1165d9));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS40S0100000_2(dialogInteractListener, 4359));
            }
        }, (InterfaceC19771212Hb) null, 3));
    }

    public final void LIZ(int i) {
        C19770212Gr.LIZ(this, new ALambdaS52S0001000_39(i, 1));
    }

    public final void LIZIZ(final float f) {
        C19770212Gr.LIZ(this, new Function1<C12HM, Unit>() { // from class: com.bytedance.ies.outertest.cn.UIConfig$Builder$setBackgroundRadius$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C12HM c12hm) {
                c12hm.LIZ.LIZLLL = f;
                return Unit.INSTANCE;
            }
        });
    }

    public final void LIZLLL(int i) {
        C19770212Gr.LIZ(this, new ALambdaS52S0001000_39(i, 2));
    }

    public final void LJFF(Drawable drawable) {
        C19770212Gr.LIZ(this, new ALambdaS923S0100000_39(drawable, 433));
    }

    public final void LJI(C1359060lMT c1359060lMT) {
        C19770212Gr.LIZ(this, new ALambdaS923S0100000_39(c1359060lMT, 434));
    }
}
