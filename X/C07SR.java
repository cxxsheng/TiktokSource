package X;

import Y.AConsumerS91S0100000_3;
import Y.AObjectS143S0100000_3;
import Y.ARunnableS342S0100000_3;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IAudioChatMessage;
import com.bytedance.android.live.base.model.message.ICommonChatMessage;
import com.bytedance.android.live.base.model.message.IEmojiChatMessage;
import com.bytedance.android.live.base.model.message.ILandscapeAreaCommon;
import com.bytedance.android.live.base.model.message.ILandscapeAreaCommonIm;
import com.bytedance.android.live.base.model.message.IScreenMessage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.ReplayMessageTracer;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.comment.ReplayCommentStatisticLog;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.barrage.ReplayMessageHandlePopup;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.ReplayABSettingKeys;
import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.ReplayConfigSettingKeys;
import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.config.ReplayBarrageSetting;
import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.config.ReplayBarrageSettingFont;
import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.config.ReplayBarrageSettingSpeed;
import com.bytedance.android.livesdk.message.model.VSShowChatMessageCommentRoleConfig;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.vs.model.message.VSMessageType;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VideoResolutionItem;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.videoshop.context.VideoContext;
import com.ss.android.videoshop.entity.PlayEntity;
import com.ss.android.videoshop.mediaview.SimpleMediaView;
import com.ss.ugc.live.barrage.barrage.AbsBarrage;
import com.ss.ugc.live.barrage.controller.ScrollBarrageController;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.07SR, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07SR extends LiveRecyclableWidget implements OnMessageListener, Observer<KVData>, C07SM, InterfaceC1726506ii {
    public static int w = 5;
    public IMessageManager a;
    public InterfaceC1908507Su b;
    public ScrollBarrageController c;
    public InterfaceC1908507Su d;
    public C1609610rsa e;
    public boolean f;
    public C1907507Sk i;
    public C07SV j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public ReplayMessageHandlePopup f1256m;
    public CompositeDisposable n;
    public C1908207Sr q;
    public C1738106ka r;
    public final Set<AbsBarrage> g = new HashSet();
    public final C1908807Sx h = ReplayConfigSettingKeys.REPLAY_DANMAKU_CONFIG.getValue();
    public float o = 1.0f;
    public ReplayDataContext p = null;
    public final C07SX s = new C07SX(new InterfaceC1907907So<C07SS>() { // from class: X.07SW
        @Override // X.InterfaceC1907907So
        public final /* bridge */ /* synthetic */ void LIZJ(C07SS c07ss) {
        }

        @Override // X.InterfaceC1907907So
        public final boolean LIZ() {
            ScrollBarrageController scrollBarrageController;
            if (this.LIZ.isViewValid()) {
                C07SR c07sr = this.LIZ;
                if (c07sr.b != null && (scrollBarrageController = c07sr.c) != null && ((LinkedList) scrollBarrageController.LIZJ).size() + ((LinkedList) scrollBarrageController.LIZIZ).size() < C07SR.w) {
                    return true;
                }
                return false;
            }
            return false;
        }

        @Override // X.InterfaceC1907907So
        public final void LIZIZ(C07SS c07ss) {
            this.LIZ.th(c07ss);
        }
    });

    /* renamed from: t, reason: collision with root package name */
    public final C07SY f1257t = new C07SY(new InterfaceC1907907So<C07SS>() { // from class: X.07SZ
        @Override // X.InterfaceC1907907So
        public final /* bridge */ /* synthetic */ void LIZJ(C07SS c07ss) {
        }

        @Override // X.InterfaceC1907907So
        public final boolean LIZ() {
            if (this.LIZ.isViewValid()) {
                C07SR c07sr = this.LIZ;
                if (c07sr.b != null && c07sr.c != null && ((HashSet) c07sr.g).size() < 2) {
                    return true;
                }
                return false;
            }
            return false;
        }

        @Override // X.InterfaceC1907907So
        public final void LIZIZ(C07SS c07ss) {
            this.LIZ.th(c07ss);
        }
    });
    public final C07SK u = new C07SK();
    public final C1907707Sm v = new C1907707Sm(this);

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d40e0;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C07SM
    public final void LLJJJJJIL() {
        ScrollBarrageController scrollBarrageController = this.c;
        if (scrollBarrageController != null) {
            scrollBarrageController.LJJIIZ = false;
        }
        C1609610rsa c1609610rsa = this.e;
        if (c1609610rsa != null) {
            c1609610rsa.LJIILL = false;
        }
    }

    @Override // X.C07SM
    public final void vs0() {
        ScrollBarrageController scrollBarrageController = this.c;
        if (scrollBarrageController != null) {
            scrollBarrageController.LJJIIZ = true;
        }
        C1609610rsa c1609610rsa = this.e;
        if (c1609610rsa != null) {
            c1609610rsa.LJIILL = true;
        }
    }

    public final boolean Kg() {
        DataCenter dataCenter = this.dataCenter;
        ReplayDataContext.Q.getClass();
        if (C1704406f9.LIZIZ(dataCenter) != null && ReplayABSettingKeys.LIVE_REPLAY_DANMU_USE_SURFACEVIEW.getValue().booleanValue()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final boolean isScreenPortrait() {
        if (C1711606gJ.LIZ(C1726006id.class) == null) {
            return super.isScreenPortrait();
        }
        return super.isScreenPortrait();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onStop() {
        super.onStop();
        ScrollBarrageController scrollBarrageController = this.c;
        if (scrollBarrageController != null) {
            scrollBarrageController.LJIIJJI();
            C1609610rsa c1609610rsa = this.e;
            if (c1609610rsa != null) {
                c1609610rsa.LJIIJJI();
            }
        }
    }

    public final boolean uh() {
        if (C1704806fD.LIZ(this.dataCenter)) {
            return !C1704806fD.LIZIZ(this.dataCenter);
        }
        PluginProperty<VideoResolutionItem> pluginProperty = AnonymousClass0731.LIZ;
        return AnonymousClass0731.LJII.LIZ().booleanValue();
    }

    @Override // X.C07SM
    public final void LLLFFI() {
        ((LinkedList) this.f1257t.LIZLLL()).clear();
        ((LinkedList) this.s.LIZLLL()).clear();
        ScrollBarrageController scrollBarrageController = this.c;
        if (scrollBarrageController != null) {
            scrollBarrageController.LIZIZ();
        }
        C1609610rsa c1609610rsa = this.e;
        if (c1609610rsa != null) {
            c1609610rsa.LIZIZ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Lc() {
        /*
            r3 = this;
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r3.dataCenter
            if (r0 == 0) goto L52
            X.06xd r0 = X.C06JH.LIZ()
            if (r0 == 0) goto L52
            X.06xd r0 = X.C06JH.LIZ()
            com.bytedance.android.livesdkapi.depend.model.live.episode.Episode r1 = r0.a
            if (r1 == 0) goto L52
            com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus r0 = r1.getRoomAuthStatus()
            if (r0 == 0) goto L52
            com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus r0 = r1.getRoomAuthStatus()
            boolean r2 = r0.isEnableChat()
            r3.f = r2
            r3.LLLFFI()
            if (r2 == 0) goto L53
            com.bytedance.android.livesdk.sharedpref.PluginProperty<com.bytedance.android.livesdkapi.depend.model.live.episode.VideoResolutionItem> r0 = X.AnonymousClass0731.LIZ
            com.bytedance.android.livesdk.sharedpref.PluginProperty<java.lang.Boolean> r0 = X.AnonymousClass0731.LJII
            java.lang.Object r0 = r0.LIZ()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L53
            r0 = 1
        L38:
            boolean r0 = r3.Jg(r0)
            r3.Ah(r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "VSDanmakuWidget canCommentStatusChanged: "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.livesdk.chatroom.replay.interactionmsg.ReplayMessageTracer.LIZIZ(r0)
        L52:
            return
        L53:
            r0 = 0
            goto L38
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C07SR.Lc():void");
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onStart() {
        super.onStart();
        ScrollBarrageController scrollBarrageController = this.c;
        if (scrollBarrageController != null) {
            scrollBarrageController.LJIILIIL();
            C1609610rsa c1609610rsa = this.e;
            if (c1609610rsa != null) {
                c1609610rsa.LJIILIIL();
            }
            if (C1704306f8.LIZIZ == ((Episode) this.dataCenter.get("data_vs_episode_data", (String) new Episode())).getIdExt()) {
                DataCenter dataCenter = this.dataCenter;
                ReplayDataContext.Q.getClass();
                if (C1704406f9.LIZIZ(dataCenter) != null && VideoContext.getVideoContext(this.context) != null && !VideoContext.getVideoContext(this.context).isPlaying()) {
                    this.c.LJJIIZ = true;
                    C1609610rsa c1609610rsa2 = this.e;
                    if (c1609610rsa2 != null) {
                        c1609610rsa2.LJIILL = true;
                        return;
                    }
                    return;
                }
            }
            if (VideoContext.getVideoContext(this.context) == null || !VideoContext.getVideoContext(this.context).isPlaying()) {
                return;
            }
            this.c.LJJIIZ = false;
            C1609610rsa c1609610rsa3 = this.e;
            if (c1609610rsa3 == null) {
                return;
            }
            c1609610rsa3.LJIILL = false;
        }
    }

    public final void zh() {
        C1738106ka c1738106ka = this.r;
        if (c1738106ka != null && c1738106ka.LJIIL()) {
            w = 1;
            return;
        }
        C07SV c07sv = this.j;
        if (c07sv == null) {
            return;
        }
        float f = c07sv.LIZIZ * 0.75f;
        ReplayBarrageSettingFont replayBarrageSettingFont = c07sv.LIZJ;
        if (f > 0.5f) {
            int i = C076X.LIZ[replayBarrageSettingFont.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            w = 10;
                            return;
                        }
                        return;
                    }
                    w = 6;
                    return;
                }
                w = 5;
                return;
            }
            w = 4;
            return;
        }
        if (f > 0.33f && f <= 0.5f) {
            int i2 = C076X.LIZ[replayBarrageSettingFont.ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 != 4) {
                            return;
                        }
                        w = 7;
                        return;
                    }
                    w = 5;
                    return;
                }
                w = 3;
                return;
            }
            w = 2;
            return;
        }
        if (f > 0.33f) {
            return;
        }
        w = 2;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        IMessageManager iMessageManager = this.a;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
        ScrollBarrageController scrollBarrageController = this.c;
        if (scrollBarrageController != null) {
            scrollBarrageController.LJIIL();
        }
        if (C1704906fE.LIZ() != null) {
            C1704906fE.LIZ().LIZIZ(this);
        }
        C1609610rsa c1609610rsa = this.e;
        if (c1609610rsa != null) {
            c1609610rsa.LJIJ();
            this.e.LJIIL();
        }
        InterfaceC1908507Su interfaceC1908507Su = this.b;
        if (interfaceC1908507Su != null) {
            interfaceC1908507Su.LIZ(this.c);
            if (Kg() && (viewGroup2 = this.containerView) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, (View) this.b);
            }
        }
        InterfaceC1908507Su interfaceC1908507Su2 = this.d;
        if (interfaceC1908507Su2 != null) {
            interfaceC1908507Su2.LIZ(this.e);
            if (Kg() && (viewGroup = this.containerView) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, (View) this.d);
            }
        }
        this.dataCenter.removeObserver(this);
        ((LinkedList) this.f1257t.LIZLLL()).clear();
        this.s.getClass();
        this.u.LJFF();
        ((HashSet) this.g).clear();
        CompositeDisposable compositeDisposable = this.n;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        C1908207Sr c1908207Sr = this.q;
        if (c1908207Sr != null) {
            Iterator it = ((ArrayList) c1908207Sr.LIZ).iterator();
            while (it.hasNext()) {
                ((InterfaceC1908707Sw) it.next()).release();
            }
            ((ArrayList) c1908207Sr.LIZ).clear();
            c1908207Sr.LIZIZ = null;
        }
    }

    public final void Lg() {
        ReplayDataContext replayDataContext;
        boolean z;
        ReplayDataContext replayDataContext2;
        if (this.contentView == null) {
            return;
        }
        if (!isScreenPortrait() ? C1724406iN.LIZJ(this.dataCenter) || ((C07F3.LIZLLL().LIZ.getValue() != null && C07F3.LIZLLL().LIZ.getValue().booleanValue()) || ((replayDataContext = this.p) != null && replayDataContext.ul1().getValue().intValue() != 0)) : C1724406iN.LIZJ(this.dataCenter) || ((replayDataContext2 = this.p) != null && replayDataContext2.ul1().getValue().intValue() != 0)) {
            z = true;
            if (this.p != null && !isScreenPortrait()) {
                this.o = 0.2f;
            } else {
                this.o = 0.3f;
            }
            if (Kg()) {
                ScrollBarrageController scrollBarrageController = this.c;
                if (scrollBarrageController != null) {
                    float f = this.o;
                    C1607210roi c1607210roi = scrollBarrageController.LIZ;
                    if (c1607210roi != null) {
                        Iterator<AbsBarrage> it = c1607210roi.iterator();
                        while (true) {
                            C1607220roj c1607220roj = (C1607220roj) it;
                            if (!c1607220roj.hasNext()) {
                                break;
                            } else {
                                ((AbsBarrage) c1607220roj.next()).LJIILIIL(f);
                            }
                        }
                    }
                    Deque<AbsBarrage> deque = scrollBarrageController.LIZIZ;
                    if (deque != null) {
                        Iterator<AbsBarrage> it2 = deque.iterator();
                        while (it2.hasNext()) {
                            it2.next().LJIILIIL(f);
                        }
                    }
                    Deque<AbsBarrage> deque2 = scrollBarrageController.LIZJ;
                    if (deque2 != null) {
                        Iterator<AbsBarrage> it3 = deque2.iterator();
                        while (it3.hasNext()) {
                            it3.next().LJIILIIL(f);
                        }
                    }
                }
                C1609610rsa c1609610rsa = this.e;
                if (c1609610rsa != null) {
                    float f2 = this.o;
                    C1607210roi c1607210roi2 = c1609610rsa.LIZ;
                    if (c1607210roi2 != null) {
                        Iterator<AbsBarrage> it4 = c1607210roi2.iterator();
                        while (true) {
                            C1607220roj c1607220roj2 = (C1607220roj) it4;
                            if (!c1607220roj2.hasNext()) {
                                break;
                            } else {
                                ((AbsBarrage) c1607220roj2.next()).LJIILIIL(f2);
                            }
                        }
                    }
                    Deque<AbsBarrage> deque3 = c1609610rsa.LIZIZ;
                    if (deque3 != null) {
                        Iterator<AbsBarrage> it5 = deque3.iterator();
                        while (it5.hasNext()) {
                            it5.next().LJIILIIL(f2);
                        }
                    }
                    Deque<AbsBarrage> deque4 = c1609610rsa.LIZJ;
                    if (deque4 != null) {
                        Iterator<AbsBarrage> it6 = deque4.iterator();
                        while (it6.hasNext()) {
                            it6.next().LJIILIIL(f2);
                        }
                    }
                }
            } else {
                View view = this.contentView;
                if (view != null) {
                    view.setAlpha(this.o);
                }
            }
        } else {
            z = false;
            this.o = 1.0f;
            if (Kg()) {
                ScrollBarrageController scrollBarrageController2 = this.c;
                if (scrollBarrageController2 != null) {
                    C1607210roi c1607210roi3 = scrollBarrageController2.LIZ;
                    if (c1607210roi3 != null) {
                        Iterator<AbsBarrage> it7 = c1607210roi3.iterator();
                        while (true) {
                            C1607220roj c1607220roj3 = (C1607220roj) it7;
                            if (!c1607220roj3.hasNext()) {
                                break;
                            } else {
                                ((AbsBarrage) c1607220roj3.next()).LJIIL();
                            }
                        }
                    }
                    Deque<AbsBarrage> deque5 = scrollBarrageController2.LIZIZ;
                    if (deque5 != null) {
                        Iterator<AbsBarrage> it8 = deque5.iterator();
                        while (it8.hasNext()) {
                            it8.next().LJIIL();
                        }
                    }
                    Deque<AbsBarrage> deque6 = scrollBarrageController2.LIZJ;
                    if (deque6 != null) {
                        Iterator<AbsBarrage> it9 = deque6.iterator();
                        while (it9.hasNext()) {
                            it9.next().LJIIL();
                        }
                    }
                }
                C1609610rsa c1609610rsa2 = this.e;
                if (c1609610rsa2 != null) {
                    c1609610rsa2.LJIJ();
                }
            } else {
                View view2 = this.contentView;
                if (view2 != null) {
                    view2.setAlpha(this.o);
                }
            }
        }
        InterfaceC1908507Su interfaceC1908507Su = this.b;
        if (interfaceC1908507Su != null) {
            interfaceC1908507Su.setEnableTouch(!z);
        }
        InterfaceC1908507Su interfaceC1908507Su2 = this.d;
        if (interfaceC1908507Su2 != null) {
            interfaceC1908507Su2.setEnableTouch(!z);
        }
    }

    public final C07SV Ig(ReplayBarrageSetting replayBarrageSetting) {
        C07SV c07sv = new C07SV(replayBarrageSetting.getBarrageArea(), replayBarrageSetting.getFontSize(), replayBarrageSetting.getAlpha(), replayBarrageSetting.getSpeed());
        c07sv.LJI = Kg();
        return c07sv;
    }

    public final boolean Jg(boolean z) {
        if (!this.f) {
            return false;
        }
        if (C1704806fD.LIZ(this.dataCenter)) {
            return C1704806fD.LIZIZ(this.dataCenter);
        }
        return z;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        KVData kVData = (KVData) obj;
        if (kVData != null && kVData.getData() != null && TextUtils.equals("data_room_comment_status", kVData.getKey())) {
            Lc();
        }
    }

    public final int vh(C07SV c07sv) {
        int iLJIL;
        float f;
        ViewGroup viewGroup = this.containerView;
        boolean z = false;
        if (viewGroup == null) {
            return 0;
        }
        if (viewGroup.getHeight() > 0) {
            iLJIL = this.containerView.getHeight();
        } else {
            iLJIL = C1621630sBy.LJIL();
        }
        C1738106ka c1738106ka = this.r;
        if (c1738106ka != null && c1738106ka.LJIIL()) {
            f = 0.5f;
        } else {
            f = 0.75f;
        }
        int i = (int) (iLJIL * f * c07sv.LIZIZ);
        boolean zIsScreenPortrait = isScreenPortrait();
        C1738106ka c1738106ka2 = this.r;
        if (c1738106ka2 != null && c1738106ka2.LJIIL()) {
            z = true;
        }
        c07sv.LIZIZ(i, zIsScreenPortrait, z);
        return i;
    }

    public final void Ah(boolean z) {
        int i;
        int i2;
        Object obj = this.b;
        int i3 = 8;
        int i4 = 4;
        if (obj instanceof View) {
            View view = (View) obj;
            if (z) {
                i = 0;
            } else {
                i = 4;
            }
            view.setVisibility(i);
            if (Kg()) {
                View view2 = (View) this.b;
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                view2.setVisibility(i2);
            }
        }
        Object obj2 = this.d;
        if (obj2 instanceof View) {
            View view3 = (View) obj2;
            if (!z) {
                i4 = 0;
            }
            view3.setVisibility(i4);
            if (Kg()) {
                View view4 = (View) this.d;
                if (!z) {
                    i3 = 0;
                }
                view4.setVisibility(i3);
            }
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage message) {
        C1908207Sr c1908207Sr;
        C07SS c07ss;
        if (isViewValid() && (c1908207Sr = this.q) != null) {
            c1908207Sr.getClass();
            Intrinsics.checkNotNullParameter(message, "message");
            Iterator it = ((ArrayList) c1908207Sr.LIZ).iterator();
            while (it.hasNext()) {
                if (((InterfaceC1908707Sw) it.next()).LIZ(message)) {
                    return;
                }
            }
            C07T8 c07t8 = c1908207Sr.LIZIZ;
            if (c07t8 == null) {
                return;
            }
            C07SR c07sr = ((C1908607Sv) c07t8).LIZ;
            c07sr.getClass();
            C07SS.LIZ.getClass();
            if (message instanceof C07SE) {
                final C07SE c07se = (C07SE) message;
                c07ss = new C07SS(c07se) { // from class: X.07Sc
                    public final C07SE LIZIZ;

                    @Override // X.C07SS
                    public final String LIZ() {
                        return C1906607Sb.LIZ(this);
                    }

                    @Override // X.C07SS
                    public final boolean LIZIZ() {
                        return this.LIZIZ.LIZIZ();
                    }

                    @Override // X.C07SS
                    public final List<String> LIZJ() {
                        return this.LIZIZ.LIZJ();
                    }

                    @Override // X.C07SS
                    public final String LIZLLL() {
                        return C1906607Sb.LIZIZ(this);
                    }

                    @Override // X.C07SS
                    public final boolean LJFF() {
                        return C1906607Sb.LIZJ(this);
                    }

                    @Override // X.C07SS
                    public final boolean LJI() {
                        return C1906607Sb.LIZLLL(this);
                    }

                    @Override // X.C07SS
                    public final long getAgreeMsgId() {
                        return this.LIZIZ.getAgreeMsgId();
                    }

                    @Override // X.C07SS
                    public final ILandscapeAreaCommon getLandscapeAreaCommon() {
                        return this.LIZIZ.getLandscapeAreaCommon();
                    }

                    @Override // X.C07SS
                    public final C07SQ getMedal() {
                        return this.LIZIZ.getMedal();
                    }

                    @Override // X.C07SS
                    public final long getMessageId() {
                        return this.LIZIZ.getMessageId();
                    }

                    @Override // X.C07SS
                    public final IBaseUser getUserInfo() {
                        return this.LIZIZ.getUserInfo();
                    }

                    @Override // X.C07SS
                    public final boolean isSelfSendFake() {
                        return this.LIZIZ.isSelfSendFake();
                    }

                    @Override // X.C07SS
                    public final String LJ() {
                        C0A6Y officialCommentConfig = this.LIZIZ.getOfficialCommentConfig();
                        if (officialCommentConfig != null) {
                            return officialCommentConfig.LIZ;
                        }
                        return null;
                    }

                    @Override // X.C07SS
                    public final String LJII() {
                        VSShowChatMessageCommentRoleConfig vSShowChatMessageCommentRoleConfigLJIJJLI = this.LIZIZ.LJIJJLI();
                        if (vSShowChatMessageCommentRoleConfigLJIJJLI != null) {
                            return vSShowChatMessageCommentRoleConfigLJIJJLI.getCharactorName();
                        }
                        return null;
                    }

                    @Override // X.C07SS
                    public final IImageModel LJIIIIZZ() {
                        VSShowChatMessageCommentRoleConfig vSShowChatMessageCommentRoleConfigLJIJJLI = this.LIZIZ.LJIJJLI();
                        if (vSShowChatMessageCommentRoleConfigLJIJJLI != null) {
                            return vSShowChatMessageCommentRoleConfigLJIJJLI.getCharactorAvatar();
                        }
                        return null;
                    }

                    @Override // X.C07SS
                    public final CharSequence getChatContent() {
                        String charactorName;
                        StringBuilder sb = StringBuilderCache.get();
                        VSShowChatMessageCommentRoleConfig vSShowChatMessageCommentRoleConfigLJIJJLI = this.LIZIZ.LJIJJLI();
                        String str = "";
                        if (vSShowChatMessageCommentRoleConfigLJIJJLI == null || (charactorName = vSShowChatMessageCommentRoleConfigLJIJJLI.getCharactorName()) == null) {
                            charactorName = "";
                        }
                        sb.append(charactorName);
                        String chatContent = this.LIZIZ.getChatContent();
                        if (chatContent != null) {
                            str = chatContent;
                        }
                        sb.append(str);
                        return StringBuilderCache.release(sb);
                    }

                    {
                        Intrinsics.checkNotNullParameter(c07se, "showChatMessage");
                        this.LIZIZ = c07se;
                    }
                };
            } else if (message instanceof ICommonChatMessage) {
                final ICommonChatMessage iCommonChatMessage = (ICommonChatMessage) message;
                if (iCommonChatMessage == null) {
                    return;
                } else {
                    c07ss = new C07SS(iCommonChatMessage) { // from class: X.07TE
                        public final ICommonChatMessage LIZIZ;

                        @Override // X.C07SS
                        public final boolean LIZIZ() {
                            return false;
                        }

                        @Override // X.C07SS
                        public final String LJ() {
                            return null;
                        }

                        @Override // X.C07SS
                        public final String LJII() {
                            return "";
                        }

                        @Override // X.C07SS
                        public final IImageModel LJIIIIZZ() {
                            return null;
                        }

                        @Override // X.C07SS
                        public final /* bridge */ /* synthetic */ C07SQ getMedal() {
                            return null;
                        }

                        @Override // X.C07SS
                        public final String LIZ() {
                            return C1906607Sb.LIZ(this);
                        }

                        @Override // X.C07SS
                        public final String LIZLLL() {
                            return C1906607Sb.LIZIZ(this);
                        }

                        @Override // X.C07SS
                        public final boolean LJFF() {
                            return C1906607Sb.LIZJ(this);
                        }

                        @Override // X.C07SS
                        public final boolean LJI() {
                            return C1906607Sb.LIZLLL(this);
                        }

                        @Override // X.C07SS
                        public final long getAgreeMsgId() {
                            return this.LIZIZ.getAgreeMsgId();
                        }

                        @Override // X.C07SS
                        public final ILandscapeAreaCommon getLandscapeAreaCommon() {
                            return this.LIZIZ.getLandscapeAreaCommon();
                        }

                        @Override // X.C07SS
                        public final long getMessageId() {
                            return this.LIZIZ.getMessageId();
                        }

                        @Override // X.C07SS
                        public final IBaseUser getUserInfo() {
                            return this.LIZIZ.getUserInfo();
                        }

                        @Override // X.C07SS
                        public final boolean isSelfSendFake() {
                            return this.LIZIZ.isSelfSendFake();
                        }

                        @Override // X.C07SS
                        public final List<String> LIZJ() {
                            ILandscapeAreaCommonIm landscapeAreaCommon = this.LIZIZ.getLandscapeAreaCommon();
                            if (landscapeAreaCommon != null) {
                                return landscapeAreaCommon.getColorList();
                            }
                            return null;
                        }

                        @Override // X.C07SS
                        public final CharSequence getChatContent() {
                            String content = this.LIZIZ.getContent();
                            if (content == null) {
                                return "";
                            }
                            return content;
                        }

                        {
                            Intrinsics.checkNotNullParameter(iCommonChatMessage, "chatMessage");
                            this.LIZIZ = iCommonChatMessage;
                        }
                    };
                }
            } else if (message instanceof IScreenMessage) {
                final IScreenMessage iScreenMessage = (IScreenMessage) message;
                c07ss = new C07SS(iScreenMessage) { // from class: X.07TD
                    public final IScreenMessage LIZIZ;

                    @Override // X.C07SS
                    public final List<String> LIZJ() {
                        return null;
                    }

                    @Override // X.C07SS
                    public final String LJII() {
                        return "";
                    }

                    @Override // X.C07SS
                    public final IImageModel LJIIIIZZ() {
                        return null;
                    }

                    @Override // X.C07SS
                    public final long getAgreeMsgId() {
                        return 0L;
                    }

                    @Override // X.C07SS
                    public final ILandscapeAreaCommon getLandscapeAreaCommon() {
                        return null;
                    }

                    @Override // X.C07SS
                    public final /* bridge */ /* synthetic */ C07SQ getMedal() {
                        return null;
                    }

                    @Override // X.C07SS
                    public final boolean isSelfSendFake() {
                        return false;
                    }

                    @Override // X.C07SS
                    public final String LIZ() {
                        return C1906607Sb.LIZ(this);
                    }

                    @Override // X.C07SS
                    public final boolean LIZIZ() {
                        return this.LIZIZ.isOfficialDanmaku();
                    }

                    @Override // X.C07SS
                    public final String LIZLLL() {
                        return C1906607Sb.LIZIZ(this);
                    }

                    @Override // X.C07SS
                    public final boolean LJFF() {
                        return C1906607Sb.LIZJ(this);
                    }

                    @Override // X.C07SS
                    public final boolean LJI() {
                        return C1906607Sb.LIZLLL(this);
                    }

                    @Override // X.C07SS
                    public final long getMessageId() {
                        return this.LIZIZ.getMessageId();
                    }

                    @Override // X.C07SS
                    public final IBaseUser getUserInfo() {
                        return this.LIZIZ.getUserInfo();
                    }

                    @Override // X.C07SS
                    public final String LJ() {
                        C07TF effect = this.LIZIZ.getEffect();
                        if (effect != null) {
                            return ((C2493509j8) effect).LIZJ;
                        }
                        return null;
                    }

                    @Override // X.C07SS
                    public final CharSequence getChatContent() {
                        String chatContent = this.LIZIZ.getChatContent();
                        if (chatContent == null) {
                            return "";
                        }
                        return chatContent;
                    }

                    {
                        Intrinsics.checkNotNullParameter(iScreenMessage, "screenMessage");
                        this.LIZIZ = iScreenMessage;
                    }
                };
            } else if (message instanceof IAudioChatMessage) {
                final IAudioChatMessage iAudioChatMessage = (IAudioChatMessage) message;
                c07ss = new C07SS(iAudioChatMessage) { // from class: X.07Se
                    public final IAudioChatMessage LIZIZ;

                    @Override // X.C07SS
                    public final boolean LIZIZ() {
                        return false;
                    }

                    @Override // X.C07SS
                    public final List<String> LIZJ() {
                        return null;
                    }

                    @Override // X.C07SS
                    public final String LJ() {
                        return null;
                    }

                    @Override // X.C07SS
                    public final String LJII() {
                        return "";
                    }

                    @Override // X.C07SS
                    public final IImageModel LJIIIIZZ() {
                        return null;
                    }

                    @Override // X.C07SS
                    public final long getAgreeMsgId() {
                        return 0L;
                    }

                    @Override // X.C07SS
                    public final ILandscapeAreaCommon getLandscapeAreaCommon() {
                        return null;
                    }

                    @Override // X.C07SS
                    public final /* bridge */ /* synthetic */ C07SQ getMedal() {
                        return null;
                    }

                    @Override // X.C07SS
                    public final String LIZ() {
                        return C1906607Sb.LIZ(this);
                    }

                    @Override // X.C07SS
                    public final String LIZLLL() {
                        return C1906607Sb.LIZIZ(this);
                    }

                    @Override // X.C07SS
                    public final boolean LJFF() {
                        return C1906607Sb.LIZJ(this);
                    }

                    @Override // X.C07SS
                    public final boolean LJI() {
                        return C1906607Sb.LIZLLL(this);
                    }

                    @Override // X.C07SS
                    public final long getMessageId() {
                        return this.LIZIZ.getMessageId();
                    }

                    @Override // X.C07SS
                    public final IBaseUser getUserInfo() {
                        return this.LIZIZ.getUserInfo();
                    }

                    @Override // X.C07SS
                    public final boolean isSelfSendFake() {
                        return this.LIZIZ.isInsert();
                    }

                    @Override // X.C07SS
                    public final CharSequence getChatContent() {
                        String chatContent = this.LIZIZ.getChatContent();
                        if (chatContent == null) {
                            return "";
                        }
                        return chatContent;
                    }

                    {
                        Intrinsics.checkNotNullParameter(iAudioChatMessage, "audioChatMessage");
                        this.LIZIZ = iAudioChatMessage;
                    }
                };
            } else {
                if (!(message instanceof IEmojiChatMessage)) {
                    return;
                }
                final IEmojiChatMessage iEmojiChatMessage = (IEmojiChatMessage) message;
                c07ss = new C07SS(iEmojiChatMessage) { // from class: X.07Sf
                    public final IEmojiChatMessage LIZIZ;

                    @Override // X.C07SS
                    public final boolean LIZIZ() {
                        return false;
                    }

                    @Override // X.C07SS
                    public final List<String> LIZJ() {
                        return null;
                    }

                    @Override // X.C07SS
                    public final String LJ() {
                        return null;
                    }

                    @Override // X.C07SS
                    public final String LJII() {
                        return "";
                    }

                    @Override // X.C07SS
                    public final IImageModel LJIIIIZZ() {
                        return null;
                    }

                    @Override // X.C07SS
                    public final long getAgreeMsgId() {
                        return 0L;
                    }

                    @Override // X.C07SS
                    public final CharSequence getChatContent() {
                        return "";
                    }

                    @Override // X.C07SS
                    public final ILandscapeAreaCommon getLandscapeAreaCommon() {
                        return null;
                    }

                    @Override // X.C07SS
                    public final /* bridge */ /* synthetic */ C07SQ getMedal() {
                        return null;
                    }

                    @Override // X.C07SS
                    public final String LIZ() {
                        return C1906607Sb.LIZ(this);
                    }

                    @Override // X.C07SS
                    public final String LIZLLL() {
                        return C1906607Sb.LIZIZ(this);
                    }

                    @Override // X.C07SS
                    public final boolean LJFF() {
                        return C1906607Sb.LIZJ(this);
                    }

                    @Override // X.C07SS
                    public final boolean LJI() {
                        return C1906607Sb.LIZLLL(this);
                    }

                    @Override // X.C07SS
                    public final long getMessageId() {
                        return this.LIZIZ.getMessageId();
                    }

                    @Override // X.C07SS
                    public final IBaseUser getUserInfo() {
                        return this.LIZIZ.getUserInfo();
                    }

                    @Override // X.C07SS
                    public final boolean isSelfSendFake() {
                        return this.LIZIZ.isInsert();
                    }

                    {
                        Intrinsics.checkNotNullParameter(iEmojiChatMessage, "emojiChatMessage");
                        this.LIZIZ = iEmojiChatMessage;
                    }
                };
            }
            if (!c07sr.f) {
                return;
            }
            if (c07ss.isSelfSendFake()) {
                c07sr.th(c07ss);
                return;
            }
            if (c07ss.LIZIZ()) {
                C07SY c07sy = c07sr.f1257t;
                c07sy.getClass();
                if (((LinkedList) c07sy.LIZIZ).size() >= 100) {
                    ((LinkedList) c07sy.LIZIZ).removeFirst();
                }
                ((LinkedList) c07sy.LIZIZ).add(c07ss);
                c07sy.LIZJ();
                return;
            }
            C07SX c07sx = c07sr.s;
            c07sx.getClass();
            if (((LinkedList) c07sx.LIZIZ).size() >= 100) {
                ((LinkedList) c07sx.LIZIZ).removeFirst();
            }
            ((LinkedList) c07sx.LIZIZ).add(c07ss);
            c07sx.LIZJ();
        }
    }

    public final void wh(C07SS c07ss) {
        final int iIntValue;
        Object obj;
        Object obj2;
        if (c07ss == null) {
            return;
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && dataCenter.get("video_first_frame_record", (String) 0) != null) {
            iIntValue = ((Integer) this.dataCenter.get("video_first_frame_record", (String) 0)).intValue();
        } else {
            iIntValue = -1;
        }
        final boolean z = !AnonymousClass0701.LJ().LIZLLL(c07ss.getChatContent());
        final long messageId = c07ss.getMessageId();
        final boolean zLJFF = c07ss.LJFF();
        final String strLIZ = c07ss.LIZ();
        final String strLIZLLL = c07ss.LIZLLL();
        final boolean zIsSelfSendFake = c07ss.isSelfSendFake();
        new Object(messageId, zLJFF, z, strLIZ, strLIZLLL, iIntValue, zIsSelfSendFake) { // from class: X.07SG
            public final long LIZ;
            public final boolean LIZIZ;
            public final boolean LIZJ;
            public final String LIZLLL;
            public final String LJ;
            public final int LJFF;
            public final boolean LJI;

            public final boolean equals(Object obj3) {
                if (this == obj3) {
                    return true;
                }
                if (!(obj3 instanceof C07SG)) {
                    return false;
                }
                C07SG c07sg = (C07SG) obj3;
                return this.LIZ == c07sg.LIZ && this.LIZIZ == c07sg.LIZIZ && this.LIZJ == c07sg.LIZJ && Intrinsics.areEqual(this.LIZLLL, c07sg.LIZLLL) && Intrinsics.areEqual(this.LJ, c07sg.LJ) && this.LJFF == c07sg.LJFF && this.LJI == c07sg.LJI;
            }

            public final int hashCode() {
                long j = this.LIZ;
                int i = ((((((int) (j ^ (j >>> 32))) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
                String str = this.LIZLLL;
                int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
                String str2 = this.LJ;
                return ((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LJFF) * 31) + (this.LJI ? 1231 : 1237);
            }

            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("CommentClickLogData(commentID=");
                sb.append(this.LIZ);
                sb.append(", isCommentPlusOne=");
                sb.append(this.LIZIZ);
                sb.append(", hasEmoji=");
                sb.append(this.LIZJ);
                sb.append(", commentColor=");
                sb.append(this.LIZLLL);
                sb.append(", commentType=");
                sb.append(this.LJ);
                sb.append(", startWatchRecord=");
                sb.append(this.LJFF);
                sb.append(", isSelfSendFake=");
                sb.append(this.LJI);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            {
                this.LIZ = messageId;
                this.LIZIZ = zLJFF;
                this.LIZJ = z;
                this.LIZLLL = strLIZ;
                this.LJ = strLIZLLL;
                this.LJFF = iIntValue;
                this.LJI = zIsSelfSendFake;
            }
        };
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null) {
            HashMap mapLIZ = ReplayCommentStatisticLog.LIZ(dataCenter2);
            Pair[] pairArr = new Pair[7];
            pairArr[0] = TuplesKt.to("comment_id", String.valueOf(messageId));
            String str = ProfileManager.VERSION;
            if (!zLJFF) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            pairArr[1] = TuplesKt.to("is_vs_comment_plus1", obj);
            if (!z) {
                obj2 = "0";
            } else {
                obj2 = ProfileManager.VERSION;
            }
            pairArr[2] = TuplesKt.to("vs_is_emoji", obj2);
            pairArr[3] = TuplesKt.to("vs_comment_colour", strLIZ);
            pairArr[4] = TuplesKt.to("vs_comment_type", strLIZLLL);
            pairArr[5] = TuplesKt.to("vs_start_watch_record", String.valueOf(iIntValue));
            if (!zIsSelfSendFake) {
                str = "0";
            }
            pairArr[6] = TuplesKt.to("is_comment_sender", str);
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : mapMutableMapOf.entrySet()) {
                if (entry.getValue() != null) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            mapLIZ.putAll(new HashMap(linkedHashMap));
            C1721806hx.LIZ(dataCenter2).LIZLLL("comment_click", mapLIZ, new Object[0]);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0164  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void th(final X.C07SS r23) {
        /*
            Method dump skipped, instructions count: 454
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C07SR.th(X.07SS):void");
    }

    public final void xh(ReplayBarrageSetting replayBarrageSetting) {
        if (this.c == null) {
            return;
        }
        C07SV c07svIg = Ig(replayBarrageSetting);
        this.j = c07svIg;
        int iVh = vh(c07svIg);
        this.k = iVh;
        this.c.LJIJJ(new C1609660rsf(this.j.LIZ.LIZ, iVh, this.l));
        zh();
        ScrollBarrageController scrollBarrageController = this.c;
        int i = (int) ((this.j.LIZLLL / 100.0f) * 255.0f);
        C1607210roi c1607210roi = scrollBarrageController.LIZ;
        if (c1607210roi != null) {
            Iterator<AbsBarrage> it = c1607210roi.iterator();
            while (true) {
                C1607220roj c1607220roj = (C1607220roj) it;
                if (!c1607220roj.hasNext()) {
                    break;
                }
                AbsBarrage absBarrage = (AbsBarrage) c1607220roj.next();
                absBarrage.LJIIL.LIZ = i;
                absBarrage.LJIIIIZZ().setAlpha(i);
            }
        }
        Deque<AbsBarrage> deque = scrollBarrageController.LIZIZ;
        if (deque != null) {
            for (AbsBarrage absBarrage2 : deque) {
                absBarrage2.LJIIL.LIZ = i;
                absBarrage2.LJIIIIZZ().setAlpha(i);
            }
        }
        Deque<AbsBarrage> deque2 = scrollBarrageController.LIZJ;
        if (deque2 != null) {
            for (AbsBarrage absBarrage3 : deque2) {
                absBarrage3.LJIIL.LIZ = i;
                absBarrage3.LJIIIIZZ().setAlpha(i);
            }
        }
        C1609610rsa c1609610rsa = this.e;
        if (c1609610rsa != null) {
            c1609610rsa.LJIILLIIL = new C1609660rsf(this.j.LIZ.LIZ, this.k, this.l);
            c1609610rsa.LJIILIIL.invalidate();
            C1609610rsa c1609610rsa2 = this.e;
            int i2 = (int) (this.j.LIZLLL * 2.55f);
            C1607210roi c1607210roi2 = c1609610rsa2.LIZ;
            if (c1607210roi2 != null) {
                Iterator<AbsBarrage> it2 = c1607210roi2.iterator();
                while (true) {
                    C1607220roj c1607220roj2 = (C1607220roj) it2;
                    if (!c1607220roj2.hasNext()) {
                        break;
                    }
                    AbsBarrage absBarrage4 = (AbsBarrage) c1607220roj2.next();
                    absBarrage4.LJIIL.LIZ = i2;
                    absBarrage4.LJIIIIZZ().setAlpha(i2);
                }
            }
            Deque<AbsBarrage> deque3 = c1609610rsa2.LIZIZ;
            if (deque3 != null) {
                for (AbsBarrage absBarrage5 : deque3) {
                    absBarrage5.LJIIL.LIZ = i2;
                    absBarrage5.LJIIIIZZ().setAlpha(i2);
                }
            }
            Deque<AbsBarrage> deque4 = c1609610rsa2.LIZJ;
            if (deque4 != null) {
                for (AbsBarrage absBarrage6 : deque4) {
                    absBarrage6.LJIIL.LIZ = i2;
                    absBarrage6.LJIIIIZZ().setAlpha(i2);
                }
            }
        }
        this.f1257t.LIZJ();
        this.s.LIZJ();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        VideoContext videoContext;
        SimpleMediaView simpleMediaView;
        PlayEntity playEntity;
        int iLJIL;
        DataCenter dataCenter = this.dataCenter;
        C1704406f9 c1704406f9 = ReplayDataContext.Q;
        c1704406f9.getClass();
        this.p = C1704406f9.LIZIZ(dataCenter);
        this.r = (C1738106ka) C1711606gJ.LIZ(C1738106ka.class);
        this.i = new C1907507Sk(this.context, this.dataCenter);
        C1908207Sr c1908207Sr = new C1908207Sr();
        ((ArrayList) c1908207Sr.LIZ).add(new InterfaceC1908707Sw() { // from class: X.07Sg
            @Override // X.InterfaceC1908707Sw
            public final void release() {
            }

            @Override // X.InterfaceC1908707Sw
            public final boolean LIZ(IMessage message) {
                Intrinsics.checkNotNullParameter(message, "message");
                String messageMethod = message.getMessageMethod();
                VSMessageType vSMessageType = VSMessageType.INSTANCE;
                if (!Intrinsics.areEqual(messageMethod, C1712206gP.LIZ(vSMessageType.getVS_CHAT())) && !Intrinsics.areEqual(message.getMessageMethod(), C1712206gP.LIZ(vSMessageType.getCHAT())) && !Intrinsics.areEqual(message.getMessageMethod(), C1712206gP.LIZ(vSMessageType.getSCREEN())) && !Intrinsics.areEqual(message.getMessageMethod(), C1712206gP.LIZ(vSMessageType.getAUDIO_CHAT()))) {
                    return true;
                }
                return false;
            }
        });
        this.q = c1908207Sr;
        c1908207Sr.LIZIZ = new C1908607Sv(this);
        if (this.p != null) {
            AnonymousClass0731.LJIILLIIL.LIZ().booleanValue();
            ReplayMessageTracer.LIZIZ("register seek message manager");
            DataCenter dataCenter2 = this.dataCenter;
            c1704406f9.getClass();
            ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter2);
            if (replayDataContextLIZIZ != null) {
                IMessageManager value = replayDataContextLIZIZ.jl1().getValue();
                this.a = value;
                if (value != null) {
                    VSMessageType vSMessageType = VSMessageType.INSTANCE;
                    value.addMessageListener(C1712206gP.LIZ(vSMessageType.getVS_CHAT()), this);
                    this.a.addMessageListener(C1712206gP.LIZ(vSMessageType.getCHAT()), this);
                    this.a.addMessageListener(C1712206gP.LIZ(vSMessageType.getSCREEN()), this);
                    this.a.addMessageListener(C1712206gP.LIZ(vSMessageType.getAUDIO_CHAT()), this);
                }
            }
        }
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            if (viewGroup.getHeight() > 0) {
                iLJIL = this.containerView.getHeight();
            } else {
                iLJIL = C1621630sBy.LJIL();
            }
            this.k = iLJIL;
        }
        this.l = (int) ((C1621630sBy.LJJI() / Math.max(this.h.LIZ(), 1)) * 1000.0f);
        PluginProperty<Boolean> pluginProperty = AnonymousClass0731.LJIIJ;
        if (pluginProperty.LIZ().booleanValue()) {
            PluginProperty<ReplayBarrageSetting> pluginProperty2 = AnonymousClass0731.LJIIIIZZ;
            ReplayBarrageSetting replayBarrageSettingLIZ = pluginProperty2.LIZ();
            replayBarrageSettingLIZ.setAlpha(75.0f);
            C289910BHu.LJ(pluginProperty2, replayBarrageSettingLIZ);
            C289910BHu.LJ(pluginProperty, Boolean.FALSE);
        }
        AbstractC1711206gF abstractC1711206gFLIZ = C1711606gJ.LIZ(C1726006id.class);
        if (abstractC1711206gFLIZ != null && abstractC1711206gFLIZ.LJIIL()) {
            this.j = Ig(AnonymousClass0731.LJIIIZ.LIZ());
        } else if (isScreenPortrait()) {
            C07SV c07sv = new C07SV(0.45f, ReplayBarrageSettingFont.VS_PORTRAIT, 75.0f, ReplayBarrageSettingSpeed.NORMAL);
            c07sv.LJI = Kg();
            this.j = c07sv;
        } else {
            this.j = Ig(AnonymousClass0731.LJIIIIZZ.LIZ());
        }
        zh();
        ViewGroup viewGroup2 = this.containerView;
        if (viewGroup2 != null) {
            TimonTransmit.android_view_View_post(viewGroup2, new ARunnableS342S0100000_3(this, 19));
        }
        C1738106ka c1738106ka = this.r;
        if (c1738106ka != null && c1738106ka.LJIIL()) {
            C1673506aA.LIZJ().LIZJ(new C078W() { // from class: X.06fF
                public View a;

                @Override // X.C078W
                public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
                    IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
                }

                @Override // X.C078W
                public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
                    IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
                }

                @Override // X.C078W
                public final void j0(View view, DataCenter dataCenter3) {
                }

                @Override // X.C078W
                public final /* synthetic */ void onDialogClose() {
                    IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
                }

                @Override // X.C078W
                public final /* synthetic */ void onHide(boolean z) {
                    IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z);
                }

                @Override // X.C078W
                public final /* synthetic */ RedDot q() {
                    return IToolbarManager$IToolbarBehavior$CC.$default$configRedDot(this);
                }

                @Override // X.C078W
                public final /* synthetic */ void qd(AbstractC1128204Mr abstractC1128204Mr) {
                    IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, abstractC1128204Mr);
                }

                @Override // X.C078W
                public final /* synthetic */ void ry(ToolbarButton toolbarButton) {
                    IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton);
                }

                @Override // X.C078W
                public final /* synthetic */ void setAlpha(float f) {
                    IToolbarManager$IToolbarBehavior$CC.$default$setAlpha(this, f);
                }

                @Override // X.C078W
                public final boolean showRedDot() {
                    return false;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, C1705006fF.class.getName());
                        LIZ(this, view);
                    }
                }

                @Override // X.C078W
                public final void LLLLLLIL(View view, DataCenter dataCenter3) {
                    int i;
                    this.a = view;
                    if (Boolean.valueOf(this.b.uh()).booleanValue()) {
                        view.setAlpha(0.5f);
                        i = 1;
                    } else {
                        view.setAlpha(1.0f);
                        i = 0;
                    }
                    ReplayCommentStatisticLog.LJFF(i, dataCenter3);
                }

                public static void LIZ(C1705006fF c1705006fF, View view) {
                    String simpleName;
                    if (Boolean.valueOf(c1705006fF.b.uh()).booleanValue()) {
                        C1741306l6.LIZIZ("请打开弹幕开关后重试", 0);
                    } else {
                        C1738106ka c1738106ka2 = c1705006fF.b.r;
                        if (c1738106ka2 != null && c1738106ka2.LJIIL()) {
                            DataCenter dataCenter3 = c1705006fF.b.dataCenter;
                            if (dataCenter3 != null) {
                                C1721806hx.LIZ(dataCenter3).LIZLLL("shield_comments_set_icon_click", ReplayCommentStatisticLog.LIZ(dataCenter3), new Object[0]);
                            }
                            C07SR c07sr = c1705006fF.b;
                            c07sr.r.LJIJ(c07sr.getContext(), c1705006fF.b.dataCenter).showDialog(((FragmentActivity) c1705006fF.b.getContext()).getSupportFragmentManager(), "ReplayDanmakuWidget");
                        }
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(c1705006fF.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.int13.dan.ReplayDanmakuWidget$ToolbarBarrageSettingBehavior", "com_bytedance_android_livesdk_chatroom_replay_interactionmsg_danmaku_ReplayDanmakuWidget$ToolbarBarrageSettingBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }, ToolbarButton.VS_BARRAGE_SETTING);
        }
        this.f1257t.getClass();
        this.s.getClass();
        this.dataCenter.observe("data_room_comment_status", this);
        if (C1704906fE.LIZ() != null) {
            C1704906fE.LIZ().LIZ(this);
        }
        registerRxBus(C1740306kw.class, new AConsumerS91S0100000_3(this, 165));
        registerRxBus(C07T9.class, new AConsumerS91S0100000_3(this, 166));
        C07F3.LIZLLL().LIZ.observe(this, new AObjectS143S0100000_3(this, 56));
        InterfaceC1669606Yx interfaceC1669606YxLJ = C1704906fE.LJ();
        if (interfaceC1669606YxLJ != null) {
            this.n = new CompositeDisposable();
            this.n.add(interfaceC1669606YxLJ.provideVSPlayerViewControlService(this.dataCenter).provideContext().cl1().onValueChanged().subscribe(new AConsumerS91S0100000_3(this, 172)));
        }
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLIZIZ = AnonymousClass0701.LIZIZ().LIZIZ(this.dataCenter);
        if (interfaceC1162204ZtLIZIZ != null) {
            this.n.add(interfaceC1162204ZtLIZIZ.onValueChanged().subscribe(new AConsumerS91S0100000_3(this, 173)));
        }
        Lc();
        ReplayDataContext replayDataContext = this.p;
        if (replayDataContext != null) {
            ((InterfaceC918970Zue) ((InterfaceC1162704Zy) replayDataContext.x.LIZ(replayDataContext, ReplayDataContext.R[22])).onValueChanged().as(autoDispose())).LIZ(new AConsumerS91S0100000_3(this, 174));
            ((InterfaceC918970Zue) this.p.ul1().onValueChanged().as(autoDispose())).LIZ(new AConsumerS91S0100000_3(this, 175));
            Context context = this.context;
            if (context == null || (videoContext = VideoContext.getVideoContext(context)) == null || (simpleMediaView = videoContext.getSimpleMediaView()) == null || (playEntity = simpleMediaView.getPlayEntity()) == null || playEntity.getVideoModel() == null) {
                AnonymousClass0732.LJ(this.p.getEpisode().getValue().getPlayVideoModel());
            }
        }
        Lg();
        C07SK c07sk = this.u;
        c07sk.getClass();
        c07sk.LIZLLL(this);
        ReplayMessageTracer.LIZIZ("register video progress listener");
        C07SL listener = c07sk.d;
        Intrinsics.checkNotNullParameter(listener, "listener");
        C07YZ.LIZLLL.add(listener);
    }

    public final <T> void registerRxBus(Class<T> cls, Consumer<T> consumer) {
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(cls).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this))).LIZ(consumer);
    }

    @Override // X.InterfaceC1726506ii
    public final void l6(int i, String str, boolean z) {
        C07SV c07sv;
        if (z) {
            Ah(Jg(false));
            C1609610rsa c1609610rsa = this.e;
            if (c1609610rsa != null) {
                c1609610rsa.LJIILLIIL = new C1609660rsf(this.j.LIZ.LIZ, this.k, this.l);
                c1609610rsa.LJIILIIL.invalidate();
                return;
            }
            return;
        }
        Ah(Jg(true));
        if (isScreenPortrait()) {
            C07SV c07sv2 = new C07SV(0.45f, ReplayBarrageSettingFont.VS_PORTRAIT, 75.0f, ReplayBarrageSettingSpeed.NORMAL);
            c07sv2.LJI = Kg();
            this.j = c07sv2;
        } else {
            this.j = Ig(AnonymousClass0731.LJIIIIZZ.LIZ());
        }
        int iVh = vh(this.j);
        this.k = iVh;
        ScrollBarrageController scrollBarrageController = this.c;
        if (scrollBarrageController == null || (c07sv = this.j) == null) {
            return;
        }
        scrollBarrageController.LJIJJ(new C1609660rsf(c07sv.LIZ.LIZ, iVh, this.l));
    }
}
