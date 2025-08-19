package X;

import android.os.Bundle;
import android.view.View;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eDg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1084530eDg extends OptionAction {
    public final boolean h;

    @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction
    public final void LIZ(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        if (!this.h) {
            ActionsManager actionsManager = this.a;
            Intrinsics.checkNotNullParameter(actionsManager, "actionsManager");
            Bundle extras = actionsManager.n.getExtras();
            extras.putBoolean("is_first_level_not_interesting_action", false);
            extras.putInt("button_type", 1);
            C1084520eDf.LIZ(actionsManager);
            return;
        }
        ActionsManager actionsManager2 = this.a;
        Intrinsics.checkNotNullParameter(actionsManager2, "actionsManager");
        actionsManager2.n.getExtras().putInt("button_type", 0);
        C1084520eDf.LIZ(actionsManager2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1084530eDg(ActionsManager actionsManager, boolean z) {
        super(actionsManager);
        Intrinsics.checkNotNullParameter(actionsManager, "actionsManager");
        this.h = z;
    }
}
