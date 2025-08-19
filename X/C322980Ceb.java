package X;

import android.view.View;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.shopping.anchorv4.floatwidget.replay.AnchorV4PlaybackArea;
import com.bytedance.android.shopping.anchorv4.floatwidget.replay.PlayBackEntryVO;
import com.bytedance.android.shopping.anchorv4.tracker.AnchorV4TrackerImpl;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ceb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C322980Ceb implements C0CWC {
    public final AnchorV4VM LIZ;
    public final AnchorV4PlaybackArea LIZIZ;
    public final Map<String, String> LIZJ;
    public final boolean LIZLLL;

    @Override // X.C0CWC
    public final void LIZ(Map<String, ? extends Object> map) {
        String str;
        String str2;
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        if (!this.LIZLLL) {
            str = "a1.b8094.c5958.d6302";
        } else {
            str = "a1.b8094.c5958.d61744";
        }
        PageFinder pageFinderVia = PageFinder.via((View) this.LIZIZ);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        Map<String, Object> mapCreateReportParams = btmSDK.createReportParams(str, pageFinderVia);
        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
        AnchorV4VM anchorV4VM = this.LIZ;
        c326810Ckm.getClass();
        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
        if (anchorV4TrackerImplLIZIZ != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Map<String, String> map2 = this.LIZJ;
            if (map2 != null) {
                linkedHashMap.putAll(map2);
            }
            if (map != null) {
                linkedHashMap.putAll(map);
            }
            linkedHashMap.putAll(mapCreateReportParams);
            linkedHashMap.put("btm", "a1.b8094.c5958.d6302");
            anchorV4TrackerImplLIZIZ.LIZLLL = linkedHashMap;
            AnchorV4TrackerImpl.LJ(anchorV4TrackerImplLIZIZ, "pdp_module_show");
            if (this.LIZLLL) {
                str2 = "livesdk_live_show";
            } else {
                str2 = "explain_replay_entrance_show";
            }
            anchorV4TrackerImplLIZIZ.LIZ(str2, false, "", false, null);
        }
    }

    @Override // X.C0CWC
    public final void LIZIZ(Map<String, ? extends Object> map) {
        String str;
        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ;
        String str2;
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        if (this.LIZLLL) {
            str = "a1.b8094.c5958.d61744";
        } else {
            str = "a1.b8094.c5958.d6302";
        }
        BtmItemBuilder btmItemBuilder = new BtmItemBuilder(str, Boolean.FALSE);
        btmItemBuilder.withView(this.LIZIZ);
        String strCreateBtmId = btmSDK.createBtmId(btmItemBuilder.build());
        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
        AnchorV4VM anchorV4VM = this.LIZ;
        c326810Ckm.getClass();
        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ2 = C326810Ckm.LIZIZ(anchorV4VM);
        if (anchorV4TrackerImplLIZIZ2 != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Map<String, String> map2 = this.LIZJ;
            if (map2 != null) {
                linkedHashMap.putAll(map2);
            }
            linkedHashMap.put("btm_id", strCreateBtmId);
            if (map != null) {
                linkedHashMap.putAll(map);
            }
            anchorV4TrackerImplLIZIZ2.LIZLLL = linkedHashMap;
            if (this.LIZLLL) {
                str2 = "livesdk_live_pd_play";
            } else {
                str2 = "explain_replay_entrance_click";
            }
            anchorV4TrackerImplLIZIZ2.LIZ(str2, true, "", false, null);
        }
        if (this.LIZLLL && (anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(this.LIZ)) != null) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            Map<String, String> map3 = this.LIZJ;
            if (map3 != null) {
                linkedHashMap2.putAll(map3);
            }
            linkedHashMap2.put("btm_id", strCreateBtmId);
            if (map != null) {
                linkedHashMap2.putAll(map);
            }
            anchorV4TrackerImplLIZIZ.LIZLLL = linkedHashMap2;
            anchorV4TrackerImplLIZIZ.LIZ("livesdk_rec_live_play", true, "", false, null);
        }
    }

    public C322980Ceb(AnchorV4VM anchorV4VM, PlayBackEntryVO playBackEntryVO, AnchorV4PlaybackArea anchorV4PlaybackArea) {
        Map<String, String> trackExtra;
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        this.LIZ = anchorV4VM;
        this.LIZIZ = anchorV4PlaybackArea;
        if (playBackEntryVO != null) {
            trackExtra = playBackEntryVO.getTrackExtra();
        } else {
            trackExtra = null;
        }
        this.LIZJ = trackExtra;
        this.LIZLLL = (playBackEntryVO == null || !playBackEntryVO.isShowLiveIcon() || playBackEntryVO.getLivingLink() == null) ? false : true;
    }
}
