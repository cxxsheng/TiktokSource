package com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel;

import X.AbstractC650090PVc;
import X.AbstractC650250PVs;
import X.AbstractC658040Pkl;
import X.C0PV5;
import X.C0PV9;
import X.C0PVZ;
import X.C0PW9;
import X.C0PWA;
import X.C0PWB;
import X.C0PWE;
import X.C0PWP;
import X.C0PWQ;
import X.C0PXA;
import X.C0PXL;
import X.C0PXP;
import X.C0PXT;
import X.C1579260r5d;
import X.C264810AJg;
import X.C269190Aa2;
import X.C274780Aj3;
import X.C313670CBe;
import X.C650040PUx;
import X.C650160PVj;
import X.C650240PVr;
import X.C652010Pb2;
import X.C657430Pjm;
import X.C909610ZfY;
import X.InterfaceC1162204Zt;
import X.InterfaceC1591810rPs;
import X.InterfaceC1702406ep;
import X.InterfaceC649360PSh;
import X.InterfaceC658790Ply;
import Y.AConsumerS102S0100000_15;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.livesdk.interactivity.service.wrds.WRDSSettingItem;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper;
import com.bytedance.android.livesdk.ktvimpl.base.viewmodel.BaseCoreViewModel;
import com.bytedance.android.livesdk.ktvimpl.mv.KtvMvPlayer;
import com.bytedance.android.livesdk.ktvimpl.mv.opus.OpusMvManager;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.KtvAtmosphereVideoContent;
import com.bytedance.android.livesdk.message.model.KtvAtmosphereVideoMessage;
import com.bytedance.android.livesdk.message.model.KtvMVInfo;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.utils.MultiLinkSettingHelper;
import com.bytedance.android.livesdkapi.depend.message.KtvStreamSingSyncData;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.wrsc.WRDSManager;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class KtvRoomInteractViewModel extends KtvRoomViewModel implements C0PXP, InterfaceC658790Ply {
    public C0PXA I;

    /* renamed from: J, reason: collision with root package name */
    public C0PXA f6756J;
    public final MutableLiveData<Boolean> K;
    public boolean L;
    public final ArrayList<C0PXL> M;
    public OpusMvManager N;

    /* renamed from: O, reason: collision with root package name */
    public KtvMVInfo f6757O;
    public Integer P;

    @Override // X.InterfaceC658790Ply
    public void ZA0() {
    }

    public final OpusMvManager Bl1() {
        OpusMvManager opusMvManager = this.N;
        if (opusMvManager != null) {
            return opusMvManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("opusMvManager");
        return null;
    }

    @Override // X.InterfaceC658790Ply
    public final void p20() {
        this.L = false;
        Bl1().LIZJ(false);
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomViewModel
    public final void ql1() {
        super.ql1();
        C0PV9 c0pv9 = C0PV9.LIZ;
        KtvContext ktvContext = this.d;
        c0pv9.getClass();
        if (C0PV9.LJIIIZ(ktvContext)) {
            OpusMvManager opusMvManagerBl1 = Bl1();
            if (opusMvManagerBl1.LJII) {
                opusMvManagerBl1.LJIIJ.LIZ();
            }
        }
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomViewModel, X.InterfaceC649980PUr
    public final void Q70() {
        C657430Pjm c657430Pjm;
        boolean z;
        if (KtvSettingHelper.LJIJJLI() && this.N != null) {
            OpusMvManager opusMvManagerBl1 = Bl1();
            if (opusMvManagerBl1.LJIIIZ && ((z = (c657430Pjm = opusMvManagerBl1.LJ) instanceof C657430Pjm))) {
                if (c657430Pjm != null) {
                    c657430Pjm.a = false;
                }
                if (z && c657430Pjm != null) {
                    c657430Pjm.detachFromWindow("onBizHide");
                }
            }
        }
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomViewModel, X.InterfaceC649980PUr
    public final void gp0() {
        C657430Pjm c657430Pjm;
        boolean z;
        if (KtvSettingHelper.LJIJJLI() && this.N != null) {
            OpusMvManager opusMvManagerBl1 = Bl1();
            if (opusMvManagerBl1.LJIIIZ && ((z = (c657430Pjm = opusMvManagerBl1.LJ) instanceof C657430Pjm))) {
                if (c657430Pjm != null) {
                    c657430Pjm.a = true;
                }
                if (z && c657430Pjm != null) {
                    c657430Pjm.attachFromWindow("onBizShow");
                }
            }
        }
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomViewModel
    public final void ll1() {
        IMessageManager iMessageManager;
        super.ll1();
        DataCenter dataCenter = this.e.getDataCenter();
        if (dataCenter != null && (iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null)) != null) {
            Bl1().LJIIJ.LIZIZ(iMessageManager, true);
            C0PXA c0pxa = this.f6756J;
            if (c0pxa != null) {
                c0pxa.LIZIZ(iMessageManager, false);
            }
            iMessageManager.addMessageListener(MessageType.KTV_MV_VIDEO_MESSAGE.getIntType(), this);
        }
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomViewModel, com.bytedance.android.livesdk.ktvimpl.base.frame.AbsKWidgetViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        SurfaceTexture surfaceTexture;
        super.onCleared();
        this.d.Cl1().getValue().LJI(this);
        BaseCoreViewModel baseCoreViewModel = this.p;
        if (baseCoreViewModel != null) {
            baseCoreViewModel.M61(this.F);
        }
        this.a.dispose();
        OpusMvManager opusMvManagerBl1 = Bl1();
        opusMvManagerBl1.LJIIJ.release();
        opusMvManagerBl1.LIZJ.c = null;
        if (opusMvManagerBl1.LJIILIIL) {
            try {
                if (Build.VERSION.SDK_INT >= 26 && (surfaceTexture = opusMvManagerBl1.LJIIL) != null && !surfaceTexture.isReleased()) {
                    return;
                }
                C652010Pb2.LJFF("release surfaceTexutre");
                SurfaceTexture surfaceTexture2 = opusMvManagerBl1.LJIIL;
                if (surfaceTexture2 != null) {
                    surfaceTexture2.release();
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.ktv.mv.opu.opu1", "rel", "java/lang/Throwable", ProfileManager.VERSION);
                ALogger.e("ktv-opus", "release surfaceTexutre fail");
            }
        }
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomViewModel, X.InterfaceC649980PUr
    public final void sU0() {
        C0PXA c0pxa;
        super.sU0();
        if (!this.e.getRoomEntity().isAnchor() && (c0pxa = this.I) != null) {
            int iLJIIIIZZ = c0pxa.LJIIIIZZ() / 1000;
            DataCenter dataCenter = this.e.getDataCenter();
            HashMap map = new HashMap();
            KtvLoggerHelper.LJJIFFI(dataCenter, map);
            map.put("duration", String.valueOf(iLJIIIIZZ));
            MiddlewareLiveLogger.inst().sendLog("livesdk_audience_mv_watch_duration", map, IRoom.class, C274780Aj3.class);
        }
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomViewModel, X.InterfaceC649980PUr
    public final void Oe0() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHl1;
        Observable<Boolean> observableOnValueChanged;
        Observable<Boolean> observableSubscribeOn;
        Observable<Boolean> observableObserveOn;
        Disposable disposableSubscribe;
        C657430Pjm c657430Pjm;
        boolean z;
        WRDSSettingItem wRDSSettingItem;
        Observable<T> observable;
        Disposable disposableSubscribe2;
        InterfaceC1702406ep<WRDSManager> interfaceC1702406epGa;
        WRDSManager value;
        super.Oe0();
        InterfaceC1591810rPs interfaceC1591810rPsLJ = C313670CBe.LJ();
        C0PXT c0pxt = null;
        if (interfaceC1591810rPsLJ != null && (interfaceC1702406epGa = interfaceC1591810rPsLJ.Ga()) != null && (value = interfaceC1702406epGa.getValue()) != null) {
            c0pxt = (C0PXT) C1579260r5d.LIZ(value, AFLambdaS312S0000000_15.get$arr$(181));
        }
        if (c0pxt != null && (wRDSSettingItem = (WRDSSettingItem) c0pxt.c.LIZ(c0pxt, C0PXT.d[0])) != null && (observable = wRDSSettingItem.LJ) != 0 && (disposableSubscribe2 = observable.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 599), 272))) != null) {
            this.x.add(disposableSubscribe2);
        }
        if (KtvSettingHelper.LJIJJLI() && this.N != null) {
            OpusMvManager opusMvManagerBl1 = Bl1();
            if (opusMvManagerBl1.LJIIIZ && ((z = (c657430Pjm = opusMvManagerBl1.LJ) instanceof C657430Pjm))) {
                if (c657430Pjm != null) {
                    c657430Pjm.a = true;
                }
                if (z) {
                    if (c657430Pjm != null) {
                        c657430Pjm.b = false;
                    }
                    if (z && c657430Pjm != null) {
                        c657430Pjm.attachFromWindow("onBizEnterKtvRoom");
                    }
                }
            }
        }
        KtvContext.L1.getClass();
        RxUtilKt.LIZIZ(C0PWP.LJI().Al1().onEvent().subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 601), 272)), this.x);
        C650040PUx.o.getClass();
        C650040PUx c650040PUxLIZ = C269190Aa2.LIZ();
        if (c650040PUxLIZ != null && (interfaceC1162204ZtHl1 = c650040PUxLIZ.hl1()) != null && (observableOnValueChanged = interfaceC1162204ZtHl1.onValueChanged()) != null && (observableSubscribeOn = observableOnValueChanged.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 602), 272))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.x);
        }
    }

    @Override // X.C0PXP
    public final boolean je1(C650240PVr result) {
        Intrinsics.checkNotNullParameter(result, "result");
        return true;
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomViewModel
    public final void ol1(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        BaseCoreViewModel baseCoreViewModel = this.p;
        if (baseCoreViewModel != null) {
            baseCoreViewModel.oZ0(CollectionsKt__CollectionsKt.arrayListOf("state", "core_data_model", "sing_progress"), this.F, true);
        }
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomViewModel, com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        KtvAtmosphereVideoMessage ktvAtmosphereVideoMessage;
        KtvAtmosphereVideoContent ktvAtmosphereVideoContent;
        C264810AJg videoInfo;
        String str;
        long jLongValue;
        super.onMessage(iMessage);
        if ((iMessage instanceof KtvAtmosphereVideoMessage) && (ktvAtmosphereVideoMessage = (KtvAtmosphereVideoMessage) iMessage) != null && (ktvAtmosphereVideoContent = ktvAtmosphereVideoMessage.videoContent) != null && (videoInfo = ktvAtmosphereVideoContent.getVideoInfo()) != null && (str = videoInfo.b) != null) {
            Long songId = ktvAtmosphereVideoContent.getSongId();
            if (songId != null) {
                jLongValue = songId.longValue();
            } else {
                jLongValue = 0;
            }
            String idString = ktvAtmosphereVideoContent.getIdString();
            if (idString == null) {
                idString = "";
            }
            Cl1(jLongValue, str, idString);
        }
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomViewModel
    public final void Ir(List<MusicPanel> list) {
        final Long lValueOf;
        String strLJJIFFI;
        KtvMusic music;
        C0PVZ curState;
        KtvMvPlayer ktvMvPlayer;
        MusicPanel musicPanelLIZIZ;
        KtvMusic music2;
        C0PVZ curState2 = getCurState();
        if (curState2 != null && (musicPanelLIZIZ = curState2.LIZIZ()) != null && (music2 = musicPanelLIZIZ.getMusic()) != null) {
            lValueOf = Long.valueOf(music2.LJIILIIL());
        } else {
            lValueOf = null;
        }
        C0PXA c0pxa = this.I;
        if (c0pxa != null) {
            c0pxa.LJIIJJI(list, new Function1<Long, Boolean>() { // from class: com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomInteractViewModel$onMusicListChange$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(Long l) {
                    boolean z;
                    long jLongValue = l.longValue();
                    Long l2 = lValueOf;
                    if (l2 != null && l2.longValue() == jLongValue) {
                        z = false;
                    } else {
                        z = true;
                    }
                    return Boolean.valueOf(z);
                }
            });
        }
        OpusMvManager opusMvManagerBl1 = Bl1();
        opusMvManagerBl1.getClass();
        if (list != null && list.isEmpty()) {
            InterfaceC649360PSh value = opusMvManagerBl1.LIZJ.ol1().getValue();
            if (value != null) {
                curState = value.getCurState();
            } else {
                curState = null;
            }
            if (curState instanceof C650160PVj) {
                if (opusMvManagerBl1.LJII) {
                    opusMvManagerBl1.LJIIJ.LIZ();
                }
                if (MultiLinkSettingHelper.LIZ()) {
                    AbstractC658040Pkl<?> playerClient = opusMvManagerBl1.LJIIJ.getPlayerClient();
                    if ((playerClient instanceof KtvMvPlayer) && (ktvMvPlayer = (KtvMvPlayer) playerClient) != null) {
                        ktvMvPlayer.LJIJI();
                    }
                }
            }
        }
        ArrayList<C0PXL> arrayList = this.M;
        ArrayList arrayList2 = new ArrayList();
        Iterator<C0PXL> it = arrayList.iterator();
        while (it.hasNext()) {
            C0PXL next = it.next();
            C0PXL c0pxl = next;
            if (list != null) {
                Iterator<T> it2 = list.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next2 = it2.next();
                    MusicPanel musicPanel = (MusicPanel) next2;
                    KtvMusic music3 = musicPanel.getMusic();
                    if (music3 != null) {
                        strLJJIFFI = music3.LJJIFFI();
                    } else {
                        strLJJIFFI = null;
                    }
                    if (Intrinsics.areEqual(strLJJIFFI, c0pxl.LIZIZ) && (music = musicPanel.getMusic()) != null && music.LJIILIIL() == c0pxl.LIZJ) {
                        if (next2 == null) {
                        }
                    }
                }
            }
            arrayList2.add(next);
        }
        if (!arrayList2.isEmpty()) {
            this.M.removeAll(arrayList2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004b  */
    @Override // X.C0PXP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void ad(X.C650240PVr r5) {
        /*
            r4 = this;
            java.lang.String r0 = "result"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            boolean r0 = X.C0PSE.LIZ()
            if (r0 == 0) goto Lc
            return
        Lc:
            X.0PVq r3 = r5.LIZIZ
            boolean r0 = r3 instanceof X.C0PV8
            if (r0 == 0) goto L4d
            X.0PV8 r3 = (X.C0PV8) r3
            java.lang.Integer r0 = r3.LJIJ()
            if (r0 == 0) goto L6e
            java.lang.String r2 = r3.LJJII()
            java.lang.Integer r1 = r3.LJIJ()
            java.lang.String r0 = r4.fl1()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L44
            boolean r0 = X.C0PSE.LIZLLL()
            if (r0 != 0) goto L44
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r2 = r4.K
            if (r1 == 0) goto L4b
            int r0 = r1.intValue()
            r1 = 1
            if (r0 != r1) goto L4b
        L3d:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            r2.setValue(r0)
        L44:
            java.lang.Integer r0 = r3.LJIJ()
            r4.P = r0
        L4a:
            return
        L4b:
            r1 = 0
            goto L3d
        L4d:
            boolean r0 = r3 instanceof X.C649780PTx
            if (r0 == 0) goto L4a
            java.lang.Integer r0 = r4.P
            if (r0 == 0) goto L56
            return
        L56:
            X.0PTx r3 = (X.C649780PTx) r3
            java.lang.String r1 = r3.LJIIIIZZ()
            java.lang.String r0 = r4.fl1()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L4a
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r4.K
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.setValue(r0)
            return
        L6e:
            boolean r0 = X.C0PSE.LIZLLL()
            if (r0 == 0) goto L7b
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r4.K
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.setValue(r0)
        L7b:
            java.lang.Integer r0 = r3.LJIJ()
            r4.P = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomInteractViewModel.ad(X.0PVr):void");
    }

    @Override // X.InterfaceC658790Ply
    public final void s91(int i, int i2) {
        this.L = true;
        Bl1().LIZJ(true);
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomViewModel
    public final void rl1(C0PVZ from, C0PWB to) {
        AbstractC658040Pkl<?> playerClient;
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        super.rl1(from, to);
        C0PXA c0pxa = this.I;
        if (c0pxa != null && (playerClient = c0pxa.getPlayerClient()) != null) {
            playerClient.pause();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KtvRoomInteractViewModel(KtvContext ktvContext, C0PV5 dataEntity) {
        super(ktvContext, dataEntity);
        Intrinsics.checkNotNullParameter(ktvContext, "ktvContext");
        Intrinsics.checkNotNullParameter(dataEntity, "dataEntity");
        this.K = new MutableLiveData<>();
        this.M = new ArrayList<>();
        ktvContext.Kl1(this, false, new AConsumerS102S0100000_15(this, 271));
        ktvContext.Cl1().getValue().LIZJ(this, 5.0f);
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomViewModel
    public final void pl1(C0PVZ from, C0PWE to) {
        boolean z;
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        super.pl1(from, to);
        if (!this.d.Fl1() && !KtvUtilsKt.LJJIFFI(to.LIZIZ.getMusic())) {
            z = false;
        } else {
            z = true;
        }
        KtvMusic music = to.LIZIZ.getMusic();
        C0PXA c0pxa = this.I;
        if (c0pxa != null) {
            C0PWQ c0pwq = new C0PWQ(music.LJIILIIL(), music.LJJIFFI());
            c0pwq.LIZJ = music.getTitle();
            c0pwq.LIZLLL = to.LIZIZ;
            c0pxa.LJIIJ(c0pwq, z);
        }
        if (!this.d.Fl1()) {
            this.K.setValue(Boolean.FALSE);
        }
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomViewModel
    public final void al1(String syncKey, Object obj) {
        KtvStreamSingSyncData ktvStreamSingSyncData;
        KtvMVInfo mvInfo;
        long jLJIILIIL;
        String strLJJIFFI;
        C0PVZ c0pvz;
        KtvMvPlayer ktvMvPlayer;
        C909610ZfY<C0PVZ, AbstractC650090PVc, AbstractC650250PVs> c909610ZfYZk1;
        String str;
        Intrinsics.checkNotNullParameter(syncKey, "syncKey");
        super.al1(syncKey, obj);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("consumeWrdsData:");
        sb.append(syncKey);
        sb.append("--");
        sb.append(obj);
        C652010Pb2.LJFF(StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(syncKey, "KtvStreamSingSyncData")) {
            AbstractC658040Pkl<?> playerClient = null;
            if ((obj instanceof KtvStreamSingSyncData) && (ktvStreamSingSyncData = (KtvStreamSingSyncData) obj) != null && (mvInfo = ktvStreamSingSyncData.getMvInfo()) != null) {
                KtvMusic ktvMusic = ktvStreamSingSyncData.songInfo;
                if (ktvMusic != null) {
                    jLJIILIIL = ktvMusic.LJIILIIL();
                } else {
                    jLJIILIIL = 0;
                }
                KtvMusic ktvMusic2 = ktvStreamSingSyncData.songInfo;
                if (ktvMusic2 != null) {
                    strLJJIFFI = ktvMusic2.LJJIFFI();
                } else {
                    strLJJIFFI = "";
                }
                this.f6757O = mvInfo;
                C0PWQ c0pwq = new C0PWQ(jLJIILIIL, strLJJIFFI);
                C264810AJg c264810AJg = ktvStreamSingSyncData.videoInfo;
                if (c264810AJg != null && (str = c264810AJg.b) != null) {
                    Cl1(jLJIILIIL, str, strLJJIFFI);
                }
                C0PXA c0pxa = this.I;
                if (c0pxa != null) {
                    c0pxa.LIZLLL(mvInfo, c0pwq, true);
                }
                C0PXA c0pxa2 = this.f6756J;
                if (c0pxa2 != null) {
                    c0pxa2.LIZLLL(mvInfo, c0pwq, false);
                }
                if (MultiLinkSettingHelper.LIZ()) {
                    BaseCoreViewModel baseCoreViewModel = this.p;
                    if (baseCoreViewModel != null && (c909610ZfYZk1 = baseCoreViewModel.Zk1()) != null) {
                        c0pvz = c909610ZfYZk1.LIZJ;
                    } else {
                        c0pvz = null;
                    }
                    if (c0pvz instanceof C0PWB) {
                        UtilityKotlinExtentionsKt.LJIIZILJ(1000L, false, false, new ALambdaS846S0100000_15(this, 477));
                        return;
                    }
                    C0PXA c0pxa3 = this.I;
                    if (c0pxa3 != null) {
                        playerClient = c0pxa3.getPlayerClient();
                    }
                    if (!(playerClient instanceof KtvMvPlayer) || (ktvMvPlayer = (KtvMvPlayer) playerClient) == null) {
                        return;
                    }
                    ktvMvPlayer.LJIJI();
                }
            }
        }
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomViewModel
    public final void tl1(C0PVZ from, C0PWA to) {
        C0PXL next;
        String str;
        C0PXA c0pxa;
        AbstractC658040Pkl<?> playerClient;
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        super.tl1(from, to);
        if ((from instanceof C0PWB) && (c0pxa = this.I) != null && (playerClient = c0pxa.getPlayerClient()) != null) {
            playerClient.start();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSinging:wrdsMvInfo");
        sb.append(this.f6757O);
        C652010Pb2.LJFF(StringBuilderCache.release(sb));
        KtvMVInfo ktvMVInfo = this.f6757O;
        if (ktvMVInfo != null) {
            KtvMusic music = to.LIZIZ.getMusic();
            C0PWQ c0pwq = new C0PWQ(music.LJIILIIL(), music.LJJIFFI());
            c0pwq.LIZJ = music.getTitle();
            c0pwq.LIZLLL = to.LIZIZ;
            C0PXA c0pxa2 = this.I;
            if (c0pxa2 != null) {
                c0pxa2.LIZLLL(ktvMVInfo, c0pwq, true);
            }
            C0PXA c0pxa3 = this.f6756J;
            if (c0pxa3 != null) {
                c0pxa3.LIZLLL(ktvMVInfo, c0pwq, false);
            }
        }
        KtvMusic music2 = to.LIZIZ.getMusic();
        Iterator<C0PXL> it = this.M.iterator();
        while (true) {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
            C0PXL c0pxl = next;
            if (c0pxl.LIZJ == music2.LJIILIIL() && Intrinsics.areEqual(c0pxl.LIZIZ, music2.LJJIFFI())) {
                break;
            }
        }
        C0PXL c0pxl2 = next;
        if (c0pxl2 != null && (str = c0pxl2.LIZ) != null && (!TextUtils.isEmpty(str))) {
            this.d.dl1().setValue(str);
        }
    }

    public final void Cl1(long j, String str, String str2) {
        C0PXL next;
        if (getCurState() instanceof C0PW9) {
            this.d.dl1().setValue(str);
        }
        Iterator<C0PXL> it = this.M.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                C0PXL c0pxl = next;
                if (c0pxl.LIZJ == j && Intrinsics.areEqual(c0pxl.LIZIZ, str2)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C0PXL c0pxl2 = next;
        if (c0pxl2 != null) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            c0pxl2.LIZ = str;
        } else {
            this.M.add(new C0PXL(str, str2, j));
        }
    }
}
