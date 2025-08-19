package X;

import Y.ACListenerS16S0200000_2;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Jo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1374905Jo extends UIScene<C1375105Jq, C1239804mP> {
    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        DmtTextView dmtTextView = (DmtTextView) findViewById(R.id.xoc);
        View viewFindViewById = findViewById(R.id.u5z);
        if (getUiStates().getState().LIZ) {
            if (dmtTextView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS16S0200000_2(dmtTextView, this, 1158));
            }
            if (viewFindViewById != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS16S0200000_2(viewFindViewById, this, 1159));
            }
            if (dmtTextView != null) {
                dmtTextView.setText(getUiStates().getState().LIZIZ);
                dmtTextView.setContentDescription(getUiStates().getState().LIZIZ);
            }
            Drawable drawable = getUiStates().getState().LIZJ.LIZLLL;
            if (drawable != null && viewFindViewById != null) {
                viewFindViewById.setBackground(drawable);
            }
            TextView textView = (TextView) findViewById(R.id.u7a);
            if (textView != null) {
                textView.setCompoundDrawablesWithIntrinsicBounds(getUiStates().getState().LIZJ.LIZ, 0, 0, 0);
                textView.setText(getUiStates().getState().LIZJ.LIZIZ);
                textView.setContentDescription(getUiStates().getState().LIZJ.LIZJ);
                if (viewFindViewById != null) {
                    viewFindViewById.setContentDescription(getUiStates().getState().LIZJ.LIZJ);
                    return;
                }
                return;
            }
            return;
        }
        if (dmtTextView != null) {
            C1373670lk2.LIZJ(dmtTextView);
        }
        if (viewFindViewById == null) {
            return;
        }
        C1373670lk2.LIZJ(viewFindViewById);
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2e30, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
