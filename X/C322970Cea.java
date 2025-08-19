package X;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.utils.ECUrlUtil;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.shopping.anchorv4.dto.base.Action;
import com.bytedance.android.shopping.anchorv4.dto.base.Link;
import com.bytedance.android.shopping.anchorv4.tracker.AnchorV4TrackerImpl;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.head.AnchorV4HeadMeta;
import com.bytedance.android.shopping.anchorv4.voavhs.head.HeadBusinessMeta;
import com.bytedance.android.shopping.anchorv4.voavhs.kolevaluation.AnchorV4KolEvaluationBusinessMeta;
import com.google.gson.internal.LinkedTreeMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0Cea, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C322970Cea implements InterfaceC319430CXi {
    public final Context a;
    public final AnchorV4VM b;
    public final AnchorV4HeadMeta c;

    @Override // X.InterfaceC319430CXi
    public final Function0<Unit> I(Action action) {
        return null;
    }

    @Override // X.InterfaceC319430CXi
    public final void G(Action action, Object obj) {
        String id;
        LinkedTreeMap<String, Object> trackMeta = null;
        if (action != null && (id = action.getId()) != null) {
            int iHashCode = id.hashCode();
            if (iHashCode != -336084919) {
                if (iHashCode != 1583504725) {
                    if (iHashCode == 1734847841 && id.equals("kol_review_more_video")) {
                        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM = this.b;
                        c326810Ckm.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
                        if (anchorV4TrackerImplLIZIZ != null) {
                            anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("type", "pioneer_test"));
                            anchorV4TrackerImplLIZIZ.LIZ("pd_images_tab_more_show", false, "", false, null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (!id.equals("action_live")) {
                    return;
                }
                C326810Ckm c326810Ckm2 = C326810Ckm.LIZ;
                AnchorV4VM anchorV4VM2 = this.b;
                c326810Ckm2.getClass();
                AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ2 = C326810Ckm.LIZIZ(anchorV4VM2);
                if (anchorV4TrackerImplLIZIZ2 == null) {
                    return;
                }
                AnchorV4HeadMeta anchorV4HeadMeta = this.c;
                if (anchorV4HeadMeta != null) {
                    trackMeta = anchorV4HeadMeta.getTrackMeta();
                }
                anchorV4TrackerImplLIZIZ2.LIZLLL = trackMeta;
                anchorV4TrackerImplLIZIZ2.LIZ("livesdk_live_show", false, "", false, null);
                return;
            }
            if (!id.equals("action_play_back")) {
                return;
            }
            C326810Ckm c326810Ckm3 = C326810Ckm.LIZ;
            AnchorV4VM anchorV4VM3 = this.b;
            c326810Ckm3.getClass();
            AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ3 = C326810Ckm.LIZIZ(anchorV4VM3);
            if (anchorV4TrackerImplLIZIZ3 == null) {
                return;
            }
            AnchorV4HeadMeta anchorV4HeadMeta2 = this.c;
            if (anchorV4HeadMeta2 != null) {
                trackMeta = anchorV4HeadMeta2.getTrackMeta();
            }
            anchorV4TrackerImplLIZIZ3.LIZLLL = trackMeta;
            anchorV4TrackerImplLIZIZ3.LIZ("explain_replay_entrance_show", false, "", false, null);
        }
    }

    public C322970Cea(Context context, AnchorV4VM vm, AnchorV4HeadMeta anchorV4HeadMeta) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(vm, "vm");
        this.a = context;
        this.b = vm;
        this.c = anchorV4HeadMeta;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // X.InterfaceC319430CXi
    public final void h0(View view, Action action, Object obj) {
        JSONObject jSONObject;
        HeadBusinessMeta businessMeta;
        AnchorV4KolEvaluationBusinessMeta kolMeta;
        String kolVideoListSchema;
        LinkedTreeMap<String, Object> trackMeta;
        HeadBusinessMeta businessMeta2;
        AnchorV4KolEvaluationBusinessMeta kolMeta2;
        String kolVideoListSchema2;
        AnchorV4HeadMeta anchorV4HeadMeta;
        HeadBusinessMeta businessMeta3;
        Link liveLink;
        String linkUrl;
        Activity activity;
        int iOptInt;
        String str;
        HeadBusinessMeta businessMeta4;
        AnchorV4KolEvaluationBusinessMeta kolMeta3;
        String kolVideoPlaySchema;
        Object obj2;
        HeadBusinessMeta businessMeta5;
        AnchorV4KolEvaluationBusinessMeta kolMeta4;
        List<String> kolAuthorIdList;
        Object orNull;
        HeadBusinessMeta businessMeta6;
        AnchorV4KolEvaluationBusinessMeta kolMeta5;
        List<String> kolAwemeIdList;
        JSONObject jSONObjectLJIJI;
        AnchorV4HeadMeta anchorV4HeadMeta2;
        HeadBusinessMeta businessMeta7;
        Link replayLink;
        String linkUrl2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(action, "action");
        String id = action.getId();
        if (id != null) {
            Object obj3 = null;
            Activity activity2 = null;
            obj3 = null;
            switch (id.hashCode()) {
                case -336084919:
                    if (id.equals("action_play_back") && (anchorV4HeadMeta2 = this.c) != null && (businessMeta7 = anchorV4HeadMeta2.getBusinessMeta()) != null && (replayLink = businessMeta7.getReplayLink()) != null && (linkUrl2 = replayLink.getLinkUrl()) != null) {
                        Context context = view.getContext();
                        if (context instanceof Activity) {
                            activity2 = (Activity) context;
                        }
                        if (activity2 != null) {
                            ECRouterService.INSTANCE.openAllSchema(C0D0O.LIZJ(linkUrl2, view, "a1.b8094.c5958.d6302", new Pair[0]), activity2);
                        }
                        BtmSDK btmSDK = BtmSDK.INSTANCE;
                        BtmItemBuilder btmItemBuilder = new BtmItemBuilder("a1.b8094.c5958.d6302", Boolean.FALSE);
                        btmItemBuilder.withView(view);
                        String strCreateBtmId = btmSDK.createBtmId(btmItemBuilder.build());
                        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM = this.b;
                        c326810Ckm.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
                        if (anchorV4TrackerImplLIZIZ != null) {
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            LinkedTreeMap<String, Object> trackMeta2 = this.c.getTrackMeta();
                            if (trackMeta2 != null) {
                                linkedHashMap.putAll(trackMeta2);
                            }
                            linkedHashMap.put("btm_id", strCreateBtmId);
                            anchorV4TrackerImplLIZIZ.LIZLLL = linkedHashMap;
                            anchorV4TrackerImplLIZIZ.LIZ("explain_replay_entrance_click", true, "", false, null);
                            break;
                        }
                    }
                    break;
                case -266569678:
                    if (id.equals("kol_review_video_list")) {
                        String meta = action.getMeta();
                        if (meta != null && (jSONObjectLJIJI = C337620D5h.LJIJI(meta)) != null) {
                            iOptInt = jSONObjectLJIJI.optInt("index");
                        } else {
                            iOptInt = 0;
                        }
                        AnchorV4HeadMeta anchorV4HeadMeta3 = this.c;
                        if (anchorV4HeadMeta3 != null && (businessMeta6 = anchorV4HeadMeta3.getBusinessMeta()) != null && (kolMeta5 = businessMeta6.getKolMeta()) != null && (kolAwemeIdList = kolMeta5.getKolAwemeIdList()) != null) {
                            str = (String) CollectionsKt___CollectionsKt.getOrNull(kolAwemeIdList, iOptInt);
                        } else {
                            str = null;
                        }
                        Object obj4 = "";
                        if (str == null) {
                            str = "";
                        }
                        AnchorV4HeadMeta anchorV4HeadMeta4 = this.c;
                        if (anchorV4HeadMeta4 != null && (businessMeta5 = anchorV4HeadMeta4.getBusinessMeta()) != null && (kolMeta4 = businessMeta5.getKolMeta()) != null && (kolAuthorIdList = kolMeta4.getKolAuthorIdList()) != null && (orNull = CollectionsKt___CollectionsKt.getOrNull(kolAuthorIdList, iOptInt)) != null) {
                            obj4 = orNull;
                        }
                        AnchorV4HeadMeta anchorV4HeadMeta5 = this.c;
                        if (anchorV4HeadMeta5 != null && (businessMeta4 = anchorV4HeadMeta5.getBusinessMeta()) != null && (kolMeta3 = businessMeta4.getKolMeta()) != null && (kolVideoPlaySchema = kolMeta3.getKolVideoPlaySchema()) != null) {
                            Uri uri = Uri.parse(kolVideoPlaySchema);
                            if (StringsKt__StringsKt.contains$default((CharSequence) kolVideoPlaySchema, (CharSequence) "#click_video_id", false, 2, (Object) null)) {
                                String strReplace$default = StringsKt__StringsJVMKt.replace$default(kolVideoPlaySchema, "#click_video_id", str, false, 4, (Object) null);
                                JSONObject jSONObjectLJIJI2 = C337620D5h.LJIJI(uri.getQueryParameter("tracker"));
                                if (jSONObjectLJIJI2 == null) {
                                    jSONObjectLJIJI2 = new JSONObject();
                                }
                                jSONObjectLJIJI2.put("kol_video_id", str);
                                jSONObjectLJIJI2.put("kol_author_id", obj4);
                                jSONObjectLJIJI2.put("kol_video_rank", iOptInt + 1);
                                ECUrlUtil eCUrlUtil = ECUrlUtil.INSTANCE;
                                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJIJI2);
                                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                                eCUrlUtil.replaceOrAppend(strReplace$default, "tracker", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                                kolVideoPlaySchema = eCUrlUtil.replaceOrAppend(strReplace$default, "enter_from", "kol_product_video");
                            }
                            ECRouterService.INSTANCE.openSchema(this.a, kolVideoPlaySchema);
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                            LinkedTreeMap<String, Object> trackMeta3 = this.c.getTrackMeta();
                            if (trackMeta3 != null && (obj2 = trackMeta3.get("content_source")) != null) {
                                linkedHashMap2.put("content_source", obj2.toString());
                            }
                            linkedHashMap2.put("video_id", str);
                            linkedHashMap2.put("location", "tab");
                            C326810Ckm c326810Ckm2 = C326810Ckm.LIZ;
                            AnchorV4VM anchorV4VM2 = this.b;
                            c326810Ckm2.getClass();
                            AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ2 = C326810Ckm.LIZIZ(anchorV4VM2);
                            if (anchorV4TrackerImplLIZIZ2 != null) {
                                anchorV4TrackerImplLIZIZ2.LIZLLL = linkedHashMap2;
                                anchorV4TrackerImplLIZIZ2.LIZ("goods_video_click", true, "", false, null);
                                break;
                            }
                        }
                    }
                    break;
                case 1583504725:
                    if (id.equals("action_live") && (anchorV4HeadMeta = this.c) != null && (businessMeta3 = anchorV4HeadMeta.getBusinessMeta()) != null && (liveLink = businessMeta3.getLiveLink()) != null && (linkUrl = liveLink.getLinkUrl()) != null) {
                        Context context2 = view.getContext();
                        if (context2 instanceof Activity) {
                            activity = (Activity) context2;
                        } else {
                            activity = null;
                        }
                        if (activity != null) {
                            ECRouterService.INSTANCE.openAllSchema(C0D0O.LIZJ(linkUrl, view, "a1.b8094.c5958.d61744", new Pair[0]), activity);
                        }
                        BtmItemBuilder btmItemBuilder2 = new BtmItemBuilder("a1.b8094.c5958.d61744", null);
                        btmItemBuilder2.withPageFinder(PageFinder.via(view));
                        btmItemBuilder2.setTargetPagesBtm("a1128.b3295");
                        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                        LinkedTreeMap<String, Object> trackMeta4 = this.c.getTrackMeta();
                        if (trackMeta4 != null) {
                            linkedHashMap3.putAll(trackMeta4);
                        }
                        linkedHashMap3.put("btm_id", btmItemBuilder2.obtainEventBtmParams());
                        C326810Ckm c326810Ckm3 = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM3 = this.b;
                        c326810Ckm3.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ3 = C326810Ckm.LIZIZ(anchorV4VM3);
                        if (anchorV4TrackerImplLIZIZ3 != null) {
                            anchorV4TrackerImplLIZIZ3.LIZLLL = linkedHashMap3;
                            anchorV4TrackerImplLIZIZ3.LIZ("livesdk_rec_live_play", true, "", false, null);
                        }
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ4 = C326810Ckm.LIZIZ(this.b);
                        if (anchorV4TrackerImplLIZIZ4 != null) {
                            anchorV4TrackerImplLIZIZ4.LIZLLL = linkedHashMap3;
                            anchorV4TrackerImplLIZIZ4.LIZ("livesdk_live_pd_play", true, "", false, null);
                            break;
                        }
                    }
                    break;
                case 1734847841:
                    if (id.equals("kol_review_more_video")) {
                        AnchorV4HeadMeta anchorV4HeadMeta6 = this.c;
                        if (anchorV4HeadMeta6 == null || (businessMeta2 = anchorV4HeadMeta6.getBusinessMeta()) == null || (kolMeta2 = businessMeta2.getKolMeta()) == null || (kolVideoListSchema2 = kolMeta2.getKolVideoListSchema()) == null || (jSONObject = C337620D5h.LJIJI(Uri.parse(kolVideoListSchema2).getQueryParameter("tracker"))) == null) {
                            jSONObject = new JSONObject();
                        }
                        AnchorV4HeadMeta anchorV4HeadMeta7 = this.c;
                        if (anchorV4HeadMeta7 != null && (trackMeta = anchorV4HeadMeta7.getTrackMeta()) != null) {
                            obj3 = trackMeta.get("kol_video_cnt");
                        }
                        jSONObject.put("kol_all_video_cnt", obj3);
                        for (Map.Entry<String, Object> entry : this.b.getEventParams().entrySet()) {
                            jSONObject.put(entry.getKey(), entry.getValue());
                        }
                        AnchorV4HeadMeta anchorV4HeadMeta8 = this.c;
                        if (anchorV4HeadMeta8 != null && (businessMeta = anchorV4HeadMeta8.getBusinessMeta()) != null && (kolMeta = businessMeta.getKolMeta()) != null && (kolVideoListSchema = kolMeta.getKolVideoListSchema()) != null) {
                            ECRouterService eCRouterService = ECRouterService.INSTANCE;
                            Context context3 = this.a;
                            ECUrlUtil eCUrlUtil2 = ECUrlUtil.INSTANCE;
                            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
                            eCRouterService.openSchema(context3, eCUrlUtil2.replaceOrAppend(kolVideoListSchema, "tracker", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2));
                        }
                        C326810Ckm c326810Ckm4 = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM4 = this.b;
                        c326810Ckm4.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ5 = C326810Ckm.LIZIZ(anchorV4VM4);
                        if (anchorV4TrackerImplLIZIZ5 != null) {
                            anchorV4TrackerImplLIZIZ5.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("type", "pioneer_test"));
                            anchorV4TrackerImplLIZIZ5.LIZ("pd_images_tab_more_click", true, "", false, null);
                            break;
                        }
                    }
                    break;
            }
        }
    }
}
