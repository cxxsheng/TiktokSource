package X;

import android.text.TextUtils;
import com.bytedance.locallife.model.poi.resp.PoiStruct;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.NearbyBubbleStruct;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.167a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C207643167a {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public String LJII;
    public String LJIIIIZZ;
    public PoiStruct LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;
    public String LJIIL;
    public String LJIILIIL;
    public String LJIILJJIL;
    public String LJIILL;
    public String LJIILLIIL;
    public boolean LJIIZILJ;
    public String LJIJ;
    public String LJIJI;
    public double LJIJJ;
    public boolean LJIJJLI;
    public boolean LJIL;
    public boolean LJJ;
    public String LJJI;
    public String LJJIFFI;
    public String LJJII;
    public int LJJIII;
    public long LJJIIJ;
    public boolean LJJIIZ;
    public String LJJIIZI;
    public Aweme LJJIJ;
    public String LJJIJIIJI;
    public String LJJIJIIJIL;
    public String LJJIJIL;
    public String LJJIJL;
    public String LJJIJLIJ;
    public String LJJIL;
    public String LJJIZ;
    public String LJJJ;
    public String LJJJI;
    public String LJJJIL;
    public String LJJJJ;
    public String LJJJJI;
    public String LJJJJIZL;
    public String LJJJJJ;
    public String LJJJJJL;
    public String LJJJJL;
    public String LJJJJLI;
    public String LJJJJLL;
    public String LJJJJZ;
    public String LJJJJZI;
    public String LJJJLIIL;
    public String LJJJLL;
    public String LJJJLZIJ;
    public String LJJJZ;
    public boolean LJJL;
    public String LJJLI;
    public String LJJLIIIIJ;
    public String LJJLIIIJ;
    public String LJJLIIIJILLIZJL;
    public String LJJLIIIJJI;
    public Boolean LJJLIIIJJIZ;
    public int LJJLIIIJL;
    public HashMap<String, String> LJJLIIIJLJLI;
    public HashMap<String, String> LJJLIIIJLLLLLLLZ;
    public String LJJLIIJ;
    public String LJJLIL;
    public HashMap<String, String> LJJLJ;
    public String LJJLJLI;
    public String LJJLL;
    public String LJJZ;
    public int LJJZZI;
    public String LJLIIL;
    public String LJLILLLLZI;
    public long LJLJL;
    public String LJLJLJ;
    public boolean LJLJLLL;
    public String LJLL;
    public String LJLLI;
    public String LJLLILLLL;
    public int LJLLJ;
    public String LJLLL;
    public String LJLLLL;
    public int LJLLLLLL;
    public int LJLZ;
    public int LJZ;
    public long LJZI;
    public HashMap<String, String> LJZL;
    public boolean LL;
    public Map<String, String> LLF;
    public Map<String, String> LLFF;
    public boolean LLFFF;
    public String LLFII;
    public String LLFZ;
    public String LLI;
    public String LLIFFJFJJ;
    public String LLII;
    public String LLIIII;
    public String LLIIIILZ;
    public String LLIIIJ;
    public String LLIIIL;
    public String LLIIIZ;
    public String LLIIJI;
    public String LLIIJLIL;
    public String LLIIL;
    public String LLIILII;
    public String LLIILZL;
    public String LLIIZ;
    public String LLIL;
    public int LLILII;
    public int LLILIL;
    public String LLILL;
    public String LLILLIZIL;
    public String LLILLJJLI;
    public String LLILLL;
    public boolean LLILZIL;
    public String LLILZLL;
    public String LLIZ;
    public String LLIZLLLIL;
    public Map<String, String> LLJ;
    public boolean LLJI;
    public String LLJIJIL;
    public String LJJIIJZLJL = "click_label";
    public String LJJZZIII = "";
    public String LJL = "";
    public String LJLI = "";
    public String LJLIIIL = "";
    public String LJLIL = "";
    public int LJLJI = -1;
    public String LJLJJI = "";
    public String LJLJJL = "";
    public String LJLJJLL = "";
    public int LLD = -1;
    public int LLILZ = -1;

    /* JADX WARN: Removed duplicated region for block: B:112:0x0494  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x04cb  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0132  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.poi.model.PoiBundle LJI() {
        /*
            Method dump skipped, instructions count: 1231
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C207643167a.LJI():com.ss.android.ugc.aweme.poi.model.PoiBundle");
    }

    public final void LIZIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.LJIJI = str;
    }

    public final void LJFF(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.LIZLLL = str;
    }

    public final void LIZJ(NearbyBubbleStruct nearbyBubbleStruct) {
        if (nearbyBubbleStruct != null && !TextUtils.isEmpty(nearbyBubbleStruct.nearbyTabBubbleText)) {
            this.LLD = nearbyBubbleStruct.getTypeSafety();
        } else {
            this.LLD = -1;
        }
    }

    public final void LIZLLL(String[] strArr) {
        if (strArr != null && strArr.length == 2) {
            this.LJJJLZIJ = strArr[0];
            this.LJJJZ = strArr[1];
        }
    }

    public final void LJII(SimplePoiInfoStruct simplePoiInfoStruct) {
        if (simplePoiInfoStruct != null) {
            this.LJJJLIIL = simplePoiInfoStruct.getPoiBackendType();
            if (!TextUtils.isEmpty(simplePoiInfoStruct.getCityCode())) {
                this.LJJJLL = simplePoiInfoStruct.getCityCode();
            }
        }
    }

    public final void LIZ(Aweme aweme) {
        String aid;
        int awemeType;
        long diggCount;
        this.LJJIJ = aweme;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = "";
        }
        this.LJJIFFI = aid;
        if (aweme != null) {
            awemeType = aweme.getAwemeType();
        } else {
            awemeType = 0;
        }
        this.LJJIII = awemeType;
        if (aweme != null && aweme.getStatistics() != null) {
            diggCount = aweme.getStatistics().getDiggCount();
        } else {
            diggCount = 0;
        }
        this.LJJIIJ = diggCount;
    }

    public final void LJ(com.ss.android.ugc.aweme.poi.model.PoiStruct poiStruct) {
        if (poiStruct != null) {
            this.LJIIIZ = (PoiStruct) GsonUtil.fromJson(GsonUtil.toJson(poiStruct), PoiStruct.class);
            this.LJIIJ = poiStruct.poiName;
            this.LJII = poiStruct.poiId;
            this.LJJJLIIL = poiStruct.getBackendTypeCode();
            if (poiStruct.getAddress() != null) {
                this.LJJJLL = poiStruct.getAddress().cityCode;
            }
        }
    }
}
