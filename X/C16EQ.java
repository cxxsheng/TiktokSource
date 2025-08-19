package X;

import Y.AObjectS135S0000000_44;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import bytedance.util.BdFileUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.app.SharePrefCacheItem;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.enterprise.service.EnterpriseServiceImpl;
import com.ss.android.ugc.aweme.feed.Feed0VVManagerUtils;
import com.ss.android.ugc.aweme.feed.PAGE;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.param.PoiFeedParam;
import com.ss.android.ugc.aweme.feed.utils.CoCreatorUtils;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.16EQ, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16EQ implements InterfaceC1754250vds {
    public static final C16EQ LIZ = new C16EQ();
    public static final String LIZIZ = "anchor_id";
    public static final String LIZJ = "shoot_way";
    public static final String LIZLLL = "shoot";
    public static final String LJ = "author_id";
    public static final String LJFF = "url";
    public static final String LJI = "mp_show";
    public static final String LJII = "_param_for_special";
    public static final String LJIIIIZZ = "mp_id";
    public static final String LJIIIZ = "mp_click";
    public static final String LJIIJ = "to_status";
    public static final String LJIIJJI = "chat_type";
    public static final String LJIIL = "origin_count";
    public static final String LJIILIIL;
    public static final String LJIILJJIL;

    @Override // X.InterfaceC1754250vds
    public final void LJII() {
    }

    @Override // X.InterfaceC1754250vds
    public final String LIZIZ() {
        return LJIILIIL;
    }

    @Override // X.InterfaceC1754250vds
    public final String LIZLLL() {
        return LJIILJJIL;
    }

    @Override // X.InterfaceC1754250vds
    public final String LJ() {
        return LJIIIZ;
    }

    @Override // X.InterfaceC1754250vds
    public final String LJIIIZ() {
        return LJIIJJI;
    }

    @Override // X.InterfaceC1754250vds
    public final String LJIILJJIL() {
        return LIZJ;
    }

    @Override // X.InterfaceC1754250vds
    public final String LJIILL() {
        return LJIIIIZZ;
    }

    @Override // X.InterfaceC1754250vds
    public final String LJIILLIIL() {
        return LJFF;
    }

    @Override // X.InterfaceC1754250vds
    public final String LJJ() {
        return LIZLLL;
    }

    @Override // X.InterfaceC1754250vds
    public final String LJJI() {
        return LJIIJ;
    }

    @Override // X.InterfaceC1754250vds
    public final String LJJIJIIJI() {
        return LJII;
    }

    @Override // X.InterfaceC1754250vds
    public final String LJJIJIL() {
        return LIZIZ;
    }

    @Override // X.InterfaceC1754250vds
    public final String LJJJI() {
        return LJI;
    }

    @Override // X.InterfaceC1754250vds
    public final String LJJJJJ() {
        return LJIIL;
    }

    @Override // X.InterfaceC1754250vds
    public final String LJJJJLI() {
        return LJ;
    }

    @Override // X.InterfaceC1754250vds
    public final boolean LJFF() {
        boolean z = C568870MCs.LIZ;
        return C568870MCs.LIZ;
    }

    @Override // X.InterfaceC1754250vds
    public final boolean LJIJJ() {
        return C01G4.LIZ(7);
    }

    @Override // X.InterfaceC1754250vds
    public final boolean LJJII() {
        return C235400on.LIZ();
    }

    @Override // X.InterfaceC1754250vds
    public final void LJJIIZ() {
        C664002bj.LIZLLL("upload_log");
    }

    @Override // X.InterfaceC1754250vds
    public final void LJJIIZI() {
        C142S.LIZLLL = System.currentTimeMillis();
    }

    @Override // X.InterfaceC1754250vds
    public final void LJJIJ() {
        C1113460eyL.LIZ = null;
        C1113460eyL.LIZIZ = null;
    }

    @Override // X.InterfaceC1754250vds
    public final boolean LJJIJL() {
        return ABIMExperienceOptPart1.LJIILJJIL();
    }

    @Override // X.InterfaceC1754250vds
    public final String getCurrentCityCode() {
        return C1006140cBF.LIZJ();
    }

    @Override // X.InterfaceC1754250vds
    public final boolean LJIJI() {
        Boolean boolIsFirstInstallAndFirstLaunch = Feed0VVManagerUtils.isFirstInstallAndFirstLaunch();
        Intrinsics.checkNotNullExpressionValue(boolIsFirstInstallAndFirstLaunch, "isFirstInstallAndFirstLaunch(...)");
        return boolIsFirstInstallAndFirstLaunch.booleanValue();
    }

    @Override // X.InterfaceC1754250vds
    public final void LJIL() {
        Feed0VVManagerUtils.LIZLLL(PAGE.valueOf("NOTICE"));
    }

    @Override // X.InterfaceC1754250vds
    public final boolean LJJJJJL() {
        int i = C14HE.LJIIL;
        return C920003bv.LIZ.LJJ();
    }

    @Override // X.InterfaceC1754250vds
    public final boolean LJI() {
        Integer cache = SharePrefCache.inst().getCanIm().getCache();
        if (cache != null && cache.intValue() == 1) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1754250vds
    public final Set<String> LJIIJ() {
        Set<String> cache = C818910Vxe.LIZ.LJIILJJIL().getCache();
        Intrinsics.checkNotNullExpressionValue(cache, "getCache(...)");
        return cache;
    }

    @Override // X.InterfaceC1754250vds
    public final boolean LJIIJJI() {
        return ((Boolean) AwemePaasTargetUtilsKt.call(new AObjectS135S0000000_44(6))).booleanValue();
    }

    @Override // X.InterfaceC1754250vds
    public final Set<String> LJJIIJ() {
        Set<String> cache = C818910Vxe.LIZ.LJIILIIL().getCache();
        Intrinsics.checkNotNullExpressionValue(cache, "getCache(...)");
        return cache;
    }

    static {
        String API_URL_PREFIX_SI = Api.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(API_URL_PREFIX_SI, "API_URL_PREFIX_SI");
        LJIILIIL = API_URL_PREFIX_SI;
        LJIILJJIL = "aweme://im/emoji/store_detail";
    }

    @Override // X.InterfaceC1754250vds
    public final String LIZJ(String str) {
        return C022H.LIZIZ(str, Constants.APP_ID);
    }

    @Override // X.InterfaceC1754250vds
    public final String LJIIZILJ(String str) {
        return C16EO.LJIJ(str);
    }

    @Override // X.InterfaceC1754250vds
    public final boolean LJJJJ(int i) {
        return C01G3.LIZ(i);
    }

    @Override // X.InterfaceC1754250vds
    public final Throwable LJJJJI(Throwable th) {
        return C819590Vyk.LIZIZ(th);
    }

    @Override // X.InterfaceC1754250vds
    public final Map<String, String> LJJJJIZL(Aweme aweme) {
        return CoCreatorUtils.LIZ(aweme);
    }

    @Override // X.InterfaceC1754250vds
    public final HashMap<String, String> LJIIIIZZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C0YWG.LIZIZ(context).buildParams();
    }

    @Override // X.InterfaceC1754250vds
    public final boolean LJIIL(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        C2249061Cth.LIZLLL();
        return C2249061Cth.LJFF.LJIIJJI(null, url);
    }

    @Override // X.InterfaceC1754250vds
    public final C0MIK LJJIJIIJIL(String str) {
        return new C0MIK(new C1B0H(str));
    }

    @Override // X.InterfaceC1754250vds
    public final boolean isEnterpriseVerified(User user) {
        return EnterpriseServiceImpl.LJJJJLL().isEnterpriseVerified(user);
    }

    @Override // X.InterfaceC1754250vds
    public final void onFinish(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C1272600j71.LIZ(activity);
    }

    @Override // X.InterfaceC1754250vds
    public final int LJIJJLI(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int i = C14HE.LJIIL;
        C920003bv.LIZ.getClass();
        return C14HE.LJIIJ(context);
    }

    @Override // X.InterfaceC1754250vds
    public final int LJJJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int i = C14HE.LJIIL;
        C920003bv.LIZ.getClass();
        return C14HE.LJFF(context);
    }

    @Override // X.InterfaceC1754250vds
    public final void LJJJIL(InterfaceC2238708j8<C21629419e5> interfaceC2238708j8) {
        BaseListFragmentPanel baseListFragmentPanel;
        if ((interfaceC2238708j8 instanceof BaseListFragmentPanel) && (baseListFragmentPanel = (BaseListFragmentPanel) interfaceC2238708j8) != null) {
            baseListFragmentPanel.getFeedContext();
            C1093670eSQ dialogControllerP = baseListFragmentPanel.getDialogControllerP();
            if (dialogControllerP != null) {
                dialogControllerP.k = null;
                return;
            }
        }
        IMLog2.LJIIJ(IMModuleTag.SHARE_PANEL, "clear share panle failed", null);
    }

    @Override // X.InterfaceC1754250vds
    public final C16ER LJJJJLL(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return new C16ER(new SharePrefCacheItem(key, ""));
    }

    @Override // X.InterfaceC1754250vds
    public final void LJIILIIL(JSONObject jsonObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Activity activityLJ = C1740710vI2.LJ();
        if (activityLJ != null) {
            C1994307ko.b.getClass();
            PoiFeedParam poiFeedParam = C562730LvQ.LIZ(activityLJ).getPoiFeedParam();
            Intrinsics.checkNotNullExpressionValue(poiFeedParam, "getPoiFeedParam(...)");
            jsonObject.put("page_poi_backend_type", poiFeedParam.getPagePoiBackendType());
            jsonObject.put("page_poi_device_samecity", poiFeedParam.getPagePoiDeviceSameCity());
            jsonObject.put("page_poi_id", poiFeedParam.getPagePoiId());
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            platformAbility.getPoi().LJIIIZ();
            jsonObject.put("poi_enter_id", poiFeedParam.getSessionId());
            platformAbility.getPoi().LIZLLL();
            jsonObject.put("poi_enter_method", poiFeedParam.getPoiEnterMethod());
            platformAbility.getPoi().LJII();
            jsonObject.put("poi_enter_page", poiFeedParam.getPoiEnterPage());
        }
    }

    @Override // X.InterfaceC1754250vds
    public final void LJJJJL(JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Activity activityLJ = C1740710vI2.LJ();
        if (activityLJ != null) {
            C1994307ko.b.getClass();
            FeedParam feedParamLIZ = C562730LvQ.LIZ(activityLJ);
            HashMap<String, String> map = feedParamLIZ.logExtra;
            if (map != null && !map.isEmpty()) {
                C280180Arl.LIZ(PlatformAbility.LIZIZ.getFollowRelation().LIZ(feedParamLIZ.logExtra), jsonObject);
                C280180Arl.LIZJ("sort_method", feedParamLIZ.logExtra.get("sort_method"), jsonObject);
            }
            C280180Arl.LIZ(C0YWG.LIZIZ(activityLJ).buildParams(), jsonObject);
        }
    }

    @Override // X.InterfaceC1754250vds
    public final void LIZ(Context context, Throwable th) {
        C819590Vyk.LJ(context, th);
    }

    @Override // X.InterfaceC1754250vds
    public final String LJJIJLIJ(Context context, Uri uri) {
        return BdFileUtils.convertUriToPath(context, uri);
    }

    @Override // X.InterfaceC1754250vds
    public final void LJJIZ(String str, String str2) {
        C1271880j5r.LIZIZ().LJI(str, str2);
    }

    @Override // X.InterfaceC1754250vds
    public final String LJJIFFI(Context context, long j) {
        Intrinsics.checkNotNullParameter(context, "context");
        String strLIZIZ = C207520162h.LIZIZ(context, j);
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "formatCreateTimeDesc(...)");
        return strLIZIZ;
    }

    @Override // X.InterfaceC1754250vds
    public final boolean LJJIL(Activity activity, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        C2249061Cth.LIZLLL();
        return C2249061Cth.LJFF.LJI(activity, url);
    }

    @Override // X.InterfaceC1754250vds
    public final void LJIJ(Aweme aweme, AbstractC20793016Ib abstractC20793016Ib) {
        if (C559640LqR.LIZIZ(aweme)) {
            abstractC20793016Ib.LIZLLL("is_chat_feed", ProfileManager.VERSION);
        } else {
            abstractC20793016Ib.LIZLLL("is_chat_feed", "0");
        }
    }

    @Override // X.InterfaceC1754250vds
    public final void LJJIIJZLJL(Context context, Throwable th, int i) {
        C819590Vyk.LJFF(context, th, i);
    }

    @Override // X.InterfaceC1754250vds
    public final String LJJIII(String content, Object obj, String displayContent) {
        Map map;
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(displayContent, "displayContent");
        if (!(obj instanceof Map) || (map = (Map) obj) == null) {
            return null;
        }
        return C574680MZb.LIZIZ(content, displayContent, null, map);
    }
}
