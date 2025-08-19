package com.bytedance.android.live.profit.fansclub.widget.entrance.mviview;

import X.AbstractC21084817Wh;
import X.AbstractC21106817bz;
import X.C17ZE;
import X.C17ZG;
import X.C21108817cJ;
import X.C21108917cK;
import X.C21111217ch;
import X.InterfaceC21117017dd;
import Y.ACListenerS43S0100000_6;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes39.dex */
public final class SingleCommonVipMVIView extends AbstractC21106817bz<C17ZE, C17ZG, AbstractC21084817Wh> {
    public final ViewGroup LJII;
    public final View LJIIIIZZ;
    public final HSImageView LJIIIZ;

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJI() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LJIIIIZZ, new ACListenerS43S0100000_6(this, 217));
    }

    @Override // X.InterfaceC21107417c5
    public final void LIZ(C21108917cK<C17ZE> c21108917cK) {
        Intrinsics.checkNotNullParameter(c21108917cK, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(7);
        ((ArrayList) c21108917cK.LIZ).add(new C21108817cJ(this, aFLambdaS458S0000000_43));
    }

    public SingleCommonVipMVIView(Context context, ViewGroup containerView) throws Throwable {
        HSImageView hSImageView;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        this.LJII = containerView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d41d1, containerView, true);
        this.LJIIIIZZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4ur_res_0x7f0ac7ee);
        } else {
            hSImageView = null;
        }
        this.LJIIIZ = hSImageView;
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LIZIZ(C21111217ch c21111217ch, MVIState mVIState) {
        int i;
        C17ZG state = (C17ZG) mVIState;
        Intrinsics.checkNotNullParameter(c21111217ch, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        ReadOnlyProperty readOnlyProperty = state.LIZ;
        KProperty<?>[] kPropertyArr = C17ZG.LIZJ;
        InterfaceC21117017dd interfaceC21117017dd = (InterfaceC21117017dd) readOnlyProperty.getValue(state, kPropertyArr[0]);
        Object objLIZ = c21111217ch.LIZJ.LIZ(interfaceC21117017dd);
        if (objLIZ != null) {
            c21111217ch.LIZIZ.LIZ.invoke(interfaceC21117017dd);
            boolean zBooleanValue = ((Boolean) objLIZ).booleanValue();
            ViewGroup viewGroup = this.LJII;
            if (zBooleanValue) {
                i = 0;
            } else {
                i = 8;
            }
            viewGroup.setVisibility(i);
        }
        InterfaceC21117017dd interfaceC21117017dd2 = (InterfaceC21117017dd) state.LIZIZ.getValue(state, kPropertyArr[1]);
        Object objLIZ2 = c21111217ch.LIZJ.LIZ(interfaceC21117017dd2);
        if (objLIZ2 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(interfaceC21117017dd2);
            ImageUtil.LJ(this.LJIIIZ, (IImageModel) objLIZ2, 0);
        }
    }
}
