package X;

import com.bytedance.router.SmartRoute;
import com.ss.android.ugc.aweme.services.external.IScanExtService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RLt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C698620RLt {
    public static final void LIZ(IScanExtService.Builder builder, SmartRoute router) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter(router, "router");
        String pageType = builder.getPageType();
        if (pageType != null) {
            router.withParam("page_type", pageType);
        }
        Integer supportPublish = builder.getSupportPublish();
        if (supportPublish != null) {
            router.withParam("support_publish", supportPublish.intValue());
        }
        Integer showBg = builder.getShowBg();
        if (showBg != null) {
            router.withParam("show_bg", showBg.intValue());
        }
        String tosUri = builder.getTosUri();
        if (tosUri != null) {
            router.withParam("tos_uri", tosUri);
        }
        String enterFrom = builder.getEnterFrom();
        if (enterFrom != null) {
            router.withParam("enter_from", enterFrom);
        }
        String enterFromSecond = builder.getEnterFromSecond();
        if (enterFromSecond != null) {
            router.withParam("enter_from_second", enterFromSecond);
        }
        String qrcodeEnterMethod = builder.getQrcodeEnterMethod();
        if (qrcodeEnterMethod != null) {
            router.withParam("qrcode_enter_method", qrcodeEnterMethod);
        }
        String groupId = builder.getGroupId();
        if (groupId != null) {
            router.withParam("group_id", groupId);
        }
        String authorId = builder.getAuthorId();
        if (authorId != null) {
            router.withParam("author_id", authorId);
        }
        String searchFrom = builder.getSearchFrom();
        if (searchFrom != null) {
            router.withParam("search_from", searchFrom);
        }
        Integer showSelector = builder.getShowSelector();
        if (showSelector != null) {
            router.withParam("show_selector", showSelector.intValue());
        }
        Boolean noPageRatio2 = builder.getNoPageRatio2();
        if (noPageRatio2 != null) {
            router.withParam("no_page_ratio_2", noPageRatio2.booleanValue());
        }
        String scanTabName = builder.getScanTabName();
        if (scanTabName != null) {
            router.withParam("scan_tab_name", scanTabName);
        }
        Long clickSearchAt = builder.getClickSearchAt();
        if (clickSearchAt != null) {
            router.withParam("click_search_at", clickSearchAt.longValue());
        }
    }
}
