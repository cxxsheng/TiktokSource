package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;

/* renamed from: X.0hhG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public abstract class AbstractC1218190hhG {
    public abstract ArrayList<C1218200hhH> LIZJ();

    public final String LIZ(Aweme aweme) {
        C1218200hhH c1218200hhHLIZLLL = LIZLLL(aweme);
        if (c1218200hhHLIZLLL != null) {
            return c1218200hhHLIZLLL.LIZIZ();
        }
        return null;
    }

    public final String LIZIZ(Aweme aweme) {
        C1218200hhH c1218200hhHLIZLLL = LIZLLL(aweme);
        if (c1218200hhHLIZLLL != null) {
            return c1218200hhHLIZLLL.LIZLLL();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0075 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x000b A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1218200hhH LIZLLL(com.ss.android.ugc.aweme.feed.model.Aweme r12) {
        /*
            r11 = this;
            r7 = 0
            if (r12 == 0) goto L7b
            java.util.ArrayList r0 = r11.LIZJ()
            java.util.Iterator r10 = r0.iterator()
        Lb:
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto L7b
            java.lang.Object r6 = r10.next()
            X.0hhH r6 = (X.C1218200hhH) r6
            java.lang.String r2 = r6.LIZ()
            if (r2 == 0) goto Lb
            int r1 = r2.hashCode()
            r0 = -1357712437(0xffffffffaf12f3cb, float:-1.3365235E-10)
            r8 = 1
            r9 = 0
            if (r1 == r0) goto L4c
            r0 = 3107580(0x2f6afc, float:4.354647E-39)
            if (r1 == r0) goto L3b
            r0 = 1544803905(0x5c13d641, float:1.66449585E17)
            if (r1 != r0) goto Lb
            java.lang.String r0 = "default"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Lb
            return r6
        L3b:
            java.lang.String r0 = "ecom"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Lb
            com.ss.ugc.aweme.VisualSearchStructV3 r0 = r12.visualSearchInfo
            if (r0 == 0) goto Lb
            boolean r0 = r0.isEcomImg
            if (r0 != r8) goto Lb
            return r6
        L4c:
            java.lang.String r0 = "client"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Lb
            java.lang.String[] r5 = r6.LIZJ()
            if (r5 == 0) goto L79
            int r4 = r5.length
            r3 = 0
        L5c:
            if (r3 >= r4) goto L79
            r2 = r5[r3]
            java.lang.String r1 = r12.getDesc()
            if (r1 == 0) goto L76
            r0 = 2
            boolean r0 = kotlin.text.StringsKt.contains$default(r1, r2, r9, r0, r7)
            if (r0 != r8) goto L76
        L6d:
            com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil r0 = com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil.INSTANCE
            boolean r0 = r0.isNotNullOrEmpty(r2)
            if (r0 == 0) goto Lb
            return r6
        L76:
            int r3 = r3 + 1
            goto L5c
        L79:
            r2 = r7
            goto L6d
        L7b:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1218190hhG.LIZLLL(com.ss.android.ugc.aweme.feed.model.Aweme):X.0hhH");
    }
}
