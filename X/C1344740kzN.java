package X;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.network.bean.AwemeSearchMusicList;
import com.ss.android.ugc.aweme.music.network.bean.SearchMusic;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0kzN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1344740kzN {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZJ(Integer num) {
        if (num != null) {
            int iIntValue = num.intValue();
            if (iIntValue != 2) {
                if (iIntValue != 9) {
                    if (iIntValue == 15) {
                        return UGCMonitor.TYPE_VIDEO;
                    }
                    return null;
                }
                return "word";
            }
            return UGCMonitor.TYPE_PHOTO;
        }
        return null;
    }

    public static String LIZIZ(Integer num) {
        if (num != null) {
            int iIntValue = num.intValue();
            if (iIntValue != 2) {
                if (iIntValue == 5) {
                    return "open_live";
                }
                switch (iIntValue) {
                    case 9:
                        return "snapshot";
                    case 10:
                    case 11:
                        return "section_photo";
                    default:
                        switch (iIntValue) {
                            case 14:
                                return "section_photo";
                            case 15:
                                return "snapshot";
                            case 16:
                                return "photograph_album";
                            default:
                                return null;
                        }
                }
            }
            return "snapshot";
        }
        return null;
    }

    public static Integer LIZLLL(Integer num) {
        if (num != null) {
            int iIntValue = num.intValue();
            if (iIntValue != 10) {
                if (iIntValue != 11) {
                    if (iIntValue == 14) {
                        return 180;
                    }
                    return null;
                }
                return 60;
            }
            return 15;
        }
        return null;
    }

    public static List LIZ(AwemeSearchMusicList list, LogPbBean logPb) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(logPb, "logPb");
        ArrayList arrayList = new ArrayList();
        String json = GsonUtil.toJson(logPb);
        List<SearchMusic> listLJJLIIIJLJLI = list.LJJLIIIJLJLI();
        if (listLJJLIIIJLJLI != null) {
            for (SearchMusic searchMusic : listLJJLIIIJLJLI) {
                if (searchMusic != null) {
                    C1344710kzK c1344710kzK = C1344710kzK.LIZIZ;
                    Intrinsics.checkNotNull(json);
                    C0ZGB c0zgbLIZJ = c1344710kzK.LIZJ(searchMusic, logPb, json);
                    if (c0zgbLIZJ != null) {
                        arrayList.add(c0zgbLIZJ);
                    } else {
                        Music music = searchMusic.getMusic();
                        if (music != null) {
                            MusicBuzModel.Companion.getClass();
                            MusicBuzModel musicBuzModelLIZ = C2259771DQe.LIZ(music);
                            musicBuzModelLIZ.setLogPb(logPb);
                            musicBuzModelLIZ.setLogPbStr(json);
                            arrayList.add(musicBuzModelLIZ);
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    public static MusicBuzModel LJ(MusicModel musicModel, String str, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(musicModel, "musicModel");
        C2259771DQe c2259771DQe = MusicBuzModel.Companion;
        Music music = musicModel.getMusic();
        Intrinsics.checkNotNullExpressionValue(music, "getMusic(...)");
        c2259771DQe.getClass();
        MusicBuzModel musicBuzModelLIZ = C2259771DQe.LIZ(music);
        musicBuzModelLIZ.setAddType(str);
        musicBuzModelLIZ.setFromLynx(Intrinsics.areEqual(str, "lynx"));
        if (Intrinsics.areEqual(str, UGCMonitor.TYPE_VIDEO)) {
            musicBuzModelLIZ.setDocId(musicModel.getDocId());
            musicBuzModelLIZ.setListItemId(musicModel.getAwemeId());
        } else {
            musicBuzModelLIZ.setDocId(musicModel.getMusic().getMid());
            musicBuzModelLIZ.setListItemId(musicModel.getMusic().getMid());
        }
        String strOptString = null;
        if (jSONObject != null) {
            strOptString = jSONObject.optString("search_result_id");
        }
        if (strOptString != null && !Intrinsics.areEqual(jSONObject.optString("search_result_id"), "")) {
            musicBuzModelLIZ.setDocId(jSONObject.optString("search_result_id"));
        }
        if (jSONObject != null && jSONObject.optString("list_item_id") != null && !Intrinsics.areEqual(jSONObject.optString("list_item_id"), "")) {
            musicBuzModelLIZ.setListItemId(jSONObject.optString("list_item_id"));
        }
        if (jSONObject != null && jSONObject.optString("token_type") != null && !Intrinsics.areEqual(jSONObject.optString("token_type"), "")) {
            musicBuzModelLIZ.setTokenType(jSONObject.optString("token_type"));
        }
        if (jSONObject != null && jSONObject.optString("add_type") != null && !Intrinsics.areEqual(jSONObject.optString("add_type"), "")) {
            musicBuzModelLIZ.setAddType(jSONObject.optString("add_type"));
        }
        if (jSONObject != null && jSONObject.optString("search_keyword") != null && !Intrinsics.areEqual(jSONObject.optString("search_keyword"), "")) {
            String strOptString2 = jSONObject.optString("search_keyword");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            musicBuzModelLIZ.setSearchKeyWords(strOptString2);
        }
        if (jSONObject != null && jSONObject.optString("search_enter_from") != null && !Intrinsics.areEqual(jSONObject.optString("search_enter_from"), "")) {
            musicBuzModelLIZ.setSearchEnterFrom(jSONObject.optString("search_enter_from"));
        }
        return musicBuzModelLIZ;
    }
}
