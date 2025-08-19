package X;

import android.view.View;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mgw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C579230Mgw extends AbstractViewOnClickListenerC579240Mgx {
    public final /* synthetic */ CellInteract b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C579230Mgw(CellInteract cellInteract) {
        super(cellInteract);
        this.b = cellInteract;
    }

    @Override // X.C0MFH
    public final void LJI(View view, SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        CellInteract cellInteract = this.b;
        C0MFH c0mfh = cellInteract.H;
        if (c0mfh != null) {
            c0mfh.LJI(view, sessionInfo);
        } else {
            cellInteract.LJI(view, sessionInfo);
        }
    }
}
