package X;

import com.ss.android.ugc.aweme.openplatform.verifiedexchange.OpenVerifiedExchangeLauncher;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0LIH, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LIH {
    public final /* synthetic */ C0LIX LIZ;

    public C0LIH(C0LIX c0lix) {
        this.LIZ = c0lix;
    }

    public final void LIZ(OpenVerifiedExchangeLauncher.VerifiedExchangeResult res, JSONObject jSONObject, String str) {
        Intrinsics.checkNotNullParameter(res, "res");
        int i = C0LIO.LIZ[res.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            C0LIX c0lix = this.LIZ;
                            if (str == null) {
                                str = "params error";
                            }
                            c0lix.onResult(false, 20002, str, jSONObject);
                            return;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    C0LIX c0lix2 = this.LIZ;
                    if (str == null) {
                        str = "Network error";
                    }
                    c0lix2.onResult(false, 20006, str, jSONObject);
                    return;
                }
                C0LIX c0lix3 = this.LIZ;
                if (str == null) {
                    str = "Not enough permissions to operation.";
                }
                c0lix3.onResult(false, 20003, str, jSONObject);
                return;
            }
            C0LIX c0lix4 = this.LIZ;
            if (str == null) {
                str = "cancel";
            }
            c0lix4.onResult(false, 20034, str, jSONObject);
            return;
        }
        C0LIX c0lix5 = this.LIZ;
        if (str == null) {
            str = "Success";
        }
        c0lix5.onResult(true, 20000, str, jSONObject);
    }
}
