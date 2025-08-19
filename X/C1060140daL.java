package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import com.ss.android.ugc.aweme.comment.experiment.CommentComponentCommunicateNewSettings;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0daL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1060140daL extends StateViewModel<C961790b1i> implements InterfaceC1049540dJF {
    public final C1055690dTA g;

    @Override // com.ss.android.ugc.aweme.arch.logic.StateViewModel
    public final void cl1(C08TW event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    @Override // X.InterfaceC1049540dJF
    public final void BD() {
        zk(new C1060320dad(null, Boolean.TRUE));
    }

    public final void zk(C1060320dad c1060320dad) {
        if (!CommentComponentCommunicateNewSettings.LIZ()) {
            C1060190daQ c1060190daQ = InterfaceC1060210daS.d0;
            C1055690dTA c1055690dTA = this.g;
            c1060190daQ.getClass();
            InterfaceC1060210daS interfaceC1060210daSLIZ = C1060190daQ.LIZ(c1055690dTA);
            if (interfaceC1060210daSLIZ != null) {
                interfaceC1060210daSLIZ.zk(c1060320dad);
                return;
            }
            return;
        }
        InterfaceC1060210daS interfaceC1060210daS = (InterfaceC1060210daS) al1(InterfaceC1060210daS.class);
        if (interfaceC1060210daS == null) {
            return;
        }
        interfaceC1060210daS.zk(c1060320dad);
    }

    @Override // X.InterfaceC1049540dJF
    public final void EX(boolean z) {
        Fragment fragment;
        Boolean boolValueOf;
        C1055690dTA c1055690dTA = this.g;
        if (!c1055690dTA.f && c1055690dTA.LJIIIZ()) {
            if (z) {
                zk(new C1060320dad(Boolean.TRUE, null));
                return;
            }
            C1055690dTA c1055690dTA2 = this.g;
            if (c1055690dTA2 != null && !c1055690dTA2.LJIIJ()) {
                return;
            }
            C1055690dTA c1055690dTA3 = this.g;
            if (c1055690dTA3 != null) {
                fragment = c1055690dTA3.e;
                boolValueOf = Boolean.valueOf(c1055690dTA3.f2865t);
            } else {
                fragment = null;
                boolValueOf = null;
            }
            C1053160dP5.LIZIZ(fragment, boolValueOf, false);
            C1048990dIM c1048990dIM = InterfaceC1058400dXX.D1;
            C1055690dTA c1055690dTA4 = this.g;
            c1048990dIM.getClass();
            InterfaceC1058400dXX interfaceC1058400dXXLIZ = C1048990dIM.LIZ(c1055690dTA4);
            if (interfaceC1058400dXXLIZ != null) {
                interfaceC1058400dXXLIZ.ue0();
            }
            zk(new C1060320dad(Boolean.FALSE, null));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1060140daL(C1055690dTA inputContext, C961790b1i initialState) {
        super(initialState);
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        this.g = inputContext;
        Fragment fragment = inputContext.e;
        if (fragment != null) {
            C1056400dUJ.LIZLLL(InterfaceC1049540dJF.class, this, fragment);
        }
    }
}
