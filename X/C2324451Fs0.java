package X;

import Y.ACListenerS3S0401000_16;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.event.EcomModuleViewEvent;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1Fs0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2324451Fs0 extends AbstractC2324371Frs<C2324481Fs3> implements InterfaceC1830370xce {
    public final LinearLayout d;
    public final TextView e;
    public final TextView f;
    public final /* synthetic */ C2324461Fs1 g;

    @Override // X.AbstractC2324271Fri, X.AbstractC2294591Ekw, X.InterfaceC2294611Eky
    public final int LJIIL() {
        return C047S.LIZ(4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1830370xce
    public final int LLZ() {
        C2324481Fs3 c2324481Fs3 = (C2324481Fs3) this.b;
        if (c2324481Fs3 != null) {
            return c2324481Fs3.LJIIJ;
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC2324261Frh, X.AbstractC2294591Ekw
    public final void LLJILJIL() {
        super.LLJILJIL();
        final C2324481Fs3 c2324481Fs3 = (C2324481Fs3) this.b;
        if (c2324481Fs3 == null) {
            return;
        }
        LinearLayout linearLayout = this.d;
        final C2324461Fs1 c2324461Fs1 = this.g;
        TimonTransmit.android_view_View_post(linearLayout, new Runnable() { // from class: X.1Fs2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (c2324461Fs1.LIZJ.contains(Integer.valueOf(c2324481Fs3.hashCode()))) {
                    return;
                }
                c2324461Fs1.LIZJ.add(Integer.valueOf(c2324481Fs3.hashCode()));
                int size = c2324481Fs3.LJI.size();
                if (size <= 0) {
                    return;
                }
                EcomModuleViewEvent ecomModuleViewEvent = new EcomModuleViewEvent();
                C2324481Fs3 c2324481Fs32 = c2324481Fs3;
                C2324461Fs1 c2324461Fs12 = c2324461Fs1;
                C2324451Fs0 c2324451Fs0 = this;
                ecomModuleViewEvent.LJ = "guess_query";
                ecomModuleViewEvent.LJIIJ = Integer.valueOf(size);
                ecomModuleViewEvent.LIZLLL = c2324481Fs32.LJIIIZ;
                ShoppingGuideViewModel shoppingGuideViewModel = c2324461Fs12.LIZ;
                c2324451Fs0.itemView.getContext();
                ecomModuleViewEvent.LIZJ(shoppingGuideViewModel, null, null);
                int i = 0;
                do {
                    C21292518Ee c21292518Ee = (C21292518Ee) CollectionsKt___CollectionsKt.getOrNull(c2324481Fs3.LJI, i);
                    if (c21292518Ee != null) {
                        EcomModuleViewEvent ecomModuleViewEvent2 = new EcomModuleViewEvent();
                        C2324481Fs3 c2324481Fs33 = c2324481Fs3;
                        C2324461Fs1 c2324461Fs13 = c2324461Fs1;
                        C2324451Fs0 c2324451Fs02 = this;
                        ecomModuleViewEvent2.LJ = "guess_query";
                        ecomModuleViewEvent2.LJIIIIZZ = c21292518Ee.LIZ;
                        ecomModuleViewEvent2.LJII = c21292518Ee.LIZIZ;
                        ecomModuleViewEvent2.LJIIIZ = Integer.valueOf(i + 1);
                        ecomModuleViewEvent2.LIZLLL = c2324481Fs33.LJIIIZ;
                        ShoppingGuideViewModel shoppingGuideViewModel2 = c2324461Fs13.LIZ;
                        c2324451Fs02.itemView.getContext();
                        ecomModuleViewEvent2.LIZJ(shoppingGuideViewModel2, null, null);
                    }
                    i++;
                } while (i < size);
            }
        });
    }

    @Override // X.AbstractC2324371Frs, X.AbstractC2324261Frh, X.AbstractC2324271Fri, X.AbstractC2294591Ekw
    public final void onBind(Object obj) {
        C08K0 c08k0;
        C2324481Fs3 data = (C2324481Fs3) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        super.onBind(data);
        C2322421Foj.LIZLLL(this.e, this.g.LIZ, data.LJFF);
        int size = data.LJI.size() - this.d.getChildCount();
        if (size > 0) {
            int i = 0;
            do {
                Context context = this.d.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C08K0 c08k02 = new C08K0(context);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                if (this.d.getChildCount() > 0) {
                    layoutParams.setMargins(0, C047S.LIZ(8), 0, 0);
                }
                this.d.addView(c08k02, layoutParams);
                i++;
            } while (i < size);
        }
        int childCount = this.d.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            C21292518Ee c21292518Ee = (C21292518Ee) CollectionsKt___CollectionsKt.getOrNull(data.LJI, i2);
            if (c21292518Ee == null) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.d, i2);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setVisibility(8);
                }
            } else {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.d, i2);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 != null) {
                    C2324461Fs1 c2324461Fs1 = this.g;
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.setVisibility(0);
                    if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 instanceof C08K0) && (c08k0 = (C08K0) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2) != null) {
                        c08k0.setSugText(c21292518Ee.LIZ);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2, new ACListenerS3S0401000_16(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2, c2324461Fs1, c21292518Ee, data, i2, 0));
                }
            }
        }
        SpannableStringBuilder spannableStringBuilder = data.LJII;
        if (spannableStringBuilder != null) {
            C2324461Fs1 c2324461Fs12 = this.g;
            this.f.setVisibility(0);
            C2322421Foj.LIZLLL(this.f, c2324461Fs12.LIZ, spannableStringBuilder);
            return;
        }
        this.f.setVisibility(8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2324451Fs0(C2324461Fs1 c2324461Fs1, View itemView) {
        super(itemView, c2324461Fs1.LIZ);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.g = c2324461Fs1;
        this.d = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.pta);
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tv_text);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1s3_res_0x7f0ab4c0);
    }
}
