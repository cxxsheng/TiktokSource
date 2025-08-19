package X;

import Y.ARunnableS170S0200000_39;
import com.ss.android.ad.applinksdk.model.AppLinkResult;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12Vk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19808512Vk implements C12WO {
    @Override // X.C12WO
    public final AppLinkResult intercept(C12WB chain) {
        long j;
        Intrinsics.checkNotNullParameter(chain, "chain");
        C19807512Va nativeAppLinkModel = chain.LIZIZ.LIZ;
        Intrinsics.checkNotNullParameter(nativeAppLinkModel, "nativeAppLinkModel");
        C19808612Vl.LIZJ("applink_click", null, nativeAppLinkModel);
        C11ZY c11zy = chain.LIZIZ.LIZ.LIZ;
        if (c11zy != null && c11zy.LIZLLL) {
            ARunnableS170S0200000_39 aRunnableS170S0200000_39 = new ARunnableS170S0200000_39(this, chain, 4);
            if (c11zy != null) {
                j = c11zy.LJ;
            } else {
                j = 500;
            }
            C0H8V.LIZIZ(aRunnableS170S0200000_39, j);
            AppLinkResult.Type.Companion.getClass();
            AppLinkResult.Message.Companion.getClass();
            return new AppLinkResult(1, 10);
        }
        return LIZ(chain);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x01bb  */
    /* JADX WARN: Type inference failed for: r4v0, types: [T, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ad.applinksdk.model.AppLinkResult LIZ(X.C12WB r12) {
        /*
            Method dump skipped, instructions count: 446
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19808512Vk.LIZ(X.12WB):com.ss.android.ad.applinksdk.model.AppLinkResult");
    }
}
