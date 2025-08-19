package X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.action.AddWatchLaterAction$upsertWatchLater$1;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* renamed from: X.0XD7, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XD7 extends OptionAction implements CoroutineScope {
    public final ActionsManager h;
    public final CoroutineContext i;

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0XD7(ActionsManager actionsManager) {
        super(actionsManager);
        Intrinsics.checkNotNullParameter(actionsManager, "actionsManager");
        this.h = actionsManager;
        this.i = Dispatchers.getMain().getImmediate().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null));
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction
    public final void LIZ(final View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        final Aweme aweme = this.h.b;
        if (aweme == null) {
            return;
        }
        if (!AccountProxyService.userService().isLogin()) {
            Context context = this.h.f;
            String str = this.c;
            C0VSS c0vss = new C0VSS();
            c0vss.LIZ.putString("group_id", aweme.getAid());
            AccountProxyService.showLogin(context, str, "long_press", c0vss.LIZ, new AccountProxyService.OnLoginCallback() { // from class: X.0XD6
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                    AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                    C0XD7 c0xd7 = this.a;
                    Aweme aweme2 = aweme;
                    Context context2 = v.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    c0xd7.getClass();
                    BuildersKt__Builders_commonKt.launch$default(c0xd7, null, null, new AddWatchLaterAction$upsertWatchLater$1(context2, aweme2, c0xd7, null), 3, null);
                }
            });
            return;
        }
        Context context2 = v.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new AddWatchLaterAction$upsertWatchLater$1(context2, aweme, this, null), 3, null);
    }
}
