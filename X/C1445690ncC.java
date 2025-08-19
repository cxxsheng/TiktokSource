package X;

import android.content.Context;
import com.bytedance.android.live.ai.api.IAiService;
import com.bytedance.android.live.broadcast.api.model.AnchorVideoResolutionManager;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.utils.VideoProbeTraceUtil;
import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.utils.VideoProbeConvertUtil;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0ncC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1445690ncC extends AbstractC1446310ndC {
    public StartLiveViewModel LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public long LJ;
    public LiveMode LJFF;
    public int LJI;
    public boolean LJII;
    public Context LJIIIIZZ;
    public long LJIIL;
    public Long LJIILIIL;
    public Long LJIILJJIL;
    public Long LJIIZILJ;
    public Integer LJIJ;
    public C1463560o51 LJIJI;
    public C1445810ncO LJIJJ;
    public Integer LJIL;
    public Long LJJ;
    public List<Integer> LJJI;
    public Long LJJIFFI;
    public boolean LJJII;
    public final Type LIZ = new TypeToken<List<? extends List<? extends String>>>() { // from class: X.01iz
    }.getType();
    public Boolean LJIIIZ = Boolean.FALSE;
    public HashMap<String, String> LJIIJ = new HashMap<>();
    public String LJIIJJI = "";
    public Long LJIILL = 0L;
    public String LJIILLIIL = "";
    public boolean LJIJJLI = true;

    @Override // X.AbstractC1446310ndC, X.InterfaceC1446410ndM
    public final void LIZ() {
        this.LJJII = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:246:0x051f  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0545  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0564  */
    /* JADX WARN: Removed duplicated region for block: B:601:0x0bbe  */
    /* JADX WARN: Removed duplicated region for block: B:606:0x0bd0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.HashMap LIZLLL(X.C1446400ndL r26) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 3572
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1445690ncC.LIZLLL(X.0ndL):java.util.HashMap");
    }

    public final boolean LJFF() {
        LiveMode value;
        StartLiveViewModel startLiveViewModel;
        InterfaceC1162704Zy<Pair<Integer, Integer>> interfaceC1162704ZyRl1;
        Pair<Integer, Integer> value2;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtVl1;
        StartLiveViewModel startLiveViewModel2 = this.LIZIZ;
        if (startLiveViewModel2 == null || (interfaceC1162204ZtVl1 = startLiveViewModel2.vl1()) == null || (value = interfaceC1162204ZtVl1.getValue()) == null) {
            value = LiveMode.VIDEO;
        }
        if (value != LiveMode.VIDEO || (startLiveViewModel = this.LIZIZ) == null || (interfaceC1162704ZyRl1 = startLiveViewModel.rl1()) == null || (value2 = interfaceC1162704ZyRl1.getValue()) == null || value2.getFirst().intValue() <= 0) {
            return false;
        }
        return true;
    }

    public final boolean LJ() {
        InterfaceC912590ZkM featureManager;
        IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
        Boolean boolValueOf = null;
        if (iFeatureService != null) {
            featureManager = iFeatureService.getFeatureManager();
        } else {
            featureManager = null;
        }
        String strConvertLiveModeToString = LiveMode.convertLiveModeToString(this.LJFF);
        if (featureManager != null) {
            featureManager.LJIILL("start_live_mode", strConvertLiveModeToString, FeatureType.DYNAMIC);
        }
        IAiService iAiService = (IAiService) ServiceManager.getService(IAiService.class);
        if (iAiService != null) {
            boolValueOf = Boolean.valueOf(iAiService.isAnchorAsrEnable());
        }
        List<String> listLJIIJJI = C917970Zt2.LJIIIZ.getValue().LJIIJJI();
        if (listLJIIJJI != null && listLJIIJJI.contains(strConvertLiveModeToString) && Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            return true;
        }
        return false;
    }

    public static void LJI(String str) {
        PluginProperty<Map<String, String>> pluginProperty = LivePluginProperties.LIVE_ANCHOR_RESOLUTION_KEY;
        Map<String, String> mapLIZ = pluginProperty.LIZ();
        Map<String, String> map = mapLIZ;
        Intrinsics.checkNotNull(map);
        AnchorVideoResolutionManager.LIZ.getClass();
        map.put(AnchorVideoResolutionManager.LJIIJ().name(), str);
        C289910BHu.LJ(pluginProperty, mapLIZ);
    }

    public final void LIZJ(HashMap<String, String> map) throws JSONException {
        boolean z;
        InterfaceC1162704Zy<C1445810ncO> interfaceC1162704ZyHm1;
        C1445810ncO value;
        InterfaceC1162704Zy<C1445810ncO> interfaceC1162704ZyHm12;
        C1445810ncO value2;
        InterfaceC1162204Zt<String> interfaceC1162204ZtPl1;
        InterfaceC1162704Zy<C1445810ncO> interfaceC1162704ZyHm13;
        C1445810ncO value3;
        InterfaceC1162204Zt<String> interfaceC1162204ZtPl12;
        InterfaceC1162704Zy<C1445810ncO> interfaceC1162704ZyHm14;
        C1445810ncO value4;
        if (LivePluginProperties.LIVE_ANCHOR_VIDEO_PREVIEW_RESOLUTION_BW_PROBE.LIZ().getExpireTime() > System.currentTimeMillis() / 1000) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            StartLiveViewModel startLiveViewModel = this.LIZIZ;
            if (startLiveViewModel != null && (interfaceC1162704ZyHm13 = startLiveViewModel.hm1()) != null && (value3 = interfaceC1162704ZyHm13.getValue()) != null) {
                map.put("resolution_key", value3.LIZIZ);
                map.put("pre_schedule_key", value3.LIZ);
                map.put("resolution_source", "2");
                map.put("probe_recommend_resolution", value3.LIZIZ);
                StartLiveViewModel startLiveViewModel2 = this.LIZIZ;
                if (startLiveViewModel2 != null && (interfaceC1162704ZyHm14 = startLiveViewModel2.hm1()) != null && (value4 = interfaceC1162704ZyHm14.getValue()) != null) {
                    String str = value3.LIZIZ;
                    Intrinsics.checkNotNullParameter(str, "<set-?>");
                    value4.LJ = str;
                }
                StartLiveViewModel startLiveViewModel3 = this.LIZIZ;
                if (startLiveViewModel3 != null && (interfaceC1162204ZtPl12 = startLiveViewModel3.Pl1()) != null) {
                    interfaceC1162204ZtPl12.setValue("2");
                }
                if (C1446170ncy.LIZIZ()) {
                    Lazy lazy = VideoProbeTraceUtil.LIZ;
                    VideoProbeTraceUtil.LJI(VideoProbeTraceUtil.StatusCode.START_LIVE_IN_PROBE, value3.LIZ, value3.LIZIZ, "2");
                }
                AnchorVideoResolutionManager anchorVideoResolutionManager = AnchorVideoResolutionManager.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("addVideoProbeResult,");
                sb.append(value3.LIZIZ);
                String strRelease = StringBuilderCache.release(sb);
                anchorVideoResolutionManager.getClass();
                AnchorVideoResolutionManager.LJIIZILJ(strRelease);
                String str2 = VideoProbeConvertUtil.Companion.getMap().get(value3.LIZIZ);
                if (str2 == null) {
                    str2 = this.LJIILLIIL;
                }
                LJI(str2);
                return;
            }
            return;
        }
        map.put("resolution_key", this.LJIILLIIL);
        map.put("resolution_source", "2");
        StartLiveViewModel startLiveViewModel4 = this.LIZIZ;
        if (startLiveViewModel4 != null && (interfaceC1162204ZtPl1 = startLiveViewModel4.Pl1()) != null) {
            interfaceC1162204ZtPl1.setValue("2");
        }
        StartLiveViewModel startLiveViewModel5 = this.LIZIZ;
        if (startLiveViewModel5 != null && (interfaceC1162704ZyHm12 = startLiveViewModel5.hm1()) != null && (value2 = interfaceC1162704ZyHm12.getValue()) != null) {
            value2.LIZLLL = 3;
        }
        StartLiveViewModel startLiveViewModel6 = this.LIZIZ;
        if (startLiveViewModel6 != null && (interfaceC1162704ZyHm1 = startLiveViewModel6.hm1()) != null && (value = interfaceC1162704ZyHm1.getValue()) != null) {
            String str3 = this.LJIILLIIL;
            Intrinsics.checkNotNullParameter(str3, "<set-?>");
            value.LJ = str3;
        }
        if (C1446170ncy.LIZIZ()) {
            Lazy lazy2 = VideoProbeTraceUtil.LIZ;
            VideoProbeTraceUtil.LJI(VideoProbeTraceUtil.StatusCode.START_LIVE_IN_PROBE_BUT_EXPIRE, "", this.LJIILLIIL, "2");
        }
        AnchorVideoResolutionManager anchorVideoResolutionManager2 = AnchorVideoResolutionManager.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("applyVideoProbeResult,");
        sb2.append(this.LJIILLIIL);
        String strRelease2 = StringBuilderCache.release(sb2);
        anchorVideoResolutionManager2.getClass();
        AnchorVideoResolutionManager.LJIIZILJ(strRelease2);
        LJI(this.LJIILLIIL);
    }

    /* JADX WARN: Removed duplicated region for block: B:172:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x04e0  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0504  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0531  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x05ec  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x061f  */
    @Override // X.InterfaceC1446410ndM
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.C1446400ndL r18) {
        /*
            Method dump skipped, instructions count: 1707
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1445690ncC.LIZIZ(X.0ndL):void");
    }
}
