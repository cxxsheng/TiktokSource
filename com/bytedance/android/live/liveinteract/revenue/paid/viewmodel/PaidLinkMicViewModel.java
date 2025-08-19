package com.bytedance.android.live.liveinteract.revenue.paid.viewmodel;

import X.C01GW;
import X.C0BZ6;
import X.C0C7H;
import X.C0C8O;
import X.C0C8P;
import X.C0CHZ;
import X.C0CIP;
import X.C0CKT;
import X.C12M5;
import X.C1637570sbg;
import X.C293050BTw;
import X.C294890BaO;
import X.C294930BaS;
import X.C294960BaV;
import X.C297320BeJ;
import X.C297730Bey;
import X.C306940Btp;
import X.C306950Btq;
import X.C307080Bu3;
import X.C307650Buy;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C310440BzT;
import X.C312800C7v;
import X.C313820CBt;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1702406ep;
import X.InterfaceC294910BaQ;
import X.InterfaceC307050Bu0;
import X.InterfaceC309940Byf;
import Y.AConsumerS94S0100000_6;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.plantform.api.LinkPaidLinkApi;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.core.GuestLinkManager;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.voicechat.IVoiceChatGuestService;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.model.interact.INormalPaidLinkmicInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.IPlayModeInfoResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.NormalPaidLinkmicAddPriceStrategy;
import com.bytedance.android.livesdk.chatroom.model.interact.UserPaidBenefitInfoResponse;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicGuideMessageBridge;
import com.bytedance.android.livesdk.message.model.ILinkmicProfitMessage;
import com.bytedance.android.livesdk.message.model.ILinkmicProfitNormalPaidLinkmicAddPriceContent;
import com.bytedance.android.livesdk.message.model.ILinkmicProfitNormalPaidLinkmicAddPriceContentKt;
import com.bytedance.android.livesdk.message.model.ILinkmicProfitNormalPaidLinkmicCloseContent;
import com.bytedance.android.livesdk.message.model.ILinkmicProfitNormalPaidLinkmicConfigUpdateContent;
import com.bytedance.android.livesdk.message.model.ILinkmicProfitNormalPaidLinkmicOpenContent;
import com.bytedance.android.livesdk.message.model.INormalPaidLinkmicMigrateToPlayContent;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.common.utility.Lists;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS357S0000000_5;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class PaidLinkMicViewModel extends ViewModel implements OnMessageListener, InterfaceC294910BaQ {
    public final NextLiveData<C294930BaS> a;
    public final NextLiveData<C294930BaS> b;
    public final NextLiveData<C01GW> c;
    public final NextLiveData<C01GW> d;
    public final NextLiveData<String> e;
    public final NextLiveData<String> f;
    public final Lazy g;
    public boolean h;
    public long i;
    public List<String> j;
    public final CompositeDisposable k;

    @Override // X.InterfaceC294910BaQ
    public final long DK0() {
        return this.i;
    }

    @Override // X.InterfaceC294910BaQ
    public final boolean He() {
        return this.h;
    }

    @Override // X.InterfaceC294910BaQ
    public final NextLiveData<C294930BaS> bE0() {
        return this.b;
    }

    @Override // X.InterfaceC294910BaQ
    public final NextLiveData<C294930BaS> tO0() {
        return this.b;
    }

    @Override // X.InterfaceC294910BaQ
    public final void KZ0() {
        this.j.clear();
    }

    @Override // X.InterfaceC294910BaQ
    public final boolean f3() {
        return C297320BeJ.LIZ();
    }

    @Override // X.InterfaceC294910BaQ
    public final C294930BaS L4() {
        return this.b.getValue();
    }

    public final boolean isAnchor() {
        return Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE);
    }

    @Override // X.InterfaceC294910BaQ
    public final boolean Cf() {
        C294930BaS value = this.a.getValue();
        if (value == null || !value.LIZ) {
            return false;
        }
        return true;
    }

    public PaidLinkMicViewModel() {
        BehaviorSubject<List<ILinkPlayerInfoBridge>> behaviorSubject;
        Disposable disposableSubscribe;
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        NextLiveData<C294930BaS> nextLiveData = new NextLiveData<>();
        this.a = nextLiveData;
        this.b = nextLiveData;
        NextLiveData<C01GW> nextLiveData2 = new NextLiveData<>();
        this.c = nextLiveData2;
        this.d = nextLiveData2;
        NextLiveData<String> nextLiveData3 = new NextLiveData<>();
        this.e = nextLiveData3;
        this.f = nextLiveData3;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 118));
        this.j = new ArrayList();
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.k = compositeDisposable;
        C0CIP c0cipLIZIZ = C309360Bxj.LIZIZ();
        if (c0cipLIZIZ != null && (interfaceC1702406epLJIIL = c0cipLIZIZ.LJIIL()) != null) {
            interfaceC1702406epLJIIL.LIZ(new ALambdaS890S0100000_6(this, 344));
        }
        C0C8O.e.getClass();
        C0CHZ c0chzLIZIZ = C0C8P.LIZIZ();
        if (c0chzLIZIZ != null && (behaviorSubject = c0chzLIZIZ.LJII) != null && (disposableSubscribe = behaviorSubject.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 345), 167))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, compositeDisposable);
        }
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        C294930BaS c294930BaSLIZ;
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        super.onCleared();
        C0CIP c0cipLIZIZ = C309360Bxj.LIZIZ();
        if (c0cipLIZIZ != null && (interfaceC1702406epLJIIL = c0cipLIZIZ.LJIIL()) != null) {
            interfaceC1702406epLJIIL.LIZ(new ALambdaS890S0100000_6(this, 347));
        }
        NextLiveData<C294930BaS> nextLiveData = this.a;
        C294930BaS value = nextLiveData.getValue();
        if (value != null) {
            c294930BaSLIZ = C294930BaS.LIZ(value, 14);
        } else {
            c294930BaSLIZ = null;
        }
        nextLiveData.setValue(c294930BaSLIZ);
        this.h = false;
        this.i = 0L;
        this.j.clear();
        int i = C294890BaO.LIZ;
        C306940Btp.LIZIZ.LJFF = 0L;
        this.k.clear();
    }

    @Override // X.InterfaceC294910BaQ
    public final List<String> Uo() {
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter;
        Collection collectionLIZ;
        String idString;
        int i = C294890BaO.LIZ;
        List<String> increasePriceUserList = this.j;
        Intrinsics.checkNotNullParameter(increasePriceUserList, "increasePriceUserList");
        List<String> arrayList = new ArrayList<>();
        if (!Lists.isEmpty(increasePriceUserList)) {
            IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
            ArrayList arrayList2 = null;
            if (iInteractService != null && (linkUserInfoCenter = iInteractService.getLinkUserInfoCenter()) != null && (collectionLIZ = linkUserInfoCenter.LIZ()) != null) {
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collectionLIZ, 10));
                Iterator it = collectionLIZ.iterator();
                while (it.hasNext()) {
                    IBaseUser user = ((ILinkPlayerInfoBridge) it.next()).getUser();
                    if (user != null) {
                        idString = user.getIdString();
                    } else {
                        idString = null;
                    }
                    arrayList3.add(idString);
                }
                arrayList2 = arrayList3;
            }
            if (!Lists.isEmpty(arrayList2)) {
                ArrayList arrayList4 = new ArrayList();
                for (Object obj : increasePriceUserList) {
                    if (arrayList2 != null && arrayList2.contains(obj)) {
                        arrayList4.add(obj);
                    }
                }
                arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList4);
            }
        }
        this.j = arrayList;
        return arrayList;
    }

    public final void bl1(INormalPaidLinkmicInfo iNormalPaidLinkmicInfo) {
        boolean z;
        if (iNormalPaidLinkmicInfo.getAddPriceStrategy() != NormalPaidLinkmicAddPriceStrategy.Unkown.ordinal()) {
            z = true;
        } else {
            z = false;
        }
        this.h = z;
        this.i = iNormalPaidLinkmicInfo.getAddPriceValue();
    }

    public final void Yk1(long j) {
        Single<C12M5<IPlayModeInfoResponse>> playModeInfo = ((LinkPaidLinkApi) LiveClient.get().getService(LinkPaidLinkApi.class)).getPlayModeInfo(j, true);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(playModeInfo.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 346), 167), new AConsumerS94S0100000_6((Function1) AFLambdaS357S0000000_5.get$arr$(22), 167)), this.k);
    }

    public final void Zk1(long j) {
        Single<C12M5<UserPaidBenefitInfoResponse>> userPaidBenefitInfo = ((LinkPaidLinkApi) LiveClient.get().getService(LinkPaidLinkApi.class)).getUserPaidBenefitInfo(j);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(userPaidBenefitInfo.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) AFLambdaS357S0000000_5.get$arr$(23), 167), new AConsumerS94S0100000_6((Function1) AFLambdaS357S0000000_5.get$arr$(24), 167)), this.k);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) throws JSONException {
        String toast;
        long addPriceValue;
        String addPriceUserId;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtDR;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtDR2;
        long j;
        long j2;
        C294930BaS c294930BaS;
        boolean z;
        C310440BzT value;
        long j3;
        long j4;
        C310440BzT value2;
        Object toast2 = null;
        if (iMessage instanceof ILinkmicProfitMessage) {
            ILinkmicProfitMessage iLinkmicProfitMessage = (ILinkmicProfitMessage) iMessage;
            int msgType = iLinkmicProfitMessage.getMsgType();
            if (msgType == ILinkmicProfitMessage.LinkmicProfitMessageType.TypeProfit_NormalPaidLinkmicOpen.getValue()) {
                InterfaceC1702406ep<C310440BzT> interfaceC1702406epLJIJ = C309360Bxj.LJFF().LJIJ();
                if (interfaceC1702406epLJIJ != null && (value2 = interfaceC1702406epLJIJ.getValue()) != null) {
                    value2.Zk1(11);
                }
                ILinkmicProfitNormalPaidLinkmicOpenContent normalPaidLinkmicOpenContent = iLinkmicProfitMessage.getNormalPaidLinkmicOpenContent();
                if (normalPaidLinkmicOpenContent != null) {
                    INormalPaidLinkmicInfo normalPaidLinkmicInfo = normalPaidLinkmicOpenContent.getNormalPaidLinkmicInfo();
                    if (normalPaidLinkmicInfo != null) {
                        bl1(normalPaidLinkmicInfo);
                        this.a.setValue(new C294930BaS(true, normalPaidLinkmicInfo.getPaidCount(), normalPaidLinkmicInfo.getLimitedTime(), true));
                    }
                    al1(normalPaidLinkmicOpenContent.getWaitingUserNeedLeave(), normalPaidLinkmicOpenContent.getWaitingUserToast());
                }
                if (!isAnchor()) {
                    ToastUtil.centerToast(R.string.__res_0x7f11a018);
                }
                C306940Btp c306940Btp = C306940Btp.LIZ;
                if (isAnchor()) {
                    C306940Btp.LJII(c306940Btp, null, null, 7);
                    C306950Btq c306950Btq = C306940Btp.LIZIZ;
                    c306950Btq.getClass();
                    c306950Btq.LJ = System.currentTimeMillis();
                } else {
                    C306940Btp.LJ(null);
                }
                if (isAnchor()) {
                    C294930BaS value3 = this.a.getValue();
                    if (value3 != null) {
                        j3 = value3.LIZIZ;
                    } else {
                        j3 = 0;
                    }
                    C294930BaS value4 = this.a.getValue();
                    if (value4 != null) {
                        j4 = value4.LIZJ;
                    } else {
                        j4 = 0;
                    }
                    long j5 = this.i;
                    long messageId = iLinkmicProfitMessage.getMessageId();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("money", j3);
                    jSONObject.put("time", j4);
                    jSONObject.put("premium_price", j5);
                    jSONObject.put("msg_id", messageId);
                    C0CKT.LJIJJLI(C0CKT.LIZ, LinkMonitorData.ReceivedNormalPaidLinkMicOpen, jSONObject, C294960BaV.LIZ, 0, null, false, null, 120);
                }
                ((C307080Bu3) this.g.getValue()).LIZJ();
                return;
            }
            if (msgType == ILinkmicProfitMessage.LinkmicProfitMessageType.TypeProfit_NormalPaidLinkmicClose.getValue()) {
                C294930BaS value5 = this.a.getValue();
                if (value5 != null && value5.LIZ) {
                    C306940Btp c306940Btp2 = C306940Btp.LIZ;
                    if (isAnchor()) {
                        int iLJ = C309430Bxq.LJ();
                        c306940Btp2.getClass();
                        C306940Btp.LIZJ(iLJ, null);
                    } else {
                        int iLJ2 = C309430Bxq.LJ();
                        c306940Btp2.getClass();
                        C306940Btp.LJFF(iLJ2, null);
                    }
                }
                MutableLiveData mutableLiveData = this.a;
                C294930BaS c294930BaS2 = (C294930BaS) mutableLiveData.getValue();
                if (c294930BaS2 != null) {
                    toast2 = C294930BaS.LIZ(c294930BaS2, 6);
                }
                mutableLiveData.setValue(toast2);
                ILinkmicProfitNormalPaidLinkmicCloseContent normalPaidLinkmicCloseContent = iLinkmicProfitMessage.getNormalPaidLinkmicCloseContent();
                if (normalPaidLinkmicCloseContent != null) {
                    al1(normalPaidLinkmicCloseContent.getWaitingUserNeedLeave(), normalPaidLinkmicCloseContent.getWaitingUserToast());
                }
                this.h = false;
                this.i = 0L;
                this.j.clear();
                int i = C294890BaO.LIZ;
                C306940Btp.LIZIZ.LJFF = 0L;
                if (!isAnchor()) {
                    ToastUtil.centerToast(R.string.__res_0x7f11a014);
                    RxBus.LIZJ().LIZ(new C293050BTw());
                }
                InterfaceC1702406ep<C310440BzT> interfaceC1702406epLJIJ2 = C309360Bxj.LJFF().LJIJ();
                if (interfaceC1702406epLJIJ2 != null && (value = interfaceC1702406epLJIJ2.getValue()) != null) {
                    value.cl1(11);
                }
                if (isAnchor()) {
                    long messageId2 = iLinkmicProfitMessage.getMessageId();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("msg_id", messageId2);
                    C0CKT.LJIJJLI(C0CKT.LIZ, LinkMonitorData.ReceivedNormalPaidLinkMicClose, jSONObject2, C294960BaV.LIZ, 0, null, false, null, 120);
                }
                ((C307080Bu3) this.g.getValue()).LIZIZ = false;
                return;
            }
            if (msgType == ILinkmicProfitMessage.LinkmicProfitMessageType.TypeProfit_NormalPaidLinkmicConfigUpdate.getValue()) {
                if (isAnchor()) {
                    C306940Btp c306940Btp3 = C306940Btp.LIZ;
                    int iLJ3 = C309430Bxq.LJ();
                    c306940Btp3.getClass();
                    C306940Btp.LIZJ(iLJ3, null);
                } else {
                    C306940Btp c306940Btp4 = C306940Btp.LIZ;
                    int iLJ4 = C309430Bxq.LJ();
                    c306940Btp4.getClass();
                    C306940Btp.LJFF(iLJ4, null);
                }
                ILinkmicProfitNormalPaidLinkmicConfigUpdateContent normalPaidLinkmicConfigUpdateContent = iLinkmicProfitMessage.getNormalPaidLinkmicConfigUpdateContent();
                if (normalPaidLinkmicConfigUpdateContent != null) {
                    al1(normalPaidLinkmicConfigUpdateContent.getWaitingUserNeedLeave(), normalPaidLinkmicConfigUpdateContent.getWaitingUserToast());
                    INormalPaidLinkmicInfo normalPaidLinkmicInfo2 = normalPaidLinkmicConfigUpdateContent.getNormalPaidLinkmicInfo();
                    if (normalPaidLinkmicInfo2 != null) {
                        bl1(normalPaidLinkmicInfo2);
                        NextLiveData<C294930BaS> nextLiveData = this.a;
                        if (nextLiveData.getValue() != null) {
                            if (normalPaidLinkmicInfo2.getStatus() == 1) {
                                z = true;
                            } else {
                                z = false;
                            }
                            c294930BaS = new C294930BaS(z, normalPaidLinkmicInfo2.getPaidCount(), normalPaidLinkmicInfo2.getLimitedTime(), false);
                        } else {
                            c294930BaS = null;
                        }
                        nextLiveData.setValue(c294930BaS);
                    }
                    if (isAnchor()) {
                        C306940Btp.LJII(C306940Btp.LIZ, null, "change", 3);
                        C306950Btq c306950Btq2 = C306940Btp.LIZIZ;
                        c306950Btq2.getClass();
                        c306950Btq2.LJ = System.currentTimeMillis();
                    } else {
                        C306940Btp.LJ(null);
                    }
                }
                if (!isAnchor()) {
                    return;
                }
                C294930BaS value6 = this.a.getValue();
                if (value6 != null) {
                    j = value6.LIZIZ;
                } else {
                    j = 0;
                }
                C294930BaS value7 = this.a.getValue();
                if (value7 != null) {
                    j2 = value7.LIZJ;
                } else {
                    j2 = 0;
                }
                long j6 = this.i;
                long messageId3 = iLinkmicProfitMessage.getMessageId();
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("money", j);
                jSONObject3.put("time", j2);
                jSONObject3.put("premium_price", j6);
                jSONObject3.put("msg_id", messageId3);
                C0CKT.LJIJJLI(C0CKT.LIZ, LinkMonitorData.ReceivedNormalPaidLinkMicConfigUpdate, jSONObject3, C294960BaV.LIZ, 0, null, false, null, 120);
                return;
            }
            if (msgType != ILinkmicProfitMessage.LinkmicProfitMessageType.TypeProfit_NormalPaidLinkmicAddPrice.getValue()) {
                return;
            }
            ILinkmicProfitNormalPaidLinkmicAddPriceContent normalPaidLinkmicAddPriceContent = iLinkmicProfitMessage.getNormalPaidLinkmicAddPriceContent();
            String str = "";
            if (normalPaidLinkmicAddPriceContent != null) {
                if (isAnchor()) {
                    if (C0C7H.LJIIJ().LJIIL()) {
                        C297730Bey.h.getClass();
                        C297730Bey c297730BeyLIZ = C0BZ6.LIZ();
                        if (c297730BeyLIZ != null && (interfaceC1162204ZtDR2 = c297730BeyLIZ.dR()) != null) {
                            interfaceC1162204ZtDR2.setValue(Boolean.TRUE);
                        }
                    }
                } else if (C0C7H.LJIIJ().LJIILJJIL()) {
                    C297730Bey.h.getClass();
                    C297730Bey c297730BeyLIZ2 = C0BZ6.LIZ();
                    if (c297730BeyLIZ2 != null && (interfaceC1162204ZtDR = c297730BeyLIZ2.dR()) != null) {
                        interfaceC1162204ZtDR.setValue(Boolean.TRUE);
                    }
                }
                if (!this.j.contains(ILinkmicProfitNormalPaidLinkmicAddPriceContentKt.getAddPriceUserId(normalPaidLinkmicAddPriceContent))) {
                    List<String> list = this.j;
                    String addPriceUserId2 = ILinkmicProfitNormalPaidLinkmicAddPriceContentKt.getAddPriceUserId(normalPaidLinkmicAddPriceContent);
                    if (addPriceUserId2 == null) {
                        addPriceUserId2 = "";
                    }
                    list.add(addPriceUserId2);
                    NextLiveData<C01GW> nextLiveData2 = this.c;
                    String addPriceUserId3 = ILinkmicProfitNormalPaidLinkmicAddPriceContentKt.getAddPriceUserId(normalPaidLinkmicAddPriceContent);
                    if (addPriceUserId3 == null) {
                        addPriceUserId3 = "";
                    }
                    nextLiveData2.setValue(new C01GW(addPriceUserId3, normalPaidLinkmicAddPriceContent.getAddPriceValue()));
                }
            }
            if (!isAnchor()) {
                return;
            }
            ILinkmicProfitNormalPaidLinkmicAddPriceContent normalPaidLinkmicAddPriceContent2 = iLinkmicProfitMessage.getNormalPaidLinkmicAddPriceContent();
            if (normalPaidLinkmicAddPriceContent2 != null && (addPriceUserId = ILinkmicProfitNormalPaidLinkmicAddPriceContentKt.getAddPriceUserId(normalPaidLinkmicAddPriceContent2)) != null) {
                str = addPriceUserId;
            }
            ILinkmicProfitNormalPaidLinkmicAddPriceContent normalPaidLinkmicAddPriceContent3 = iLinkmicProfitMessage.getNormalPaidLinkmicAddPriceContent();
            if (normalPaidLinkmicAddPriceContent3 != null) {
                addPriceValue = normalPaidLinkmicAddPriceContent3.getAddPriceValue();
            } else {
                addPriceValue = 0;
            }
            long messageId4 = iLinkmicProfitMessage.getMessageId();
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("add_price_user_id", str);
            jSONObject4.put("add_price", addPriceValue);
            jSONObject4.put("msg_id", messageId4);
            C0CKT.LJIJJLI(C0CKT.LIZ, LinkMonitorData.ReceivedNormalPaidLinkMicAddPrice, jSONObject4, C294960BaV.LIZ, 0, null, false, null, 120);
            return;
        }
        if (!(iMessage instanceof ILinkMicGuideMessageBridge)) {
            return;
        }
        ILinkMicGuideMessageBridge iLinkMicGuideMessageBridge = (ILinkMicGuideMessageBridge) iMessage;
        if (iLinkMicGuideMessageBridge.getGuidelineType() != 10 || !isAnchor()) {
            return;
        }
        INormalPaidLinkmicMigrateToPlayContent normalPaidLinkmicMigrateToPlayContent = iLinkMicGuideMessageBridge.getNormalPaidLinkmicMigrateToPlayContent();
        if (normalPaidLinkmicMigrateToPlayContent != null) {
            toast = normalPaidLinkmicMigrateToPlayContent.getToast();
        } else {
            toast = null;
        }
        if (TextUtils.isEmpty(toast)) {
            return;
        }
        MutableLiveData mutableLiveData2 = this.e;
        if (normalPaidLinkmicMigrateToPlayContent != null) {
            toast2 = normalPaidLinkmicMigrateToPlayContent.getToast();
        }
        mutableLiveData2.setValue(toast2);
    }

    public final void al1(Boolean bool, String str) {
        GuestLinkManager guestLinkManagerGh;
        if (!isAnchor()) {
            if (C309430Bxq.LJJIJIL()) {
                if (Intrinsics.areEqual(bool, Boolean.TRUE) && C0C7H.LJIIJ().LJIILJJIL()) {
                    InterfaceC309940Byf.o2.getClass();
                    InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
                    if (interfaceC309940ByfLIZ != null) {
                        interfaceC309940ByfLIZ.cancelApply(null, false, "paid_change");
                    }
                    if (str != null && str.length() != 0) {
                        ToastUtil.centerToast(str);
                    }
                }
                InterfaceC309940Byf.o2.getClass();
                InterfaceC309940Byf interfaceC309940ByfLIZ2 = C312800C7v.LIZ();
                if (interfaceC309940ByfLIZ2 != null) {
                    interfaceC309940ByfLIZ2.LLLIZZ();
                    return;
                }
                return;
            }
            if (C309430Bxq.LJ() == 4) {
                if (Intrinsics.areEqual(bool, Boolean.TRUE) && C0C7H.LJIIJ().LJIILJJIL()) {
                    InterfaceC307050Bu0.T3.getClass();
                    InterfaceC307050Bu0 interfaceC307050Bu0LIZ = C307650Buy.LIZ();
                    if (interfaceC307050Bu0LIZ != null && (guestLinkManagerGh = interfaceC307050Bu0LIZ.Gh()) != null) {
                        guestLinkManagerGh.LIZIZ(null, true, "paid_change");
                    }
                    if (str != null && str.length() != 0) {
                        ToastUtil.centerToast(str);
                    }
                }
                InterfaceC307050Bu0.T3.getClass();
                InterfaceC307050Bu0 interfaceC307050Bu0LIZ2 = C307650Buy.LIZ();
                if (interfaceC307050Bu0LIZ2 == null) {
                    return;
                }
                interfaceC307050Bu0LIZ2.LLLIZZ();
                return;
            }
            if (!C309430Bxq.LJIILL() || !Intrinsics.areEqual(bool, Boolean.TRUE) || !C0C7H.LJIIJ().LJIILJJIL()) {
                return;
            }
            IVoiceChatGuestService.Companion.getClass();
            IVoiceChatGuestService iVoiceChatGuestServiceLIZ = C313820CBt.LIZ();
            if (iVoiceChatGuestServiceLIZ != null) {
                iVoiceChatGuestServiceLIZ.cancelApply(null, true, null);
            }
            IVoiceChatGuestService iVoiceChatGuestServiceLIZ2 = C313820CBt.LIZ();
            if (iVoiceChatGuestServiceLIZ2 != null) {
                iVoiceChatGuestServiceLIZ2.hideFastMatchDialog();
            }
            if (str == null || str.length() == 0) {
                return;
            }
            ToastUtil.centerToast(str);
        }
    }
}
