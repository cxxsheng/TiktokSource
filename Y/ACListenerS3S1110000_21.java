package Y;

import X.C0XNL;
import X.C0YR2;
import X.C0YRM;
import X.C8398039t;
import X.C860320XiF;
import X.C861710XkU;
import X.C862750XmA;
import X.C863830Xnu;
import X.InterfaceC1992507kW;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.MpClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchResultClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchResultShowMobEvent;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;

/* loaded from: classes15.dex */
public class ACListenerS3S1110000_21 implements View.OnClickListener {
    public final int $t;
    public Object l1;
    public String s0;
    public boolean z2;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS3S1110000_21 aCListenerS3S1110000_21, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS3S1110000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S1110000_21.class.getName());
            LIZ$0(aCListenerS3S1110000_21, view);
        }
    }

    public static final void onClick$1(ACListenerS3S1110000_21 aCListenerS3S1110000_21, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS3S1110000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S1110000_21.class.getName());
            LIZ$1(aCListenerS3S1110000_21, view);
        }
    }

    public static void LIZ$0(ACListenerS3S1110000_21 aCListenerS3S1110000_21, View view) {
        ItemMobParam itemMobParamLIZJ;
        String aid;
        Integer numValueOf;
        String str;
        String str2;
        String aid2;
        ItemMobParam itemMobParam;
        int i;
        Integer numValueOf2;
        String authorUid;
        String aid3;
        Integer numValueOf3;
        String authorUid2;
        String aid4;
        C863830Xnu c863830Xnu = (C863830Xnu) aCListenerS3S1110000_21.l1;
        String str3 = aCListenerS3S1110000_21.s0;
        boolean z = aCListenerS3S1110000_21.z2;
        SearchCardParams searchCardParams = c863830Xnu.h;
        String simpleName = null;
        if (searchCardParams != null) {
            itemMobParamLIZJ = searchCardParams.LIZJ();
        } else {
            itemMobParamLIZJ = null;
        }
        C0YRM.LJ(c863830Xnu.getQContext().context(), str3, z);
        MpClickMobEvent mpClickMobEvent = new MpClickMobEvent();
        mpClickMobEvent.LJJI("mp_id", "tt2bdc5d61b4f69b9e");
        Aweme aweme = c863830Xnu.getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        mpClickMobEvent.LJJIJIL(aid);
        mpClickMobEvent.LJJI(Scene.SCENE_SERVICE, MicroConstants.Scene.IXIGUA_FULL_SCREEN_PLAYER);
        mpClickMobEvent.LJJIJIIJI("general_search");
        SearchCardParams searchCardParams2 = c863830Xnu.h;
        if (searchCardParams2 != null) {
            numValueOf = Integer.valueOf(searchCardParams2.p);
        } else {
            numValueOf = null;
        }
        mpClickMobEvent.LJJLIIJ(numValueOf);
        if (itemMobParamLIZJ != null) {
            str = itemMobParamLIZJ.LJIIL;
        } else {
            str = null;
        }
        mpClickMobEvent.LJJLL(str);
        if (itemMobParamLIZJ != null) {
            str2 = itemMobParamLIZJ.LJFF;
        } else {
            str2 = null;
        }
        mpClickMobEvent.LJJZ(str2);
        Aweme aweme2 = c863830Xnu.getAweme();
        if (aweme2 != null) {
            aid2 = aweme2.getAid();
        } else {
            aid2 = null;
        }
        mpClickMobEvent.LJLI(aid2);
        mpClickMobEvent.LJJI("position", "head");
        mpClickMobEvent.post();
        SearchCardParams searchCardParams3 = c863830Xnu.h;
        if (searchCardParams3 == null || (itemMobParam = searchCardParams3.LIZJ()) == null) {
            ItemMobParam.LJLIL.getClass();
            itemMobParam = new ItemMobParam();
        }
        int iLIZ = C860320XiF.LIZ(c863830Xnu.getAweme());
        int i2 = 1;
        if ((iLIZ & 1) != 0) {
            i = 1;
        } else {
            i = 0;
        }
        if ((iLIZ & 16) == 0) {
            i2 = 0;
        }
        if ((iLIZ & 256) != 0) {
            i2 = 2;
        }
        if (TextUtils.equals("search_result_click", "search_result_click")) {
            SearchResultClickMobEvent searchResultClickMobEventLIZIZ = C862750XmA.LIZIZ(itemMobParam);
            searchResultClickMobEventLIZIZ.LJZ("xigua_mp");
            searchResultClickMobEventLIZIZ.LJLLI("0");
            SearchCardParams searchCardParams4 = c863830Xnu.h;
            if (searchCardParams4 != null) {
                numValueOf3 = Integer.valueOf(searchCardParams4.p);
            } else {
                numValueOf3 = null;
            }
            searchResultClickMobEventLIZIZ.LJJLIIJ(numValueOf3);
            Aweme aweme3 = c863830Xnu.getAweme();
            if (aweme3 != null) {
                authorUid2 = aweme3.getAuthorUid();
            } else {
                authorUid2 = null;
            }
            searchResultClickMobEventLIZIZ.LJJIFFI(authorUid2);
            Aweme aweme4 = c863830Xnu.getAweme();
            if (aweme4 != null) {
                aid4 = aweme4.getAid();
            } else {
                aid4 = null;
            }
            searchResultClickMobEventLIZIZ.LJJIJIL(aid4);
            searchResultClickMobEventLIZIZ.LJJI("button_type", "click_user");
            searchResultClickMobEventLIZIZ.appendExtraParams(C0YR2.LJ(c863830Xnu.getAweme(), "search_result_click", itemMobParam.LJII, itemMobParam));
            String strValueOf = String.valueOf(i2);
            searchResultClickMobEventLIZIZ.getClass();
            C8398039t c8398039t = InterfaceC1992507kW.LIZ;
            searchResultClickMobEventLIZIZ.LJ("is_red", strValueOf, c8398039t);
            searchResultClickMobEventLIZIZ.LJ("is_bold", String.valueOf(i), c8398039t);
            searchResultClickMobEventLIZIZ.post();
        } else if (TextUtils.equals("search_result_show", "search_result_click")) {
            SearchResultShowMobEvent searchResultShowMobEventLIZJ = C862750XmA.LIZJ(itemMobParam);
            searchResultShowMobEventLIZJ.LJZ("xigua_mp");
            searchResultShowMobEventLIZJ.LJLLI("0");
            SearchCardParams searchCardParams5 = c863830Xnu.h;
            if (searchCardParams5 != null) {
                numValueOf2 = Integer.valueOf(searchCardParams5.p);
            } else {
                numValueOf2 = null;
            }
            searchResultShowMobEventLIZJ.LJJLIIJ(numValueOf2);
            Aweme aweme5 = c863830Xnu.getAweme();
            if (aweme5 != null) {
                authorUid = aweme5.getAuthorUid();
            } else {
                authorUid = null;
            }
            searchResultShowMobEventLIZJ.LJJIFFI(authorUid);
            Aweme aweme6 = c863830Xnu.getAweme();
            if (aweme6 != null) {
                aid3 = aweme6.getAid();
            } else {
                aid3 = null;
            }
            searchResultShowMobEventLIZJ.LJJIJIL(aid3);
            searchResultShowMobEventLIZJ.appendExtraParams(C0YR2.LJ(c863830Xnu.getAweme(), "search_result_show", itemMobParam.LJII, itemMobParam));
            String strValueOf2 = String.valueOf(i2);
            searchResultShowMobEventLIZJ.getClass();
            C8398039t c8398039t2 = InterfaceC1992507kW.LIZ;
            searchResultShowMobEventLIZJ.LJ("is_red", strValueOf2, c8398039t2);
            searchResultShowMobEventLIZJ.LJ("is_bold", String.valueOf(i), c8398039t2);
            searchResultShowMobEventLIZJ.post();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS3S1110000_21.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.mod.he.HeaderAvatarPresenter$bindXiguaAvatar$1", "com_ss_android_ugc_aweme_base_module_header_HeaderAvatarPresenter$bindXiguaAvatar$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS3S1110000_21 aCListenerS3S1110000_21, View view) {
        ItemMobParam itemMobParamLIZJ;
        String aid;
        Integer numValueOf;
        String str;
        String str2;
        String aid2;
        ItemMobParam itemMobParam;
        int i;
        Integer numValueOf2;
        String authorUid;
        String aid3;
        Integer numValueOf3;
        String authorUid2;
        String aid4;
        C861710XkU c861710XkU = (C861710XkU) aCListenerS3S1110000_21.l1;
        String str3 = aCListenerS3S1110000_21.s0;
        boolean z = aCListenerS3S1110000_21.z2;
        SearchCardParams searchCardParams = c861710XkU.h;
        String simpleName = null;
        if (searchCardParams != null) {
            itemMobParamLIZJ = searchCardParams.LIZJ();
        } else {
            itemMobParamLIZJ = null;
        }
        C0YRM.LJ(c861710XkU.getQContext().context(), str3, z);
        MpClickMobEvent mpClickMobEvent = new MpClickMobEvent();
        mpClickMobEvent.LJJI("mp_id", "tt2bdc5d61b4f69b9e");
        Aweme aweme = c861710XkU.getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        mpClickMobEvent.LJJIJIL(aid);
        mpClickMobEvent.LJJI(Scene.SCENE_SERVICE, MicroConstants.Scene.IXIGUA_FULL_SCREEN_PLAYER);
        mpClickMobEvent.LJJIJIIJI("general_search");
        SearchCardParams searchCardParams2 = c861710XkU.h;
        if (searchCardParams2 != null) {
            numValueOf = Integer.valueOf(searchCardParams2.p);
        } else {
            numValueOf = null;
        }
        mpClickMobEvent.LJJLIIJ(numValueOf);
        if (itemMobParamLIZJ != null) {
            str = itemMobParamLIZJ.LJIIL;
        } else {
            str = null;
        }
        mpClickMobEvent.LJJLL(str);
        if (itemMobParamLIZJ != null) {
            str2 = itemMobParamLIZJ.LJFF;
        } else {
            str2 = null;
        }
        mpClickMobEvent.LJJZ(str2);
        Aweme aweme2 = c861710XkU.getAweme();
        if (aweme2 != null) {
            aid2 = aweme2.getAid();
        } else {
            aid2 = null;
        }
        mpClickMobEvent.LJLI(aid2);
        mpClickMobEvent.LJJI("position", "head");
        mpClickMobEvent.post();
        SearchCardParams searchCardParams3 = c861710XkU.h;
        if (searchCardParams3 == null || (itemMobParam = searchCardParams3.LIZJ()) == null) {
            ItemMobParam.LJLIL.getClass();
            itemMobParam = new ItemMobParam();
        }
        int iLIZ = C860320XiF.LIZ(c861710XkU.getAweme());
        int i2 = 1;
        if ((iLIZ & 1) != 0) {
            i = 1;
        } else {
            i = 0;
        }
        if ((iLIZ & 16) == 0) {
            i2 = 0;
        }
        if ((iLIZ & 256) != 0) {
            i2 = 2;
        }
        if (TextUtils.equals("search_result_click", "search_result_click")) {
            SearchResultClickMobEvent searchResultClickMobEventLIZIZ = C862750XmA.LIZIZ(itemMobParam);
            searchResultClickMobEventLIZIZ.LJZ("xigua_mp");
            searchResultClickMobEventLIZIZ.LJLLI("0");
            SearchCardParams searchCardParams4 = c861710XkU.h;
            if (searchCardParams4 != null) {
                numValueOf3 = Integer.valueOf(searchCardParams4.p);
            } else {
                numValueOf3 = null;
            }
            searchResultClickMobEventLIZIZ.LJJLIIJ(numValueOf3);
            Aweme aweme3 = c861710XkU.getAweme();
            if (aweme3 != null) {
                authorUid2 = aweme3.getAuthorUid();
            } else {
                authorUid2 = null;
            }
            searchResultClickMobEventLIZIZ.LJJIFFI(authorUid2);
            Aweme aweme4 = c861710XkU.getAweme();
            if (aweme4 != null) {
                aid4 = aweme4.getAid();
            } else {
                aid4 = null;
            }
            searchResultClickMobEventLIZIZ.LJJIJIL(aid4);
            searchResultClickMobEventLIZIZ.LJJI("button_type", "click_user");
            searchResultClickMobEventLIZIZ.appendExtraParams(C0YR2.LJ(c861710XkU.getAweme(), "search_result_click", itemMobParam.LJII, itemMobParam));
            String strValueOf = String.valueOf(i2);
            searchResultClickMobEventLIZIZ.getClass();
            C8398039t c8398039t = InterfaceC1992507kW.LIZ;
            searchResultClickMobEventLIZIZ.LJ("is_red", strValueOf, c8398039t);
            searchResultClickMobEventLIZIZ.LJ("is_bold", String.valueOf(i), c8398039t);
            searchResultClickMobEventLIZIZ.post();
        } else if (TextUtils.equals("search_result_show", "search_result_click")) {
            SearchResultShowMobEvent searchResultShowMobEventLIZJ = C862750XmA.LIZJ(itemMobParam);
            searchResultShowMobEventLIZJ.LJZ("xigua_mp");
            searchResultShowMobEventLIZJ.LJLLI("0");
            SearchCardParams searchCardParams5 = c861710XkU.h;
            if (searchCardParams5 != null) {
                numValueOf2 = Integer.valueOf(searchCardParams5.p);
            } else {
                numValueOf2 = null;
            }
            searchResultShowMobEventLIZJ.LJJLIIJ(numValueOf2);
            Aweme aweme5 = c861710XkU.getAweme();
            if (aweme5 != null) {
                authorUid = aweme5.getAuthorUid();
            } else {
                authorUid = null;
            }
            searchResultShowMobEventLIZJ.LJJIFFI(authorUid);
            Aweme aweme6 = c861710XkU.getAweme();
            if (aweme6 != null) {
                aid3 = aweme6.getAid();
            } else {
                aid3 = null;
            }
            searchResultShowMobEventLIZJ.LJJIJIL(aid3);
            searchResultShowMobEventLIZJ.appendExtraParams(C0YR2.LJ(c861710XkU.getAweme(), "search_result_show", itemMobParam.LJII, itemMobParam));
            String strValueOf2 = String.valueOf(i2);
            searchResultShowMobEventLIZJ.getClass();
            C8398039t c8398039t2 = InterfaceC1992507kW.LIZ;
            searchResultShowMobEventLIZJ.LJ("is_red", strValueOf2, c8398039t2);
            searchResultShowMobEventLIZJ.LJ("is_bold", String.valueOf(i), c8398039t2);
            searchResultShowMobEventLIZJ.post();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS3S1110000_21.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.mod.he.HeaderContentPresenter$bindXiguaUserName$1", "com_ss_android_ugc_aweme_base_module_header_HeaderContentPresenter$bindXiguaUserName$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS3S1110000_21(Object obj, String str, boolean z, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
        this.z2 = z;
    }
}
