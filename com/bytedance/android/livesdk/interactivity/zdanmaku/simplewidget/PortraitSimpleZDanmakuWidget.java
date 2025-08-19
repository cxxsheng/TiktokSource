package com.bytedance.android.livesdk.interactivity.zdanmaku.simplewidget;

import X.AbstractC1600940reb;
import X.AbstractC1601670rfm;
import X.AnonymousClass0692;
import X.C07TA;
import X.C07TG;
import X.C1408690meW;
import X.C1486130ofQ;
import X.C1503405np;
import X.C1577360r2Z;
import X.C1577510r2o;
import X.C1598590rao;
import X.C1598660rav;
import X.C1599510rcI;
import X.C1600630re6;
import X.C1600670reA;
import X.C1600810reO;
import X.C1600820reP;
import X.C1600870reU;
import X.C1600910reY;
import X.C1600920reZ;
import X.C1601020rej;
import X.C1601800rfz;
import X.C1602310rgo;
import X.C1606010rmm;
import X.C1621630sBy;
import X.C1906807Sd;
import X.C1950107dg;
import X.C637200OsF;
import X.C922050Zzc;
import X.InterfaceC1144304Sw;
import X.InterfaceC1594020rTR;
import X.InterfaceC1598220raD;
import X.InterfaceC1601310rfC;
import X.RunnableC1601820rg1;
import X.RunnableC1601850rg4;
import Y.AConsumerS119S0100000_32;
import Y.AObjectS43S0110000_32;
import android.os.AsyncTask;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.base.model.message.ICommonChatMessage;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomRecyclableWidget;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.interactivity.barrage.view.StrokeColorTextView;
import com.bytedance.android.livesdk.interactivity.barrage.widget.BarrageWidgetContext;
import com.bytedance.android.livesdk.interactivity.utils.DanmakuCacheProviders;
import com.bytedance.android.livesdk.interactivity.zdanmaku.attributes.Colorful;
import com.bytedance.android.livesdk.interactivity.zdanmaku.attributes.DanmakuType;
import com.bytedance.android.livesdk.interactivity.zdanmaku.simplewidget.settingmanager.SimpleSettingManager;
import com.bytedance.android.livesdk.preview.merge.IPreviewClientComponentKey;
import com.bytedance.android.livesdk.preview.merge.IPreviewDynamicWidget;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.live.artist.core.CoreEngine;
import com.bytedance.live.artist.render.RenderEntity;
import com.bytedance.live.zdanmaku.render.canvas.RenderEngineView;
import com.bytedance.live.zdanmaku.render.canvas.template.SnapType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.delegate.hook.AsyncTaskHook;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS58S0100100_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class PortraitSimpleZDanmakuWidget extends MiddlewareRoomRecyclableWidget implements InterfaceC1598220raD, IPreviewDynamicWidget {
    public RenderEngineView a;
    public C1600670reA b;
    public C1601800rfz<C1600910reY> c;
    public C1600870reU d;
    public PortraitSimpleZDanmakuPresenter e;
    public BarrageWidgetContext f;
    public final CompositeDisposable g;
    public Disposable h;
    public Room i;
    public boolean j;
    public boolean k;
    public final C1598660rav l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f6668m;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3ea4;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    public final /* synthetic */ String getLogTag() {
        return getClass().getName();
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    public final /* synthetic */ void logThrowable(Throwable th) {
        ALogger.stacktrace(6, getLogTag(), th.getStackTrace());
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1598220raD
    public final C1600670reA dz0() {
        return this.b;
    }

    @Override // X.InterfaceC1598220raD
    public final boolean fg() {
        return this.k;
    }

    @Override // X.InterfaceC1598220raD
    public final Room getRoom() {
        return this.i;
    }

    @Override // com.bytedance.android.livesdk.preview.merge.IPreviewDynamicWidget
    public final String getPreviewClientComponentKey() {
        IPreviewClientComponentKey.INSTANCE.getClass();
        return IPreviewClientComponentKey.LJIIZILJ;
    }

    @Override // X.InterfaceC1598220raD
    public final int LLIIJI() {
        C1601800rfz<C1600910reY> c1601800rfz = this.c;
        if (c1601800rfz != null) {
            return c1601800rfz.LIZJ();
        }
        return 0;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget
    public final void onMergeUnLoad() {
        super.onMergeUnLoad();
        if (!C637200OsF.LIZ()) {
            return;
        }
        C1601800rfz<C1600910reY> c1601800rfz = this.c;
        if (c1601800rfz != null) {
            c1601800rfz.LJ();
        }
        this.c = null;
        this.d = null;
        this.j = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0034  */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0rav] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PortraitSimpleZDanmakuWidget() {
        /*
            r3 = this;
            r3.<init>()
            com.bytedance.android.livesdk.sharedpref.PluginProperty<java.lang.Integer> r0 = com.bytedance.android.livesdk.interactivity.zdanmaku.simplewidget.settingmanager.SimpleSettingManager.LIZ
            X.0rgo r2 = com.bytedance.android.livesdk.interactivity.zdanmaku.simplewidget.settingmanager.SimpleSettingManager.LIZIZ()
            com.bytedance.live.zdanmaku.render.canvas.RenderEngineView r0 = r3.a
            if (r0 == 0) goto L34
            int r0 = r0.getWidth()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            int r0 = r1.intValue()
            if (r0 <= 0) goto L34
            int r0 = r1.intValue()
        L1f:
            X.0reA r0 = com.bytedance.android.livesdk.interactivity.zdanmaku.simplewidget.settingmanager.SimpleSettingManager.LIZ(r2, r0)
            r3.b = r0
            io.reactivex.disposables.CompositeDisposable r0 = new io.reactivex.disposables.CompositeDisposable
            r0.<init>()
            r3.g = r0
            X.0rav r0 = new X.0rav
            r0.<init>()
            r3.l = r0
            return
        L34:
            int r0 = X.C1621630sBy.LJJI()
            goto L1f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.zdanmaku.simplewidget.PortraitSimpleZDanmakuWidget.<init>():void");
    }

    @Override // X.InterfaceC1598220raD
    public final boolean isEnablePreviewDanmaku() {
        RoomAuthStatus roomAuthStatus;
        Room room = this.i;
        if (room == null) {
            DataCenter dataCenter = this.dataCenter;
            room = null;
            if (dataCenter != null) {
                room = (Room) dataCenter.get("data_room", (String) null);
            }
        }
        if ((room == null || (roomAuthStatus = room.getRoomAuthStatus()) == null || roomAuthStatus.isEnablePreviewDanmaku()) && this.b.LIZ) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1598220raD
    public final void sC() {
        CoreEngine coreEngine;
        C1601800rfz<C1600910reY> c1601800rfz;
        C1601800rfz<C1600910reY> c1601800rfz2 = this.c;
        if (c1601800rfz2 != null && (coreEngine = c1601800rfz2.LIZIZ) != null && coreEngine.LJFF && !c1601800rfz2.LJI.LIZ() && (c1601800rfz = this.c) != null) {
            c1601800rfz.ia(new RunnableC1601850rg4(c1601800rfz));
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        Integer numValueOf;
        super.onResume();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PortraitSimpleZDanmakuWidget.startDanmaku, widget.hashCode: ");
        sb.append(hashCode());
        sb.append(", room.hashCode: ");
        Room room = this.i;
        Long lValueOf = null;
        if (room != null) {
            numValueOf = Integer.valueOf(room.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", roomId: ");
        Room room2 = this.i;
        if (room2 != null) {
            lValueOf = Long.valueOf(room2.getId());
        }
        sb.append(lValueOf);
        C637200OsF.LIZJ(StringBuilderCache.release(sb));
        C1600870reU c1600870reU = this.d;
        if (c1600870reU != null) {
            c1600870reU.LIZ();
        }
        PortraitSimpleZDanmakuPresenter portraitSimpleZDanmakuPresenter = this.e;
        if (portraitSimpleZDanmakuPresenter != null) {
            portraitSimpleZDanmakuPresenter.LJJJLL();
        }
        C922050Zzc unRecyclableData = getUnRecyclableData();
        if (unRecyclableData != null) {
            unRecyclableData.LJIJJ = false;
        }
        this.k = true;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        Integer numValueOf;
        Long lValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PortraitSimpleZDanmakuWidget.onUnload, widget.hashCode: ");
        sb.append(hashCode());
        sb.append(", room.hashCode: ");
        Room room = this.i;
        if (room != null) {
            numValueOf = Integer.valueOf(room.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", roomId: ");
        Room room2 = this.i;
        if (room2 != null) {
            lValueOf = Long.valueOf(room2.getId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        C637200OsF.LIZJ(StringBuilderCache.release(sb));
        if (!C637200OsF.LIZ()) {
            C1601800rfz<C1600910reY> c1601800rfz = this.c;
            if (c1601800rfz != null) {
                c1601800rfz.LJ();
            }
            this.c = null;
            this.d = null;
            this.j = false;
        }
        PortraitSimpleZDanmakuPresenter portraitSimpleZDanmakuPresenter = this.e;
        if (portraitSimpleZDanmakuPresenter != null) {
            portraitSimpleZDanmakuPresenter.detachView();
        }
        this.e = null;
        this.g.clear();
        Disposable disposable = this.h;
        if (disposable != null) {
            disposable.dispose();
        }
        this.h = null;
        C922050Zzc unRecyclableData = getUnRecyclableData();
        if (unRecyclableData != null) {
            unRecyclableData.LJIJJ = false;
        }
        this.f6668m = false;
        this.k = false;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        Integer numValueOf;
        Long lValueOf;
        CoreEngine coreEngine;
        C1601800rfz<C1600910reY> c1601800rfz;
        super.onPause();
        StringBuilder sb = new StringBuilder("PortraitSimpleZDanmakuWidget.stopDanmaku, widget.hashCode: ");
        sb.append(hashCode());
        sb.append(", room.hashCode: ");
        Room room = this.i;
        if (room != null) {
            numValueOf = Integer.valueOf(room.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", roomId: ");
        Room room2 = this.i;
        if (room2 != null) {
            lValueOf = Long.valueOf(room2.getId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        C637200OsF.LIZJ(sb.toString());
        PortraitSimpleZDanmakuPresenter portraitSimpleZDanmakuPresenter = this.e;
        if (portraitSimpleZDanmakuPresenter != null) {
            portraitSimpleZDanmakuPresenter.LJJJLZIJ();
        }
        try {
            if (new SSettingKey<Boolean>() { // from class: X.0Oqk
                {
                    Boolean bool = Boolean.TRUE;
                }
            }.getValue().booleanValue()) {
                C1601800rfz<C1600910reY> c1601800rfz2 = this.c;
                if (c1601800rfz2 != null && (coreEngine = c1601800rfz2.LIZIZ) != null && coreEngine.LJFF && !c1601800rfz2.LJI.LIZ() && (c1601800rfz = this.c) != null) {
                    c1601800rfz.LIZIZ();
                }
            } else {
                C1601800rfz<C1600910reY> c1601800rfz3 = this.c;
                if (c1601800rfz3 != null) {
                    c1601800rfz3.LIZIZ();
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.int.zd.simplewidget.PortraitSimpleZDanmakuWidget", "stopDanmaku", "java/lang/Throwable", ProfileManager.VERSION);
            C637200OsF.LIZIZ("stopDanmaku error: " + th.getMessage());
        }
        C1600870reU c1600870reU = this.d;
        if (c1600870reU != null) {
            c1600870reU.LIZ();
        }
        Disposable disposable = this.h;
        if (disposable != null) {
            disposable.dispose();
        }
        this.h = null;
        C922050Zzc unRecyclableData = getUnRecyclableData();
        if (unRecyclableData != null) {
            unRecyclableData.LJIJJ = false;
        }
        this.k = false;
    }

    @Override // X.InterfaceC1598220raD
    public final void r31() {
        Integer numValueOf;
        if (!this.j) {
            RenderEngineView renderEngineView = this.a;
            if (renderEngineView == null) {
                C637200OsF.LIZIZ("renderEngineView is null");
                return;
            }
            Ig(renderEngineView);
        }
        Disposable disposable = this.h;
        if (disposable == null || disposable.isDisposed()) {
            PortraitSimpleZDanmakuPresenter portraitSimpleZDanmakuPresenter = this.e;
            if (portraitSimpleZDanmakuPresenter != null && portraitSimpleZDanmakuPresenter.LJJJJZ()) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PortraitSimpleZDanmakuWidget.startDanmakuValidTimer, widget.hashCode: ");
            sb.append(hashCode());
            sb.append(", room.hashCode: ");
            Room room = this.i;
            Long lValueOf = null;
            if (room != null) {
                numValueOf = Integer.valueOf(room.hashCode());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(", roomId: ");
            Room room2 = this.i;
            if (room2 != null) {
                lValueOf = Long.valueOf(room2.getId());
            }
            sb.append(lValueOf);
            C637200OsF.LIZJ(StringBuilderCache.release(sb));
            long jLIZJ = AnonymousClass0692.LIZ().LIZJ();
            Disposable disposable2 = this.h;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            this.h = Observable.interval(jLIZJ, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS58S0100100_32(this, jLIZJ, 36), 410));
        }
    }

    /* JADX WARN: Type inference failed for: r0v22, types: [X.0rem] */
    /* JADX WARN: Type inference failed for: r1v9, types: [X.0rel] */
    public final void Ig(RenderEngineView renderEngineView) {
        Integer numValueOf;
        final View view;
        C1601800rfz<C1600910reY> c1601800rfz;
        if (this.j) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initDanmakuPlayer, widget.hashCode: ");
        sb.append(hashCode());
        sb.append(", room.hashCode: ");
        Room room = this.i;
        Long lValueOf = null;
        if (room != null) {
            numValueOf = Integer.valueOf(room.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", roomId: ");
        Room room2 = this.i;
        if (room2 != null) {
            lValueOf = Long.valueOf(room2.getId());
        }
        sb.append(lValueOf);
        C637200OsF.LIZJ(StringBuilderCache.release(sb));
        this.j = true;
        C1600870reU c1600870reU = new C1600870reU(this.b);
        this.d = c1600870reU;
        InterfaceC1601310rfC<C1600910reY> interfaceC1601310rfC = new InterfaceC1601310rfC<C1600910reY>() { // from class: X.0rev
            @Override // X.InterfaceC1601310rfC
            public final C1600910reY LIZ() {
                return new C1600910reY();
            }
        };
        C1600820reP c1600820reP = new C1600820reP();
        c1600820reP.LIZ(C1950107dg.class, InterfaceC1594020rTR.class);
        c1600820reP.LIZ(C1906807Sd.class, InterfaceC1594020rTR.class);
        c1600820reP.LIZ(C07TG.class, InterfaceC1594020rTR.class);
        c1600820reP.LIZ(C07TA.class, InterfaceC1594020rTR.class);
        c1600820reP.LIZ(C1577510r2o.class, InterfaceC1594020rTR.class);
        c1600820reP.LIZ(C1577360r2Z.class, InterfaceC1594020rTR.class);
        C1600630re6 c1600630re6 = new C1600630re6();
        if (new SSettingKey<Boolean>() { // from class: X.0OmS
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            Object value = DanmakuCacheProviders.LIZJ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            view = (View) value;
        } else {
            Object value2 = DanmakuCacheProviders.LIZIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            view = (View) value2;
        }
        final ?? r1 = new InterfaceC1144304Sw() { // from class: X.0rel
            @Override // X.InterfaceC1144304Sw
            public final Object get() {
                return this.LIZ.b;
            }
        };
        final ?? r0 = new InterfaceC1144304Sw() { // from class: X.0rem
            @Override // X.InterfaceC1144304Sw
            public final Object get() {
                return this.LIZ.f;
            }
        };
        c1600630re6.LIZIZ(InterfaceC1594020rTR.class, new AbstractC1601670rfm<InterfaceC1594020rTR>(view, r1, r0) { // from class: X.0rdB
            public final InterfaceC1144304Sw<C1600670reA> LIZ;
            public final InterfaceC1144304Sw<BarrageWidgetContext> LIZIZ;
            public final C1600070rdC LIZJ;

            @Override // X.AbstractC1601670rfm
            public final List LIZIZ(InterfaceC1594020rTR data) {
                Intrinsics.checkNotNullParameter(data, "data");
                return CollectionsKt__CollectionsJVMKt.listOf(new C1601640rfj(data, this.LIZJ));
            }

            @Override // X.AbstractC1601670rfm
            public final void LIZ(RenderEntity entity, InterfaceC1594020rTR interfaceC1594020rTR) {
                ICommonChatMessage iCommonChatMessage;
                long jStartSendTime;
                long httpSuccessTimestamps;
                boolean zIsSelfClickSend;
                ICommonChatMessage iCommonChatMessage2;
                ICommonChatMessage iCommonChatMessage3;
                ICommonChatMessage iCommonChatMessage4;
                BarrageWidgetContext barrageWidgetContext;
                C1599510rcI value3;
                InterfaceC1594020rTR data = interfaceC1594020rTR;
                Intrinsics.checkNotNullParameter(entity, "entity");
                Intrinsics.checkNotNullParameter(data, "data");
                entity.LIZIZ(DanmakuType.Chat);
                entity.LIZ(C1598830rbC.class, new C1598830rbC(data.getMessageId()));
                if (data.LJII()) {
                    entity.LIZIZ(Colorful.Multi);
                }
                InterfaceC1144304Sw<BarrageWidgetContext> interfaceC1144304Sw = this.LIZIZ;
                if (interfaceC1144304Sw != null && (barrageWidgetContext = interfaceC1144304Sw.get()) != null && (value3 = barrageWidgetContext.al1().getValue()) != null) {
                    entity.LIZ(C1599510rcI.class, value3);
                }
                if (data instanceof InterfaceC1598910rbK) {
                    entity.LIZ(C1598900rbJ.class, new C1598900rbJ((InterfaceC1598910rbK) data));
                }
                IBaseLiveMessage message = data.getMessage();
                long danmakuReceiveTime = 0;
                if (message.isInsert() && message.getHttpSendTime() > 0 && message.getReceiveTime() > message.getHttpSendTime()) {
                    String strLIZ = C1578240r3z.LIZ(message);
                    long httpSendTime = message.getHttpSendTime();
                    long receiveTime = message.getReceiveTime();
                    boolean z = message instanceof ICommonChatMessage;
                    if (z && (iCommonChatMessage4 = (ICommonChatMessage) message) != null) {
                        jStartSendTime = iCommonChatMessage4.startSendTime();
                    } else {
                        jStartSendTime = 0;
                    }
                    if (z && (iCommonChatMessage3 = (ICommonChatMessage) message) != null) {
                        httpSuccessTimestamps = iCommonChatMessage3.getHttpSuccessTimestamps();
                    } else {
                        httpSuccessTimestamps = 0;
                    }
                    String messageMethod = message.getMessageMethod();
                    Intrinsics.checkNotNullExpressionValue(messageMethod, "getMessageMethod(...)");
                    if (z && (iCommonChatMessage2 = (ICommonChatMessage) message) != null) {
                        zIsSelfClickSend = iCommonChatMessage2.isSelfClickSend();
                    } else {
                        zIsSelfClickSend = false;
                    }
                    entity.LIZ(C1594010rTQ.class, new C1594010rTQ(strLIZ, httpSendTime, receiveTime, zIsSelfClickSend, jStartSendTime, httpSuccessTimestamps, messageMethod));
                }
                long receiveTime2 = message.getReceiveTime();
                long consumeTime = message.getConsumeTime();
                if ((message instanceof ICommonChatMessage) && (iCommonChatMessage = (ICommonChatMessage) message) != null) {
                    danmakuReceiveTime = iCommonChatMessage.getDanmakuReceiveTime();
                }
                entity.LIZ(C1598680rax.class, new C1598680rax(receiveTime2, consumeTime, danmakuReceiveTime));
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [X.0rdC] */
            {
                Intrinsics.checkNotNullParameter(view, "templateView");
                Intrinsics.checkNotNullParameter(r1, "danmakuSettingConfigSupplier");
                this.LIZ = r1;
                this.LIZIZ = r0;
                this.LIZJ = new AbstractC1601810rg0<InterfaceC1594020rTR, View>(view, r1) { // from class: X.0rdC
                    public final InterfaceC1144304Sw<C1600670reA> LJ;
                    public final StrokeColorTextView LJFF;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(view, DanmakuCacheProviders.LIZ, SnapType.Bitmap, 8);
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(r1, "danmakuSettingConfigSupplier");
                        this.LJ = r1;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._13c_res_0x7f0ab65f);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                        this.LJFF = (StrokeColorTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    }

                    @Override // X.InterfaceC1601690rfo
                    public final void LIZIZ(RenderEntity entity, Object obj) {
                        InterfaceC1594020rTR data = (InterfaceC1594020rTR) obj;
                        Intrinsics.checkNotNullParameter(data, "data");
                        Intrinsics.checkNotNullParameter(entity, "entity");
                        C1600670reA c1600670reA = this.LJ.get();
                        Intrinsics.checkNotNullExpressionValue(c1600670reA, "get(...)");
                        C1600670reA c1600670reA2 = c1600670reA;
                        boolean zIsSelfSendFake = data.isSelfSendFake();
                        List<String> listLIZJ = data.LIZJ();
                        if (listLIZJ == null) {
                            listLIZJ = CollectionsKt__CollectionsKt.emptyList();
                        }
                        int iLJI = data.LJI();
                        if (data.LJII() && listLIZJ.size() > 1) {
                            this.LJFF.LJIJJLI(C1593990rTO.LIZJ(listLIZJ.get(0)), C1593990rTO.LIZJ(listLIZJ.get(1)));
                        } else {
                            this.LJFF.setTextColor(iLJI);
                        }
                        C1600460rdp c1600460rdpLIZ = C1600320rdb.LIZ(data);
                        StrokeColorTextView strokeColorTextView = this.LJFF;
                        strokeColorTextView.LJIJJ(c1600460rdpLIZ.LIZ, c1600460rdpLIZ.LIZIZ);
                        float f = c1600460rdpLIZ.LIZ;
                        strokeColorTextView.setShadowLayer(f, f, f, c1600460rdpLIZ.LIZJ);
                        if (zIsSelfSendFake) {
                            LayoutParamExtensionsKt.LJIIJ(this.LJFF, (int) c1600670reA2.LIZLLL);
                            this.LJFF.setBackground(new C836370Wki(iLJI, null, 2));
                        } else {
                            this.LJFF.setBackground(null);
                        }
                        this.LJFF.setTextSize(0, c1600670reA2.LJIIIIZZ);
                        StrokeColorTextView strokeColorTextView2 = this.LJFF;
                        Boolean bool = C1593980rTN.LIZ;
                        data.isSelfSendFake();
                        strokeColorTextView2.setText(C1593980rTN.LIZIZ(data, c1600670reA2.LJIIIIZZ, false));
                    }
                };
            }
        });
        c1600630re6.LIZIZ = c1600820reP;
        Executor THREAD_POOL_EXECUTOR = AsyncTaskHook.delegateExecutor(AsyncTask.THREAD_POOL_EXECUTOR);
        Intrinsics.checkNotNullExpressionValue(THREAD_POOL_EXECUTOR, "THREAD_POOL_EXECUTOR");
        c1600630re6.LIZLLL = THREAD_POOL_EXECUTOR;
        c1600630re6.LIZ = new C1601020rej("SimplePortrait");
        Intrinsics.checkNotNull(renderEngineView, "null cannot be cast to non-null type com.bytedance.live.artist.render.RenderEngine");
        C1601800rfz<C1600910reY> c1601800rfzLIZ = c1600630re6.LIZ(renderEngineView, interfaceC1601310rfC, c1600870reU);
        this.c = c1601800rfzLIZ;
        c1601800rfzLIZ.LJI.LJII = this.l;
        if (C637200OsF.LIZ() && (c1601800rfz = this.c) != null) {
            c1601800rfz.LJI.LJI = 1;
        }
    }

    public final void Jg(C1600670reA newConfig) {
        InterfaceC1598220raD interfaceC1598220raD;
        InterfaceC1598220raD interfaceC1598220raD2;
        C1600670reA oldConfig = this.b;
        Kg(newConfig);
        C1600870reU c1600870reU = this.d;
        if (c1600870reU != null) {
            Intrinsics.checkNotNullParameter(newConfig, "newConfig");
            c1600870reU.LIZ = newConfig;
            C1600920reZ c1600920reZ = c1600870reU.LIZIZ;
            c1600920reZ.getClass();
            int i = c1600920reZ.LIZ.LIZJ;
            int i2 = newConfig.LIZJ;
            if (i2 >= i) {
                if (i2 > i) {
                    while (i < i2) {
                        AbstractC1600940reb abstractC1600940reb = (AbstractC1600940reb) CollectionsKt___CollectionsKt.getOrNull(c1600920reZ.LIZIZ, i);
                        if (abstractC1600940reb != null) {
                            abstractC1600940reb.LIZIZ = true;
                        } else {
                            c1600920reZ.LIZIZ.add(new C1600810reO(i, true, false, null));
                        }
                        i++;
                    }
                }
            } else {
                while (i2 < i) {
                    AbstractC1600940reb abstractC1600940reb2 = (AbstractC1600940reb) CollectionsKt___CollectionsKt.getOrNull(c1600920reZ.LIZIZ, i2);
                    if (abstractC1600940reb2 != null) {
                        abstractC1600940reb2.LIZIZ = false;
                    }
                    i2++;
                }
            }
            c1600920reZ.LIZ = newConfig;
        }
        PortraitSimpleZDanmakuPresenter portraitSimpleZDanmakuPresenter = this.e;
        if (portraitSimpleZDanmakuPresenter != null) {
            Intrinsics.checkNotNullParameter(oldConfig, "oldConfig");
            Intrinsics.checkNotNullParameter(newConfig, "newConfig");
            InterfaceC1598220raD interfaceC1598220raD3 = (InterfaceC1598220raD) portraitSimpleZDanmakuPresenter.getViewInterface();
            if (interfaceC1598220raD3 != null && !interfaceC1598220raD3.isEnablePreviewDanmaku()) {
                C637200OsF.LIZJ("danmaku is off, stop request history danmaku");
                Disposable disposable = portraitSimpleZDanmakuPresenter.d;
                if (disposable != null) {
                    disposable.dispose();
                }
                portraitSimpleZDanmakuPresenter.d = null;
                portraitSimpleZDanmakuPresenter.LJJJJLI();
                portraitSimpleZDanmakuPresenter.LJJJJLL(0);
            }
            Boolean value = C1408690meW.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            if (value.booleanValue() && !oldConfig.LIZ && newConfig.LIZ && (interfaceC1598220raD = (InterfaceC1598220raD) portraitSimpleZDanmakuPresenter.getViewInterface()) != null && interfaceC1598220raD.isEnablePreviewDanmaku() && (interfaceC1598220raD2 = (InterfaceC1598220raD) portraitSimpleZDanmakuPresenter.getViewInterface()) != null && interfaceC1598220raD2.fg()) {
                C637200OsF.LIZJ("danmaku is on, start request history danmaku");
                portraitSimpleZDanmakuPresenter.LJJJLIIL();
            }
        }
    }

    public final void Kg(C1600670reA c1600670reA) {
        C1599510rcI value;
        C1601800rfz<C1600910reY> c1601800rfz;
        CoreEngine coreEngine;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("widget.hashCode: ");
        sb.append(hashCode());
        sb.append(", setDanmakuConfig: ");
        sb.append(c1600670reA);
        C637200OsF.LIZJ(StringBuilderCache.release(sb));
        if (this.b.LJIIIIZZ != c1600670reA.LJIIIIZZ && (c1601800rfz = this.c) != null && (coreEngine = c1601800rfz.LIZIZ) != null && coreEngine.LJFF && !c1601800rfz.LJI.LIZ()) {
            AObjectS43S0110000_32 aObjectS43S0110000_32 = new AObjectS43S0110000_32(this, 1);
            PortraitSimpleZDanmakuPresenter portraitSimpleZDanmakuPresenter = this.e;
            if (portraitSimpleZDanmakuPresenter != null && portraitSimpleZDanmakuPresenter.LJJJJZ()) {
                C1601800rfz<C1600910reY> c1601800rfz2 = this.c;
                if (c1601800rfz2 != null) {
                    c1601800rfz2.ia(new RunnableC1601820rg1(c1601800rfz2, aObjectS43S0110000_32, AFLambdaS356S0000000_4.get$arr$(96)));
                }
            } else {
                C1601800rfz<C1600910reY> c1601800rfz3 = this.c;
                if (c1601800rfz3 != null) {
                    c1601800rfz3.ia(new RunnableC1601820rg1(c1601800rfz3, aObjectS43S0110000_32, AFLambdaS356S0000000_4.get$arr$(97)));
                }
            }
        }
        this.b = c1600670reA;
        if (c1600670reA.LIZ) {
            View view = this.contentView;
            if (view != null) {
                UtilityKotlinExtentionsKt.LJIL(view);
            }
        } else {
            View view2 = this.contentView;
            if (view2 != null) {
                UtilityKotlinExtentionsKt.LJIJJ(view2);
            }
            Disposable disposable = this.h;
            if (disposable != null) {
                disposable.dispose();
            }
            this.h = null;
        }
        BarrageWidgetContext barrageWidgetContext = this.f;
        if (barrageWidgetContext != null && (value = barrageWidgetContext.al1().getValue()) != null) {
            value.a = (int) ((c1600670reA.LJII / 100) * 255);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        Room room;
        Integer numValueOf;
        View viewFindViewById;
        boolean z;
        IHostContext iHostContextAppContext;
        DataCenter dataCenter = this.dataCenter;
        Long lValueOf = null;
        if (dataCenter != null) {
            room = (Room) dataCenter.get("data_room", (String) null);
        } else {
            room = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PortraitSimpleZDanmakuWidget.onInit, widget.hashCode: ");
        sb.append(hashCode());
        sb.append(", room.hashCode: ");
        if (room != null) {
            numValueOf = Integer.valueOf(room.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", roomId: ");
        if (room != null) {
            lValueOf = Long.valueOf(room.getId());
        }
        sb.append(lValueOf);
        C637200OsF.LIZJ(StringBuilderCache.release(sb));
        this.a = (RenderEngineView) findViewById(R.id.vzq);
        if (new SSettingKey<Boolean>() { // from class: X.0Om1
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue() && (viewFindViewById = findViewById(R.id.vzr)) != null) {
            C1486130ofQ c1486130ofQ = C1606010rmm.LIZIZ;
            if (c1486130ofQ != null && (iHostContextAppContext = c1486130ofQ.appContext()) != null && iHostContextAppContext.getTopSpaceHeight() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                LayoutParamExtensionsKt.LJIILJJIL(C1503405np.LIZ(C1621630sBy.LJI()) + UtilityKotlinExtentionsKt.LJIIJ(56), viewFindViewById);
            } else {
                LayoutParamExtensionsKt.LJIILJJIL(UtilityKotlinExtentionsKt.LJIIJ(56), viewFindViewById);
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        Room room;
        Integer numValueOf;
        Long lValueOf;
        int iLJJI;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            room = (Room) dataCenter.get("data_room", (String) null);
        } else {
            room = null;
        }
        this.i = room;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PortraitSimpleZDanmakuWidget.onLoad, widget.hashCode: ");
        sb.append(hashCode());
        sb.append(", room.hashCode: ");
        Room room2 = this.i;
        if (room2 != null) {
            numValueOf = Integer.valueOf(room2.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", roomId: ");
        Room room3 = this.i;
        if (room3 != null) {
            lValueOf = Long.valueOf(room3.getId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        C637200OsF.LIZJ(StringBuilderCache.release(sb));
        RenderEngineView renderEngineView = this.a;
        if (renderEngineView == null) {
            C637200OsF.LIZIZ("renderEngineView is null");
            return;
        }
        this.f = C1598590rao.LIZ(this.dataCenter, getRoomContext());
        PluginProperty<Integer> pluginProperty = SimpleSettingManager.LIZ;
        C1602310rgo c1602310rgoLIZIZ = SimpleSettingManager.LIZIZ();
        if (renderEngineView.getWidth() > 0) {
            iLJJI = renderEngineView.getWidth();
        } else {
            iLJJI = C1621630sBy.LJJI();
        }
        C1600670reA c1600670reALIZ = SimpleSettingManager.LIZ(c1602310rgoLIZIZ, iLJJI);
        if (C637200OsF.LIZ() && this.j) {
            C637200OsF.LIZJ("onLoad, player inited, on config change");
            Jg(c1600670reALIZ);
        } else {
            Kg(c1600670reALIZ);
        }
        PortraitSimpleZDanmakuPresenter portraitSimpleZDanmakuPresenter = new PortraitSimpleZDanmakuPresenter();
        this.e = portraitSimpleZDanmakuPresenter;
        portraitSimpleZDanmakuPresenter.attachView(this);
        RxUtilKt.LIZIZ(SimpleSettingManager.LIZLLL().subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 915), 410)), this.g);
        if (isEnablePreviewDanmaku() && !C637200OsF.LIZ()) {
            Ig(renderEngineView);
        }
        if (new SSettingKey<Boolean>() { // from class: X.0Oqp
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            renderEngineView.b = null;
            renderEngineView.postInvalidate();
        }
    }

    @Override // X.InterfaceC1598220raD
    public final void LJLI(Object danmakuData, boolean z) {
        Intrinsics.checkNotNullParameter(danmakuData, "danmakuData");
        C1601800rfz<C1600910reY> c1601800rfz = this.c;
        if (c1601800rfz != null) {
            c1601800rfz.LIZ(danmakuData, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x003d A[PHI: r1
      0x003d: PHI (r1v3 boolean) = (r1v2 boolean), (r1v5 boolean) binds: [B:26:0x003a, B:17:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.android.livesdk.preview.merge.IPreviewDynamicWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean isDefaultPreviewClientComponentOpen(com.bytedance.livesdk.preview.merge.MergeDataContext r6, com.bytedance.android.livesdkapi.depend.model.live.IRoom r7) {
        /*
            r5 = this;
            X.0aVv r0 = X.AnonymousClass0692.LIZ()
            boolean r4 = r0.LJFF()
            if (r6 == 0) goto L4c
            java.lang.String r1 = r6.j
        Lc:
            r3 = 0
            if (r1 != 0) goto L3f
            r2 = 0
        L10:
            if (r7 == 0) goto L39
            boolean r0 = r7.isVsRoom()
            if (r0 != 0) goto L39
            boolean r0 = r7.isMergeVSRoom()
            if (r0 != 0) goto L39
            boolean r0 = r7.isMediaRoom()
            if (r0 != 0) goto L39
            r1 = 1
        L25:
            com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus r0 = r7.getRoomAuthStatus()
            if (r0 == 0) goto L3d
            boolean r0 = r0.isEnablePreviewDanmaku()
        L2f:
            if (r4 == 0) goto L38
            if (r2 == 0) goto L38
            if (r1 == 0) goto L38
            if (r0 == 0) goto L38
            r3 = 1
        L38:
            return r3
        L39:
            r1 = 0
            if (r7 == 0) goto L3d
            goto L25
        L3d:
            r0 = 1
            goto L2f
        L3f:
            X.0aVv r0 = X.AnonymousClass0692.LIZ()
            java.util.List r0 = r0.LJIIIIZZ()
            boolean r2 = r0.contains(r1)
            goto L10
        L4c:
            r1 = 0
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.zdanmaku.simplewidget.PortraitSimpleZDanmakuWidget.isDefaultPreviewClientComponentOpen(com.bytedance.livesdk.preview.merge.MergeDataContext, com.bytedance.android.livesdkapi.depend.model.live.IRoom):boolean");
    }
}
