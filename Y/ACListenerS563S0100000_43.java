package Y;

import X.AbstractC210098173l;
import X.AbstractC210125174m;
import X.C1486680ogJ;
import X.C1486800ogV;
import X.C15979067i;
import X.C1637570sbg;
import X.C175J;
import X.C20901916k2;
import X.C20903816kL;
import X.C20922216nJ;
import X.C20954316sU;
import X.C20987116xm;
import X.C20987816xt;
import X.C210017170i;
import X.C21044217Gr;
import X.C21047817Ib;
import X.C21155417jp;
import X.C21166017lX;
import X.C941030aUE;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC15980067j;
import X.InterfaceC1642330sjM;
import X.InterfaceC20961816th;
import X.InterfaceC20981816wv;
import X.InterfaceC21088717Xu;
import X.ViewOnClickListenerC210118174f;
import X.ViewOnClickListenerC210119174g;
import android.content.DialogInterface;
import android.widget.TextView;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.revlink.impl.intercomment.InteractCommentDataContext;
import com.bytedance.android.live.revlink.impl.model.BizType;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.interact.model.InterComData;
import com.bytedance.android.livesdk.interactivity.medialink.intercomment.LinkInteractCommentApi;
import com.bytedance.android.livesdk.interactivity.medialink.intercomment.MediaInteractCommentDataContext;
import com.bytedance.android.livesdk.interactivity.medialink.intercomment.MediaInteractCommentWidget;
import com.bytedance.android.livesdk.link.model.IInterComData;
import com.bytedance.android.livesdk.link.model.ILinkMicInfo;
import com.bytedance.android.livesdk.link.model.ILinkerInviteContent;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.android.livesdk.wgamex.gameinvite.AnchorInviteDialogFragment;
import com.bytedance.android.livesdk.wgamex.gameinvite.AnchorInviteViewModel;
import com.bytedance.android.livesdk.wgamex.gameinvite.GameInviteResponse;
import com.bytedance.android.livesdk.wgamex.gameinvite.GameInviteRetrofitApi;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.tools.kcp.spongepreference.runtime.Preference;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.SingleSubject;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes39.dex */
public class ACListenerS563S0100000_43 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
            case 2:
                onClick$2(this, dialogInterface, i);
                break;
            case 3:
                onClick$3(this, dialogInterface, i);
                break;
            case 4:
                onClick$4(this, dialogInterface, i);
                break;
            case 5:
                onClick$5(this, dialogInterface, i);
                break;
            case 6:
                onClick$6(this, dialogInterface, i);
                break;
            case 7:
                onClick$7(this, dialogInterface, i);
                break;
            case 8:
                onClick$8(this, dialogInterface, i);
                break;
            case 9:
                onClick$9(this, dialogInterface, i);
                break;
            case 10:
                onClick$10(this, dialogInterface, i);
                break;
            case 11:
                onClick$11(this, dialogInterface, i);
                break;
            case 12:
                onClick$12(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS563S0100000_43(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onClick$0(ACListenerS563S0100000_43 aCListenerS563S0100000_43, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        Preference preference = C21044217Gr.LIZIZ;
        KProperty<?> kProperty = C21044217Gr.LIZ[0];
        Boolean bool = Boolean.TRUE;
        preference.setValue(null, kProperty, bool);
        ((SingleSubject) aCListenerS563S0100000_43.l0).onSuccess(bool);
    }

    public static final void onClick$10(ACListenerS563S0100000_43 aCListenerS563S0100000_43, DialogInterface dialogInterface, int i) {
        ((Function1) aCListenerS563S0100000_43.l0).invoke(new C210017170i(new AObjectS521S0100000_43(dialogInterface, 206)));
    }

    public static final void onClick$11(ACListenerS563S0100000_43 aCListenerS563S0100000_43, DialogInterface dialogInterface, int i) {
        Function1<? super C210017170i, Unit> function1 = ((C20922216nJ) aCListenerS563S0100000_43.l0).LIZJ;
        if (function1 != null) {
            function1.invoke(new C210017170i(new AObjectS521S0100000_43(dialogInterface, 209)));
        }
    }

    public static final void onClick$12(ACListenerS563S0100000_43 aCListenerS563S0100000_43, DialogInterface dialogInterface, int i) {
        Function1<? super C210017170i, Unit> function1 = ((C20922216nJ) aCListenerS563S0100000_43.l0).LJ;
        if (function1 != null) {
            function1.invoke(new C210017170i(new AObjectS521S0100000_43(dialogInterface, 208)));
        }
    }

    public static final void onClick$6(ACListenerS563S0100000_43 aCListenerS563S0100000_43, DialogInterface dialogInterface, int i) {
        ((Function0) aCListenerS563S0100000_43.l0).invoke();
        C21155417jp.LJIIJJI(0L, "livesdk_recharge_safe_agreement_popup_recharge_click", false);
        long jCurrentTimeMillis = System.currentTimeMillis() - C21166017lX.LIZ;
        C21166017lX.LIZ = jCurrentTimeMillis;
        C21155417jp.LJIIJJI(jCurrentTimeMillis / 1000, "livesdk_recharge_safe_agreement_popup_duration", true);
        dialogInterface.dismiss();
    }

    public static final void onClick$7(ACListenerS563S0100000_43 aCListenerS563S0100000_43, DialogInterface dialogInterface, int i) {
        ((Function0) aCListenerS563S0100000_43.l0).invoke();
        C21155417jp.LJIIJJI(0L, "livesdk_recharge_safe_agreement_popup_disagree_click", false);
        long jCurrentTimeMillis = System.currentTimeMillis() - C21166017lX.LIZ;
        C21166017lX.LIZ = jCurrentTimeMillis;
        C21155417jp.LJIIJJI(jCurrentTimeMillis / 1000, "livesdk_recharge_safe_agreement_popup_duration", true);
        dialogInterface.dismiss();
    }

    public static final void onClick$8(ACListenerS563S0100000_43 aCListenerS563S0100000_43, DialogInterface dialog, int i) {
        ViewOnClickListenerC210118174f viewOnClickListenerC210118174f = (ViewOnClickListenerC210118174f) aCListenerS563S0100000_43.l0;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        ((AbstractC210098173l) viewOnClickListenerC210118174f.e).LJI(2, viewOnClickListenerC210118174f.n, viewOnClickListenerC210118174f.o, viewOnClickListenerC210118174f.f4353m);
        ((AbstractC210098173l) viewOnClickListenerC210118174f.e).LJFF();
        viewOnClickListenerC210118174f.JV(false);
    }

    public static final void onClick$9(ACListenerS563S0100000_43 aCListenerS563S0100000_43, DialogInterface dialog, int i) {
        ViewOnClickListenerC210118174f viewOnClickListenerC210118174f = (ViewOnClickListenerC210118174f) aCListenerS563S0100000_43.l0;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        ((InterfaceC21088717Xu) C1486680ogJ.LIZ(InterfaceC21088717Xu.class)).stopGameCastToAudience();
        ((InterfaceC21088717Xu) C1486680ogJ.LIZ(InterfaceC21088717Xu.class)).hidePlugin(true);
        ((AbstractC210098173l) viewOnClickListenerC210118174f.e).LJI(1, viewOnClickListenerC210118174f.n, viewOnClickListenerC210118174f.o, viewOnClickListenerC210118174f.f4353m);
        ((AbstractC210098173l) viewOnClickListenerC210118174f.e).LJFF();
        viewOnClickListenerC210118174f.JV(true);
    }

    public static final void onClick$1(ACListenerS563S0100000_43 aCListenerS563S0100000_43, DialogInterface dialogInterface, int i) {
        long roomId;
        InterfaceC1162204Zt<Room> room;
        Room value;
        MediaInteractCommentDataContext mediaInteractCommentDataContext = ((MediaInteractCommentWidget) aCListenerS563S0100000_43.l0).d;
        if (mediaInteractCommentDataContext != null) {
            mediaInteractCommentDataContext.n = true;
            LinkInteractCommentApi linkInteractCommentApi = (LinkInteractCommentApi) LiveClient.get().getService(LinkInteractCommentApi.class);
            RoomContext roomContext = mediaInteractCommentDataContext.c;
            if (roomContext != null && (room = roomContext.getRoom()) != null && (value = room.getValue()) != null) {
                roomId = value.getRoomId();
            } else {
                roomId = 0;
            }
            Single<C941030aUE<InterComData>> singleIntercomClose = linkInteractCommentApi.intercomClose(roomId, C21047817Ib.LIZIZ());
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            mediaInteractCommentDataContext.e.add(singleIntercomClose.compose(new C945080aal()).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(mediaInteractCommentDataContext, 373), 210), new AConsumerS130S0100000_43((Function1) AFLambdaS354S0000000_2.get$arr$(69), 210)));
        }
        ((MediaInteractCommentWidget) aCListenerS563S0100000_43.l0).i++;
        dialogInterface.dismiss();
    }

    public static final void onClick$2(ACListenerS563S0100000_43 aCListenerS563S0100000_43, DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        AnchorInviteViewModel anchorInviteViewModel = ((AnchorInviteDialogFragment) aCListenerS563S0100000_43.l0).viewModel;
        if (anchorInviteViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            anchorInviteViewModel = null;
        }
        anchorInviteViewModel.getClass();
        Observable<C941030aUE<GameInviteResponse>> observableInvite = ((GameInviteRetrofitApi) LiveClient.get().getService(GameInviteRetrofitApi.class)).invite(anchorInviteViewModel.b, 1, anchorInviteViewModel.a);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = observableInvite.compose(new C945080aal()).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(anchorInviteViewModel, 401), 221), new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(anchorInviteViewModel, 402), 221));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        ((CompositeDisposable) anchorInviteViewModel.h.getValue()).add(disposableSubscribe);
        ((TextView) ((AnchorInviteDialogFragment) aCListenerS563S0100000_43.l0)._$_findCachedViewById(R.id._2h9_res_0x7f0ab954)).setEnabled(false);
        dialog.dismiss();
    }

    public static final void onClick$3(ACListenerS563S0100000_43 aCListenerS563S0100000_43, DialogInterface dialog, int i) {
        long jLIZJ;
        String interactIdStr;
        ILinkerInviteContent invite;
        ILinkMicInfo fromLinkMicInfo;
        ViewOnClickListenerC210119174g viewOnClickListenerC210119174g = (ViewOnClickListenerC210119174g) aCListenerS563S0100000_43.l0;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        int i2 = viewOnClickListenerC210119174g.p;
        if (i2 == 1) {
            C20987116xm c20987116xm = new C20987116xm(7, BizType.AnchorLink.ordinal(), viewOnClickListenerC210119174g.u, viewOnClickListenerC210119174g.v, 2, viewOnClickListenerC210119174g.r, viewOnClickListenerC210119174g.s, Boolean.FALSE, Integer.valueOf(viewOnClickListenerC210119174g.GV()), viewOnClickListenerC210119174g.HV(), viewOnClickListenerC210119174g.F, "", viewOnClickListenerC210119174g.G, null);
            InterfaceC20961816th interfaceC20961816th = viewOnClickListenerC210119174g.C;
            Intrinsics.checkNotNull(interfaceC20961816th);
            interfaceC20961816th.LIZJ(c20987116xm, null);
            ViewOnClickListenerC210119174g.PV(viewOnClickListenerC210119174g, "reject");
        } else if (i2 == 2) {
            C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
            if (c20903816kLLJIIIZ != null) {
                jLIZJ = c20903816kLLJIIIZ.LIZJ();
            } else {
                jLIZJ = 0;
            }
            long j = viewOnClickListenerC210119174g.v;
            String str = viewOnClickListenerC210119174g.r;
            String str2 = viewOnClickListenerC210119174g.s;
            ILinkerMessage iLinkerMessage = viewOnClickListenerC210119174g.D;
            if (iLinkerMessage != null && (invite = iLinkerMessage.getInvite()) != null && (fromLinkMicInfo = invite.getFromLinkMicInfo()) != null) {
                interactIdStr = fromLinkMicInfo.getInteractIdStr();
            } else {
                interactIdStr = null;
            }
            C20987816xt c20987816xt = new C20987816xt(7, str, jLIZJ, str2, j, 2, interactIdStr);
            InterfaceC20961816th interfaceC20961816th2 = viewOnClickListenerC210119174g.C;
            Intrinsics.checkNotNull(interfaceC20961816th2);
            interfaceC20961816th2.LJII(c20987816xt, null);
            ViewOnClickListenerC210119174g.PV(viewOnClickListenerC210119174g, "reject");
            viewOnClickListenerC210119174g.OV("2");
        }
        viewOnClickListenerC210119174g.c.dismiss();
        ((AbstractC210125174m) viewOnClickListenerC210119174g.e).LJ();
        viewOnClickListenerC210119174g.NV(false);
    }

    public static final void onClick$4(ACListenerS563S0100000_43 aCListenerS563S0100000_43, DialogInterface dialog, int i) {
        long jLIZJ;
        String interactIdStr;
        ILinkerInviteContent invite;
        ILinkMicInfo fromLinkMicInfo;
        ViewOnClickListenerC210119174g viewOnClickListenerC210119174g = (ViewOnClickListenerC210119174g) aCListenerS563S0100000_43.l0;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        ((InterfaceC21088717Xu) C1486680ogJ.LIZ(InterfaceC21088717Xu.class)).stopGameCastToAudience();
        ((InterfaceC21088717Xu) C1486680ogJ.LIZ(InterfaceC21088717Xu.class)).hidePlugin(true);
        dialog.dismiss();
        int i2 = viewOnClickListenerC210119174g.p;
        if (i2 == 1) {
            InterfaceC20961816th interfaceC20961816th = viewOnClickListenerC210119174g.C;
            Intrinsics.checkNotNull(interfaceC20961816th);
            interfaceC20961816th.LIZJ(new C20987116xm(7, BizType.AnchorLink.ordinal(), viewOnClickListenerC210119174g.u, viewOnClickListenerC210119174g.v, 1, viewOnClickListenerC210119174g.r, viewOnClickListenerC210119174g.s, Boolean.FALSE, Integer.valueOf(viewOnClickListenerC210119174g.GV()), viewOnClickListenerC210119174g.HV(), viewOnClickListenerC210119174g.F, "", viewOnClickListenerC210119174g.G, null), null);
            ViewOnClickListenerC210119174g.PV(viewOnClickListenerC210119174g, "accept");
        } else if (i2 == 2) {
            InterfaceC20961816th interfaceC20961816th2 = viewOnClickListenerC210119174g.C;
            Intrinsics.checkNotNull(interfaceC20961816th2);
            C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
            if (c20903816kLLJIIIZ != null) {
                jLIZJ = c20903816kLLJIIIZ.LIZJ();
            } else {
                jLIZJ = 0;
            }
            long j = viewOnClickListenerC210119174g.v;
            String str = viewOnClickListenerC210119174g.r;
            String str2 = viewOnClickListenerC210119174g.s;
            ILinkerMessage iLinkerMessage = viewOnClickListenerC210119174g.D;
            if (iLinkerMessage != null && (invite = iLinkerMessage.getInvite()) != null && (fromLinkMicInfo = invite.getFromLinkMicInfo()) != null) {
                interactIdStr = fromLinkMicInfo.getInteractIdStr();
            } else {
                interactIdStr = null;
            }
            interfaceC20961816th2.LJII(new C20987816xt(7, str, jLIZJ, str2, j, 1, interactIdStr), null);
            ViewOnClickListenerC210119174g.PV(viewOnClickListenerC210119174g, "accept");
            viewOnClickListenerC210119174g.OV(ProfileManager.VERSION);
        }
        viewOnClickListenerC210119174g.c.dismiss();
        ((AbstractC210125174m) viewOnClickListenerC210119174g.e).LJ();
        viewOnClickListenerC210119174g.NV(true);
    }

    public static final void onClick$5(ACListenerS563S0100000_43 aCListenerS563S0100000_43, DialogInterface dialogInterface, int i) {
        long roomId;
        Disposable disposableSubscribe;
        IRoom room;
        C175J c175j = (C175J) aCListenerS563S0100000_43.l0;
        InteractCommentDataContext interactCommentDataContext = c175j.b;
        if (interactCommentDataContext != null) {
            interactCommentDataContext.n = true;
            InterfaceC20981816wv interfaceC20981816wvLIZ = C20954316sU.LIZ(InterfaceC20981816wv.LIZ);
            InterfaceC15980067j.LJJLIL.getClass();
            InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
            long jLIZJ = 0;
            if (interfaceC1642330sjM != null && (room = interfaceC1642330sjM.k6()) != null) {
                roomId = room.getRoomId();
            } else {
                roomId = 0;
            }
            C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
            if (c20903816kLLJIIIZ != null) {
                jLIZJ = c20903816kLLJIIIZ.LIZJ();
            }
            Observable<ExtraResponse<IInterComData, Extra>> observableIntercomClose = interfaceC20981816wvLIZ.intercomClose(roomId, jLIZJ);
            if (observableIntercomClose != null) {
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                Observable<R> observableCompose = observableIntercomClose.compose(new C945080aal());
                if (observableCompose != 0 && (disposableSubscribe = observableCompose.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(interactCommentDataContext, 97), 255), new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(59), 256))) != null) {
                    interactCommentDataContext.e.add(disposableSubscribe);
                }
            }
        }
        c175j.h++;
        dialogInterface.dismiss();
    }
}
