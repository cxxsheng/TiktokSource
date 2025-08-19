package com.bytedance.android.livesdk.chatroom.replay.widget;

import X.C1679406b7;
import X.C1704406f9;
import X.C1704906fE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1679906bC;
import X.InterfaceC18373071k;
import Y.ACListenerS41S0100000_3;
import Y.AConsumerS91S0100000_3;
import Y.AObjectS143S0100000_3;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.livesdk.chatroom.replay.dialog.ReplayPlayListPortraitDialog;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeGroup;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ReplayListEnterWidget extends LiveRecyclableWidget implements InterfaceC18373071k {
    public InterfaceC1679906bC a;
    public Disposable b;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3eb7;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // X.InterfaceC18373071k
    public final void onPullDataFailed(Throwable error) {
        Intrinsics.checkNotNullParameter(error, "error");
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        InterfaceC1679906bC interfaceC1679906bC = this.a;
        if (interfaceC1679906bC != null) {
            interfaceC1679906bC.unregisterReplayListListener(this);
        }
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
        this.b = null;
    }

    public final void Ig() {
        C1679406b7 c1679406b7 = ReplayPlayListPortraitDialog.Companion;
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        c1679406b7.getClass();
        ReplayPlayListPortraitDialog replayPlayListPortraitDialog = new ReplayPlayListPortraitDialog();
        replayPlayListPortraitDialog.dataCenter = dataCenter;
        Context context = this.context;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        replayPlayListPortraitDialog.show(supportFragmentManager, "play_list_dialog");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Jg() {
        /*
            r3 = this;
            X.06bC r0 = r3.a
            if (r0 == 0) goto L37
            java.util.List r1 = r0.getAllEpisodeList()
            if (r1 == 0) goto L37
            java.util.ArrayList r2 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
            r2.<init>(r0)
            java.util.Iterator r1 = r1.iterator()
        L19:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L31
            java.lang.Object r0 = r1.next()
            com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeGroup r0 = (com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeGroup) r0
            java.util.List<com.bytedance.android.livesdkapi.depend.model.live.episode.Episode> r0 = r0.episodes
            if (r0 != 0) goto L2d
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        L2d:
            r2.add(r0)
            goto L19
        L31:
            java.util.List r0 = kotlin.collections.CollectionsKt.flatten(r2)
            if (r0 != 0) goto L3b
        L37:
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        L3b:
            int r2 = r0.size()
            android.view.ViewGroup r1 = r3.containerView
            if (r1 == 0) goto L4b
            r0 = 1
            if (r2 > r0) goto L4c
            r0 = 8
        L48:
            r1.setVisibility(r0)
        L4b:
            return
        L4c:
            r0 = 0
            goto L48
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.replay.widget.ReplayListEnterWidget.Jg():void");
    }

    @Override // X.InterfaceC18373071k
    public final void onListDataChanged(List<? extends EpisodeGroup> list) {
        Jg();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        Disposable disposableSubscribe;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtCl1;
        Observable<Integer> observableOnValueChanged;
        NextLiveData<List<EpisodeGroup>> moreReplayList;
        View view = this.contentView;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS41S0100000_3(this, 131));
        }
        InterfaceC1679906bC interfaceC1679906bCLIZ = C1704906fE.LJ().LIZ(this.dataCenter);
        this.a = interfaceC1679906bCLIZ;
        if (interfaceC1679906bCLIZ != null) {
            interfaceC1679906bCLIZ.registerReplayListListener(this, true);
        }
        Jg();
        InterfaceC1679906bC interfaceC1679906bC = this.a;
        if (interfaceC1679906bC != null && (moreReplayList = interfaceC1679906bC.getMoreReplayList()) != null) {
            moreReplayList.observe(this, new AObjectS143S0100000_3(this, 75));
        }
        C1704406f9 c1704406f9 = ReplayDataContext.Q;
        DataCenter dataCenter = this.dataCenter;
        c1704406f9.getClass();
        ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
        if (replayDataContextLIZIZ != null && (interfaceC1162204ZtCl1 = replayDataContextLIZIZ.cl1()) != null && (observableOnValueChanged = interfaceC1162204ZtCl1.onValueChanged()) != null) {
            disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 390), 205));
        } else {
            disposableSubscribe = null;
        }
        this.b = disposableSubscribe;
    }
}
