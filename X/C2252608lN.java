package X;

import X.C0VSS;
import X.C1972707hK;
import X.C882420Ycn;
import android.content.Context;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.experiment.DiggNotCheckLoginExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08lN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2252608lN {
    public static final boolean LIZ(final Context context, final Aweme aweme, final AccountProxyService.OnLoginCallback callback) {
        final String str = "homepage_mediumvideo";
        final String str2 = "click_like";
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Function0<Unit> function0 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.ml.video.channel.extensions.MLChannelFuncExtKt$checkIsLogin$action$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                String aid;
                Context context2 = context;
                String str3 = str;
                String str4 = str2;
                C0VSS c0vss = new C0VSS();
                Aweme aweme2 = aweme;
                String requestId = null;
                if (aweme2 != null) {
                    aid = aweme2.getAid();
                } else {
                    aid = null;
                }
                c0vss.LIZ.putString("group_id", aid);
                C882420Ycn c882420Ycn = C1972707hK.LIZ;
                Aweme aweme3 = aweme;
                if (aweme3 != null) {
                    requestId = aweme3.getRequestId();
                }
                c0vss.LIZ.putString("log_pb", c882420Ycn.LIZIZ(requestId));
                AccountProxyService.showLogin(context2, str3, str4, c0vss.LIZ, callback);
                return Unit.INSTANCE;
            }
        };
        if (Intrinsics.areEqual("click_like", "click_like")) {
            if (DiggNotCheckLoginExperiment.LJFF()) {
                function0.invoke();
                return false;
            }
            return true;
        }
        if (AccountProxyService.userService().isLogin()) {
            return true;
        }
        function0.invoke();
        return false;
    }
}
