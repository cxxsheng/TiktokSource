package X;

import android.view.View;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.stream.intercept.mix.MixCommandInterceptor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0hSK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1208930hSK extends C1209720hTb {
    public boolean LIZ;
    public final RunnableC1208970hSO LIZIZ = new Runnable() { // from class: X.0hSO
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            this.a.LIZ = false;
        }
    };
    public final /* synthetic */ MixCommandInterceptor LIZJ;

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0hSO] */
    public C1208930hSK(MixCommandInterceptor mixCommandInterceptor) {
        this.LIZJ = mixCommandInterceptor;
    }

    @Override // X.InterfaceC1210350hUc
    public final void LIZ(View view, String link) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(link, "link");
        this.LIZ = true;
        TimonTransmit.android_view_View_postDelayed(view, this.LIZIZ, 100L);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0175  */
    @Override // X.InterfaceC1210350hUc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(android.view.View r10, java.lang.String r11, java.util.Map r12) {
        /*
            Method dump skipped, instructions count: 385
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1208930hSK.LIZIZ(android.view.View, java.lang.String, java.util.Map):void");
    }
}
