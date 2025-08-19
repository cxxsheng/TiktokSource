package X;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.redirect.api.IAnnieXRedirectProcessor;
import com.bytedance.ies.bullet.service.base.router.config.RouterOpenConfig;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.google.gson.JsonObject;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPageABTestKeysList;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.LongVideoFeedFontModeV2Exp;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.LVideoBriefStruct;
import defpackage.IPDetailPageCacheManager;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e72, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1080410e72 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Aweme aweme) {
        if (aweme != null && aweme.isCopyRightLongVideo() && C098E.LIZ()) {
            return true;
        }
        return false;
    }

    public static Float LIZJ(float f, float f2, float f3, float f4) {
        if (((Boolean) LongVideoFeedFontModeV2Exp.LIZ.getValue()).booleanValue()) {
            C21620319cc c21620319cc = C21620319cc.LIZIZ;
            if (c21620319cc.LJ()) {
                float value = c21620319cc.LJFF().getValue();
                if (value == 1.0f) {
                    f = f2;
                } else if (value == 1.15f) {
                    f = f3;
                } else if (value == 1.3f) {
                    f = f4;
                }
                return Float.valueOf(f);
            }
            return null;
        }
        return null;
    }

    public static void LIZIZ(final FragmentActivity fragmentActivity, final Aweme aweme, final String str, final String str2) {
        if (TextUtils.equals(str, "ysz_structure_player_page")) {
            if (fragmentActivity != null) {
                fragmentActivity.finish();
            }
        } else {
            if ((TextUtils.equals(str2, "player_id_title") && ABManager.getInstance().getIntValue(true, "enable_long_video_detail_panel_expand", 31744, 0) != 1 && ABManager.getInstance().getIntValue(true, "enable_long_video_detail_panel_expand", 31744, 0) != 3) || fragmentActivity == null) {
                return;
            }
            AnnieX annieX = AnnieX.INSTANCE;
            Context applicationContext = fragmentActivity.getApplicationContext();
            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
            annieX.getClass();
            if (!AnnieX.LJFF((Application) applicationContext).redirect("sslocal://annie_redirect?entry=works_detail", new IAnnieXRedirectProcessor.RedirectCallback() { // from class: X.0e71
                @Override // com.bytedance.ies.bullet.redirect.api.IAnnieXRedirectProcessor.RedirectCallback
                public final void onSuccess(String finalSchema) {
                    Intrinsics.checkNotNullParameter(finalSchema, "finalSchema");
                    C1080410e72.LIZLLL(fragmentActivity, finalSchema, aweme, str2, str, true);
                }

                @Override // com.bytedance.ies.bullet.redirect.api.IAnnieXRedirectProcessor.RedirectCallback
                public final void onFail(int i, String msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onFail errorCode:");
                    sb.append(i);
                    sb.append("   errorMsg:");
                    sb.append(msg);
                    ALog.d("DPPLongVideoUtils", StringBuilderCache.release(sb));
                    C1080410e72.LIZLLL(fragmentActivity, "aweme://lynxview?enable_prefetch=1&status_bar_color=00000000&scene=ysz_structure_page&use_hunter_video=1&use_bdx=1&bundle=pages%2Fworks_detail%2Ftemplate.js&should_full_screen=1&channel=publicity_works_detail_douyin&hide_nav_bar=1&group=fe_app_lynx_movie&pad_adapter=width_percent&enable_preload=main&loader_name=forest&surl=https%3A%2F%2Flf-normal-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fwebcast%2Fmono%2Flynx%2Fpublicity_works_detail_douyin%2Fpages%2Fworks_detail%2Ftemplate.js", aweme, str2, str, false);
                }
            })) {
                LIZLLL(fragmentActivity, "aweme://lynxview?enable_prefetch=1&status_bar_color=00000000&scene=ysz_structure_page&use_hunter_video=1&use_bdx=1&bundle=pages%2Fworks_detail%2Ftemplate.js&should_full_screen=1&channel=publicity_works_detail_douyin&hide_nav_bar=1&group=fe_app_lynx_movie&pad_adapter=width_percent&enable_preload=main&loader_name=forest&surl=https%3A%2F%2Flf-normal-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fwebcast%2Fmono%2Flynx%2Fpublicity_works_detail_douyin%2Fpages%2Fworks_detail%2Ftemplate.js", aweme, str2, str, false);
            }
        }
    }

    public static void LIZLLL(Activity activity, String str, Aweme aweme, String str2, String str3, boolean z) {
        String id;
        String str4;
        String str5;
        String title;
        String id2;
        String titleTag;
        String aid;
        String authorUid;
        String aid2;
        AnchorInfo anchorInfo;
        AnchorInfo anchorInfo2;
        AnchorInfo anchorInfo3;
        LVideoBriefStruct lVideoBriefStruct;
        AlbumInfoStruct albumInfoStruct;
        AnchorInfo anchorInfo4;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("封面重定向scheme是否成功 ");
        boolean z2 = true;
        if (!z) {
            z2 = false;
        }
        sb.append(z2);
        ALog.d("DPPLongVideoUtils", StringBuilderCache.release(sb));
        Uri.Builder builderAppendQueryParameter = Uri.parse(str).buildUpon().appendQueryParameter("radius", "50");
        String str6 = "";
        if (aweme == null || (anchorInfo4 = aweme.getAnchorInfo()) == null || (id = anchorInfo4.getId()) == null) {
            id = "";
        }
        Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("id_str", id);
        if (str2 == null) {
            str4 = "";
        } else {
            str4 = str2;
        }
        Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("from", str4);
        if (aweme == null || (lVideoBriefStruct = aweme.lvideoBrief) == null || (albumInfoStruct = lVideoBriefStruct.albumInfo) == null || (str5 = albumInfoStruct.compassId) == null) {
            str5 = "";
        }
        Uri.Builder builderAppendQueryParameter4 = builderAppendQueryParameter3.appendQueryParameter("cid", str5);
        if (aweme == null || (anchorInfo3 = aweme.getAnchorInfo()) == null || (title = anchorInfo3.getTitle()) == null) {
            title = "";
        }
        Uri.Builder builderAppendQueryParameter5 = builderAppendQueryParameter4.appendQueryParameter("anchor_title", title);
        if (aweme == null || (anchorInfo2 = aweme.getAnchorInfo()) == null || (id2 = anchorInfo2.getId()) == null) {
            id2 = "";
        }
        Uri.Builder builderAppendQueryParameter6 = builderAppendQueryParameter5.appendQueryParameter("anchor_id", id2);
        if (aweme == null || (anchorInfo = aweme.getAnchorInfo()) == null || (titleTag = anchorInfo.getTitleTag()) == null) {
            titleTag = "";
        }
        Uri.Builder builderAppendQueryParameter7 = builderAppendQueryParameter6.appendQueryParameter("anchor_title_tag", titleTag);
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        Uri.Builder builderAppendQueryParameter8 = builderAppendQueryParameter7.appendQueryParameter("group_id", aid);
        if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
            authorUid = "";
        }
        Uri.Builder builderAppendQueryParameter9 = builderAppendQueryParameter8.appendQueryParameter("author_id", authorUid);
        if (str3 == null) {
            str3 = "";
        }
        Uri.Builder builderAppendQueryParameter10 = builderAppendQueryParameter9.appendQueryParameter("previous_page", str3);
        if (str2 == null) {
            str2 = "";
        }
        Uri.Builder builderAppendQueryParameter11 = builderAppendQueryParameter10.appendQueryParameter("enter_from", str2);
        if (aweme != null && (aid2 = aweme.getAid()) != null) {
            str6 = aid2;
        }
        Uri.Builder builderAppendQueryParameter12 = builderAppendQueryParameter11.appendQueryParameter("aweme_id", str6).appendQueryParameter("works_detail_business_ab_test_keys_list", FormatExtensionKtKt.toJSONString(DetailPageABTestKeysList.LIZIZ.getValue()));
        if (z) {
            JsonObject jsonObjectLIZJ = IPDetailPageCacheManager.LIZJ(aweme, "ysz_ip_detail_page_from_video_profile");
            BulletSdk bulletSdk = BulletSdk.INSTANCE;
            Uri uriBuild = builderAppendQueryParameter12.build();
            Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
            RouterOpenConfig routerOpenConfig = new RouterOpenConfig();
            LynxInitDataWrapper.Companion companion = LynxInitDataWrapper.Companion;
            Map<String, Object> mapLIZ = IPDetailPageCacheManager.LIZ(jsonObjectLIZJ);
            companion.getClass();
            routerOpenConfig.setLynxInitData(LynxInitDataWrapper.Companion.LIZ(mapLIZ));
            bulletSdk.open(activity, uriBuild, routerOpenConfig, "default_bid");
            return;
        }
        SmartRouter.buildRoute(activity, builderAppendQueryParameter12.toString()).open();
    }
}
