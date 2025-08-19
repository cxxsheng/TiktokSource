package X;

import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revlink.impl.control.dialog.RevLinkDialog;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.IBattleLinkerInviteMessageExtra;
import com.bytedance.android.livesdk.link.model.ILinkerInviteContent;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.android.livesdk.link.model.ILinkerSwitchChannelInviteContent;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16sb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20955016sb implements C07VH {
    public static final /* synthetic */ int d = 0;
    public final Context a;
    public final LifecycleOwner b;
    public RevLinkDialog c;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        LIZ();
        this.c = null;
    }

    public final void LIZ() {
        RevLinkDialog revLinkDialog;
        InterfaceC20887716hk interfaceC20887716hkLJIILIIL = C20901916k2.LJIILIIL();
        if (interfaceC20887716hkLJIILIIL != null) {
            interfaceC20887716hkLJIILIIL.LJIILL();
        }
        RevLinkDialog revLinkDialog2 = this.c;
        if (revLinkDialog2 != null && revLinkDialog2.isShowing() && (revLinkDialog = this.c) != null) {
            revLinkDialog.dismiss();
        }
    }

    public final void LIZIZ(ILinkerMessage linkerMessage) {
        DataCenter dataCenter;
        IAnchorLinkUser appliedUser;
        String clientAttachedInfoStr;
        FragmentManager supportFragmentManager;
        RevLinkDialog revLinkDialog;
        ILinkerMessage iLinkerMessage;
        Integer numValueOf;
        String nickName;
        IAnchorLinkUser inviteUser;
        IBaseUser user;
        String idString;
        C20903816kL c20903816kLLJIIIZ;
        IAnchorLinkUser appliedUser2;
        Intrinsics.checkNotNullParameter(linkerMessage, "linkerMessage");
        LIZ();
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1487320ohL interfaceC1487320ohL = (InterfaceC1487320ohL) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1487320ohL.class);
        if (interfaceC1487320ohL != null) {
            dataCenter = interfaceC1487320ohL.getDataCenter();
        } else {
            dataCenter = null;
        }
        RevLinkDialog view = RevLinkDialog.builder(dataCenter, this.b).LIZ();
        this.c = view;
        Intrinsics.checkNotNull(view);
        Intrinsics.checkNotNullParameter(view, "view");
        ViewOnClickListenerC210119174g viewOnClickListenerC210119174g = new ViewOnClickListenerC210119174g();
        viewOnClickListenerC210119174g.e = new C210126174n(viewOnClickListenerC210119174g);
        viewOnClickListenerC210119174g.c = view;
        if (C20901916k2.LJJII() == null || ((c20903816kLLJIIIZ = C20901916k2.LJIIIZ()) != null && c20903816kLLJIIIZ.LIZJ() == 0)) {
            viewOnClickListenerC210119174g.w = C1621630sBy.LJJIII(R.string.__res_0x7f118f02);
        } else {
            ILinkerInviteContent invite = linkerMessage.getInvite();
            if (invite != null) {
                appliedUser2 = invite.getAppliedUser();
            } else {
                appliedUser2 = null;
            }
            viewOnClickListenerC210119174g.w = viewOnClickListenerC210119174g.IV(appliedUser2);
        }
        ILinkerInviteContent invite2 = linkerMessage.getInvite();
        if (invite2 != null) {
            appliedUser = invite2.getAppliedUser();
        } else {
            appliedUser = null;
        }
        viewOnClickListenerC210119174g.f4355J = appliedUser;
        if (((int) linkerMessage.getType()) == 3) {
            viewOnClickListenerC210119174g.p = 1;
        } else if (((int) linkerMessage.getType()) == 4) {
            viewOnClickListenerC210119174g.p = 2;
        } else if (((int) linkerMessage.getType()) == 60) {
            viewOnClickListenerC210119174g.p = 3;
        }
        viewOnClickListenerC210119174g.D = linkerMessage;
        ILinkerInviteContent invite3 = linkerMessage.getInvite();
        if (invite3 != null) {
            clientAttachedInfoStr = invite3.getClientAttachedInfoStr();
        } else {
            clientAttachedInfoStr = null;
        }
        viewOnClickListenerC210119174g.F = clientAttachedInfoStr;
        viewOnClickListenerC210119174g.G = C20948816rb.LIZIZ(linkerMessage);
        viewOnClickListenerC210119174g.v = view.getCurrentRoom().getId();
        viewOnClickListenerC210119174g.u = linkerMessage.getLinkerId();
        IBattleLinkerInviteMessageExtra iBattleLinkerInviteMessageExtraLIZ = C20887516hi.LIZ(linkerMessage);
        if (iBattleLinkerInviteMessageExtraLIZ != null) {
            viewOnClickListenerC210119174g.x = (int) iBattleLinkerInviteMessageExtraLIZ.getInviteType();
            viewOnClickListenerC210119174g.y = (int) iBattleLinkerInviteMessageExtraLIZ.getMatchType();
            viewOnClickListenerC210119174g.M = iBattleLinkerInviteMessageExtraLIZ.getBattleConfigSetting();
        }
        ILinkerInviteContent invite4 = linkerMessage.getInvite();
        if (invite4 != null) {
            viewOnClickListenerC210119174g.r = invite4.get_fromUid();
            viewOnClickListenerC210119174g.s = invite4.get_secFromUid();
            viewOnClickListenerC210119174g.z = invite4.getInviteSource();
            if (C20933016p3.LIZ(linkerMessage)) {
                viewOnClickListenerC210119174g.H = C20964416u7.LJIIIZ(C0AXF.LIZ(invite4));
                List<IAnchorLinkUser> listLIZIZ = C0AXF.LIZIZ(invite4);
                if (listLIZIZ != null) {
                    Iterator<IAnchorLinkUser> it = listLIZIZ.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        IAnchorLinkUser next = it.next();
                        if (next.getUser() != null) {
                            IBaseUser user2 = next.getUser();
                            if (user2 != null) {
                                idString = user2.getIdString();
                            } else {
                                idString = null;
                            }
                            if (TextUtils.equals(idString, invite4.get_fromUid())) {
                                viewOnClickListenerC210119174g.q = next;
                                break;
                            }
                        }
                    }
                }
            }
        } else if (linkerMessage.getSwitchChannelInviteContent() != null) {
            ILinkerSwitchChannelInviteContent switchChannelInviteContent = linkerMessage.getSwitchChannelInviteContent();
            Intrinsics.checkNotNull(switchChannelInviteContent);
            ILinkerInviteContent inviteContent = switchChannelInviteContent.getInviteContent();
            viewOnClickListenerC210119174g.r = C20955116sc.LIZ(inviteContent);
            Intrinsics.checkNotNullParameter(inviteContent, "<this>");
            viewOnClickListenerC210119174g.s = inviteContent.get_secFromUid();
            viewOnClickListenerC210119174g.z = inviteContent.getInviteSource();
            viewOnClickListenerC210119174g.E = inviteContent;
            viewOnClickListenerC210119174g.q = inviteContent.getInviteUser();
        }
        if (linkerMessage.getInvite() != null) {
            ILinkerInviteContent invite5 = linkerMessage.getInvite();
            Intrinsics.checkNotNull(invite5);
            if (invite5.getInviteUser() != null) {
                ILinkerInviteContent invite6 = linkerMessage.getInvite();
                Intrinsics.checkNotNull(invite6);
                IAnchorLinkUser inviteUser2 = invite6.getInviteUser();
                Intrinsics.checkNotNull(inviteUser2);
                if (inviteUser2.getUser() != null) {
                    ILinkerInviteContent invite7 = linkerMessage.getInvite();
                    if (invite7 == null || (inviteUser = invite7.getInviteUser()) == null || (user = inviteUser.getUser()) == null || (nickName = user.getNickName()) == null) {
                        nickName = "";
                    }
                    viewOnClickListenerC210119174g.N = nickName;
                }
            }
        }
        if (viewOnClickListenerC210119174g.p != 2 && (iLinkerMessage = viewOnClickListenerC210119174g.D) != null && C20887516hi.LIZ(iLinkerMessage) != null) {
            IBattleLinkerInviteMessageExtra iBattleLinkerInviteMessageExtraLIZ2 = C20887516hi.LIZ(viewOnClickListenerC210119174g.D);
            Intrinsics.checkNotNull(iBattleLinkerInviteMessageExtraLIZ2);
            if (iBattleLinkerInviteMessageExtraLIZ2.getInviteStatus() != null) {
                IBattleLinkerInviteMessageExtra iBattleLinkerInviteMessageExtraLIZ3 = C20887516hi.LIZ(viewOnClickListenerC210119174g.D);
                Intrinsics.checkNotNull(iBattleLinkerInviteMessageExtraLIZ3);
                numValueOf = iBattleLinkerInviteMessageExtraLIZ3.getInviteStatus();
            } else {
                numValueOf = Integer.valueOf(IBattleLinkerInviteMessageExtra.InviteStatus.InviteStatusUnknown.ordinal());
            }
            viewOnClickListenerC210119174g.P = numValueOf;
        }
        RevLinkDialog revLinkDialog2 = this.c;
        if (revLinkDialog2 != null) {
            revLinkDialog2.setInitFragment(viewOnClickListenerC210119174g);
        }
        FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(this.a);
        if (fragmentActivityLIZIZ != null && (supportFragmentManager = fragmentActivityLIZIZ.getSupportFragmentManager()) != null && (revLinkDialog = this.c) != null) {
            revLinkDialog.show(supportFragmentManager, "LinkDialog");
        }
    }

    public C20955016sb(Context context, LifecycleOwner lifeCycle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifeCycle, "lifeCycle");
        this.a = context;
        this.b = lifeCycle;
    }
}
