package X;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.view.Window;
import android.widget.LinearLayout;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.livehostapi.business.depend.locallife.ILiveLocalLifeService;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.room.handler.enterroom.EnterKey;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomCallback;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomParams;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomScene;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILivePreviewBusinessBridge;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILivePreviewBusinessInject;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILivePreviewBusinessSession;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.IWidgetType;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.Rect;
import com.bytedance.android.livesdkapi.room.state.IRoomState;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback;
import com.bytedance.ies.ugc.aweme.fmp.core.diff.DiffResult;
import com.bytedance.locallife.live.dsl.LiveLocalLifeDSLEngine;
import com.bytedance.locallife.live.msgcenter.MsgCenter;
import com.bytedance.locallife.live.tracker.LiveGoodShelvesShowAndClickTrackerKt;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ggf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2342901Ggf implements InterfaceC1721506hu, InterfaceC2340591Gcw, IWidgetType, ILivePreviewBusinessInject, InterfaceC2238831CdC {
    public final Context a;
    public final InterfaceC2344361Gj1 b;
    public final BehaviorSubject<IRoomState> c;
    public final String d;
    public C2342951Ggk e;
    public C1GM4 f;
    public final TransmitHandler g;
    public boolean h;
    public C2341321Ge7 i;
    public C2341321Ge7 j;
    public ILivePreviewBusinessBridge k;
    public C1617430s5C l;

    /* renamed from: m, reason: collision with root package name */
    public final RunnableC2343351GhO f4900m;
    public final RunnableC2343371GhQ n;
    public C1907580zdB o;
    public long p;
    public long q;
    public long r;
    public String s;

    @Override // X.InterfaceC1447650nfM
    public final void onLoad() {
        this.h = true;
    }

    @Override // X.InterfaceC1447650nfM
    public final void onShow() {
    }

    @Override // X.InterfaceC1447650nfM
    public final void onViewAttached(Rect viewContainerLayoutParam) {
        Intrinsics.checkNotNullParameter(viewContainerLayoutParam, "viewContainerLayoutParam");
    }

    @Override // X.InterfaceC1447650nfM
    public final void onViewDetached() {
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IWidgetType
    public final IWidgetType.ExternalWidgetType LIZLLL() {
        return IWidgetType.ExternalWidgetType.LOCAL_LIFE_POP_CARD;
    }

    public final void LJIIZILJ() {
        QmiHandler.removeCallbacks2(this.g, this.n);
    }

    @Override // X.InterfaceC1447650nfM
    public final void onViewWillDetach() {
        C2342951Ggk c2342951Ggk = this.e;
        if (c2342951Ggk != null) {
            c2342951Ggk.LJJ();
        }
    }

    @Override // X.InterfaceC1447650nfM
    public final View getView() {
        LinearLayout linearLayoutLJII;
        C2342951Ggk c2342951Ggk = this.e;
        if (c2342951Ggk != null && (linearLayoutLJII = c2342951Ggk.LJII()) != null) {
            return linearLayoutLJII;
        }
        return new View(this.a);
    }

    @Override // X.InterfaceC2238831CdC
    public final boolean isPreview() {
        ILiveEnterRoomScene scene;
        ILivePreviewBusinessSession session;
        ILivePreviewBusinessBridge iLivePreviewBusinessBridge = this.k;
        if (iLivePreviewBusinessBridge != null && (session = iLivePreviewBusinessBridge.getSession()) != null) {
            scene = session.getScene();
        } else {
            scene = null;
        }
        return Intrinsics.areEqual(scene, ILiveEnterRoomScene.PreviewRightBottomCard.INSTANCE);
    }

    @Override // X.InterfaceC1447650nfM
    public final void onUnload() {
        C2342951Ggk c2342951Ggk = this.e;
        if (c2342951Ggk != null) {
            c2342951Ggk.release();
        }
        this.e = null;
        this.f = C1GM4.LIZ;
        this.h = false;
        this.j = null;
        this.i = null;
    }

    public final void LJIJI() {
        LinearLayout linearLayoutLJII;
        Activity activity;
        Window window;
        C1907580zdB c1907580zdB;
        C2342951Ggk c2342951Ggk = this.e;
        if (c2342951Ggk != null && (linearLayoutLJII = c2342951Ggk.LJII()) != null) {
            Context context = this.a;
            if ((context instanceof Activity) && (activity = (Activity) context) != null && (window = activity.getWindow()) != null) {
                this.o = new C1907580zdB("live_card", linearLayoutLJII, window, this.r, 0.0f, false, null, false, 2032);
                if (((Boolean) LiveLifeSaaSUtil.LIZLLL.getValue()).booleanValue() && ((Boolean) LiveLifeSaaSUtil.LJ.getValue()).booleanValue() && (c1907580zdB = this.o) != null) {
                    c1907580zdB.LIZ();
                }
                C1907580zdB c1907580zdB2 = this.o;
                if (c1907580zdB2 != null) {
                    c1907580zdB2.LIZIZ(new FmpCallback() { // from class: X.1GfN
                        @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                        public final boolean canStartCalculate() {
                            return this.LIZ.f instanceof C1GM2;
                        }

                        @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                        public final String getViewGroupName(View view) {
                            return FmpCallback.DefaultImpls.getViewGroupName(this, view);
                        }

                        @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                        @Deprecated(level = DeprecationLevel.WARNING, message = "not recommend", replaceWith = @ReplaceWith(expression = "View#setTag(R.id.poi_dynamic_fmp_invalid_view_mark,true)", imports = {}))
                        public final boolean isViewValid(View view) {
                            return FmpCallback.DefaultImpls.isViewValid(this, view);
                        }

                        @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                        public final boolean needCalculateCardFmp(View view) {
                            return FmpCallback.DefaultImpls.needCalculateCardFmp(this, view);
                        }

                        @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                        public final void onFmpResult(FmpCallback.Type type, long j, long j2, FmpCallback.Metrics metrics) {
                            long j3;
                            long jElapsedRealtime;
                            long timeStamp;
                            ILiveLocalLifeService iLiveLocalLifeService;
                            Intrinsics.checkNotNullParameter(type, "type");
                            Intrinsics.checkNotNullParameter(metrics, "metrics");
                            if (!Intrinsics.areEqual(this.LIZ.s, "cood_boot") && !Intrinsics.areEqual(this.LIZ.s, "enter")) {
                                j3 = 0;
                            } else {
                                j3 = this.LIZ.p;
                            }
                            C2342901Ggf c2342901Ggf = this.LIZ;
                            long j4 = (j2 - c2342901Ggf.q) - j3;
                            if (Intrinsics.areEqual(c2342901Ggf.s, "enter")) {
                                ILiveService liveService = TTLiveService.getLiveService();
                                if (liveService != null && (iLiveLocalLifeService = (ILiveLocalLifeService) liveService.liveLocalLifeService(ILiveLocalLifeService.class)) != null) {
                                    timeStamp = iLiveLocalLifeService.getTimeStamp("enter_room", "start");
                                } else {
                                    timeStamp = 0;
                                }
                                jElapsedRealtime = j2 - (timeStamp + (SystemClock.elapsedRealtime() - SystemClock.uptimeMillis()));
                            } else {
                                jElapsedRealtime = 0;
                            }
                            C2340811GdI.LIZLLL(j, this.LIZ.d, j4, String.valueOf(type.ordinal()), j3, this.LIZ.s, jElapsedRealtime);
                            C2342901Ggf c2342901Ggf2 = this.LIZ;
                            c2342901Ggf2.p = 0L;
                            C1907580zdB c1907580zdB3 = c2342901Ggf2.o;
                            if (c1907580zdB3 != null) {
                                c1907580zdB3.LIZLLL();
                            }
                        }

                        @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                        public final void onCardStateChange(View view, boolean z, boolean z2, long j, long j2) {
                            FmpCallback.DefaultImpls.onCardStateChange(this, view, z, z2, j, j2);
                        }

                        @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                        public final void onCalculateLayoutChange(long j, long j2, int i, int i2, int i3, int i4, float f, float f2, boolean z) {
                            FmpCallback.DefaultImpls.onCalculateLayoutChange(this, j, j2, i, i2, i3, i4, f, f2, z);
                        }

                        @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                        public final void onCalculateLayoutChange(long j, long j2, byte[] bArr, byte[] bArr2, int i, int i2, int i3, int i4, float f, float f2, boolean z, DiffResult diffResult) {
                            FmpCallback.DefaultImpls.onCalculateLayoutChange(this, j, j2, bArr, bArr2, i, i2, i3, i4, f, f2, z, diffResult);
                        }
                    });
                }
                C1907580zdB c1907580zdB3 = this.o;
                if (c1907580zdB3 != null) {
                    c1907580zdB3.LIZJ();
                }
            }
        }
    }

    @Override // X.InterfaceC1447650nfM
    public final void onViewWillAttach(Rect viewContainerLayoutParam) {
        Intrinsics.checkNotNullParameter(viewContainerLayoutParam, "viewContainerLayoutParam");
        C2321321Fmx.LIZ(getView());
    }

    @Override // X.InterfaceC2238831CdC
    public final void LIZJ(final String extraParams) {
        ILivePreviewBusinessBridge iLivePreviewBusinessBridge;
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        final C1617430s5C c1617430s5C = this.l;
        if (c1617430s5C != null && (iLivePreviewBusinessBridge = this.k) != null) {
            iLivePreviewBusinessBridge.enterRoom(new ILiveEnterRoomCallback() { // from class: X.0s5B
                @Override // com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomCallback
                public final void onBeforeEnterRoom(ILivePreviewBusinessSession iLivePreviewBusinessSession) {
                    ILiveEnterRoomCallback.DefaultImpls.onBeforeEnterRoom(this, iLivePreviewBusinessSession);
                }

                @Override // com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomCallback
                public final ILiveEnterRoomParams getEnterParams(ILivePreviewBusinessSession session) {
                    Intrinsics.checkNotNullParameter(session, "session");
                    ILiveEnterRoomParams enterParams = c1617430s5C.getEnterParams(session);
                    enterParams.getBusinessBundle().putString("locallife_live_params", extraParams);
                    return enterParams;
                }
            });
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0s5C, com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomCallback, java.lang.Object] */
    @Override // com.bytedance.android.livesdkapi.room.handler.enterroom.ILivePreviewBusinessInject
    public final ILiveEnterRoomCallback onBindBridge(ILivePreviewBusinessBridge bridge) {
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        this.k = bridge;
        ?? r0 = new ILiveEnterRoomCallback() { // from class: X.0s5C
            @Override // com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomCallback
            public final void onBeforeEnterRoom(ILivePreviewBusinessSession iLivePreviewBusinessSession) {
                ILiveEnterRoomCallback.DefaultImpls.onBeforeEnterRoom(this, iLivePreviewBusinessSession);
            }

            @Override // com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomCallback
            public final ILiveEnterRoomParams getEnterParams(ILivePreviewBusinessSession session) {
                Intrinsics.checkNotNullParameter(session, "session");
                return ILiveEnterRoomParams.Companion.simple(EnterKey.PreviewLifeIcon.INSTANCE, "life_info_card");
            }
        };
        this.l = r0;
        Intrinsics.checkNotNull(r0);
        return r0;
    }

    public final void LJIJ(String str) {
        C2341021Gdd c2341021GddFl1;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(this.d);
        if (liveLocalLifeViewModelLIZ != null) {
            c2341021GddFl1 = liveLocalLifeViewModelLIZ.fl1();
        } else {
            c2341021GddFl1 = null;
        }
        if (c2341021GddFl1 != null) {
            c2341021GddFl1.LIZJ = false;
        }
        C2342951Ggk c2342951Ggk = this.e;
        if (c2342951Ggk != null) {
            c2342951Ggk.LJ(str);
        }
        C1GFQ.b.LIZ = false;
        this.f = C1GM5.LIZIZ;
        C1907580zdB c1907580zdB = this.o;
        if (c1907580zdB != null) {
            c1907580zdB.LIZLLL();
        }
        this.o = null;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C1511300pK1.LIZ(this.d);
        if (liveLocalLifeViewModelLIZ2 != null && liveLocalLifeViewModelLIZ2.gl1() != null) {
            IRoomState value = this.c.getValue();
            C2340481Gcl c2340481Gcl = C2340481Gcl.LIZ;
            LiveLifeSaaSUtil.LJI().LIZIZ("close", null, value);
        }
    }

    @Override // X.InterfaceC2340591Gcw
    public final void LJII(C2343331GhM cardData) {
        String strLJI;
        C2343141Gh3 c2343141Gh3LIZ;
        C2343141Gh3 c2343141Gh3LIZ2;
        String strLJI2;
        String strLJI3;
        long j;
        C1GM2 c1gm2;
        C2343141Gh3 c2343141Gh3LIZ3;
        C2343141Gh3 c2343141Gh3LIZ4;
        int iIntValue;
        C2343441GhX c2343441GhXLIZIZ;
        Integer numLIZ;
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        IRoomState value = this.c.getValue();
        if (value != null && !value.isPortrait()) {
            LiveGoodShelvesShowAndClickTrackerKt.sendCardShowErrorLog("203");
            return;
        }
        C1GM4 c1gm4 = cardData.LIZ;
        if (c1gm4 instanceof C1GM5) {
            if (this.f instanceof C1GM2) {
                LJIIZILJ();
                TransmitHandler transmitHandler = this.g;
                RunnableC2343371GhQ runnableC2343371GhQ = this.n;
                C2341321Ge7 c2341321Ge7 = this.j;
                if (c2341321Ge7 != null && (c2343441GhXLIZIZ = c2341321Ge7.LIZIZ()) != null && (numLIZ = c2343441GhXLIZIZ.LIZ()) != null) {
                    iIntValue = numLIZ.intValue();
                } else {
                    iIntValue = 3;
                }
                transmitHandler.postDelayed(runnableC2343371GhQ, iIntValue * 1000);
            }
            QmiHandler.removeCallbacks2(this.g, this.f4900m);
            LiveGoodShelvesShowAndClickTrackerKt.sendCardShowErrorLog("204");
            return;
        }
        if (!(c1gm4 instanceof C1GM2)) {
            return;
        }
        C2341321Ge7 c2341321Ge72 = cardData.LIZIZ;
        long j2 = cardData.LIZLLL;
        long j3 = cardData.LJIIIIZZ;
        String str = cardData.LJII;
        C1907580zdB c1907580zdB = this.o;
        if (c1907580zdB != null) {
            c1907580zdB.LIZLLL();
        }
        String strLJI4 = null;
        this.o = null;
        this.q = j3;
        this.r = j2;
        this.s = str;
        if (this.f instanceof C1GM2) {
            C2341321Ge7 c2341321Ge73 = this.i;
            if (c2341321Ge73 != null && (c2343141Gh3LIZ2 = c2341321Ge73.LIZ()) != null && (strLJI2 = c2343141Gh3LIZ2.LJI()) != null && C2340471Gck.LIZJ(strLJI2)) {
                C2341321Ge7 c2341321Ge74 = this.i;
                if (c2341321Ge74 != null && (c2343141Gh3LIZ4 = c2341321Ge74.LIZ()) != null) {
                    strLJI3 = c2343141Gh3LIZ4.LJI();
                } else {
                    strLJI3 = null;
                }
                if (c2341321Ge72 != null && (c2343141Gh3LIZ3 = c2341321Ge72.LIZ()) != null) {
                    strLJI4 = c2343141Gh3LIZ3.LJI();
                }
                if (Intrinsics.areEqual(strLJI3, strLJI4)) {
                    QmiHandler.removeCallbacks2(this.g, this.f4900m);
                    LJIIZILJ();
                    this.j = c2341321Ge72;
                    LJIJI();
                    C2342951Ggk c2342951Ggk = this.e;
                    if (c2342951Ggk != null) {
                        c2342951Ggk.LIZ(c2341321Ge72, 2);
                    }
                    this.i = this.j;
                    TransmitHandler transmitHandler2 = this.g;
                    RunnableC2343351GhO runnableC2343351GhO = this.f4900m;
                    C1GM4 c1gm42 = this.f;
                    if ((c1gm42 instanceof C1GM2) && (c1gm2 = (C1GM2) c1gm42) != null) {
                        j = c1gm2.LIZIZ;
                    } else {
                        j = 0;
                    }
                    transmitHandler2.postDelayed(runnableC2343351GhO, j);
                    return;
                }
            }
            LJIIZILJ();
            this.b.requestDismiss(this);
            LJIJ("change_card");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("type", "anchor_change");
            C2341321Ge7 c2341321Ge75 = this.j;
            if (c2341321Ge75 == null || (c2343141Gh3LIZ = c2341321Ge75.LIZ()) == null || (strLJI = c2343141Gh3LIZ.LJI()) == null) {
                strLJI = "";
            }
            linkedHashMap.put("card_id", strLJI);
            C2322351Foc.LIZ("card_dismiss", linkedHashMap);
            LJIJJ(1, c1gm4, c2341321Ge72, cardData);
            return;
        }
        LJIJJ(0, c1gm4, c2341321Ge72, cardData);
    }

    @Override // X.InterfaceC2238831CdC
    public final void sendLogger(String eventName, Map<String, String> logExtra) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        ILivePreviewBusinessBridge iLivePreviewBusinessBridge = this.k;
        if (iLivePreviewBusinessBridge != null) {
            iLivePreviewBusinessBridge.sendLogger(eventName, logExtra);
        }
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.1GhO] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.1GhQ] */
    public C2342901Ggf(Context context, InterfaceC2344361Gj1 handler, BehaviorSubject<IRoomState> roomStateSubject, String uniqueKey) {
        C2341021Gdd c2341021GddFl1;
        C2343331GhM c2343331GhM;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(roomStateSubject, "roomStateSubject");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        this.a = context;
        this.b = handler;
        this.c = roomStateSubject;
        this.d = uniqueKey;
        this.f = C1GM4.LIZ;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LiveLocalLifeBottomRightWidget_<init>_uiHandler");
        this.g = transmitHandler;
        this.f4900m = new Runnable() { // from class: X.1GhO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String strLJI;
                C2343141Gh3 c2343141Gh3LIZ;
                C2342901Ggf c2342901Ggf = this.a;
                if (c2342901Ggf.f instanceof C1GM2) {
                    c2342901Ggf.b.requestDismiss(c2342901Ggf);
                    this.a.LJIJ("time_out");
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    C2342901Ggf c2342901Ggf2 = this.a;
                    linkedHashMap.put("type", "auto_dismiss");
                    C2341321Ge7 c2341321Ge7 = c2342901Ggf2.j;
                    if (c2341321Ge7 == null || (c2343141Gh3LIZ = c2341321Ge7.LIZ()) == null || (strLJI = c2343141Gh3LIZ.LJI()) == null) {
                        strLJI = "";
                    }
                    linkedHashMap.put("card_id", strLJI);
                    C2322351Foc.LIZ("card_dismiss", linkedHashMap);
                }
            }
        };
        this.n = new Runnable() { // from class: X.1GhQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String strLJI;
                C2343141Gh3 c2343141Gh3LIZ;
                C2342901Ggf c2342901Ggf = this.a;
                c2342901Ggf.b.requestDismiss(c2342901Ggf);
                this.a.LJIJ("cancel");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                C2342901Ggf c2342901Ggf2 = this.a;
                linkedHashMap.put("type", "anchor_dismiss");
                C2341321Ge7 c2341321Ge7 = c2342901Ggf2.j;
                if (c2341321Ge7 == null || (c2343141Gh3LIZ = c2341321Ge7.LIZ()) == null || (strLJI = c2343141Gh3LIZ.LJI()) == null) {
                    strLJI = "";
                }
                linkedHashMap.put("card_id", strLJI);
                C2322351Foc.LIZ("card_dismiss", linkedHashMap);
            }
        };
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(uniqueKey);
        if (liveLocalLifeViewModelLIZ != null && (c2341021GddFl1 = liveLocalLifeViewModelLIZ.fl1()) != null && (c2343331GhM = c2341021GddFl1.LJIIIIZZ) != null) {
            long j = c2343331GhM.LJIIIIZZ;
            this.p = jElapsedRealtime - j;
            this.r = c2343331GhM.LIZLLL;
            this.q = j;
            this.s = c2343331GhM.LJII;
        }
        if (LiveLifeSaaSUtil.LJIIIIZZ()) {
            new C2320941FmL();
        }
    }

    public final void LJIJJ(int i, C1GM4 c1gm4, C2341321Ge7 c2341321Ge7, C2343331GhM c2343331GhM) {
        String strLJI;
        C2342951Ggk c2343081Ggx;
        C2343141Gh3 c2343141Gh3LIZ;
        long j;
        String str;
        C2343141Gh3 c2343141Gh3LIZ2;
        String strLJI2;
        C1GM2 c1gm2;
        C2341021Gdd c2341021GddFl1;
        String strLJI3;
        C2343141Gh3 c2343141Gh3LIZ3;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ;
        MutableLiveData<C1FAP> mutableLiveData;
        C1FAP value;
        if (!(c1gm4 instanceof C1GM5)) {
            QmiHandler.removeCallbacks2(this.g, this.f4900m);
            LJIIZILJ();
            this.j = c2341321Ge7;
            C2342951Ggk c2342951Ggk = this.e;
            if (c2342951Ggk != null) {
                c2342951Ggk.release();
            }
            boolean z = false;
            if (C5830028z.LIZ() && (liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(this.d)) != null && (mutableLiveData = liveLocalLifeViewModelLIZ.h) != null && (value = mutableLiveData.getValue()) != null && value.LIZLLL != null && LiveLocalLifeDSLEngine.LIZIZ("live_life_expound_card", null)) {
                z = true;
            }
            String str2 = "";
            if (z) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("type", "dsl");
                C2341321Ge7 c2341321Ge72 = c2343331GhM.LIZIZ;
                if (c2341321Ge72 == null || (c2343141Gh3LIZ3 = c2341321Ge72.LIZ()) == null || (strLJI3 = c2343141Gh3LIZ3.LJI()) == null) {
                    strLJI3 = "";
                }
                linkedHashMap.put("card_id", strLJI3);
                C2322351Foc.LIZ("card_create", linkedHashMap);
                String str3 = this.d;
                Context context = this.a;
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                c2343081Ggx = new C2342941Ggj(str3, (Activity) context, c2343331GhM, this.c.getValue(), new InterfaceC2238211CcC() { // from class: X.1GhT
                    @Override // X.InterfaceC2238211CcC
                    public final void LIZ() {
                        String strLJI4;
                        C2343141Gh3 c2343141Gh3LIZ4;
                        C2342901Ggf c2342901Ggf = this.LIZ;
                        c2342901Ggf.b.requestDismiss(c2342901Ggf);
                        this.LIZ.LJIJ("user_close");
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        C2342901Ggf c2342901Ggf2 = this.LIZ;
                        linkedHashMap2.put("type", "user_dismiss");
                        C2341321Ge7 c2341321Ge73 = c2342901Ggf2.j;
                        if (c2341321Ge73 == null || (c2343141Gh3LIZ4 = c2341321Ge73.LIZ()) == null || (strLJI4 = c2343141Gh3LIZ4.LJI()) == null) {
                            strLJI4 = "";
                        }
                        linkedHashMap2.put("card_id", strLJI4);
                        C2322351Foc.LIZ("card_dismiss", linkedHashMap2);
                        this.LIZ.LJIIZILJ();
                    }
                }, this);
            } else {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put("type", "native");
                C2341321Ge7 c2341321Ge73 = c2343331GhM.LIZIZ;
                if (c2341321Ge73 == null || (c2343141Gh3LIZ = c2341321Ge73.LIZ()) == null || (strLJI = c2343141Gh3LIZ.LJI()) == null) {
                    strLJI = "";
                }
                linkedHashMap2.put("card_id", strLJI);
                C2322351Foc.LIZ("card_create", linkedHashMap2);
                String str4 = this.d;
                Context context2 = this.a;
                Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
                c2343081Ggx = new C2343081Ggx(str4, (Activity) context2, c2343331GhM, this.c.getValue(), new InterfaceC2238211CcC() { // from class: X.1GhS
                    @Override // X.InterfaceC2238211CcC
                    public final void LIZ() {
                        String strLJI4;
                        C2343141Gh3 c2343141Gh3LIZ4;
                        C2342901Ggf c2342901Ggf = this.LIZ;
                        c2342901Ggf.b.requestDismiss(c2342901Ggf);
                        this.LIZ.LJIJ("user_close");
                        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                        C2342901Ggf c2342901Ggf2 = this.LIZ;
                        linkedHashMap3.put("type", "user_dismiss");
                        C2341321Ge7 c2341321Ge74 = c2342901Ggf2.j;
                        if (c2341321Ge74 == null || (c2343141Gh3LIZ4 = c2341321Ge74.LIZ()) == null || (strLJI4 = c2343141Gh3LIZ4.LJI()) == null) {
                            strLJI4 = "";
                        }
                        linkedHashMap3.put("card_id", strLJI4);
                        C2322351Foc.LIZ("card_dismiss", linkedHashMap3);
                        this.LIZ.LJIIZILJ();
                    }
                }, this);
            }
            this.e = c2343081Ggx;
            LJIJI();
            this.f = c1gm4;
            if (!this.h) {
                this.b.LIZIZ(this, C1614906Dw.LIZ);
            }
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C1511300pK1.LIZ(this.d);
            if (liveLocalLifeViewModelLIZ2 != null && (c2341021GddFl1 = liveLocalLifeViewModelLIZ2.fl1()) != null) {
                c2341021GddFl1.LIZJ = true;
            }
            this.b.requestShow(this);
            C2342951Ggk c2342951Ggk2 = this.e;
            if (c2342951Ggk2 != null) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                c2342951Ggk2.f = jElapsedRealtime;
                if (C2340791GdG.LIZIZ) {
                    c2342951Ggk2.g = jElapsedRealtime;
                }
                MsgCenter msgCenter = MsgCenter.a;
                MsgCenter.LJI(c2342951Ggk2.i);
                c2342951Ggk2.LJIL();
            }
            C1GFQ.b.LIZ = true;
            this.i = this.j;
            TransmitHandler transmitHandler = this.g;
            RunnableC2343351GhO runnableC2343351GhO = this.f4900m;
            C1GM4 c1gm42 = this.f;
            if ((c1gm42 instanceof C1GM2) && (c1gm2 = (C1GM2) c1gm42) != null) {
                j = c1gm2.LIZIZ;
            } else {
                j = 0;
            }
            transmitHandler.postDelayed(runnableC2343351GhO, j);
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            if (i == 1) {
                str = "change";
            } else {
                str = "newcard";
            }
            linkedHashMap3.put("type", str);
            C2341321Ge7 c2341321Ge74 = this.j;
            if (c2341321Ge74 != null && (c2343141Gh3LIZ2 = c2341321Ge74.LIZ()) != null && (strLJI2 = c2343141Gh3LIZ2.LJI()) != null) {
                str2 = strLJI2;
            }
            linkedHashMap3.put("card_id", str2);
            C2322351Foc.LIZ("card_show", linkedHashMap3);
        }
    }
}
