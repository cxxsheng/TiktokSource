package X;

import android.net.Uri;
import com.bytedance.android.annie.api.AnnieHelper;
import com.bytedance.android.live.revenue.platform.hybrid.api.HybridType;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17ZM, reason: invalid class name */
/* loaded from: classes39.dex */
public class C17ZM implements C17NQ {
    public Uri LIZ;
    public final C21140417hP LIZIZ;
    public final C21244517yC LIZJ;
    public final Map<String, Object> LIZLLL;

    public C17ZM() {
        Uri EMPTY = Uri.EMPTY;
        Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
        this.LIZ = EMPTY;
        this.LIZIZ = new C21140417hP();
        this.LIZJ = new C21244517yC();
        this.LIZLLL = new LinkedHashMap();
    }

    @Override // X.C17NQ
    public final void LIZ(Function1<? super InterfaceC21187717p2, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        action.invoke(this.LIZIZ);
    }

    @Override // X.C17NQ
    public final void LJ(Function1<? super InterfaceC1641620siD, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        action.invoke(this.LIZJ);
    }

    @Override // X.C17NQ
    public final void LJFF(String url, HybridType hybridType, String str) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(hybridType, "hybridType");
        int i = C1564440qhj.LIZ[hybridType.ordinal()];
        if (i != 1) {
            if (i == 2) {
                Uri uri = AnnieHelper.createLynxSchemeByUrl(url);
                if (str != null && str.length() > 0) {
                    uri.buildUpon().appendQueryParameter("fallback_url", str).build();
                }
                Intrinsics.checkNotNullParameter(uri, "uri");
                this.LIZ = uri;
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        Uri uri2 = AnnieHelper.createH5SchemeByUrl(url);
        Intrinsics.checkNotNullParameter(uri2, "uri");
        this.LIZ = uri2;
    }
}
