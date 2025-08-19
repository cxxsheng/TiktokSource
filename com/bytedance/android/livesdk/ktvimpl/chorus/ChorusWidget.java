package com.bytedance.android.livesdk.ktvimpl.chorus;

import X.AbstractC307410Bua;
import X.C0C62;
import X.C12M5;
import X.C1637570sbg;
import X.C183P;
import X.C183Q;
import X.C269300AaD;
import X.C269310AaE;
import X.C269520AaZ;
import X.C270180Abd;
import X.C302910BnK;
import X.C307430Buc;
import X.C307620Buv;
import X.C309360Bxj;
import X.C309490Bxw;
import X.C310440BzT;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1591810rPs;
import X.InterfaceC1702406ep;
import X.InterfaceC1702506eq;
import X.InterfaceC269540Aab;
import X.InterfaceC271070Ad4;
import X.InterfaceC307920BvP;
import Y.AConsumerS93S0100000_5;
import Y.AObjectS145S0100000_5;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.link.IMultiLinkServiceExternal;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.model.ChorusInfo;
import com.bytedance.android.live.liveinteract.model.IChorusInfo;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.playmode.IncompatibleTag;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.model.interact.IPlayModeInfoResponse;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.livesdk.ktvimpl.chorus.api.ChorusApi;
import com.bytedance.android.livesdk.link.model.ILinkerDetail;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS357S0000000_5;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ChorusWidget extends MiddlewareRoomWidget implements InterfaceC269540Aab, Observer<KVData> {
    public C307620Buv a;
    public ChorusViewModel b;
    public final CompositeDisposable c = new CompositeDisposable();
    public final C307430Buc d = new AbstractC307410Bua() { // from class: X.0Buc
        @Override // X.InterfaceC307520Bul
        public final boolean isOpen() {
            C307620Buv.f.getClass();
            return C269530Aaa.LIZLLL();
        }

        @Override // X.InterfaceC307520Bul
        public final ArrayList<C307490Bui> getIncompatibleSourceList() {
            return CollectionsKt__CollectionsKt.arrayListOf(new C307490Bui(IncompatibleTag.PLAY_MODE, 29));
        }

        @Override // X.InterfaceC307520Bul
        public final C307420Bub getPlayModeInfo() {
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11b3ff);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
            return new C307420Bub(23, strLJJIII);
        }

        @Override // X.InterfaceC307520Bul
        public final void tryStartPlayMode(HashMap<String, Object> map) {
            Long l = (Long) map.get("channelId");
            if (l != null) {
                this.a.a5(l.longValue());
            }
        }

        @Override // X.InterfaceC307520Bul
        public final void tryStopPlayMode(HashMap<String, Object> map) {
            Long l = (Long) map.get("channelId");
            if (l != null) {
                this.a.m5(1, l.longValue());
            }
        }
    };
    public final C269300AaD e = new InterfaceC271070Ad4() { // from class: X.0AaD
        @Override // X.InterfaceC271070Ad4
        public final void LIZJ(int i, MusicPanel musicPanel) {
        }

        @Override // X.InterfaceC271070Ad4
        public final void LIZ(MusicPanel musicPanel, int i, String str) {
            String strLJIJJ;
            KtvMusic music;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("download music ");
            if (musicPanel != null && (music = musicPanel.getMusic()) != null) {
                strLJIJJ = music.LJIJJ();
            } else {
                strLJIJJ = null;
            }
            sb.append(strLJIJJ);
            sb.append(" failed errorCode: ");
            sb.append(i);
            C269310AaE.LIZ("ChorusWidget", StringBuilderCache.release(sb));
        }

        @Override // X.InterfaceC271070Ad4
        public final void LIZIZ(MusicPanel musicPanel, String str, String str2) {
            String strLJIJJ;
            KtvMusic music;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("download music ");
            if (musicPanel != null && (music = musicPanel.getMusic()) != null) {
                strLJIJJ = music.LJIJJ();
            } else {
                strLJIJJ = null;
            }
            sb.append(strLJIJJ);
            sb.append(" successed");
            C269310AaE.LIZ("ChorusWidget", StringBuilderCache.release(sb));
        }
    };

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC269540Aab
    public final IChorusInfo getChorusInfo() {
        ChorusViewModel chorusViewModel = this.b;
        if (chorusViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            chorusViewModel = null;
        }
        return chorusViewModel.b.getValue();
    }

    @Override // X.InterfaceC269540Aab
    public final boolean tg() {
        ChorusViewModel chorusViewModel = this.b;
        if (chorusViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            chorusViewModel = null;
        }
        Boolean value = chorusViewModel.c.getValue();
        if (value != null) {
            return value.booleanValue();
        }
        return false;
    }

    @Override // X.InterfaceC269540Aab
    public final int LJJJJI() {
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        currentUserIdStr.toString();
        ChorusViewModel chorusViewModel = this.b;
        String leadSingerIdString = null;
        if (chorusViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            chorusViewModel = null;
        }
        ChorusInfo value = chorusViewModel.b.getValue();
        if (value != null) {
            leadSingerIdString = value.getLeadSingerIdString();
        }
        if (Intrinsics.areEqual(leadSingerIdString, currentUserIdStr)) {
            return 1;
        }
        if (DataCenterMiddlewareExKt.isMiddlewareAnchor(this.dataCenter, false)) {
            return 2;
        }
        return 0;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        DataCenter dataCenter;
        if (KtvSettingHelper.LJIILIIL().booleanValue() && (dataCenter = this.dataCenter) != null) {
            dataCenter.removeObserver(this);
        }
        super.onDestroy();
        InterfaceC307920BvP playModeService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getPlayModeService();
        if (playModeService != null) {
            playModeService.LJFF(this.d);
        }
        this.c.dispose();
        ChorusViewModel chorusViewModel = this.b;
        if (chorusViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            chorusViewModel = null;
        }
        if (Intrinsics.areEqual(chorusViewModel.c.getValue(), Boolean.TRUE) && !DataCenterMiddlewareExKt.isMiddlewareAnchor(this.dataCenter, false)) {
            C269520AaZ.LJ();
        }
        if (C302910BnK.LIZ.getValue().booleanValue()) {
            this.widgetCallback = null;
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        List<Long> playModes;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        InterfaceC1702406ep<C310440BzT> interfaceC1702406epLJIJ;
        C310440BzT value2;
        super.onCreate();
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        ChorusViewModel chorusViewModel = new ChorusViewModel(dataCenter);
        this.b = chorusViewModel;
        chorusViewModel.c.observe(this, new AObjectS145S0100000_5(this, 11));
        Pair pairLIZ = C183P.LIZ(ChorusWidget$initDataContext$pair$1.INSTANCE);
        C307620Buv c307620Buv = (C307620Buv) pairLIZ.getFirst();
        ((InterfaceC1702506eq) c307620Buv.b.LIZ(c307620Buv, C307620Buv.g[0])).LIZLLL(this);
        C183Q.LIZ(C307620Buv.class, c307620Buv);
        this.a = c307620Buv;
        Intrinsics.checkNotNull(c307620Buv);
        InterfaceC1702406ep<ChorusViewModel> interfaceC1702406epBl1 = c307620Buv.bl1();
        ChorusViewModel chorusViewModel2 = this.b;
        ChorusViewModel chorusViewModel3 = null;
        if (chorusViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            chorusViewModel2 = null;
        }
        interfaceC1702406epBl1.LIZLLL(chorusViewModel2);
        C307620Buv c307620Buv2 = this.a;
        Intrinsics.checkNotNull(c307620Buv2);
        RxUtilKt.LIZIZ(c307620Buv2.al1().onValueChanged().subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS889S0100000_5(this, 148), 34)), this.c);
        this.c.add((Disposable) pairLIZ.getSecond());
        if (!DataCenterMiddlewareExKt.isMiddlewareAnchor(this.dataCenter, false)) {
            ILinkerDetail linkerDetail = C309490Bxw.LIZJ().getLinkerDetail();
            if (linkerDetail != null && (playModes = linkerDetail.getPlayModes()) != null && playModes.contains(23L)) {
                ChorusViewModel chorusViewModel4 = this.b;
                if (chorusViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                    chorusViewModel4 = null;
                }
                chorusViewModel4.c.setValue(Boolean.TRUE);
                C0C62 c0c62LJI = C309360Bxj.LJI(this);
                if (c0c62LJI != null && (interfaceC1702406epLJIJ = c0c62LJI.LJIJ()) != null && (value2 = interfaceC1702406epLJIJ.getValue()) != null) {
                    value2.Zk1(23);
                }
                InterfaceC1591810rPs interfaceC1591810rPsLJIIJJI = C309360Bxj.LJIIJJI(this);
                if (interfaceC1591810rPsLJIIJJI != null && (room = interfaceC1591810rPsLJIIJJI.getRoom()) != null && (value = room.getValue()) != null) {
                    Single<C12M5<IPlayModeInfoResponse>> singleFetchPlayModeInfo = ((LinkApi) LiveClient.get().getService(LinkApi.class)).fetchPlayModeInfo(value.getRoomId(), true);
                    C1637570sbg c1637570sbg = RxUtil.LIZ;
                    RxUtilKt.LIZIZ(singleFetchPlayModeInfo.compose(new C945080aal()).subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS889S0100000_5(this, 146), 34), new AConsumerS93S0100000_5((Function1) new ALambdaS889S0100000_5(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO), 34)), this.c);
                }
            }
            if (tg()) {
                ChorusViewModel chorusViewModel5 = this.b;
                if (chorusViewModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                } else {
                    chorusViewModel3 = chorusViewModel5;
                }
                chorusViewModel3.Yk1();
            }
        }
        InterfaceC307920BvP playModeService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getPlayModeService();
        if (playModeService != null) {
            playModeService.LJIIIIZZ(this.d);
        }
        this.dataCenter.observe("data_link_state", this);
    }

    @Override // X.InterfaceC269540Aab
    public final void a5(long j) {
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJJI = C309360Bxj.LJIIJJI(this);
        if (interfaceC1591810rPsLJIIJJI != null && (room = interfaceC1591810rPsLJIIJJI.getRoom()) != null && (value = room.getValue()) != null) {
            Observable<C12M5<Object>> observableOpenChorus = ((ChorusApi) LiveClient.get().getService(ChorusApi.class)).openChorus(value.getRoomId(), j);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            RxUtilKt.LIZIZ(observableOpenChorus.compose(new C945080aal()).subscribe(new AConsumerS93S0100000_5((Function1) AFLambdaS357S0000000_5.get$arr$(85), 34), new AConsumerS93S0100000_5((Function1) AFLambdaS357S0000000_5.get$arr$(86), 34)), this.c);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        long chorusId;
        KVData kVData = (KVData) obj;
        ChorusViewModel chorusViewModel = null;
        if (kVData != null && (key = kVData.getKey()) != null && key.hashCode() == 872172481 && key.equals("data_link_state")) {
            Integer num = (Integer) this.dataCenter.get("data_link_state", (String) 0);
            if (tg()) {
                Intrinsics.checkNotNull(num);
                if (!C270180Abd.LIZ(num.intValue(), 4) && !C270180Abd.LIZ(num.intValue(), 64) && DataCenterMiddlewareExKt.isMiddlewareAnchor(this.dataCenter, false)) {
                    C269310AaE.LIZ("ChorusWidget", "close chorus reveal all the details");
                    InterfaceC1591810rPs interfaceC1591810rPsLJIIJJI = C309360Bxj.LJIIJJI(this);
                    if (interfaceC1591810rPsLJIIJJI != null && (room = interfaceC1591810rPsLJIIJJI.getRoom()) != null && (value = room.getValue()) != null) {
                        long roomId = value.getRoomId();
                        long channelId = ((IMultiLinkServiceExternal) ServiceManager.LJIIJ(IMultiLinkServiceExternal.class)).getMultiDataHolderExternal().getChannelId();
                        ChorusViewModel chorusViewModel2 = this.b;
                        if (chorusViewModel2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                        } else {
                            chorusViewModel = chorusViewModel2;
                        }
                        ChorusInfo value2 = chorusViewModel.b.getValue();
                        if (value2 != null) {
                            chorusId = value2.getChorusId();
                        } else {
                            chorusId = 0;
                        }
                        Observable<C12M5<Object>> observableCloseChorus = ((ChorusApi) LiveClient.get().getService(ChorusApi.class)).closeChorus(roomId, channelId, 8, chorusId);
                        C1637570sbg c1637570sbg = RxUtil.LIZ;
                        RxUtilKt.LIZIZ(observableCloseChorus.compose(new C945080aal()).subscribe(new AConsumerS93S0100000_5((Function1) AFLambdaS357S0000000_5.get$arr$(83), 34), new AConsumerS93S0100000_5((Function1) AFLambdaS357S0000000_5.get$arr$(84), 34)), this.c);
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC269540Aab
    public final void m5(int i, long j) {
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJJI = C309360Bxj.LJIIJJI(this);
        if (interfaceC1591810rPsLJIIJJI != null && (room = interfaceC1591810rPsLJIIJJI.getRoom()) != null && (value = room.getValue()) != null) {
            Observable<C12M5<Object>> observableCloseChorus = ((ChorusApi) LiveClient.get().getService(ChorusApi.class)).closeChorus(value.getRoomId(), j, i);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            RxUtilKt.LIZIZ(observableCloseChorus.compose(new C945080aal()).subscribe(new AConsumerS93S0100000_5((Function1) AFLambdaS357S0000000_5.get$arr$(81), 34), new AConsumerS93S0100000_5((Function1) AFLambdaS357S0000000_5.get$arr$(82), 34)), this.c);
        }
    }
}
