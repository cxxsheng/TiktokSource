package com.bytedance.android.livesdk.interactivity.zdanmaku.widget;

import X.C06AH;
import X.C07YZ;
import X.C1577360r2Z;
import X.C1577500r2n;
import X.C1586540rHN;
import X.C1586890rHw;
import X.C1589500rM9;
import X.C1594030rTS;
import X.C1594060rTV;
import X.C1598370raS;
import X.C1598490rae;
import X.C1599100rbd;
import X.C1599110rbe;
import X.C1599120rbf;
import X.C1599130rbg;
import X.C1599140rbh;
import X.C1599150rbi;
import X.C1599160rbj;
import X.C1599180rbl;
import X.C1599270rbu;
import X.C1599300rbx;
import X.C1600910reY;
import X.C1621630sBy;
import X.C412670Fzy;
import X.C902570ZMe;
import X.InterfaceC1162704Zy;
import X.InterfaceC1589520rMB;
import X.InterfaceC1591810rPs;
import X.InterfaceC1594020rTR;
import X.InterfaceC1599000rbT;
import X.InterfaceC1599280rbv;
import X.InterfaceC1599330rc0;
import X.InterfaceC1702406ep;
import X.InterfaceC902620ZMj;
import android.content.Context;
import android.text.SpannableString;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.CombinedText;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.base.model.message.ICarnivalDanmakuMessage;
import com.bytedance.android.live.base.model.message.ICarnivalDanmakuMessageKt;
import com.bytedance.android.live.base.model.message.ILiveMessage;
import com.bytedance.android.live.base.model.message.ITextPieceImage;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter;
import com.bytedance.android.livesdk.chatroom.viewmodule.IWidget;
import com.bytedance.android.livesdk.interactivity.api.barrage.data.CarnivalDanmakuItem;
import com.bytedance.android.livesdk.interactivity.api.barrage.data.CarnivalDanmakuItemList;
import com.bytedance.android.livesdk.interactivity.api.barrage.data.CarnivalEggItem;
import com.bytedance.android.livesdk.interactivity.api.barrage.data.EggItem;
import com.bytedance.android.livesdk.interactivity.api.barrage.data.GeneralCarnivalMessage;
import com.bytedance.android.livesdk.interactivity.api.barrage.data.GeneralCarnivalSyncData;
import com.bytedance.android.livesdk.interactivity.api.seek.EpisodeInteractivityTracer;
import com.bytedance.android.livesdk.interactivity.barrage.widget.BarrageWidgetContext;
import com.bytedance.android.livesdk.interactivity.barrage.widget.CarnivalDanmakuWidget;
import com.bytedance.android.livesdk.interactivity.service.textrender.data.RenderPiece;
import com.bytedance.android.livesdk.interactivity.service.wrds.WRDSSettingItem;
import com.bytedance.android.livesdk.interactivity.utils.CarnivalStatistics;
import com.bytedance.android.livesdk.interactivity.zdanmaku.attributes.DanmakuType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.LongRange;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes27.dex */
public class CarnivalDanmakuPresenter extends WidgetPresenter<InterfaceC1599280rbv> implements OnMessageListener {
    public final BarrageWidgetContext c;
    public int g;
    public CarnivalEggItem k;
    public Disposable l;

    /* renamed from: m, reason: collision with root package name */
    public Disposable f6669m;
    public final C1598370raS o;
    public final C1599160rbj p;
    public final C1599100rbd q;
    public final C1599110rbe r;
    public final C1599140rbh d = C1599130rbg.LIZ.getValue();
    public final int e = 10;
    public int f = 7;
    public final CompositeDisposable h = new CompositeDisposable();
    public final List<InterfaceC1594020rTR> i = new LinkedList();
    public final Queue<C1599270rbu> j = new LinkedList();
    public final Lazy n = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(392));
    public final C1598490rae s = new InterfaceC902620ZMj() { // from class: X.0rae
        @Override // X.InterfaceC902620ZMj
        public final /* synthetic */ void LIZJ(long j) {
        }

        @Override // X.InterfaceC902620ZMj
        public final void LJFF(long j) {
            EpisodeInteractivityTracer.LIZIZ("match first show back to latest success");
        }

        @Override // X.InterfaceC902620ZMj
        public final void LJI(long j) {
            EpisodeInteractivityTracer.LIZIZ("match first show back to latest, clear all danmaku");
        }

        @Override // X.InterfaceC902620ZMj
        public final void LIZ(long j) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("match first show play resume, ts: ");
            sb.append(j);
            sb.append(", resume all danmaku");
            EpisodeInteractivityTracer.LIZIZ(StringBuilderCache.release(sb));
        }

        @Override // X.InterfaceC902620ZMj
        public final void LIZIZ(long j) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("match first show play pause, ts: ");
            sb.append(j);
            sb.append(", stop all danmaku");
            EpisodeInteractivityTracer.LIZIZ(StringBuilderCache.release(sb));
        }

        @Override // X.InterfaceC902620ZMj
        public final void LIZLLL(long j) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("match first show seek start, ts: ");
            sb.append(j);
            sb.append(", clear all danmaku");
            EpisodeInteractivityTracer.LIZIZ(StringBuilderCache.release(sb));
        }

        @Override // X.InterfaceC902620ZMj
        public final void LJ(long j) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("match first show seek success, ts: ");
            sb.append(j);
            EpisodeInteractivityTracer.LIZIZ(StringBuilderCache.release(sb));
        }

        @Override // X.InterfaceC902620ZMj
        public final void LJII(boolean z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("match on message fetch mode switch, seek: ");
            sb.append(z);
            EpisodeInteractivityTracer.LIZIZ(StringBuilderCache.release(sb));
            if (z) {
                this.LIZ.LJJLIIIJJIZ(true);
                InterfaceC1599280rbv interfaceC1599280rbv = (InterfaceC1599280rbv) this.LIZ.getViewInterface();
                if (interfaceC1599280rbv != null) {
                    interfaceC1599280rbv.LLLFFI();
                    return;
                }
                return;
            }
            this.LIZ.LJJLIIIJ(false);
        }
    };

    /* renamed from: t, reason: collision with root package name */
    public final C1599180rbl f6670t = new InterfaceC902620ZMj() { // from class: X.0rbl
        @Override // X.InterfaceC902620ZMj
        public final /* synthetic */ void LIZJ(long j) {
        }

        @Override // X.InterfaceC902620ZMj
        public final void LIZLLL(long j) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("carnival onSeekStart currentTimeInSecond=");
            sb.append(j);
            EpisodeInteractivityTracer.LIZIZ(StringBuilderCache.release(sb));
            this.LIZ.LJJJJLL();
        }

        @Override // X.InterfaceC902620ZMj
        public final void LJ(long j) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("carnival onSeekSuccess currentTimeInSecond=");
            sb.append(j);
            EpisodeInteractivityTracer.LIZIZ(StringBuilderCache.release(sb));
        }

        @Override // X.InterfaceC902620ZMj
        public final void LJFF(long j) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("carnival onBackToLatestSuccess currentTimeInSecond=");
            sb.append(j);
            EpisodeInteractivityTracer.LIZIZ(StringBuilderCache.release(sb));
        }

        @Override // X.InterfaceC902620ZMj
        public final void LJI(long j) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("carnival onBackToLatestStart currentTimeInSecond=");
            sb.append(j);
            EpisodeInteractivityTracer.LIZIZ(StringBuilderCache.release(sb));
            this.LIZ.LJJJJLL();
        }

        @Override // X.InterfaceC902620ZMj
        public final void LJII(boolean z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("carnival onMessageFetchModeSwitch seek=");
            sb.append(z);
            EpisodeInteractivityTracer.LIZIZ(StringBuilderCache.release(sb));
            this.LIZ.LJJLIIIJJIZ(false);
            this.LIZ.LJJLIIIJ(z);
        }

        @Override // X.InterfaceC902620ZMj
        public final void LIZ(long j) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("carnival onPlayResume currentTimeInSecond=");
            sb.append(j);
            EpisodeInteractivityTracer.LIZIZ(StringBuilderCache.release(sb));
            InterfaceC1599280rbv interfaceC1599280rbv = (InterfaceC1599280rbv) this.LIZ.getViewInterface();
            if (interfaceC1599280rbv != null) {
                interfaceC1599280rbv.LLJJJJJIL();
            }
        }

        @Override // X.InterfaceC902620ZMj
        public final void LIZIZ(long j) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("carnival onPlayPause currentTimeInSecond=");
            sb.append(j);
            EpisodeInteractivityTracer.LIZIZ(StringBuilderCache.release(sb));
            InterfaceC1599280rbv interfaceC1599280rbv = (InterfaceC1599280rbv) this.LIZ.getViewInterface();
            if (interfaceC1599280rbv != null) {
                interfaceC1599280rbv.wg();
            }
        }
    };

    public C1598370raS LJJJJZI() {
        return this.o;
    }

    public final Queue<C412670Fzy> LJJJLIIL() {
        return (Queue) this.n.getValue();
    }

    public final InterfaceC1591810rPs LJJJLL() {
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService != null) {
            return iRoomContextService.getRoomDataContext(this.mDataCenter, 0L);
        }
        return null;
    }

    public final boolean LJJJLZIJ() {
        InterfaceC1702406ep<InterfaceC1599330rc0> interfaceC1702406epUw0;
        InterfaceC1599330rc0 value;
        BarrageWidgetContext barrageWidgetContext = this.c;
        if (barrageWidgetContext == null || (interfaceC1702406epUw0 = barrageWidgetContext.uw0()) == null || (value = interfaceC1702406epUw0.getValue()) == null || !value.LIZ()) {
            return false;
        }
        return true;
    }

    public final boolean LJJJZ() {
        InterfaceC1591810rPs interfaceC1591810rPsLJJJLL = LJJJLL();
        if (interfaceC1591810rPsLJJJLL == null || !interfaceC1591810rPsLJJJLL.x0() || C902570ZMe.LIZJ(this.mDataCenter)) {
            return true;
        }
        return false;
    }

    public final void LJJJJLL() {
        ((LinkedList) this.i).clear();
        LJJJJZI().LIZLLL();
        this.q.LIZLLL();
        this.p.LIZLLL();
        LIZLLL();
        InterfaceC1599280rbv interfaceC1599280rbv = (InterfaceC1599280rbv) getViewInterface();
        if (interfaceC1599280rbv != null) {
            interfaceC1599280rbv.LLLFFI();
        }
    }

    public final void LJJJJZ() {
        this.p.LIZLLL();
        LIZLLL();
        ((LinkedList) this.j).clear();
        LJJJJZI().LIZLLL();
        this.q.LIZLLL();
        ((LinkedList) this.i).clear();
        LJJJLIIL().clear();
    }

    public final void LJJLIIIJJI() {
        Object objPoll;
        if ((!this.d.LIZ.booleanValue() || this.p.LJ.size() <= this.d.LIZIZ) && this.p.LJFF().LIZ() && (!this.j.isEmpty()) && (objPoll = ((LinkedList) this.j).poll()) != null) {
            this.p.LIZ(objPoll);
        }
    }

    public void LJJLIIIIJ() {
        InterfaceC902620ZMj interfaceC902620ZMj;
        InterfaceC1599280rbv interfaceC1599280rbv;
        InterfaceC1591810rPs interfaceC1591810rPsLJJJLL = LJJJLL();
        if (interfaceC1591810rPsLJJJLL != null && Intrinsics.areEqual(interfaceC1591810rPsLJJJLL.LLFZ(), Boolean.TRUE) && C06AH.LIZ().LIZLLL()) {
            EpisodeInteractivityTracer.LIZIZ("register first show listener");
            if (C06AH.LIZ().LIZLLL()) {
                interfaceC902620ZMj = this.f6670t;
            } else {
                interfaceC902620ZMj = this.s;
            }
            C07YZ.LIZ(interfaceC902620ZMj);
            LJJLIIIJ(C902570ZMe.LIZ(this.mDataCenter));
            if (!LJJJZ() && (interfaceC1599280rbv = (InterfaceC1599280rbv) getViewInterface()) != null) {
                interfaceC1599280rbv.wg();
                return;
            }
            return;
        }
        LJJLIIIJ(false);
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter, X.C06GX
    public void detachView() {
        InterfaceC902620ZMj interfaceC902620ZMj;
        super.detachView();
        InterfaceC1591810rPs interfaceC1591810rPsLJJJLL = LJJJLL();
        if (interfaceC1591810rPsLJJJLL != null && Intrinsics.areEqual(interfaceC1591810rPsLJJJLL.LLFZ(), Boolean.TRUE) && C06AH.LIZ().LIZLLL()) {
            EpisodeInteractivityTracer.LIZIZ("unregister first show listener");
            if (C06AH.LIZ().LIZLLL()) {
                interfaceC902620ZMj = this.f6670t;
            } else {
                interfaceC902620ZMj = this.s;
            }
            C07YZ.LIZIZ(interfaceC902620ZMj);
        }
        LJJLIIIJJIZ(true);
        LJJJJZ();
        this.p.LIZLLL();
        LIZLLL();
        LJJJJZI().LIZLLL();
        this.q.LIZLLL();
        this.h.clear();
    }

    public final void LJJLIIIJILLIZJL() {
        int i;
        InterfaceC1162704Zy<C1599150rbi> interfaceC1162704ZyZk1;
        C1599150rbi value;
        if ((!this.d.LIZ.booleanValue() || ((LinkedList) LJJJJZI().LJ).size() <= this.d.LIZIZ) && LJJJJZI().LJFF().LIZ() && (!this.i.isEmpty())) {
            BarrageWidgetContext barrageWidgetContext = this.c;
            if (barrageWidgetContext != null && (interfaceC1162704ZyZk1 = barrageWidgetContext.Zk1()) != null && (value = interfaceC1162704ZyZk1.getValue()) != null) {
                long jRandom = RangesKt___RangesKt.random(new LongRange(0L, value.LIZIZ), Random.Default);
                Iterator<Long> it = value.LIZ.iterator();
                i = 0;
                while (it.hasNext()) {
                    int i2 = i + 1;
                    if (jRandom <= it.next().longValue()) {
                        break;
                    } else {
                        i = i2;
                    }
                }
                i = 0;
            } else {
                i = 0;
            }
            LJJJJZI().LIZ(new C1594030rTS((InterfaceC1594020rTR) ((LinkedList) this.i).remove(0), i));
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter
    /* renamed from: LJJJJLI, reason: merged with bridge method [inline-methods] */
    public final void attachView(InterfaceC1599280rbv interfaceC1599280rbv) {
        super.attachView((CarnivalDanmakuPresenter) interfaceC1599280rbv);
        this.p.getClass();
        getClass();
        LJJJJZI().getClass();
        this.q.getClass();
    }

    public final void onShowRedPacketEggEvent(C412670Fzy c412670Fzy) {
        C1599300rbx.LIZ("onShowRedPacketEggEvent");
        LJJJLIIL().add(c412670Fzy);
        if (LJJJLIIL().size() > 2) {
            LJJJLIIL().poll();
        }
    }

    public void LJJJJL(InterfaceC1594020rTR chatMessage) {
        Intrinsics.checkNotNullParameter(chatMessage, "chatMessage");
        if (this.d.LIZ.booleanValue()) {
            if (((LinkedList) this.i).size() < this.d.LIZLLL) {
                if (chatMessage.isSelfSendFake()) {
                    ((LinkedList) this.i).add(0, chatMessage);
                    return;
                } else {
                    ((LinkedList) this.i).add(chatMessage);
                    return;
                }
            }
            return;
        }
        ((LinkedList) this.i).add(chatMessage);
    }

    public final void LJJLI(C1600910reY danmaku) {
        Intrinsics.checkNotNullParameter(danmaku, "danmaku");
        if (LJJJLZIJ()) {
            LJIIJ();
            this.p.LJIIJ();
            LJJLIIIJJI();
        } else {
            this.q.LJIIJ();
            LJJJJZI().LJIIJ();
            LJJLIIIJILLIZJL();
        }
    }

    public final void LJJLIIIJJIZ(boolean z) {
        IMessageManager iMessageManager = this.mMessageManager;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener("WebcastCarnivalMessage", this);
        }
        IMessageManager iMessageManager2 = this.mMessageManager;
        if (iMessageManager2 != null) {
            iMessageManager2.removeMessageListener("WebcastChatMessage", this);
        }
        Disposable disposable = this.l;
        if (disposable != null) {
            disposable.dispose();
        }
        this.l = null;
        Disposable disposable2 = this.f6669m;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        this.f6669m = null;
        if (z) {
            LJJJJZ();
        }
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [X.0rbp] */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.0rbq] */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.0rae] */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.0rbl] */
    /* JADX WARN: Type inference failed for: r1v3, types: [X.0rbe] */
    public CarnivalDanmakuPresenter(BarrageWidgetContext barrageWidgetContext) {
        this.c = barrageWidgetContext;
        this.o = new C1598370raS(new InterfaceC1599000rbT<InterfaceC1594020rTR>() { // from class: X.0rbn
            @Override // X.InterfaceC1599000rbT
            public final boolean LIZ() {
                int iLLIIJI;
                InterfaceC1599280rbv interfaceC1599280rbv = (InterfaceC1599280rbv) this.LIZ.getViewInterface();
                if (interfaceC1599280rbv != null) {
                    iLLIIJI = interfaceC1599280rbv.LLIIJI();
                } else {
                    iLLIIJI = 0;
                }
                if (iLLIIJI >= this.LIZ.e) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1599000rbT
            public final void LIZIZ(InterfaceC1594020rTR interfaceC1594020rTR) {
                InterfaceC1594020rTR danmaku = interfaceC1594020rTR;
                Intrinsics.checkNotNullParameter(danmaku, "danmaku");
                InterfaceC1599280rbv interfaceC1599280rbv = (InterfaceC1599280rbv) this.LIZ.getViewInterface();
                if (interfaceC1599280rbv != null) {
                    interfaceC1599280rbv.LJLI(danmaku, danmaku.isSelfSendFake());
                }
            }
        }, barrageWidgetContext);
        this.p = new C1599160rbj(new InterfaceC1599000rbT<C1599270rbu>() { // from class: X.0rbp
            @Override // X.InterfaceC1599000rbT
            public final boolean LIZ() {
                int iLLIIJI;
                InterfaceC1599280rbv interfaceC1599280rbv = (InterfaceC1599280rbv) this.LIZ.getViewInterface();
                if (interfaceC1599280rbv != null) {
                    iLLIIJI = interfaceC1599280rbv.LLIIJI();
                } else {
                    iLLIIJI = 0;
                }
                if (iLLIIJI >= this.LIZ.e) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1599000rbT
            public final void LIZIZ(C1599270rbu danmaku) {
                Intrinsics.checkNotNullParameter(danmaku, "danmaku");
                InterfaceC1599280rbv interfaceC1599280rbv = (InterfaceC1599280rbv) this.LIZ.getViewInterface();
                if (interfaceC1599280rbv != null) {
                    interfaceC1599280rbv.LJLI(danmaku, false);
                }
            }
        }, barrageWidgetContext);
        this.q = new C1599100rbd(new InterfaceC1599000rbT<C1599120rbf>() { // from class: X.0rbo
            @Override // X.InterfaceC1599000rbT
            public final boolean LIZ() {
                int iLLIIJI;
                InterfaceC1599280rbv interfaceC1599280rbv = (InterfaceC1599280rbv) this.LIZ.getViewInterface();
                if (interfaceC1599280rbv != null) {
                    iLLIIJI = interfaceC1599280rbv.LLIIJI();
                } else {
                    iLLIIJI = 0;
                }
                if (iLLIIJI >= this.LIZ.e) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1599000rbT
            public final void LIZIZ(C1599120rbf danmaku) {
                Intrinsics.checkNotNullParameter(danmaku, "danmaku");
                InterfaceC1599280rbv interfaceC1599280rbv = (InterfaceC1599280rbv) this.LIZ.getViewInterface();
                if (interfaceC1599280rbv != null) {
                    interfaceC1599280rbv.LJLI(danmaku, true);
                }
            }
        }, barrageWidgetContext);
        this.r = new C1599100rbd(new InterfaceC1599000rbT<C1599120rbf>() { // from class: X.0rbq
            @Override // X.InterfaceC1599000rbT
            public final boolean LIZ() {
                int iLLIIJI;
                InterfaceC1599280rbv interfaceC1599280rbv = (InterfaceC1599280rbv) this.LIZ.getViewInterface();
                if (interfaceC1599280rbv != null) {
                    iLLIIJI = interfaceC1599280rbv.LLIIJI();
                } else {
                    iLLIIJI = 0;
                }
                if (iLLIIJI >= this.LIZ.e) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1599000rbT
            public final void LIZIZ(C1599120rbf danmaku) {
                Intrinsics.checkNotNullParameter(danmaku, "danmaku");
                InterfaceC1599280rbv interfaceC1599280rbv = (InterfaceC1599280rbv) this.LIZ.getViewInterface();
                if (interfaceC1599280rbv != null) {
                    interfaceC1599280rbv.LJLI(danmaku, true);
                }
            }
        }, barrageWidgetContext) { // from class: X.0rbe
            public final InterfaceC1599000rbT<C1599120rbf> LJFF;
            public final BarrageWidgetContext LJI;

            @Override // X.C1599100rbd, X.AbstractC1599010rbU
            public final InterfaceC1599000rbT<C1599120rbf> LJFF() {
                return this.LJFF;
            }

            @Override // X.C1599100rbd, X.AbstractC1599010rbU
            public final /* bridge */ /* synthetic */ void LIZIZ(C1599120rbf c1599120rbf, InterfaceC1598320raN<C1599120rbf> interfaceC1598320raN) {
                LIZIZ(c1599120rbf, interfaceC1598320raN);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(danmakuReceiver, barrageWidgetContext);
                Intrinsics.checkNotNullParameter(danmakuReceiver, "danmakuReceiver");
                this.LJFF = danmakuReceiver;
                this.LJI = barrageWidgetContext;
            }

            @Override // X.C1599100rbd
            /* renamed from: LJIIJJI */
            public final void LIZIZ(C1599120rbf data, InterfaceC1598320raN<C1599120rbf> notifier) {
                boolean z;
                InterfaceC1702406ep<C1594060rTV> interfaceC1702406epZ21;
                C1594060rTV value;
                WRDSSettingItem<GeneralCarnivalSyncData> wRDSSettingItemAl1;
                GeneralCarnivalSyncData generalCarnivalSyncDataLIZJ;
                GeneralCarnivalMessage generalCarnivalMessage;
                List<CarnivalEggItem> list;
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(notifier, "notifier");
                CarnivalEggItem carnivalEggItem = data.LJII;
                if (carnivalEggItem == null) {
                    int i = data.LIZ;
                    BarrageWidgetContext barrageWidgetContext2 = this.LJI;
                    if (barrageWidgetContext2 == null || (interfaceC1702406epZ21 = barrageWidgetContext2.z21()) == null || (value = interfaceC1702406epZ21.getValue()) == null || (wRDSSettingItemAl1 = value.al1()) == null || (generalCarnivalSyncDataLIZJ = wRDSSettingItemAl1.LIZJ()) == null || (generalCarnivalMessage = generalCarnivalSyncDataLIZJ.b) == null || (list = generalCarnivalMessage.f6576t) == null || (carnivalEggItem = (CarnivalEggItem) CollectionsKt___CollectionsKt.getOrNull(list, i)) == null) {
                        return;
                    }
                }
                long j = carnivalEggItem.e;
                C21247717yi c21247717yi = EggItem.g;
                if (j == EggItem.h) {
                    z = true;
                } else {
                    z = false;
                }
                data.LIZJ = z;
                data.LIZLLL = carnivalEggItem.g;
                LJIIL(data, carnivalEggItem.b, UtilityKotlinExtentionsKt.LJIIJ((int) carnivalEggItem.d), UtilityKotlinExtentionsKt.LJIIJ((int) carnivalEggItem.c));
            }
        };
    }

    public final void LJJL(InterfaceC1594020rTR interfaceC1594020rTR) {
        int scalingRate;
        int iLIZIZ;
        int iLIZ;
        InterfaceC1162704Zy<C1599150rbi> interfaceC1162704ZyZk1;
        C1599150rbi value;
        InterfaceC1162704Zy<C1599150rbi> interfaceC1162704ZyZk12;
        C1599150rbi value2;
        if (interfaceC1594020rTR == null) {
            return;
        }
        int i = this.g + 1;
        this.g = i;
        if (CarnivalDanmakuWidget.P && i >= this.f) {
            BarrageWidgetContext barrageWidgetContext = this.c;
            if (barrageWidgetContext != null && (interfaceC1162704ZyZk12 = barrageWidgetContext.Zk1()) != null && (value2 = interfaceC1162704ZyZk12.getValue()) != null) {
                iLIZIZ = value2.LIZIZ();
            } else {
                iLIZIZ = 0;
            }
            this.q.LIZ(new C1599120rbf(iLIZIZ));
            this.g = 0;
            BarrageWidgetContext barrageWidgetContext2 = this.c;
            if (barrageWidgetContext2 != null && (interfaceC1162704ZyZk1 = barrageWidgetContext2.Zk1()) != null && (value = interfaceC1162704ZyZk1.getValue()) != null) {
                iLIZ = value.LIZ();
            } else {
                iLIZ = this.f;
            }
            this.f = iLIZ;
            InterfaceC1599280rbv interfaceC1599280rbv = (InterfaceC1599280rbv) getViewInterface();
            if (interfaceC1599280rbv != null) {
                interfaceC1599280rbv.Om0(this.f);
            }
        }
        if (interfaceC1594020rTR instanceof C1577360r2Z) {
            final C1577360r2Z c1577360r2Z = (C1577360r2Z) interfaceC1594020rTR;
            InterfaceC1599280rbv interfaceC1599280rbv2 = (InterfaceC1599280rbv) getViewInterface();
            if (interfaceC1599280rbv2 != null) {
                int fontSize = interfaceC1599280rbv2.getFontSize();
                C1586890rHw c1586890rHwLIZ = C1586540rHN.LIZ(c1577360r2Z, fontSize);
                int iJh0 = interfaceC1599280rbv2.Jh0();
                for (RenderPiece renderPiece : c1586890rHwLIZ.LIZ) {
                    ITextPieceImage imageValue = renderPiece.getImageValue();
                    if (imageValue != null && imageValue.getScalingRate() != 0.0f) {
                        float f = fontSize;
                        if (((int) (imageValue.getScalingRate() * f)) > iJh0 - C1621630sBy.LIZJ(4.0f)) {
                            scalingRate = iJh0 - C1621630sBy.LIZJ(4.0f);
                        } else {
                            scalingRate = (int) (f * imageValue.getScalingRate());
                        }
                        if (imageValue.getWidth() != 0 && imageValue.getHeight() != 0) {
                            imageValue.setWidth((int) ((imageValue.getWidth() / imageValue.getHeight()) * scalingRate));
                            imageValue.setHeight(scalingRate);
                        } else {
                            imageValue.setScaleType(ITextPieceImage.ScaleType.FIT_Y);
                            imageValue.setHeight(scalingRate);
                        }
                        if (c1577360r2Z.getDefaultContent().length() > 0) {
                            imageValue.setEnableTextWhenFailed(true);
                            if (!Intrinsics.areEqual(new SettingKey<Boolean>() { // from class: com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_CARNIVAL_DANMAKU_FUSION_EMOJI_BUGFIX
                                {
                                    Boolean bool = Boolean.TRUE;
                                }
                            }.getValue(), Boolean.TRUE)) {
                                renderPiece.setText(c1577360r2Z.getDefaultContent());
                            }
                        }
                    }
                }
                C1589500rM9.LIZJ(c1586890rHwLIZ, new InterfaceC1589520rMB() { // from class: X.0rbI
                    @Override // X.InterfaceC1589520rMB
                    public final void LIZ(IImageModel model) {
                        Intrinsics.checkNotNullParameter(model, "model");
                    }

                    @Override // X.InterfaceC1589520rMB
                    public final void LIZIZ(C1592980rRl rendResult) {
                        Intrinsics.checkNotNullParameter(rendResult, "rendResult");
                    }

                    @Override // X.InterfaceC1589520rMB
                    public final void LIZLLL(C1592980rRl rendResult) {
                        Intrinsics.checkNotNullParameter(rendResult, "rendResult");
                        C1577360r2Z c1577360r2Z2 = c1577360r2Z;
                        c1577360r2Z2.c = rendResult.LIZ;
                        this.LJJJJL(c1577360r2Z2);
                        this.LJJLIIIJILLIZJL();
                    }

                    @Override // X.InterfaceC1589520rMB
                    public final void LIZJ(SpannableString spannable, C1596560rXX info) {
                        Intrinsics.checkNotNullParameter(spannable, "spannable");
                        Intrinsics.checkNotNullParameter(info, "info");
                        C1577360r2Z c1577360r2Z2 = c1577360r2Z;
                        c1577360r2Z2.c = spannable;
                        this.LJJJJL(c1577360r2Z2);
                        this.LJJLIIIJILLIZJL();
                    }
                }, null, true, 16);
                return;
            }
            return;
        }
        LJJJJL(interfaceC1594020rTR);
        LJJLIIIJILLIZJL();
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0103  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLIIIJ(boolean r5) {
        /*
            Method dump skipped, instructions count: 262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.zdanmaku.widget.CarnivalDanmakuPresenter.LJJLIIIJ(boolean):void");
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public void onMessage(IMessage iMessage) {
        ICarnivalDanmakuMessage iCarnivalDanmakuMessage;
        Long lValueOf;
        long jLongValue;
        CarnivalDanmakuItem carnivalDanmakuItem;
        InterfaceC1702406ep<C1594060rTV> interfaceC1702406epZ21;
        C1594060rTV value;
        WRDSSettingItem<GeneralCarnivalSyncData> wRDSSettingItemAl1;
        GeneralCarnivalSyncData generalCarnivalSyncDataLIZJ;
        GeneralCarnivalMessage generalCarnivalMessage;
        Map<Integer, CarnivalDanmakuItemList> map;
        CarnivalDanmakuItemList carnivalDanmakuItemList;
        List<CarnivalDanmakuItem> list;
        BarrageWidgetContext barrageWidgetContext;
        InterfaceC1162704Zy<C1599150rbi> interfaceC1162704ZyZk1;
        int iLIZIZ;
        InterfaceC1162704Zy<C1599150rbi> interfaceC1162704ZyZk12;
        C1599150rbi value2;
        int iLIZ;
        InterfaceC1162704Zy<C1599150rbi> interfaceC1162704ZyZk13;
        C1599150rbi value3;
        CarnivalEggItem carnivalEggItem;
        HashMap map2;
        InterfaceC1702406ep<InterfaceC1599330rc0> interfaceC1702406epUw0;
        InterfaceC1599330rc0 value4;
        if (iMessage instanceof IBaseLiveMessage) {
            IBaseLiveMessage iBaseLiveMessage = (IBaseLiveMessage) iMessage;
            if (Intrinsics.areEqual(iBaseLiveMessage.getMessageMethod(), "WebcastChatMessage")) {
                InterfaceC1594020rTR.LLLII.getClass();
                LJJL(C1577500r2n.LIZ(iBaseLiveMessage));
                CarnivalStatistics.LIZ.getClass();
                CarnivalStatistics.LIZIZ++;
                return;
            }
        }
        if (!(iMessage instanceof ILiveMessage) || !Intrinsics.areEqual(iMessage.getMessageMethod(), "WebcastCarnivalMessage")) {
            return;
        }
        Context context = null;
        if (!(iMessage instanceof ICarnivalDanmakuMessage) || (iCarnivalDanmakuMessage = (ICarnivalDanmakuMessage) iMessage) == null) {
            return;
        }
        BarrageWidgetContext barrageWidgetContext2 = this.c;
        if (barrageWidgetContext2 != null && (interfaceC1702406epUw0 = barrageWidgetContext2.uw0()) != null && (value4 = interfaceC1702406epUw0.getValue()) != null) {
            lValueOf = Long.valueOf(value4.LIZJ());
        } else {
            lValueOf = null;
        }
        long seqId = iCarnivalDanmakuMessage.getSeqId();
        if (lValueOf == null || seqId != lValueOf.longValue()) {
            if (!new SettingKey<Boolean>() { // from class: X.081s
                {
                    Boolean bool = Boolean.FALSE;
                }
            }.getValue().booleanValue()) {
                return;
            }
            if (lValueOf != null) {
                jLongValue = lValueOf.longValue();
            } else {
                jLongValue = 0;
            }
            iCarnivalDanmakuMessage.setSeqId(jLongValue);
        }
        int i = this.g + 1;
        this.g = i;
        int i2 = -1;
        if (CarnivalDanmakuWidget.P && i >= this.f) {
            C412670Fzy c412670FzyPoll = LJJJLIIL().poll();
            if (c412670FzyPoll != null && (carnivalEggItem = this.k) != null) {
                C1599110rbe c1599110rbe = this.r;
                C1599120rbf c1599120rbf = new C1599120rbf(-1);
                DanmakuType danmakuType = DanmakuType.RedPacketEgg;
                Intrinsics.checkNotNullParameter(danmakuType, "<set-?>");
                c1599120rbf.LIZIZ = danmakuType;
                c1599120rbf.LJII = carnivalEggItem;
                c1599120rbf.LJIIIIZZ = c412670FzyPoll.LIZ;
                JsonObject jsonObject = c412670FzyPoll.LIZIZ;
                if (jsonObject == null) {
                    map2 = null;
                } else {
                    map2 = new HashMap();
                    try {
                        Set<Map.Entry<String, JsonElement>> setEntrySet = jsonObject.entrySet();
                        Intrinsics.checkNotNullExpressionValue(setEntrySet, "entrySet(...)");
                        Iterator<T> it = setEntrySet.iterator();
                        while (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            map2.put(entry.getKey(), ((JsonElement) entry.getValue()).getAsString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.int.zd.w.car56", "tra2", "java/lang/Exception", ProfileManager.VERSION);
                        ALogger.e("transform eventParams error", e);
                    }
                }
                c1599120rbf.LJIIIZ = map2;
                c1599110rbe.LIZ(c1599120rbf);
                C1599300rbx.LIZ("shoot red packet egg");
            } else {
                BarrageWidgetContext barrageWidgetContext3 = this.c;
                if (barrageWidgetContext3 != null && (interfaceC1162704ZyZk12 = barrageWidgetContext3.Zk1()) != null && (value2 = interfaceC1162704ZyZk12.getValue()) != null) {
                    iLIZIZ = value2.LIZIZ();
                } else {
                    iLIZIZ = 0;
                }
                LIZ(new C1599120rbf(iLIZIZ));
            }
            this.g = 0;
            BarrageWidgetContext barrageWidgetContext4 = this.c;
            if (barrageWidgetContext4 != null && (interfaceC1162704ZyZk13 = barrageWidgetContext4.Zk1()) != null && (value3 = interfaceC1162704ZyZk13.getValue()) != null) {
                iLIZ = value3.LIZ();
            } else {
                iLIZ = this.f;
            }
            this.f = iLIZ;
            InterfaceC1599280rbv interfaceC1599280rbv = (InterfaceC1599280rbv) getViewInterface();
            if (interfaceC1599280rbv != null) {
                interfaceC1599280rbv.Om0(this.f);
            }
        }
        long danmakuStyleType = iCarnivalDanmakuMessage.getDanmakuStyleType();
        BarrageWidgetContext barrageWidgetContext5 = this.c;
        if (barrageWidgetContext5 != null && (interfaceC1702406epZ21 = barrageWidgetContext5.z21()) != null && (value = interfaceC1702406epZ21.getValue()) != null && (wRDSSettingItemAl1 = value.al1()) != null && (generalCarnivalSyncDataLIZJ = wRDSSettingItemAl1.LIZJ()) != null && (generalCarnivalMessage = generalCarnivalSyncDataLIZJ.b) != null && (map = generalCarnivalMessage.u) != null && (carnivalDanmakuItemList = map.get(Integer.valueOf((int) danmakuStyleType))) != null && (list = carnivalDanmakuItemList.b) != null && (barrageWidgetContext = this.c) != null && (interfaceC1162704ZyZk1 = barrageWidgetContext.Zk1()) != null && interfaceC1162704ZyZk1.getValue() != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            int size = list.size();
            long j = 0;
            for (int i3 = 0; i3 < size; i3++) {
                j += list.get(i3).g;
                arrayList.add(Long.valueOf(j));
            }
            long jRandom = RangesKt___RangesKt.random(new LongRange(0L, j), Random.Default);
            Iterator it2 = arrayList.iterator();
            int i4 = 0;
            while (true) {
                if (it2.hasNext()) {
                    int i5 = i4 + 1;
                    if (jRandom <= ((Number) it2.next()).longValue()) {
                        carnivalDanmakuItem = list.get(i4);
                        break;
                    }
                    i4 = i5;
                } else {
                    carnivalDanmakuItem = list.get(0);
                    break;
                }
            }
        } else {
            carnivalDanmakuItem = null;
        }
        if (iCarnivalDanmakuMessage.getSpecialMark() != ICarnivalDanmakuMessageKt.getCarnivalDanmakuSpecialMark_NORMAL()) {
            i2 = 0;
        }
        CombinedText text = iCarnivalDanmakuMessage.getText();
        IWidget iWidget = (IWidget) getViewInterface();
        if (iWidget != null) {
            context = iWidget.getContext();
        }
        C1599270rbu c1599270rbu = new C1599270rbu(carnivalDanmakuItem, text, context);
        c1599270rbu.LJ = i2;
        c1599270rbu.LIZLLL = iCarnivalDanmakuMessage.getCarnivalPriority();
        if (!this.d.LIZ.booleanValue() || ((LinkedList) this.j).size() < this.d.LIZLLL) {
            ((LinkedList) this.j).add(c1599270rbu);
        }
        LJJLIIIJJI();
    }
}
