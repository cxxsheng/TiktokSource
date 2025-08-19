package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G9R, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G9R {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.Integer] */
    public static final int LIZ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Integer.valueOf(R.color.__res_0x7f060280);
        }
        return ((Number) callScope.getCallResult().value).intValue();
    }

    public static final void LIZJ(String str) {
        RelationLog.i("NoticeHolder Show Delete Icon", str);
    }

    public static final boolean LIZIZ(Aweme aweme) {
        User author;
        String uid = null;
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            uid = author.getUid();
        }
        return Intrinsics.areEqual(uid, AccountProxyService.userService().getCurUserId());
    }
}
