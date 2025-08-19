package com.bytedance.android.livesdk.chatroom.replay.interact.video;

import X.AnonymousClass0731;
import X.C1360005Dv;
import X.C1525005rJ;
import X.C1704406f9;
import X.C1704906fE;
import X.C1721806hx;
import X.InterfaceC1162204Zt;
import X.InterfaceC1564405xf;
import X.InterfaceC1726106ie;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.livesdk.chatroom.replay.descriptor.schedule.ReplayDescriptorScheduleList;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VideoResolutionItem;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.HashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ReplayLandscapeInteractionFragment extends ReplayAbsInteractionFragment {
    public long backTime;
    public long backTotalTime;
    public long startTime;

    @Override // com.bytedance.android.livesdk.chatroom.replay.interact.video.ReplayAbsInteractionFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/chatroom/replay/interact/video/ReplayLandscapeInteractionFragment";
    }

    @Override // com.bytedance.android.livesdk.chatroom.replay.interact.video.ReplayAbsInteractionFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ReplayLandscapeInteractionFragment";
    }

    public final long getBackTime() {
        return this.backTime;
    }

    public final long getBackTotalTime() {
        return this.backTotalTime;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    @Override // com.bytedance.android.livesdk.chatroom.replay.interact.video.ReplayAbsInteractionFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        this.backTime = System.currentTimeMillis();
    }

    @Override // com.bytedance.android.livesdk.chatroom.replay.interact.video.ReplayAbsInteractionFragment, X.InterfaceC1774706qU
    public void showViews() {
        this.startTime = System.currentTimeMillis();
        this.backTotalTime = 0L;
    }

    @Override // com.bytedance.android.livesdk.chatroom.replay.interact.video.ReplayAbsInteractionFragment
    public void applyData() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtVl1;
        C1704406f9 c1704406f9 = ReplayDataContext.Q;
        DataCenter dataCenter = getDataCenter();
        c1704406f9.getClass();
        ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
        if (replayDataContextLIZIZ != null && (interfaceC1162204ZtVl1 = replayDataContextLIZIZ.vl1()) != null) {
            interfaceC1162204ZtVl1.setValue(Boolean.FALSE);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.replay.interact.video.ReplayAbsInteractionFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        long jCurrentTimeMillis;
        super.onStart();
        long j = this.backTotalTime;
        if (this.backTime == 0) {
            jCurrentTimeMillis = 0;
        } else {
            jCurrentTimeMillis = System.currentTimeMillis() - this.backTime;
        }
        this.backTotalTime = j + jCurrentTimeMillis;
        this.backTime = 0L;
    }

    @Override // com.bytedance.android.livesdk.chatroom.replay.interact.video.ReplayAbsInteractionFragment
    public void continueAfterWidgetLoaded() throws Exception {
        View view = getView();
        if (view != null) {
            UtilityKotlinExtentionsKt.LJIIIZ(view);
        }
        super.continueAfterWidgetLoaded();
        InterfaceC1726106ie interfaceC1726106ieLIZ = C1704906fE.LIZ();
        if (interfaceC1726106ieLIZ != null) {
            PluginProperty<VideoResolutionItem> pluginProperty = AnonymousClass0731.LIZ;
            Boolean boolLIZ = AnonymousClass0731.LJII.LIZ();
            Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
            interfaceC1726106ieLIZ.LIZJ(0, "replay", boolLIZ.booleanValue(), true);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.replay.interact.video.ReplayAbsInteractionFragment, X.InterfaceC1774706qU
    public void hideViews() {
        super.hideViews();
        InterfaceC1564405xf mLayerManager = getMLayerManager();
        if (mLayerManager != null) {
            mLayerManager.release();
        }
        DataCenter dataCenter = getDataCenter();
        long jCurrentTimeMillis = (System.currentTimeMillis() - this.startTime) - this.backTotalTime;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        C1721806hx.LIZ(dataCenter).LIZLLL("landscape_screen_duration", MapsKt__MapsKt.hashMapOf(TuplesKt.to("duration", String.valueOf(jCurrentTimeMillis)), TuplesKt.to("vs_quit_landscape_type", C1360005Dv.LIZ)), new Object[0]);
        HashMap map = new HashMap();
        map.put("time", String.valueOf(((System.currentTimeMillis() - this.startTime) - this.backTotalTime) / 1000));
        C1721806hx.LIZ(getDataCenter()).LIZLLL("transverse_screen_duration", map, new Object[0]);
        this.startTime = -1L;
    }

    public final void setBackTime(long j) {
        this.backTime = j;
    }

    public final void setBackTotalTime(long j) {
        this.backTotalTime = j;
    }

    public final void setStartTime(long j) {
        this.startTime = j;
    }

    @Override // com.bytedance.android.livesdk.chatroom.replay.interact.video.ReplayAbsInteractionFragment
    public void initViews(View view) {
        super.initViews(view);
        if (view != null) {
            UtilityKotlinExtentionsKt.LJII(view);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.replay.interact.video.ReplayAbsInteractionFragment
    public void prepareChildWidgets(View view, Bundle bundle) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLl1;
        ReplayDataContext.Q.getClass();
        ReplayDataContext replayDataContextLIZ = C1704406f9.LIZ();
        if (replayDataContextLIZ != null && (interfaceC1162204ZtLl1 = replayDataContextLIZ.ll1()) != null) {
            interfaceC1162204ZtLl1.setValue(Boolean.FALSE);
        }
        if (getMWidgetManager() != null) {
            C1525005rJ c1525005rJ = C1525005rJ.LIZ;
            FrameLayout mLayerMasterView = getMLayerMasterView();
            Intrinsics.checkNotNull(mLayerMasterView);
            setMLayerManager(c1525005rJ.LIZJ(mLayerMasterView, this, getLayerConfig(), getDataCenter(), "ReplayLand"));
            InterfaceC1564405xf mLayerManager = getMLayerManager();
            if (mLayerManager != null) {
                mLayerManager.Mm0(new ReplayDescriptorScheduleList().LJI);
            }
        }
    }
}
