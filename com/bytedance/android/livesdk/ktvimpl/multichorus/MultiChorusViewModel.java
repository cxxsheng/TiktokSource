package com.bytedance.android.livesdk.ktvimpl.multichorus;

import X.C0A68;
import X.C0C7H;
import X.C0PWP;
import X.C0PZI;
import X.C12M5;
import X.C1579260r5d;
import X.C1637570sbg;
import X.C269570Aae;
import X.C269580Aaf;
import X.C269650Aam;
import X.C269660Aan;
import X.C269830Ab4;
import X.C270470Ac6;
import X.C270480Ac7;
import X.C270500Ac9;
import X.C270520AcB;
import X.C270530AcC;
import X.C270760AcZ;
import X.C309360Bxj;
import X.C649690PTo;
import X.C668970Q5s;
import X.C945080aal;
import X.HandlerC269550Aac;
import X.InterfaceC1162204Zt;
import X.InterfaceC1591810rPs;
import X.InterfaceC1698806eF;
import X.InterfaceC1702406ep;
import X.InterfaceC270590AcI;
import X.InterfaceC649360PSh;
import Y.AConsumerS93S0100000_5;
import android.content.Context;
import android.os.Looper;
import android.os.Message;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.ktv.common.model.api.MultiChorusInfo;
import com.bytedance.android.live.ktv.common.model.api.MultiChorusInfoKt;
import com.bytedance.android.live.ktv.common.model.api.MultiChorusUserBase;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkApplyType;
import com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor;
import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.LinkCheckResult;
import com.bytedance.android.live.liveinteract.plantform.permission.model.OperateType;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.interactivity.service.wrds.WRDSSettingItem;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.multichorus.MultiChorusViewModel;
import com.bytedance.android.livesdk.ktvimpl.multichorus.MultiChorusViewModel$joinMultiChorus$1$1$1;
import com.bytedance.android.livesdk.ktvimpl.multichorus.MultiChorusViewModel$joinMultiChorus$1$1$1$onSuccess$1;
import com.bytedance.android.livesdk.ktvimpl.multichorus.api.MultiChorusApi;
import com.bytedance.android.livesdk.ktvimpl.multichorus.model.MultiChorusCommonContent;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.ugc.live.sdk.message.wrsc.WRDSManager;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.ALambdaS228S0300000_5;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes51.dex */
public final class MultiChorusViewModel extends ViewModel implements Observer<KVData> {
    public final Context a;
    public final DataCenter b;
    public final CompositeDisposable c;
    public final HandlerC269550Aac d;
    public final long e;
    public final List<Disposable> f;
    public final InterfaceC1698806eF<Integer> g;
    public final C270520AcB h;
    public final C270480Ac7 i;
    public final C270470Ac6 j;
    public final C270530AcC k;
    public final C270500Ac9 l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC649360PSh f6773m;
    public final C269650Aam n;
    public MultiChorusCommonContent o;
    public Pair<String, Long> p;
    public final MutableLiveData<MultiChorusInfo> q;
    public final MutableLiveData<List<C269570Aae>> r;
    public final MutableLiveData<C269580Aaf> s;

    /* renamed from: t, reason: collision with root package name */
    public final MutableLiveData<Integer> f6774t;
    public final NextLiveData<C269660Aan> u;
    public boolean v;
    public int w;

    public final void Yk1() {
        this.o = null;
        this.q.setValue(null);
        this.s.setValue(new C269580Aaf(0));
        this.r.setValue(new ArrayList());
        this.u.setValue(null);
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.c.dispose();
        QmiHandler.removeMessages2(this.d, 1);
        InterfaceC649360PSh interfaceC649360PSh = this.f6773m;
        if (interfaceC649360PSh != null) {
            interfaceC649360PSh.M61(this.n);
        }
        this.b.removeObserver(this);
        C0C7H.LJIIJ().LJIIIZ(this.g);
        ((ArrayList) this.f).clear();
    }

    public final InterfaceC270590AcI Zk1() {
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getCurrentKtvStrategy, currentScene=");
        sb.append(currentScene);
        sb.append(' ');
        C0A68.LIZ("MultiChorusViewModel", StringBuilderCache.release(sb));
        if (currentScene != 4) {
            if (currentScene != 5) {
                if (currentScene != 8 && currentScene != 12) {
                    if (currentScene != 16) {
                        ArrayList<Integer> arrayList = C269830Ab4.LIZ;
                        if (C269830Ab4.LIZLLL(this.b)) {
                            return this.l;
                        }
                        return this.i;
                    }
                    InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
                    if (interfaceC1591810rPsLJIIJ != null && (room = interfaceC1591810rPsLJIIJ.getRoom()) != null && (value = room.getValue()) != null && value.isLiveTypeAudio()) {
                        return this.j;
                    }
                    return this.k;
                }
                return this.k;
            }
            return this.j;
        }
        return this.h;
    }

    public final int al1() {
        List<String> viceSingerList;
        List<String> listLIZ;
        List<String> viceSingerList2;
        if (this.o == null) {
            return 0;
        }
        if (!((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).isAudienceLinkEngineOn() && !C270760AcZ.LJIIIIZZ()) {
            return 5;
        }
        String first = this.p.getFirst();
        long jLongValue = this.p.getSecond().longValue();
        MultiChorusCommonContent multiChorusCommonContent = this.o;
        Intrinsics.checkNotNull(multiChorusCommonContent);
        if (!bl1(first, jLongValue, multiChorusCommonContent)) {
            return 4;
        }
        String leadUserIdString = null;
        if (!((Boolean) KtvSettingHelper.LLIIZ.getValue()).booleanValue()) {
            MultiChorusCommonContent multiChorusCommonContent2 = this.o;
            Intrinsics.checkNotNull(multiChorusCommonContent2);
            MultiChorusInfo multiChorusInfo = multiChorusCommonContent2.getMultiChorusInfo();
            if (multiChorusInfo == null || (viceSingerList2 = MultiChorusInfoKt.getViceSingerList(multiChorusInfo)) == null || viceSingerList2.isEmpty()) {
                return 4;
            }
        }
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        currentUserIdStr.toString();
        MultiChorusCommonContent multiChorusCommonContent3 = this.o;
        Intrinsics.checkNotNull(multiChorusCommonContent3);
        MultiChorusInfo multiChorusInfo2 = multiChorusCommonContent3.getMultiChorusInfo();
        if (multiChorusInfo2 != null) {
            leadUserIdString = multiChorusInfo2.getLeadUserIdString();
        }
        if (Intrinsics.areEqual(currentUserIdStr, leadUserIdString)) {
            return 1;
        }
        if (multiChorusInfo2 != null && (listLIZ = multiChorusInfo2.LIZ()) != null && listLIZ.contains(currentUserIdStr)) {
            return 2;
        }
        MultiChorusCommonContent multiChorusCommonContent4 = this.o;
        Intrinsics.checkNotNull(multiChorusCommonContent4);
        MultiChorusInfo multiChorusInfo3 = multiChorusCommonContent4.getMultiChorusInfo();
        if (multiChorusInfo3 == null || (viceSingerList = MultiChorusInfoKt.getViceSingerList(multiChorusInfo3)) == null || viceSingerList.isEmpty()) {
            return 4;
        }
        return 3;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        KVData kVData = (KVData) obj;
        if (kVData != null && (key = kVData.getKey()) != null && key.hashCode() == -1093702240 && key.equals("data_online_changed_list")) {
            C0A68.LIZ("MultiChorusViewModel", "DATA_ONLINE_CHANGED_LIST");
            QmiHandler.removeMessages2(this.d, 1);
            sendEmptyMessageDelayed(1, 500L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.0AcB] */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0Ac6] */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.0AcC] */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.0Ac9] */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.0Aam, X.0PTo] */
    public MultiChorusViewModel(Context context, DataCenter dataCenter) {
        InterfaceC1702406ep<WRDSManager> interfaceC1702406epGa;
        WRDSManager value;
        C0PZI c0pzi;
        WRDSSettingItem wRDSSettingItem;
        Observable<T> observable;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.a = context;
        this.b = dataCenter;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.c = compositeDisposable;
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0Aac
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message msg) {
                Long lValueOf;
                String leadUserIdString;
                MultiChorusInfo multiChorusInfo;
                MultiChorusInfo multiChorusInfo2;
                MultiChorusInfo multiChorusInfo3;
                IImageModel avatar;
                MultiChorusUserBase multiChorusUserBase;
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
                int i = msg.what;
                if (i == 1) {
                    MultiChorusViewModel multiChorusViewModel = this.r;
                    multiChorusViewModel.getClass();
                    C0A68.LIZ("MultiChorusViewModel", "updateMultiChorusInfo");
                    C298690BgW.f.getClass();
                    if (!C271160AdD.LIZLLL()) {
                        C0A68.LIZ("MultiChorusViewModel", "updateMultiChorusInfo but not in multi chorus");
                        return;
                    }
                    if (multiChorusViewModel.o == null) {
                        C0A68.LIZ("MultiChorusViewModel", "updateMultiChorusInfo lastMultiChorusContent is null");
                        return;
                    }
                    String first = multiChorusViewModel.p.getFirst();
                    long jLongValue = multiChorusViewModel.p.getSecond().longValue();
                    MultiChorusCommonContent multiChorusCommonContent = multiChorusViewModel.o;
                    Intrinsics.checkNotNull(multiChorusCommonContent);
                    boolean zBl1 = MultiChorusViewModel.bl1(first, jLongValue, multiChorusCommonContent);
                    ArrayList arrayList = null;
                    if (zBl1) {
                        MultiChorusCommonContent multiChorusCommonContent2 = multiChorusViewModel.o;
                        if (multiChorusCommonContent2 == null || (multiChorusInfo3 = multiChorusCommonContent2.getMultiChorusInfo()) == null) {
                            return;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("updateMultiChorusInfo LeadUserId : ");
                        sb.append(multiChorusInfo3.getLeadUserIdString());
                        sb.append(" ChorusSinger list : ");
                        sb.append(multiChorusInfo3.LIZ());
                        C0A68.LIZ("MultiChorusViewModel", StringBuilderCache.release(sb));
                        multiChorusViewModel.q.setValue(multiChorusInfo3);
                        MutableLiveData<C269580Aaf> mutableLiveData = multiChorusViewModel.s;
                        C269580Aaf c269580Aaf = new C269580Aaf(0);
                        List<String> listLIZ = multiChorusInfo3.LIZ();
                        if (listLIZ != null) {
                            Iterator<String> it = listLIZ.iterator();
                            while (it.hasNext()) {
                                c269580Aaf.LIZ.add(it.next());
                            }
                        }
                        String value2 = multiChorusInfo3.getLeadUserIdString();
                        Intrinsics.checkNotNullParameter(value2, "value");
                        c269580Aaf.LIZIZ = Long.valueOf(KtExtFunsKt.parseLong(value2));
                        c269580Aaf.LJ = value2;
                        c269580Aaf.LIZLLL = multiChorusInfo3.getChorusId();
                        c269580Aaf.LIZJ = Long.valueOf(multiChorusInfo3.getSongId());
                        multiChorusInfo3.getSongType();
                        mutableLiveData.setValue(c269580Aaf);
                        MutableLiveData<List<C269570Aae>> mutableLiveData2 = multiChorusViewModel.r;
                        List<String> listLIZ2 = multiChorusInfo3.LIZ();
                        if (listLIZ2 != null) {
                            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ2, 10));
                            for (String str : listLIZ2) {
                                Map<String, MultiChorusUserBase> userBaseMapString = multiChorusInfo3.getUserBaseMapString();
                                if (userBaseMapString != null && (multiChorusUserBase = userBaseMapString.get(str)) != null) {
                                    avatar = multiChorusUserBase.getAvatar();
                                } else {
                                    avatar = null;
                                }
                                arrayList2.add(new C269570Aae(avatar, str));
                            }
                            arrayList = arrayList2;
                        }
                        mutableLiveData2.setValue(arrayList);
                        int iAl1 = multiChorusViewModel.al1();
                        Integer value3 = multiChorusViewModel.f6774t.getValue();
                        if (value3 != null && iAl1 == value3.intValue()) {
                            return;
                        }
                        multiChorusViewModel.f6774t.setValue(Integer.valueOf(iAl1));
                        return;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("clear multi chorus info ;; songId ==  ");
                    sb2.append(multiChorusViewModel.p.getSecond().longValue());
                    sb2.append(" ;;  multi_chorus_songId == ");
                    MultiChorusCommonContent multiChorusCommonContent3 = multiChorusViewModel.o;
                    if (multiChorusCommonContent3 != null && (multiChorusInfo2 = multiChorusCommonContent3.getMultiChorusInfo()) != null) {
                        lValueOf = Long.valueOf(multiChorusInfo2.getSongId());
                    } else {
                        lValueOf = null;
                    }
                    sb2.append(lValueOf);
                    sb2.append(" ;;  singerId ==  ");
                    sb2.append(multiChorusViewModel.p.getFirst());
                    sb2.append(" ;; multi_chorus_leadUserId == ");
                    MultiChorusCommonContent multiChorusCommonContent4 = multiChorusViewModel.o;
                    if (multiChorusCommonContent4 != null && (multiChorusInfo = multiChorusCommonContent4.getMultiChorusInfo()) != null) {
                        leadUserIdString = multiChorusInfo.getLeadUserIdString();
                    } else {
                        leadUserIdString = null;
                    }
                    sb2.append(leadUserIdString);
                    C0A68.LIZ("MultiChorusViewModel", StringBuilderCache.release(sb2));
                    multiChorusViewModel.q.setValue(null);
                    multiChorusViewModel.s.setValue(new C269580Aaf(0));
                    multiChorusViewModel.r.setValue(new ArrayList());
                    int iAl12 = multiChorusViewModel.al1();
                    Integer value4 = multiChorusViewModel.f6774t.getValue();
                    if (value4 != null && iAl12 == value4.intValue()) {
                        return;
                    }
                    multiChorusViewModel.f6774t.setValue(Integer.valueOf(iAl12));
                    return;
                }
                if (i != 2) {
                    return;
                }
                ToastUtil.centerToast(R.string.__res_0x7f119e62);
            }
        };
        QmiHandler.setName2(transmitHandler, "MultiChorusViewModel_<init>_handler");
        this.d = (HandlerC269550Aac) transmitHandler;
        this.e = ((Number) C668970Q5s.LJLJJLL.getValue(null, C668970Q5s.LIZ[83])).longValue();
        this.f = new ArrayList();
        this.g = new InterfaceC1698806eF() { // from class: X.0Aai
            @Override // X.InterfaceC1698806eF
            public final void onChanged(Object obj) {
                Integer num = (Integer) obj;
                if (num != null) {
                    if (num.intValue() == 1 || num.intValue() == 2) {
                        Iterator it = ((ArrayList) this.a.f).iterator();
                        while (it.hasNext()) {
                            ((Disposable) it.next()).dispose();
                        }
                    }
                }
            }
        };
        this.h = new InterfaceC270590AcI() { // from class: X.0AcB
            @Override // X.InterfaceC270590AcI
            public final void LIZIZ(C270100AbV c270100AbV) {
                if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getInteractAudienceService() != null) {
                    InterfaceC307050Bu0.T3.getClass();
                    InterfaceC307050Bu0 interfaceC307050Bu0LIZ = C307650Buy.LIZ();
                    if (interfaceC307050Bu0LIZ != null) {
                        interfaceC307050Bu0LIZ.T4(null, false, false);
                    }
                }
            }

            @Override // X.InterfaceC270590AcI
            public final void LIZ(IBaseUser user, C270070AbS consumer) {
                Intrinsics.checkNotNullParameter(user, "user");
                Intrinsics.checkNotNullParameter(consumer, "consumer");
                ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).permit(user, "user_chorus_accept_button");
            }

            @Override // X.InterfaceC270590AcI
            public final void LIZJ(MusicPanel music, MultiChorusViewModel$joinMultiChorus$1$1$1$onSuccess$1 applyCallback) {
                Intrinsics.checkNotNullParameter(music, "music");
                Intrinsics.checkNotNullParameter(applyCallback, "applyCallback");
                if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getInteractAudienceService() != null) {
                    LinkApplyType linkApplyType = LinkApplyType.KTV_MULTI_CHORUS;
                    InterfaceC307050Bu0.T3.getClass();
                    InterfaceC307050Bu0 interfaceC307050Bu0LIZ = C307650Buy.LIZ();
                    if (interfaceC307050Bu0LIZ != null) {
                        interfaceC307050Bu0LIZ.LLLLZI(2, 114, "ktv_apply", linkApplyType);
                    }
                }
            }

            @Override // X.InterfaceC270590AcI
            public final void LIZLLL(Context context2, IRoom room, MultiChorusViewModel$joinMultiChorus$1$1$1 listener) {
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(room, "room");
                Intrinsics.checkNotNullParameter(listener, "listener");
                if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getInteractAudienceService() != null) {
                    InterfaceC307050Bu0.T3.getClass();
                    InterfaceC307050Bu0 interfaceC307050Bu0LIZ = C307650Buy.LIZ();
                    if (interfaceC307050Bu0LIZ != null) {
                        interfaceC307050Bu0LIZ.LL(context2, room, 2, listener);
                    }
                }
            }
        };
        this.i = new C270480Ac7(context, dataCenter);
        this.j = new InterfaceC270590AcI() { // from class: X.0Ac6
            @Override // X.InterfaceC270590AcI
            public final void LIZIZ(C270100AbV c270100AbV) {
                ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getAudioTalkService().V(c270100AbV);
            }

            @Override // X.InterfaceC270590AcI
            public final void LIZ(IBaseUser user, C270070AbS consumer) {
                Intrinsics.checkNotNullParameter(user, "user");
                Intrinsics.checkNotNullParameter(consumer, "consumer");
                ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).permit(user, "user_chorus_accept_button");
            }

            @Override // X.InterfaceC270590AcI
            public final void LIZJ(MusicPanel music, MultiChorusViewModel$joinMultiChorus$1$1$1$onSuccess$1 applyCallback) {
                Intrinsics.checkNotNullParameter(music, "music");
                Intrinsics.checkNotNullParameter(applyCallback, "applyCallback");
                ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getAudioTalkService().ktvApply(music.getMusic(), "推荐", LinkApplyType.KTV_MULTI_CHORUS, 102, applyCallback);
            }

            @Override // X.InterfaceC270590AcI
            public final void LIZLLL(Context context2, IRoom room, MultiChorusViewModel$joinMultiChorus$1$1$1 listener) {
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(room, "room");
                Intrinsics.checkNotNullParameter(listener, "listener");
                ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getAudioTalkService().Q(context2, room, listener);
            }
        };
        this.k = new InterfaceC270590AcI() { // from class: X.0AcC
            @Override // X.InterfaceC270590AcI
            public final void LIZIZ(C270100AbV c270100AbV) {
                ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getVideoTalkService().LJIJJLI(c270100AbV);
            }

            @Override // X.InterfaceC270590AcI
            public final void LIZ(IBaseUser user, C270070AbS consumer) {
                Intrinsics.checkNotNullParameter(user, "user");
                Intrinsics.checkNotNullParameter(consumer, "consumer");
                ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).permit(user, "user_chorus_accept_button");
            }

            @Override // X.InterfaceC270590AcI
            public final void LIZJ(MusicPanel music, MultiChorusViewModel$joinMultiChorus$1$1$1$onSuccess$1 applyCallback) {
                Intrinsics.checkNotNullParameter(music, "music");
                Intrinsics.checkNotNullParameter(applyCallback, "applyCallback");
                ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getVideoTalkService().LJJII("推荐", 114, LinkApplyType.KTV_MULTI_CHORUS, applyCallback);
            }

            @Override // X.InterfaceC270590AcI
            public final void LIZLLL(Context context2, IRoom room, MultiChorusViewModel$joinMultiChorus$1$1$1 listener) {
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(room, "room");
                Intrinsics.checkNotNullParameter(listener, "listener");
                ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getVideoTalkService().LJJIIZI(context2, room, listener);
            }
        };
        this.l = new InterfaceC270590AcI() { // from class: X.0Ac9
            @Override // X.InterfaceC270590AcI
            public final void LIZIZ(C270100AbV c270100AbV) {
                ((IPkAudienceLinkOutService) ServiceManager.LJIIJ(IPkAudienceLinkOutService.class)).cancelApply();
            }

            @Override // X.InterfaceC270590AcI
            public final void LIZ(IBaseUser user, C270070AbS consumer) {
                Intrinsics.checkNotNullParameter(user, "user");
                Intrinsics.checkNotNullParameter(consumer, "consumer");
                IPkAudienceLinkOutService iPkAudienceLinkOutService = (IPkAudienceLinkOutService) ServiceManager.LJIIJ(IPkAudienceLinkOutService.class);
                LinkPlayerInfo linkPlayerInfo = new LinkPlayerInfo();
                linkPlayerInfo.mUser = user;
                iPkAudienceLinkOutService.permit(linkPlayerInfo);
            }

            @Override // X.InterfaceC270590AcI
            public final void LIZJ(MusicPanel music, MultiChorusViewModel$joinMultiChorus$1$1$1$onSuccess$1 applyCallback) {
                Intrinsics.checkNotNullParameter(music, "music");
                Intrinsics.checkNotNullParameter(applyCallback, "applyCallback");
                ((IPkAudienceLinkOutService) ServiceManager.LJIIJ(IPkAudienceLinkOutService.class)).apply(2, 114, "", LinkApplyType.KTV_MULTI_CHORUS.getValue());
            }

            @Override // X.InterfaceC270590AcI
            public final void LIZLLL(Context context2, IRoom room, final MultiChorusViewModel$joinMultiChorus$1$1$1 listener) {
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(room, "room");
                Intrinsics.checkNotNullParameter(listener, "listener");
                OperateType operateType = OperateType.PRE_APPLY;
                ArrayList arrayList = new ArrayList();
                arrayList.add(C0CP9.LIZ(operateType, 2));
                arrayList.add(new C1GK9(context2, operateType, 2));
                arrayList.add(new C1I66(context2, operateType, 2));
                arrayList.add(new C1GKM(context2));
                arrayList.add(new C1GK3(context2, operateType, 2));
                arrayList.add(new C1I65(context2, operateType, 2));
                arrayList.add(new C0CP7(context2, operateType));
                C0CJY.LIZ(arrayList).LIZIZ(new InterfaceC315710CJa<LinkCheckResult>() { // from class: X.0AcF
                    @Override // X.InterfaceC315710CJa
                    public final void LIZ(BaseCheckException exception) throws JSONException {
                        Intrinsics.checkNotNullParameter(exception, "exception");
                        C0A68.LIZ("PKMultiChorusStrategy", "checkPermission, failed");
                        listener.onFailed(exception);
                        InteractLinkFullLinkMonitor.LJ(OperateType.PRE_APPLY.ordinal(), 2, exception);
                    }

                    @Override // X.InterfaceC315710CJa
                    public final void onResult(LinkCheckResult linkCheckResult) throws JSONException {
                        C0A68.LIZ("PKMultiChorusStrategy", "checkPermission, success");
                        listener.onSuccess();
                        InteractLinkFullLinkMonitor.LJFF(OperateType.PRE_APPLY.ordinal(), 2);
                    }
                });
            }
        };
        ?? r5 = new C649690PTo() { // from class: X.0Aam
            @Override // X.C649690PTo, X.InterfaceC650100PVd
            public final boolean LIZJ() {
                C298690BgW.f.getClass();
                return C271160AdD.LIZLLL();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C649690PTo, X.InterfaceC650100PVd
            public final void LIZ(C909610ZfY<? extends C0PVZ, ? extends AbstractC650090PVc, ? extends AbstractC650250PVs> transition) {
                Intrinsics.checkNotNullParameter(transition, "transition");
                C0PVZ c0pvz = (C0PVZ) transition.LIZJ;
                String str = "";
                long jLJIILIIL = 0;
                if (!(c0pvz instanceof C0PWE) && !(c0pvz instanceof C0PWA) && !(c0pvz instanceof C0PWB)) {
                    if (transition.LIZ instanceof C650160PVj) {
                        return;
                    }
                    this.LIZ.p = new Pair<>("", 0L);
                    QmiHandler.removeMessages2(this.LIZ.d, 1);
                    sendEmptyMessageDelayed(1, 500L);
                    return;
                }
                MusicPanel musicPanelLIZIZ = c0pvz.LIZIZ();
                if (musicPanelLIZIZ != null) {
                    KtvMusic music = musicPanelLIZIZ.getMusic();
                    if (music != null) {
                        jLJIILIIL = music.LJIILIIL();
                    }
                    String topUserIdString = musicPanelLIZIZ.getTopUserIdString();
                    if (topUserIdString != null) {
                        str = topUserIdString;
                    }
                }
                if (Intrinsics.areEqual(this.LIZ.p.getFirst(), str) && this.LIZ.p.getSecond().longValue() == jLJIILIIL) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(" onKtvStateChange ");
                    sb.append(((C0PVZ) transition.LIZJ).LIZ);
                    sb.append(" but songInfo same ");
                    C0A68.LIZ("MultiChorusViewModel", StringBuilderCache.release(sb));
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(" onKtvStateChange ");
                sb2.append(((C0PVZ) transition.LIZJ).LIZ);
                sb2.append(" songId : ");
                sb2.append(jLJIILIIL);
                sb2.append(" singerId : ");
                sb2.append(str);
                C0A68.LIZ("MultiChorusViewModel", StringBuilderCache.release(sb2));
                this.LIZ.p = new Pair<>(str, Long.valueOf(jLJIILIIL));
                QmiHandler.removeMessages2(this.LIZ.d, 1);
                sendEmptyMessageDelayed(1, 500L);
            }
        };
        this.n = r5;
        this.p = new Pair<>("", 0L);
        this.q = new MutableLiveData<>();
        this.r = new MutableLiveData<>(new ArrayList());
        this.s = new MutableLiveData<>(new C269580Aaf(0));
        this.f6774t = new MutableLiveData<>(0);
        this.u = new NextLiveData<>();
        if (C309360Bxj.LJIIJ() != null && (interfaceC1702406epGa = C309360Bxj.LJIIJ().Ga()) != null && (value = interfaceC1702406epGa.getValue()) != null && (c0pzi = (C0PZI) C1579260r5d.LIZ(value, AFLambdaS301S0000000_5.get$arr$(1155))) != null && (wRDSSettingItem = (WRDSSettingItem) c0pzi.c.LIZ(c0pzi, C0PZI.d[0])) != null && (observable = wRDSSettingItem.LJ) != 0 && (disposableSubscribe = observable.subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS889S0100000_5(this, 196), 44))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, compositeDisposable);
        }
        KtvContext.L1.getClass();
        this.f6773m = C0PWP.LJI().ol1().getValue();
        RxUtilKt.LIZIZ(C0PWP.LJI().ol1().onValueChanged().subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS889S0100000_5(this, 197), 44)), compositeDisposable);
        InterfaceC649360PSh interfaceC649360PSh = this.f6773m;
        if (interfaceC649360PSh != 0) {
            interfaceC649360PSh.oZ0(CollectionsKt__CollectionsKt.arrayListOf("state"), r5, false);
        }
        dataCenter.observe("data_online_changed_list", this);
        C0C7H.LJIIJ().LJI(this.g);
    }

    public static boolean bl1(String str, long j, MultiChorusCommonContent multiChorusCommonContent) {
        String leadUserIdString;
        MultiChorusInfo multiChorusInfo = multiChorusCommonContent.getMultiChorusInfo();
        if (multiChorusInfo != null && multiChorusInfo.getSongId() == j) {
            MultiChorusInfo multiChorusInfo2 = multiChorusCommonContent.getMultiChorusInfo();
            if (multiChorusInfo2 != null) {
                leadUserIdString = multiChorusInfo2.getLeadUserIdString();
            } else {
                leadUserIdString = null;
            }
            if (Intrinsics.areEqual(leadUserIdString, str)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void cl1(MusicPanel music, Function1<? super C12M5<Object>, Unit> successCallback, Function1<? super Throwable, Unit> failCallback) {
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        Intrinsics.checkNotNullParameter(music, "music");
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        Intrinsics.checkNotNullParameter(failCallback, "failCallback");
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
        if (interfaceC1591810rPsLJIIJ != null && (room = interfaceC1591810rPsLJIIJ.getRoom()) != null && (value = room.getValue()) != null) {
            long roomId = value.getRoomId();
            C0A68.LIZ("MultiChorusViewModel", "leaveMultiChorus -----------");
            MultiChorusApi multiChorusApi = (MultiChorusApi) LiveClient.get().getService(MultiChorusApi.class);
            long jLJIILIIL = music.getMusic().LJIILIIL();
            long j = KtExtFunsKt.parseLong(music.getTopUserIdString());
            String topUserIdString = music.getTopUserIdString();
            if (topUserIdString == null) {
                topUserIdString = "";
            }
            Observable<C12M5<Object>> observableLeaveMultiChorus = multiChorusApi.leaveMultiChorus(roomId, jLJIILIIL, j, topUserIdString, music.getMusic().LJJIIJZLJL());
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            RxUtilKt.LIZIZ(observableLeaveMultiChorus.compose(new C945080aal()).subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS228S0300000_5(this, (MultiChorusViewModel) successCallback, (Function1<? super C12M5<Object>, Unit>) music, (MusicPanel) 4), 44), new AConsumerS93S0100000_5((Function1) new ALambdaS889S0100000_5(failCallback, (Function1<? super IBaseUser, Unit>) 199), 44)), this.c);
        }
    }
}
