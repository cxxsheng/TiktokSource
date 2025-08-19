package X;

import Y.ACListenerS85S0100000_49;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.format.live.rips.interaction.cleanscreen.message.FormatLiveBaseMessage;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveLogServiceLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveServiceLogic;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DyG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2277371DyG extends C1E16 {
    public final View a;
    public final HSImageView b;
    public final HSImageView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final FormatLiveServiceLogic g;
    public final FormatLiveLogServiceLogic h;

    @Override // X.C1E16
    public final void unbind() {
        this.b.setImageURI("");
        this.d.setText("");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.d, null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.b, null);
        this.e.setText("");
        this.f.setText("");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2277371DyG(View msgView) {
        super(msgView);
        Intrinsics.checkNotNullParameter(msgView, "msgView");
        this.a = msgView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(msgView, R.id.kvz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(msgView, R.id.kvw);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(msgView, R.id.tv_name);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(msgView, R.id._258_res_0x7f0abd1d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.e = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(msgView, R.id._253_res_0x7f0abd18);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.f = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        Context context = msgView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        RipsScene ripsScene = RipsScene.FamiliarList;
        this.g = (FormatLiveServiceLogic) RipsDslKt.getRipsService(context, FormatLiveServiceLogic.class, ripsScene);
        Context context2 = msgView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.h = (FormatLiveLogServiceLogic) RipsDslKt.getRipsService(context2, FormatLiveLogServiceLogic.class, ripsScene);
    }

    @Override // X.C1E16
    public final void h2(FormatLiveBaseMessage message) {
        C2277931DzA c2277931DzA;
        InterfaceC1162204Zt<String> interfaceC1162204ZtCl1;
        String value;
        Intrinsics.checkNotNullParameter(message, "message");
        C1E1A c1e1a = (C1E1A) message;
        this.c.setVisibility(0);
        this.d.setText(c1e1a.LIZJ);
        FormatLiveServiceLogic formatLiveServiceLogic = this.g;
        if (formatLiveServiceLogic != null && (c2277931DzA = formatLiveServiceLogic.c) != null && (interfaceC1162204ZtCl1 = c2277931DzA.cl1()) != null && (value = interfaceC1162204ZtCl1.getValue()) != null && value.length() > 0) {
            ImageUtil.LJIIL(this.b, new ImageModel(value, CollectionsKt__CollectionsJVMKt.listOf(value)));
        }
        TextView textView = this.e;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c1e1a.LJIIIZ);
        sb.append((char) 65306);
        sb.append(c1e1a.LJIIIIZZ);
        textView.setText(StringBuilderCache.release(sb));
        this.f.setText(c1e1a.LIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.b, new ACListenerS85S0100000_49(this, 3));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.d, new ACListenerS85S0100000_49(this, 4));
    }
}
