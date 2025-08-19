package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.topview;

import X.C1486800ogV;
import X.C1644670sn8;
import X.C21108817cJ;
import X.C21108917cK;
import X.C21111217ch;
import X.InterfaceC1486810ogW;
import X.InterfaceC1651560syF;
import Y.ACListenerS43S0100000_6;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.livesdk.gift.framework.base.BaseGiftMVIViewChildNode;
import com.bytedance.android.livesdk.gift.platform.business.config.GiftConfigKey;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopEmptyState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopViewState;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GiftMVIDefaultTopView extends BaseGiftMVIViewChildNode<GiftTopViewState, GiftTopEmptyState, GiftAction> {
    public final DataCenter LJIIL;
    public TextView LJIILIIL;

    @Override // com.bytedance.android.livesdk.gift.framework.base.BaseGiftMVIViewChildNode
    public final int LJIJ() {
        return R.layout.__res_0x7f0d41b8;
    }

    @Override // com.bytedance.android.livesdk.gift.framework.base.BaseGiftMVIViewChildNode
    public final void LJIILLIIL() {
        TextView textView;
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.fug);
        this.LJIILIIL = textView2;
        if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS43S0100000_6(this, 264));
        }
        boolean zIsLogin = ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).isLogin();
        InterfaceC1651560syF interfaceC1651560syF = (InterfaceC1651560syF) C1644670sn8.LIZ().LIZLLL(InterfaceC1651560syF.class);
        IRoom iRoom = (IRoom) this.LJIIL.get("data_room", (String) null);
        if (iRoom != null) {
            iRoom.getOrientation();
        }
        if (interfaceC1651560syF.LJ(zIsLogin) && (textView = this.LJIILIIL) != null) {
            textView.setText(((Number) C1644670sn8.LIZ().LIZJ(GiftConfigKey.KEY_GIFT_DIALOG_DEFAULT_TOP_TEXT, Integer.valueOf(R.string.__res_0x7f11997c))).intValue());
        }
    }

    @Override // X.InterfaceC21107417c5
    public final void LIZ(C21108917cK<GiftTopViewState> c21108917cK) {
        Intrinsics.checkNotNullParameter(c21108917cK, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(64);
        ((ArrayList) c21108917cK.LIZ).add(new C21108817cJ(this, aFLambdaS458S0000000_43));
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LIZIZ(C21111217ch c21111217ch, MVIState state) {
        Intrinsics.checkNotNullParameter(c21111217ch, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftMVIDefaultTopView(Context context, ViewGroup containerView, DataCenter dataCenter) {
        super(context, containerView);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LJIIL = dataCenter;
    }
}
