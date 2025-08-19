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
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.live.dsl.LiveLocalLifeDSLEngine;
import com.ss.android.ugc.aweme.live.msgcenter.MsgCenter;
import com.ss.android.ugc.aweme.live.util.LiveLocalLifeUtil;
import com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ggg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2342911Ggg implements InterfaceC1721506hu, InterfaceC2340611Gcy, IWidgetType, ILivePreviewBusinessInject, InterfaceC2238801Cd9 {
    public final Context a;
    public final InterfaceC2344361Gj1 b;
    public final BehaviorSubject<IRoomState> c;
    public final String d;
    public C2342921Ggh e;
    public C1GM8 f;
    public final TransmitHandler g;
    public boolean h;
    public C2341331Ge8 i;
    public C2341331Ge8 j;
    public ILivePreviewBusinessBridge k;
    public C1617440s5D l;

    /* renamed from: m, reason: collision with root package name */
    public final RunnableC2343361GhP f4901m;
    public final RunnableC2343381GhR n;
    public C1907590zdC o;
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
        C2342921Ggh c2342921Ggh = this.e;
        if (c2342921Ggh != null) {
            c2342921Ggh.LJJ();
        }
    }

    @Override // X.InterfaceC1447650nfM
    public final View getView() {
        LinearLayout linearLayoutLJII;
        C2342921Ggh c2342921Ggh = this.e;
        if (c2342921Ggh != null && (linearLayoutLJII = c2342921Ggh.LJII()) != null) {
            return linearLayoutLJII;
        }
        return new View(this.a);
    }

    @Override // X.InterfaceC2238801Cd9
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
        C2342921Ggh c2342921Ggh = this.e;
        if (c2342921Ggh != null) {
            c2342921Ggh.release();
        }
        this.e = null;
        this.f = C1GM8.LIZ;
        this.h = false;
        this.j = null;
        this.i = null;
    }

    public final void LJIJI() {
        LinearLayout linearLayoutLJII;
        Activity activity;
        Window window;
        C2342921Ggh c2342921Ggh = this.e;
        if (c2342921Ggh != null && (linearLayoutLJII = c2342921Ggh.LJII()) != null) {
            Context context = this.a;
            if ((context instanceof Activity) && (activity = (Activity) context) != null && (window = activity.getWindow()) != null) {
                C1907590zdC c1907590zdC = new C1907590zdC("live_card", linearLayoutLJII, window, this.r, 0, 0.0f, false, null, false, 2032);
                this.o = c1907590zdC;
                c1907590zdC.LIZ(new FmpCallback() { // from class: X.1GfO
                    @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                    public final boolean canStartCalculate() {
                        return this.LIZ.f instanceof C1GM6;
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
                        C2342911Ggg c2342911Ggg = this.LIZ;
                        long j4 = (j2 - c2342911Ggg.q) - j3;
                        if (Intrinsics.areEqual(c2342911Ggg.s, "enter")) {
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
                        C2340821GdJ.LIZLLL(j, this.LIZ.d, j4, String.valueOf(type.ordinal()), j3, this.LIZ.s, jElapsedRealtime);
                        C2342911Ggg c2342911Ggg2 = this.LIZ;
                        c2342911Ggg2.p = 0L;
                        C1907590zdC c1907590zdC2 = c2342911Ggg2.o;
                        if (c1907590zdC2 != null) {
                            c1907590zdC2.LIZJ();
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
                C1907590zdC c1907590zdC2 = this.o;
                if (c1907590zdC2 != null) {
                    c1907590zdC2.LIZIZ();
                }
            }
        }
    }

    @Override // X.InterfaceC1447650nfM
    public final void onViewWillAttach(Rect viewContainerLayoutParam) {
        Intrinsics.checkNotNullParameter(viewContainerLayoutParam, "viewContainerLayoutParam");
        C1FZO.LIZ(getView());
    }

    @Override // X.InterfaceC2238801Cd9
    public final void LIZJ(final String extraParams) {
        ILivePreviewBusinessBridge iLivePreviewBusinessBridge;
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        final C1617440s5D c1617440s5D = this.l;
        if (c1617440s5D != null && (iLivePreviewBusinessBridge = this.k) != null) {
            iLivePreviewBusinessBridge.enterRoom(new ILiveEnterRoomCallback() { // from class: X.0s5E
                @Override // com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomCallback
                public final void onBeforeEnterRoom(ILivePreviewBusinessSession iLivePreviewBusinessSession) {
                    ILiveEnterRoomCallback.DefaultImpls.onBeforeEnterRoom(this, iLivePreviewBusinessSession);
                }

                @Override // com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomCallback
                public final ILiveEnterRoomParams getEnterParams(ILivePreviewBusinessSession session) {
                    Intrinsics.checkNotNullParameter(session, "session");
                    ILiveEnterRoomParams enterParams = c1617440s5D.getEnterParams(session);
                    enterParams.getBusinessBundle().putString("locallife_live_params", extraParams);
                    return enterParams;
                }
            });
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0s5D, com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomCallback, java.lang.Object] */
    @Override // com.bytedance.android.livesdkapi.room.handler.enterroom.ILivePreviewBusinessInject
    public final ILiveEnterRoomCallback onBindBridge(ILivePreviewBusinessBridge bridge) {
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        this.k = bridge;
        ?? r0 = new ILiveEnterRoomCallback() { // from class: X.0s5D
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
        C2341011Gdc c2341011GdcFl1;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(this.d);
        if (liveLocalLifeViewModelLIZ != null && (c2341011GdcFl1 = liveLocalLifeViewModelLIZ.fl1()) != null) {
            c2341011GdcFl1.LIZJ = false;
        }
        C2342921Ggh c2342921Ggh = this.e;
        if (c2342921Ggh != null) {
            c2342921Ggh.LJ(str);
        }
        C1GFV.b.LIZ = false;
        this.f = C1GM9.LIZIZ;
        C1907590zdC c1907590zdC = this.o;
        if (c1907590zdC != null) {
            c1907590zdC.LIZJ();
        }
        this.o = null;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C857530Xdk.LIZ(this.d);
        if (liveLocalLifeViewModelLIZ2 != null && liveLocalLifeViewModelLIZ2.gl1() != null) {
            IRoomState value = this.c.getValue();
            LiveLocalLifeUtil.LJ();
            C19FC.LIZ.LIZIZ("close", value, null);
        }
    }

    @Override // X.InterfaceC2340611Gcy
    public final void LJII(C2343341GhN cardData) {
        String strLJI;
        C2343151Gh4 c2343151Gh4LIZ;
        C2343151Gh4 c2343151Gh4LIZ2;
        String strLJI2;
        String strLJI3;
        long j;
        C1GM6 c1gm6;
        C2343151Gh4 c2343151Gh4LIZ3;
        C2343151Gh4 c2343151Gh4LIZ4;
        int iIntValue;
        C2343451GhY c2343451GhYLIZIZ;
        Integer numLIZ;
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        IRoomState value = this.c.getValue();
        if (value != null && !value.isPortrait()) {
            C2343131Gh2.LJIIL("203");
            return;
        }
        C1GM8 c1gm8 = cardData.LIZ;
        if (c1gm8 instanceof C1GM9) {
            if (this.f instanceof C1GM6) {
                LJIIZILJ();
                TransmitHandler transmitHandler = this.g;
                RunnableC2343381GhR runnableC2343381GhR = this.n;
                C2341331Ge8 c2341331Ge8 = this.j;
                if (c2341331Ge8 != null && (c2343451GhYLIZIZ = c2341331Ge8.LIZIZ()) != null && (numLIZ = c2343451GhYLIZIZ.LIZ()) != null) {
                    iIntValue = numLIZ.intValue();
                } else {
                    iIntValue = 3;
                }
                transmitHandler.postDelayed(runnableC2343381GhR, iIntValue * 1000);
            }
            QmiHandler.removeCallbacks2(this.g, this.f4901m);
            C2343131Gh2.LJIIL("204");
            return;
        }
        if (!(c1gm8 instanceof C1GM6)) {
            return;
        }
        C2341331Ge8 c2341331Ge82 = cardData.LIZIZ;
        long j2 = cardData.LIZLLL;
        long j3 = cardData.LJIIIIZZ;
        String str = cardData.LJII;
        C1907590zdC c1907590zdC = this.o;
        if (c1907590zdC != null) {
            c1907590zdC.LIZJ();
        }
        String strLJI4 = null;
        this.o = null;
        this.q = j3;
        this.r = j2;
        this.s = str;
        if (this.f instanceof C1GM6) {
            C2341331Ge8 c2341331Ge83 = this.i;
            if (c2341331Ge83 != null && (c2343151Gh4LIZ2 = c2341331Ge83.LIZ()) != null && (strLJI2 = c2343151Gh4LIZ2.LJI()) != null && C2340461Gcj.LIZJ(strLJI2)) {
                C2341331Ge8 c2341331Ge84 = this.i;
                if (c2341331Ge84 != null && (c2343151Gh4LIZ4 = c2341331Ge84.LIZ()) != null) {
                    strLJI3 = c2343151Gh4LIZ4.LJI();
                } else {
                    strLJI3 = null;
                }
                if (c2341331Ge82 != null && (c2343151Gh4LIZ3 = c2341331Ge82.LIZ()) != null) {
                    strLJI4 = c2343151Gh4LIZ3.LJI();
                }
                if (Intrinsics.areEqual(strLJI3, strLJI4)) {
                    QmiHandler.removeCallbacks2(this.g, this.f4901m);
                    LJIIZILJ();
                    this.j = c2341331Ge82;
                    LJIJI();
                    C2342921Ggh c2342921Ggh = this.e;
                    if (c2342921Ggh != null) {
                        c2342921Ggh.LIZ(c2341331Ge82, 2);
                    }
                    this.i = this.j;
                    TransmitHandler transmitHandler2 = this.g;
                    RunnableC2343361GhP runnableC2343361GhP = this.f4901m;
                    C1GM8 c1gm82 = this.f;
                    if ((c1gm82 instanceof C1GM6) && (c1gm6 = (C1GM6) c1gm82) != null) {
                        j = c1gm6.LIZIZ;
                    } else {
                        j = 0;
                    }
                    transmitHandler2.postDelayed(runnableC2343361GhP, j);
                    return;
                }
            }
            LJIIZILJ();
            this.b.requestDismiss(this);
            LJIJ("change_card");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("type", "anchor_change");
            C2341331Ge8 c2341331Ge85 = this.j;
            if (c2341331Ge85 == null || (c2343151Gh4LIZ = c2341331Ge85.LIZ()) == null || (strLJI = c2343151Gh4LIZ.LJI()) == null) {
                strLJI = "";
            }
            linkedHashMap.put("card_id", strLJI);
            C2322381Fof.LIZ("card_dismiss", linkedHashMap);
            LJIJJ(1, c1gm8, c2341331Ge82, cardData);
            return;
        }
        LJIJJ(0, c1gm8, c2341331Ge82, cardData);
    }

    @Override // X.InterfaceC2238801Cd9
    public final void sendLogger(String eventName, Map<String, String> logExtra) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        ILivePreviewBusinessBridge iLivePreviewBusinessBridge = this.k;
        if (iLivePreviewBusinessBridge != null) {
            iLivePreviewBusinessBridge.sendLogger(eventName, logExtra);
        }
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.1GhP] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.1GhR] */
    public C2342911Ggg(Context context, InterfaceC2344361Gj1 handler, BehaviorSubject<IRoomState> roomStateSubject, String uniqueKey) {
        C2341011Gdc c2341011GdcFl1;
        C2343341GhN c2343341GhN;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(roomStateSubject, "roomStateSubject");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        this.a = context;
        this.b = handler;
        this.c = roomStateSubject;
        this.d = uniqueKey;
        this.f = C1GM8.LIZ;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LiveLocalLifeBottomRightWidget_<init>_uiHandler");
        this.g = transmitHandler;
        this.f4901m = new Runnable() { // from class: X.1GhP
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String strLJI;
                C2343151Gh4 c2343151Gh4LIZ;
                C2342911Ggg c2342911Ggg = this.a;
                if (c2342911Ggg.f instanceof C1GM6) {
                    c2342911Ggg.b.requestDismiss(c2342911Ggg);
                    this.a.LJIJ("time_out");
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    C2342911Ggg c2342911Ggg2 = this.a;
                    linkedHashMap.put("type", "auto_dismiss");
                    C2341331Ge8 c2341331Ge8 = c2342911Ggg2.j;
                    if (c2341331Ge8 == null || (c2343151Gh4LIZ = c2341331Ge8.LIZ()) == null || (strLJI = c2343151Gh4LIZ.LJI()) == null) {
                        strLJI = "";
                    }
                    linkedHashMap.put("card_id", strLJI);
                    C2322381Fof.LIZ("card_dismiss", linkedHashMap);
                }
            }
        };
        this.n = new Runnable() { // from class: X.1GhR
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String strLJI;
                C2343151Gh4 c2343151Gh4LIZ;
                C2342911Ggg c2342911Ggg = this.a;
                c2342911Ggg.b.requestDismiss(c2342911Ggg);
                this.a.LJIJ("cancel");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                C2342911Ggg c2342911Ggg2 = this.a;
                linkedHashMap.put("type", "anchor_dismiss");
                C2341331Ge8 c2341331Ge8 = c2342911Ggg2.j;
                if (c2341331Ge8 == null || (c2343151Gh4LIZ = c2341331Ge8.LIZ()) == null || (strLJI = c2343151Gh4LIZ.LJI()) == null) {
                    strLJI = "";
                }
                linkedHashMap.put("card_id", strLJI);
                C2322381Fof.LIZ("card_dismiss", linkedHashMap);
            }
        };
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(uniqueKey);
        if (liveLocalLifeViewModelLIZ != null && (c2341011GdcFl1 = liveLocalLifeViewModelLIZ.fl1()) != null && (c2343341GhN = c2341011GdcFl1.LJIIIIZZ) != null) {
            long j = c2343341GhN.LJIIIIZZ;
            this.p = jElapsedRealtime - j;
            this.r = c2343341GhN.LIZLLL;
            this.q = j;
            this.s = c2343341GhN.LJII;
        }
    }

    public final void LJIJJ(int i, C1GM8 c1gm8, C2341331Ge8 c2341331Ge8, C2343341GhN c2343341GhN) {
        String strLJI;
        C2342921Ggh c2343091Ggy;
        C2343151Gh4 c2343151Gh4LIZ;
        long j;
        String str;
        C2343151Gh4 c2343151Gh4LIZ2;
        String strLJI2;
        C1GM6 c1gm6;
        C2341011Gdc c2341011GdcFl1;
        String strLJI3;
        C2343151Gh4 c2343151Gh4LIZ3;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ;
        MutableLiveData<C1FAQ> mutableLiveData;
        C1FAQ value;
        if (!(c1gm8 instanceof C1GM9)) {
            QmiHandler.removeCallbacks2(this.g, this.f4901m);
            LJIIZILJ();
            this.j = c2341331Ge8;
            C2342921Ggh c2342921Ggh = this.e;
            if (c2342921Ggh != null) {
                c2342921Ggh.release();
            }
            boolean z = false;
            if (C01JS.LIZ() && (liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(this.d)) != null && (mutableLiveData = liveLocalLifeViewModelLIZ.h) != null && (value = mutableLiveData.getValue()) != null && value.LIZLLL != null && LiveLocalLifeDSLEngine.LIZIZ("live_life_expound_card", null)) {
                z = true;
            }
            String str2 = "";
            if (z) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("type", "dsl");
                C2341331Ge8 c2341331Ge82 = c2343341GhN.LIZIZ;
                if (c2341331Ge82 == null || (c2343151Gh4LIZ3 = c2341331Ge82.LIZ()) == null || (strLJI3 = c2343151Gh4LIZ3.LJI()) == null) {
                    strLJI3 = "";
                }
                linkedHashMap.put("card_id", strLJI3);
                C2322381Fof.LIZ("card_create", linkedHashMap);
                String str3 = this.d;
                Context context = this.a;
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                c2343091Ggy = new C2342931Ggi(str3, (Activity) context, c2343341GhN, this.c.getValue(), new InterfaceC2238221CcD() { // from class: X.1GhV
                    @Override // X.InterfaceC2238221CcD
                    public final void LIZ() {
                        String strLJI4;
                        C2343151Gh4 c2343151Gh4LIZ4;
                        C2342911Ggg c2342911Ggg = this.LIZ;
                        c2342911Ggg.b.requestDismiss(c2342911Ggg);
                        this.LIZ.LJIJ("user_close");
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        C2342911Ggg c2342911Ggg2 = this.LIZ;
                        linkedHashMap2.put("type", "user_dismiss");
                        C2341331Ge8 c2341331Ge83 = c2342911Ggg2.j;
                        if (c2341331Ge83 == null || (c2343151Gh4LIZ4 = c2341331Ge83.LIZ()) == null || (strLJI4 = c2343151Gh4LIZ4.LJI()) == null) {
                            strLJI4 = "";
                        }
                        linkedHashMap2.put("card_id", strLJI4);
                        C2322381Fof.LIZ("card_dismiss", linkedHashMap2);
                        this.LIZ.LJIIZILJ();
                    }
                }, this);
            } else {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put("type", "native");
                C2341331Ge8 c2341331Ge83 = c2343341GhN.LIZIZ;
                if (c2341331Ge83 == null || (c2343151Gh4LIZ = c2341331Ge83.LIZ()) == null || (strLJI = c2343151Gh4LIZ.LJI()) == null) {
                    strLJI = "";
                }
                linkedHashMap2.put("card_id", strLJI);
                C2322381Fof.LIZ("card_create", linkedHashMap2);
                String str4 = this.d;
                Context context2 = this.a;
                Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
                c2343091Ggy = new C2343091Ggy(str4, (Activity) context2, c2343341GhN, this.c.getValue(), new InterfaceC2238221CcD() { // from class: X.1GhU
                    @Override // X.InterfaceC2238221CcD
                    public final void LIZ() {
                        String strLJI4;
                        C2343151Gh4 c2343151Gh4LIZ4;
                        C2342911Ggg c2342911Ggg = this.LIZ;
                        c2342911Ggg.b.requestDismiss(c2342911Ggg);
                        this.LIZ.LJIJ("user_close");
                        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                        C2342911Ggg c2342911Ggg2 = this.LIZ;
                        linkedHashMap3.put("type", "user_dismiss");
                        C2341331Ge8 c2341331Ge84 = c2342911Ggg2.j;
                        if (c2341331Ge84 == null || (c2343151Gh4LIZ4 = c2341331Ge84.LIZ()) == null || (strLJI4 = c2343151Gh4LIZ4.LJI()) == null) {
                            strLJI4 = "";
                        }
                        linkedHashMap3.put("card_id", strLJI4);
                        C2322381Fof.LIZ("card_dismiss", linkedHashMap3);
                        this.LIZ.LJIIZILJ();
                    }
                }, this);
            }
            this.e = c2343091Ggy;
            LJIJI();
            this.f = c1gm8;
            if (!this.h) {
                this.b.LIZIZ(this, C1614906Dw.LIZ);
            }
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C857530Xdk.LIZ(this.d);
            if (liveLocalLifeViewModelLIZ2 != null && (c2341011GdcFl1 = liveLocalLifeViewModelLIZ2.fl1()) != null) {
                c2341011GdcFl1.LIZJ = true;
            }
            this.b.requestShow(this);
            C2342921Ggh c2342921Ggh2 = this.e;
            if (c2342921Ggh2 != null) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                c2342921Ggh2.f = jElapsedRealtime;
                if (C2340801GdH.LIZIZ) {
                    c2342921Ggh2.g = jElapsedRealtime;
                }
                MsgCenter msgCenter = MsgCenter.a;
                MsgCenter.LJI(c2342921Ggh2.i);
                c2342921Ggh2.LJIL();
            }
            C1GFV.b.LIZ = true;
            this.i = this.j;
            TransmitHandler transmitHandler = this.g;
            RunnableC2343361GhP runnableC2343361GhP = this.f4901m;
            C1GM8 c1gm82 = this.f;
            if ((c1gm82 instanceof C1GM6) && (c1gm6 = (C1GM6) c1gm82) != null) {
                j = c1gm6.LIZIZ;
            } else {
                j = 0;
            }
            transmitHandler.postDelayed(runnableC2343361GhP, j);
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            if (i == 1) {
                str = "change";
            } else {
                str = "newcard";
            }
            linkedHashMap3.put("type", str);
            C2341331Ge8 c2341331Ge84 = this.j;
            if (c2341331Ge84 != null && (c2343151Gh4LIZ2 = c2341331Ge84.LIZ()) != null && (strLJI2 = c2343151Gh4LIZ2.LJI()) != null) {
                str2 = strLJI2;
            }
            linkedHashMap3.put("card_id", str2);
            C2322381Fof.LIZ("card_show", linkedHashMap3);
        }
    }
}
