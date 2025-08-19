package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.mate.apply.statehandler.IMateApplyStateHandler;
import com.ss.android.ugc.aweme.utils.RelationLog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1185, reason: invalid class name */
/* loaded from: classes33.dex */
public final class AnonymousClass1185 {
    public static void LIZ(IMateApplyStateHandler iMateApplyStateHandler, C194925117w param) {
        Intrinsics.checkNotNullParameter(param, "param");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCellShow in ");
        sb.append(iMateApplyStateHandler.getClass().getSimpleName());
        sb.append(" called with param: ");
        sb.append(param);
        RelationLog.i("Social_Friends_IMateApplyStateHandler", StringBuilderCache.release(sb));
    }

    public static void LIZIZ(IMateApplyStateHandler iMateApplyStateHandler, C194924117v param) {
        Intrinsics.checkNotNullParameter(param, "param");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onClickRightBtn in ");
        sb.append(iMateApplyStateHandler.getClass().getSimpleName());
        sb.append(" called with param: ");
        sb.append(param);
        RelationLog.i("Social_Friends_IMateApplyStateHandler", StringBuilderCache.release(sb));
    }
}
