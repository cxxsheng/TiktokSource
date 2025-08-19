package X;

import androidx.fragment.app.FragmentActivity;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.NewRequestType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.SearchRequestTrigger;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.op.standard.SearchServiceToken;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gUg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class C1171950gUg {
    public final SearchRequestTrigger LIZ;
    public String LIZIZ;
    public String LIZJ;
    public Boolean LIZLLL;
    public String LJ;
    public String LJFF;
    public Boolean LJI;
    public NewRequestType LJII;
    public String LJIIIIZZ;
    public ResponseType LJIIIZ;
    public HashMap<String, Object> LJIIJ;
    public Integer LJIIJJI;
    public Integer LJIIL;
    public String LJIILIIL;
    public SearchServiceToken LJIILJJIL;
    public Integer LJIILL;
    public String LJIILLIIL;
    public FragmentActivity LJIIZILJ;
    public SearchResultParam LJIJ;
    public SearchEnterParam LJIJI;
    public String LJIJJ;
    public Integer LJIJJLI;
    public String LJIL;
    public Boolean LJJ;
    public Map<String, String> LJJI;
    public Map<String, String> LJJIFFI;
    public Map<String, String> LJJII;
    public Map<String, String> LJJIII;
    public GlobalDoodleConfig LJJIIJ;
    public JsonObject LJJIIJZLJL;
    public List<String> LJJIIZ;
    public Boolean LJJIIZI;
    public Boolean LJJIJ;
    public UrlModel LJJIJIIJI;
    public Long LJJIJIIJIL;
    public String LJJIJIL;
    public String LJJIJL;
    public String LJJIJLIJ;
    public boolean LJJIL;
    public String LJJIZ;
    public String LJJJ;
    public String LJJJI;
    public String LJJJIL;
    public String LJJJJ;
    public boolean LJJJJI;
    public Integer LJJJJIZL;
    public String LJJJJJ;
    public Map<String, String> LJJJJJL;
    public Integer LJJJJL;

    public C1171950gUg(SearchRequestTrigger _requestTrigger) {
        Intrinsics.checkNotNullParameter(_requestTrigger, "_requestTrigger");
        this.LIZ = _requestTrigger;
        this.LJJIZ = "0";
        this.LJJJJL = 0;
    }

    public final void LIZ(C1171950gUg another) {
        Intrinsics.checkNotNullParameter(another, "another");
        String str = another.LIZIZ;
        if (str != null) {
            this.LIZIZ = str;
        }
        String str2 = another.LIZJ;
        if (str2 != null) {
            this.LIZJ = str2;
        }
        Boolean bool = another.LIZLLL;
        if (bool != null) {
            this.LIZLLL = Boolean.valueOf(bool.booleanValue());
        }
        Integer num = another.LJIILL;
        if (num != null) {
            this.LJIILL = Integer.valueOf(num.intValue());
        }
        NewRequestType newRequestType = another.LJII;
        if (newRequestType != null) {
            this.LJII = newRequestType;
        }
        String str3 = another.LJIIIIZZ;
        if (str3 != null) {
            this.LJIIIIZZ = str3;
        }
        ResponseType responseType = another.LJIIIZ;
        if (responseType != null) {
            this.LJIIIZ = responseType;
        }
        HashMap<String, Object> map = another.LJIIJ;
        if (map != null) {
            this.LJIIJ = map;
        }
        Integer num2 = another.LJIIJJI;
        if (num2 != null) {
            this.LJIIJJI = Integer.valueOf(num2.intValue());
        }
        Integer num3 = another.LJIIL;
        if (num3 != null) {
            this.LJIIL = Integer.valueOf(num3.intValue());
        }
        SearchServiceToken searchServiceToken = another.LJIILJJIL;
        if (searchServiceToken != null) {
            this.LJIILJJIL = searchServiceToken;
        }
        String str4 = another.LJIILLIIL;
        if (str4 != null) {
            this.LJIILLIIL = str4;
        }
        FragmentActivity fragmentActivity = another.LJIIZILJ;
        if (fragmentActivity != null) {
            this.LJIIZILJ = fragmentActivity;
        }
        SearchResultParam searchResultParam = another.LJIJ;
        if (searchResultParam != null) {
            this.LJIJ = searchResultParam;
        }
        SearchEnterParam searchEnterParam = another.LJIJI;
        if (searchEnterParam != null) {
            this.LJIJI = searchEnterParam;
        }
        String str5 = another.LJIJJ;
        if (str5 != null) {
            this.LJIJJ = str5;
        }
        Integer num4 = another.LJIJJLI;
        if (num4 != null) {
            this.LJIJJLI = Integer.valueOf(num4.intValue());
        }
        String str6 = another.LJ;
        if (str6 != null) {
            this.LJ = str6;
        }
        String str7 = another.LJJJJJ;
        if (str7 != null) {
            this.LJJJJJ = str7;
        }
        String str8 = another.LJFF;
        if (str8 != null) {
            this.LJFF = str8;
        }
        String str9 = another.LJIL;
        if (str9 != null) {
            this.LJIL = str9;
        }
        Boolean bool2 = another.LJJ;
        if (bool2 != null) {
            this.LJJ = Boolean.valueOf(bool2.booleanValue());
        }
        Map<String, String> map2 = another.LJJI;
        if (map2 != null) {
            this.LJJI = map2;
        }
        Map<String, String> map3 = another.LJJIFFI;
        if (map3 != null) {
            this.LJJIFFI = map3;
        }
        Boolean bool3 = another.LJI;
        if (bool3 != null) {
            this.LJI = Boolean.valueOf(bool3.booleanValue());
        }
        Map<String, String> map4 = another.LJJII;
        if (map4 != null) {
            this.LJJII = map4;
        }
        Map<String, String> map5 = another.LJJIII;
        if (map5 != null) {
            this.LJJIII = map5;
        }
        GlobalDoodleConfig globalDoodleConfig = another.LJJIIJ;
        if (globalDoodleConfig != null) {
            this.LJJIIJ = globalDoodleConfig;
        }
        JsonObject jsonObject = another.LJJIIJZLJL;
        if (jsonObject != null) {
            this.LJJIIJZLJL = jsonObject;
        }
        List<String> list = another.LJJIIZ;
        if (list != null) {
            this.LJJIIZ = list;
        }
        String str10 = another.LJIILIIL;
        if (str10 != null) {
            this.LJIILIIL = str10;
        }
        UrlModel urlModel = another.LJJIJIIJI;
        if (urlModel != null) {
            this.LJJIJIIJI = urlModel;
        }
        Long l = another.LJJIJIIJIL;
        if (l != null) {
            this.LJJIJIIJIL = Long.valueOf(l.longValue());
        }
        Boolean bool4 = another.LJJIIZI;
        if (bool4 != null) {
            this.LJJIIZI = Boolean.valueOf(bool4.booleanValue());
        }
        Boolean bool5 = another.LJJIJ;
        if (bool5 != null) {
            this.LJJIJ = Boolean.valueOf(bool5.booleanValue());
        }
        String str11 = another.LJJIJIL;
        if (str11 != null) {
            this.LJJIJIL = str11;
        }
        String str12 = another.LJJIJL;
        if (str12 != null) {
            this.LJJIJL = str12;
        }
        String str13 = another.LJJIJLIJ;
        if (str13 != null) {
            this.LJJIJLIJ = str13;
        }
        String str14 = another.LJJJIL;
        if (str14 != null) {
            this.LJJJIL = str14;
        }
        this.LJJIL = another.LJJIL;
        this.LJJIZ = another.LJJIZ;
        String str15 = another.LJJJ;
        if (str15 != null) {
            this.LJJJ = str15;
        }
        String str16 = another.LJJJI;
        if (str16 != null) {
            this.LJJJI = str16;
        }
        String str17 = another.LJJJJ;
        if (str17 != null) {
            this.LJJJJ = str17;
        }
        this.LJJJJI = another.LJJJJI;
        Integer num5 = another.LJJJJIZL;
        if (num5 != null) {
            this.LJJJJIZL = Integer.valueOf(num5.intValue());
        }
        Map<String, String> map6 = another.LJJJJJL;
        if (map6 != null) {
            this.LJJJJJL = map6;
        }
        Integer num6 = another.LJJJJL;
        if (num6 != null) {
            this.LJJJJL = Integer.valueOf(num6.intValue());
        }
    }
}
