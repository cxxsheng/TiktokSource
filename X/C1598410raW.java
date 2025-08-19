package X;

import Y.AConsumerS119S0100000_32;
import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IAudioChatMessage;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.base.model.message.ICommonChatMessage;
import com.bytedance.android.live.base.model.message.IDanmakuRichTextMessage;
import com.bytedance.android.live.base.model.message.IEmojiChatMessage;
import com.bytedance.android.live.base.model.message.IGameCPUserDownloadMessage;
import com.bytedance.android.live.base.model.message.ILandscapeAreaCommon;
import com.bytedance.android.live.base.model.message.INotifyEffectMessage;
import com.bytedance.android.live.base.model.message.IPrivilegeScreenChatMessage;
import com.bytedance.android.live.base.model.message.IRoomMessage;
import com.bytedance.android.live.base.model.message.IScreenMessage;
import com.bytedance.android.live.base.model.message.ITextPieceImage;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.LiveCountDisplayUtil;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter;
import com.bytedance.android.livesdk.chatroom.viewmodule.IWidget;
import com.bytedance.android.livesdk.interactivity.api.barrage.model.BarrageSettingArea;
import com.bytedance.android.livesdk.interactivity.api.barrage.model.BarrageSettingFont;
import com.bytedance.android.livesdk.interactivity.api.monitor.DanmakuMonitor;
import com.bytedance.android.livesdk.interactivity.api.monitor.InteractivityMonitor;
import com.bytedance.android.livesdk.interactivity.api.monitorV2.business.PSRoomStatValueNode;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.model.PublicScreenHeatState;
import com.bytedance.android.livesdk.interactivity.api.seek.EpisodeInteractivityTracer;
import com.bytedance.android.livesdk.interactivity.barrage.utils.DanmakuStateHelper;
import com.bytedance.android.livesdk.interactivity.service.textrender.data.RenderPiece;
import com.bytedance.android.livesdk.interactivity.zdanmaku.layout.danmakuline.IHeatChangeController;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.vs.BusinessConfigure;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0raW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1598410raW extends WidgetPresenter<InterfaceC1598520rah> implements OnMessageListener, Observer<KVData> {
    public final C1598250raG A;
    public final C1598850rbE B;
    public final C1598990rbS C;
    public final C1598270raI D;
    public final C1598570ram E;
    public int c = 5;
    public final LinkedHashSet<C1600910reY> d = new LinkedHashSet<>();
    public final LinkedHashSet<C1600910reY> e = new LinkedHashSet<>();
    public final LinkedHashSet<C1600910reY> f = new LinkedHashSet<>();
    public final C1598750rb4 g = C1598740rb3.LIZ.getValue();
    public final CompositeDisposable h = new CompositeDisposable();
    public final List<InterfaceC1598770rb6> i = new ArrayList();
    public int j;
    public long k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public int f3487m;
    public long n;
    public long o;
    public long p;
    public float q;
    public final IRoom r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final C1598470rac f3488t;
    public final C1598480rad u;
    public final C1598420raX v;
    public final C1598390raU w;
    public final C1598630ras x;
    public final C1598260raH y;
    public final C1598280raJ z;

    public final void LJJL() {
        IMessageManager iMessageManager = this.mMessageManager;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
    }

    public final void LJJJJLI() {
        this.v.LIZLLL();
        this.x.LIZLLL();
        this.w.LIZLLL();
        this.y.LIZLLL();
        this.B.LIZLLL();
        this.A.LIZLLL();
        this.z.LIZLLL();
        this.D.LIZLLL();
        this.e.clear();
        this.d.clear();
        this.f.clear();
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [X.0rac] */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.0rad] */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.0rap] */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.0raa] */
    /* JADX WARN: Type inference failed for: r0v21, types: [X.0raY] */
    /* JADX WARN: Type inference failed for: r0v22, types: [X.0raj] */
    /* JADX WARN: Type inference failed for: r0v24, types: [X.0ran] */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0rak] */
    /* JADX WARN: Type inference failed for: r1v9, types: [X.0ram] */
    public C1598410raW() {
        IRoom value;
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1162204Zt<IRoom> room;
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(this.mDataCenter, 0L)) != null && (room = roomDataContext.getRoom()) != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        this.r = value;
        this.s = true;
        this.f3488t = new InterfaceC902620ZMj() { // from class: X.0rac
            @Override // X.InterfaceC902620ZMj
            public final /* synthetic */ void LIZJ(long j) {
            }

            @Override // X.InterfaceC902620ZMj
            public final void LJFF(long j) {
                EpisodeInteractivityTracer.LIZIZ("first show back to latest success");
            }

            @Override // X.InterfaceC902620ZMj
            public final void LJ(long j) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("first show seek success, ts: ");
                sb.append(j);
                EpisodeInteractivityTracer.LIZIZ(StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC902620ZMj
            public final void LJI(long j) {
                EpisodeInteractivityTracer.LIZIZ("first show back to latest, clear all danmaku");
                InterfaceC1598520rah interfaceC1598520rah = (InterfaceC1598520rah) this.LIZ.getViewInterface();
                if (interfaceC1598520rah != null) {
                    interfaceC1598520rah.LLLFFI();
                }
            }

            @Override // X.InterfaceC902620ZMj
            public final void LIZ(long j) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("first show play resume, ts: ");
                sb.append(j);
                sb.append(", resume all danmaku");
                EpisodeInteractivityTracer.LIZIZ(StringBuilderCache.release(sb));
                InterfaceC1598520rah interfaceC1598520rah = (InterfaceC1598520rah) this.LIZ.getViewInterface();
                if (interfaceC1598520rah != null) {
                    interfaceC1598520rah.LLJJJJJIL();
                }
            }

            @Override // X.InterfaceC902620ZMj
            public final void LIZIZ(long j) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("first show play pause, ts: ");
                sb.append(j);
                sb.append(", stop all danmaku");
                EpisodeInteractivityTracer.LIZIZ(StringBuilderCache.release(sb));
                InterfaceC1598520rah interfaceC1598520rah = (InterfaceC1598520rah) this.LIZ.getViewInterface();
                if (interfaceC1598520rah != null) {
                    interfaceC1598520rah.wg();
                }
            }

            @Override // X.InterfaceC902620ZMj
            public final void LIZLLL(long j) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("first show seek start, ts: ");
                sb.append(j);
                sb.append(", clear all danmaku");
                EpisodeInteractivityTracer.LIZIZ(StringBuilderCache.release(sb));
                this.LIZ.LJJJJLI();
                InterfaceC1598520rah interfaceC1598520rah = (InterfaceC1598520rah) this.LIZ.getViewInterface();
                if (interfaceC1598520rah != null) {
                    interfaceC1598520rah.LLLFFI();
                }
            }

            @Override // X.InterfaceC902620ZMj
            public final void LJII(boolean z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("on message fetch mode switch, seek: ");
                sb.append(z);
                EpisodeInteractivityTracer.LIZIZ(StringBuilderCache.release(sb));
                if (z) {
                    C1598410raW c1598410raW = this.LIZ;
                    c1598410raW.LJJL();
                    c1598410raW.LJJJJZI(true);
                } else {
                    C1598410raW c1598410raW2 = this.LIZ;
                    c1598410raW2.LJJL();
                    c1598410raW2.LJJJJZI(false);
                }
            }
        };
        this.u = new InterfaceC902620ZMj() { // from class: X.0rad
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
                    this.LIZ.LJJL();
                    InterfaceC1598520rah interfaceC1598520rah = (InterfaceC1598520rah) this.LIZ.getViewInterface();
                    if (interfaceC1598520rah != null) {
                        interfaceC1598520rah.LLLFFI();
                        return;
                    }
                    return;
                }
                C1598410raW c1598410raW = this.LIZ;
                c1598410raW.LJJL();
                c1598410raW.LJJJJZI(false);
            }
        };
        this.v = new C1598420raX(new InterfaceC1599000rbT<InterfaceC1594020rTR>() { // from class: X.0rak
            @Override // X.InterfaceC1599000rbT
            public final boolean LIZ() {
                int iLLIIJI;
                InterfaceC1598520rah interfaceC1598520rah = (InterfaceC1598520rah) this.LIZ.getViewInterface();
                if (interfaceC1598520rah != null) {
                    iLLIIJI = interfaceC1598520rah.LLIIJI();
                } else {
                    iLLIIJI = 0;
                }
                if (iLLIIJI >= this.LIZ.c) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1599000rbT
            public final void LIZIZ(InterfaceC1594020rTR danmaku) {
                Intrinsics.checkNotNullParameter(danmaku, "danmaku");
                InterfaceC1598520rah interfaceC1598520rah = (InterfaceC1598520rah) this.LIZ.getViewInterface();
                if (interfaceC1598520rah != null) {
                    interfaceC1598520rah.LJLI(danmaku, false);
                }
            }
        }, new InterfaceC1598720rb1() { // from class: X.0rap
            @Override // X.InterfaceC1598720rb1
            public final IHeatChangeController.DanmakuHeat LIZ() {
                C1600880reV c1600880reVM60;
                InterfaceC1598520rah interfaceC1598520rah = (InterfaceC1598520rah) this.LIZ.getViewInterface();
                C1600880reV c1600880reVM602 = null;
                if (interfaceC1598520rah != null) {
                    c1600880reVM60 = interfaceC1598520rah.m60();
                } else {
                    c1600880reVM60 = null;
                }
                if (c1600880reVM60 instanceof InterfaceC1598720rb1) {
                    InterfaceC1598520rah interfaceC1598520rah2 = (InterfaceC1598520rah) this.LIZ.getViewInterface();
                    if (interfaceC1598520rah2 != null) {
                        c1600880reVM602 = interfaceC1598520rah2.m60();
                    }
                    Intrinsics.checkNotNull(c1600880reVM602, "null cannot be cast to non-null type com.bytedance.android.livesdk.interactivity.api.IDanmakuHeatController");
                    return c1600880reVM602.LIZ();
                }
                return IHeatChangeController.DanmakuHeat.MEDIUM;
            }

            @Override // X.InterfaceC1598720rb1
            public final boolean LIZIZ() {
                C1600880reV c1600880reVM60;
                InterfaceC1598520rah interfaceC1598520rah = (InterfaceC1598520rah) this.LIZ.getViewInterface();
                C1600880reV c1600880reVM602 = null;
                if (interfaceC1598520rah != null) {
                    c1600880reVM60 = interfaceC1598520rah.m60();
                } else {
                    c1600880reVM60 = null;
                }
                if (c1600880reVM60 instanceof InterfaceC1598720rb1) {
                    InterfaceC1598520rah interfaceC1598520rah2 = (InterfaceC1598520rah) this.LIZ.getViewInterface();
                    if (interfaceC1598520rah2 != null) {
                        c1600880reVM602 = interfaceC1598520rah2.m60();
                    }
                    Intrinsics.checkNotNull(c1600880reVM602, "null cannot be cast to non-null type com.bytedance.android.livesdk.interactivity.api.IDanmakuHeatController");
                    return c1600880reVM602.LIZIZ();
                }
                return false;
            }

            @Override // X.InterfaceC1598720rb1
            public final boolean LIZJ() {
                C1600880reV c1600880reVM60;
                InterfaceC1598520rah interfaceC1598520rah = (InterfaceC1598520rah) this.LIZ.getViewInterface();
                C1600880reV c1600880reVM602 = null;
                if (interfaceC1598520rah != null) {
                    c1600880reVM60 = interfaceC1598520rah.m60();
                } else {
                    c1600880reVM60 = null;
                }
                if (c1600880reVM60 instanceof InterfaceC1598720rb1) {
                    InterfaceC1598520rah interfaceC1598520rah2 = (InterfaceC1598520rah) this.LIZ.getViewInterface();
                    if (interfaceC1598520rah2 != null) {
                        c1600880reVM602 = interfaceC1598520rah2.m60();
                    }
                    Intrinsics.checkNotNull(c1600880reVM602, "null cannot be cast to non-null type com.bytedance.android.livesdk.interactivity.api.IDanmakuHeatController");
                    return c1600880reVM602.LIZJ();
                }
                return false;
            }

            @Override // X.InterfaceC1598720rb1
            public final int LIZLLL() {
                C1600880reV c1600880reVM60;
                InterfaceC1598520rah interfaceC1598520rah = (InterfaceC1598520rah) this.LIZ.getViewInterface();
                C1600880reV c1600880reVM602 = null;
                if (interfaceC1598520rah != null) {
                    c1600880reVM60 = interfaceC1598520rah.m60();
                } else {
                    c1600880reVM60 = null;
                }
                if (c1600880reVM60 instanceof InterfaceC1598720rb1) {
                    InterfaceC1598520rah interfaceC1598520rah2 = (InterfaceC1598520rah) this.LIZ.getViewInterface();
                    if (interfaceC1598520rah2 != null) {
                        c1600880reVM602 = interfaceC1598520rah2.m60();
                    }
                    Intrinsics.checkNotNull(c1600880reVM602, "null cannot be cast to non-null type com.bytedance.android.livesdk.interactivity.api.IDanmakuHeatController");
                    return c1600880reVM602.LIZLLL();
                }
                InterfaceC1598520rah interfaceC1598520rah3 = (InterfaceC1598520rah) this.LIZ.getViewInterface();
                if (interfaceC1598520rah3 != null) {
                    return interfaceC1598520rah3.Od0();
                }
                return 0;
            }
        });
        this.w = new C1598390raU(new InterfaceC1599000rbT<InterfaceC1594020rTR>() { // from class: X.0raZ
            @Override // X.InterfaceC1599000rbT
            public final boolean LIZ() {
                int iLLIIJI;
                InterfaceC1598520rah interfaceC1598520rah = (InterfaceC1598520rah) this.LIZ.getViewInterface();
                if (interfaceC1598520rah != null) {
                    iLLIIJI = interfaceC1598520rah.LLIIJI();
                } else {
                    iLLIIJI = 0;
                }
                C1598410raW c1598410raW = this.LIZ;
                if (iLLIIJI >= c1598410raW.c || c1598410raW.e.size() >= this.LIZ.g.LIZJ()) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1599000rbT
            public final void LIZIZ(InterfaceC1594020rTR danmaku) {
                Intrinsics.checkNotNullParameter(danmaku, "danmaku");
                InterfaceC1598520rah interfaceC1598520rah = (InterfaceC1598520rah) this.LIZ.getViewInterface();
                if (interfaceC1598520rah != null) {
                    interfaceC1598520rah.LJLI(danmaku, false);
                }
            }
        });
        this.x = new C1598630ras(new InterfaceC1599000rbT<InterfaceC1594020rTR>() { // from class: X.0raa
            @Override // X.InterfaceC1599000rbT
            public final boolean LIZ() {
                int iLLIIJI;
                InterfaceC1598520rah interfaceC1598520rah = (InterfaceC1598520rah) this.LIZ.getViewInterface();
                if (interfaceC1598520rah != null) {
                    iLLIIJI = interfaceC1598520rah.LLIIJI();
                } else {
                    iLLIIJI = 0;
                }
                C1598410raW c1598410raW = this.LIZ;
                if (iLLIIJI >= c1598410raW.c || c1598410raW.e.size() >= this.LIZ.g.LIZJ()) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1599000rbT
            public final void LIZIZ(InterfaceC1594020rTR danmaku) {
                Intrinsics.checkNotNullParameter(danmaku, "danmaku");
                InterfaceC1598520rah interfaceC1598520rah = (InterfaceC1598520rah) this.LIZ.getViewInterface();
                if (interfaceC1598520rah != null) {
                    interfaceC1598520rah.LJLI(danmaku, false);
                }
            }
        });
        this.y = new C1598260raH(new InterfaceC1599000rbT<InterfaceC1594020rTR>() { // from class: X.0raf
            @Override // X.InterfaceC1599000rbT
            public final boolean LIZ() {
                InterfaceC1598520rah interfaceC1598520rah;
                if (this.LIZ.f.size() >= 2 || ((interfaceC1598520rah = (InterfaceC1598520rah) this.LIZ.getViewInterface()) != null && interfaceC1598520rah.y2())) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1599000rbT
            public final void LIZIZ(InterfaceC1594020rTR danmaku) {
                Intrinsics.checkNotNullParameter(danmaku, "danmaku");
                InterfaceC1598520rah interfaceC1598520rah = (InterfaceC1598520rah) this.LIZ.getViewInterface();
                if (interfaceC1598520rah != null) {
                    interfaceC1598520rah.LJLI(danmaku, true);
                }
            }
        });
        this.z = new C1598280raJ(new InterfaceC1599000rbT<C1598170ra8>() { // from class: X.0rai
            @Override // X.InterfaceC1599000rbT
            public final boolean LIZ() {
                int iLLIIJI;
                InterfaceC1598520rah interfaceC1598520rah = (InterfaceC1598520rah) this.LIZ.getViewInterface();
                if (interfaceC1598520rah != null) {
                    iLLIIJI = interfaceC1598520rah.LLIIJI();
                } else {
                    iLLIIJI = 0;
                }
                if (iLLIIJI >= this.LIZ.c) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1599000rbT
            public final void LIZIZ(C1598170ra8 danmaku) {
                Intrinsics.checkNotNullParameter(danmaku, "danmaku");
                InterfaceC1598520rah interfaceC1598520rah = (InterfaceC1598520rah) this.LIZ.getViewInterface();
                if (interfaceC1598520rah != null) {
                    interfaceC1598520rah.LJLI(danmaku, false);
                }
            }
        });
        this.A = new C1598250raG(new InterfaceC1599000rbT<C1598160ra7>() { // from class: X.0ral
            @Override // X.InterfaceC1599000rbT
            public final boolean LIZ() {
                int iLLIIJI;
                InterfaceC1598520rah interfaceC1598520rah = (InterfaceC1598520rah) this.LIZ.getViewInterface();
                if (interfaceC1598520rah != null) {
                    iLLIIJI = interfaceC1598520rah.LLIIJI();
                } else {
                    iLLIIJI = 0;
                }
                if (iLLIIJI >= this.LIZ.c) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1599000rbT
            public final void LIZIZ(C1598160ra7 danmaku) {
                Intrinsics.checkNotNullParameter(danmaku, "danmaku");
                InterfaceC1598520rah interfaceC1598520rah = (InterfaceC1598520rah) this.LIZ.getViewInterface();
                if (interfaceC1598520rah != null) {
                    interfaceC1598520rah.LJLI(danmaku, false);
                }
            }
        });
        this.B = new C1598850rbE(new InterfaceC1599000rbT<C1598860rbF>() { // from class: X.0raY
            @Override // X.InterfaceC1599000rbT
            public final boolean LIZ() {
                int iLLIIJI;
                InterfaceC1598520rah interfaceC1598520rah;
                InterfaceC1598520rah interfaceC1598520rah2 = (InterfaceC1598520rah) this.LIZ.getViewInterface();
                if (interfaceC1598520rah2 != null) {
                    iLLIIJI = interfaceC1598520rah2.LLIIJI();
                } else {
                    iLLIIJI = 0;
                }
                C1598410raW c1598410raW = this.LIZ;
                if (iLLIIJI >= c1598410raW.c || c1598410raW.d.size() >= this.LIZ.g.LIZIZ() || ((interfaceC1598520rah = (InterfaceC1598520rah) this.LIZ.getViewInterface()) != null && interfaceC1598520rah.y2())) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1599000rbT
            public final void LIZIZ(C1598860rbF danmaku) {
                Intrinsics.checkNotNullParameter(danmaku, "danmaku");
                InterfaceC1598520rah interfaceC1598520rah = (InterfaceC1598520rah) this.LIZ.getViewInterface();
                if (interfaceC1598520rah != null) {
                    interfaceC1598520rah.LJLI(danmaku, false);
                }
            }
        });
        this.C = new C1598990rbS(new InterfaceC1599000rbT<BusinessConfigure>() { // from class: X.0raj
            @Override // X.InterfaceC1599000rbT
            public final boolean LIZ() {
                int iLLIIJI;
                InterfaceC1598520rah interfaceC1598520rah = (InterfaceC1598520rah) this.LIZ.getViewInterface();
                if (interfaceC1598520rah != null) {
                    iLLIIJI = interfaceC1598520rah.LLIIJI();
                } else {
                    iLLIIJI = 0;
                }
                if (iLLIIJI >= this.LIZ.c) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1599000rbT
            public final void LIZIZ(BusinessConfigure danmaku) {
                Intrinsics.checkNotNullParameter(danmaku, "danmaku");
                InterfaceC1598520rah interfaceC1598520rah = (InterfaceC1598520rah) this.LIZ.getViewInterface();
                if (interfaceC1598520rah != null) {
                    interfaceC1598520rah.LJLI(danmaku, false);
                }
            }
        });
        this.D = new C1598270raI(new InterfaceC1599000rbT<C1598210raC>() { // from class: X.0rag
            @Override // X.InterfaceC1599000rbT
            public final boolean LIZ() {
                int iLLIIJI;
                InterfaceC1598520rah interfaceC1598520rah = (InterfaceC1598520rah) this.LIZ.getViewInterface();
                if (interfaceC1598520rah != null) {
                    iLLIIJI = interfaceC1598520rah.LLIIJI();
                } else {
                    iLLIIJI = 0;
                }
                if (iLLIIJI >= this.LIZ.c) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1599000rbT
            public final void LIZIZ(C1598210raC c1598210raC) {
                C1598210raC danmaku = c1598210raC;
                Intrinsics.checkNotNullParameter(danmaku, "danmaku");
                InterfaceC1598520rah interfaceC1598520rah = (InterfaceC1598520rah) this.LIZ.getViewInterface();
                if (interfaceC1598520rah != null) {
                    interfaceC1598520rah.LJLI(danmaku.LIZ, false);
                }
            }
        });
        final ?? r0 = new InterfaceC1599000rbT<C1599840rcp>() { // from class: X.0ran
            @Override // X.InterfaceC1599000rbT
            public final boolean LIZ() {
                int iLLIIJI;
                InterfaceC1598520rah interfaceC1598520rah = (InterfaceC1598520rah) this.LIZ.getViewInterface();
                if (interfaceC1598520rah != null) {
                    iLLIIJI = interfaceC1598520rah.LLIIJI();
                } else {
                    iLLIIJI = 0;
                }
                if (iLLIIJI >= this.LIZ.c) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1599000rbT
            public final void LIZIZ(C1599840rcp danmaku) {
                Intrinsics.checkNotNullParameter(danmaku, "danmaku");
                InterfaceC1598520rah interfaceC1598520rah = (InterfaceC1598520rah) this.LIZ.getViewInterface();
                if (interfaceC1598520rah != null) {
                    interfaceC1598520rah.LJLI(danmaku, false);
                }
            }
        };
        this.E = new AbstractC1599010rbU<C1599840rcp>(r0) { // from class: X.0ram
            public final Deque<C1599840rcp> LIZJ;

            @Override // X.AbstractC1599010rbU
            public final Queue<C1599840rcp> LJII() {
                return this.LIZJ;
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [X.0rcp, java.lang.Object] */
            @Override // X.AbstractC1599010rbU
            public final C1599840rcp LJIIIZ() {
                return ((LinkedList) this.LIZJ).pollFirst();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(r0);
                Intrinsics.checkNotNullParameter(r0, "danmakuReceiver");
                this.LIZJ = new LinkedList();
            }
        };
    }

    public final void LJJJJLL() {
        IRoomContextService iRoomContextService;
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1591810rPs roomDataContext2;
        Disposable disposableSubscribe = RxBus.LIZJ().LIZIZ(C1598860rbF.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32(this, 418));
        if (disposableSubscribe != null) {
            this.h.add(disposableSubscribe);
        }
        Disposable disposableSubscribe2 = RxBus.LIZJ().LIZIZ(C1598210raC.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32(this, 419));
        if (disposableSubscribe2 != null) {
            this.h.add(disposableSubscribe2);
        }
        IRoomContextService iRoomContextService2 = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if ((iRoomContextService2 != null && (roomDataContext2 = iRoomContextService2.getRoomDataContext(this.mDataCenter, 0L)) != null && roomDataContext2.x0()) || ((iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class)) != null && (roomDataContext = iRoomContextService.getRoomDataContext(this.mDataCenter, 0L)) != null && Intrinsics.areEqual(roomDataContext.LLFZ(), Boolean.TRUE) && C06AH.LIZ().LIZLLL())) {
            EpisodeInteractivityTracer.LIZIZ("register first show listener");
            C07YZ.LIZ(this.f3488t);
            LJJJJZI(C902570ZMe.LIZ(this.mDataCenter));
            return;
        }
        LJJJJZI(false);
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter, X.C06GX
    public final void detachView() {
        IRoom value;
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1162204Zt<IRoom> room;
        long jLongValue;
        if (Intrinsics.areEqual(C1598460rab.LJ, Boolean.TRUE)) {
            HashMap map = (HashMap) C1598460rab.LIZLLL;
            if (!map.isEmpty()) {
                for (Map.Entry entry : map.entrySet()) {
                    if (((CharSequence) entry.getKey()).length() > 0) {
                        HashMap map2 = new HashMap();
                        map2.put("is_portrait", ProfileManager.VERSION);
                        String str = (String) entry.getKey();
                        str.toString();
                        map2.put("msg_type", str);
                        Long l = (Long) ((HashMap) C1598460rab.LIZ).get(entry.getKey());
                        if (l != null) {
                            jLongValue = l.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        map2.put("on_msg_cnt", String.valueOf(((Number) entry.getValue()).longValue()));
                        map2.put("user_id", C1598460rab.LJFF);
                        map2.put("room_id", C1598460rab.LJI);
                        if (jLongValue != 0) {
                            map2.put("on_msg_time", String.valueOf((((Number) entry.getValue()).floatValue() * 1.0f) / jLongValue));
                            MiddlewareLiveLogger.inst().sendLog("ttlive_interactivity_danmaku_performance", map2, new Object[0]);
                        }
                    }
                }
                ((HashMap) C1598460rab.LIZ).clear();
                C1598460rab.LIZIZ = 0L;
                C1598460rab.LIZJ = "";
                ((HashMap) C1598460rab.LIZLLL).clear();
            }
        }
        DataCenter dataCenter = this.mDataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        super.detachView();
        LJJL();
        LJJJJLI();
        QmiHandler.removeCallbacksAndMessages2(this.v.LJFF.d, null);
        this.x.getClass();
        this.y.LIZLLL();
        this.w.getClass();
        C1598850rbE c1598850rbE = this.B;
        Disposable disposable = c1598850rbE.LJFF;
        if (disposable != null) {
            disposable.dispose();
        }
        Iterator<Map.Entry<String, Disposable>> it = c1598850rbE.LJI.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().dispose();
        }
        c1598850rbE.LJI.clear();
        C1598990rbS c1598990rbS = this.C;
        MutableLiveData<Boolean> mutableLiveData = c1598990rbS.LIZLLL;
        if (mutableLiveData != null) {
            mutableLiveData.removeObserver(c1598990rbS.LJ);
        }
        c1598990rbS.LIZLLL = null;
        c1598990rbS.LIZJ = null;
        this.A.getClass();
        this.z.getClass();
        this.D.getClass();
        this.h.clear();
        EpisodeInteractivityTracer.LIZIZ("unregister first show listener");
        C07YZ.LIZIZ(this.f3488t);
        EpisodeInteractivityTracer.LIZIZ("unregister match first show listener");
        C07YZ.LIZIZ(this.u);
        if (this.p > 0 && this.q > 0.0f) {
            InteractivityMonitor.Event event = InteractivityMonitor.Event.DanmakuShowLatency;
            IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
            if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(this.mDataCenter, 0L)) != null && (room = roomDataContext.getRoom()) != null) {
                value = room.getValue();
            } else {
                value = null;
            }
            long j = (long) ((this.q / this.p) * 1000);
            Intrinsics.checkNotNullParameter(event, "event");
            C944720aaB c944720aaBLIZ = InteractivityMonitor.LIZ(event, value, null);
            c944720aaBLIZ.LJIIIZ(j);
            c944720aaBLIZ.LIZ().LIZ();
        }
        DanmakuMonitor.LIZJ(false);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            String key = kVData.getKey();
            if (key.hashCode() == -1836833765 && key.equals("cmd_widget_loaded")) {
                LJJJJLL();
            }
        }
    }

    public final void onGiftDanmakuEvent(C1598860rbF c1598860rbF) {
        InterfaceC1598520rah interfaceC1598520rah;
        c1598860rbF.LJIIIZ = System.currentTimeMillis();
        InterfaceC1598520rah interfaceC1598520rah2 = (InterfaceC1598520rah) getViewInterface();
        if (interfaceC1598520rah2 != null && interfaceC1598520rah2.isEnableLandscapeChat() && (interfaceC1598520rah = (InterfaceC1598520rah) getViewInterface()) != null && interfaceC1598520rah.q70()) {
            C1591370rPA.LIZJ(PSRoomStatValueNode.LandscapeDanmakuReceiveCount);
            this.B.LIZ(c1598860rbF);
        }
    }

    public final void onNormalBarrageEvent(C1598210raC c1598210raC) {
        InterfaceC1598520rah interfaceC1598520rah = (InterfaceC1598520rah) getViewInterface();
        if (interfaceC1598520rah != null && interfaceC1598520rah.isEnableLandscapeChat() && !((InterfaceC1598520rah) getViewInterface()).y2()) {
            C1591370rPA.LIZJ(PSRoomStatValueNode.LandscapeDanmakuReceiveCount);
            this.D.LIZ(c1598210raC);
        }
    }

    public final void LJJJLZIJ(boolean z) {
        InterfaceC1591810rPs roomDataContext;
        if (C1414580mo1.LIZ.getValue().booleanValue()) {
            IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
            if (iRoomContextService == null || (roomDataContext = iRoomContextService.getRoomDataContext(this.mDataCenter, 0L)) == null || !Intrinsics.areEqual(roomDataContext.LLFZ(), Boolean.TRUE)) {
                this.s = z;
                Iterator<InterfaceC1594020rTR> it = this.v.LIZJ.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    if (C1593990rTO.LIZLLL(it.next())) {
                        it.remove();
                    }
                }
            }
        }
    }

    public final boolean LJJJZ(IBaseLiveMessage iBaseLiveMessage) {
        Iterator it = ((ArrayList) this.i).iterator();
        while (it.hasNext()) {
            InterfaceC1598770rb6 interfaceC1598770rb6 = (InterfaceC1598770rb6) it.next();
            if (interfaceC1598770rb6.LIZ()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("intercept by [");
                sb.append(interfaceC1598770rb6.getName());
                sb.append("], type is ");
                sb.append(iBaseLiveMessage.getMessageMethod());
                sb.append(", msg id is ");
                sb.append(iBaseLiveMessage.getMessageId());
                C1598200raB.LIZ(StringBuilderCache.release(sb));
                return true;
            }
        }
        return false;
    }

    public final void LJJJJZ(InterfaceC1594020rTR interfaceC1594020rTR) {
        if (interfaceC1594020rTR == null) {
            return;
        }
        InterfaceC1598520rah interfaceC1598520rah = (InterfaceC1598520rah) getViewInterface();
        boolean z = false;
        if (interfaceC1598520rah != null && interfaceC1598520rah.isEnableLandscapeChat()) {
            if (!this.s && C1593990rTO.LIZLLL(interfaceC1594020rTR)) {
                return;
            }
            if (((InterfaceC1598520rah) getViewInterface()).y2() && !interfaceC1594020rTR.LIZIZ()) {
                return;
            }
            PSRoomStatValueNode pSRoomStatValueNode = PSRoomStatValueNode.LandscapeDanmakuReceiveCount;
            C1591370rPA.LIZJ(pSRoomStatValueNode);
            ILandscapeAreaCommon landscapeAreaCommon = interfaceC1594020rTR.getLandscapeAreaCommon();
            if (landscapeAreaCommon != null && landscapeAreaCommon.isShowHead()) {
                z = true;
            }
            boolean zLIZIZ = interfaceC1594020rTR.LIZIZ();
            if (interfaceC1594020rTR.isSelfSendFake()) {
                if (zLIZIZ) {
                    this.y.LIZ(new C1594050rTU(interfaceC1594020rTR));
                    C1591370rPA.LIZJ(pSRoomStatValueNode);
                    return;
                }
                if (z) {
                    this.x.LIZ(new C1594040rTT(interfaceC1594020rTR));
                    C1591370rPA.LIZJ(pSRoomStatValueNode);
                    return;
                } else {
                    if (interfaceC1594020rTR instanceof C1577360r2Z) {
                        LJJJLIIL((IDanmakuRichTextMessage) interfaceC1594020rTR);
                        return;
                    }
                    InterfaceC1598520rah interfaceC1598520rah2 = (InterfaceC1598520rah) getViewInterface();
                    if (interfaceC1598520rah2 == null) {
                        return;
                    }
                    interfaceC1598520rah2.LJLI(interfaceC1594020rTR, true);
                    return;
                }
            }
            if (zLIZIZ) {
                this.y.LIZ(new C1594050rTU(interfaceC1594020rTR));
                C1591370rPA.LIZJ(pSRoomStatValueNode);
                return;
            }
            if (z) {
                this.x.LIZ(new C1594040rTT(interfaceC1594020rTR));
                C1591370rPA.LIZJ(pSRoomStatValueNode);
            } else if (interfaceC1594020rTR.LJFF()) {
                this.w.LIZ(interfaceC1594020rTR);
                C1591370rPA.LIZJ(pSRoomStatValueNode);
            } else if (interfaceC1594020rTR instanceof C1577360r2Z) {
                LJJJLIIL((IDanmakuRichTextMessage) interfaceC1594020rTR);
            } else {
                this.v.LIZ(interfaceC1594020rTR);
                C1591370rPA.LIZJ(pSRoomStatValueNode);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJZI(boolean r5) {
        /*
            r4 = this;
            java.lang.Class<com.bytedance.android.livesdk.chatroom.IRoomContextService> r0 = com.bytedance.android.livesdk.chatroom.IRoomContextService.class
            com.bytedance.android.live.base.IService r3 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.livesdk.chatroom.IRoomContextService r3 = (com.bytedance.android.livesdk.chatroom.IRoomContextService) r3
            if (r3 == 0) goto L7d
            com.bytedance.ies.sdk.widgets.DataCenter r2 = r4.mDataCenter
            r0 = 0
            X.0rPs r1 = r3.getRoomDataContext(r2, r0)
            if (r1 == 0) goto L7d
            if (r5 == 0) goto L7e
            java.lang.String r0 = "register seek message manager"
            com.bytedance.android.livesdk.interactivity.api.seek.EpisodeInteractivityTracer.LIZIZ(r0)
            X.06ep r0 = r1.La()
            if (r0 == 0) goto L90
            java.lang.Object r1 = r0.getValue()
            com.ss.ugc.live.sdk.message.interfaces.IMessageManager r1 = (com.ss.ugc.live.sdk.message.interfaces.IMessageManager) r1
        L27:
            r4.mMessageManager = r1
            if (r1 == 0) goto L7d
            java.lang.String r0 = "WebcastGameCPUserDownloadMessage"
            r1.addMessageListener(r0, r4)
            com.ss.ugc.live.sdk.message.interfaces.IMessageManager r1 = r4.mMessageManager
            java.lang.String r0 = "WebcastChatMessage"
            r1.addMessageListener(r0, r4)
            com.ss.ugc.live.sdk.message.interfaces.IMessageManager r1 = r4.mMessageManager
            java.lang.String r0 = "WebcastRoomMessage"
            r1.addMessageListener(r0, r4)
            com.ss.ugc.live.sdk.message.interfaces.IMessageManager r1 = r4.mMessageManager
            java.lang.String r0 = "WebcastAudioChatMessage"
            r1.addMessageListener(r0, r4)
            com.ss.ugc.live.sdk.message.interfaces.IMessageManager r1 = r4.mMessageManager
            java.lang.String r0 = "WebcastEmojiChatMessage"
            r1.addMessageListener(r0, r4)
            X.05dw r0 = X.C1442105dw.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L61
            com.ss.ugc.live.sdk.message.interfaces.IMessageManager r1 = r4.mMessageManager
            java.lang.String r0 = "WebcastPrivilegeScreenChatMessage"
            r1.addMessageListener(r0, r4)
        L61:
            com.bytedance.android.live.core.setting.SettingKey<java.lang.Boolean> r0 = X.C07HU.LIZJ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L76
            com.ss.ugc.live.sdk.message.interfaces.IMessageManager r1 = r4.mMessageManager
            java.lang.String r0 = "WebcastScreenChatMessage"
            r1.addMessageListener(r0, r4)
        L76:
            com.ss.ugc.live.sdk.message.interfaces.IMessageManager r1 = r4.mMessageManager
            java.lang.String r0 = "WebcastNotifyEffectMessage"
            r1.addMessageListener(r0, r4)
        L7d:
            return
        L7e:
            java.lang.String r0 = "register realtime message manager"
            com.bytedance.android.livesdk.interactivity.api.seek.EpisodeInteractivityTracer.LIZIZ(r0)
            X.06ep r0 = r1.LJIIL()
            if (r0 == 0) goto L90
            java.lang.Object r1 = r0.getValue()
            com.ss.ugc.live.sdk.message.interfaces.IMessageManager r1 = (com.ss.ugc.live.sdk.message.interfaces.IMessageManager) r1
            goto L27
        L90:
            r1 = 0
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1598410raW.LJJJJZI(boolean):void");
    }

    public final void LJJJLIIL(final IDanmakuRichTextMessage iDanmakuRichTextMessage) {
        int scalingRate;
        InterfaceC1598520rah interfaceC1598520rah = (InterfaceC1598520rah) getViewInterface();
        if (interfaceC1598520rah == null) {
            return;
        }
        int i = interfaceC1598520rah.Y20().LJ.LIZ;
        C1586890rHw c1586890rHwLIZ = C1586540rHN.LIZ(iDanmakuRichTextMessage, i);
        int iOh1 = interfaceC1598520rah.Oh1();
        for (RenderPiece renderPiece : c1586890rHwLIZ.LIZ) {
            ITextPieceImage imageValue = renderPiece.getImageValue();
            if (imageValue != null && imageValue.getScalingRate() != 0.0f) {
                float f = i;
                if (((int) (imageValue.getScalingRate() * f)) > iOh1 - C1621630sBy.LIZJ(4.0f)) {
                    scalingRate = iOh1 - C1621630sBy.LIZJ(4.0f);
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
                if (iDanmakuRichTextMessage instanceof C1577510r2o) {
                    C1577510r2o c1577510r2o = (C1577510r2o) iDanmakuRichTextMessage;
                    if (c1577510r2o.getDefaultContent().length() > 0) {
                        imageValue.setEnableTextWhenFailed(true);
                        renderPiece.setText(c1577510r2o.getDefaultContent());
                    }
                }
            }
        }
        C1589500rM9.LIZJ(c1586890rHwLIZ, new InterfaceC1589520rMB() { // from class: X.0ra9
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
                LJ(rendResult.LIZ);
            }

            public final void LJ(SpannableString spannableString) {
                iDanmakuRichTextMessage.setRenderSpan(spannableString);
                C1591370rPA.LIZJ(PSRoomStatValueNode.LandscapeDanmakuReceiveCount);
                IDanmakuRichTextMessage iDanmakuRichTextMessage2 = iDanmakuRichTextMessage;
                if (iDanmakuRichTextMessage2 instanceof InterfaceC1594020rTR) {
                    this.v.LIZ(iDanmakuRichTextMessage2);
                    return;
                }
                if (iDanmakuRichTextMessage2 instanceof IPrivilegeScreenChatMessage) {
                    this.A.LIZ(new C1598160ra7((IPrivilegeScreenChatMessage) iDanmakuRichTextMessage2));
                    C1591370rPA.LIZJ(PSRoomStatValueNode.PaidDanmakuReceiveCount);
                } else {
                    if (!(iDanmakuRichTextMessage2 instanceof IScreenMessage)) {
                        return;
                    }
                    this.z.LIZ(new C1598170ra8((IScreenMessage) iDanmakuRichTextMessage2));
                }
            }

            @Override // X.InterfaceC1589520rMB
            public final void LIZJ(SpannableString spannable, C1596560rXX info) {
                Intrinsics.checkNotNullParameter(spannable, "spannable");
                Intrinsics.checkNotNullParameter(info, "info");
                LJ(spannable);
            }
        }, null, true, 16);
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter
    /* renamed from: LJJJJL, reason: merged with bridge method [inline-methods] */
    public final void attachView(InterfaceC1598520rah interfaceC1598520rah) {
        PublicScreenHeatState value;
        InterfaceC1702406ep<InterfaceC1599400rc7> interfaceC1702406epU00;
        InterfaceC1599400rc7 value2;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtTV;
        InterfaceC1702406ep<InterfaceC1599400rc7> interfaceC1702406epU002;
        InterfaceC1599400rc7 value3;
        InterfaceC1162204Zt<C961520b1H> interfaceC1162204ZtS3;
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1702406ep<InterfaceC1599400rc7> interfaceC1702406epU003;
        InterfaceC1599400rc7 value4;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtTV2;
        InterfaceC1702406ep<InterfaceC1599400rc7> interfaceC1702406epU004;
        InterfaceC1599400rc7 value5;
        InterfaceC1162204Zt<C961520b1H> interfaceC1162204ZtS32;
        InterfaceC1702406ep<InterfaceC1599400rc7> interfaceC1702406epU005;
        InterfaceC1599400rc7 value6;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtTV3;
        InterfaceC1702406ep<InterfaceC1599400rc7> interfaceC1702406epU006;
        InterfaceC1599400rc7 value7;
        InterfaceC1162204Zt<C961520b1H> interfaceC1162204ZtS33;
        InterfaceC1162204Zt<? extends PublicScreenHeatState> interfaceC1162204ZtIL0;
        String currentUserIdStr;
        InterfaceC1591810rPs roomDataContext2;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value8;
        String string;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        super.attachView((C1598410raW) interfaceC1598520rah);
        MutableLiveData<Boolean> value9 = null;
        if (Intrinsics.areEqual(C1598460rab.LJ, Boolean.TRUE)) {
            ((HashMap) C1598460rab.LIZ).clear();
            C1598460rab.LIZIZ = 0L;
            C1598460rab.LIZJ = "";
            ((HashMap) C1598460rab.LIZLLL).clear();
            IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
            String str = "0";
            if (iMiddlewareUserService == null || (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) == null || (currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr()) == null) {
                currentUserIdStr = "0";
            }
            C1598460rab.LJFF = currentUserIdStr;
            IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
            if (iRoomContextService != null && (roomDataContext2 = iRoomContextService.getRoomDataContext(null, 0L)) != null && (room = roomDataContext2.getRoom()) != null && (value8 = room.getValue()) != null && (string = Long.valueOf(value8.getRoomId()).toString()) != null) {
                str = string;
            }
            C1598460rab.LJI = str;
        }
        DanmakuStateHelper danmakuStateHelper = this.v.LJFF;
        danmakuStateHelper.getClass();
        InterfaceC1585630rFu interfaceC1585630rFuLJI = C1578090r3k.LJI();
        if (interfaceC1585630rFuLJI == null || (interfaceC1162204ZtIL0 = interfaceC1585630rFuLJI.IL0()) == null || (value = interfaceC1162204ZtIL0.getValue()) == null) {
            value = PublicScreenHeatState.DEFAULT;
        }
        int i = C774340UIz.LIZ[value.ordinal()];
        if (i != 1) {
            if (i != 2) {
                InterfaceC1583400rCJ interfaceC1583400rCJLJ = C1578090r3k.LJ();
                if (interfaceC1583400rCJLJ != null && (interfaceC1702406epU006 = interfaceC1583400rCJLJ.U00()) != null && (value7 = interfaceC1702406epU006.getValue()) != null && (interfaceC1162204ZtS33 = value7.S3()) != null) {
                    interfaceC1162204ZtS33.setValue(new C961520b1H(0, 0.2f));
                }
                InterfaceC1583400rCJ interfaceC1583400rCJLJ2 = C1578090r3k.LJ();
                if (interfaceC1583400rCJLJ2 != null && (interfaceC1702406epU005 = interfaceC1583400rCJLJ2.U00()) != null && (value6 = interfaceC1702406epU005.getValue()) != null && (interfaceC1162204ZtTV3 = value6.tV()) != null) {
                    interfaceC1162204ZtTV3.setValue(1);
                }
            } else {
                InterfaceC1583400rCJ interfaceC1583400rCJLJ3 = C1578090r3k.LJ();
                if (interfaceC1583400rCJLJ3 != null && (interfaceC1702406epU004 = interfaceC1583400rCJLJ3.U00()) != null && (value5 = interfaceC1702406epU004.getValue()) != null && (interfaceC1162204ZtS32 = value5.S3()) != null) {
                    interfaceC1162204ZtS32.setValue(new C961520b1H(0, 0.4f));
                }
                InterfaceC1583400rCJ interfaceC1583400rCJLJ4 = C1578090r3k.LJ();
                if (interfaceC1583400rCJLJ4 != null && (interfaceC1702406epU003 = interfaceC1583400rCJLJ4.U00()) != null && (value4 = interfaceC1702406epU003.getValue()) != null && (interfaceC1162204ZtTV2 = value4.tV()) != null) {
                    interfaceC1162204ZtTV2.setValue(2);
                }
            }
        } else {
            InterfaceC1583400rCJ interfaceC1583400rCJLJ5 = C1578090r3k.LJ();
            if (interfaceC1583400rCJLJ5 != null && (interfaceC1702406epU002 = interfaceC1583400rCJLJ5.U00()) != null && (value3 = interfaceC1702406epU002.getValue()) != null && (interfaceC1162204ZtS3 = value3.S3()) != null) {
                interfaceC1162204ZtS3.setValue(new C961520b1H(0, 0.4f));
            }
            InterfaceC1583400rCJ interfaceC1583400rCJLJ6 = C1578090r3k.LJ();
            if (interfaceC1583400rCJLJ6 != null && (interfaceC1702406epU00 = interfaceC1583400rCJLJ6.U00()) != null && (value2 = interfaceC1702406epU00.getValue()) != null && (interfaceC1162204ZtTV = value2.tV()) != null) {
                interfaceC1162204ZtTV.setValue(0);
            }
        }
        danmakuStateHelper.d.sendEmptyMessageDelayed(DanmakuStateHelper.Companion.HandlerMessage.UPDATE_COMMENT_MESSAGE_STATE.ordinal(), danmakuStateHelper.c.LIZ);
        this.x.getClass();
        this.w.getClass();
        this.y.getClass();
        this.B.getClass();
        C1598990rbS c1598990rbS = this.C;
        DataCenter dataCenter = this.mDataCenter;
        c1598990rbS.getClass();
        IRoomContextService iRoomContextService2 = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService2 != null && (roomDataContext = iRoomContextService2.getRoomDataContext(dataCenter, 0L)) != null) {
            c1598990rbS.LIZJ = roomDataContext.qb();
            InterfaceC1162204Zt<MutableLiveData<Boolean>> interfaceC1162204ZtJ5 = roomDataContext.j5();
            if (interfaceC1162204ZtJ5 != null) {
                value9 = interfaceC1162204ZtJ5.getValue();
            }
            c1598990rbS.LIZLLL = value9;
        }
        this.A.getClass();
        this.z.getClass();
        this.D.getClass();
        if (new SettingKey<Boolean>() { // from class: X.0Unf
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            LJJJJLL();
            return;
        }
        DataCenter dataCenter2 = this.mDataCenter;
        if (dataCenter2 == null) {
            return;
        }
        dataCenter2.observeForever("cmd_widget_loaded", this);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        IBaseLiveMessage iBaseLiveMessage;
        long jLongValue;
        InterfaceC1598520rah interfaceC1598520rah;
        InterfaceC1598520rah interfaceC1598520rah2;
        IDanmakuRichTextMessage iDanmakuRichTextMessage;
        InterfaceC1598520rah interfaceC1598520rah3;
        Context context;
        String strLJJIIJ;
        ICommonChatMessage iCommonChatMessage;
        InterfaceC1598520rah interfaceC1598520rah4;
        if ((iMessage instanceof IBaseLiveMessage) && (iBaseLiveMessage = (IBaseLiveMessage) iMessage) != null) {
            Map<String, Long> map = C1598460rab.LIZ;
            String messageMethod = iBaseLiveMessage.getMessageMethod();
            if (messageMethod == null) {
                messageMethod = "";
            }
            Boolean bool = C1598460rab.LJ;
            Boolean bool2 = Boolean.TRUE;
            if (Intrinsics.areEqual(bool, bool2) && messageMethod.length() != 0) {
                C1598460rab.LIZIZ = System.nanoTime();
                C1598460rab.LIZJ = messageMethod;
            }
            String messageMethod2 = iBaseLiveMessage.getMessageMethod();
            long jLongValue2 = 1;
            if (messageMethod2 != null) {
                switch (messageMethod2.hashCode()) {
                    case -1367943111:
                        if (messageMethod2.equals("WebcastRoomMessage")) {
                            if (LJJJZ(iBaseLiveMessage)) {
                                return;
                            }
                            IRoomMessage iRoomMessage = (IRoomMessage) iBaseLiveMessage;
                            if (iRoomMessage.getSupprotLandscape()) {
                                ICommonChatMessage iCommonChatMessage2 = (ICommonChatMessage) ((FlexModel) C21248617yr.LIZLLL(ICommonChatMessage.class));
                                iCommonChatMessage2.setContent(iRoomMessage.getContent());
                                iCommonChatMessage2.setMessageMethod("WebcastChatMessage");
                                InterfaceC1594020rTR.LLLII.getClass();
                                LJJJJZ(C1577500r2n.LIZ(iCommonChatMessage2));
                                break;
                            }
                        }
                        break;
                    case -1142270555:
                        if (messageMethod2.equals("WebcastPrivilegeScreenChatMessage")) {
                            IPrivilegeScreenChatMessage iPrivilegeScreenChatMessage = (IPrivilegeScreenChatMessage) iBaseLiveMessage;
                            if (!TextUtils.isEmpty(iPrivilegeScreenChatMessage.getContent()) && (interfaceC1598520rah4 = (InterfaceC1598520rah) getViewInterface()) != null && interfaceC1598520rah4.isEnableLandscapeChat() && !((InterfaceC1598520rah) getViewInterface()).y2()) {
                                if ((iPrivilegeScreenChatMessage.isLocalInsertMsg() && iPrivilegeScreenChatMessage.getSelfFakeRichContent() != null) || iPrivilegeScreenChatMessage.getRichText() != null) {
                                    LJJJLIIL(iPrivilegeScreenChatMessage);
                                } else {
                                    C1591370rPA.LIZJ(PSRoomStatValueNode.LandscapeDanmakuReceiveCount);
                                    C1591370rPA.LIZJ(PSRoomStatValueNode.PaidDanmakuReceiveCount);
                                    this.A.LIZ(new C1598160ra7(iPrivilegeScreenChatMessage));
                                }
                            }
                            DanmakuMonitor.LIZLLL(1, Long.valueOf(iPrivilegeScreenChatMessage.getMessageId()));
                            break;
                        }
                        break;
                    case 41447196:
                        if (messageMethod2.equals("WebcastChatMessage")) {
                            if ((iBaseLiveMessage instanceof ICommonChatMessage) && (iCommonChatMessage = (ICommonChatMessage) iBaseLiveMessage) != null) {
                                iCommonChatMessage.setDanmakuReceiveTime(System.currentTimeMillis());
                            }
                            if (LJJJZ(iBaseLiveMessage)) {
                                return;
                            }
                            InterfaceC1594020rTR.LLLII.getClass();
                            LJJJJZ(C1577500r2n.LIZ(iBaseLiveMessage));
                            break;
                        }
                        break;
                    case 166407042:
                        if (messageMethod2.equals("WebcastGameCPUserDownloadMessage")) {
                            InterfaceC1598520rah interfaceC1598520rah5 = (InterfaceC1598520rah) getViewInterface();
                            if ((interfaceC1598520rah5 != null && interfaceC1598520rah5.isScreenPortrait()) || !(iBaseLiveMessage instanceof IGameCPUserDownloadMessage) || C1558105we.LIZ.getValue().LIZ() == 0) {
                                return;
                            }
                            IGameCPUserDownloadMessage iGameCPUserDownloadMessage = (IGameCPUserDownloadMessage) iBaseLiveMessage;
                            if (iGameCPUserDownloadMessage.getDownloadCount() < 1) {
                                return;
                            }
                            InterfaceC1598520rah interfaceC1598520rah6 = (InterfaceC1598520rah) getViewInterface();
                            if (interfaceC1598520rah6 != null && interfaceC1598520rah6.isEnableLandscapeChat() && !((InterfaceC1598520rah) getViewInterface()).y2()) {
                                if (((int) iGameCPUserDownloadMessage.getDownloadCount()) == 1) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(iGameCPUserDownloadMessage.getUserNickName());
                                    sb.append(' ');
                                    sb.append(iGameCPUserDownloadMessage.getDownloadContent());
                                    sb.append(iGameCPUserDownloadMessage.getGameName());
                                    strLJJIIJ = StringBuilderCache.release(sb);
                                } else {
                                    strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f1197b6, iGameCPUserDownloadMessage.getUserNickName(), LiveCountDisplayUtil.getDisplayCount(iGameCPUserDownloadMessage.getDownloadCount()), iGameCPUserDownloadMessage.getDownloadContent(), iGameCPUserDownloadMessage.getGameName());
                                }
                                C1598710rb0 c1598710rb0 = new C1598710rb0();
                                if (strLJJIIJ == null) {
                                    strLJJIIJ = "";
                                }
                                c1598710rb0.LIZ = strLJJIIJ;
                                c1598710rb0.LIZIZ = Integer.valueOf(R.drawable.__res_0x7f08681e);
                                c1598710rb0.LIZJ = Integer.valueOf(R.drawable.__res_0x7f08681d);
                                C1598800rb9 c1598800rb9 = new C1598800rb9(c1598710rb0.LIZ, c1598710rb0.LIZIZ, c1598710rb0.LIZJ, new String[]{"#FFFFFF"});
                                C1591370rPA.LIZJ(PSRoomStatValueNode.LandscapeDanmakuReceiveCount);
                                this.D.LIZ(new C1598210raC(c1598800rb9));
                                break;
                            }
                        }
                        break;
                    case 561258746:
                        if (messageMethod2.equals("WebcastNotifyEffectMessage")) {
                            if (!new SettingKey<Boolean>() { // from class: X.081b
                                {
                                    Boolean bool3 = Boolean.TRUE;
                                }
                            }.getValue().booleanValue()) {
                                return;
                            }
                            INotifyEffectMessage iNotifyEffectMessage = (INotifyEffectMessage) iBaseLiveMessage;
                            if ((new SettingKey<Boolean>() { // from class: X.081e
                                {
                                    Boolean bool3 = Boolean.TRUE;
                                }
                            }.getValue().booleanValue() || iNotifyEffectMessage.getCombinedText() != null) && iNotifyEffectMessage.getSupportLandscape() && (interfaceC1598520rah3 = (InterfaceC1598520rah) getViewInterface()) != null && interfaceC1598520rah3.isEnableLandscapeChat() && !((InterfaceC1598520rah) getViewInterface()).y2()) {
                                C1591370rPA.LIZJ(PSRoomStatValueNode.LandscapeDanmakuReceiveCount);
                                ALambdaS916S0100000_32 aLambdaS916S0100000_32 = new ALambdaS916S0100000_32(this, 921);
                                IWidget iWidget = (IWidget) getViewInterface();
                                if (iWidget != null) {
                                    context = iWidget.getContext();
                                } else {
                                    context = null;
                                }
                                new C1599840rcp(iNotifyEffectMessage, aLambdaS916S0100000_32, context, C1598590rao.LIZ(this.mDataCenter, null));
                                break;
                            }
                        }
                        break;
                    case 1163169388:
                        if (messageMethod2.equals("WebcastAudioChatMessage")) {
                            if (LJJJZ(iBaseLiveMessage)) {
                                return;
                            }
                            IAudioChatMessage iAudioChatMessage = (IAudioChatMessage) iBaseLiveMessage;
                            if (!TextUtils.isEmpty(iAudioChatMessage.getChatContent())) {
                                ICommonChatMessage iCommonChatMessage3 = (ICommonChatMessage) ((FlexModel) C21248617yr.LIZLLL(ICommonChatMessage.class));
                                iCommonChatMessage3.setContent(iAudioChatMessage.getChatContent());
                                iCommonChatMessage3.setMessageMethod("WebcastChatMessage");
                                InterfaceC1594020rTR.LLLII.getClass();
                                LJJJJZ(C1577500r2n.LIZ(iCommonChatMessage3));
                                break;
                            }
                        }
                        break;
                    case 1906410492:
                        if (messageMethod2.equals("WebcastEmojiChatMessage")) {
                            if (LJJJZ(iBaseLiveMessage)) {
                                return;
                            }
                            if (C1447220nef.LIZ.getValue().booleanValue()) {
                                IEmojiChatMessage iEmojiChatMessage = (IEmojiChatMessage) iBaseLiveMessage;
                                if (iEmojiChatMessage.getEmojiContent() != null && (interfaceC1598520rah2 = (InterfaceC1598520rah) getViewInterface()) != null && interfaceC1598520rah2.isEnableLandscapeChat() && !((InterfaceC1598520rah) getViewInterface()).y2()) {
                                    InterfaceC1594020rTR.LLLII.getClass();
                                    InterfaceC1594020rTR interfaceC1594020rTRLIZ = C1577500r2n.LIZ(iEmojiChatMessage);
                                    if ((interfaceC1594020rTRLIZ instanceof C1577510r2o) && (iDanmakuRichTextMessage = (C1577510r2o) interfaceC1594020rTRLIZ) != null) {
                                        LJJJLIIL(iDanmakuRichTextMessage);
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                    case 2129329488:
                        if (messageMethod2.equals("WebcastScreenChatMessage")) {
                            IScreenMessage iScreenMessage = (IScreenMessage) iBaseLiveMessage;
                            if (!TextUtils.isEmpty(iScreenMessage.getChatContent()) && (interfaceC1598520rah = (InterfaceC1598520rah) getViewInterface()) != null && interfaceC1598520rah.isEnableLandscapeChat() && (!((InterfaceC1598520rah) getViewInterface()).y2() || iScreenMessage.isOfficialDanmaku())) {
                                if (iScreenMessage.isOfficialDanmaku()) {
                                    InterfaceC1594020rTR.LLLII.getClass();
                                    LJJJJZ(C1577500r2n.LIZ(iScreenMessage));
                                    break;
                                } else if (iScreenMessage.getRichText() != null) {
                                    LJJJLIIL(iScreenMessage);
                                    break;
                                } else {
                                    this.z.LIZ(new C1598170ra8(iScreenMessage));
                                    C1591370rPA.LIZJ(PSRoomStatValueNode.LandscapeDanmakuReceiveCount);
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
            if (Intrinsics.areEqual(bool, bool2) && C1598460rab.LIZJ.length() != 0) {
                long jNanoTime = System.nanoTime() - C1598460rab.LIZIZ;
                Map<String, Long> map2 = C1598460rab.LIZLLL;
                String str = C1598460rab.LIZJ;
                HashMap map3 = (HashMap) map2;
                Long l = (Long) map3.get(str);
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = jNanoTime + 0;
                }
                map3.put(str, Long.valueOf(jLongValue));
                Map<String, Long> map4 = C1598460rab.LIZ;
                String str2 = C1598460rab.LIZJ;
                HashMap map5 = (HashMap) map4;
                Long l2 = (Long) map5.get(str2);
                if (l2 != null) {
                    jLongValue2 = l2.longValue();
                }
                map5.put(str2, Long.valueOf(jLongValue2));
                C1598460rab.LIZIZ = 0L;
                C1598460rab.LIZJ = "";
            }
        }
    }

    public final void LJJJLL(BarrageSettingArea barrageSettingArea, BarrageSettingFont barrageSettingFont) {
        int i = -1;
        if (barrageSettingArea == BarrageSettingArea.FULL) {
            if (barrageSettingFont != null && (i = C1598880rbH.LIZIZ[barrageSettingFont.ordinal()]) == 1) {
                this.c = 5;
                return;
            }
            if (i != 2) {
                if (i != 3) {
                    this.c = 6;
                    return;
                } else {
                    this.c = 15;
                    return;
                }
            }
            this.c = 6;
            return;
        }
        if (barrageSettingArea == BarrageSettingArea.HALF) {
            if (barrageSettingFont != null) {
                int i2 = C1598880rbH.LIZIZ[barrageSettingFont.ordinal()];
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 == 3) {
                            this.c = 7;
                            return;
                        }
                    } else {
                        this.c = 5;
                        return;
                    }
                } else {
                    this.c = 3;
                    return;
                }
            }
            this.c = 5;
            return;
        }
        if (barrageSettingArea != BarrageSettingArea.TOP) {
            return;
        }
        this.c = 2;
    }
}
