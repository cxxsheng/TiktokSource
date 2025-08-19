package X;

import Y.ACListenerS5S0300000_3;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.event.EcomModuleViewEvent;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.list.data.ChatReceiveFeedbackStatus;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FsQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2324711FsQ extends AbstractC2324261Frh<C2324971Fsq> implements InterfaceC2324851Fse {
    public final TextView d;
    public final ImageView e;
    public final TextView f;
    public final ImageView g;
    public final View h;
    public final /* synthetic */ C2324701FsP i;

    @Override // X.AbstractC2324271Fri, X.AbstractC2294591Ekw, X.InterfaceC2294611Eky
    public final int LJIIL() {
        return 0;
    }

    @Override // X.AbstractC2324271Fri
    public final View i2() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC2324261Frh, X.AbstractC2294591Ekw
    public final void LLJILJIL() {
        C2324911Fsk c2324911Fsk;
        super.LLJILJIL();
        C2324971Fsq c2324971Fsq = (C2324971Fsq) this.b;
        if (c2324971Fsq == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c2324971Fsq.LJI);
        sb.append('_');
        sb.append("feed_back");
        String strRelease = StringBuilderCache.release(sb);
        if (this.i.LIZJ.contains(strRelease)) {
            return;
        }
        this.i.LIZJ.add(strRelease);
        EcomModuleViewEvent ecomModuleViewEvent = new EcomModuleViewEvent();
        C2324701FsP c2324701FsP = this.i;
        C2324921Fsl c2324921Fsl = c2324971Fsq.LJFF;
        if (c2324921Fsl != null) {
            c2324911Fsk = c2324921Fsl.LIZ;
        } else {
            c2324911Fsk = null;
        }
        ecomModuleViewEvent.LJIILIIL = c2324911Fsk;
        ecomModuleViewEvent.LJFF = "feed_back";
        ecomModuleViewEvent.LJ = "button";
        ShoppingGuideViewModel shoppingGuideViewModel = c2324701FsP.LIZ;
        this.itemView.getContext();
        ecomModuleViewEvent.LIZJ(shoppingGuideViewModel, null, null);
    }

    @Override // X.AbstractC2324261Frh, X.AbstractC2324271Fri, X.AbstractC2294591Ekw
    public final void onBind(Object obj) {
        int i;
        int i2;
        int i3;
        C2324971Fsq data = (C2324971Fsq) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        super.onBind(data);
        this.d.setText(data.LJII);
        this.f.setText(data.LJIIIIZZ);
        ImageView imageView = this.e;
        ChatReceiveFeedbackStatus chatReceiveFeedbackStatus = data.LJIIIZ;
        ChatReceiveFeedbackStatus chatReceiveFeedbackStatus2 = ChatReceiveFeedbackStatus.POSITIVE;
        if (chatReceiveFeedbackStatus == chatReceiveFeedbackStatus2) {
            i = R.drawable.__res_0x7f081204;
        } else {
            i = R.drawable.__res_0x7f081203;
        }
        imageView.setImageResource(i);
        ImageView imageView2 = this.g;
        ChatReceiveFeedbackStatus chatReceiveFeedbackStatus3 = data.LJIIIZ;
        ChatReceiveFeedbackStatus chatReceiveFeedbackStatus4 = ChatReceiveFeedbackStatus.NEGATIVE;
        if (chatReceiveFeedbackStatus3 == chatReceiveFeedbackStatus4) {
            i2 = R.drawable.__res_0x7f081202;
        } else {
            i2 = R.drawable.__res_0x7f081201;
        }
        imageView2.setImageResource(i2);
        TextView textView = this.d;
        Context context = this.h.getContext();
        ChatReceiveFeedbackStatus chatReceiveFeedbackStatus5 = data.LJIIIZ;
        int i4 = R.color.__res_0x7f060862;
        if (chatReceiveFeedbackStatus5 == chatReceiveFeedbackStatus2) {
            i3 = R.color.__res_0x7f060862;
        } else {
            i3 = R.color.__res_0x7f060849;
        }
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor1(context, i3));
        TextView textView2 = this.f;
        Context context2 = this.h.getContext();
        if (data.LJIIIZ != chatReceiveFeedbackStatus4) {
            i4 = R.color.__res_0x7f060849;
        }
        textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor1(context2, i4));
        TextView textView3 = this.d;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS5S0300000_3(textView3, this, data, 16));
        ImageView imageView3 = this.e;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView3, new ACListenerS5S0300000_3(imageView3, this, data, 17));
        TextView textView4 = this.f;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView4, new ACListenerS5S0300000_3(textView4, this, data, 18));
        ImageView imageView4 = this.g;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView4, new ACListenerS5S0300000_3(imageView4, this, data, 19));
        this.h.setPadding(0, 0, 0, C047S.LIZ(8));
    }

    @Override // X.InterfaceC2324851Fse
    public final void F1(View v, C2324971Fsq data) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(data, "data");
        this.i.LIZIZ.F1(v, data);
    }

    @Override // X.InterfaceC2324851Fse
    public final void y0(View v, C2324971Fsq data) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(data, "data");
        this.i.LIZIZ.y0(v, data);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2324711FsQ(C2324701FsP c2324701FsP, View itemView) {
        super(itemView, c2324701FsP.LIZ);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.i = c2324701FsP;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3eg_res_0x7f0abf0c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.d = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.m5__res_0x7f0a5842);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.e = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3ef_res_0x7f0abf0b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.f = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.m5__res_0x7f0a5840);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.g = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.lzn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
    }
}
