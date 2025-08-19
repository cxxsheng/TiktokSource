package com.bytedance.android.livesdk.chatroom.replay.cache;

import X.AnonymousClass0701;
import X.C078W;
import X.C07VH;
import X.C1707906fi;
import X.C1I32;
import X.C2308711FIk;
import X.InterfaceC1725306iW;
import X.InterfaceC1753406n3;
import Y.AConsumerS91S0100000_3;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.replay.api.ReplayReportPvApi;
import com.bytedance.android.livesdk.chatroom.replay.cache.ui.ReplayCacheDialog;
import com.bytedance.android.livesdk.chatroom.replay_api.service.VSApplicationScope;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope;
import com.bytedance.android.livesdk.chatroom.vs_base.base.util.ReplayRoomFragmentScopeUtil;
import com.bytedance.android.livesdk.chatroom.vs_base.ui.uistate.ReplayAdaptiveDialogUIState;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class CacheService implements InterfaceC1725306iW, C07VH {
    public final VSApplicationScope a;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1725306iW
    public final InterfaceC1753406n3 LIZIZ() {
        return C1I32.LIZ;
    }

    @Override // X.InterfaceC1725306iW
    public final String getCachedVideoId(long j) {
        return C1I32.LIZ.getCachedVideoId(j);
    }

    public CacheService(VSApplicationScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.a = scope;
    }

    @Override // X.InterfaceC1725306iW
    public final void deleteCache(String videoId) {
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        C1I32.LIZ.cancelDownload(videoId);
    }

    @Override // X.InterfaceC1725306iW
    public final Map<String, Pair<String, String>> getLocalVideoPath(String videoId) {
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        return C1I32.LIZ.getLocalVideoPath(videoId);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.06fi] */
    @Override // X.InterfaceC1725306iW
    public final C1707906fi LIZ(final Context context, final DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        return new C078W(context, dataCenter) { // from class: X.06fi
            public final Context a;
            public final DataCenter b;

            @Override // X.C078W
            public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
                IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
            }

            @Override // X.C078W
            public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
                IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
            }

            @Override // X.C078W
            public final /* synthetic */ void j0(View view, DataCenter dataCenter2) {
                IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter2);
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
            public final /* synthetic */ boolean showRedDot() {
                return IToolbarManager$IToolbarBehavior$CC.$default$showRedDot(this);
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, C1707906fi.class.getName());
                    LIZ(this, view);
                }
            }

            {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                this.a = context;
                this.b = dataCenter;
            }

            @Override // X.C078W
            public final void LLLLLLIL(View view, DataCenter dataCenter2) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(dataCenter2, "dataCenter");
                IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter2);
                HashMap map = new HashMap();
                map.put("is_vs", ProfileManager.VERSION);
                map.put("action_type", "click");
                C1758806nv.LIZIZ(this.b, "download_icon_show", map);
            }

            public static void LIZ(C1707906fi c1707906fi, View view) {
                ReplayCacheDialog replayCacheDialogLIZJ;
                String simpleName;
                InterfaceC1818206xV interfaceC1818206xVLIZLLL;
                c1707906fi.getClass();
                HashMap map = new HashMap();
                map.put("is_vs", ProfileManager.VERSION);
                map.put("action_type", "click");
                C1758806nv.LIZIZ(c1707906fi.b, "download_icon_click", map);
                if (!C1696306dq.LIZ().isLogin()) {
                    if (!((Boolean) c1707906fi.b.get("data_is_portrait", (String) Boolean.TRUE)).booleanValue() && (interfaceC1818206xVLIZLLL = C1704906fE.LIZLLL()) != null) {
                        interfaceC1818206xVLIZLLL.K0(1, 0, 0, "Cache", null);
                    }
                    C1696306dq.LIZ().LIZLLL(c1707906fi.a, C1696306dq.LIZ().LJIIJJI(), null, null, C1696306dq.LIZ().LJII(), null, 0);
                } else {
                    ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
                    ReplayAdaptiveDialogUIState replayAdaptiveDialogUIState = (ReplayAdaptiveDialogUIState) ReplayRoomFragmentScopeUtil.LIZ(ReplayAdaptiveDialogUIState.class);
                    int iLIZJ = C1621630sBy.LIZJ(replayAdaptiveDialogUIState.LJIILLIIL(replayAdaptiveDialogUIState.LIZJ.invoke()));
                    InterfaceC1725306iW interfaceC1725306iWLIZ = C1739306km.LIZ();
                    if (interfaceC1725306iWLIZ != null && (replayCacheDialogLIZJ = interfaceC1725306iWLIZ.LIZJ(c1707906fi.a, c1707906fi.b, Integer.valueOf(iLIZJ))) != null) {
                        Context context2 = c1707906fi.a;
                        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                        FragmentManager supportFragmentManager = ((FragmentActivity) context2).getSupportFragmentManager();
                        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                        replayCacheDialogLIZJ.show(supportFragmentManager, "VSCache");
                    }
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(c1707906fi.toString());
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
                    CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.to.beh.ReplayCacheToolbarBehavior", "com_bytedance_android_livesdk_chatroom_replay_toolbar_behavior_ReplayCacheToolbarBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        };
    }

    @Override // X.InterfaceC1725306iW
    public final void LIZLLL(Map<String, String> map, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(map, "map");
        if (z || AnonymousClass0701.LIZLLL().isSaas()) {
            return;
        }
        ReplayReportPvApi replayReportPvApi = (ReplayReportPvApi) AnonymousClass0701.LJIILIIL().getService(ReplayReportPvApi.class);
        if (C2308711FIk.LIZ) {
            Map<String, String> mutableMap = MapsKt__MapsKt.toMutableMap(map);
            mutableMap.put("aweme_type", "0");
            if (AnonymousClass0701.LIZLLL().isSaas()) {
                str = "";
            } else {
                str = "/aweme/v1/aweme/stats/";
            }
            Observable<Object> observableReportAwemeStats = replayReportPvApi.reportAwemeStats(mutableMap, str);
            if (observableReportAwemeStats != null) {
                observableReportAwemeStats.subscribe(new Consumer() { // from class: X.06kf
                    @Override // io.reactivex.functions.Consumer
                    public final void accept(Object obj) {
                        ALogger.d("VSVideoProgressUtil", "report success");
                    }
                }, new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(173), 142));
            }
        }
    }

    @Override // X.InterfaceC1725306iW
    public final ReplayCacheDialog LIZJ(Context context, DataCenter dataCenter, Integer num) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        ReplayCacheDialog.Companion.getClass();
        ReplayCacheDialog replayCacheDialog = new ReplayCacheDialog();
        Object obj = dataCenter.get("data_is_portrait", (String) Boolean.TRUE);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        replayCacheDialog.setVertical(((Boolean) obj).booleanValue());
        replayCacheDialog.setMContext(context);
        replayCacheDialog.setMDataCenter(dataCenter);
        replayCacheDialog.setMPanelHeight(num);
        return replayCacheDialog;
    }
}
