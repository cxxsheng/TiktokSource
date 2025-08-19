package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.gift.platform.format.FormatGiftPanelScope;
import com.bytedance.android.livesdk.gift.platform.format.panel.view.FormatGiftDialog;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0stI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1648490stI implements C07VH, InterfaceC1648460stF {
    public final GiftScope a;
    public final Context b;
    public final DataCenter c;
    public FormatGiftDialog d;
    public C1647940ssP e;
    public long f;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.InterfaceC1648460stF
    public final long getToUserId() {
        return this.f;
    }

    @Override // X.C07VH
    public final void onStop() {
        LIZIZ();
    }

    @Override // X.InterfaceC1648460stF
    public final void LIZIZ() {
        FormatGiftDialog formatGiftDialog = this.d;
        if (formatGiftDialog != null) {
            formatGiftDialog.dismiss();
        }
        this.d = null;
        FormatGiftPanelScope formatGiftPanelScope = C1649130suK.LIZ;
        if (formatGiftPanelScope != null && C21234017wV.LIZIZ(formatGiftPanelScope)) {
            C21234017wV.LIZJ(formatGiftPanelScope);
        }
        C1649130suK.LIZ = null;
        this.e = null;
    }

    @Override // X.InterfaceC1648460stF
    public final void LIZ(long j) {
        if (j > 0) {
            this.f = j;
        }
        if (this.d != null) {
            LIZIZ();
        }
        FormatGiftPanelScope.__ScopeImpl __scopeimpl = new FormatGiftPanelScope.__ScopeImpl(this.a);
        __scopeimpl.__buildScope();
        C1649130suK.LIZ = __scopeimpl;
        C21234017wV.LIZ(__scopeimpl);
        Context context = this.b;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        C1647940ssP c1647940ssP = (C1647940ssP) ViewModelProviders.of((FragmentActivity) context).get(C1647940ssP.class);
        c1647940ssP.al1(this.b, this.c);
        C1644670sn8.LJFF(C1647780ss9.LIZIZ);
        this.e = c1647940ssP;
        DataCenter dataCenter = this.c;
        Context context2 = this.b;
        C1647940ssP c1647940ssP2 = this.e;
        Intrinsics.checkNotNull(c1647940ssP2);
        this.d = new FormatGiftDialog(dataCenter, context2, c1647940ssP2, null);
        C1647990ssU c1647990ssU = new C1647990ssU(false, true, 3, false);
        c1647990ssU.LJFF = new C1647950ssQ(null, 63);
        C1644670sn8.LJFF(c1647990ssU);
    }

    public C1648490stI(GiftScope scope, Context context, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.a = scope;
        this.b = context;
        this.c = dataCenter;
    }
}
