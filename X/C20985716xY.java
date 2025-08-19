package X;

import Y.ADListenerS723S0100000_43;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.revlink.impl.constants.RandomMatchCheckSource;
import com.bytedance.android.live.revlink.impl.control.dialog.RevLinkDialog;
import com.bytedance.android.live.revlink.impl.pk.dialog.PkRandomMatchDialogV2;
import com.bytedance.android.live.revlink.impl.pk.randompkcheck.RandomPKCheckFragment;
import com.bytedance.android.live.revlink.impl.pk.vm.linkout.PkAutoMatchDataContext;
import com.bytedance.android.livesdk.link.model.IBattleLinkerInviteMessageExtra;
import com.bytedance.android.livesdk.link.model.IBattleMatchInviteMessage;
import com.bytedance.android.livesdk.link.model.bridge.IBattleMatchInviteBridge;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16xY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20985716xY implements InterfaceC20983316xA {
    public final Context a;
    public final DataCenter b;
    public final LifecycleOwner c;
    public RevLinkDialog d;
    public PkRandomMatchDialogV2 e;

    @Override // X.InterfaceC20983316xA
    public final void LLD() {
    }

    @Override // X.InterfaceC20983316xA
    public final void LLILZ() {
    }

    @Override // X.InterfaceC20983316xA
    public final void LLJILJILJ(IBattleMatchInviteBridge data, C20984216xJ dismissListener) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(dismissListener, "dismissListener");
    }

    @Override // X.InterfaceC20983316xA
    public final void LLLFZ() {
    }

    @Override // X.InterfaceC20983316xA
    public final void LLLZIIL() {
        PkRandomMatchDialogV2 pkRandomMatchDialogV2 = this.e;
        if (pkRandomMatchDialogV2 != null && pkRandomMatchDialogV2.isShowing()) {
            pkRandomMatchDialogV2.dismiss();
        }
    }

    @Override // X.InterfaceC20983316xA
    public final void LLLJIL() {
        RevLinkDialog revLinkDialog;
        RevLinkDialog revLinkDialog2 = this.d;
        if (revLinkDialog2 != null && revLinkDialog2.isShowing() && (revLinkDialog = this.d) != null) {
            revLinkDialog.dismiss();
        }
    }

    @Override // X.InterfaceC20983316xA
    public final void LLZL() {
        PkRandomMatchDialogV2 pkRandomMatchDialogV2;
        PkRandomMatchDialogV2 pkRandomMatchDialogV22 = this.e;
        if (pkRandomMatchDialogV22 != null && pkRandomMatchDialogV22.isShowing() && (pkRandomMatchDialogV2 = this.e) != null) {
            pkRandomMatchDialogV2.dismiss();
        }
    }

    @Override // X.InterfaceC20983316xA
    public final void LLLIIL(C20984016xH dismissListener) {
        Intrinsics.checkNotNullParameter(dismissListener, "dismissListener");
        PkRandomMatchDialogV2 pkRandomMatchDialogV2 = this.e;
        if (pkRandomMatchDialogV2 != null) {
            pkRandomMatchDialogV2.setOnDismissListener(new ADListenerS723S0100000_43(dismissListener, 17));
        }
    }

    @Override // X.InterfaceC20983316xA
    public final void LLLLLLL(C20982616x3 startParams) {
        Intrinsics.checkNotNullParameter(startParams, "startParams");
        C176G c176g = RandomPKCheckFragment.Companion;
        RandomMatchCheckSource randomMatchCheckSource = RandomMatchCheckSource.TOPBANNER;
        Boolean bool = Boolean.FALSE;
        c176g.getClass();
        RandomPKCheckFragment randomPKCheckFragmentLIZ = C176G.LIZ(randomMatchCheckSource, null, bool, "");
        randomPKCheckFragmentLIZ.setAutoMatchParams(startParams);
        Context context = this.a;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        randomPKCheckFragmentLIZ.show(supportFragmentManager, "random_pk_check_fragment");
    }

    @Override // X.InterfaceC20983316xA
    public final void LLZIL(PkAutoMatchDataContext pkAutoMatchDataContext) {
        FragmentManager supportFragmentManager;
        PkRandomMatchDialogV2 pkRandomMatchDialogV2;
        Intrinsics.checkNotNullParameter(pkAutoMatchDataContext, "pkAutoMatchDataContext");
        PkRandomMatchDialogV2 pkRandomMatchDialogV22 = new PkRandomMatchDialogV2();
        pkRandomMatchDialogV22.setMDataCenter(this.b);
        pkRandomMatchDialogV22.setMPkAutoMatchDataContext(pkAutoMatchDataContext);
        this.e = pkRandomMatchDialogV22;
        FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(this.a);
        if (fragmentActivityLIZIZ != null && (supportFragmentManager = fragmentActivityLIZIZ.getSupportFragmentManager()) != null && (pkRandomMatchDialogV2 = this.e) != null) {
            pkRandomMatchDialogV2.show(supportFragmentManager, "PkRandomMatchDialog");
        }
    }

    @Override // X.InterfaceC20983316xA
    public final void w(IBattleMatchInviteBridge data, C20984316xK dismissListener) {
        FragmentManager supportFragmentManager;
        RevLinkDialog revLinkDialog;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(dismissListener, "dismissListener");
        IBattleLinkerInviteMessageExtra battleExtra = ((IBattleMatchInviteMessage) data.castTo(IBattleMatchInviteMessage.class)).getBattleExtra();
        if (battleExtra == null) {
            return;
        }
        RevLinkDialog revLinkDialogLIZ = RevLinkDialog.builder(this.b, this.c).LIZ();
        if (((int) battleExtra.getScene()) == 1) {
            revLinkDialogLIZ.setInitFragment(C20986616xh.LIZ(revLinkDialogLIZ, data));
        } else {
            revLinkDialogLIZ.setInitFragment(C20985916xa.LIZ(revLinkDialogLIZ, data));
        }
        this.d = revLinkDialogLIZ;
        revLinkDialogLIZ.setOnDismissListener(new ADListenerS723S0100000_43(dismissListener, 18));
        FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(this.a);
        if (fragmentActivityLIZIZ != null && (supportFragmentManager = fragmentActivityLIZIZ.getSupportFragmentManager()) != null && (revLinkDialog = this.d) != null) {
            revLinkDialog.show(supportFragmentManager, "LinkDialog");
        }
    }

    public C20985716xY(Context context, LifecycleOwner lifecycleOwner, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.a = context;
        this.b = dataCenter;
        this.c = lifecycleOwner;
    }
}
