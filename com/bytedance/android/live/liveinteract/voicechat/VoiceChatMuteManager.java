package com.bytedance.android.live.liveinteract.voicechat;

import X.C0C58;
import X.C0CB2;
import X.C0CB7;
import X.C0CDT;
import X.C0CKM;
import X.C0Q6W;
import X.C12M5;
import X.C309430Bxq;
import X.C310010Bym;
import X.InterfaceC304590Bq2;
import X.InterfaceC313970CCi;
import Y.AConsumerS94S0100000_6;
import Y.AFunctionS440S0100000_6;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2;
import com.bytedance.android.live.liveinteract.plantform.linksecurity.LinkSecurityManager;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.MuteFallbackConfig;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge;
import com.bytedance.android.livesdk.link.model.bridge.ISilenceResponseBridge;
import com.bytedance.android.livesdk.link.model.bridge.IUnSilenceResponseBridge;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS0S2210100_6;
import kotlin.jvm.internal.ALambdaS11S1110000_6;
import kotlin.jvm.internal.ALambdaS132S1100000_6;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.json.JSONException;

/* loaded from: classes52.dex */
public final class VoiceChatMuteManager implements InterfaceC304590Bq2, ByteXGenericLifecycleObserver {
    public final IRoom a;
    public final boolean b;
    public final LinkUserInfoCenterV2 c;
    public final DataCenter d;
    public final C0CDT e;
    public final LifecycleOwner f;
    public boolean g;
    public boolean h;
    public final String i;
    public final CopyOnWriteArrayList<InterfaceC313970CCi> j;
    public final CompositeDisposable k;
    public final MutableLiveData<Boolean> l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f5968m;
    public long n;
    public long o;
    public long p;
    public final MuteFallbackConfig q;
    public final boolean r;
    public final boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final VoiceChatMuteManager$listCallback$1 f5969t;
    public int u;

    public static boolean LJIIZILJ(long j) {
        return j > 12000 && j < 86400000;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        }
    }

    @Override // X.InterfaceC304590Bq2
    public final boolean LIZLLL() {
        return this.e.z7();
    }

    public final boolean LJIILLIIL() {
        if (!this.g && !this.h) {
            return false;
        }
        return true;
    }

    public final void LJIIIZ() {
        this.l.setValue(Boolean.FALSE);
        this.f.getLifecycle().addObserver(this);
        this.c.K(this.f5969t);
    }

    public final void LJIILIIL() {
        this.k.clear();
        this.j.clear();
        this.f.getLifecycle().removeObserver(this);
        this.c.B(this.f5969t);
    }

    public final int LJIILJJIL() {
        ILinkPlayerInfoBridge iLinkPlayerInfoBridgeS = this.c.S(C309430Bxq.LJJJJZI(), C0C58.LJIIL().LJFF);
        if (iLinkPlayerInfoBridgeS != null) {
            return iLinkPlayerInfoBridgeS.getSilenceStatus();
        }
        return -1;
    }

    public final boolean LJIILL() {
        if (this.s && this.c.v > 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC304590Bq2
    public final boolean isMute() {
        Boolean value = this.l.getValue();
        if (value != null) {
            return value.booleanValue();
        }
        return false;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.i);
        sb.append(" onPause");
        ALogger.i("voice_chat", StringBuilderCache.release(sb));
        this.f5968m = true;
        this.p = System.currentTimeMillis();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.i);
        sb.append(" onResume");
        ALogger.i("voice_chat", StringBuilderCache.release(sb));
        this.f5968m = false;
        this.p = System.currentTimeMillis();
    }

    public final void LJIJ() throws JSONException {
        String strLJJJJZI = C309430Bxq.LJJJJZI();
        this.n = System.currentTimeMillis();
        InteractLinkFullLinkMonitor.LJJJJIZL(strLJJJJZI);
        this.k.add(((LinkApi) LiveClient.get().getService(LinkApi.class)).silence(this.a.getId(), KtExtFunsKt.parseLong(strLJJJJZI), strLJJJJZI, 0, true).subscribeOn(Schedulers.io()).flatMap(new AFunctionS440S0100000_6(AFLambdaS358S0000000_6.get$arr$(141), 19)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS132S1100000_6(strLJJJJZI, this, 5), 202), new AConsumerS94S0100000_6((Function1) new ALambdaS132S1100000_6(this, strLJJJJZI, 6), 202)));
    }

    public final void LJIJJLI() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("silenceSelfByServer, reason=");
        sb.append("match apply");
        ALogger.i("voice_chat", StringBuilderCache.release(sb));
        DataCenter dataCenter = this.d;
        Boolean bool = Boolean.TRUE;
        dataCenter.lambda$put$1("data_self_is_silenced", bool);
        this.e.qe(true, "match apply");
        this.l.postValue(bool);
        Iterator<InterfaceC313970CCi> it = this.j.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().onMuteSuccess(C309430Bxq.LJJJJZI());
        }
    }

    @Override // X.InterfaceC304590Bq2
    public final void LIZ(InterfaceC313970CCi observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.j.add(observer);
    }

    @Override // X.InterfaceC304590Bq2
    public final void LJII(InterfaceC313970CCi observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.j.remove(observer);
    }

    public final void LJIJI(boolean z) {
        this.n = System.currentTimeMillis();
        this.l.postValue(Boolean.valueOf(z));
    }

    @Override // X.InterfaceC304590Bq2
    public final void LJIIIIZZ(String uid) throws JSONException {
        Intrinsics.checkNotNullParameter(uid, "uid");
        LJIJJ(this, uid, false, false, null, null, 28);
    }

    @Override // X.InterfaceC304590Bq2
    public final boolean LJFF(boolean z) {
        ILinkPlayerInfoBridge iLinkPlayerInfoBridgeS = this.c.S(C309430Bxq.LJJJJZI(), C0C58.LJIIL().LJFF);
        if (!this.b && z) {
            if (iLinkPlayerInfoBridgeS != null && iLinkPlayerInfoBridgeS.getSilenceStatus() != 2) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void LJIIJ(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.l.setValue(Boolean.TRUE);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("autoMuteSelf ");
        sb.append(reason);
        ALogger.i("voice_chat", StringBuilderCache.release(sb));
        LJIJJ(this, C309430Bxq.LJJJJZI(), true, true, reason, null, 16);
    }

    public final void LJIIJJI(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.l.setValue(Boolean.FALSE);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("autoUnMuteSelf ");
        sb.append(reason);
        ALogger.i("voice_chat", StringBuilderCache.release(sb));
        LJIL(this, C309430Bxq.LJJJJZI(), true, reason, null, 20);
    }

    public final void LJIIL(Throwable throwable) {
        String str;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        if (!(throwable instanceof ApiServerException)) {
            return;
        }
        int errorCode = ((ApiException) throwable).getErrorCode();
        if (errorCode != 4004031 && errorCode != 4004054) {
            return;
        }
        int iLJIILJJIL = LJIILJJIL();
        Boolean boolAudioMute = this.e.audioMute();
        if (iLJIILJJIL == 0 || !Intrinsics.areEqual(boolAudioMute, Boolean.FALSE)) {
            return;
        }
        if (errorCode == 4004054) {
            str = "unsilence failed not allowed";
        } else {
            str = "silence failed already mute";
        }
        if (this.q.enableReqFailedCheck) {
            this.e.qe(true, str);
            DataCenter dataCenter = this.d;
            Boolean bool = Boolean.TRUE;
            dataCenter.lambda$put$1("data_self_is_silenced", bool);
            this.l.postValue(bool);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("error_msg", str);
        linkedHashMap.put("error_code", Integer.valueOf(errorCode));
        linkedHashMap.put("list_status", Integer.valueOf(iLJIILJJIL));
        C0CB7.LJLJJL("check_mute_when_request_failed", linkedHashMap);
    }

    @Override // X.InterfaceC304590Bq2
    public final void LIZIZ(LifecycleOwner lifecycleOwner, Observer<Boolean> observer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.l.observe(lifecycleOwner, observer);
    }

    @Override // X.InterfaceC304590Bq2
    public final void LJI(String uid, C0CB2 c0cb2) throws JSONException {
        Intrinsics.checkNotNullParameter(uid, "uid");
        LJIL(this, uid, false, null, c0cb2, 12);
    }

    @Override // X.InterfaceC304590Bq2
    public final void LJ(String reason, C0CB2 c0cb2) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (this.b) {
            LJIJJ(this, C309430Bxq.LJJJJZI(), true, false, reason, c0cb2, 4);
        } else {
            LJIJJ(this, C309430Bxq.LJJJJZI(), true, false, reason, c0cb2, 4);
        }
    }

    @Override // X.InterfaceC304590Bq2
    public final void LIZJ(String reason, boolean z, C0CB2 c0cb2, boolean z2) throws JSONException {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (z) {
            String strLJJJJZI = C309430Bxq.LJJJJZI();
            if (!this.h) {
                this.h = true;
                this.n = System.currentTimeMillis();
                InteractLinkFullLinkMonitor.LJJLIIIJJIZ(strLJJJJZI);
                this.k.add(((LinkApi) LiveClient.get().getService(LinkApi.class)).unSilence(this.a.getId(), KtExtFunsKt.parseLong(strLJJJJZI), strLJJJJZI, true).subscribeOn(Schedulers.io()).flatMap(new AFunctionS440S0100000_6(AFLambdaS358S0000000_6.get$arr$(140), 19)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS11S1110000_6(this, strLJJJJZI, z2, 0), 202), new AConsumerS94S0100000_6((Function1) new ALambdaS132S1100000_6(this, strLJJJJZI, 4), 202)));
                return;
            }
            return;
        }
        LJIL(this, C309430Bxq.LJJJJZI(), true, reason, c0cb2, 4);
    }

    /* JADX WARN: Type inference failed for: r0v25, types: [com.bytedance.android.live.liveinteract.voicechat.VoiceChatMuteManager$listCallback$1] */
    public VoiceChatMuteManager(IRoom mRoom, boolean z, LinkUserInfoCenterV2 mInfoCenter, DataCenter dataCenter, C0CDT muteImpl, LifecycleOwner lifecycleOwner) {
        boolean z2;
        Intrinsics.checkNotNullParameter(mRoom, "mRoom");
        Intrinsics.checkNotNullParameter(mInfoCenter, "mInfoCenter");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(muteImpl, "muteImpl");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.a = mRoom;
        this.b = z;
        this.c = mInfoCenter;
        this.d = dataCenter;
        this.e = muteImpl;
        this.f = lifecycleOwner;
        this.i = "VoiceChatMuteManager";
        this.j = new CopyOnWriteArrayList<>();
        this.k = new CompositeDisposable();
        this.l = new MutableLiveData<>();
        this.n = System.currentTimeMillis();
        this.o = System.currentTimeMillis();
        this.p = System.currentTimeMillis();
        ReadOnlyProperty readOnlyProperty = C0Q6W.g1;
        KProperty<?>[] kPropertyArr = C0Q6W.LIZ;
        this.q = (MuteFallbackConfig) readOnlyProperty.getValue(null, kPropertyArr[342]);
        this.r = ((Boolean) C0Q6W.a1.getValue(null, kPropertyArr[336])).booleanValue();
        if (C0Q6W.LJIILJJIL().LIZ && C0Q6W.LJJJJJL()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.s = z2;
        this.f5969t = new C310010Bym<ILinkPlayerInfoBridge>() { // from class: com.bytedance.android.live.liveinteract.voicechat.VoiceChatMuteManager$listCallback$1
            @Override // X.C0CAI
            public final void LJIIJ(List<ILinkPlayerInfoBridge> list) {
                if (this.a.LJIILL() && this.a.e.z7() && this.a.LJIILJJIL() == 0) {
                    UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, true, new ALambdaS837S0100000_6(this.a, 129));
                }
            }
        };
    }

    public static void LJIL(final VoiceChatMuteManager voiceChatMuteManager, final String str, final boolean z, String str2, C0CB2 c0cb2, int i) throws JSONException {
        final C0CB2 c0cb22 = c0cb2;
        final String str3 = str2;
        final boolean z2 = false;
        if ((i & 8) != 0) {
            str3 = "";
        }
        if ((i & 16) != 0) {
            c0cb22 = null;
        }
        if (!voiceChatMuteManager.h) {
            voiceChatMuteManager.h = true;
            voiceChatMuteManager.n = System.currentTimeMillis();
            InteractLinkFullLinkMonitor.LJJLIIIJJIZ(str);
            CompositeDisposable compositeDisposable = voiceChatMuteManager.k;
            Single singleObserveOn = ((LinkApi) LiveClient.get().getService(LinkApi.class)).unSilence(voiceChatMuteManager.a.getId(), str, str).subscribeOn(Schedulers.io()).flatMap(new AFunctionS440S0100000_6(AFLambdaS358S0000000_6.get$arr$(143), 19)).observeOn(AndroidSchedulers.mainThread());
            AConsumerS94S0100000_6 aConsumerS94S0100000_6 = new AConsumerS94S0100000_6((Function1) new Function1<C12M5<IUnSilenceResponseBridge>, Unit>() { // from class: com.bytedance.android.live.liveinteract.voicechat.VoiceChatMuteManager$unSilence$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(C12M5<IUnSilenceResponseBridge> c12m5) throws JSONException {
                    String strLJJLI;
                    List<IAnchorLinkUserBridge> linkedUsers;
                    Map<Long, IRoomLinkerContentBridge> linkerContentMap;
                    List<IAnchorLinkUserBridge> linkedUsers2;
                    C12M5<IUnSilenceResponseBridge> c12m52 = c12m5;
                    VoiceChatMuteManager voiceChatMuteManager2 = this.this$0;
                    voiceChatMuteManager2.h = false;
                    InteractLinkFullLinkMonitor.LJJLIIIJLJLI(System.currentTimeMillis() - voiceChatMuteManager2.n, str, c12m52.logId);
                    String str4 = str;
                    String str5 = str3;
                    IUnSilenceResponseBridge iUnSilenceResponseBridge = c12m52.LIZJ;
                    String string = null;
                    if (iUnSilenceResponseBridge != null && (linkedUsers2 = iUnSilenceResponseBridge.getLinkedUsers()) != null) {
                        strLJJLI = C309430Bxq.LJJLI(linkedUsers2);
                    } else {
                        strLJJLI = null;
                    }
                    IUnSilenceResponseBridge iUnSilenceResponseBridge2 = c12m52.LIZJ;
                    if (iUnSilenceResponseBridge2 != null && (linkerContentMap = iUnSilenceResponseBridge2.getLinkerContentMap()) != null) {
                        string = linkerContentMap.toString();
                    }
                    C0CB7.LJLLLLLL(str4, str5, strLJJLI, string);
                    if (Intrinsics.areEqual(str, C309430Bxq.LJJJJZI())) {
                        this.this$0.d.lambda$put$1("data_self_is_silenced", Boolean.FALSE);
                    }
                    IUnSilenceResponseBridge iUnSilenceResponseBridge3 = c12m52.LIZJ;
                    if (iUnSilenceResponseBridge3 != null && (linkedUsers = iUnSilenceResponseBridge3.getLinkedUsers()) != null) {
                        VoiceChatMuteManager voiceChatMuteManager3 = this.this$0;
                        String str6 = str3;
                        LinkUserInfoCenterV2 linkUserInfoCenterV2 = voiceChatMuteManager3.c;
                        ClientUIInfo clientUiInfo = c12m52.LIZJ.getClientUiInfo();
                        long version = c12m52.LIZJ.getVersion();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("unSilence ");
                        sb.append(str6);
                        linkUserInfoCenterV2.A(linkedUsers, clientUiInfo, version, StringBuilderCache.release(sb));
                    }
                    if (!z2) {
                        if (z) {
                            this.this$0.e.qe(false, str3);
                            this.this$0.l.postValue(Boolean.FALSE);
                        }
                        Iterator<InterfaceC313970CCi> it = this.this$0.j.iterator();
                        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                        while (it.hasNext()) {
                            it.next().onUnMuteSuccess(str);
                        }
                        C0CB2 c0cb23 = c0cb22;
                        if (c0cb23 != null) {
                            c0cb23.onSuccess();
                        }
                    }
                    return Unit.INSTANCE;
                }
            }, 202);
            final String str4 = str3;
            final C0CB2 c0cb23 = c0cb22;
            compositeDisposable.add(singleObserveOn.subscribe(aConsumerS94S0100000_6, new AConsumerS94S0100000_6((Function1) new Function1<Throwable, Unit>() { // from class: com.bytedance.android.live.liveinteract.voicechat.VoiceChatMuteManager$unSilence$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) throws JSONException {
                    Throwable th2 = th;
                    C309430Bxq.LJJIZ(this.this$0.i, th2);
                    InteractLinkFullLinkMonitor.LJJLIIIJL(System.currentTimeMillis() - this.this$0.n, str, th2);
                    C0CB7.LJLZ(str, str4, th2);
                    VoiceChatMuteManager voiceChatMuteManager2 = this.this$0;
                    voiceChatMuteManager2.h = false;
                    if (!z2) {
                        Iterator<InterfaceC313970CCi> it = voiceChatMuteManager2.j.iterator();
                        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                        while (it.hasNext()) {
                            it.next().onUnMuteFailed(str, th2);
                        }
                        C0CB2 c0cb24 = c0cb23;
                        if (c0cb24 != null) {
                            c0cb24.onError(th2);
                        }
                    }
                    return Unit.INSTANCE;
                }
            }, 202)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [int] */
    /* JADX WARN: Type inference failed for: r7v2 */
    public static void LJIJJ(final VoiceChatMuteManager voiceChatMuteManager, final String str, final boolean z, boolean z2, String str2, C0CB2 c0cb2, int i) throws JSONException {
        final String str3 = str2;
        final C0CB2 c0cb22 = c0cb2;
        final int i2 = z2;
        if ((i & 4) != 0) {
            i2 = 0;
        }
        if ((i & 8) != 0) {
            str3 = "";
        }
        if ((i & 16) != 0) {
            c0cb22 = null;
        }
        if (!voiceChatMuteManager.g) {
            voiceChatMuteManager.g = true;
            voiceChatMuteManager.n = System.currentTimeMillis();
            final long jCurrentTimeMillis = System.currentTimeMillis();
            InteractLinkFullLinkMonitor.LJJJJIZL(str);
            final boolean z3 = i2;
            voiceChatMuteManager.k.add(((LinkApi) LiveClient.get().getService(LinkApi.class)).silence(voiceChatMuteManager.a.getId(), str, str, i2).subscribeOn(Schedulers.io()).flatMap(new AFunctionS440S0100000_6(AFLambdaS358S0000000_6.get$arr$(142), 19)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new Function1<C12M5<ISilenceResponseBridge>, Unit>() { // from class: com.bytedance.android.live.liveinteract.voicechat.VoiceChatMuteManager$silence$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(C12M5<ISilenceResponseBridge> c12m5) throws JSONException {
                    String strLJJLI;
                    List<IAnchorLinkUserBridge> linkedUsers;
                    Map<Long, IRoomLinkerContentBridge> linkerContentMap;
                    List<IAnchorLinkUserBridge> linkedUsers2;
                    C12M5<ISilenceResponseBridge> c12m52 = c12m5;
                    if (Intrinsics.areEqual(((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr(), str) && i2 == 0) {
                        C0CKM.LJIILJJIL(C0CKM.LJFF);
                    }
                    voiceChatMuteManager.g = false;
                    LinkSecurityManager.LIZIZ(str, c12m52.LIZJ.getAckMessage(), LinkSecurityManager.AckFromSource.VOICE_CHAT_SILENCE_API);
                    String str4 = str;
                    String str5 = str3;
                    ISilenceResponseBridge iSilenceResponseBridge = c12m52.LIZJ;
                    String string = null;
                    if (iSilenceResponseBridge != null && (linkedUsers2 = iSilenceResponseBridge.getLinkedUsers()) != null) {
                        strLJJLI = C309430Bxq.LJJLI(linkedUsers2);
                    } else {
                        strLJJLI = null;
                    }
                    ISilenceResponseBridge iSilenceResponseBridge2 = c12m52.LIZJ;
                    if (iSilenceResponseBridge2 != null && (linkerContentMap = iSilenceResponseBridge2.getLinkerContentMap()) != null) {
                        string = linkerContentMap.toString();
                    }
                    C0CB7.LJLJLLL(str4, str5, strLJJLI, string);
                    if (Intrinsics.areEqual(str, C309430Bxq.LJJJJZI())) {
                        voiceChatMuteManager.d.lambda$put$1("data_self_is_silenced", Boolean.TRUE);
                    }
                    InteractLinkFullLinkMonitor.LJJJJJL(System.currentTimeMillis() - jCurrentTimeMillis, str, c12m52.logId);
                    ISilenceResponseBridge iSilenceResponseBridge3 = c12m52.LIZJ;
                    if (iSilenceResponseBridge3 != null && (linkedUsers = iSilenceResponseBridge3.getLinkedUsers()) != null) {
                        VoiceChatMuteManager voiceChatMuteManager2 = voiceChatMuteManager;
                        String str6 = str3;
                        LinkUserInfoCenterV2 linkUserInfoCenterV2 = voiceChatMuteManager2.c;
                        ClientUIInfo clientUiInfo = c12m52.LIZJ.getClientUiInfo();
                        long version = c12m52.LIZJ.getVersion();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("silence ");
                        sb.append(str6);
                        linkUserInfoCenterV2.A(linkedUsers, clientUiInfo, version, StringBuilderCache.release(sb));
                    }
                    if (!z3) {
                        if (z) {
                            voiceChatMuteManager.e.qe(true, str3);
                            voiceChatMuteManager.l.postValue(Boolean.TRUE);
                        }
                        Iterator<InterfaceC313970CCi> it = voiceChatMuteManager.j.iterator();
                        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                        while (it.hasNext()) {
                            it.next().onMuteSuccess(str);
                        }
                        C0CB2 c0cb23 = c0cb22;
                        if (c0cb23 != null) {
                            c0cb23.onSuccess();
                        }
                    }
                    return Unit.INSTANCE;
                }
            }, 202), new AConsumerS94S0100000_6((Function1) new ALambdaS0S2210100_6(voiceChatMuteManager, str, jCurrentTimeMillis, str3, (boolean) i2, c0cb22, 1), 202)));
        }
    }
}
