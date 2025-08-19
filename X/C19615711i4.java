package X;

import X.AbstractC19782212Lh;
import X.C1034600cv9;
import X.C1478570oTE;
import X.C19616611iD;
import X.C2542009qx;
import Y.AConsumerS126S0100000_39;
import android.content.Context;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.api.GamePromoteApi;
import com.bytedance.android.gamecp.business.comment.data.GamePromoteCommentViewModel;
import com.bytedance.android.gamecp.business.comment.edit.help.CommentRouterHelper;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.ALambdaS3S2301000_39;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11i4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19615711i4 {
    public static final /* synthetic */ int LIZ = 0;

    public static Disposable LIZIZ(C19616111i8 routeData, int i, Function0 function0) {
        GamePromoteCommentViewModel gamePromoteCommentViewModel;
        String str;
        Intrinsics.checkNotNullParameter(routeData, "routeData");
        Context context = routeData.LIZ;
        if (context == null || (gamePromoteCommentViewModel = routeData.LIZLLL) == null || (str = gamePromoteCommentViewModel.h) == null || CommentRouterHelper.LIZLLL(context)) {
            return null;
        }
        return LIZ(i, str, routeData.LIZLLL.j, new ALambdaS3S2301000_39(context, (Context) str, (String) i, (int) "promote_detail_main", (String) routeData, (C19616111i8) function0, (Function0<Unit>) 0));
    }

    public static Disposable LIZ(int i, final String gameId, String str, final Function1 function1) {
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("commitScore ");
        sb.append(gameId);
        sb.append(' ');
        sb.append(i);
        sb.append(' ');
        sb.append(str);
        GameCPLogger.LIZJ("CommentRouterHelper", StringBuilderCache.release(sb));
        final double d = i * 2.0d;
        C19615811i5 c19615811i5 = new C19615811i5();
        c19615811i5.LIZ = gameId;
        c19615811i5.LIZIZ = d;
        c19615811i5.LIZJ = System.currentTimeMillis() / 1000;
        c19615811i5.LIZLLL = str;
        GamePromoteApi gamePromoteApi = (GamePromoteApi) C12CK.LIZ().LIZIZ(GamePromoteApi.class);
        String str2 = c19615811i5.LIZ;
        Double dValueOf = Double.valueOf(c19615811i5.LIZIZ);
        Long lValueOf = Long.valueOf(c19615811i5.LIZJ);
        String str3 = c19615811i5.LIZLLL;
        if (str3 == null) {
            str3 = "";
        }
        return gamePromoteApi.makeScoreComment(str2, dValueOf, lValueOf, str3).subscribe(new AConsumerS126S0100000_39((Function1) new Function1<AbstractC19782212Lh<C2542009qx>, Unit>() { // from class: com.bytedance.android.gamecp.business.comment.edit.help.ScoreCommitHelper$basicCommitScore$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AbstractC19782212Lh<C2542009qx> abstractC19782212Lh) {
                C2542009qx c2542009qx;
                AbstractC19782212Lh<C2542009qx> abstractC19782212Lh2 = abstractC19782212Lh;
                String gameId2 = gameId;
                Intrinsics.checkNotNullParameter(gameId2, "gameId");
                C1034600cv9.LIZ.add(C1034600cv9.LIZ(gameId2));
                GameCPLogger.LIZJ("GamePromoteCommentViewModel", "commitScore success");
                Function1<C2542009qx, Unit> function12 = function1;
                if (function12 != null) {
                    if (abstractC19782212Lh2 != null) {
                        c2542009qx = abstractC19782212Lh2.LIZ;
                    } else {
                        c2542009qx = null;
                    }
                    function12.invoke(c2542009qx);
                }
                C1478570oTE c1478570oTELIZ = C1478570oTE.LIZ();
                String str4 = gameId;
                String str5 = abstractC19782212Lh2.LIZ.a;
                if (str5 == null) {
                    str5 = "";
                }
                c1478570oTELIZ.LIZIZ(new C19616611iD(str4, str5, d));
                return Unit.INSTANCE;
            }
        }, 11), new AConsumerS126S0100000_39((Function1) AFLambdaS397S0000000_39.get$arr$(81), 11));
    }
}
