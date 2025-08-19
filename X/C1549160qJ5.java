package X;

import android.os.Bundle;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.IntegerParam;
import com.bytedance.ies.bullet.service.sdk.param.Param;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.bytedance.ies.bullet.service.sdk.param.UIColorParam;
import com.ss.android.ugc.aweme.ad.ab.LandPageCreativeIdFixAb;
import com.ss.android.ugc.aweme.feed.model.appinfo.NativeSiteConfigH5;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qJ5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1549160qJ5 extends C1548470qHy {
    public StringParam LJJJJJL;
    public BooleanParam LJJJJLL;
    public BooleanParam LJJJJZ;
    public BooleanParam LJJJJZI;
    public BooleanParam LJJJLIIL;
    public BooleanParam LJJJLL;
    public BooleanParam LJJJLZIJ;
    public IntegerParam LJJJZ;
    public BooleanParam LJJL;
    public BooleanParam LJJLI;
    public StringParam LJJLIIIIJ;
    public StringParam LJJLIIIJ;
    public StringParam LJJLIIIJILLIZJL;
    public StringParam LJJLIIIJJI;
    public StringParam LJJLIIIJJIZ;
    public StringParam LJJLIIIJL;
    public StringParam LJJLIIIJLJLI;
    public StringParam LJJLIIIJLLLLLLLZ;
    public BooleanParam LJJLIIJ;
    public StringParam LJJLIL;
    public StringParam LJJLJ;
    public StringParam LJJLJLI;
    public StringParam LJJLL;
    public IntegerParam LJJZ;
    public IntegerParam LJJZZI;
    public IntegerParam LJJZZIII;
    public BooleanParam LJL;
    public StringParam LJLI;
    public StringParam LJLIIIL;
    public StringParam LJLIIL;
    public C1512440pLr LJLIL;
    public BooleanParam LJLILLLLZI;
    public UIColorParam LJLJI;
    public BooleanParam LJLJJI;
    public StringParam LJLJJL;
    public BooleanParam LJLJJLL;
    public BooleanParam LJLJL;
    public StringParam LJLJLJ;
    public StringParam LJLJLLL;
    public StringParam LJLL;
    public BooleanParam LJLLI;
    public BooleanParam LJLLILLLL;
    public StringParam LJLLJ;
    public BooleanParam LJLLL;
    public BooleanParam LJLLLL;
    public BooleanParam LJLLLLLL;
    public BooleanParam LJLZ;
    public StringParam LJZ;
    public BooleanParam LJZI;
    public C1512440pLr LJZL;
    public C1512440pLr LL;
    public StringParam LLD;
    public StringParam LLF;
    public StringParam LLFF;
    public StringParam LLFFF;
    public StringParam LLFII;
    public C1549240qJD LLFZ;
    public BooleanParam LLI;
    public C1512440pLr LJJJJIZL = new C1512440pLr(0L);
    public C1512440pLr LJJJJJ = new C1512440pLr(0L);
    public IntegerParam LJJJJL = new IntegerParam(0);
    public IntegerParam LJJJJLI = new IntegerParam(0);

    public final String LJIIIIZZ() {
        String value = this.LJJLIIIJL.getValue();
        if (value == null) {
            return "";
        }
        return value;
    }

    public final String LJII() {
        StringParam stringParam = this.LJJLIIIJLLLLLLLZ;
        if (stringParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gdExtJson");
            stringParam = null;
        }
        String value = stringParam.getValue();
        if (value == null) {
            return "";
        }
        return value;
    }

    public C1549160qJ5() {
        Boolean bool = Boolean.FALSE;
        this.LJJJJZ = new BooleanParam(bool);
        this.LJJL = new BooleanParam(bool);
        this.LJJLIIIIJ = new StringParam(null);
        this.LJJLIIIJ = new StringParam(null);
        this.LJJLIIIJILLIZJL = new StringParam(null);
        this.LJJLIIIJL = new StringParam(null);
        this.LJJLIL = new StringParam(null);
        this.LJJLL = new StringParam(null);
    }

    public final List<Param<?>> LJIIIZ() {
        Param[] paramArr = new Param[62];
        paramArr[0] = this.LJJJJIZL;
        paramArr[1] = this.LJJJJJ;
        paramArr[2] = this.LJJJJL;
        paramArr[3] = this.LJJJJLI;
        StringParam stringParam = this.LJJJJJL;
        BooleanParam booleanParam = null;
        if (stringParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adType");
            stringParam = null;
        }
        paramArr[4] = stringParam;
        BooleanParam booleanParam2 = this.LJJJJLL;
        if (booleanParam2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("isFromAppAd");
            booleanParam2 = null;
        }
        paramArr[5] = booleanParam2;
        paramArr[6] = this.LJJJJZ;
        paramArr[7] = this.LJJL;
        BooleanParam booleanParam3 = this.LJJJJZI;
        if (booleanParam3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("forbidJump");
            booleanParam3 = null;
        }
        paramArr[8] = booleanParam3;
        BooleanParam booleanParam4 = this.LJJLI;
        if (booleanParam4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showDownloadStatusBar");
            booleanParam4 = null;
        }
        paramArr[9] = booleanParam4;
        paramArr[10] = this.LJJLIIIIJ;
        paramArr[11] = this.LJJLIIIJ;
        paramArr[12] = this.LJJLIIIJILLIZJL;
        StringParam stringParam2 = this.LJJLIIIJJI;
        if (stringParam2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("downloadPkgName");
            stringParam2 = null;
        }
        paramArr[13] = stringParam2;
        StringParam stringParam3 = this.LJJLIIIJJIZ;
        if (stringParam3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("downloadAppExtra");
            stringParam3 = null;
        }
        paramArr[14] = stringParam3;
        paramArr[15] = this.LJJLIIIJL;
        StringParam stringParam4 = this.LJJLIIIJLJLI;
        if (stringParam4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gdLabel");
            stringParam4 = null;
        }
        paramArr[16] = stringParam4;
        BooleanParam booleanParam5 = this.LJLILLLLZI;
        if (booleanParam5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("forbidJsCalculate");
            booleanParam5 = null;
        }
        paramArr[17] = booleanParam5;
        StringParam stringParam5 = this.LJJLIIIJLLLLLLLZ;
        if (stringParam5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gdExtJson");
            stringParam5 = null;
        }
        paramArr[18] = stringParam5;
        BooleanParam booleanParam6 = this.LJJLIIJ;
        if (booleanParam6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("disableDownloadDialog");
            booleanParam6 = null;
        }
        paramArr[19] = booleanParam6;
        paramArr[20] = this.LJJLIL;
        StringParam stringParam6 = this.LJJLJ;
        if (stringParam6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adJsUrl");
            stringParam6 = null;
        }
        paramArr[21] = stringParam6;
        StringParam stringParam7 = this.LJJLJLI;
        if (stringParam7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("quickAppUrl");
            stringParam7 = null;
        }
        paramArr[22] = stringParam7;
        BooleanParam booleanParam7 = this.LJJJLIIL;
        if (booleanParam7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("isFromCommentAppAd");
            booleanParam7 = null;
        }
        paramArr[23] = booleanParam7;
        paramArr[24] = this.LJJLL;
        IntegerParam integerParam = this.LJJZ;
        if (integerParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appAdFrom");
            integerParam = null;
        }
        paramArr[25] = integerParam;
        IntegerParam integerParam2 = this.LJJZZI;
        if (integerParam2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("downloadMode");
            integerParam2 = null;
        }
        paramArr[26] = integerParam2;
        IntegerParam integerParam3 = this.LJJZZIII;
        if (integerParam3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linkMode");
            integerParam3 = null;
        }
        paramArr[27] = integerParam3;
        BooleanParam booleanParam8 = this.LJL;
        if (booleanParam8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("multipleDownload");
            booleanParam8 = null;
        }
        paramArr[28] = booleanParam8;
        StringParam stringParam8 = this.LJLI;
        if (stringParam8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("awemeJsonExtra");
            stringParam8 = null;
        }
        paramArr[29] = stringParam8;
        StringParam stringParam9 = this.LJLIIIL;
        if (stringParam9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bundleOpenUrl");
            stringParam9 = null;
        }
        paramArr[30] = stringParam9;
        StringParam stringParam10 = this.LJLIIL;
        if (stringParam10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bundleWebUrl");
            stringParam10 = null;
        }
        paramArr[31] = stringParam10;
        C1512440pLr c1512440pLr = this.LJLIL;
        if (c1512440pLr == null) {
            Intrinsics.throwUninitializedPropertyAccessException("userClickTime");
            c1512440pLr = null;
        }
        paramArr[32] = c1512440pLr;
        BooleanParam booleanParam9 = this.LJJJLL;
        if (booleanParam9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showReport");
            booleanParam9 = null;
        }
        paramArr[33] = booleanParam9;
        BooleanParam booleanParam10 = this.LJJJLZIJ;
        if (booleanParam10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("isDisplayDislike");
            booleanParam10 = null;
        }
        paramArr[34] = booleanParam10;
        IntegerParam integerParam4 = this.LJJJZ;
        if (integerParam4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("displayDislikeSeconds");
            integerParam4 = null;
        }
        paramArr[35] = integerParam4;
        UIColorParam uIColorParam = this.LJLJI;
        if (uIColorParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adLandPageBackgroundColor");
            uIColorParam = null;
        }
        paramArr[36] = uIColorParam;
        BooleanParam booleanParam11 = this.LJLJJI;
        if (booleanParam11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hideWebButton");
            booleanParam11 = null;
        }
        paramArr[37] = booleanParam11;
        StringParam stringParam11 = this.LJLJJL;
        if (stringParam11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webInspector");
            stringParam11 = null;
        }
        paramArr[38] = stringParam11;
        BooleanParam booleanParam12 = this.LJLJJLL;
        if (booleanParam12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("forbiddenShowOpenHint");
            booleanParam12 = null;
        }
        paramArr[39] = booleanParam12;
        BooleanParam booleanParam13 = this.LJLJL;
        if (booleanParam13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webviewProgressBar");
            booleanParam13 = null;
        }
        paramArr[40] = booleanParam13;
        StringParam stringParam12 = this.LJLJLJ;
        if (stringParam12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("downloadComplianceData");
            stringParam12 = null;
        }
        paramArr[41] = stringParam12;
        BooleanParam booleanParam14 = this.LJLLI;
        if (booleanParam14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ignoreDownloadInterceptor");
            booleanParam14 = null;
        }
        paramArr[42] = booleanParam14;
        BooleanParam booleanParam15 = this.LJLLILLLL;
        if (booleanParam15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("isAds");
            booleanParam15 = null;
        }
        paramArr[43] = booleanParam15;
        BooleanParam booleanParam16 = this.LJLLL;
        if (booleanParam16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("isAd");
            booleanParam16 = null;
        }
        paramArr[44] = booleanParam16;
        BooleanParam booleanParam17 = this.LJLLLL;
        if (booleanParam17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("enableComplianceDialog");
            booleanParam17 = null;
        }
        paramArr[45] = booleanParam17;
        BooleanParam booleanParam18 = this.LJLLLLLL;
        if (booleanParam18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("isDownloadedBusiness");
            booleanParam18 = null;
        }
        paramArr[46] = booleanParam18;
        BooleanParam booleanParam19 = this.LJLZ;
        if (booleanParam19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("isStarMapLink");
            booleanParam19 = null;
        }
        paramArr[47] = booleanParam19;
        StringParam stringParam13 = this.LJZ;
        if (stringParam13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("authorId");
            stringParam13 = null;
        }
        paramArr[48] = stringParam13;
        BooleanParam booleanParam20 = this.LJZI;
        if (booleanParam20 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("isLiveDownloadCard");
            booleanParam20 = null;
        }
        paramArr[49] = booleanParam20;
        C1512440pLr c1512440pLr2 = this.LJZL;
        if (c1512440pLr2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("roomId");
            c1512440pLr2 = null;
        }
        paramArr[50] = c1512440pLr2;
        C1512440pLr c1512440pLr3 = this.LL;
        if (c1512440pLr3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("anchorId");
            c1512440pLr3 = null;
        }
        paramArr[51] = c1512440pLr3;
        StringParam stringParam14 = this.LLD;
        if (stringParam14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("enterFromMerge");
            stringParam14 = null;
        }
        paramArr[52] = stringParam14;
        StringParam stringParam15 = this.LLF;
        if (stringParam15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("enterMethod");
            stringParam15 = null;
        }
        paramArr[53] = stringParam15;
        StringParam stringParam16 = this.LLFF;
        if (stringParam16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cardId");
            stringParam16 = null;
        }
        paramArr[54] = stringParam16;
        StringParam stringParam17 = this.LLFFF;
        if (stringParam17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linkType");
            stringParam17 = null;
        }
        paramArr[55] = stringParam17;
        StringParam stringParam18 = this.LJLL;
        if (stringParam18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bundleUrl");
            stringParam18 = null;
        }
        paramArr[56] = stringParam18;
        StringParam stringParam19 = this.LLFII;
        if (stringParam19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("disablePopGesture");
            stringParam19 = null;
        }
        paramArr[57] = stringParam19;
        StringParam stringParam20 = this.LJLLJ;
        if (stringParam20 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nonAdDownloadUrl");
            stringParam20 = null;
        }
        paramArr[58] = stringParam20;
        StringParam stringParam21 = this.LJLJLLL;
        if (stringParam21 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bizId");
            stringParam21 = null;
        }
        paramArr[59] = stringParam21;
        C1549240qJD c1549240qJD = this.LLFZ;
        if (c1549240qJD == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nativeSiteConfigH5");
            c1549240qJD = null;
        }
        paramArr[60] = c1549240qJD;
        BooleanParam booleanParam21 = this.LLI;
        if (booleanParam21 != null) {
            booleanParam = booleanParam21;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("preventAutoJump");
        }
        paramArr[61] = booleanParam;
        return CollectionsKt__CollectionsKt.listOf((Object[]) paramArr);
    }

    /* JADX WARN: Type inference failed for: r0v67, types: [X.0qJD] */
    @Override // X.C1548470qHy, com.bytedance.ies.bullet.service.schema.model.BDXWebKitModel, X.C1525740phJ, com.bytedance.ies.bullet.service.schema.ISchemaModel
    public final void initWithData(final ISchemaData schemaData) {
        StringParam stringParam;
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(schemaData, "schemaData");
        super.initWithData(schemaData);
        Bundle bundle = schemaData.getBundle();
        long j = 0;
        if (bundle != null) {
            j = bundle.getLong("ad_id");
        }
        this.LJJJJIZL = new C1512440pLr(Long.valueOf(j));
        this.LJJJJJ = new C1512440pLr(schemaData, "local_temp_ad_id", 0L);
        this.LJJJJJL = new StringParam(schemaData, "ad_type", null);
        this.LJJJJL = new IntegerParam(schemaData, "ad_system_origin", 0);
        this.LJJJJLI = new IntegerParam(schemaData, "web_type", 0);
        Boolean bool = Boolean.FALSE;
        this.LJJJJLL = new BooleanParam(schemaData, "bundle_is_from_app_ad", bool);
        Boolean bool2 = Boolean.TRUE;
        this.LJJJJZ = new BooleanParam(schemaData, "bundle_enable_card_preload", bool2);
        this.LJJJJZI = new BooleanParam(schemaData, "bundle_forbidden_jump", bool);
        this.LJJJLIIL = new BooleanParam(schemaData, "bundle_is_from_comment_app_ad", bool);
        this.LJJJLL = new BooleanParam(schemaData, "show_report", bool);
        this.LJJJLZIJ = new BooleanParam(schemaData, "lp_dislike", bool);
        this.LJJJZ = new IntegerParam(schemaData, "lp_dislike_seconds", 0);
        this.LJJL = new BooleanParam(schemaData, "enable_web_report", bool);
        this.LJJLI = new BooleanParam(schemaData, "bundle_show_download_status_bar", bool2);
        this.LJJLIIIIJ = new StringParam(schemaData, "bundle_download_url", null);
        this.LJJLIIIJ = new StringParam(schemaData, "bundle_download_app_name", null);
        this.LJJLIIIJILLIZJL = new StringParam(schemaData, "bundle_download_app_icon", null);
        this.LJJLIIIJJI = new StringParam(schemaData, "aweme_package_name", null);
        this.LJJLIIIJJIZ = new StringParam(schemaData, "bundle_download_app_extra", null);
        this.LJJLIIIJL = new StringParam(schemaData, "bundle_download_app_log_extra", null);
        this.LJJLIIIJLJLI = new StringParam(schemaData, "gd_label", null);
        this.LJJLIIIJLLLLLLLZ = new StringParam(schemaData, "gd_ext_json", null);
        this.LJJLIIJ = new BooleanParam(schemaData, "bundle_disable_download_dialog", bool2);
        if (((Boolean) LandPageCreativeIdFixAb.LIZ.getValue()).booleanValue()) {
            Bundle bundle2 = schemaData.getBundle();
            if (bundle2 != null) {
                string2 = bundle2.getString("aweme_creative_id");
            } else {
                string2 = null;
            }
            stringParam = new StringParam(string2);
        } else {
            stringParam = new StringParam(schemaData, "aweme_creative_id", null);
        }
        this.LJJLIL = stringParam;
        Bundle bundle3 = schemaData.getBundle();
        if (bundle3 != null) {
            string = bundle3.getString("ad_js_url");
        } else {
            string = null;
        }
        this.LJJLJ = new StringParam(string);
        this.LJJLJLI = new StringParam(schemaData, "bundle_ad_quick_app_url", null);
        this.LJJLL = new StringParam(schemaData, "quick_shop_enter_from", null);
        this.LJJZ = new IntegerParam(schemaData, "bundle_app_ad_from", 0);
        this.LJJZZI = new IntegerParam(schemaData, "bundle_download_mode", 0);
        this.LJJZZIII = new IntegerParam(schemaData, "bundle_link_mode", 0);
        this.LJL = new BooleanParam(schemaData, "bundle_support_multiple_download", bool);
        this.LJLI = new StringParam(schemaData, "aweme_json_extra", null);
        this.LJLIIIL = new StringParam(schemaData, "bundle_open_url", null);
        this.LJLIIL = new StringParam(schemaData, "bundle_web_url", null);
        this.LJLIL = new C1512440pLr(schemaData, "user_click_time", 0L);
        this.LJLILLLLZI = new BooleanParam(schemaData, "disable_js_calculate", bool);
        this.LJLJI = new UIColorParam(schemaData, "bundle_webview_background", null);
        this.LJLJJI = new BooleanParam(schemaData, "hide_web_button", bool);
        this.LJLJJL = new StringParam(schemaData, "web_inspector", null);
        this.LJLJJLL = new BooleanParam(schemaData, "forbidden_show_open_hint", bool);
        this.LJLJL = new BooleanParam(schemaData, "webview_progress_bar", bool);
        this.LJLJLJ = new StringParam(schemaData, "compliance_data", null);
        this.LJLJLLL = new StringParam(schemaData, "bundle_biz_id", null);
        this.LJLL = new StringParam(schemaData, "url", null);
        this.LJLLI = new BooleanParam(schemaData, "ignore_interceptor", bool);
        this.LJLLILLLL = new BooleanParam(schemaData, "isAds", bool);
        this.LJLLJ = new StringParam(schemaData, "bundle_non_ad_download_url", null);
        this.LJLLL = new BooleanParam(schemaData, "is_ad", bool2);
        this.LJLLLL = new BooleanParam(schemaData, "live_enable_show_compliance_dialog", bool2);
        this.LJLLLLLL = new BooleanParam(schemaData, "is_downloaded_business", bool);
        this.LJLZ = new BooleanParam(schemaData, "is_star_map_link", bool);
        this.LJZ = new StringParam(schemaData, "author_id", null);
        this.LJZI = new BooleanParam(schemaData, "live_download_card", bool);
        this.LJZL = new C1512440pLr(schemaData, "room_id", 0L);
        this.LL = new C1512440pLr(schemaData, "anchor_id", 0L);
        this.LLD = new StringParam(schemaData, "enter_from_merge", null);
        this.LLF = new StringParam(schemaData, "enter_method", null);
        this.LLFF = new StringParam(schemaData, "card_id", null);
        this.LLFFF = new StringParam(schemaData, "link_type", null);
        this.LLFII = new StringParam(schemaData, "disable_pop_gesture", null);
        this.LLFZ = new Param<NativeSiteConfigH5>(schemaData) { // from class: X.0qJD
            @Override // com.bytedance.ies.bullet.service.schema.IParam
            public final String valueToString() {
                return null;
            }

            @Override // com.bytedance.ies.bullet.service.sdk.param.Param
            public final NativeSiteConfigH5 stringToValue(String string3) {
                Intrinsics.checkNotNullParameter(string3, "string");
                return null;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null);
                Intrinsics.checkNotNullParameter(schemaData, "data");
                initWithData(schemaData, "native_site_config_h5", null);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.ies.bullet.service.sdk.param.Param
            public final NativeSiteConfigH5 objectToValue(Object value) {
                Intrinsics.checkNotNullParameter(value, "value");
                if (!(value instanceof NativeSiteConfigH5)) {
                    return null;
                }
                return value;
            }
        };
        this.LLI = new BooleanParam(schemaData, "prevent_auto_jump", bool2);
    }
}
