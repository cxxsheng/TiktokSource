package X;

import androidx.core.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractStickerTracksContext;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractTrackPage;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractionCheckInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.MainBusinessContext;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.NormalTrackTimeStamp;
import com.ss.android.ugc.aweme.sticker.data.OptionsBean;
import com.ss.android.ugc.aweme.sticker.data.VoteStruct;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0TMS, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TMS {
    public static InteractStickerTracksContext LJIIL(MainBusinessContext mainBusinessContext) {
        if (mainBusinessContext != null) {
            return mainBusinessContext.mInteractStickerContext;
        }
        return null;
    }

    public static boolean LJIIZILJ(CreationData creationData) {
        if (creationData == null || CollectionUtils.isEmpty(LIZIZ(creationData.getMainBusinessContext(), InteractTrackPage.TRACK_PAGE_RECORD))) {
            return false;
        }
        return true;
    }

    public static InteractionCheckInfo LIZJ(VoteStruct voteStruct) {
        if (voteStruct == null) {
            return null;
        }
        InteractionCheckInfo interactionCheckInfo = new InteractionCheckInfo();
        LinkedList linkedList = new LinkedList();
        if (!CollectionUtils.isEmpty(voteStruct.getOptions())) {
            Iterator<OptionsBean> it = voteStruct.getOptions().iterator();
            while (it.hasNext()) {
                linkedList.add(it.next().getPostOption());
            }
            interactionCheckInfo.setOptions(linkedList);
        }
        interactionCheckInfo.setQuestion(voteStruct.getQuestion());
        return interactionCheckInfo;
    }

    public static NormalTrackTimeStamp LJ(InteractStickerStruct interactStickerStruct) {
        List list;
        try {
            list = (List) CreativeNetworkFactory.LIZLLL().fromJson(interactStickerStruct.getTrackList(), new TypeToken<List<NormalTrackTimeStamp>>() { // from class: X.0TMT
            }.getType());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.inf3.int3.int15", "gint4stiloc1", "java/lang/Exception", ProfileManager.VERSION);
            list = null;
        }
        if (CollectionUtils.isEmpty(list)) {
            return null;
        }
        return (NormalTrackTimeStamp) list.get(0);
    }

    public static InteractStickerTracksContext LJIILIIL(String str) {
        if (StringUtils.isEmpty(str)) {
            return null;
        }
        try {
            return ((MainBusinessContext) CreativeNetworkFactory.LIZLLL().fromJson(str, MainBusinessContext.class)).mInteractStickerContext;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.inf3.int3.int15", "gtracon5", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static Pair<String, String> LJIILL(MainBusinessContext mainBusinessContext) {
        List<InteractStickerStruct> listLJIIJJI = LJIIJJI(mainBusinessContext, 1, InteractTrackPage.TRACK_PAGE_EDIT);
        if (listLJIIJJI != null && !listLJIIJJI.isEmpty() && !StringUtils.isEmpty(listLJIIJJI.get(0).getAttr())) {
            return LJIILLIIL(listLJIIJJI.get(0));
        }
        return new Pair<>("", "");
    }

    public static Pair<String, String> LJI(InteractStickerStruct interactStickerStruct) {
        String str;
        String str2;
        HashMap map;
        String str3 = "";
        if (interactStickerStruct != null && !StringUtils.isEmpty(interactStickerStruct.getAttr())) {
            try {
                map = (HashMap) CreativeNetworkFactory.LIZLLL().fromJson(interactStickerStruct.getAttr(), new TypeToken<HashMap<String, String>>() { // from class: X.08Bp
                }.getType());
            } catch (Exception e) {
                e = e;
                str = "";
            }
            if (map == null) {
                str2 = "";
                return new Pair<>(str3, str2);
            }
            if (!map.containsKey("live_notice_sticker_id")) {
                str = "";
            } else {
                str = (String) map.get("live_notice_sticker_id");
            }
            try {
            } catch (Exception e2) {
                e = e2;
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.inf3.int3.int15", "glivnotstiids", "java/lang/Exception", ProfileManager.VERSION);
                C1G59.LJIIIZ(C418520GMl.LIZIZ, e);
                str2 = "";
                str3 = str;
                return new Pair<>(str3, str2);
            }
            if (!map.containsKey("live_notice_sticker_tab_id")) {
                str2 = "";
            } else {
                str2 = (String) map.get("live_notice_sticker_tab_id");
            }
            str3 = str;
            return new Pair<>(str3, str2);
        }
        return new Pair<>("", "");
    }

    public static Pair<String, JSONObject> LJII(MainBusinessContext mainBusinessContext) {
        if (mainBusinessContext == null) {
            return null;
        }
        HashMap map = new HashMap();
        List<InteractStickerStruct> listLJIIIZ = LJIIIZ(mainBusinessContext, InteractTrackPage.TRACK_PAGE_RECORD);
        if (!CollectionUtils.isEmpty(listLJIIIZ)) {
            map.put("interaction_stickers", GsonProtectorUtils.toJson(CreativeNetworkFactory.LIZLLL(), listLJIIIZ));
        }
        List<InteractStickerStruct> listLJIIJJI = LJIIJJI(mainBusinessContext, 2, InteractTrackPage.TRACK_PAGE_EDIT);
        if (!CollectionUtils.isEmpty(listLJIIJJI)) {
            map.put("interaction_stickers", GsonProtectorUtils.toJson(CreativeNetworkFactory.LIZLLL(), listLJIIJJI));
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("com.bytedance.info", GsonProtectorUtils.toJson(CreativeNetworkFactory.LIZLLL(), map));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.inf3.int3.int15", "gmet4jstr", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return new Pair<>("com.android.information", jSONObject);
    }

    public static Pair<String, String> LJIILLIIL(InteractStickerStruct interactStickerStruct) {
        String str;
        String str2;
        String str3 = "";
        if (interactStickerStruct != null && !StringUtils.isEmpty(interactStickerStruct.getAttr())) {
            try {
                HashMap map = (HashMap) CreativeNetworkFactory.LIZLLL().fromJson(interactStickerStruct.getAttr(), new TypeToken<HashMap<String, String>>() { // from class: X.08Bo
                }.getType());
                if (map == null) {
                    str = "";
                } else {
                    if (!map.containsKey("poll_sticker_id")) {
                        str2 = "";
                    } else {
                        str2 = (String) map.get("poll_sticker_id");
                    }
                    try {
                        if (map.containsKey("poll_sticker_tab_id")) {
                            str3 = (String) map.get("poll_sticker_tab_id");
                        }
                        if (map.containsKey("vote_sticker_id")) {
                            str = str3;
                            str3 = (String) map.get("vote_sticker_id");
                        } else {
                            str = str3;
                            str3 = str2;
                        }
                    } catch (Exception e) {
                        e = e;
                        str = str3;
                        str3 = str2;
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.inf3.int3.int15", "gvotstiids", "java/lang/Exception", ProfileManager.VERSION);
                        C1G59.LJIIIZ(C418520GMl.LIZIZ, e);
                        return new Pair<>(str3, str);
                    }
                }
            } catch (Exception e2) {
                e = e2;
                str = "";
            }
            return new Pair<>(str3, str);
        }
        return new Pair<>("", "");
    }

    public static List<InteractStickerStruct> LIZIZ(MainBusinessContext mainBusinessContext, InteractTrackPage... interactTrackPageArr) {
        LinkedList linkedList = new LinkedList();
        InteractStickerTracksContext interactStickerTracksContextLJIIL = LJIIL(mainBusinessContext);
        if (interactStickerTracksContextLJIIL != null && !interactStickerTracksContextLJIIL.isEmpty(interactTrackPageArr)) {
            linkedList.addAll(interactStickerTracksContextLJIIL.getStickerStructsByPage(interactTrackPageArr));
            return linkedList;
        }
        return null;
    }

    public static List<InteractStickerStruct> LIZLLL(MainBusinessContext mainBusinessContext, InteractTrackPage... interactTrackPageArr) {
        InteractStickerTracksContext interactStickerTracksContextLJIIL = LJIIL(mainBusinessContext);
        if (interactStickerTracksContextLJIIL != null && !interactStickerTracksContextLJIIL.isEmpty(interactTrackPageArr)) {
            return interactStickerTracksContextLJIIL.getStickerStructsByPage(interactTrackPageArr);
        }
        return null;
    }

    public static NormalTrackTimeStamp LJFF(InteractStickerStruct interactStickerStruct, boolean z) {
        NormalTrackTimeStamp normalTrackTimeStampLJ = LJ(interactStickerStruct);
        if (z && normalTrackTimeStampLJ != null) {
            normalTrackTimeStampLJ.setY(((normalTrackTimeStampLJ.getY() + 0.16666667f) * 3.0f) / 4);
        }
        return normalTrackTimeStampLJ;
    }

    public static List<InteractStickerStruct> LJIILJJIL(String str, InteractTrackPage interactTrackPage) {
        InteractStickerTracksContext interactStickerTracksContextLJIILIIL = LJIILIIL(str);
        if (interactStickerTracksContextLJIILIIL == null) {
            return null;
        }
        return interactStickerTracksContextLJIILIIL.getStickerStructsByPage(interactTrackPage);
    }

    public static void LJIJ(C0S1H c0s1h, MainBusinessContext mainBusinessContext) {
        JSONObject jSONObject;
        Pair<String, JSONObject> pairLJII = LJII(mainBusinessContext);
        if (pairLJII != null && (jSONObject = pairLJII.second) != null) {
            c0s1h.LJJJIL("com.android.information", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        }
    }

    public static List LJIIJ(BaseShortVideoContext baseShortVideoContext, InteractTrackPage interactTrackPage) {
        InteractStickerTracksContext interactStickerTracksContextLJIILIIL;
        if (baseShortVideoContext instanceof VideoPublishEditModel) {
            interactStickerTracksContextLJIILIIL = LJIIL(((VideoPublishEditModel) baseShortVideoContext).getMainBusinessContext());
        } else if (baseShortVideoContext instanceof CreationData) {
            interactStickerTracksContextLJIILIIL = LJIIL(((CreationData) baseShortVideoContext).getMainBusinessContext());
        } else {
            interactStickerTracksContextLJIILIIL = LJIILIIL(baseShortVideoContext.getMainBusinessData());
        }
        if (interactStickerTracksContextLJIILIIL == null) {
            return null;
        }
        return interactStickerTracksContextLJIILIIL.getTrackByType(1, interactTrackPage);
    }

    public static Collection<InteractStickerStruct> LJIIIIZZ(BaseShortVideoContext baseShortVideoContext, InteractTrackPage... interactTrackPageArr) {
        InteractStickerTracksContext interactStickerTracksContextLJIILIIL;
        if (baseShortVideoContext instanceof VideoPublishEditModel) {
            interactStickerTracksContextLJIILIIL = LJIIL(((VideoPublishEditModel) baseShortVideoContext).getMainBusinessContext());
        } else if (baseShortVideoContext instanceof CreationData) {
            interactStickerTracksContextLJIILIIL = LJIIL(((CreationData) baseShortVideoContext).getMainBusinessContext());
        } else {
            interactStickerTracksContextLJIILIIL = LJIILIIL(baseShortVideoContext.getMainBusinessData());
        }
        if (interactStickerTracksContextLJIILIIL != null && !interactStickerTracksContextLJIILIIL.isEmpty(interactTrackPageArr)) {
            List<InteractStickerStruct> stickerStructsByPage = interactStickerTracksContextLJIILIIL.getStickerStructsByPage(interactTrackPageArr);
            for (InteractStickerStruct interactStickerStruct : stickerStructsByPage) {
                if (interactStickerStruct.getPoiStruct() != null) {
                    PoiStruct poiStruct = new PoiStruct();
                    poiStruct.setPoiId(interactStickerStruct.getPoiStruct().getPoiId());
                    interactStickerStruct.setPoiStruct(poiStruct);
                }
                if (interactStickerStruct.getVoteStruct() != null) {
                    VoteStruct voteStruct = interactStickerStruct.getVoteStruct();
                    if (!CollectionUtils.isEmpty(voteStruct.getOptions()) && voteStruct.getOptions().size() >= 2) {
                        if (StringUtils.isEmpty(voteStruct.getOptions().get(0).getPostOption())) {
                            voteStruct.getOptions().get(0).setPostOption(C2268221DjV.LIZIZ().getString(R.string.__res_0x7f11b801));
                        }
                        if (StringUtils.isEmpty(voteStruct.getOptions().get(1).getPostOption())) {
                            voteStruct.getOptions().get(1).setPostOption(C2268221DjV.LIZIZ().getString(R.string.__res_0x7f11b802));
                        }
                    }
                }
            }
            return stickerStructsByPage;
        }
        return null;
    }

    public static List<InteractStickerStruct> LJIIIZ(MainBusinessContext mainBusinessContext, InteractTrackPage... interactTrackPageArr) {
        InteractStickerTracksContext interactStickerTracksContextLJIIL = LJIIL(mainBusinessContext);
        if (interactStickerTracksContextLJIIL != null && !interactStickerTracksContextLJIIL.isEmpty(interactTrackPageArr)) {
            List<InteractStickerStruct> stickerStructsByPage = interactStickerTracksContextLJIIL.getStickerStructsByPage(interactTrackPageArr);
            for (InteractStickerStruct interactStickerStruct : stickerStructsByPage) {
                if (interactStickerStruct.getPoiStruct() != null) {
                    PoiStruct poiStruct = new PoiStruct();
                    poiStruct.setPoiId(interactStickerStruct.getPoiStruct().getPoiId());
                    interactStickerStruct.setPoiStruct(poiStruct);
                }
                if (interactStickerStruct.getVoteStruct() != null) {
                    VoteStruct voteStruct = interactStickerStruct.getVoteStruct();
                    if (!CollectionUtils.isEmpty(voteStruct.getOptions()) && voteStruct.getOptions().size() >= 2) {
                        if (StringUtils.isEmpty(voteStruct.getOptions().get(0).getPostOption())) {
                            voteStruct.getOptions().get(0).setPostOption(C2268221DjV.LIZIZ().getString(R.string.__res_0x7f11b801));
                        }
                        if (StringUtils.isEmpty(voteStruct.getOptions().get(1).getPostOption())) {
                            voteStruct.getOptions().get(1).setPostOption(C2268221DjV.LIZIZ().getString(R.string.__res_0x7f11b802));
                        }
                    }
                }
            }
            return stickerStructsByPage;
        }
        return null;
    }

    public static List<InteractStickerStruct> LJIIJJI(MainBusinessContext mainBusinessContext, int i, InteractTrackPage interactTrackPage) {
        InteractStickerTracksContext interactStickerTracksContextLJIIL = LJIIL(mainBusinessContext);
        if (interactStickerTracksContextLJIIL == null) {
            return null;
        }
        return interactStickerTracksContextLJIIL.getTrackByType(Integer.valueOf(i), interactTrackPage);
    }

    public static String LJIJI(MainBusinessContext mainBusinessContext, List<InteractStickerStruct> list, InteractTrackPage interactTrackPage) {
        if (mainBusinessContext == null) {
            mainBusinessContext = new MainBusinessContext();
        }
        InteractStickerTracksContext interactStickerTracksContext = mainBusinessContext.mInteractStickerContext;
        if (interactStickerTracksContext == null) {
            interactStickerTracksContext = new InteractStickerTracksContext();
        }
        interactStickerTracksContext.upDateStickerStructs(list, interactTrackPage);
        mainBusinessContext.setInteractStickerContext(interactStickerTracksContext);
        return GsonProtectorUtils.toJson(CreativeNetworkFactory.LIZLLL(), mainBusinessContext);
    }

    public static String LIZ(String str, List<InteractStickerStruct> list, InteractTrackPage interactTrackPage) {
        MainBusinessContext mainBusinessContext;
        if (StringUtils.isEmpty(str)) {
            mainBusinessContext = new MainBusinessContext();
        } else {
            try {
                mainBusinessContext = (MainBusinessContext) CreativeNetworkFactory.LIZLLL().fromJson(str, MainBusinessContext.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.inf3.int3.int15", "atra18", "java/lang/Exception", ProfileManager.VERSION);
                mainBusinessContext = new MainBusinessContext();
            }
        }
        InteractStickerTracksContext interactStickerTracksContext = mainBusinessContext.mInteractStickerContext;
        if (interactStickerTracksContext == null) {
            interactStickerTracksContext = new InteractStickerTracksContext();
        }
        interactStickerTracksContext.addStickerStructs(list, interactTrackPage);
        mainBusinessContext.setInteractStickerContext(interactStickerTracksContext);
        return GsonProtectorUtils.toJson(CreativeNetworkFactory.LIZLLL(), mainBusinessContext);
    }

    public static String LJIJJ(String str, List<InteractStickerStruct> list, InteractTrackPage interactTrackPage) {
        MainBusinessContext mainBusinessContext;
        if (StringUtils.isEmpty(str)) {
            mainBusinessContext = new MainBusinessContext();
        } else {
            try {
                mainBusinessContext = (MainBusinessContext) CreativeNetworkFactory.LIZLLL().fromJson(str, MainBusinessContext.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.inf3.int3.int15", "utra18", "java/lang/Exception", ProfileManager.VERSION);
                mainBusinessContext = new MainBusinessContext();
            }
        }
        InteractStickerTracksContext interactStickerTracksContext = mainBusinessContext.mInteractStickerContext;
        if (interactStickerTracksContext == null) {
            interactStickerTracksContext = new InteractStickerTracksContext();
        }
        interactStickerTracksContext.upDateStickerStructs(list, interactTrackPage);
        mainBusinessContext.setInteractStickerContext(interactStickerTracksContext);
        return GsonProtectorUtils.toJson(CreativeNetworkFactory.LIZLLL(), mainBusinessContext);
    }
}
