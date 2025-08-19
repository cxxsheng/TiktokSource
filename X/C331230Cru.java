package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.bst.api.BstItem;
import com.bytedance.android.bst.api.BstItemBuilder;
import com.bytedance.android.bst.api.BstSDK;
import com.bytedance.android.bst.api.IBstReporter;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.model.response.HeadVideoExtraInfo;
import com.bytedance.android.ec.model.response.VideoExtraInfo;
import com.bytedance.android.shopping.anchorv4.tracker.AnchorV4TrackerImpl;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.AnchorV4HeadV2VO;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderContentModel;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cru, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C331230Cru implements InterfaceC331330Cs4 {
    public final InterfaceC330420Cqb LIZ;
    public final Set<String> LIZIZ;

    public final Map<String, Object> LIZIZ() {
        Map<String, Object> mapEmptyMap;
        String strLJII;
        VideoExtraInfo videoExtraInfoLIZIZ;
        HeadVideoExtraInfo head;
        C329630CpK c329630CpKLIZLLL = this.LIZ.xx().LIZLLL(this.LIZ.getCurrentPosition());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (c329630CpKLIZLLL == null || (videoExtraInfoLIZIZ = c329630CpKLIZLLL.LIZIZ()) == null || (head = videoExtraInfoLIZIZ.getHead()) == null || (mapEmptyMap = head.getTrackMeta()) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        linkedHashMap.putAll(mapEmptyMap);
        if (c329630CpKLIZLLL == null || (strLJII = c329630CpKLIZLLL.LJII()) == null) {
            strLJII = "";
        }
        linkedHashMap.put("video_id", strLJII);
        return linkedHashMap;
    }

    public final void LJII(Map<String, ? extends Object> map) {
        LIZ("pd_images_tab_show", map, false, true, "", null, null, null);
    }

    public final void LJIIIIZZ(RecyclerView recyclerView) {
        LIZ("show_product_main_picture", null, false, false, "", recyclerView, "a1.b8094.c0645.d057069", null);
    }

    public C331230Cru(InterfaceC330420Cqb headAbility) {
        Intrinsics.checkNotNullParameter(headAbility, "headAbility");
        this.LIZ = headAbility;
        this.LIZIZ = new LinkedHashSet();
    }

    public final void LIZJ(boolean z) {
        String str;
        Map<String, String> mapEmptyMap;
        List<HeaderContentModel> cells;
        HeaderContentModel headerContentModel;
        Pair[] pairArr = new Pair[1];
        if (z) {
            str = "open";
        } else {
            str = "close";
        }
        pairArr[0] = TuplesKt.to("click_type", str);
        Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        AnchorV4HeadV2VO anchorV4HeadV2VORS = this.LIZ.rS();
        if (anchorV4HeadV2VORS == null || (cells = anchorV4HeadV2VORS.getCells()) == null || (headerContentModel = (HeaderContentModel) CollectionsKt___CollectionsKt.getOrNull(cells, this.LIZ.getCurrentPosition())) == null || (mapEmptyMap = headerContentModel.getTrack()) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        mapMutableMapOf.putAll(mapEmptyMap);
        mapMutableMapOf.putAll(LIZIZ());
        LIZ("pd_sound_icon_click", mapMutableMapOf, false, true, "", null, null, null);
    }

    public final void LIZLLL(boolean z) {
        String str;
        Map<String, String> mapEmptyMap;
        List<HeaderContentModel> cells;
        HeaderContentModel headerContentModel;
        Pair[] pairArr = new Pair[1];
        if (z) {
            str = "open";
        } else {
            str = "close";
        }
        pairArr[0] = TuplesKt.to("icon_status", str);
        Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        AnchorV4HeadV2VO anchorV4HeadV2VORS = this.LIZ.rS();
        if (anchorV4HeadV2VORS == null || (cells = anchorV4HeadV2VORS.getCells()) == null || (headerContentModel = (HeaderContentModel) CollectionsKt___CollectionsKt.getOrNull(cells, this.LIZ.getCurrentPosition())) == null || (mapEmptyMap = headerContentModel.getTrack()) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        mapMutableMapOf.putAll(mapEmptyMap);
        mapMutableMapOf.putAll(LIZIZ());
        LIZ("pd_sound_icon_show", mapMutableMapOf, false, true, "", null, null, null);
    }

    public final void LJ(boolean z) {
        String str;
        Map<String, String> mapEmptyMap;
        List<HeaderContentModel> cells;
        HeaderContentModel headerContentModel;
        Pair[] pairArr = new Pair[1];
        if (z) {
            str = "play";
        } else {
            str = "pause";
        }
        pairArr[0] = TuplesKt.to("click_type", str);
        Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        AnchorV4HeadV2VO anchorV4HeadV2VORS = this.LIZ.rS();
        if (anchorV4HeadV2VORS == null || (cells = anchorV4HeadV2VORS.getCells()) == null || (headerContentModel = (HeaderContentModel) CollectionsKt___CollectionsKt.getOrNull(cells, this.LIZ.getCurrentPosition())) == null || (mapEmptyMap = headerContentModel.getTrack()) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        mapMutableMapOf.putAll(mapEmptyMap);
        mapMutableMapOf.putAll(LIZIZ());
        LIZ("pd_video_pause_click", mapMutableMapOf, false, true, "", null, null, null);
    }

    public final void LJFF(boolean z) {
        String str;
        Map<String, String> mapEmptyMap;
        List<HeaderContentModel> cells;
        HeaderContentModel headerContentModel;
        Pair[] pairArr = new Pair[1];
        if (z) {
            str = "play";
        } else {
            str = "pause";
        }
        pairArr[0] = TuplesKt.to("icon_status", str);
        Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        AnchorV4HeadV2VO anchorV4HeadV2VORS = this.LIZ.rS();
        if (anchorV4HeadV2VORS == null || (cells = anchorV4HeadV2VORS.getCells()) == null || (headerContentModel = (HeaderContentModel) CollectionsKt___CollectionsKt.getOrNull(cells, this.LIZ.getCurrentPosition())) == null || (mapEmptyMap = headerContentModel.getTrack()) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        mapMutableMapOf.putAll(mapEmptyMap);
        mapMutableMapOf.putAll(LIZIZ());
        LIZ("pd_video_pause_show", mapMutableMapOf, false, true, "", null, null, null);
    }

    public final void LJIIIZ(String str) {
        if (str == null) {
            if (this.LIZ.LIZJ()) {
                str = "big_picture";
            } else {
                str = "main_picture";
            }
        }
        Map<String, ? extends Object> mapLIZIZ = LIZIZ();
        mapLIZIZ.put("from_entrance", str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(((LinkedHashMap) mapLIZIZ).get("video_id"));
        LIZ("pd_video_show", mapLIZIZ, false, false, StringBuilderCache.release(sb), this.LIZ.getRecyclerView(), "a1.b8094.c0645.d057069", null);
    }

    public final void LJI(String actionType, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("action_type", actionType));
        if (map != null) {
            mapMutableMapOf.putAll(map);
        }
        LIZ("pd_images_tab_click", mapMutableMapOf, false, true, "", this.LIZ.getRecyclerView(), "a1.b8094.c0645.d663013", null);
    }

    @Override // X.InterfaceC331330Cs4
    public final void LIZ(String str, final Map<String, ? extends Object> map, final boolean z, boolean z2, String str2, View view, String str3, Integer num) {
        boolean z3;
        Object obj;
        Map<String, String> trackMeta;
        String str4;
        String str5 = str3;
        if (str == null) {
            return;
        }
        if (num != null && num.intValue() > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        String strRelease = null;
        if (z3) {
            if (view != null) {
                BstItemBuilder bstItemBuilder = new BstItemBuilder(view);
                if (str5 == null) {
                    str4 = "";
                } else {
                    str4 = str5;
                }
                bstItemBuilder.setBtm(str4);
                bstItemBuilder.setEvent(str);
                if (str5 != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str5);
                    sb.append(str2);
                    strRelease = StringBuilderCache.release(sb);
                }
                bstItemBuilder.setUniqueKey(strRelease);
                bstItemBuilder.setRuleKey("shopping");
                bstItemBuilder.setReporter(new IBstReporter() { // from class: X.0CrA
                    @Override // com.bytedance.android.bst.api.IBstReporter
                    public final void report(String eventName, Map<Object, ? extends Object> params) {
                        Map<String, String> trackMeta2;
                        Intrinsics.checkNotNullParameter(eventName, "eventName");
                        Intrinsics.checkNotNullParameter(params, "params");
                        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM = this.LIZ.LIZ.getAnchorV4VM();
                        c326810Ckm.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
                        if (anchorV4TrackerImplLIZIZ != null) {
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            C331230Cru c331230Cru = this.LIZ;
                            Map<String, Object> map2 = map;
                            AnchorV4HeadV2VO anchorV4HeadV2VORS = c331230Cru.LIZ.rS();
                            if (anchorV4HeadV2VORS != null && (trackMeta2 = anchorV4HeadV2VORS.getTrackMeta()) != null) {
                                linkedHashMap.putAll(trackMeta2);
                            }
                            if (map2 != null) {
                                linkedHashMap.putAll(map2);
                            }
                            ArrayList arrayList = new ArrayList(params.size());
                            for (Map.Entry<Object, ? extends Object> entry : params.entrySet()) {
                                arrayList.add(TuplesKt.to(entry.getKey().toString(), entry.getValue()));
                            }
                            MapsKt__MapsKt.putAll(linkedHashMap, arrayList);
                            anchorV4TrackerImplLIZIZ.LIZLLL = linkedHashMap;
                            anchorV4TrackerImplLIZIZ.LIZ(eventName, true, "", z, null);
                        }
                    }
                });
                BstItem bstItemBuild = bstItemBuilder.build();
                if (num != null) {
                    if (num.intValue() == 1) {
                        BstSDK.INSTANCE.autoShowTrack(bstItemBuild);
                        return;
                    } else {
                        if (num.intValue() != 2) {
                            return;
                        }
                        BstSDK.INSTANCE.clickTrack(bstItemBuild);
                        return;
                    }
                }
                return;
            }
            return;
        }
        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
        AnchorV4VM anchorV4VM = this.LIZ.getAnchorV4VM();
        c326810Ckm.getClass();
        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
        if (anchorV4TrackerImplLIZIZ != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            AnchorV4HeadV2VO anchorV4HeadV2VORS = this.LIZ.rS();
            if (anchorV4HeadV2VORS != null && (trackMeta = anchorV4HeadV2VORS.getTrackMeta()) != null) {
                linkedHashMap.putAll(trackMeta);
            }
            if (map != null) {
                linkedHashMap.putAll(map);
            }
            if (C337620D5h.LIZJ(str5)) {
                linkedHashMap.put("btm", str5);
            }
            if (map != null) {
                obj = map.get("from_entrance");
            } else {
                obj = null;
            }
            if (Intrinsics.areEqual(obj, "big_picture")) {
                linkedHashMap.put("enter_source", "pdp_head");
            }
            anchorV4TrackerImplLIZIZ.LIZLLL = linkedHashMap;
            if (str5 == null) {
                str5 = "a1.b8094.c0.d0";
            }
            anchorV4TrackerImplLIZIZ.LIZLLL(view, str5, null);
            anchorV4TrackerImplLIZIZ.LIZ(str, z2, str2, z, PageFinder.via(view));
        }
    }
}
