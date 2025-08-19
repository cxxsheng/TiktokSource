package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0NXP, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NXP {
    public static void LIZ(Context context, Uri uri, boolean z) {
        String strReplace$default;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        String queryParameter = uri.getQueryParameter("material_id");
        String str = "";
        if (queryParameter == null || (strReplace$default = StringsKt__StringsJVMKt.replace$default(queryParameter, "_is_custom", "", false, 4, (Object) null)) == null) {
            strReplace$default = "";
        }
        String queryParameter2 = uri.getQueryParameter("uid");
        if (queryParameter2 == null) {
            queryParameter2 = "";
        }
        String queryParameter3 = uri.getQueryParameter("sec_uid");
        if (queryParameter3 == null) {
            queryParameter3 = "";
        }
        String queryParameter4 = uri.getQueryParameter("shop_id");
        if (queryParameter4 == null) {
            queryParameter4 = "";
        }
        String queryParameter5 = uri.getQueryParameter("sec_shop_id");
        if (queryParameter5 == null) {
            queryParameter5 = "";
        }
        String queryParameter6 = uri.getQueryParameter("enter_from");
        String str2 = "open_url";
        if (queryParameter6 == null) {
            queryParameter6 = "open_url";
        }
        String queryParameter7 = uri.getQueryParameter("enter_from");
        if (queryParameter7 == null) {
            queryParameter7 = "click_open_url";
        }
        String queryParameter8 = uri.getQueryParameter("enter_method");
        if (queryParameter8 != null) {
            str2 = queryParameter8;
        }
        String queryParameter9 = uri.getQueryParameter("material_title");
        if (queryParameter9 == null) {
            queryParameter9 = "";
        }
        String queryParameter10 = uri.getQueryParameter("token");
        if (queryParameter10 == null) {
            queryParameter10 = "";
        }
        boolean zAreEqual = Intrinsics.areEqual(uri.getQueryParameter("show_add_cart"), ProfileManager.VERSION);
        String queryParameter11 = uri.getQueryParameter("temp_id");
        if (queryParameter11 == null) {
            queryParameter11 = "";
        }
        String queryParameter12 = uri.getQueryParameter("follow_status");
        if (queryParameter12 == null) {
            queryParameter12 = "";
        }
        String queryParameter13 = uri.getQueryParameter("custom_ids");
        if (queryParameter13 == null) {
            queryParameter13 = "";
        }
        String queryParameter14 = uri.getQueryParameter("custom_id_type");
        if (queryParameter14 == null) {
            queryParameter14 = "";
        }
        String queryParameter15 = uri.getQueryParameter("store_source_page");
        if (queryParameter15 == null) {
            queryParameter15 = "";
        }
        String queryParameter16 = uri.getQueryParameter("store_source_method");
        if (queryParameter16 == null) {
            queryParameter16 = "";
        }
        String queryParameter17 = uri.getQueryParameter("store_group_type");
        if (queryParameter17 == null) {
            queryParameter17 = "";
        }
        String queryParameter18 = uri.getQueryParameter("pass_through_api");
        if (queryParameter18 == null) {
            queryParameter18 = "";
        }
        String queryParameter19 = uri.getQueryParameter("log_extra");
        if (queryParameter19 == null) {
            queryParameter19 = "";
        }
        String queryParameter20 = uri.getQueryParameter("tab_name_second");
        if (queryParameter20 == null) {
            queryParameter20 = "";
        }
        String queryParameter21 = uri.getQueryParameter("tab_name");
        if (queryParameter21 == null) {
            queryParameter21 = "";
        }
        String queryParameter22 = uri.getQueryParameter("room_id");
        if (queryParameter22 == null) {
            queryParameter22 = "";
        }
        String queryParameter23 = uri.getQueryParameter("anchor_id");
        if (queryParameter23 == null) {
            queryParameter23 = "";
        }
        String queryParameter24 = uri.getQueryParameter("page_type");
        if (queryParameter24 == null) {
            queryParameter24 = "";
        }
        String queryParameter25 = uri.getQueryParameter("meta_info");
        if (queryParameter25 == null) {
            queryParameter25 = "";
        }
        String queryParameter26 = uri.getQueryParameter("tmp_id");
        if (queryParameter26 == null) {
            queryParameter26 = "";
        }
        String queryParameter27 = uri.getQueryParameter("tab_label");
        if (queryParameter27 == null) {
            queryParameter27 = "";
        }
        String queryParameter28 = uri.getQueryParameter("category_id");
        if (queryParameter28 == null) {
            queryParameter28 = "";
        }
        String queryParameter29 = uri.getQueryParameter("tab_type");
        if (queryParameter29 == null) {
            queryParameter29 = "";
        }
        String queryParameter30 = uri.getQueryParameter("page_version");
        if (queryParameter30 == null) {
            queryParameter30 = "";
        }
        String queryParameter31 = uri.getQueryParameter("pre_group_id");
        if (queryParameter31 == null) {
            queryParameter31 = "";
        }
        String queryParameter32 = uri.getQueryParameter("pre_product_id");
        if (queryParameter32 == null) {
            queryParameter32 = "";
        }
        String queryParameter33 = uri.getQueryParameter("pre_room_id");
        if (queryParameter33 == null) {
            queryParameter33 = "";
        }
        String queryParameter34 = uri.getQueryParameter("search_params");
        if (queryParameter34 == null) {
            queryParameter34 = "";
        }
        String queryParameter35 = uri.getQueryParameter("entrance_info");
        if (queryParameter35 == null) {
            queryParameter35 = "";
        }
        String queryParameter36 = uri.getQueryParameter("tag_data");
        if (queryParameter36 != null) {
            str = queryParameter36;
        }
        C0NYA.LIZ(context, uri, queryParameter2, queryParameter3, queryParameter4, queryParameter5, queryParameter6, queryParameter7, str2, strReplace$default, queryParameter9, queryParameter10, zAreEqual, queryParameter11, queryParameter12, queryParameter13, queryParameter14, z, queryParameter15, queryParameter16, queryParameter17, queryParameter18, queryParameter19, queryParameter20, queryParameter21, queryParameter22, queryParameter23, queryParameter24, queryParameter26, queryParameter25, queryParameter27, queryParameter28, queryParameter29, queryParameter30, queryParameter32, queryParameter31, queryParameter33, queryParameter34, str, C337620D5h.LJIILJJIL(uri.getQueryParameter("selected_index"), 0), queryParameter35);
    }
}
