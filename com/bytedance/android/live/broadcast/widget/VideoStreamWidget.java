package com.bytedance.android.live.broadcast.widget;

import X.C04YG;
import X.C06GQ;
import X.C07BT;
import X.C0PM0;
import X.C0PM4;
import X.C0QFB;
import X.C0QI6;
import X.C0QI7;
import X.C0QJL;
import X.C0QK2;
import X.C0WTW;
import X.C1423900n33;
import X.C1430660nDx;
import X.C1435400nLb;
import X.C1439560nSJ;
import X.C1439710nSY;
import X.C1456680ntv;
import X.C1621630sBy;
import X.C1694206dV;
import X.C2381611I4u;
import X.C289870BHq;
import X.C442650HHg;
import X.C630620Ohd;
import X.C631790OjW;
import X.C631800OjX;
import X.C638360Ou7;
import X.C638370Ou8;
import X.C672350QIs;
import X.C672380QIv;
import X.C672450QJc;
import X.C672460QJd;
import X.C672470QJe;
import X.C672490QJg;
import X.C672500QJh;
import X.C955200ar5;
import X.InterfaceC1435890nMO;
import X.InterfaceC1439640nSR;
import X.InterfaceC1439650nSS;
import X.InterfaceC1447920nfn;
import X.InterfaceC1625206Hv;
import X.InterfaceC1862307Ba;
import X.InterfaceC639450Ovs;
import X.InterfaceC672440QJb;
import Y.AConsumerS102S0100000_15;
import Y.ARunnableS366S0100000_30;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.broadcast.monitor.LiveBroadcastBaseMonitor;
import com.bytedance.android.live.broadcast.refactoring.LiveStreamHelper;
import com.bytedance.android.live.broadcast.utils.LiveStreamCallbackImpl;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.room.ILiveSDKService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.CampaignStickerUpdateEvent;
import com.bytedance.android.livesdk.chatroom.event.ChangeStickerEvent;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.chatroom.event.OpenStickerEventKt;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.utils.LiveWindowController;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrlExtra;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.avframework.livestreamv2.core.LiveCore;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class VideoStreamWidget extends StreamWidget {
    public final WidgetManager x;
    public C0PM0 y;

    @Override // com.bytedance.android.live.broadcast.widget.StreamWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.broadcast.widget.StreamWidget
    public final C0PM0 Lg() {
        return this.y;
    }

    @Override // com.bytedance.android.live.broadcast.widget.StreamWidget, X.InterfaceC1450140njN
    public final void R7() {
        C0PM0 c0pm0 = this.y;
        if (c0pm0 != null) {
            c0pm0.onUnload();
        }
    }

    @Override // X.InterfaceC672480QJf
    public final void O9() {
        View view;
        int iLIZJ;
        int previewWidth;
        LiveCore liveCore;
        LiveCore liveCore2;
        LiveCore.Builder builder;
        LiveCore liveCore3;
        LiveCore liveCore4;
        LiveCore.Builder builder2;
        InterfaceC1862307Ba liveLargeFontService;
        if (this.i == null) {
            return;
        }
        LiveMode liveMode = LiveMode.VIDEO;
        int previewHeight = 0;
        LiveBroadcastBaseMonitor.LIZIZ(liveMode, "create_preview_widget", false);
        C1439560nSJ c1439560nSJ = new C1439560nSJ(this.r, this.a, this.i, this.q, this.d);
        this.n = c1439560nSJ;
        c1439560nSJ.c = new C0QI7() { // from class: X.0QIy
            @Override // X.C0QI7
            public final void onCreated() {
                this.LIZ.d.notifyStreamReady();
            }
        };
        this.x.load(R.id.ulu, (Widget) this.n, true);
        ALogger.i("StreamWidget", "load BroadcastIMMessageWidget");
        this.x.load((Widget) new C0QFB(), true);
        ALogger.i("StreamWidget", "load BroadcastDownLoadWidget");
        this.x.load((Widget) new C1456680ntv(), true);
        if (C0QJL.LIZ.getValue().booleanValue() && this.c == liveMode && (view = (View) KtvUtilsKt.LJJIJLIJ(1, xC())) != null) {
            float fLIZ = 52.0f;
            if (C1694206dV.LIZ()) {
                IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
                if (iHostBusiness != null && (liveLargeFontService = iHostBusiness.getLiveLargeFontService()) != null) {
                    fLIZ = ((C955200ar5) liveLargeFontService).LIZ(52);
                }
                iLIZJ = C1621630sBy.LIZJ(fLIZ);
            } else {
                iLIZJ = C1621630sBy.LIZJ(52.0f);
            }
            Activity activityCastActivity = LiveWindowController.castActivity(getContext());
            InterfaceC639450Ovs interfaceC639450Ovs = this.i;
            if (interfaceC639450Ovs != null && (liveCore3 = interfaceC639450Ovs.getLiveCore()) != null && liveCore3.getBuilder() != null) {
                InterfaceC639450Ovs interfaceC639450Ovs2 = this.i;
                if (interfaceC639450Ovs2 != null && (liveCore4 = interfaceC639450Ovs2.getLiveCore()) != null && (builder2 = liveCore4.getBuilder()) != null) {
                    previewWidth = builder2.getVideoWidth();
                } else {
                    previewWidth = 0;
                }
            } else {
                previewWidth = this.a.getPreviewWidth();
            }
            InterfaceC639450Ovs interfaceC639450Ovs3 = this.i;
            if (interfaceC639450Ovs3 != null && (liveCore = interfaceC639450Ovs3.getLiveCore()) != null && liveCore.getBuilder() != null) {
                InterfaceC639450Ovs interfaceC639450Ovs4 = this.i;
                if (interfaceC639450Ovs4 != null && (liveCore2 = interfaceC639450Ovs4.getLiveCore()) != null && (builder = liveCore2.getBuilder()) != null) {
                    previewHeight = builder.getVideoHeight();
                }
            } else {
                previewHeight = this.a.getPreviewHeight();
            }
            C0WTW.LIZLLL(view, activityCastActivity, previewWidth, previewHeight, iLIZJ);
        }
        if (C672460QJd.LIZ.getValue().booleanValue()) {
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            LiveStreamHelper.LIZ(context, this.i);
        }
    }

    @Override // com.bytedance.android.live.broadcast.widget.StreamWidget
    public final LiveStreamCallbackImpl Kg(InterfaceC639450Ovs liveStream) {
        Intrinsics.checkNotNullParameter(liveStream, "liveStream");
        LiveMode liveMode = this.c;
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        return new LiveStreamCallbackImpl(liveStream, liveMode, dataCenter, this.d, new VideoStreamWidget$getLiveStreamCallbackImpl$1(this), this);
    }

    @Override // com.bytedance.android.live.broadcast.widget.StreamWidget, X.InterfaceC1453980npZ
    public final void t4(InterfaceC1439640nSR interfaceC1439640nSR) {
        InterfaceC1625206Hv interfaceC1625206Hv = this.n;
        if (!(interfaceC1625206Hv instanceof InterfaceC672440QJb)) {
            return;
        }
        Intrinsics.checkNotNull(interfaceC1625206Hv, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.widget.IVideoWidget");
        ((InterfaceC672440QJb) interfaceC1625206Hv).t4(interfaceC1439640nSR);
    }

    @Override // com.bytedance.android.live.broadcast.widget.StreamWidget, X.InterfaceC1453980npZ
    public final void yc(InterfaceC1439650nSS interfaceC1439650nSS) {
        InterfaceC1625206Hv interfaceC1625206Hv = this.n;
        if (!(interfaceC1625206Hv instanceof InterfaceC672440QJb)) {
            return;
        }
        Intrinsics.checkNotNull(interfaceC1625206Hv, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.widget.IVideoWidget");
        ((InterfaceC672440QJb) interfaceC1625206Hv).yc(interfaceC1439650nSS);
    }

    @Override // com.bytedance.android.live.broadcast.widget.StreamWidget
    public final C630620Ohd uh(C630620Ohd builder) {
        int i;
        Intrinsics.checkNotNullParameter(builder, "builder");
        PluginProperty<Integer> pluginProperty = LivePluginProperties.KEY_LIVE_CAMERA_TYPE;
        pluginProperty.getClass();
        Integer num = (Integer) C289870BHq.LIZIZ(pluginProperty);
        if (num != null && num.intValue() == 0) {
            i = 2;
        } else {
            i = 1;
        }
        if (C638360Ou7.LIZ.getValue().booleanValue()) {
            builder.LJJJJLI = true;
        }
        if (C638370Ou8.LIZ.getValue().booleanValue()) {
            builder.LJJJJLL = true;
        }
        if (C672350QIs.LIZ.getValue().booleanValue()) {
            builder.LJJJJIZL = true;
        }
        if (C672380QIv.LIZ.getValue().booleanValue()) {
            builder.LJJJJL = true;
        }
        if (C672460QJd.LIZ.getValue().booleanValue()) {
            builder.LJJIL = 3;
        }
        builder.LJIJ = i;
        builder.LIZJ = 0;
        return builder;
    }

    @Override // com.bytedance.android.live.broadcast.widget.StreamWidget, X.InterfaceC1450140njN
    public final void wC(Room room) {
        String idStr;
        C0QK2 c0qk2;
        Intrinsics.checkNotNullParameter(room, "room");
        super.wC(room);
        C0QI6 c0qi6 = this.n;
        Intrinsics.checkNotNull(c0qi6, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.widget.VideoWidget2");
        final C1439560nSJ c1439560nSJ = (C1439560nSJ) c0qi6;
        c1439560nSJ.I = true;
        c1439560nSJ.th(LiveEvent.class);
        c1439560nSJ.th(OpenStickerEventKt.class);
        c1439560nSJ.th(C1430660nDx.class);
        c1439560nSJ.th(C672490QJg.class);
        c1439560nSJ.th(CampaignStickerUpdateEvent.class);
        c1439560nSJ.th(ChangeStickerEvent.class);
        c1439560nSJ.th(C07BT.class);
        c1439560nSJ.th(C672500QJh.class);
        C672450QJc c672450QJc = C672450QJc.LIZ;
        if (c672450QJc.getValue().intValue() > 0 && (c0qk2 = c1439560nSJ.N) != null && c0qk2.Vt()) {
            ALogger.i("VideoWidget2", "createEffectManager");
            c1439560nSJ.k = new C2381611I4u(c1439560nSJ);
            c1439560nSJ.l = new C1439710nSY(c1439560nSJ);
            if (c672450QJc.getValue().intValue() == 2) {
                C2381611I4u c2381611I4u = c1439560nSJ.k;
                if (c2381611I4u != null) {
                    c2381611I4u.LJJI();
                }
                C1439710nSY c1439710nSY = c1439560nSJ.l;
                if (c1439710nSY != null) {
                    c1439710nSY.LJ();
                }
            }
        }
        c1439560nSJ.dataCenter.lambda$put$1("data_sticker_message_manager", c1439560nSJ.k);
        c1439560nSJ.p = room;
        c1439560nSJ.dataCenter.observe("data_broadcast_pause_state", c1439560nSJ);
        if (C06GQ.LIZ.getValue().LIZ()) {
            c1439560nSJ.dataCenter.observe("data_switch_camera_view", c1439560nSJ);
        }
        if (((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).getPkServiceExternal() != null) {
            ((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).getPkServiceExternal().LJI(c1439560nSJ.f3329O);
        }
        c1439560nSJ.Lg();
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = c1439560nSJ.dataCenter;
        long jJg = c1439560nSJ.Jg();
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(jJg, dataCenter);
        if (roomContextLIZ != null) {
            roomContextLIZ.cm1().onValueChanged().observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15(c1439560nSJ, 44));
        }
        c1439560nSJ.dataCenter.lambda$put$1("data_broadcast_preview_surface_view", new WeakReference(c1439560nSJ.e));
        RoomContext roomContextLIZ2 = C04YG.LIZ(c1439560nSJ.Jg(), c1439560nSJ.dataCenter);
        roomContextLIZ2.Um1().setValue(new WeakReference<>(c1439560nSJ.e));
        c1439560nSJ.x = roomContextLIZ2.bl1().onValueChanged().subscribe(new AConsumerS102S0100000_15(c1439560nSJ, 34));
        if (c1439560nSJ.b != null) {
            if (c1439560nSJ.y == null) {
                c1439560nSJ.y = new C1423900n33();
            }
            C1423900n33 c1423900n33 = c1439560nSJ.y;
            InterfaceC639450Ovs interfaceC639450Ovs = c1439560nSJ.b;
            Room room2 = c1439560nSJ.p;
            if (room2 != null && room2.getOwner() != null) {
                idStr = c1439560nSJ.p.getOwner().getIdStr();
            } else {
                idStr = "";
            }
            c1423900n33.LIZLLL(interfaceC639450Ovs, c1439560nSJ, idStr);
        } else {
            ALogger.e(C1439560nSJ.R, "CupRecognitionManager init fail,mLiveStream is null or  filterMgr is null");
        }
        if (!((ArrayList) c1439560nSJ.K).isEmpty()) {
            Iterator it = ((ArrayList) c1439560nSJ.K).iterator();
            while (it.hasNext()) {
                C672470QJe c672470QJe = (C672470QJe) it.next();
                c1439560nSJ.Kg(c672470QJe.LIZ, c672470QJe.LIZIZ, c672470QJe.LIZJ, c672470QJe.LIZLLL);
            }
            ((ArrayList) c1439560nSJ.K).clear();
        }
        int i = c1439560nSJ.f3328J;
        if (i > -1) {
            if (i == 1 && !c1439560nSJ.z) {
                ALogger.d(C1439560nSJ.R, "COMPOSER INIT : camera state is ready(EFFECT_INIT_SUCCESS).");
                c1439560nSJ.r.post(new ARunnableS366S0100000_30(c1439560nSJ, 6));
            }
            c1439560nSJ.f3328J = -1;
        }
        LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type = LiveEffectContextFactoryDelegate$Type.DEFAULT;
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LIZ().LLZLI(new InterfaceC1435890nMO() { // from class: X.0nPc
            @Override // X.InterfaceC1435890nMO
            public final void beforeAdd(String str, Sticker sticker) {
            }

            public final boolean LIZ(String str, Map map) {
                if (map.containsKey(str) && ((Map) map.get(str)).size() > 0) {
                    c1439560nSJ.s = true;
                    if (((ILiveSDKService) ServiceManager.getService(ILiveSDKService.class)).hostStickerViewService() == null) {
                        c1439560nSJ.dataCenter.lambda$put$1("cmd_sticker_is_selected", new C1534805st((Sticker) ((Map) map.get(str)).values().iterator().next()));
                    }
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1435890nMO
            public final void onChange(boolean z, String str, Sticker sticker) {
                LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type2 = LiveEffectContextFactoryDelegate$Type.DEFAULT;
                List<String> list2 = LiveEffectContext.LJII;
                Map<String, Map<String, Sticker>> currentSticker = C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type2).LIZ().getCurrentSticker();
                if (currentSticker != null) {
                    String str2 = C1431860nFt.LIZJ;
                    if (!LIZ(str2, currentSticker) && !LIZ(C1431860nFt.LIZLLL, currentSticker)) {
                        C04YG c04yg2 = RoomContext.R9;
                        DataCenter dataCenter2 = c1439560nSJ.dataCenter;
                        c04yg2.getClass();
                        RoomContext roomContextLIZ3 = C04YG.LIZ(0L, dataCenter2);
                        if (roomContextLIZ3 == null || !roomContextLIZ3.Rm1().getValue().booleanValue() || !LIZ(C1431860nFt.LJI, currentSticker)) {
                            c1439560nSJ.s = false;
                            if (((ILiveSDKService) ServiceManager.getService(ILiveSDKService.class)).hostStickerViewService() == null) {
                                Sticker sticker2 = new Sticker();
                                sticker2.setStickerPanel(str2);
                                c1439560nSJ.dataCenter.lambda$put$1("cmd_sticker_is_selected", new C1534805st(sticker2));
                            }
                            QmiHandler.removeMessages2(c1439560nSJ.r, 101);
                            InterfaceC1439640nSR interfaceC1439640nSR = c1439560nSJ.n;
                            if (interfaceC1439640nSR != null) {
                                interfaceC1439640nSR.faceDetectHintView(false);
                            }
                        }
                    }
                }
                if (C1431860nFt.LIZJ.equals(str)) {
                    if (sticker != null) {
                        C1439560nSJ c1439560nSJ2 = c1439560nSJ;
                        c1439560nSJ2.getClass();
                        if (LivePluginProperties.PREVIEW_HAS_SELECTED_STICKER.LIZ().booleanValue() && !c1439560nSJ2.C && c1439560nSJ2.v != null) {
                            c1439560nSJ2.C = true;
                            c1439560nSJ2.dataCenter.lambda$put$1("cmd_sticker_is_selected", new C1534805st(sticker));
                        }
                    } else {
                        return;
                    }
                } else if (sticker == null) {
                    return;
                }
                if (sticker.getReviewOriginalFrame()) {
                    if (z) {
                        C1439560nSJ c1439560nSJ3 = c1439560nSJ;
                        c1439560nSJ3.G.LJI(c1439560nSJ3.b, c1439560nSJ3.Jg());
                    } else {
                        c1439560nSJ.G.LJII();
                    }
                }
            }
        });
        C631790OjW value = C631800OjX.LIZ.getValue();
        if (value.LIZJ() && value.LIZLLL() && !C442650HHg.LIZIZ()) {
            c1439560nSJ.Ig(true);
        } else {
            c1439560nSJ.wh(true);
        }
        if (C0PM4.LIZ.getValue().getLive_anchor_clarity_open()) {
            InterfaceC1447920nfn interfaceC1447920nfn = this.f;
            if (interfaceC1447920nfn == null) {
                Intrinsics.throwUninitializedPropertyAccessException("broadcastRoomCoreService");
                interfaceC1447920nfn = null;
            }
            InterfaceC639450Ovs interfaceC639450Ovs2 = this.i;
            Intrinsics.checkNotNull(interfaceC639450Ovs2);
            this.y = interfaceC1447920nfn.LJII(interfaceC639450Ovs2);
            this.x.load(this.y);
        }
    }

    @Override // com.bytedance.android.live.broadcast.widget.StreamWidget, X.InterfaceC1453980npZ
    public final void v4(FrameLayout frameLayout, FragmentManager fragmentManager) {
        InterfaceC1625206Hv interfaceC1625206Hv = this.n;
        if (!(interfaceC1625206Hv instanceof InterfaceC672440QJb)) {
            return;
        }
        Intrinsics.checkNotNull(interfaceC1625206Hv, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.widget.IVideoWidget");
        ((InterfaceC672440QJb) interfaceC1625206Hv).ar();
        InterfaceC1625206Hv interfaceC1625206Hv2 = this.n;
        Intrinsics.checkNotNull(interfaceC1625206Hv2, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.widget.IVideoWidget");
        ((InterfaceC672440QJb) interfaceC1625206Hv2).w51(frameLayout, fragmentManager);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoStreamWidget(StreamUrlExtra streamUrlExtra, String str, LiveMode liveMode, C0QK2 mBroadcastShellFragment, WidgetManager widgetManager, Pair<Integer, Integer> pair) {
        super(streamUrlExtra, str, liveMode, mBroadcastShellFragment, pair);
        Intrinsics.checkNotNullParameter(streamUrlExtra, "streamUrlExtra");
        Intrinsics.checkNotNullParameter(liveMode, "liveMode");
        Intrinsics.checkNotNullParameter(mBroadcastShellFragment, "mBroadcastShellFragment");
        Intrinsics.checkNotNullParameter(widgetManager, "widgetManager");
        this.x = widgetManager;
    }
}
