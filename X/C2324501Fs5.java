package X;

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

/* renamed from: X.1Fs5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2324501Fs5 extends AbstractC2324371Frs<C2324491Fs4> implements InterfaceC1830370xce {
    public final LinearLayout d;
    public final TextView e;
    public final TextView f;
    public final /* synthetic */ C2324521Fs7 g;

    @Override // X.AbstractC2324271Fri, X.AbstractC2294591Ekw, X.InterfaceC2294611Eky
    public final int LJIIL() {
        return C047S.LIZ(4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1830370xce
    public final int LLZ() {
        C2324491Fs4 c2324491Fs4 = (C2324491Fs4) this.b;
        if (c2324491Fs4 != null) {
            return c2324491Fs4.LJIIJJI;
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC2324261Frh, X.AbstractC2294591Ekw
    public final void LLJILJIL() {
        super.LLJILJIL();
        final C2324491Fs4 c2324491Fs4 = (C2324491Fs4) this.b;
        if (c2324491Fs4 == null) {
            return;
        }
        LinearLayout linearLayout = this.d;
        final C2324521Fs7 c2324521Fs7 = this.g;
        TimonTransmit.android_view_View_post(linearLayout, new Runnable() { // from class: X.1Fs6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (c2324521Fs7.LIZJ.contains(Integer.valueOf(c2324491Fs4.hashCode()))) {
                    return;
                }
                c2324521Fs7.LIZJ.add(Integer.valueOf(c2324491Fs4.hashCode()));
                int size = c2324491Fs4.LJI.size();
                if (size <= 0) {
                    return;
                }
                EcomModuleViewEvent ecomModuleViewEvent = new EcomModuleViewEvent();
                C2324491Fs4 c2324491Fs42 = c2324491Fs4;
                C2324521Fs7 c2324521Fs72 = c2324521Fs7;
                C2324501Fs5 c2324501Fs5 = this;
                ecomModuleViewEvent.LJ = "guess_query";
                ecomModuleViewEvent.LJIIJ = Integer.valueOf(size);
                ecomModuleViewEvent.LIZLLL = c2324491Fs42.LJIIJ;
                ShoppingGuideViewModel shoppingGuideViewModel = c2324521Fs72.LIZ;
                c2324501Fs5.itemView.getContext();
                ecomModuleViewEvent.LIZJ(shoppingGuideViewModel, null, null);
                int i = 0;
                do {
                    C21292518Ee c21292518Ee = (C21292518Ee) CollectionsKt___CollectionsKt.getOrNull(c2324491Fs4.LJI, i);
                    if (c21292518Ee != null) {
                        EcomModuleViewEvent ecomModuleViewEvent2 = new EcomModuleViewEvent();
                        C2324491Fs4 c2324491Fs43 = c2324491Fs4;
                        C2324521Fs7 c2324521Fs73 = c2324521Fs7;
                        C2324501Fs5 c2324501Fs52 = this;
                        ecomModuleViewEvent2.LJ = "guess_query_text";
                        ecomModuleViewEvent2.LJIIIIZZ = c21292518Ee.LIZ;
                        ecomModuleViewEvent2.LJII = c21292518Ee.LIZIZ;
                        ecomModuleViewEvent2.LJIIIZ = Integer.valueOf(i + 1);
                        ecomModuleViewEvent2.LIZLLL = c2324491Fs43.LJIIJ;
                        ShoppingGuideViewModel shoppingGuideViewModel2 = c2324521Fs73.LIZ;
                        c2324501Fs52.itemView.getContext();
                        ecomModuleViewEvent2.LIZJ(shoppingGuideViewModel2, null, null);
                    }
                    i++;
                } while (i < size);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0140 A[PHI: r3 r5 r8 r10
      0x0140: PHI (r3v7 java.util.List<java.lang.String>) = (r3v6 java.util.List<java.lang.String>), (r3v10 java.util.List<java.lang.String>) binds: [B:60:0x013d, B:51:0x0113] A[DONT_GENERATE, DONT_INLINE]
      0x0140: PHI (r5v7 java.lang.String) = (r5v6 java.lang.String), (r5v9 java.lang.String) binds: [B:60:0x013d, B:51:0x0113] A[DONT_GENERATE, DONT_INLINE]
      0x0140: PHI (r8v3 float[]) = (r8v2 float[]), (r8v5 float[]) binds: [B:60:0x013d, B:51:0x0113] A[DONT_GENERATE, DONT_INLINE]
      0x0140: PHI (r10v3 java.util.List<java.lang.String>) = (r10v2 java.util.List<java.lang.String>), (r10v5 java.util.List<java.lang.String>) binds: [B:60:0x013d, B:51:0x0113] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00e0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // X.AbstractC2324371Frs, X.AbstractC2324261Frh, X.AbstractC2324271Fri, X.AbstractC2294591Ekw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBind(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 347
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2324501Fs5.onBind(java.lang.Object):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2324501Fs5(C2324521Fs7 c2324521Fs7, View itemView) {
        super(itemView, c2324521Fs7.LIZ);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.g = c2324521Fs7;
        this.d = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.pta);
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tv_text);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1s3_res_0x7f0ab4c0);
    }
}
