package X;

import Y.ACListenerS17S0300000_16;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.BehaviorAIDelegate;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.event.EcomModuleViewEvent;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideViewModel;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Frr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2324361Frr extends AbstractC2294651El2<C2301671EwM, C2324351Frq> {
    public final ShoppingGuideViewModel LIZ;
    public final InterfaceC674660QRp LIZIZ;
    public final Set<String> LIZJ;

    @Override // X.AbstractC2294651El2
    public final boolean LIZIZ(int i) {
        return i == 102;
    }

    @Override // X.AbstractC2294651El2
    public final int LIZ(InterfaceC1101290eei data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return 102;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.1Frq] */
    @Override // X.AbstractC2294651El2
    public final C2324351Frq LIZJ(ViewGroup parent) throws Throwable {
        Activity activity;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        Context context2 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        final View viewLIZIZ = C19281310Oq.LIZIZ(activity, R.layout.__res_0x7f0d0774, context2, parent);
        return new AbstractC2324371Frs<C2301671EwM>(this, viewLIZIZ) { // from class: X.1Frq
            public final TextView d;
            public final ImageView e;
            public final View f;
            public final /* synthetic */ C2324361Frr g;

            @Override // X.AbstractC2324271Fri
            public final View i2() {
                return this.f;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.AbstractC2324261Frh, X.AbstractC2294591Ekw
            public final void LLJILJIL() {
                C2324911Fsk c2324911Fsk;
                super.LLJILJIL();
                C2301671EwM c2301671EwM = (C2301671EwM) this.b;
                if (c2301671EwM == null) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(c2301671EwM.hashCode());
                sb.append('_');
                sb.append("go_search_all");
                String strRelease = StringBuilderCache.release(sb);
                if (this.g.LIZJ.contains(strRelease)) {
                    return;
                }
                this.g.LIZJ.add(strRelease);
                EcomModuleViewEvent ecomModuleViewEvent = new EcomModuleViewEvent();
                C2324361Frr c2324361Frr = this.g;
                C2324921Fsl c2324921Fsl = c2301671EwM.LJFF;
                if (c2324921Fsl != null) {
                    c2324911Fsk = c2324921Fsl.LIZ;
                } else {
                    c2324911Fsk = null;
                }
                ecomModuleViewEvent.LJIILIIL = c2324911Fsk;
                ecomModuleViewEvent.LJFF = "go_search_all";
                ecomModuleViewEvent.LJ = "button";
                ShoppingGuideViewModel shoppingGuideViewModel = c2324361Frr.LIZ;
                this.itemView.getContext();
                ecomModuleViewEvent.LIZJ(shoppingGuideViewModel, null, null);
            }

            @Override // X.AbstractC2324371Frs, X.AbstractC2324261Frh, X.AbstractC2324271Fri, X.AbstractC2294591Ekw
            public final void onBind(Object obj) {
                C2301671EwM data = (C2301671EwM) obj;
                Intrinsics.checkNotNullParameter(data, "data");
                super.onBind(data);
                this.d.setText(data.LJI);
                this.e.setImageResource(R.drawable.__res_0x7f081200);
                View view = this.f;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS17S0300000_16(this.g, data, view, 2));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewLIZIZ, this.LIZ);
                Intrinsics.checkNotNullParameter(viewLIZIZ, "itemView");
                this.g = this;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.tv_text);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                this.d = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.iv_icon);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                this.e = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.lzn);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
            }
        };
    }

    public C2324361Frr(ShoppingGuideViewModel shoppingGuideViewModel, BehaviorAIDelegate handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.LIZ = shoppingGuideViewModel;
        this.LIZIZ = handler;
        this.LIZJ = new LinkedHashSet();
    }
}
