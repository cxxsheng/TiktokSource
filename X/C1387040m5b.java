package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesPublishSettingsKt;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m5b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1387040m5b extends OptionAction implements InterfaceC1083380eBp {
    public final Aweme h;
    public final Activity i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1387040m5b(ActionsManager actionManager) {
        Activity activity;
        super(actionManager);
        Intrinsics.checkNotNullParameter(actionManager, "actionManager");
        this.h = actionManager.b;
        Context context = actionManager.f;
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        this.i = activity;
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction
    public final void LIZ(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        Aweme aweme = this.h;
        if (aweme != null && this.i != null) {
            IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).memoriesService().publishService().toPublishMemories(this.i, aweme, MemoriesPublishSettingsKt.settings(AFLambdaS387S0000000_29.get$arr$(84)));
        }
    }
}
