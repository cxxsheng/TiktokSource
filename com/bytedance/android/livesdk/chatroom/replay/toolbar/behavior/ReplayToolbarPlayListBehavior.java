package com.bytedance.android.livesdk.chatroom.replay.toolbar.behavior;

import X.AbstractC1128204Mr;
import X.C078W;
import X.C0XNL;
import X.C1679506b8;
import X.C1680406bH;
import X.C1704406f9;
import X.C1704906fE;
import X.C1888507Lc;
import X.InterfaceC1162204Zt;
import X.InterfaceC1669606Yx;
import X.InterfaceC1679906bC;
import X.InterfaceC18373071k;
import Y.AConsumerS91S0100000_3;
import Y.AObjectS143S0100000_3;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope;
import com.bytedance.android.livesdk.chatroom.vs_base.base.util.ReplayRoomFragmentScopeUtil;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeGroup;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ReplayToolbarPlayListBehavior implements C078W, InterfaceC18373071k {
    public final Context a;
    public final DataCenter b;
    public View c;
    public List<? extends Episode> d;
    public List<? extends Episode> e;
    public AObjectS143S0100000_3 f;
    public InterfaceC1679906bC g;
    public Disposable h;

    @Override // X.C078W
    public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onDialogClose() {
        IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onHide(boolean z) {
        IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z);
    }

    @Override // X.InterfaceC18373071k
    public final void onPullDataFailed(Throwable error) {
        Intrinsics.checkNotNullParameter(error, "error");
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
    public final /* synthetic */ boolean showRedDot() {
        return IToolbarManager$IToolbarBehavior$CC.$default$showRedDot(this);
    }

    public final void LIZIZ() {
        ReplayToolbarPlayListLandscapeFragment replayToolbarPlayListLandscapeFragment = new ReplayToolbarPlayListLandscapeFragment(this.b);
        Context context = this.a;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        replayToolbarPlayListLandscapeFragment.show(supportFragmentManager, "play_list_dialog");
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ReplayToolbarPlayListBehavior.class.getName());
            LIZ(this, view);
        }
    }

    @Override // X.InterfaceC18373071k
    public final void onListDataChanged(List<? extends EpisodeGroup> list) {
        List<Episode> listEmptyList;
        int i;
        NextLiveData<List<EpisodeGroup>> moreReplayList;
        List<EpisodeGroup> value;
        this.d = C1679506b8.LIZ(list);
        InterfaceC1679906bC interfaceC1679906bC = this.g;
        if (interfaceC1679906bC == null || (moreReplayList = interfaceC1679906bC.getMoreReplayList()) == null || (value = moreReplayList.getValue()) == null || (listEmptyList = C1679506b8.LIZ(value)) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        this.e = listEmptyList;
        List<? extends Episode> list2 = this.d;
        View view = this.c;
        if (view != null) {
            if (list2.size() + listEmptyList.size() < 2) {
                i = 8;
            } else {
                i = 0;
            }
            view.setVisibility(i);
        }
    }

    public ReplayToolbarPlayListBehavior(Context context, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.a = context;
        this.b = dataCenter;
        this.d = CollectionsKt__CollectionsKt.emptyList();
        this.e = CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        InterfaceC1679906bC interfaceC1679906bC;
        NextLiveData<List<EpisodeGroup>> moreReplayList;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
        AObjectS143S0100000_3 aObjectS143S0100000_3 = this.f;
        if (aObjectS143S0100000_3 != null && (interfaceC1679906bC = this.g) != null && (moreReplayList = interfaceC1679906bC.getMoreReplayList()) != null) {
            moreReplayList.removeObserver(aObjectS143S0100000_3);
        }
        InterfaceC1679906bC interfaceC1679906bC2 = this.g;
        if (interfaceC1679906bC2 != null) {
            interfaceC1679906bC2.unregisterReplayListListener(this);
        }
        this.g = null;
        Disposable disposable = this.h;
        if (disposable != null) {
            disposable.dispose();
        }
        this.h = null;
    }

    public static void LIZ(ReplayToolbarPlayListBehavior replayToolbarPlayListBehavior, View view) {
        String simpleName;
        replayToolbarPlayListBehavior.getClass();
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        ReplayRoomFragmentScopeUtil.LIZ(C1680406bH.class).getClass();
        if (!C1680406bH.LJIILL()) {
            replayToolbarPlayListBehavior.LIZIZ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(replayToolbarPlayListBehavior.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.to.beh.ReplayToolbarPlayListBehavior", "com_bytedance_android_livesdk_chatroom_replay_toolbar_behavior_ReplayToolbarPlayListBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        InterfaceC1679906bC interfaceC1679906bCLIZ;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtCl1;
        Observable<Integer> observableOnValueChanged;
        NextLiveData<List<EpisodeGroup>> moreReplayList;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
        this.c = view;
        InterfaceC1669606Yx interfaceC1669606YxLJ = C1704906fE.LJ();
        Disposable disposableSubscribe = null;
        if (interfaceC1669606YxLJ != null) {
            interfaceC1679906bCLIZ = interfaceC1669606YxLJ.LIZ(dataCenter);
        } else {
            interfaceC1679906bCLIZ = null;
        }
        this.g = interfaceC1679906bCLIZ;
        if (interfaceC1679906bCLIZ != null) {
            interfaceC1679906bCLIZ.registerReplayListListener(this, true);
        }
        AObjectS143S0100000_3 aObjectS143S0100000_3 = new AObjectS143S0100000_3(this, 72);
        InterfaceC1679906bC interfaceC1679906bC = this.g;
        if (interfaceC1679906bC != null && (moreReplayList = interfaceC1679906bC.getMoreReplayList()) != null) {
            moreReplayList.observeForever(aObjectS143S0100000_3, true);
        }
        this.f = aObjectS143S0100000_3;
        ReplayDataContext.Q.getClass();
        ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
        if (replayDataContextLIZIZ != null && (interfaceC1162204ZtCl1 = replayDataContextLIZIZ.cl1()) != null && (observableOnValueChanged = interfaceC1162204ZtCl1.onValueChanged()) != null) {
            disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 368), 191));
        }
        this.h = disposableSubscribe;
    }
}
