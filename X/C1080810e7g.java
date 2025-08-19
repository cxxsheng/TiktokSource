package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e7g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1080810e7g extends OptionAction {
    public final ActionsManager h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1080810e7g(ActionsManager actionsManager) {
        super(actionsManager);
        Intrinsics.checkNotNullParameter(actionsManager, "actionsManager");
        this.h = actionsManager;
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction
    public final void LIZ(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        ActionsManager actionsManager = this.h;
        Context context = actionsManager.f;
        String str = actionsManager.c;
        String str2 = actionsManager.d;
        if (context instanceof FragmentActivity) {
            C1994307ko.b.getClass();
            String accountType = C562730LvQ.LIZ(context).getAccountType();
            IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
            Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
            iDanmakuServiceLIZ.V((FragmentActivity) context, this.b, str, str2, "long_press", accountType, null);
        }
    }
}
