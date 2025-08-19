package X;

import Y.ACListenerS6S0300000_4;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.BehaviorAIDelegate;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.event.EcomModuleViewEvent;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideViewModel;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FsN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2324681FsN extends AbstractC2294651El2<C2325361FtT, C2324691FsO> {
    public final ShoppingGuideViewModel LIZ;
    public final InterfaceC2232408i7 LIZIZ;
    public final Set<Long> LIZJ;

    @Override // X.AbstractC2294651El2
    public final boolean LIZIZ(int i) {
        return i == 13;
    }

    @Override // X.AbstractC2294651El2
    public final int LIZ(InterfaceC1101290eei data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return 13;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.1FsO] */
    @Override // X.AbstractC2294651El2
    public final C2324691FsO LIZJ(ViewGroup parent) throws Throwable {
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
        final View viewLIZIZ = C19281310Oq.LIZIZ(activity, R.layout.__res_0x7f0d0786, context2, parent);
        return new AbstractC2294591Ekw<C2325361FtT>(this, viewLIZIZ) { // from class: X.1FsO
            public final TextView a;
            public C2325361FtT b;
            public final /* synthetic */ C2324681FsN c;

            @Override // X.AbstractC2294591Ekw
            public final void LLJILJIL() {
                String str;
                C2325391FtW c2325391FtW;
                C2324811Fsa c2324811Fsa;
                C2325361FtT c2325361FtT = this.b;
                if (c2325361FtT != null) {
                    long j = c2325361FtT.LIZLLL;
                    if (this.c.LIZJ.contains(Long.valueOf(j))) {
                        return;
                    }
                    this.c.LIZJ.add(Long.valueOf(j));
                    EcomModuleViewEvent ecomModuleViewEvent = new EcomModuleViewEvent();
                    C2324681FsN c2324681FsN = this.c;
                    C2325361FtT c2325361FtT2 = this.b;
                    if (c2325361FtT2 != null && (c2325391FtW = c2325361FtT2.LIZJ) != null && (c2324811Fsa = c2325391FtW.LIZLLL) != null) {
                        str = c2324811Fsa.LIZ;
                    } else {
                        str = null;
                    }
                    ecomModuleViewEvent.LIZLLL = str;
                    ecomModuleViewEvent.LJI = "retry_send";
                    ShoppingGuideViewModel shoppingGuideViewModel = c2324681FsN.LIZ;
                    this.itemView.getContext();
                    ecomModuleViewEvent.LIZJ(shoppingGuideViewModel, null, null);
                }
            }

            @Override // X.AbstractC2294591Ekw
            public final void onBind(C2325361FtT c2325361FtT) {
                C2325361FtT data = c2325361FtT;
                Intrinsics.checkNotNullParameter(data, "data");
                this.b = data;
                TextView textView = this.a;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS6S0300000_4(textView, this.c, data, 19));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewLIZIZ);
                Intrinsics.checkNotNullParameter(viewLIZIZ, "itemView");
                this.c = this;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.x73);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                this.a = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            }
        };
    }

    public C2324681FsN(ShoppingGuideViewModel shoppingGuideViewModel, BehaviorAIDelegate handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.LIZ = shoppingGuideViewModel;
        this.LIZIZ = handler;
        this.LIZJ = new LinkedHashSet();
    }
}
