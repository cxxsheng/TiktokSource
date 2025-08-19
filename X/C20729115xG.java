package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;

/* renamed from: X.15xG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20729115xG extends C20707215tj {
    public final /* synthetic */ String LIZ;
    public final /* synthetic */ C20728915xE LIZIZ;

    @Override // X.C20707215tj
    public final void LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init plugin fail");
        sb.append(this.LIZIZ.LJJJ);
        CrashlyticsWrapper.logException(new Exception(StringBuilderCache.release(sb)));
        this.LIZIZ.LJIIJJI();
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0130  */
    @Override // X.C20707215tj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            Method dump skipped, instructions count: 522
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20729115xG.LIZ():void");
    }

    public C20729115xG(C20728915xE c20728915xE, String str) {
        this.LIZIZ = c20728915xE;
        this.LIZ = str;
    }
}
