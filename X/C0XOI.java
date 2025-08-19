package X;

import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.sdk.xbridge.cn.storage.utils.NativeProviderFactory;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0XOI, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XOI extends C852090XOa {
    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final boolean LJIJJ() {
        if (!TextUtils.isEmpty(SharePrefCache.inst().getMiniAppLabelTitle().getCache())) {
            return true;
        }
        return false;
    }

    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIJLIJ() {
        super.LJJIJLIJ();
        TrackerAttributionWrapper.LIZLLL("mp_sidebar_entrance_show", "com.ss.android.ugc.aweme.sidebar.component.ProfileOpenServiceComponent", "com.ss.android.ugc.aweme.sidebar.component.ProfileOpenServiceComponent", "onSideBarOpen", "()V", "0");
        if (SharePrefCache.inst().getShowMiniAppFreshGuideNotify().getCache().booleanValue()) {
            LJJJLZIJ(true);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("show_mp_yellowdot", new HashMap(), "com.ss.android.ugc.aweme.sidebar.component.ProfileOpenServiceComponent", "com.ss.android.ugc.aweme.sidebar.component.ProfileOpenServiceComponent", "onSideBarOpen", "()V", "0");
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "setting_page");
        eventMapBuilderNewBuilder.appendParam("click_type", "setting_page_inner");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("microapp_entrance_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.component.ProfileOpenServiceComponent", "com.ss.android.ugc.aweme.sidebar.component.ProfileOpenServiceComponent", "onSideBarOpen", "()V", "0");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0XOI(C849860XFl sContext) {
        super(sContext);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
    }

    @Override // X.C852090XOa
    public final String LJJJJLL(String schema) {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Uri.Builder builderBuildUpon = Uri.parse(schema).buildUpon();
        if (StringsKt__StringsKt.contains$default((CharSequence) schema, (CharSequence) "lynx_mp_landing_page_douyin", false, 2, (Object) null)) {
            Object objLIZ = NativeProviderFactory.LIZ(AppContextManager.INSTANCE.getApplicationContext()).LIZ("lynx_mp_landing_page", "landing_page_cache_data", "native", null);
            if (objLIZ == null || (jSONObject = FormatExtensionKtKt.toJSONObject(objLIZ)) == null) {
                jSONObject = new JSONObject();
            }
            if (jSONObject.length() > 0) {
                builderBuildUpon.appendQueryParameter("initial_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).appendQueryParameter("miniapp_user_cache_id", AccountProxyService.get().userService().getCurUserId());
            }
        }
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return super.LJJJJLL(string);
    }

    @Override // X.C852090XOa
    public final void LJJJLL(InterfaceC828980WXd<C0XF7> interfaceC828980WXd, C0XF7 c0xf7) {
        if (LJJJLIIL()) {
            SharePrefCache.inst().getShowMiniAppFreshGuideNotify().LIZLLL(Boolean.FALSE, false);
        }
        super.LJJJLL(interfaceC828980WXd, c0xf7);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "navigation_panel");
        eventMapBuilderNewBuilder.appendParam("scene_id", "1001");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_mp_entrance", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.component.ProfileOpenServiceComponent", "com.ss.android.ugc.aweme.sidebar.component.ProfileOpenServiceComponent", "onClick", "(Lcom/ss/android/ugc/aweme/sidebar/ui/ISideBarCellView;Lcom/ss/android/ugc/aweme/sidebar/tips/data/TipsCellData;)V", "0");
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder2.appendParam("author_id", AccountProxyService.userService().getCurUserId());
        eventMapBuilderNewBuilder2.appendParam("enter_from", "setting_page");
        eventMapBuilderNewBuilder2.appendParam("click_type", "setting_page_inner");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("microapp_entrance_click", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.sidebar.component.ProfileOpenServiceComponent", "com.ss.android.ugc.aweme.sidebar.component.ProfileOpenServiceComponent", "onClick", "(Lcom/ss/android/ugc/aweme/sidebar/ui/ISideBarCellView;Lcom/ss/android/ugc/aweme/sidebar/tips/data/TipsCellData;)V", "0");
    }
}
