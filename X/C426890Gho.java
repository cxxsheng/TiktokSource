package X;

import com.bytedance.common.utility.Lists;
import com.ss.android.ugc.aweme.draft.base.BriefAwemeDraft;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gho, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C426890Gho {
    public static void LIZIZ(List<AwemeDraft> list) {
        if (Lists.isEmpty(list)) {
            return;
        }
        C755480TdX c755480TdX = new C755480TdX();
        for (AwemeDraft awemeDraft : list) {
            if (awemeDraft != null) {
                c755480TdX.LIZ = awemeDraft;
                awemeDraft.LJIIIZ(c755480TdX.LIZ());
            }
        }
    }

    public static void LIZ(BriefAwemeDraft briefAwemeDraft) {
        long j;
        if (briefAwemeDraft instanceof AwemeDraft) {
            C755480TdX c755480TdX = new C755480TdX();
            AwemeDraft source = (AwemeDraft) briefAwemeDraft;
            Intrinsics.checkNotNullParameter(source, "source");
            c755480TdX.LIZ = source;
            briefAwemeDraft.LJIIIZ(c755480TdX.LIZ());
            return;
        }
        if (briefAwemeDraft == null) {
            return;
        }
        String strLIZJ = C2268221DjV.LIZ().LIZ().getFileProvider().LIZJ(briefAwemeDraft.LIZIZ());
        if (!FileUtils.LIZJ(strLIZJ)) {
            j = 0;
        } else {
            C426950Ghu c426950Ghu = new C426950Ghu(null, C2268221DjV.LIZ().LIZ().getWhiteListService().LIZIZ(), 1);
            if (strLIZJ.length() > 0) {
                C761360Tn1 c761360Tn1 = new C761360Tn1();
                c761360Tn1.LIZ(c426950Ghu);
                c761360Tn1.LIZJ(strLIZJ);
            }
            j = c426950Ghu.LIZJ;
        }
        briefAwemeDraft.LJIIIZ(j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:76:0x020f  */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.ArrayList<com.ss.android.ugc.aweme.draft.model.AwemeDraft> LIZJ(boolean r17) {
        /*
            Method dump skipped, instructions count: 801
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C426890Gho.LIZJ(boolean):java.util.ArrayList");
    }
}
