package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.broadcast.api.BubblePosition;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.model.IResolutionInfoService;
import com.bytedance.android.live.broadcast.api.model.PreCreateInfoResponse;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.broadcast.preview.AnchorVideoResolutionImpl;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.v2.mediacore.VideoAudioEffectCoreManager;
import com.bytedance.android.live.broadcast.preview.v2.scene.OthersComponentViewModel;
import com.bytedance.android.live.broadcast.preview.v2.scene.StartLiveScene;
import com.bytedance.android.live.broadcast.utils.VideoProbeTraceUtil;
import com.bytedance.android.live.broadcast.viewmodel.VideoBWProbeContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.utils.VideoProbeConvertUtil;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.broadcast.ItemBubbleInfo;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0nc5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1445620nc5 {
    public final StartLiveScene LIZ;

    public final void LIZ() {
        InterfaceC1162704Zy<RoomCreateInfo> interfaceC1162704ZyKl1;
        RoomCreateInfo value;
        PreviewWidgetContext previewWidgetContextLIZLLL;
        InterfaceC1162704Zy<PreCreateInfoResponse> interfaceC1162704ZyJl1;
        PreviewWidgetContext previewWidgetContextLIZLLL2 = this.LIZ.e.LIZLLL();
        if (previewWidgetContextLIZLLL2 != null && (interfaceC1162704ZyKl1 = previewWidgetContextLIZLLL2.kl1()) != null && (value = interfaceC1162704ZyKl1.getValue()) != null && (previewWidgetContextLIZLLL = this.LIZ.e.LIZLLL()) != null && (interfaceC1162704ZyJl1 = previewWidgetContextLIZLLL.jl1()) != null) {
            PreCreateInfoResponse preCreateInfoResponse = new PreCreateInfoResponse();
            preCreateInfoResponse.a = value.b;
            preCreateInfoResponse.b = value.c;
            preCreateInfoResponse.c = value.d;
            preCreateInfoResponse.d = value.g;
            preCreateInfoResponse.f = value.H1;
            preCreateInfoResponse.g = value.C;
            preCreateInfoResponse.h = value.f5570J;
            interfaceC1162704ZyJl1.setValue(preCreateInfoResponse);
        }
    }

    public C1445620nc5(StartLiveScene startLiveScene) {
        Intrinsics.checkNotNullParameter(startLiveScene, "startLiveScene");
        this.LIZ = startLiveScene;
    }

    public final void LIZIZ(RoomCreateInfo data) {
        C1445510nbu c1445510nbu;
        boolean z;
        InterfaceC1162704Zy<RoomCreateInfo> interfaceC1162704ZyKl1;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtPl1;
        InterfaceC1302800jtj interfaceC1302800jtj;
        String str;
        StartLiveScene startLiveScene;
        Fragment fragment;
        View viewFindViewById;
        IBroadcastService iBroadcastService;
        InterfaceC18593079w broadcastBubbleManager;
        boolean z2;
        AnchorVideoResolutionImpl anchorVideoResolutionImpl;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtHl1;
        StartLiveViewModel startLiveViewModelLJ;
        InterfaceC1162304Zu interfaceC1162304Zu;
        InterfaceC1162304Zu interfaceC1162304Zu2;
        InterfaceC1162704Zy<C1463560o51> interfaceC1162704ZyMl1;
        String str2;
        String str3;
        RoomCreateInfo.PushStreamInfo pushStreamInfoLJI;
        List<C0ACJ> list;
        AnchorVideoResolutionImpl anchorVideoResolutionImpl2;
        VideoBWProbeContext videoBWProbeContext;
        AnchorVideoResolutionImpl anchorVideoResolutionImpl3;
        Intrinsics.checkNotNullParameter(data, "data");
        String str4 = "";
        Object objLIZIZ = C1566205xx.LIZ.LIZIZ(IResolutionInfoService.class);
        if ((objLIZIZ instanceof AnchorVideoResolutionImpl) && (anchorVideoResolutionImpl3 = (AnchorVideoResolutionImpl) objLIZIZ) != null) {
            anchorVideoResolutionImpl3.a = new WeakReference<>(data);
        }
        if (C1446170ncy.LIZIZ()) {
            OthersComponentViewModel othersComponentViewModel = this.LIZ.e.f;
            if (othersComponentViewModel != null && (videoBWProbeContext = (VideoBWProbeContext) othersComponentViewModel.LJII.getValue()) != null) {
                videoBWProbeContext.x = new WeakReference<>(data);
            }
            C2537709qG c2537709qG = data.T;
            if (c2537709qG != null && (str3 = c2537709qG.a) != null && (pushStreamInfoLJI = data.LJI(this.LIZ.LIZLLL())) != null && (list = pushStreamInfoLJI.c) != null) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (Intrinsics.areEqual(((C0ACJ) next).b, VideoProbeConvertUtil.Companion.getMap().get(str3))) {
                        if (next != null) {
                            this.LIZ.e.LJ().sl1().LIZLLL(str3);
                            Object objLIZIZ2 = C1566205xx.LIZ.LIZIZ(IResolutionInfoService.class);
                            if ((objLIZIZ2 instanceof AnchorVideoResolutionImpl) && (anchorVideoResolutionImpl2 = (AnchorVideoResolutionImpl) objLIZIZ2) != null) {
                                anchorVideoResolutionImpl2.f = str3;
                            }
                        }
                    }
                }
            }
        }
        if ((C1441520nVT.LIZJ().booleanValue() || C1420380mxN.LIZ.getValue().booleanValue()) && (c1445510nbu = data.G) != null) {
            this.LIZ.e.LJ().zl1().setValue(c1445510nbu);
        }
        String str5 = data.M;
        if (str5 != null) {
            this.LIZ.e.LJ().em1().setValue(str5);
        }
        int i = data.N;
        PluginProperty<Integer> pluginProperty = LivePluginProperties.AUDIENCE_DISPLAY_TYPE;
        Integer numValueOf = Integer.valueOf(i);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, numValueOf);
        int i2 = data.f5571O;
        C1436560nNT<Boolean> c1436560nNT = InterfaceC1432320nGd.LJJJIL;
        LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type = LiveEffectContextFactoryDelegate$Type.DEFAULT;
        if (i2 == 2) {
            z = true;
        } else {
            z = false;
        }
        c1436560nNT.LIZJ(liveEffectContextFactoryDelegate$Type, Boolean.valueOf(z));
        InterfaceC1432320nGd.LJJJJ.LIZJ(liveEffectContextFactoryDelegate$Type, Boolean.valueOf(data.P));
        C1463560o51 c1463560o51 = data.P0;
        if (c1463560o51 != null) {
            if (C1446170ncy.LIZIZ()) {
                Lazy lazy = VideoProbeTraceUtil.LIZ;
                VideoProbeTraceUtil.StatusCode phase = VideoProbeTraceUtil.StatusCode.CREATE_INFO_PHASE;
                String preScheduleKey = c1463560o51.a;
                C2537709qG c2537709qG2 = data.T;
                if (c2537709qG2 == null || (str2 = c2537709qG2.a) == null) {
                    str2 = "";
                }
                Intrinsics.checkNotNullParameter(phase, "phase");
                Intrinsics.checkNotNullParameter(preScheduleKey, "preScheduleKey");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("preScheduleKey", preScheduleKey);
                jSONObject.put("lastResolutionKey", str2);
                VideoProbeTraceUtil.LJ(phase, jSONObject);
            }
            StartLiveViewModel startLiveViewModelLJ2 = this.LIZ.e.LJ();
            if (startLiveViewModelLJ2 != null && (interfaceC1162704ZyMl1 = startLiveViewModelLJ2.Ml1()) != null) {
                interfaceC1162704ZyMl1.setValue(c1463560o51);
            }
        }
        int i3 = data.v1;
        StartLiveViewModel startLiveViewModelLJ3 = this.LIZ.e.LJ();
        if (startLiveViewModelLJ3 != null && (interfaceC1162304Zu2 = (InterfaceC1162304Zu) startLiveViewModelLJ3.y2.LIZ(startLiveViewModelLJ3, StartLiveViewModel.B4[70])) != null) {
            interfaceC1162304Zu2.setValue(Integer.valueOf(i3));
        }
        String str6 = data.x1;
        if (str6 != null && (startLiveViewModelLJ = this.LIZ.e.LJ()) != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) startLiveViewModelLJ.C2.LIZ(startLiveViewModelLJ, StartLiveViewModel.B4[71])) != null) {
            interfaceC1162304Zu.setValue(str6);
        }
        if (data.D) {
            this.LIZ.j.LIZJ(InterfaceC1444510naI.class, AFLambdaS358S0000000_6.get$arr$(21));
        }
        Long l = data.p1;
        if (l != null) {
            long jLongValue = l.longValue();
            StartLiveViewModel startLiveViewModelLJ4 = this.LIZ.e.LJ();
            if (startLiveViewModelLJ4 != null && (interfaceC1162204ZtHl1 = startLiveViewModelLJ4.hl1()) != null) {
                interfaceC1162204ZtHl1.setValue(Long.valueOf(jLongValue));
            }
        }
        this.LIZ.j.LIZJ(InterfaceC1445630nc6.class, AFLambdaS388S0000000_30.get$arr$(61));
        VideoAudioEffectCoreManager videoAudioEffectCoreManager = this.LIZ.g;
        LiveMode liveModeLIZLLL = videoAudioEffectCoreManager.a.LIZLLL();
        Object objLIZIZ3 = C1566205xx.LIZ.LIZIZ(IResolutionInfoService.class);
        if ((objLIZIZ3 instanceof AnchorVideoResolutionImpl) && (anchorVideoResolutionImpl = (AnchorVideoResolutionImpl) objLIZIZ3) != null) {
            anchorVideoResolutionImpl.LIZJ(liveModeLIZLLL);
        }
        C0QC8 c0qc8 = videoAudioEffectCoreManager.j;
        if (c0qc8 != null) {
            if (liveModeLIZLLL == LiveMode.VIDEO) {
                z2 = true;
            } else {
                z2 = false;
            }
            c0qc8.LIZLLL(z2);
        }
        Map<String, ItemBubbleInfo> map = data.K;
        if (map != null) {
            for (Map.Entry<String, ItemBubbleInfo> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key != null && key.equals("VisibilityRange") && (fragment = (startLiveScene = this.LIZ).c) != null && (viewFindViewById = startLiveScene.findViewById(R.id.a69)) != null && (iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class)) != null && (broadcastBubbleManager = iBroadcastService.getBroadcastBubbleManager()) != null) {
                    broadcastBubbleManager.LIZ(fragment.getContext(), viewFindViewById, entry.getValue(), "room_toolbar_anchor", BubblePosition.Bottom);
                }
            }
        }
        if (!LivePluginProperties.LIVE_START_SYNC_XT_CHECK_SELECTED.LIZ().booleanValue()) {
            PluginProperty<Boolean> pluginProperty2 = LivePluginProperties.LIVE_START_SYNC_XT_CHECKED;
            Boolean boolValueOf = Boolean.valueOf(data.w);
            pluginProperty2.getClass();
            C289910BHu.LJ(pluginProperty2, boolValueOf);
        }
        PluginProperty<Integer> pluginProperty3 = LivePluginProperties.LIVE_SETTING_ANCHOR_PARTICIPATE_HOUR_RANK_VALUE;
        Integer numValueOf2 = Integer.valueOf((int) data.L0);
        pluginProperty3.getClass();
        C289910BHu.LJ(pluginProperty3, numValueOf2);
        PreviewWidgetContext previewWidgetContextLIZLLL = this.LIZ.e.LIZLLL();
        if (previewWidgetContextLIZLLL != null && (interfaceC1162204ZtPl1 = previewWidgetContextLIZLLL.pl1()) != null && interfaceC1162204ZtPl1.getValue().booleanValue() && (interfaceC1302800jtj = this.LIZ.l) != null) {
            C1463560o51 c1463560o512 = data.P0;
            if (c1463560o512 != null && (str = c1463560o512.c) != null) {
                str4 = str;
            }
            interfaceC1302800jtj.DI(str4);
        }
        PreviewWidgetContext previewWidgetContextLIZLLL2 = this.LIZ.e.LIZLLL();
        if (previewWidgetContextLIZLLL2 != null && (interfaceC1162704ZyKl1 = previewWidgetContextLIZLLL2.kl1()) != null) {
            interfaceC1162704ZyKl1.setValue(data);
        }
    }
}
