package com.bytedance.android.livesdk.interactivity.publicscreen.selectedmessage.view;

import X.AbstractC1587520rIx;
import X.C0XNL;
import X.C1472090oIm;
import X.C1549205vD;
import X.C1589300rLp;
import X.C1590990rOY;
import X.C1591000rOZ;
import X.C1591040rOd;
import X.C1591180rOr;
import X.C1592520rR1;
import X.C1621630sBy;
import X.InterfaceC1588880rL9;
import X.InterfaceC1589870rMk;
import X.InterfaceC1591160rOp;
import X.InterfaceC1591290rP2;
import X.RunnableC1591150rOo;
import Y.ACListenerS16S0200000_2;
import Y.ASListenerS21S0100000_32;
import Y.ATListenerS638S0100000_32;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.widget.LiveMessageRecyclerView;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.selectedmessage.SelectedMsgABHelper;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenStyleHelper;
import com.bytedance.android.livesdk.interactivity.publicscreen.selectedmessage.strategy.SelectedMsgBuffer;
import com.bytedance.android.livesdk.interactivity.publicscreen.selectedmessage.strategy.SelectedMsgListAdapter;
import com.bytedance.android.livesdk.interactivity.publicscreen.selectedmessage.view.PSSelectedMsgView;
import com.bytedance.android.livesdk.interactivity.utils.PublicScreenMessageMonitor;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes27.dex */
public final class PSSelectedMsgView extends FrameLayout implements InterfaceC1591160rOp {
    public static final int u = C1621630sBy.LIZJ(54.0f);
    public static final int v = C1621630sBy.LIZJ(4.0f);
    public final InterfaceC1588880rL9 a;
    public final DataCenter b;
    public final CompositeDisposable c;
    public final InterfaceC1591290rP2 d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public final LiveMessageRecyclerView k;
    public final View l;

    /* renamed from: m, reason: collision with root package name */
    public final View f6651m;
    public final SelectedMsgLayoutManager n;
    public final C1472090oIm o;
    public final TransmitHandler p;
    public final SelectedMsgListAdapter q;
    public final RunnableC1591150rOo r;
    public final C1590990rOY s;

    /* renamed from: t, reason: collision with root package name */
    public int f6652t;

    public final InterfaceC1589870rMk getMessageHandler() {
        return this.s;
    }

    public final String getMode() {
        if (this.d.LIZ()) {
            return "ai";
        }
        return LiveAudienceAvatarConfig.DEFAULT;
    }

    public final void LJ() {
        List<? extends AbstractC1587520rIx<?>> list = this.q.b;
        if (list != null && !list.isEmpty()) {
            UtilityKotlinExtentionsKt.LJIL(this.k);
            UtilityKotlinExtentionsKt.LJIJI(this.f6651m);
            int iLIZJ = PublicScreenStyleHelper.LIZJ();
            if (iLIZJ == this.f6652t) {
                return;
            }
            this.f6652t = iLIZJ;
            Lazy<Map<Integer, UIParams>> lazy = UIParams.LIZJ;
            UIParams uIParams = UIParams.LIZJ.getValue().get(Integer.valueOf(iLIZJ));
            if (uIParams == null) {
                uIParams = new UIParams(94.0f, 4.0f);
            }
            getLayoutParams().height = uIParams.LIZ;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, getLayoutParams());
            LiveMessageRecyclerView liveMessageRecyclerView = this.k;
            int i = uIParams.LIZIZ;
            liveMessageRecyclerView.setPadding(0, i, 0, i);
            return;
        }
        UtilityKotlinExtentionsKt.LJIJI(this.k);
        UtilityKotlinExtentionsKt.LJIL(this.f6651m);
        getLayoutParams().height = u;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, getLayoutParams());
    }

    @Override // X.InterfaceC1591160rOp
    public final void va(int i) {
        this.q.notifyItemRangeRemoved(0, i);
        LJ();
    }

    public final void LIZLLL(boolean z) {
        if (((!this.e && !this.f) || this.g) && this.q.getItemCount() > 0) {
            if (z) {
                this.g = true;
                this.k.smoothScrollToPosition(this.q.getItemCount() - 1);
            } else {
                this.k.scrollToPosition(this.q.getItemCount() - 1);
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.sel32.v.PSSelectedMsgView", "com_bytedance_android_livesdk_interactivity_publicscreen_selectedmessage_view_PSSelectedMsgView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void onEvent(C1549205vD event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LJ();
        SelectedMsgListAdapter selectedMsgListAdapter = this.q;
        InterfaceC1588880rL9 textMessageConfig = this.a;
        selectedMsgListAdapter.getClass();
        Intrinsics.checkNotNullParameter(textMessageConfig, "textMessageConfig");
        selectedMsgListAdapter.c = textMessageConfig;
        int iLJ = C1592520rR1.LJ(true, true);
        this.q.d = C1592520rR1.LIZ(this.a, true, true);
        this.o.a = iLJ;
        Iterator it = ((ArrayList) this.s.f).iterator();
        while (it.hasNext()) {
            ((AbstractC1587520rIx) it.next()).LJJIIZI = null;
        }
        this.q.notifyDataSetChanged();
    }

    /* loaded from: classes2.dex */
    public static final class UIParams {
        public static final Lazy<Map<Integer, UIParams>> LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(19));
        public final int LIZ;
        public final int LIZIZ;

        public UIParams(float f, float f2) {
            this.LIZ = C1621630sBy.LIZJ(f);
            this.LIZIZ = C1621630sBy.LIZJ(f2);
        }
    }

    @Override // X.InterfaceC1591160rOp
    public final void uK(int i, long j) {
        this.n.LJIILLIIL(i);
        this.n.a = (int) j;
    }

    @Override // X.InterfaceC1591160rOp
    public final void wa(int i, int i2) {
        this.q.notifyItemRangeInserted(i, i2);
        if (i2 > 0) {
            LIZLLL(true);
        }
        LJ();
    }

    public final void LIZIZ(String str, String str2) {
        MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("selected_mode_type", getMode());
        if (str == null) {
            str = "";
        }
        pairArr[1] = TuplesKt.to("show_from", str);
        if (str2 == null) {
            str2 = "";
        }
        pairArr[2] = TuplesKt.to("show_type", str2);
        middlewareLiveLoggerInst.sendLog("livesdk_selected_message_layer_show", MapsKt__MapsKt.mapOf(pairArr), IRoom.class);
    }

    public final void LIZ(String str, String str2, String str3) {
        boolean z;
        boolean z2;
        if (this.j && this.h && this.i) {
            z = true;
        } else {
            z = false;
        }
        if (getVisibility() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z == z2) {
            return;
        }
        if (z) {
            UtilityKotlinExtentionsKt.LJIL(this);
            this.b.lambda$put$1("cmd_selected_message_change_visible_state", Boolean.TRUE);
            LIZIZ(str2, str3);
            C1590990rOY c1590990rOY = this.s;
            c1590990rOY.g.LIZJ();
            c1590990rOY.c = true;
            PublicScreenMessageMonitor publicScreenMessageMonitor = PublicScreenMessageMonitor.LIZ;
            ((C1589300rLp) PublicScreenMessageMonitor.LJIL.getValue()).LIZLLL = true;
        } else {
            UtilityKotlinExtentionsKt.LJIJI(this);
            C1590990rOY c1590990rOY2 = this.s;
            QmiHandler.removeCallbacksAndMessages2(c1590990rOY2.g.LIZIZ, null);
            c1590990rOY2.c = false;
            SelectedMsgBuffer selectedMsgBuffer = c1590990rOY2.d;
            ((ArrayDeque) selectedMsgBuffer.LIZJ).clear();
            ((ArrayDeque) selectedMsgBuffer.LIZLLL).clear();
            int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(((ArrayList) c1590990rOY2.f).size() - c1590990rOY2.e.LIZJ, 0);
            ((ArrayList) c1590990rOY2.f).subList(0, iCoerceAtLeast).clear();
            InterfaceC1591160rOp viewInterface = c1590990rOY2.getViewInterface();
            if (viewInterface != null) {
                viewInterface.va(iCoerceAtLeast);
            }
            C1591040rOd.LIZ(iCoerceAtLeast, "visibility change");
            PublicScreenMessageMonitor publicScreenMessageMonitor2 = PublicScreenMessageMonitor.LIZ;
            ((C1589300rLp) PublicScreenMessageMonitor.LJIL.getValue()).LIZLLL = false;
        }
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            ToastUtil.centerToast(str);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.0rOo] */
    public PSSelectedMsgView(Context context, InterfaceC1588880rL9 publicScreenConfig, DataCenter dataCenter, CompositeDisposable cd, C1591000rOZ selectedDataSource) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(publicScreenConfig, "publicScreenConfig");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(cd, "cd");
        Intrinsics.checkNotNullParameter(selectedDataSource, "selectedDataSource");
        this.a = publicScreenConfig;
        this.b = dataCenter;
        this.c = cd;
        this.d = selectedDataSource;
        this.h = SelectedMsgABHelper.LJ(dataCenter, null);
        this.i = SelectedMsgABHelper.LJFF(dataCenter, null);
        SelectedMsgLayoutManager selectedMsgLayoutManager = new SelectedMsgLayoutManager(context);
        this.n = selectedMsgLayoutManager;
        C1472090oIm c1472090oIm = new C1472090oIm(1, C1592520rR1.LJ(true, true), false);
        this.o = c1472090oIm;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PSSelectedMsgView_<init>_mainHandler");
        TransmitHandler transmitHandler2 = transmitHandler;
        this.p = transmitHandler2;
        SelectedMsgListAdapter selectedMsgListAdapter = new SelectedMsgListAdapter();
        this.q = selectedMsgListAdapter;
        this.r = new Runnable() { // from class: X.0rOo
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                PSSelectedMsgView pSSelectedMsgView = this.a;
                pSSelectedMsgView.f = false;
                pSSelectedMsgView.LIZLLL(false);
            }
        };
        C1590990rOY c1590990rOY = new C1590990rOY(publicScreenConfig, transmitHandler2, dataCenter, selectedDataSource);
        this.s = c1590990rOY;
        this.f6652t = -1;
        FrameLayout.inflate(context, R.layout.__res_0x7f0d3ec0, this);
        setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086513));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(0, v, 0, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.xqd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        LiveMessageRecyclerView liveMessageRecyclerView = (LiveMessageRecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.k = liveMessageRecyclerView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.rke);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.l = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hn6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.f6651m = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS16S0200000_2(context, this, 1233));
        List<AbstractC1587520rIx<?>> messages = c1590990rOY.f;
        Intrinsics.checkNotNullParameter(messages, "messages");
        selectedMsgListAdapter.b = messages;
        c1590990rOY.attachView(this);
        liveMessageRecyclerView.setCanScrollUp(true);
        liveMessageRecyclerView.setHasFixedSize(true);
        liveMessageRecyclerView.setLayoutManager(selectedMsgLayoutManager);
        liveMessageRecyclerView.addItemDecoration(c1472090oIm);
        liveMessageRecyclerView.setAccessibilityDelegateCompat(new C1591180rOr(liveMessageRecyclerView));
        liveMessageRecyclerView.setAdapter(selectedMsgListAdapter);
        liveMessageRecyclerView.setItemAnimator(null);
        liveMessageRecyclerView.addOnScrollListener(new ASListenerS21S0100000_32(this, 8));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(liveMessageRecyclerView, new ATListenerS638S0100000_32(this, 10));
        selectedMsgListAdapter.c = publicScreenConfig;
        Intrinsics.checkNotNullExpressionValue(LayoutInflater.from(getContext()), "from(...)");
        selectedMsgListAdapter.d = C1592520rR1.LIZ(publicScreenConfig, true, true);
        LJ();
        LIZ(null, null, null);
    }
}
