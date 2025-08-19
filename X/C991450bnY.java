package X;

import android.content.Context;
import com.GlobalProxyLancet;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0bnY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C991450bnY {
    public final JSONObject LIZ;
    public final C991280bnH LIZIZ;
    public final C998060byD LIZJ;
    public final C992180boj LIZLLL;

    public C991450bnY(C1001060c33 etKit) {
        Intrinsics.checkNotNullParameter(etKit, "etKit");
        this.LIZ = new JSONObject();
        C1001050c32 c1001050c32 = new C1001050c32(etKit.LIZ);
        Iterator<InterfaceC1002360c59> it = etKit.LIZIZ.iterator();
        while (it.hasNext()) {
            InterfaceC1002360c59 next = it.next();
            Intrinsics.checkNotNull(next);
            c1001050c32.LIZ(next);
        }
        c1001050c32.LIZ(new InterfaceC1002360c59() { // from class: X.0br8
            @Override // X.InterfaceC1002360c59
            public final void LIZ(Context context, C1002320c55 trackModel) {
                Intrinsics.checkNotNullParameter(trackModel, "trackModel");
                trackModel.LIZIZ.put("biz_custom_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.LIZ.LIZ));
            }
        });
        C1001060c33 c1001060c33LIZIZ = c1001050c32.LIZIZ();
        this.LIZIZ = new C991280bnH(c1001060c33LIZIZ);
        C998060byD c998060byD = new C998060byD(c1001060c33LIZIZ);
        this.LIZJ = c998060byD;
        this.LIZLLL = new C992180boj(c998060byD, c1001060c33LIZIZ);
    }
}
