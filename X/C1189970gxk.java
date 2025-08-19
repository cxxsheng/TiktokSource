package X;

import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.BusinessConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType;
import com.ss.android.ugc.aweme.search.mob.SearchMobEvent;
import com.ss.android.ugc.aweme.search.visualsearch.model.BBox;
import com.ss.android.ugc.aweme.search.visualsearch.model.DeconstructEntity;
import com.ss.android.ugc.aweme.search.visualsearch.model.VisualTextSearchEnterParams;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gxk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1189970gxk extends C900150ZCw {
    public C1189990gxm l;

    /* renamed from: m, reason: collision with root package name */
    public String f3030m;

    @Override // X.C900150ZCw, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        this.l = C881040YaZ.LIZ(moduleContext.LIZJ);
        C0Z4H<C898510Z6o> c0z4h = this.d;
        if (c0z4h != null) {
            c0z4h.LJLJJL(new C0Z4L() { // from class: X.0gwV
                @Override // X.C0Z4L
                public final void LLLLLZL(RequestType requestType, ResponseType responseType, Map<String, Object> params) {
                    String string;
                    Intrinsics.checkNotNullParameter(requestType, "requestType");
                    Intrinsics.checkNotNullParameter(responseType, "responseType");
                    Intrinsics.checkNotNullParameter(params, "params");
                    C1189970gxk c1189970gxk = this.a;
                    Object obj = params.get("search_source");
                    if (obj != null) {
                        string = obj.toString();
                    } else {
                        string = null;
                    }
                    c1189970gxk.f3030m = string;
                }
            });
        }
    }

    @Override // X.C900150ZCw
    public final void I0(C898510Z6o c898510Z6o, boolean z) {
        VisualTextSearchEnterParams visualTextSearchEnterParams;
        long jCurrentTimeMillis;
        Fragment fragment;
        String str;
        DeconstructEntity deconstructEntityYk1;
        boolean z2;
        String strAl1;
        String enterFromSecond;
        String strAl12;
        String str2;
        String str3;
        String strLIZLLL;
        BBox bbox;
        MutableLiveData<DeconstructEntity> mutableLiveData;
        BusinessConfig businessConfig;
        Map<String, String> nextPage;
        String str4;
        C1189990gxm c1189990gxm = this.l;
        if (c1189990gxm != null && (visualTextSearchEnterParams = c1189990gxm.a) != null) {
            long j = c1189990gxm.h;
            if (j > 0) {
                jCurrentTimeMillis = System.currentTimeMillis() - j;
            } else {
                jCurrentTimeMillis = -1;
            }
            C0ZHL c0zhlB0 = B0();
            String reasonExplain = null;
            if (c0zhlB0 != null) {
                fragment = c0zhlB0.LIZIZ;
            } else {
                fragment = null;
            }
            C880420YYz c880420YYzLIZ = C880410YYy.LIZ(fragment);
            String str5 = "";
            if (c880420YYzLIZ == null || (str = c880420YYzLIZ.a) == null) {
                str = "";
            }
            if (TextUtils.isEmpty(str)) {
                if (c898510Z6o != null && (businessConfig = c898510Z6o.c) != null && (nextPage = businessConfig.getNextPage()) != null && (str4 = nextPage.get("search_id")) != null) {
                    str5 = str4;
                }
                str = str5;
            }
            C1189990gxm c1189990gxm2 = this.l;
            if (c1189990gxm2 != null) {
                deconstructEntityYk1 = c1189990gxm2.Yk1();
            } else {
                deconstructEntityYk1 = null;
            }
            C1189990gxm c1189990gxm3 = this.l;
            if (c1189990gxm3 != null && (mutableLiveData = c1189990gxm3.f) != null && mutableLiveData.getValue() != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            C1190960gzL c1190960gzL = C1190960gzL.LIZ;
            C1189990gxm c1189990gxm4 = this.l;
            if (c1189990gxm4 != null) {
                strAl1 = c1189990gxm4.al1();
            } else {
                strAl1 = null;
            }
            C1190960gzL.LIZLLL(str, strAl1);
            SearchMobEvent searchMobEvent = new SearchMobEvent("search");
            searchMobEvent.LJJIJIIJI(visualTextSearchEnterParams.getMobParams().getEnterFrom());
            String searchFrom = this.f3030m;
            if (searchFrom == null) {
                searchFrom = visualTextSearchEnterParams.getMobParams().getSearchFrom();
            }
            searchMobEvent.LJJJLZIJ(searchFrom);
            if (z2) {
                enterFromSecond = "visual_video_deconstruct_search_result";
            } else {
                enterFromSecond = visualTextSearchEnterParams.getMobParams().getEnterFromSecond();
            }
            searchMobEvent.LJJJLL(enterFromSecond);
            searchMobEvent.LJJIJIL(visualTextSearchEnterParams.getMobParams().getGroupId());
            searchMobEvent.LJJLIIIJ(str);
            C1189990gxm c1189990gxm5 = this.l;
            if (c1189990gxm5 != null) {
                strAl12 = c1189990gxm5.al1();
            } else {
                strAl12 = null;
            }
            searchMobEvent.LJJZ(strAl12);
            searchMobEvent.LJLIIIL("general");
            searchMobEvent.LJJJLIIL(jCurrentTimeMillis);
            if (z) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            searchMobEvent.LJJI("is_success", str2);
            C1189990gxm c1189990gxm6 = this.l;
            if (c1189990gxm6 != null) {
                str3 = c1189990gxm6.i;
            } else {
                str3 = null;
            }
            searchMobEvent.LJJI("pre_search_id", str3);
            searchMobEvent.LJJI("raw_pic", str);
            if (deconstructEntityYk1 != null && (bbox = deconstructEntityYk1.getBbox()) != null) {
                strLIZLLL = C1195720h71.LIZLLL(C1195720h71.LIZIZ(bbox));
            } else {
                strLIZLLL = null;
            }
            searchMobEvent.LJJI("search_coord", strLIZLLL);
            if (deconstructEntityYk1 != null) {
                reasonExplain = deconstructEntityYk1.getReasonExplain();
            }
            searchMobEvent.LJJI("search_reason", reasonExplain);
            searchMobEvent.LJJI("search_session_id", C1IUN.LIZJ.getSearchSessionId());
            searchMobEvent.post();
            C1189990gxm c1189990gxm7 = this.l;
            if (c1189990gxm7 != null) {
                c1189990gxm7.i = str;
            }
        }
    }
}
