package com.bytedance.android.livesdk.feedback.view.feedback;

import X.C915170ZoW;
import X.C915210Zoa;
import X.InterfaceC910080ZgJ;
import X.InterfaceC915160ZoV;
import X.InterfaceC915200ZoZ;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.card.AnnieCard;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.jsb.IExternalBrowserService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class LynxFeedbackView implements InterfaceC915160ZoV {
    public final Context LIZ;
    public final C915170ZoW LIZIZ;
    public final Function0<Unit> LIZJ;
    public final C915210Zoa LIZLLL;
    public final Lazy LJ;

    @Override // X.InterfaceC915160ZoV
    public final /* synthetic */ void onDestroy() {
    }

    @Override // X.InterfaceC915160ZoV
    public final /* synthetic */ void onSlide() {
    }

    @Override // X.InterfaceC915160ZoV
    public final void onViewCreated(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // X.InterfaceC915160ZoV
    public final void n1() {
        ((IExternalBrowserService) ServiceManager.LJIIJ(IExternalBrowserService.class)).enqueueEvent("webcast.feedback.pause", new JSONObject());
    }

    @Override // X.InterfaceC915160ZoV
    public final void startRoom() {
        ((IExternalBrowserService) ServiceManager.LJIIJ(IExternalBrowserService.class)).enqueueEvent("webcast.feedback.play", new JSONObject());
    }

    @Override // X.InterfaceC915160ZoV
    public final void LIZ() {
        WebView webView;
        InterfaceC915200ZoZ interfaceC915200ZoZ = (InterfaceC915200ZoZ) this.LJ.getValue();
        HybridCard view = null;
        if (interfaceC915200ZoZ != null) {
            view = interfaceC915200ZoZ.getView();
        }
        if ((view instanceof AnnieCard) && view != null) {
            View hybridView = view.getHybridView();
            if ((hybridView instanceof WebView) && (webView = (WebView) hybridView) != null) {
                webView.getSettings().setCacheMode(2);
            }
            view.load(null, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0102  */
    @Override // X.InterfaceC915160ZoV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void rg(com.bytedance.android.live.base.model.feedback.FeedbackCard r6) {
        /*
            Method dump skipped, instructions count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.feedback.view.feedback.LynxFeedbackView.rg(com.bytedance.android.live.base.model.feedback.FeedbackCard):void");
    }

    @Override // X.InterfaceC915160ZoV
    public final View qg(LayoutInflater inflater, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        InterfaceC915200ZoZ interfaceC915200ZoZ = (InterfaceC915200ZoZ) this.LJ.getValue();
        if (interfaceC915200ZoZ != null) {
            return interfaceC915200ZoZ.getView();
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0Zoa] */
    public LynxFeedbackView(Context context, C915170ZoW feedbackContext, Function0<Unit> onSubmit) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(feedbackContext, "feedbackContext");
        Intrinsics.checkNotNullParameter(onSubmit, "onSubmit");
        this.LIZ = context;
        this.LIZIZ = feedbackContext;
        this.LIZJ = onSubmit;
        this.LIZLLL = new InterfaceC910080ZgJ() { // from class: X.0Zoa
            @Override // X.InterfaceC910080ZgJ
            public final void LIZ() {
            }

            @Override // X.InterfaceC910080ZgJ
            public final void onLoadSucceed() {
            }

            @Override // X.InterfaceC910080ZgJ
            public final void onClose() {
                this.LIZ.LIZJ.invoke();
            }

            @Override // X.InterfaceC910080ZgJ
            public final void LIZIZ(String str, boolean z) {
                this.LIZ.LIZJ.invoke();
            }
        };
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 385));
    }
}
