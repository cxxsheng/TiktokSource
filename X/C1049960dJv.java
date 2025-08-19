package X;

import Y.ACallableS119S0200000_24;
import com.ss.android.ugc.aweme.comment.model.BaseCommentResponse;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dJv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1049960dJv extends AbstractC1046550dEQ<BaseCommentResponse> {
    public String b = "";
    public String c = "";

    @Override // X.AbstractC1046550dEQ
    public final /* bridge */ /* synthetic */ void LJIIJJI(BaseCommentResponse baseCommentResponse) {
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.length == 1) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1046550dEQ, X.C0G80
    public final boolean sendRequest(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!super.sendRequest(Arrays.copyOf(params, params.length))) {
            return false;
        }
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS119S0200000_24(params, this, 1), 0);
        return true;
    }
}
