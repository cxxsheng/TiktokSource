package X;

import Y.ACallableS119S0200000_24;
import com.ss.android.ugc.aweme.comment.model.BaseCommentResponse;
import com.ss.android.ugc.aweme.comment.model.DeleteCommentResponse;
import com.ss.android.ugc.aweme.comment.model.MultiDeleteCommentResp;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dJt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1049940dJt extends AbstractC1046550dEQ<BaseCommentResponse> {
    public String b = "";
    public int c;
    public VideoCommentPageParam d;
    public int e;

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LJIILIIL() {
        DeleteCommentResponse deleteCommentResponse;
        Boolean boolLJJLIIIJLLLLLLLZ;
        MultiDeleteCommentResp multiDeleteCommentResp;
        Boolean boolLJJLIIJ;
        T t2 = this.mData;
        if (t2 instanceof MultiDeleteCommentResp) {
            if (!(t2 instanceof MultiDeleteCommentResp) || (multiDeleteCommentResp = (MultiDeleteCommentResp) t2) == null || (boolLJJLIIJ = multiDeleteCommentResp.LJJLIIJ()) == null) {
                return false;
            }
            return boolLJJLIIJ.booleanValue();
        }
        if (!(t2 instanceof DeleteCommentResponse) || !(t2 instanceof DeleteCommentResponse) || (deleteCommentResponse = (DeleteCommentResponse) t2) == null || (boolLJJLIIIJLLLLLLLZ = deleteCommentResponse.LJJLIIIJLLLLLLLZ()) == null) {
            return false;
        }
        return boolLJJLIIIJLLLLLLLZ.booleanValue();
    }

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
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS119S0200000_24(params, this, 0), 0);
        return true;
    }
}
