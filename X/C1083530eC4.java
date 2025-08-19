package X;

import android.os.Bundle;
import android.view.View;
import com.ss.android.ugc.aweme.feed.model.LongPressPanelClickEvent;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.service.IExternalContactSelectPanelService;
import com.ss.android.ugc.aweme.share.ShareDependServiceImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eC4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1083530eC4 extends OptionAction implements InterfaceC1083380eBp {
    public final ActionsManager h;
    public final String i;
    public final boolean j;
    public Function2<? super LongPressPanelClickEvent, ? super Bundle, Unit> k;
    public boolean l;

    @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction
    public final void LIZ(View v) {
        IExternalContactSelectPanelService contactSelectPanelService;
        Intrinsics.checkNotNullParameter(v, "v");
        IIMService iIMServiceLJIILLIIL = ShareDependServiceImpl.LJJLIIIJ().LJIILLIIL();
        if (iIMServiceLJIILLIIL != null && (contactSelectPanelService = iIMServiceLJIILLIIL.getContactSelectPanelService()) != null) {
            ActionsManager actionsManager = this.h;
            contactSelectPanelService.LIZ(actionsManager.n, this.i, this.b, actionsManager.w, actionsManager.x, this.j, this.l, v, this.c, this.d, this.f, this.k, null);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1083530eC4(ActionsManager actionsManager, String chooseContactMethod) {
        this(actionsManager, chooseContactMethod, false);
        Intrinsics.checkNotNullParameter(actionsManager, "actionsManager");
        Intrinsics.checkNotNullParameter(chooseContactMethod, "chooseContactMethod");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1083530eC4(ActionsManager actionsManager, String chooseContactMethod, boolean z) {
        super(actionsManager);
        Intrinsics.checkNotNullParameter(actionsManager, "actionsManager");
        Intrinsics.checkNotNullParameter(chooseContactMethod, "chooseContactMethod");
        this.h = actionsManager;
        this.i = chooseContactMethod;
        this.j = z;
    }
}
