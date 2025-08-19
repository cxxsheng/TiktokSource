package X;

import com.ss.android.ugc.aweme.comment.model.CommentDiggResponse;
import com.ss.android.ugc.aweme.comment.param.DiggStage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d65, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1041380d65 extends AbstractC1041390d66 {
    public final DiggStage LJFF;
    public CommentDiggResponse LJI;
    public Exception LJII;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1041380d65(DiggStage state, C1040310d4M diggParams, String str, List<Integer> list) {
        super(diggParams, list, str);
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(diggParams, "diggParams");
        this.LJFF = state;
    }
}
