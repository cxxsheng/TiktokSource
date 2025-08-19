package X;

import android.content.Context;
import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.event.EcomModuleClickEvent;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FsA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2324551FsA implements C0QPJ, C0QPL {
    public final ShoppingGuideViewModel LIZ;
    public final InterfaceC2325171FtA LIZIZ;
    public final C2324421Frx LIZJ;
    public final C2325121Ft5 LIZLLL;
    public final InterfaceC2324561FsB LJ;

    @Override // X.C0QPJ
    public final void LIZ(View view, C21292518Ee sug, C2324481Fs3 uiData, int i) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(sug, "sug");
        Intrinsics.checkNotNullParameter(uiData, "uiData");
        LIZJ(view, sug.LIZ, sug.LIZIZ, uiData, i, uiData.LJIIIZ, "guess_query");
    }

    @Override // X.C0QPL
    public final void LIZIZ(View view, C21292518Ee sug, C2324491Fs4 uiData, int i) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(sug, "sug");
        Intrinsics.checkNotNullParameter(uiData, "uiData");
        LIZJ(view, sug.LIZ, sug.LIZIZ, uiData, i, uiData.LJIIJ, "guess_query_text");
    }

    public C2324551FsA(ShoppingGuideViewModel shoppingGuideViewModel, InterfaceC2325171FtA messageMiddleware, C2324421Frx listController, C2325121Ft5 sessionIdHolder, InterfaceC2324561FsB systemUIHandler) {
        Intrinsics.checkNotNullParameter(messageMiddleware, "messageMiddleware");
        Intrinsics.checkNotNullParameter(listController, "listController");
        Intrinsics.checkNotNullParameter(sessionIdHolder, "sessionIdHolder");
        Intrinsics.checkNotNullParameter(systemUIHandler, "systemUIHandler");
        this.LIZ = shoppingGuideViewModel;
        this.LIZIZ = messageMiddleware;
        this.LIZJ = listController;
        this.LIZLLL = sessionIdHolder;
        this.LJ = systemUIHandler;
    }

    public final void LIZJ(View view, String str, String str2, InterfaceC1101290eei interfaceC1101290eei, int i, String str3, String str4) {
        Context context = view.getContext();
        if (this.LIZIZ.isWorking()) {
            C2325861FuH.LIZJ(this.LIZ, context, R.string.__res_0x7f111814, this.LIZLLL.LIZ());
            return;
        }
        this.LIZJ.LJIIJ(interfaceC1101290eei);
        this.LJ.LIZIZ(new C2301781EwX(str, "bottom_sug", str2));
        EcomModuleClickEvent ecomModuleClickEvent = new EcomModuleClickEvent();
        ecomModuleClickEvent.LJ = str4;
        ecomModuleClickEvent.LJIIIIZZ = str;
        ecomModuleClickEvent.LJII = str2;
        ecomModuleClickEvent.LJIIIZ = Integer.valueOf(i);
        ecomModuleClickEvent.LIZLLL = str3;
        ecomModuleClickEvent.LIZJ(this.LIZ, null, null);
    }
}
