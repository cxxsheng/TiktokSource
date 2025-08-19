package com.bytedance.android.live.revenuelink.connect;

import X.AbstractC20952816sF;
import X.AbstractC20956016sl;
import X.C1486800ogV;
import X.C15979067i;
import X.C1637570sbg;
import X.C17GG;
import X.C20908116l2;
import X.C20936616pd;
import X.C20956216sn;
import X.C20956916su;
import X.C20958116t6;
import X.C20958216t7;
import X.C20961316tc;
import X.C20961716tg;
import X.C20962216tl;
import X.C20962316tm;
import X.C20987316xo;
import X.C2481609hD;
import X.C945080aal;
import X.InterfaceC15980067j;
import X.InterfaceC1638720sdX;
import X.InterfaceC1641580si9;
import X.InterfaceC1642330sjM;
import X.InterfaceC20862716di;
import X.InterfaceC20957316sy;
import X.InterfaceC20957416sz;
import X.InterfaceC20960816tX;
import X.InterfaceC20961616tf;
import X.InterfaceC20962616tp;
import X.InterfaceC20988416xz;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS179S0300000_43;
import Y.AObjectS2S0200100_43;
import Y.AObjectS332S0100000_43;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.revenuelink.connect.ConnectDataContext;
import com.bytedance.android.live.revenuelink.connect.params.TimeOutType;
import com.bytedance.android.livesdk.link.model.IAnchorApplyData;
import com.bytedance.android.livesdk.link.model.IAnchorPermitData;
import com.bytedance.android.livesdk.link.model.ILinkInviteResult;
import com.bytedance.android.livesdk.link.model.ILinkMicInfo;
import com.bytedance.android.livesdk.link.model.ILinkReplyResult;
import com.bytedance.android.livesdk.link.model.ILinkerInviteContent;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.android.livesdk.link.model.IMultiChannelData;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorJoinChannelResultBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkLeaveResultBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiChannelDataBridge;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.live.kmp.message.MessageDescriptorImpl;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Future;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes39.dex */
public final class ConnectDataContext extends AbstractC20952816sF {
    public final InterfaceC1641580si9 b;
    public final CompositeDisposable c;
    public final IRoom d;
    public Disposable e;
    public final MutableLiveData<AbstractC20956016sl> f;
    public final MutableLiveData g;
    public final HashMap<Integer, InterfaceC20960816tX> h;
    public final HashMap<Integer, ArrayList<InterfaceC20957316sy>> i;
    public final HashMap<Integer, ArrayList<InterfaceC20957416sz>> j;
    public final C20956916su k;
    public final C20961716tg l;

    /* renamed from: m, reason: collision with root package name */
    public final C20962216tl f6064m;

    @Override // X.InterfaceC20920216mz
    public final MutableLiveData Cg() {
        return this.f;
    }

    @Override // X.InterfaceC20920216mz
    public final C20962216tl em0() {
        return this.f6064m;
    }

    @Override // X.InterfaceC20920216mz
    public final C20961716tg li1() {
        return this.l;
    }

    /* renamed from: com.bytedance.android.live.revenuelink.connect.ConnectDataContext$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<InterfaceC1638720sdX, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, ConnectDataContext.class, "onMessage", "onMessage(Lcom/bytedance/live/kmp/message/KmpImMessage;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1638720sdX interfaceC1638720sdX) {
            invoke2(interfaceC1638720sdX);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(InterfaceC1638720sdX p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ConnectDataContext connectDataContext = (ConnectDataContext) this.receiver;
            connectDataContext.getClass();
            if (p0 instanceof ILinkerMessageBridge) {
                ILinkerMessage iLinkerMessage = (ILinkerMessage) ((ILinkerMessageBridge) p0).castTo(ILinkerMessage.class);
                int type = (int) iLinkerMessage.getType();
                if (type != 2) {
                    if (type == 31) {
                        connectDataContext.k.LIZ(new C20958116t6(null, iLinkerMessage));
                    }
                } else {
                    if (((int) iLinkerMessage.getScene()) != 1) {
                        return;
                    }
                    connectDataContext.k.LIZ(new C20958216t7(iLinkerMessage));
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.16sx] */
    /* JADX WARN: Type inference failed for: r7v0, types: [X.16sv] */
    public ConnectDataContext(DataCenter dataCenter) {
        IRoom room;
        Observable observableI91;
        Disposable disposableSubscribe;
        Disposable disposableSubscribe2;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1641580si9 interfaceC1641580si9 = (InterfaceC1641580si9) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1641580si9.class);
        this.b = interfaceC1641580si9;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.c = compositeDisposable;
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null) {
            room = interfaceC1642330sjM.k6();
        } else {
            room = null;
        }
        this.d = room;
        MutableLiveData<AbstractC20956016sl> mutableLiveData = new MutableLiveData<>();
        this.f = mutableLiveData;
        this.g = mutableLiveData;
        this.h = new HashMap<>();
        this.i = new HashMap<>();
        this.j = new HashMap<>();
        this.k = new C20956916su(new AObjectS332S0100000_43(this, 6));
        ?? r0 = new InterfaceC20961616tf() { // from class: X.16sx
            @Override // X.InterfaceC20961616tf
            public final void LLILZLL(C20986916xk params) {
                Intrinsics.checkNotNullParameter(params, "params");
                ArrayList<InterfaceC20957316sy> arrayList = this.LIZ.i.get(Integer.valueOf(params.LIZ));
                if (arrayList != null) {
                    Iterator<InterfaceC20957316sy> it = arrayList.iterator();
                    while (it.hasNext()) {
                        it.next().LLILZLL(params);
                    }
                }
            }

            @Override // X.InterfaceC20961616tf
            public final void LLLLLZIL(C20987116xm params) {
                Intrinsics.checkNotNullParameter(params, "params");
                ArrayList<InterfaceC20957316sy> arrayList = this.LIZ.i.get(Integer.valueOf(params.LIZ));
                if (arrayList != null) {
                    Iterator<InterfaceC20957316sy> it = arrayList.iterator();
                    while (it.hasNext()) {
                        it.next().LLLLLZIL(params);
                    }
                }
            }

            @Override // X.InterfaceC20961616tf
            public final void LLIL(C20986916xk params) {
                String strLIZ;
                IBaseUser owner;
                Intrinsics.checkNotNullParameter(params, "params");
                C20956916su c20956916su = this.LIZ.k;
                IRoom iRoom = params.LJII;
                if (iRoom != null && (owner = iRoom.getOwner()) != null) {
                    strLIZ = C1639270seQ.LIZ(owner);
                } else {
                    strLIZ = null;
                }
                c20956916su.LIZ(new C20960216tR(new C0T86(strLIZ, TimeOutType.Invite_Time_Out)));
                ArrayList<InterfaceC20957316sy> arrayList = this.LIZ.i.get(Integer.valueOf(params.LIZ));
                if (arrayList != null) {
                    Iterator<InterfaceC20957316sy> it = arrayList.iterator();
                    while (it.hasNext()) {
                        it.next().LLIL(params);
                    }
                }
            }

            @Override // X.InterfaceC20961616tf
            public final void Q(C20987616xr params) {
                String strLIZ;
                Intrinsics.checkNotNullParameter(params, "params");
                C20956916su c20956916su = this.LIZ.k;
                IBaseUser owner = params.LJII.getOwner();
                if (owner != null) {
                    strLIZ = C1639270seQ.LIZ(owner);
                } else {
                    strLIZ = null;
                }
                c20956916su.LIZ(new C20960216tR(new C0T86(strLIZ, TimeOutType.Apply_Time_Out)));
                ArrayList<InterfaceC20957316sy> arrayList = this.LIZ.i.get(Integer.valueOf(params.LIZ));
                if (arrayList != null) {
                    Iterator<InterfaceC20957316sy> it = arrayList.iterator();
                    while (it.hasNext()) {
                        it.next().Q(params);
                    }
                }
            }

            @Override // X.InterfaceC20961616tf
            public final void W(ILinkerMessage _linkerMessage) {
                AbstractC20957716t2 abstractC20957716t2LIZ;
                Intrinsics.checkNotNullParameter(_linkerMessage, "_linkerMessage");
                ILinkerMessage iLinkerMessage = (ILinkerMessage) _linkerMessage.castTo(ILinkerMessage.class);
                int type = (int) iLinkerMessage.getType();
                if (type != 5) {
                    if (type != 8) {
                        abstractC20957716t2LIZ = null;
                    } else {
                        abstractC20957716t2LIZ = this.LIZ.k.LIZ(new C20959716tM(iLinkerMessage));
                    }
                } else {
                    abstractC20957716t2LIZ = this.LIZ.k.LIZ(new C20959816tN(iLinkerMessage));
                }
                ArrayList<InterfaceC20957316sy> arrayList = this.LIZ.i.get(Integer.valueOf((int) iLinkerMessage.getScene()));
                if (arrayList != null) {
                    Iterator<InterfaceC20957316sy> it = arrayList.iterator();
                    while (it.hasNext()) {
                        it.next().xd((int) iLinkerMessage.getScene(), iLinkerMessage, abstractC20957716t2LIZ);
                    }
                }
            }

            @Override // X.InterfaceC20961616tf
            public final void b0(ILinkerMessage _linkerMessage) {
                Intrinsics.checkNotNullParameter(_linkerMessage, "_linkerMessage");
                ILinkerMessage iLinkerMessage = (ILinkerMessage) _linkerMessage.castTo(ILinkerMessage.class);
                AbstractC20957716t2 abstractC20957716t2LIZ = this.LIZ.k.LIZ(new C20957816t3(iLinkerMessage, null));
                ArrayList<InterfaceC20957316sy> arrayList = this.LIZ.i.get(Integer.valueOf((int) iLinkerMessage.getScene()));
                if (arrayList != null) {
                    Iterator<InterfaceC20957316sy> it = arrayList.iterator();
                    while (it.hasNext()) {
                        it.next().U3((int) iLinkerMessage.getScene(), iLinkerMessage, abstractC20957716t2LIZ);
                    }
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC20961616tf
            public final void U(ILinkerMessage _linkerMessage) {
                AbstractC20956016sl abstractC20956016sl;
                String str;
                String str2;
                String interactIdStr;
                ILinkMicInfo fromLinkMicInfo;
                Intrinsics.checkNotNullParameter(_linkerMessage, "_linkerMessage");
                ILinkerMessage iLinkerMessage = (ILinkerMessage) _linkerMessage.castTo(ILinkerMessage.class);
                MutableLiveData mutableLiveData2 = this.LIZ.g;
                if (mutableLiveData2 != null && (abstractC20956016sl = (AbstractC20956016sl) mutableLiveData2.getValue()) != null) {
                    ConnectDataContext connectDataContext = this.LIZ;
                    long j = abstractC20956016sl.LIZ;
                    long id = 0;
                    if (j != 0 && j != C20872616fJ.LIZ(iLinkerMessage)) {
                        C20961716tg c20961716tg = connectDataContext.l;
                        Intrinsics.checkNotNullParameter(iLinkerMessage, "<this>");
                        long linkerId = iLinkerMessage.getLinkerId();
                        IRoom iRoom = connectDataContext.d;
                        if (iRoom != null) {
                            id = iRoom.getId();
                        }
                        ILinkerInviteContent invite = iLinkerMessage.getInvite();
                        if (invite != null) {
                            str = invite.get_fromUid();
                        } else {
                            str = null;
                        }
                        ILinkerInviteContent invite2 = iLinkerMessage.getInvite();
                        if (invite2 != null) {
                            str2 = invite2.get_secFromUid();
                        } else {
                            str2 = null;
                        }
                        ILinkerInviteContent invite3 = iLinkerMessage.getInvite();
                        if (invite3 != null && (fromLinkMicInfo = invite3.getFromLinkMicInfo()) != null) {
                            interactIdStr = fromLinkMicInfo.getInteractIdStr();
                        } else {
                            interactIdStr = null;
                        }
                        c20961716tg.LJII(new C20987816xt(7, str, linkerId, str2, id, 2, interactIdStr), null);
                        return;
                    }
                }
                ArrayList<InterfaceC20957316sy> arrayList = this.LIZ.i.get(Integer.valueOf((int) iLinkerMessage.getScene()));
                if (arrayList != null) {
                    ConnectDataContext connectDataContext2 = this.LIZ;
                    Iterator<InterfaceC20957316sy> it = arrayList.iterator();
                    while (it.hasNext()) {
                        InterfaceC20957316sy next = it.next();
                        int scene = (int) iLinkerMessage.getScene();
                        AbstractC20956016sl value = connectDataContext2.f.getValue();
                        if (value == null) {
                            value = new C20956216sn(0);
                        }
                        next.U2(scene, iLinkerMessage, new C20960016tP(value));
                    }
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:23:0x0091  */
            /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
            @Override // X.InterfaceC20961616tf
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void V(com.bytedance.android.livesdk.link.model.ILinkerMessage r33) {
                /*
                    Method dump skipped, instructions count: 425
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C20957216sx.V(com.bytedance.android.livesdk.link.model.ILinkerMessage):void");
            }

            @Override // X.InterfaceC20961616tf
            public final void LLJZ(C20961916ti params, long j) {
                Intrinsics.checkNotNullParameter(params, "params");
                ArrayList<InterfaceC20957316sy> arrayList = this.LIZ.i.get(Integer.valueOf(params.LIZ));
                if (arrayList != null) {
                    Iterator<InterfaceC20957316sy> it = arrayList.iterator();
                    while (it.hasNext()) {
                        it.next().LLJZ(params, j);
                    }
                }
            }

            @Override // X.InterfaceC20961616tf
            public final void LLLL(C20962016tj params, long j) {
                Intrinsics.checkNotNullParameter(params, "params");
                ArrayList<InterfaceC20957316sy> arrayList = this.LIZ.i.get(Integer.valueOf(params.LIZ));
                if (arrayList != null) {
                    Iterator<InterfaceC20957316sy> it = arrayList.iterator();
                    while (it.hasNext()) {
                        it.next().LLLL(params, j);
                    }
                }
            }

            @Override // X.InterfaceC20961616tf
            public final void Z(C20962016tj params, long j) {
                Intrinsics.checkNotNullParameter(params, "params");
                AbstractC20957716t2 abstractC20957716t2LIZ = this.LIZ.k.LIZ(new C20957816t3(null, params));
                ArrayList<InterfaceC20957316sy> arrayList = this.LIZ.i.get(Integer.valueOf(params.LIZ));
                if (arrayList != null) {
                    Iterator<InterfaceC20957316sy> it = arrayList.iterator();
                    while (it.hasNext()) {
                        it.next().Z(params, j, abstractC20957716t2LIZ);
                    }
                }
            }

            @Override // X.InterfaceC20961616tf
            public final void LLLLLLLLLL(C20961916ti params, Throwable th, long j) {
                Intrinsics.checkNotNullParameter(params, "params");
                ArrayList<InterfaceC20957316sy> arrayList = this.LIZ.i.get(Integer.valueOf(params.LIZ));
                if (arrayList != null) {
                    Iterator<InterfaceC20957316sy> it = arrayList.iterator();
                    while (it.hasNext()) {
                        it.next().LLLLLLLLLL(params, th, j);
                    }
                }
            }

            @Override // X.InterfaceC20961616tf
            public final void X(C20987116xm params, Throwable th, long j) {
                Intrinsics.checkNotNullParameter(params, "params");
                AbstractC20957716t2 abstractC20957716t2LIZ = this.LIZ.k.LIZ(new C20957616t1(params, null));
                ArrayList<InterfaceC20957316sy> arrayList = this.LIZ.i.get(Integer.valueOf(params.LIZ));
                if (arrayList != null) {
                    Iterator<InterfaceC20957316sy> it = arrayList.iterator();
                    while (it.hasNext()) {
                        it.next().x0(params, th, j, abstractC20957716t2LIZ);
                    }
                }
            }

            @Override // X.InterfaceC20961616tf
            public final void e0(C20962016tj params, Throwable th, long j) {
                Intrinsics.checkNotNullParameter(params, "params");
                AbstractC20957716t2 abstractC20957716t2LIZ = this.LIZ.k.LIZ(new C20957816t3(null, params));
                ArrayList<InterfaceC20957316sy> arrayList = this.LIZ.i.get(Integer.valueOf(params.LIZ));
                if (arrayList != null) {
                    Iterator<InterfaceC20957316sy> it = arrayList.iterator();
                    while (it.hasNext()) {
                        it.next().Hg(params, th, j, abstractC20957716t2LIZ);
                    }
                }
            }

            @Override // X.InterfaceC20961616tf
            public final void R(C20987116xm params, ILinkReplyResult replyResult, long j) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(replyResult, "replyResult");
                AbstractC20957716t2 abstractC20957716t2LIZ = this.LIZ.k.LIZ(new C20957616t1(params, replyResult));
                ArrayList<InterfaceC20957316sy> arrayList = this.LIZ.i.get(Integer.valueOf(params.LIZ));
                if (arrayList != null) {
                    Iterator<InterfaceC20957316sy> it = arrayList.iterator();
                    while (it.hasNext()) {
                        it.next().J1(params, replyResult, j, abstractC20957716t2LIZ);
                    }
                }
            }

            @Override // X.InterfaceC20961616tf
            public final void S(C20986916xk params, Throwable th, long j) {
                Intrinsics.checkNotNullParameter(params, "params");
                ArrayList<InterfaceC20957316sy> arrayList = this.LIZ.i.get(Integer.valueOf(params.LIZ));
                if (arrayList != null) {
                    ConnectDataContext connectDataContext = this.LIZ;
                    Iterator<InterfaceC20957316sy> it = arrayList.iterator();
                    while (it.hasNext()) {
                        InterfaceC20957316sy next = it.next();
                        AbstractC20956016sl value = connectDataContext.f.getValue();
                        if (value == null) {
                            value = new C20956216sn(0);
                        }
                        next.Ub(params, th, j, new C20960016tP(value));
                    }
                }
            }

            @Override // X.InterfaceC20961616tf
            public final void T(C20987816xt params, Throwable th, long j) {
                Intrinsics.checkNotNullParameter(params, "params");
                ArrayList<InterfaceC20957316sy> arrayList = this.LIZ.i.get(Integer.valueOf(params.LIZ));
                if (arrayList != null) {
                    ConnectDataContext connectDataContext = this.LIZ;
                    Iterator<InterfaceC20957316sy> it = arrayList.iterator();
                    while (it.hasNext()) {
                        InterfaceC20957316sy next = it.next();
                        AbstractC20956016sl value = connectDataContext.f.getValue();
                        if (value == null) {
                            value = new C20956216sn(0);
                        }
                        next.ac(params, th, j, new C20960016tP(value));
                    }
                }
            }

            @Override // X.InterfaceC20961616tf
            public final void Y(C20987616xr params, Throwable th, long j) {
                Intrinsics.checkNotNullParameter(params, "params");
                ArrayList<InterfaceC20957316sy> arrayList = this.LIZ.i.get(Integer.valueOf(params.LIZ));
                if (arrayList != null) {
                    ConnectDataContext connectDataContext = this.LIZ;
                    Iterator<InterfaceC20957316sy> it = arrayList.iterator();
                    while (it.hasNext()) {
                        InterfaceC20957316sy next = it.next();
                        AbstractC20956016sl value = connectDataContext.f.getValue();
                        if (value == null) {
                            value = new C20956216sn(0);
                        }
                        next.W7(params, th, j, new C20960016tP(value));
                    }
                }
            }

            @Override // X.InterfaceC20961616tf
            public final void a0(C20987816xt params, IAnchorPermitData permitData, long j) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(permitData, "permitData");
                AbstractC20957716t2 abstractC20957716t2LIZ = this.LIZ.k.LIZ(new C20957916t4(params, permitData));
                ArrayList<InterfaceC20957316sy> arrayList = this.LIZ.i.get(Integer.valueOf(params.LIZ));
                if (arrayList != null) {
                    Iterator<InterfaceC20957316sy> it = arrayList.iterator();
                    while (it.hasNext()) {
                        it.next().n0(params, permitData, j, abstractC20957716t2LIZ);
                    }
                }
            }

            @Override // X.InterfaceC20961616tf
            public final void c0(C20986916xk params, long j, ILinkInviteResult inviteResult) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(inviteResult, "inviteResult");
                AbstractC20957716t2 abstractC20957716t2LIZ = this.LIZ.k.LIZ(new C20957516t0(params, inviteResult));
                ArrayList<InterfaceC20957316sy> arrayList = this.LIZ.i.get(Integer.valueOf(params.LIZ));
                if (arrayList != null) {
                    Iterator<InterfaceC20957316sy> it = arrayList.iterator();
                    while (it.hasNext()) {
                        it.next().S4(params, j, inviteResult, abstractC20957716t2LIZ);
                    }
                }
            }

            @Override // X.InterfaceC20961616tf
            public final void d0(C20987616xr params, IAnchorApplyData applyResult, long j) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(applyResult, "applyResult");
                AbstractC20957716t2 abstractC20957716t2LIZ = this.LIZ.k.LIZ(new C20959916tO(params));
                ArrayList<InterfaceC20957316sy> arrayList = this.LIZ.i.get(Integer.valueOf(params.LIZ));
                if (arrayList != null) {
                    Iterator<InterfaceC20957316sy> it = arrayList.iterator();
                    while (it.hasNext()) {
                        it.next().x3(params, applyResult, j, abstractC20957716t2LIZ);
                    }
                }
            }
        };
        ?? r7 = new C20908116l2() { // from class: X.16sv
            @Override // X.C20908116l2, X.InterfaceC20957416sz
            public final void d(C20931516oo finishParams) {
                Intrinsics.checkNotNullParameter(finishParams, "finishParams");
                super.d(finishParams);
                this.a.k.LIZ(new C20960316tS(0));
                ArrayList<InterfaceC20957416sz> arrayList = this.a.j.get(Integer.valueOf(finishParams.LIZIZ));
                if (arrayList != null) {
                    Iterator<InterfaceC20957416sz> it = arrayList.iterator();
                    while (it.hasNext()) {
                        it.next().d(finishParams);
                    }
                }
            }

            @Override // X.C20908116l2, X.InterfaceC20957416sz
            public final void E(C20908016l1 leaveParams, Throwable th) {
                Intrinsics.checkNotNullParameter(leaveParams, "leaveParams");
                super.E(leaveParams, th);
                this.a.k.LIZ(new C20960316tS(0));
                ArrayList<InterfaceC20957416sz> arrayList = this.a.j.get(Integer.valueOf(leaveParams.LIZIZ));
                if (arrayList != null) {
                    Iterator<InterfaceC20957416sz> it = arrayList.iterator();
                    while (it.hasNext()) {
                        it.next().E(leaveParams, th);
                    }
                }
            }

            @Override // X.C20908116l2, X.InterfaceC20957416sz
            public final void G(C20908016l1 leaveParams, ExtraResponse<ILinkLeaveResultBridge, Extra> extraResponse) {
                Intrinsics.checkNotNullParameter(leaveParams, "leaveParams");
                super.G(leaveParams, extraResponse);
                this.a.k.LIZ(new C20960316tS(0));
                ArrayList<InterfaceC20957416sz> arrayList = this.a.j.get(Integer.valueOf(leaveParams.LIZIZ));
                if (arrayList != null) {
                    Iterator<InterfaceC20957416sz> it = arrayList.iterator();
                    while (it.hasNext()) {
                        it.next().G(leaveParams, extraResponse);
                    }
                }
            }

            @Override // X.C20908116l2, X.InterfaceC20957416sz
            public final void LLZZLLIL(C20931516oo finishParams, Throwable th) {
                Intrinsics.checkNotNullParameter(finishParams, "finishParams");
                super.LLZZLLIL(finishParams, th);
                this.a.k.LIZ(new C20960316tS(0));
                ArrayList<InterfaceC20957416sz> arrayList = this.a.j.get(Integer.valueOf(finishParams.LIZIZ));
                if (arrayList != null) {
                    Iterator<InterfaceC20957416sz> it = arrayList.iterator();
                    while (it.hasNext()) {
                        it.next().LLZZLLIL(finishParams, th);
                    }
                }
            }

            @Override // X.C20908116l2, X.InterfaceC20957416sz
            public final void o(C14P7 joinChannelParams, Throwable th) {
                Intrinsics.checkNotNullParameter(joinChannelParams, "joinChannelParams");
                super.o(joinChannelParams, th);
                ArrayList<InterfaceC20957416sz> arrayList = this.a.j.get(Integer.valueOf(joinChannelParams.LIZIZ));
                if (arrayList != null) {
                    Iterator<InterfaceC20957416sz> it = arrayList.iterator();
                    while (it.hasNext()) {
                        it.next().o(joinChannelParams, th);
                    }
                }
            }

            @Override // X.C20908116l2, X.InterfaceC20957416sz
            public final void F(final C14P7 joinChannelParams, ExtraResponse<IAnchorJoinChannelResultBridge, Extra> response) {
                Intrinsics.checkNotNullParameter(joinChannelParams, "joinChannelParams");
                Intrinsics.checkNotNullParameter(response, "response");
                super.F(joinChannelParams, response);
                C20956916su c20956916su = this.a.k;
                final IAnchorJoinChannelResultBridge iAnchorJoinChannelResultBridge = response.LIZJ;
                c20956916su.LIZ(new AbstractC20957116sw(joinChannelParams, iAnchorJoinChannelResultBridge) { // from class: X.16tL
                    public final IAnchorJoinChannelResultBridge LIZJ;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(14, "JoinChannelResultEvent");
                        Intrinsics.checkNotNullParameter(joinChannelParams, "params");
                        Intrinsics.checkNotNullParameter(iAnchorJoinChannelResultBridge, "JoinChannelResult");
                        this.LIZJ = iAnchorJoinChannelResultBridge;
                    }
                });
                ArrayList<InterfaceC20957416sz> arrayList = this.a.j.get(Integer.valueOf(joinChannelParams.LIZIZ));
                if (arrayList != null) {
                    Iterator<InterfaceC20957416sz> it = arrayList.iterator();
                    while (it.hasNext()) {
                        it.next().F(joinChannelParams, response);
                    }
                }
            }
        };
        final C20961716tg c20961716tg = new C20961716tg(dataCenter, this, r0);
        InterfaceC20862716di interfaceC20862716diLIZJ = C20936616pd.LIZJ();
        C17GG c17gg = new C17GG(interfaceC20862716diLIZJ != null ? interfaceC20862716diLIZJ.LJLJLJ() : null);
        InterfaceC1641580si9 interfaceC1641580si92 = c20961716tg.LIZJ;
        if (interfaceC1641580si92 != null) {
            C2481609hD.LIZIZ.getClass();
            Observable observableI912 = interfaceC1641580si92.i91(C2481609hD.LIZLLL, false, null);
            if (observableI912 != null && (disposableSubscribe2 = observableI912.subscribe(new AConsumerS130S0100000_43((Function1) new LinkOutManager$attach$1(c20961716tg), 16))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe2, c20961716tg.LJ);
            }
        }
        c20961716tg.LIZLLL = c17gg;
        C2481609hD.LIZIZ.getClass();
        MessageDescriptorImpl messageDescriptorImpl = C2481609hD.LIZJ;
        c17gg.LJIILL(messageDescriptorImpl, c20961716tg);
        InterfaceC20962616tp interfaceC20962616tp = new InterfaceC20962616tp() { // from class: X.16td
            @Override // X.InterfaceC20962616tp
            public final void LIZ(InterfaceC1638720sdX interfaceC1638720sdX, boolean z) {
                if (z && (interfaceC1638720sdX instanceof ILinkerMessageBridge)) {
                    ILinkerMessage iLinkerMessage = (ILinkerMessage) ((ILinkerMessageBridge) interfaceC1638720sdX).castTo(ILinkerMessage.class);
                    C20943016qf.LJJI(c20961716tg.LJII, 1, iLinkerMessage, iLinkerMessage.getLinkerId(), (int) iLinkerMessage.getType(), System.currentTimeMillis(), true, 128);
                }
            }
        };
        if (!c17gg.h.contains(interfaceC20962616tp)) {
            c17gg.h.add(interfaceC20962616tp);
        }
        this.l = c20961716tg;
        this.f6064m = new C20962216tl(dataCenter, r7);
        if (interfaceC1641580si9 != null && (observableI91 = interfaceC1641580si9.i91(messageDescriptorImpl, false, null)) != null && (disposableSubscribe = observableI91.subscribe(new AConsumerS130S0100000_43((Function1) new AnonymousClass1(this), 22))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, compositeDisposable);
        }
        RxUtilKt.LIZIZ(Yk1().subscribe(new Action() { // from class: X.17GH
            @Override // io.reactivex.functions.Action
            public final void run() {
                ConnectDataContext connectDataContext = this.a;
                connectDataContext.f.setValue(new C20956216sn(0));
                C20961716tg c20961716tg2 = connectDataContext.l;
                C17GG c17gg2 = c20961716tg2.LIZLLL;
                if (c17gg2 != null) {
                    c17gg2.LJIILJJIL();
                    c17gg2.g.clear();
                    Iterator<Map.Entry<String, CompositeDisposable>> it = c17gg2.j.entrySet().iterator();
                    while (it.hasNext()) {
                        it.next().getValue().dispose();
                    }
                    c17gg2.j.clear();
                    C17HB c17hb = c17gg2.i;
                    c17hb.getClass();
                    try {
                        c17hb.LIZLLL.clear();
                        C17HC andSet = c17hb.LIZJ.getAndSet(null);
                        if (andSet != null) {
                            C17HJ<?, ?, C17HF<?, ?>> c17hj = andSet.a.LIZ;
                            C14SN c14sn = new C14SN(new Exception("Task cancel"));
                            c17hj.getClass();
                            c17hj.LIZLLL.transition(new C17HL(c14sn), null);
                            Future<?> future = andSet.c;
                            if (future != null) {
                                future.cancel(true);
                            }
                        }
                        c17hb.LIZ.shutdownNow();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.rev4.mul21.api.tas13", "rel", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    c17gg2.h.clear();
                }
                if (!c20961716tg2.LJ.isDisposed()) {
                    c20961716tg2.LJ.dispose();
                }
                C20962216tl c20962216tl = connectDataContext.f6064m;
                if (!c20962216tl.LIZIZ.isDisposed()) {
                    c20962216tl.LIZIZ.dispose();
                }
                connectDataContext.c.dispose();
            }
        }), compositeDisposable);
        mutableLiveData.setValue(new C20956216sn(0));
    }

    @Override // X.InterfaceC20920216mz
    public final void zO(int i, InterfaceC20960816tX strategy) {
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        this.h.put(Integer.valueOf(i), strategy);
    }

    @Override // X.InterfaceC20920216mz
    public final void Xd1(int i, InterfaceC20957416sz listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ArrayList<InterfaceC20957416sz> arrayList = this.j.get(Integer.valueOf(i));
        if (arrayList != null) {
            arrayList.remove(listener);
        }
    }

    @Override // X.InterfaceC20920216mz
    public final void tG0(int i, InterfaceC20957316sy listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ArrayList<InterfaceC20957316sy> arrayList = this.i.get(Integer.valueOf(i));
        if (arrayList != null) {
            arrayList.remove(listener);
        }
    }

    @Override // X.InterfaceC20920216mz
    public final void gx0(int i, InterfaceC20957316sy listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.i.containsKey(Integer.valueOf(i))) {
            ArrayList<InterfaceC20957316sy> arrayList = this.i.get(Integer.valueOf(i));
            if (arrayList != null) {
                arrayList.add(listener);
                return;
            }
            return;
        }
        ArrayList<InterfaceC20957316sy> arrayList2 = new ArrayList<>();
        arrayList2.add(listener);
        this.i.put(Integer.valueOf(i), arrayList2);
    }

    @Override // X.InterfaceC20920216mz
    public final void hC(int i, InterfaceC20957416sz listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.j.containsKey(Integer.valueOf(i))) {
            ArrayList<InterfaceC20957416sz> arrayList = this.j.get(Integer.valueOf(i));
            if (arrayList != null) {
                arrayList.add(listener);
                return;
            }
            return;
        }
        ArrayList<InterfaceC20957416sz> arrayList2 = new ArrayList<>();
        arrayList2.add(listener);
        this.j.put(Integer.valueOf(i), arrayList2);
    }

    @Override // X.InterfaceC20920216mz
    public final void a00(C20961316tc switchSceneParams, AObjectS2S0200100_43 onSuccess, AObjectS2S0200100_43 onError) {
        Intrinsics.checkNotNullParameter(switchSceneParams, "switchSceneParams");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        InterfaceC20988416xz interfaceC20988416xzLIZ = C20962316tm.LIZ(InterfaceC20988416xz.LIZ);
        long j = switchSceneParams.LIZ;
        long j2 = switchSceneParams.LIZIZ;
        C20987316xo c20987316xo = (C20987316xo) interfaceC20988416xzLIZ;
        Observable observableLJIIL = c20987316xo.LJIIL(switchSceneParams.LIZJ, switchSceneParams.LJFF, switchSceneParams.LJI, j, j2, switchSceneParams.LIZLLL, switchSceneParams.LJ);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = observableLJIIL.compose(new C945080aal()).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS179S0300000_43(this, switchSceneParams, onSuccess, 1), 17), new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43((Object) onError, 5), 19));
        if (disposableSubscribe != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.c);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC20920216mz
    public final void J01(int i, final boolean z, final String str, final String str2, final Function1<? super IMultiChannelDataBridge, Unit> onSuccess, final Function1<? super Throwable, Unit> onError) {
        final long j;
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        AbstractC20956016sl abstractC20956016sl = (AbstractC20956016sl) this.g.getValue();
        long roomId = 0;
        if (abstractC20956016sl != null) {
            j = abstractC20956016sl.LIZ;
        } else {
            j = 0;
        }
        InterfaceC20988416xz interfaceC20988416xzLIZ = C20962316tm.LIZ(InterfaceC20988416xz.LIZ);
        IRoom iRoom = this.d;
        if (iRoom != null) {
            roomId = iRoom.getRoomId();
        }
        Observable<ExtraResponse<IMultiChannelData, Extra>> observableLJFF = ((C20987316xo) interfaceC20988416xzLIZ).LJFF(j, roomId, i);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        final long j2 = j;
        RxUtilKt.LIZIZ(observableLJFF.compose(new C945080aal()).subscribe(new AConsumerS130S0100000_43((Object) new Function1() { // from class: X.16pe
            /* JADX WARN: Removed duplicated region for block: B:20:0x0093  */
            /* JADX WARN: Removed duplicated region for block: B:25:0x00ac  */
            /* JADX WARN: Removed duplicated region for block: B:29:0x00bc A[PHI: r5
              0x00bc: PHI (r5v12 X.16yR) = (r5v11 X.16yR), (r5v14 X.16yR), (r5v14 X.16yR) binds: [B:13:0x0080, B:15:0x0086, B:17:0x008d] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invoke(java.lang.Object r20) throws org.json.JSONException {
                /*
                    r19 = this;
                    r4 = r19
                    r3 = r20
                    java.lang.String r9 = r1
                    java.lang.String r13 = r2
                    long r10 = r3
                    long r0 = r5
                    kotlin.jvm.functions.Function1 r2 = r7
                    boolean r4 = r8
                    com.bytedance.android.live.network.response.ExtraResponse r3 = (com.bytedance.android.live.network.response.ExtraResponse) r3
                    java.lang.StringBuilder r6 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r5 = "fetchMultiChannelInfo success reqSrc="
                    r6.append(r5)
                    r6.append(r9)
                    java.lang.String r5 = " reason="
                    r6.append(r5)
                    r6.append(r13)
                    java.lang.String r5 = ", resp:"
                    r6.append(r5)
                    DATA r5 = r3.LIZJ
                    com.bytedance.android.livesdk.link.model.bridge.IMultiChannelDataBridge r5 = (com.bytedance.android.livesdk.link.model.bridge.IMultiChannelDataBridge) r5
                    com.bytedance.android.livesdk.link.model.bridge.IMultiChannelInfoBridge r5 = r5.getMultiChannel()
                    r8 = 0
                    if (r5 == 0) goto Lbe
                    java.lang.String r5 = com.bytedance.android.livesdk.link.model.bridge.IMultiChannelInfoBridgeKt.toSimpleString(r5)
                L3a:
                    r6.append(r5)
                    java.lang.String r5 = " logId="
                    r6.append(r5)
                    java.lang.String r5 = r3.logId
                    r6.append(r5)
                    java.lang.String r7 = com.bytedance.memoryx.StringBuilderCache.release(r6)
                    r6 = 4
                    java.lang.String r5 = "ttlive_anchor_link_connect"
                    X.C21223317um.LIZJ(r6, r5, r7, r8)
                    java.lang.String r12 = java.lang.String.valueOf(r9)
                    long r14 = java.lang.System.currentTimeMillis()
                    long r14 = r14 - r0
                    DATA r0 = r3.LIZJ
                    com.bytedance.android.livesdk.link.model.IMultiChannelData r0 = (com.bytedance.android.livesdk.link.model.IMultiChannelData) r0
                    r5 = 0
                    r18 = 32
                    r17 = r5
                    r16 = r0
                    X.C20936516pc.LJIJ(r10, r12, r13, r14, r16, r17, r18)
                    DATA r0 = r3.LIZJ
                    com.bytedance.android.livesdk.link.model.bridge.IMultiChannelDataBridge r0 = (com.bytedance.android.livesdk.link.model.bridge.IMultiChannelDataBridge) r0
                    if (r0 == 0) goto La4
                    com.bytedance.android.livesdk.link.model.bridge.IMultiChannelInfoBridge r6 = r0.getMultiChannel()
                    if (r6 == 0) goto La4
                    boolean r0 = r6.getUseMultiChannel()
                    if (r0 == 0) goto La4
                    if (r4 == 0) goto La4
                    X.16di r0 = X.C20936616pd.LIZJ()
                    if (r0 == 0) goto Lbc
                    X.16yR r5 = r0.LJLJLJ()
                    if (r5 == 0) goto Lbc
                    boolean r1 = r5.LJJIII()
                    r0 = 1
                    if (r1 != r0) goto Lbc
                L8f:
                    java.lang.String r4 = "getCrossRoomRtcInfo"
                    if (r0 == 0) goto Lac
                    java.util.Map r0 = r6.getChannelMap()
                    if (r0 == 0) goto La4
                    java.util.Map r1 = kotlin.collections.MapsKt.toMutableMap(r0)
                    java.lang.String r0 = java.lang.String.valueOf(r10)
                    r5.LJJJ(r1, r4, r0)
                La4:
                    DATA r0 = r3.LIZJ
                    r2.invoke(r0)
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                    return r0
                Lac:
                    java.util.Map r1 = r6.getChannelMap()
                    if (r1 == 0) goto La4
                    if (r5 == 0) goto La4
                    java.lang.String r0 = java.lang.String.valueOf(r10)
                    r5.LLILLIZIL(r1, r4, r0)
                    goto La4
                Lbc:
                    r0 = 0
                    goto L8f
                Lbe:
                    r5 = r8
                    goto L3a
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C20936716pe.invoke(java.lang.Object):java.lang.Object");
            }
        }, 10), new AConsumerS130S0100000_43((Object) new Function1() { // from class: X.16pg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) throws JSONException {
                long j3 = j2;
                String str3 = str;
                String str4 = str2;
                long j4 = jCurrentTimeMillis;
                Function1 function1 = onError;
                Throwable th = (Throwable) obj;
                C20936516pc.LJIJ(j3, String.valueOf(str3), str4, System.currentTimeMillis() - j4, null, th, 16);
                function1.invoke(th);
                return Unit.INSTANCE;
            }
        }, 13)), this.c);
    }
}
