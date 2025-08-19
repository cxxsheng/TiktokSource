package com.bytedance.android.live.core.utils;

import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes52.dex */
public class FeedDraw {

    @SerializedName("city_url")
    public String cityFeedUrl;

    @SerializedName("more_live_url")
    public String followDrawerUrl;

    @SerializedName("pk_url")
    public String pkUrl;

    @SerializedName("settings")
    public Map<String, Integer> settings = new HashMap();

    @SerializedName("url")
    public String url;

    public String getFollowDrawerUrl() {
        return this.followDrawerUrl;
    }

    public String getPkUrl() {
        return this.pkUrl;
    }

    public Map<String, Integer> getSettings() {
        return this.settings;
    }

    public String getUrl() {
        return this.url;
    }

    public void setPkUrl(String str) {
        this.pkUrl = str;
    }

    public static boolean needCollectUnRead(String str) {
        if (StringUtils.isEmpty(str) || str.startsWith("homepage_follow_stream")) {
            return false;
        }
        return true;
    }

    public static FeedDraw defaultInstance(String str) {
        FeedDraw feedDraw = new FeedDraw();
        if (LiveFlavorUtils.isDouyin) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("https://");
            sb.append(str);
            sb.append("/webcast/feed/?content_type=0&channel_id=25&is_draw=1");
            feedDraw.url = StringBuilderCache.release(sb);
            return feedDraw;
        }
        feedDraw.url = "";
        return feedDraw;
    }

    public String getInnerUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (str.equals("pk")) {
            return this.pkUrl;
        }
        if (str.equals("city_feed")) {
            return this.cityFeedUrl;
        }
        return this.url;
    }

    public boolean isSupportedRequestFrom(String str) {
        if (StringUtils.isEmpty(str)) {
            return false;
        }
        Integer num = this.settings.get(str);
        if (num != null && num.intValue() == 1) {
            return true;
        }
        if (str.equals("pk")) {
            return !TextUtils.isEmpty(this.pkUrl);
        }
        if (!str.equals("city_feed")) {
            return false;
        }
        return !TextUtils.isEmpty(this.cityFeedUrl);
    }

    public static String conventRequestFrom(String str, String str2, Bundle bundle) {
        if (!LiveFlavorUtils.isDouyin || str == null) {
            return "";
        }
        if ("live_merge".equals(str)) {
            if (!"live_cover".equals(str2)) {
                return "";
            }
            return "feed_draw";
        }
        if ("discover_page".equals(str)) {
            if (!"draw_more".equals(str2) && !"living_icon".equals(str2)) {
                return "";
            }
            return "from_discover";
        }
        if ("live_merge_activity".equals(str)) {
            if (!"live_k_activity".equals(str2) && !"live_d3_activity".equals(str2)) {
                return "";
            }
            return "feed_draw";
        }
        if (str.equals("homepage_hot")) {
            if ("live_cell".equals(str2)) {
                return "homepage_hot_draw";
            }
            if (!"video_head".equals(str2)) {
                return "";
            }
            return "homepage_hot_head";
        }
        if (str.equals("homepage_fresh")) {
            return "homepage_fresh_head";
        }
        if (str.equals("homepage_follow")) {
            if (!str2.equals("live_cell_cover") && !str2.equals("live_cell")) {
                return "";
            }
            return "homepage_follow_stream";
        }
        if (str.equals("others_homepage")) {
            if (str2 == null) {
                return "";
            }
            if (str2.equals("others_photo")) {
                return "others_homepage_photo";
            }
            if (!str2.equals("video_head")) {
                return "";
            }
            return "others_homepage_head";
        }
        if (str.equals("general_search")) {
            if (str2 == null) {
                return "";
            }
            if (str2.equals("others_photo")) {
                return "general_search_photo";
            }
            if (str2.equals("video_head")) {
                return "general_search_head";
            }
            if (!str2.equals("drawer_cover")) {
                return "";
            }
            return "feed_draw";
        }
        if (str.equals("live_detail")) {
            if ("right_anchor".equals(str2)) {
                return "live_detail_pk";
            }
            if ("top_message".equals(str2)) {
                return "live_detail_top_message";
            }
            return "live_detail_hourly_rank";
        }
        if (str.equals("live_end")) {
            return "live_end_cover";
        }
        if (str.equals("push")) {
            return "push";
        }
        if (!str.equals("h5")) {
            return "";
        }
        return "h5";
    }
}
