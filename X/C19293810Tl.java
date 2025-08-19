package X;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.SparseBooleanArray;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commerce.OfflineInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.profile.model.IdentityTagInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.10Tl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19293810Tl {
    public User LIZIZ;
    public Aweme LIZJ;
    public C19348710g6 LIZLLL;
    public String LJ;
    public String LJFF;
    public Context LJI;
    public final String LIZ = "IdentityEnterpriseTagComponent";
    public final List<String> LJII = new ArrayList();
    public final List<String> LJIIIIZZ = new ArrayList();
    public final SparseBooleanArray LJIIIZ = new SparseBooleanArray(2);

    public static IdentityTagInfo LJFF(AwemeRawAd awemeRawAd) {
        if (!TextUtils.isEmpty(awemeRawAd.getMicroAppUrl())) {
            return LJ(awemeRawAd);
        }
        if (!TextUtils.isEmpty(awemeRawAd.getWebUrl())) {
            return LJI(awemeRawAd);
        }
        return null;
    }

    public static IdentityTagInfo LJ(AwemeRawAd awemeRawAd) {
        IdentityTagInfo identityTagInfo = new IdentityTagInfo(0, null, null, null, null, null, null, null, null, null, false, null, false, false);
        identityTagInfo.setTagInfoType(-1);
        identityTagInfo.setText("优惠活动");
        identityTagInfo.setAction(awemeRawAd.getMicroAppUrl());
        return identityTagInfo;
    }

    public static IdentityTagInfo LJI(AwemeRawAd awemeRawAd) {
        IdentityTagInfo identityTagInfo = new IdentityTagInfo(0, null, null, null, null, null, null, null, null, null, false, null, false, false);
        identityTagInfo.setTagInfoType(8);
        identityTagInfo.setText("优惠活动");
        identityTagInfo.setAction(awemeRawAd.getWebUrl());
        return identityTagInfo;
    }

    public static String LIZIZ(String str) {
        String strOptString = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (StringsKt__StringsJVMKt.startsWith$default(str, "aweme://webview/", false, 2, null)) {
            str = Uri.parse(str).getQueryParameter("url");
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String queryParameter = Uri.parse(str).getQueryParameter("anchor_content");
        if (!TextUtils.isEmpty(queryParameter)) {
            try {
                Intrinsics.checkNotNull(queryParameter);
                strOptString = new JSONObject(queryParameter).optString("id");
                return strOptString;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pan.identityTags.EnterpriseIdentityTagComponent", "ggaid", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return strOptString;
    }

    public static IdentityTagInfo LIZLLL(AwemeRawAd awemeRawAd) {
        String webUrl;
        IdentityTagInfo identityTagInfo = new IdentityTagInfo(0, null, null, null, null, null, null, null, null, null, false, null, false, false);
        identityTagInfo.setTagInfoType(17);
        identityTagInfo.setText("立即下载");
        if (ToolUtils.isInstalledApp(AppContextManager.INSTANCE.getApplicationContext(), awemeRawAd.getPackageName()) && !TextUtils.isEmpty(awemeRawAd.getOpenUrl())) {
            identityTagInfo.setNeedOpen(true);
            webUrl = awemeRawAd.getOpenUrl();
        } else if (!TextUtils.isEmpty(awemeRawAd.getDownloadUrl())) {
            webUrl = awemeRawAd.getDownloadUrl();
        } else {
            webUrl = awemeRawAd.getWebUrl();
        }
        identityTagInfo.setAction(webUrl);
        OfflineInfo.Content content = identityTagInfo.getContent();
        if (content != null) {
            content.setNeedQueryPkgInfo(false);
        }
        return identityTagInfo;
    }

    public static EventMapBuilder LIZ(Aweme aweme, User user) {
        String uid;
        String str;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = "";
        }
        eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
        if (C10W6.LJIL(user)) {
            str = "personal_homepage";
        } else {
            str = "others_homepage";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from_merge", str);
        eventMapBuilderNewBuilder.appendParam("extra_ad_type", C1084570eDk.LIZ(aweme));
        return eventMapBuilderNewBuilder;
    }

    public final EventMapBuilder LIZJ(String str, String str2, String str3) {
        String uid;
        String aid;
        Integer numValueOf;
        String uid2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        User user = this.LIZIZ;
        String uid3 = null;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", uid);
        eventMapBuilderNewBuilder.appendParam("enter_from", str3);
        eventMapBuilderNewBuilder.appendParam("link_type", str);
        eventMapBuilderNewBuilder.appendParam("extra_ad_type", C1084570eDk.LIZ(this.LIZJ));
        Aweme aweme = this.LIZJ;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        User user2 = this.LIZIZ;
        if (user2 != null) {
            numValueOf = Integer.valueOf(user2.getFollowStatus());
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("relation_tag", numValueOf);
        eventMapBuilderNewBuilder.appendParam("ad_info", C10T0.LIZ(this.LIZJ));
        eventMapBuilderNewBuilder.appendParam("label_type", "corporate_label");
        eventMapBuilderNewBuilder.appendParam("personal_enter_page", this.LJFF);
        if (TextUtils.equals(str, "download_link")) {
            eventMapBuilderNewBuilder.appendParam("download_link_url", str2);
        } else if (TextUtils.equals(str, "phone")) {
            HashMap mapLIZ = C566820M4v.LIZ(this.LIZIZ);
            if (Intrinsics.areEqual(ProfileManager.VERSION, mapLIZ.get("blue_phone_button"))) {
                eventMapBuilderNewBuilder.appendParam("module_reserve_components", "[1015]");
                eventMapBuilderNewBuilder.appendParam("clue_source_id", "1015");
                User user3 = this.LIZIZ;
                if (user3 != null) {
                    uid2 = user3.getUid();
                } else {
                    uid2 = null;
                }
                eventMapBuilderNewBuilder.appendParam("to_user_id", uid2);
                User user4 = this.LIZIZ;
                if (user4 != null) {
                    uid3 = user4.getUid();
                }
                eventMapBuilderNewBuilder.appendParam("user_id", uid3);
                eventMapBuilderNewBuilder.appendParam("personal_type", (String) mapLIZ.get("personal_type"));
            }
        }
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        return eventMapBuilderNewBuilder;
    }
}
