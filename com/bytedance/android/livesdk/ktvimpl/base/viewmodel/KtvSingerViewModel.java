package com.bytedance.android.livesdk.ktvimpl.base.viewmodel;

import X.AbstractC650230PVq;
import X.AnonymousClass0775;
import X.C0PS0;
import X.C0PV5;
import X.C0PV8;
import X.C0PVC;
import X.C0PVE;
import X.C0PVK;
import X.C0PVX;
import X.C0PVZ;
import X.C0PWE;
import X.C0PWP;
import X.C0PXP;
import X.C269190Aa2;
import X.C269530Aaa;
import X.C269790Ab0;
import X.C269880Ab9;
import X.C269920AbD;
import X.C269950AbG;
import X.C270280Abn;
import X.C307620Buv;
import X.C309360Bxj;
import X.C648360POl;
import X.C648950PQs;
import X.C649690PTo;
import X.C650040PUx;
import X.C650070PVa;
import X.C650120PVf;
import X.C650140PVh;
import X.C650240PVr;
import X.C668970Q5s;
import X.C936650aNA;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1591810rPs;
import X.InterfaceC1616790s4A;
import X.InterfaceC1702306eo;
import X.InterfaceC271070Ad4;
import X.InterfaceC639450Ovs;
import X.InterfaceC649050PRc;
import X.InterfaceC649820PUb;
import X.InterfaceC650530PWu;
import Y.AConsumerS102S0100000_15;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.ktv.common.music.control.IMusicControlNode;
import com.bytedance.android.live.ktv.common.music.control.KtvMusicControlManager;
import com.bytedance.android.live.ktv.common.music.download.KtvMusicManager;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceBusiness;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.KtvCoreController;
import com.bytedance.android.livesdk.ktvimpl.base.controlnode.PauseMusicControlNode;
import com.bytedance.android.livesdk.ktvimpl.base.sei.KtvSeiProcessor;
import com.bytedance.android.livesdk.ktvimpl.base.viewmodel.BaseCoreViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomSingerController;
import com.bytedance.android.livesdk.message.model.IKtvMessage;
import com.bytedance.android.livesdk.message.model.InteractiveSongUserInfo;
import com.bytedance.android.livesdk.message.model.MusicActionType;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.message.model.OrderInfo;
import com.bytedance.android.livesdk.message.model.PausePlaySongContent;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.model.ModeType;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS942S0100000_5;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class KtvSingerViewModel extends ViewModel implements OnMessageListener, C0PVX, C0PXP, InterfaceC649820PUb {
    public final InterfaceC649050PRc a;
    public final C0PV5 b;
    public final BaseCoreViewModel c;
    public KtvRoomSingerController d;
    public final CompositeDisposable e;
    public Long f;
    public boolean g;
    public Boolean h;
    public final String i;
    public final C0PVE j;
    public final boolean k;

    @Override // X.InterfaceC649820PUb
    public final void clearData() {
        onCleared();
    }

    @Override // X.InterfaceC649820PUb
    public final void eh() {
        KtvRoomSingerController ktvRoomSingerController = this.d;
        if (ktvRoomSingerController != null) {
            KtvRoomSingerController.LJIIJJI(ktvRoomSingerController);
        }
    }

    @Override // X.InterfaceC649820PUb
    public final KtvCoreController gm() {
        KtvRoomSingerController ktvRoomSingerController = this.d;
        if (ktvRoomSingerController != null) {
            return ktvRoomSingerController.LJIILL();
        }
        return null;
    }

    @Override // X.InterfaceC649820PUb
    public final void LLJ() {
        InterfaceC650530PWu interfaceC650530PWuLJIILLIIL;
        this.g = false;
        KtvRoomSingerController ktvRoomSingerController = this.d;
        if (ktvRoomSingerController != null && (interfaceC650530PWuLJIILLIIL = ktvRoomSingerController.LJIILLIIL()) != null) {
            interfaceC650530PWuLJIILLIIL.LLJ();
        }
    }

    @Override // X.InterfaceC649820PUb
    public final void onPageCreate() {
        InterfaceC650530PWu interfaceC650530PWuLJIILLIIL;
        this.g = true;
        KtvRoomSingerController ktvRoomSingerController = this.d;
        if (ktvRoomSingerController != null && (interfaceC650530PWuLJIILLIIL = ktvRoomSingerController.LJIILLIIL()) != null) {
            interfaceC650530PWuLJIILLIIL.onPageCreate();
        }
    }

    @Override // X.InterfaceC649820PUb
    public final void onPageResume() {
        InterfaceC650530PWu interfaceC650530PWuLJIILLIIL;
        this.g = true;
        KtvRoomSingerController ktvRoomSingerController = this.d;
        if (ktvRoomSingerController != null && (interfaceC650530PWuLJIILLIIL = ktvRoomSingerController.LJIILLIIL()) != null) {
            interfaceC650530PWuLJIILLIIL.onPageResume();
        }
    }

    public final MusicPanel Yk1() {
        InterfaceC1162704Zy<List<MusicPanel>> interfaceC1162704ZyAl1;
        List<MusicPanel> value;
        C307620Buv.f.getClass();
        if (C269530Aaa.LIZLLL()) {
            C307620Buv c307620BuvLIZIZ = C269530Aaa.LIZIZ();
            Object obj = null;
            if (c307620BuvLIZIZ == null || (interfaceC1162704ZyAl1 = c307620BuvLIZIZ.al1()) == null || (value = interfaceC1162704ZyAl1.getValue()) == null) {
                return null;
            }
            Iterator<T> it = value.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (!((MusicPanel) next).isSelfSeeing()) {
                    obj = next;
                    break;
                }
            }
            return (MusicPanel) obj;
        }
        KtvContext.L1.getClass();
        return C269950AbG.LIZ(C0PWP.LJI());
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        IMessageManager iMessageManager;
        InterfaceC1702306eo<KtvSeiProcessor> interfaceC1702306eoCl1;
        KtvSeiProcessor value;
        KtvContext.L1.getClass();
        KtvContext ktvContextLJI = C0PWP.LJI();
        if (ktvContextLJI != null && (interfaceC1702306eoCl1 = ktvContextLJI.Cl1()) != null && (value = interfaceC1702306eoCl1.getValue()) != null) {
            value.LJI(this);
        }
        BaseCoreViewModel baseCoreViewModel = this.c;
        if (baseCoreViewModel != null) {
            baseCoreViewModel.M61(this.j);
        }
        KtvRoomSingerController ktvRoomSingerController = this.d;
        if (ktvRoomSingerController != null) {
            ktvRoomSingerController.LJIIIIZZ();
        }
        this.d = null;
        this.e.dispose();
        DataCenter dataCenter = this.b.getDataCenter();
        if (dataCenter != null && (iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null)) != null) {
            iMessageManager.removeMessageListener(this);
        }
    }

    @Override // X.InterfaceC649820PUb
    public final void B60(int i) {
        KtvRoomSingerController ktvRoomSingerController = this.d;
        if (ktvRoomSingerController != null) {
            ktvRoomSingerController.LJIIIIZZ = i;
        }
    }

    @Override // X.InterfaceC649820PUb
    public final void kQ0(String str) {
        KtvRoomSingerController ktvRoomSingerController = this.d;
        if (ktvRoomSingerController != null) {
            if (str == null) {
                str = "sing_challenge";
            }
            ktvRoomSingerController.LJIILLIIL = str;
        }
    }

    @Override // X.InterfaceC649820PUb
    public final boolean Id1(MusicPanel musicPanel) {
        if (this.d == null || musicPanel == null || !(!KtvUtilsKt.LJIIL(musicPanel))) {
            return false;
        }
        return true;
    }

    @Override // X.C0PXP
    public final void ad(C650240PVr result) {
        C0PV8 c0pv8;
        KtvRoomSingerController ktvRoomSingerController;
        Intrinsics.checkNotNullParameter(result, "result");
        AbstractC650230PVq abstractC650230PVq = result.LIZIZ;
        if ((abstractC650230PVq instanceof C0PV8) && (c0pv8 = (C0PV8) abstractC650230PVq) != null && c0pv8.LIZLLL() == 1 && (ktvRoomSingerController = this.d) != null) {
            ktvRoomSingerController.LJFF(c0pv8);
        }
    }

    @Override // X.C0PXP
    public final boolean je1(C650240PVr result) {
        C0PV8 c0pv8;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        Intrinsics.checkNotNullParameter(result, "result");
        AbstractC650230PVq abstractC650230PVq = result.LIZIZ;
        String ownerUserIdString = null;
        if ((abstractC650230PVq instanceof C0PV8) && (c0pv8 = (C0PV8) abstractC650230PVq) != null) {
            String strLIZIZ = c0pv8.LIZIZ();
            InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
            if (interfaceC1591810rPsLJIIJ != null && (room = interfaceC1591810rPsLJIIJ.getRoom()) != null && (value = room.getValue()) != null) {
                ownerUserIdString = value.getOwnerUserIdString();
            }
            if (!Intrinsics.areEqual(strLIZIZ, ownerUserIdString)) {
                C307620Buv.f.getClass();
                if (C269530Aaa.LIZLLL() && !C269530Aaa.LJ()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // X.InterfaceC649820PUb
    public final void n5(boolean z) {
        C0PVZ curState;
        MusicPanel musicPanelYk1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("togglePause:");
        sb.append(z);
        String strRelease = StringBuilderCache.release(sb);
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(", invoke class :");
        sb2.append(KtvSingerViewModel.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
        BaseCoreViewModel baseCoreViewModel = this.c;
        if (baseCoreViewModel != null) {
            curState = baseCoreViewModel.getCurState();
        } else {
            curState = null;
        }
        if (!(curState instanceof C0PWE) && (musicPanelYk1 = Yk1()) != null) {
            Lazy<KtvMusicControlManager> lazy = KtvMusicControlManager.LIZLLL;
            KtvMusicControlManager ktvMusicControlManagerLIZ = C270280Abn.LIZ();
            PauseMusicControlNode pauseMusicControlNode = new PauseMusicControlNode(musicPanelYk1, z, ModeType.KTV_MODE);
            KtvRoomSingerController ktvRoomSingerController = this.d;
            ktvMusicControlManagerLIZ.getClass();
            if (ktvRoomSingerController != null) {
                ktvMusicControlManagerLIZ.LJI(pauseMusicControlNode, ktvRoomSingerController);
            }
            ktvMusicControlManagerLIZ.LIZIZ.LIZIZ(pauseMusicControlNode);
            Function1<? super IMusicControlNode, Unit> function1 = ktvMusicControlManagerLIZ.LIZJ;
            if (function1 != null) {
                function1.invoke(pauseMusicControlNode);
            }
        }
    }

    @Override // X.InterfaceC649820PUb
    public final void uB(boolean z) {
        Boolean boolValueOf;
        InterfaceC1616790s4A<Boolean> interfaceC1616790s4ACl1;
        KtvRoomSingerController ktvRoomSingerController = this.d;
        if (ktvRoomSingerController != null) {
            InterfaceC650530PWu interfaceC650530PWuLJIILLIIL = ktvRoomSingerController.LJIILLIIL();
            boolean zLJIJJLI = false;
            if (interfaceC650530PWuLJIILLIIL != null) {
                interfaceC650530PWuLJIILLIIL.LJJIJLIJ(z, false);
            }
            MutableLiveData<Boolean> mutableLiveData = ktvRoomSingerController.LJIIIZ;
            InterfaceC650530PWu interfaceC650530PWuLJIILLIIL2 = ktvRoomSingerController.LJIILLIIL();
            if (interfaceC650530PWuLJIILLIIL2 != null) {
                boolValueOf = Boolean.valueOf(interfaceC650530PWuLJIILLIIL2.LJIJJLI());
            } else {
                boolValueOf = null;
            }
            mutableLiveData.setValue(boolValueOf);
            C650040PUx.o.getClass();
            C650040PUx c650040PUxLIZ = C269190Aa2.LIZ();
            if (c650040PUxLIZ != null && (interfaceC1616790s4ACl1 = c650040PUxLIZ.cl1()) != null) {
                InterfaceC650530PWu interfaceC650530PWuLJIILLIIL3 = ktvRoomSingerController.LJIILLIIL();
                if (interfaceC650530PWuLJIILLIIL3 != null) {
                    zLJIJJLI = interfaceC650530PWuLJIILLIIL3.LJIJJLI();
                }
                interfaceC1616790s4ACl1.LIZ(Boolean.valueOf(zLJIJJLI));
            }
        }
    }

    @Override // X.InterfaceC649820PUb
    public final void WG(String str) {
        C650070PVa c650070PVa;
        boolean z;
        InterfaceC649050PRc interfaceC649050PRc;
        InterfaceC639450Ovs interfaceC639450OvsLJIIIIZZ;
        KtvRoomSingerController ktvRoomSingerController;
        InterfaceC1162704Zy<AnonymousClass0775> interfaceC1162704ZyEl1;
        AnonymousClass0775 value;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initLiveStreamWrapper source:");
        sb.append(str);
        sb.append(", liveStreamWrapper is null:");
        KtvRoomSingerController ktvRoomSingerController2 = this.d;
        C650120PVf c650120PVfLIZIZ = null;
        if (ktvRoomSingerController2 != null) {
            c650070PVa = ktvRoomSingerController2.LJ;
        } else {
            c650070PVa = null;
        }
        boolean z2 = true;
        if (c650070PVa == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(", ktvRoomProvider.LiveStream is null:");
        InterfaceC649050PRc interfaceC649050PRc2 = this.a;
        if (interfaceC649050PRc2 != null && interfaceC649050PRc2.LJIIIIZZ(this.b.getRoomEntity().isAnchor()) != null) {
            z2 = false;
        }
        sb.append(z2);
        String strRelease = StringBuilderCache.release(sb);
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("KtvSingerViewModel");
        sb2.append(" :");
        sb2.append(strRelease);
        sb2.append(", invoke class :");
        sb2.append(KtvSingerViewModel.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
        KtvRoomSingerController ktvRoomSingerController3 = this.d;
        if ((ktvRoomSingerController3 == null || ktvRoomSingerController3.LJ == null || !((Boolean) KtvSettingHelper.LLIL.getValue()).booleanValue()) && (interfaceC649050PRc = this.a) != null && (interfaceC639450OvsLJIIIIZZ = interfaceC649050PRc.LJIIIIZZ(this.b.getRoomEntity().isAnchor())) != null && (ktvRoomSingerController = this.d) != null) {
            KtvContext.L1.getClass();
            KtvContext ktvContextLJI = C0PWP.LJI();
            if (ktvContextLJI != null && (interfaceC1162704ZyEl1 = ktvContextLJI.El1()) != null && (value = interfaceC1162704ZyEl1.getValue()) != null && this.b.getRoomEntity().isAnchor()) {
                c650120PVfLIZIZ = C0PWP.LJIIIZ() ? C650140PVh.LIZIZ(value) : C650140PVh.LIZ(value);
            }
            ktvRoomSingerController.LJ = new C650070PVa(interfaceC639450OvsLJIIIIZZ, c650120PVfLIZIZ);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        PausePlaySongContent pausePlaySongContent;
        MusicPanel musicPanelYk1;
        String idString;
        int actionType;
        KtvRoomSingerController ktvRoomSingerController;
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        InteractiveSongUserInfo interactiveSongUserInfo;
        if (iMessage instanceof IKtvMessage) {
            IKtvMessage iKtvMessage = (IKtvMessage) iMessage;
            if (iKtvMessage.getMessageType() == 5 && (pausePlaySongContent = iKtvMessage.getPausePlaySongContent()) != null && (musicPanelYk1 = Yk1()) != null) {
                IBaseUser currentUser = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUser();
                Intrinsics.checkNotNullExpressionValue(currentUser, "getCurrentUser(...)");
                String idString2 = currentUser.getIdString();
                OrderInfo orderInfoLJJ = musicPanelYk1.getMusic().LJJ();
                if (orderInfoLJJ != null && (interactiveSongUserInfo = orderInfoLJJ.topUser) != null) {
                    idString = interactiveSongUserInfo.getIdString();
                } else {
                    idString = null;
                }
                if (!Intrinsics.areEqual(idString2, idString)) {
                    C307620Buv.f.getClass();
                    if (!C269530Aaa.LIZLLL()) {
                        return;
                    }
                }
                if (!Intrinsics.areEqual(currentUser.getIdString(), pausePlaySongContent.getSingerIdString())) {
                    C307620Buv.f.getClass();
                    if (!C269530Aaa.LIZLLL()) {
                        return;
                    }
                }
                if (!((Boolean) KtvSettingHelper.LLIIJLIL.getValue()).booleanValue() && Intrinsics.areEqual(currentUser.getIdString(), pausePlaySongContent.getFromUserIdString())) {
                    C307620Buv.f.getClass();
                    if (!C269530Aaa.LIZLLL()) {
                        return;
                    }
                }
                C307620Buv.f.getClass();
                if ((C269530Aaa.LIZLLL() && !C269530Aaa.LJ()) || (actionType = pausePlaySongContent.getActionType()) == MusicActionType.NONE.ordinal()) {
                    return;
                }
                if (actionType == MusicActionType.PAUSE.ordinal()) {
                    KtvRoomSingerController ktvRoomSingerController2 = this.d;
                    if (ktvRoomSingerController2 != null && (mutableLiveData2 = ktvRoomSingerController2.LJIIJ) != null && Intrinsics.areEqual(mutableLiveData2.getValue(), Boolean.TRUE)) {
                        return;
                    }
                } else if (actionType == MusicActionType.RESUME.ordinal() && ((ktvRoomSingerController = this.d) == null || (mutableLiveData = ktvRoomSingerController.LJIIJ) == null || !Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE))) {
                    return;
                }
                KtvRoomSingerController ktvRoomSingerController3 = this.d;
                if (ktvRoomSingerController3 == null) {
                    return;
                }
                ktvRoomSingerController3.LJIJJ();
            }
        }
    }

    public final void Zk1(boolean z) {
        InterfaceC639450Ovs interfaceC639450OvsLJIIIIZZ;
        InterfaceC650530PWu interfaceC650530PWuLJIILLIIL;
        KtvRoomSingerController ktvRoomSingerController;
        InterfaceC650530PWu interfaceC650530PWuLJIILLIIL2;
        KtvSeiProcessor value;
        Long lValueOf;
        MusicPanel musicPanel;
        if (KtvSettingHelper.LJIJ() && Intrinsics.areEqual(this.h, Boolean.valueOf(z))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleCurrentUserSingerRoleChange ;; is same state ;; isSinger == ");
            sb.append(z);
            String strRelease = StringBuilderCache.release(sb);
            String strLIZIZ = C269880Ab9.LIZIZ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(", invoke class :");
            sb2.append(KtvSingerViewModel.class.getSimpleName());
            ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
            return;
        }
        this.h = Boolean.valueOf(z);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("currentUserIsSinger:");
        sb3.append(z);
        String strRelease2 = StringBuilderCache.release(sb3);
        String strLIZIZ2 = C269880Ab9.LIZIZ();
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(strRelease2);
        sb4.append(", invoke class :");
        sb4.append(KtvSingerViewModel.class.getSimpleName());
        ALogger.i(strLIZIZ2, StringBuilderCache.release(sb4));
        KtvRoomSingerController ktvRoomSingerController2 = this.d;
        if (ktvRoomSingerController2 != null) {
            ktvRoomSingerController2.LJIIIIZZ();
        }
        KtvContext.L1.getClass();
        KtvContext ktvContextLJI = C0PWP.LJI();
        String title = null;
        if (this.k && z) {
            ktvContextLJI.Cl1().getValue().b = this.i;
        } else {
            ktvContextLJI.Cl1().getValue().b = null;
            if (!z) {
                ktvContextLJI.Cl1().getValue().LJI(this);
                BaseCoreViewModel baseCoreViewModel = this.c;
                if (baseCoreViewModel != null) {
                    baseCoreViewModel.M61(this.j);
                }
                KtvRoomSingerController ktvRoomSingerController3 = this.d;
                if (ktvRoomSingerController3 != null) {
                    ktvRoomSingerController3.LJIIIIZZ();
                }
                this.d = null;
                return;
            }
        }
        C0PV5 c0pv5 = this.b;
        CompositeDisposable compositeDisposable = this.e;
        InterfaceC649050PRc interfaceC649050PRc = this.a;
        if (interfaceC649050PRc != null) {
            interfaceC639450OvsLJIIIIZZ = interfaceC649050PRc.LJIIIIZZ(c0pv5.getRoomEntity().isAnchor());
        } else {
            interfaceC639450OvsLJIIIIZZ = null;
        }
        this.d = new KtvRoomSingerController(c0pv5, compositeDisposable, interfaceC639450OvsLJIIIIZZ, interfaceC649050PRc, new ALambdaS942S0100000_5(this, 3));
        BaseCoreViewModel baseCoreViewModel2 = this.c;
        if (baseCoreViewModel2 != null) {
            baseCoreViewModel2.oZ0(CollectionsKt__CollectionsKt.arrayListOf("state", "effect"), this.j, false);
        }
        final KtvRoomSingerController ktvRoomSingerController4 = this.d;
        if (ktvRoomSingerController4 != null) {
            C307620Buv.f.getClass();
            if (C269530Aaa.LIZLLL()) {
                C307620Buv c307620BuvLIZIZ = C269530Aaa.LIZIZ();
                if (c307620BuvLIZIZ != null && (musicPanel = (MusicPanel) CollectionsKt___CollectionsKt.getOrNull(c307620BuvLIZIZ.Zk1(), 0)) != null) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("init singer controller,TuningNext,");
                    sb5.append(musicPanel.getMusic().LJIJJ());
                    String strRelease3 = StringBuilderCache.release(sb5);
                    String strLIZIZ3 = C269880Ab9.LIZIZ();
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append(strRelease3);
                    sb6.append(", invoke class :");
                    sb6.append(KtvRoomSingerController.class.getSimpleName());
                    ALogger.i(strLIZIZ3, StringBuilderCache.release(sb6));
                    if (!KtvUtilsKt.LJIIL(musicPanel)) {
                        KtvMusicManager.LJ(KtvMusicManager.LIZ, musicPanel, new InterfaceC271070Ad4() { // from class: X.0PVH
                            @Override // X.InterfaceC271070Ad4
                            public final void LIZ(MusicPanel musicPanel2, int i, String str) {
                            }

                            @Override // X.InterfaceC271070Ad4
                            public final void LIZJ(int i, MusicPanel musicPanel2) {
                            }

                            @Override // X.InterfaceC271070Ad4
                            public final void LIZIZ(MusicPanel musicPanel2, String str, String str2) {
                                BaseCoreViewModel baseCoreViewModelLJIILJJIL;
                                if (musicPanel2 != null && (baseCoreViewModelLJIILJJIL = ktvRoomSingerController4.LJIILJJIL()) != null) {
                                    baseCoreViewModelLJIILJJIL.aQ(new C0PVK(musicPanel2), "KtvRoomSingerController");
                                }
                            }
                        }, false, null, false, 28);
                    } else {
                        BaseCoreViewModel baseCoreViewModelLJIILJJIL = ktvRoomSingerController4.LJIILJJIL();
                        if (baseCoreViewModelLJIILJJIL != null) {
                            baseCoreViewModelLJIILJJIL.aQ(new C0PVK(musicPanel), "KtvRoomSingerController");
                        }
                    }
                }
            } else {
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("KtvRoomSingerController tryTuningNext");
                sb7.append(", invoke class :");
                sb7.append(KtvRoomSingerController.class.getSimpleName());
                ALogger.i("logKtvMainPath", StringBuilderCache.release(sb7));
                MusicPanel musicPanelLIZ = C269950AbG.LIZ(C0PWP.LJI());
                if (musicPanelLIZ != null) {
                    lValueOf = Long.valueOf(musicPanelLIZ.getMusicId());
                    title = musicPanelLIZ.getTitle();
                } else {
                    lValueOf = null;
                }
                JSONObject jSONObject = new JSONObject();
                if (lValueOf != null) {
                    lValueOf.longValue();
                    jSONObject.put("songId", lValueOf.longValue());
                }
                if (title != null && title.length() != 0) {
                    jSONObject.put("musicName", title);
                }
                C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.KTV, MultiTraceData$TraceEvent.MusicPlayFlow, "transitionNext", 0, null, jSONObject, 88);
                if (musicPanelLIZ != null) {
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append("init singer controller,TuningNext,");
                    sb8.append(musicPanelLIZ.getMusic().LJIJJ());
                    String strRelease4 = StringBuilderCache.release(sb8);
                    String strLIZIZ4 = C269880Ab9.LIZIZ();
                    StringBuilder sb9 = StringBuilderCache.get();
                    sb9.append(strRelease4);
                    sb9.append(", invoke class :");
                    sb9.append(KtvRoomSingerController.class.getSimpleName());
                    ALogger.i(strLIZIZ4, StringBuilderCache.release(sb9));
                    BaseCoreViewModel baseCoreViewModelLJIILJJIL2 = ktvRoomSingerController4.LJIILJJIL();
                    if (baseCoreViewModelLJIILJJIL2 != null) {
                        baseCoreViewModelLJIILJJIL2.aQ(new C0PVK(musicPanelLIZ), "KtvRoomSingerController");
                    }
                }
            }
        }
        WG("handleCurrentUserSingerRoleChange");
        InterfaceC1702306eo<KtvSeiProcessor> interfaceC1702306eoCl1 = ktvContextLJI.Cl1();
        if (interfaceC1702306eoCl1 != null && (value = interfaceC1702306eoCl1.getValue()) != null) {
            value.LIZJ(this, 5.0f);
        }
        if (this.g && (ktvRoomSingerController = this.d) != null && (interfaceC650530PWuLJIILLIIL2 = ktvRoomSingerController.LJIILLIIL()) != null) {
            interfaceC650530PWuLJIILLIIL2.onPageResume();
        }
        KtvRoomSingerController ktvRoomSingerController5 = this.d;
        if (ktvRoomSingerController5 != null && (interfaceC650530PWuLJIILLIIL = ktvRoomSingerController5.LJIILLIIL()) != null) {
            interfaceC650530PWuLJIILLIIL.LIZ();
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0PVE] */
    public KtvSingerViewModel(InterfaceC649050PRc ktvRoomProvider, C0PV5 dataEntityProxy, BaseCoreViewModel coreViewModel) {
        C0PS0 c0ps0LIZ;
        IMessageManager iMessageManager;
        Disposable disposableKl1;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        String currentUserIdStr;
        Intrinsics.checkNotNullParameter(ktvRoomProvider, "ktvRoomProvider");
        Intrinsics.checkNotNullParameter(dataEntityProxy, "dataEntityProxy");
        Intrinsics.checkNotNullParameter(coreViewModel, "coreViewModel");
        this.a = ktvRoomProvider;
        this.b = dataEntityProxy;
        this.c = coreViewModel;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.e = compositeDisposable;
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        this.i = (iMiddlewareUserService == null || (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) == null || (currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr()) == null) ? null : currentUserIdStr;
        this.j = new C649690PTo() { // from class: X.0PVE
            @Override // X.C649690PTo, X.InterfaceC650100PVd
            public final void LIZ(C909610ZfY<? extends C0PVZ, ? extends AbstractC650090PVc, ? extends AbstractC650250PVs> transition) {
                Intrinsics.checkNotNullParameter(transition, "transition");
                KtvRoomSingerController ktvRoomSingerController = this.LIZ.d;
                if (ktvRoomSingerController != null) {
                    ktvRoomSingerController.LIZJ(transition);
                }
            }

            @Override // X.C649690PTo, X.InterfaceC650100PVd
            public final void LIZIZ(AbstractC650250PVs sideEffect) throws JSONException {
                Intrinsics.checkNotNullParameter(sideEffect, "sideEffect");
                KtvRoomSingerController ktvRoomSingerController = this.LIZ.d;
                if (ktvRoomSingerController != null) {
                    ktvRoomSingerController.LJIJI(sideEffect);
                }
            }
        };
        this.k = ((Boolean) C668970Q5s.v.getValue(null, C668970Q5s.LIZ[254])).booleanValue();
        KtvContext.L1.getClass();
        if (C0PWP.LJI().Gl1()) {
            int i = C648950PQs.g;
            c0ps0LIZ = C269920AbD.LIZ();
        } else {
            int i2 = C648360POl.g;
            c0ps0LIZ = C269790Ab0.LIZ();
        }
        if (c0ps0LIZ != null && (disposableKl1 = c0ps0LIZ.kl1(null, false, new AConsumerS102S0100000_15(this, 215))) != null) {
            RxUtilKt.LIZIZ(disposableKl1, compositeDisposable);
        }
        Zk1(C0PWP.LJI().Fl1());
        Disposable disposableKl12 = C0PWP.LJI().Kl1(null, false, new AConsumerS102S0100000_15(this, 216));
        if (disposableKl12 != null) {
            RxUtilKt.LIZIZ(disposableKl12, compositeDisposable);
        }
        DataCenter dataCenter = dataEntityProxy.getDataCenter();
        if (dataCenter != null && (iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null)) != null) {
            iMessageManager.addMessageListener(MessageType.KTV_MESSAGE.getIntType(), this);
        }
    }

    public final void al1(String anchorId, int i, int i2, int i3, float f, float f2, float f3) {
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        KtvRoomSingerController ktvRoomSingerController = this.d;
        if (ktvRoomSingerController != null) {
            JSONObject jSONObjectLIZ = C0PVC.LIZ(f, f2, f3, i, i2, anchorId, i3, null, 0);
            C650070PVa c650070PVa = ktvRoomSingerController.LJ;
            if (c650070PVa != null) {
                c650070PVa.LIZ("ktv_midi_sei", jSONObjectLIZ);
            }
        }
    }
}
