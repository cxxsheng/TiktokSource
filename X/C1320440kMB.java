package X;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.HotListStruct;
import com.ss.android.ugc.aweme.search.model.HotSpotParam;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;

/* renamed from: X.0kMB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1320440kMB {
    public static final /* synthetic */ int LJ = 0;
    public final HotListStruct LIZ;
    public final String LIZIZ;
    public final Aweme LIZJ;
    public final String LIZLLL;

    public final String LIZLLL() {
        HotListStruct hotListStruct = this.LIZ;
        if (hotListStruct == null) {
            return "";
        }
        if (hotListStruct.getType() == 0) {
            return "hot_search_video_guide";
        }
        if (this.LIZ.getType() == 9) {
            if (TextUtils.equals("homepage_fresh", this.LIZIZ)) {
                return "homepage_fresh_topic";
            }
            return this.LIZIZ;
        }
        return this.LIZIZ;
    }

    public final HotSpotParam LIZIZ() {
        try {
            if (StringUtilsKt.isNonNullOrEmpty(this.LIZLLL)) {
                Uri uri = Uri.parse(this.LIZLLL);
                if (StringUtilsKt.isNonNullOrEmpty(uri.getHost()) && !C1320510kMI.LIZ(uri.getHost(), uri.getPath())) {
                    return null;
                }
                if (this.LIZ == null) {
                    return LIZ();
                }
            }
            return LIZJ();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.int10.hot4", "bupar", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public final HotSpotParam LIZJ() throws NumberFormatException {
        boolean z;
        String aid;
        HotSpotParam hotSpotParamLIZ = LIZ();
        HotListStruct hotListStruct = this.LIZ;
        if (hotListStruct != null) {
            C773120UEh c773120UEh = C773120UEh.LIZ;
            String str = this.LIZIZ;
            c773120UEh.getClass();
            if (hotListStruct.useSimplePattern() && TextUtils.equals(str, "homepage_hot")) {
                z = true;
            } else {
                z = false;
            }
            String hotSpotWord = hotListStruct.getHotSpotWord();
            String str2 = "";
            if (hotSpotWord == null) {
                hotSpotWord = "";
            }
            hotSpotParamLIZ.setKeyword(hotSpotWord);
            String hotSpotWord2 = hotListStruct.getHotSpotWord();
            if (hotSpotWord2 == null) {
                hotSpotWord2 = "";
            }
            hotSpotParamLIZ.setRealSearchWord(hotSpotWord2);
            hotSpotParamLIZ.setSearchFrom(2);
            hotSpotParamLIZ.setEntryName("hot_list_bar");
            hotSpotParamLIZ.setEnterFrom(LIZLLL());
            hotSpotParamLIZ.setPreviousPage(this.LIZIZ);
            hotSpotParamLIZ.setWordType(hotListStruct.getType());
            hotSpotParamLIZ.setSentenceId(hotListStruct.getSentenceId().toString());
            hotSpotParamLIZ.setShouldOpenRankList(z);
            hotSpotParamLIZ.setExtraInHotList(hotListStruct.getExtra());
            Aweme aweme = this.LIZJ;
            String aid2 = null;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            hotSpotParamLIZ.setOutAwemeId(aid);
            if (hotListStruct.getType() == 0) {
                String hotSpotWord3 = hotListStruct.getHotSpotWord();
                if (hotSpotWord3 == null) {
                    hotSpotWord3 = "";
                }
                hotSpotParamLIZ.setKeyword(hotSpotWord3);
                String hotSpotWord4 = hotListStruct.getHotSpotWord();
                if (hotSpotWord4 != null) {
                    str2 = hotSpotWord4;
                }
                hotSpotParamLIZ.setRealSearchWord(str2);
                hotSpotParamLIZ.setSearchFrom(2);
                hotSpotParamLIZ.setEnterFrom("hot_search_video_guide");
                hotSpotParamLIZ.setPreviousPage(this.LIZIZ);
                hotSpotParamLIZ.setShouldOpenRankList(z);
                Aweme aweme2 = this.LIZJ;
                if (aweme2 != null) {
                    aid2 = aweme2.getAid();
                }
                hotSpotParamLIZ.setOutAwemeId(aid2);
            }
            if (hotListStruct.getType() == 2) {
                hotSpotParamLIZ.setKeyword(hotListStruct.getHotSpotWord());
                hotSpotParamLIZ.setEnterFrom(this.LIZIZ);
                hotSpotParamLIZ.setTrending(Boolean.TRUE);
                hotSpotParamLIZ.setPreviousPage(this.LIZIZ);
                hotSpotParamLIZ.setEnterMethod("hot_search_video_guide");
                hotSpotParamLIZ.setWordType(hotListStruct.getType());
            }
            if (hotListStruct.getType() == 9) {
                String strLIZLLL = LIZLLL();
                hotSpotParamLIZ.setKeyword(hotListStruct.getHotSpotWord());
                hotSpotParamLIZ.setEnterFrom(strLIZLLL);
                hotSpotParamLIZ.setTrending(Boolean.TRUE);
                hotSpotParamLIZ.setPreviousPage(strLIZLLL);
                hotSpotParamLIZ.setRefer("homepage_fresh_topic");
                hotSpotParamLIZ.setEnterMethod("hot_search_video_guide");
                hotSpotParamLIZ.setWordType(hotListStruct.getType());
            }
            if (hotListStruct.getType() == 12) {
                hotSpotParamLIZ.setKeyword(hotListStruct.getHotSpotWord());
                hotSpotParamLIZ.setEnterFrom(this.LIZIZ);
                hotSpotParamLIZ.setJumpToRankTop(false);
                hotSpotParamLIZ.setPreviousPage(this.LIZIZ);
                hotSpotParamLIZ.setEnterMethod("hot_search_video_guide");
                hotSpotParamLIZ.setFromNewNearbyTag(true);
                hotSpotParamLIZ.setPosition(hotListStruct.getRank());
                hotSpotParamLIZ.setWordType(hotListStruct.getType());
            }
        }
        return hotSpotParamLIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0214  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.search.model.HotSpotParam LIZ() throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 1045
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1320440kMB.LIZ():com.ss.android.ugc.aweme.search.model.HotSpotParam");
    }

    public C1320440kMB(HotListStruct hotListStruct, String str, Aweme aweme, String str2) {
        this.LIZ = hotListStruct;
        this.LIZIZ = str;
        this.LIZJ = aweme;
        this.LIZLLL = str2;
    }
}
