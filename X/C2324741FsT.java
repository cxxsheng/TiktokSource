package X;

import android.content.Context;
import android.view.View;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.event.EcomModuleClickEvent;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FsT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2324741FsT implements InterfaceC2326681Fvb {
    public final ShoppingGuideViewModel LIZ;
    public final C2324911Fsk LIZIZ;
    public final String LIZJ;

    @Override // X.InterfaceC2326681Fvb
    public final void LIZ(View widget, String word) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(word, "word");
        Context context = widget.getContext();
        if (context == null) {
            return;
        }
        ShoppingGuideViewModel shoppingGuideViewModel = this.LIZ;
        C2324911Fsk c2324911Fsk = this.LIZIZ;
        if (c2324911Fsk != null) {
            str = c2324911Fsk.LJ;
            str2 = c2324911Fsk.LIZLLL;
            str3 = c2324911Fsk.LJI;
            str4 = c2324911Fsk.LIZ;
            str5 = c2324911Fsk.LIZIZ;
        } else {
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
            str5 = null;
        }
        SmartRouter.buildRoute(context, C2324991Fss.LJI(shoppingGuideViewModel, word, C1027800ckB.LIZ(str, str2, str3, str4, str5), "word")).open();
        C2324911Fsk c2324911Fsk2 = this.LIZIZ;
        EcomModuleClickEvent ecomModuleClickEvent = new EcomModuleClickEvent();
        if (c2324911Fsk2 != null) {
            str6 = c2324911Fsk2.LJ;
            str7 = c2324911Fsk2.LIZLLL;
            str8 = c2324911Fsk2.LJI;
            str9 = c2324911Fsk2.LIZ;
            str10 = c2324911Fsk2.LIZIZ;
        } else {
            str6 = null;
            str7 = null;
            str8 = null;
            str9 = null;
            str10 = null;
        }
        ecomModuleClickEvent.LJIIJ = C1027800ckB.LIZ(str6, str7, str8, str9, str10);
        ecomModuleClickEvent.LJIIJJI = this.LIZJ;
        ecomModuleClickEvent.LJIIL = c2324911Fsk2;
        ecomModuleClickEvent.LJFF = word;
        ecomModuleClickEvent.LJ = "blue_word";
        ecomModuleClickEvent.LIZJ(this.LIZ, null, null);
    }

    public C2324741FsT(ShoppingGuideViewModel shoppingGuideViewModel, C2324911Fsk c2324911Fsk, String str) {
        this.LIZ = shoppingGuideViewModel;
        this.LIZIZ = c2324911Fsk;
        this.LIZJ = str;
    }
}
