package com.byted.cast.common;

import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;

/* loaded from: classes43.dex */
public class SourceMonitorUtils {
    public CastMonitor mMonitor;
    public TeaEventTrack teaEventTrack;

    public SourceMonitorUtils(CastMonitor castMonitor) {
        this.mMonitor = castMonitor;
    }

    public void sendDlnaSearchSendSuccess(HashMap<String, String> map) throws JSONException {
        HashMap map2 = new HashMap();
        map2.put("browse_id", this.mMonitor.browseId);
        this.mMonitor.sendSourceEvent("bddlna_search_send_success", map, map2, "");
    }

    public void trackBDLinkDiskCacheCheckResult(boolean z) throws JSONException {
        String str;
        HashMap map = new HashMap();
        if (z) {
            str = "success";
        } else {
            str = "failure";
        }
        map.put("result", str);
        HashMap map2 = new HashMap();
        map2.put("browse_id", this.mMonitor.browseId);
        this.mMonitor.sendSourceEvent("bdlink_disk_cache_check_result", map, map2, "");
    }

    public void trackNsdBrowseSuccessEvent(String str) throws JSONException {
        HashMap map = new HashMap();
        map.put("nsd_type", str);
        HashMap map2 = new HashMap();
        map2.put("browse_id", this.mMonitor.browseId);
        this.mMonitor.sendSourceEvent("nsd_service_browse_success", map, map2, "");
    }

    public void trackSsdpBrowseEvent(String str, Map<String, String> map) throws JSONException {
        HashMap map2 = new HashMap();
        map2.put("browse_id", this.mMonitor.browseId);
        this.mMonitor.sendSourceEvent(str, map, map2, "");
    }

    public void trackBrowseEvent(String str, String str2, String str3) throws JSONException {
        CastMonitor castMonitor = this.mMonitor;
        castMonitor.sendCustomEvent(str, str2, str3, null, castMonitor.browseId);
    }

    public void sendDlnaBrowseError(int i, String str, HashMap<String, String> map) throws JSONException {
        HashMap map2 = new HashMap();
        map2.put("error_code", String.valueOf(i));
        map2.put("error_desc", str);
        if (map != null) {
            map2.putAll(map);
        }
        HashMap map3 = new HashMap();
        map3.put("browse_id", this.mMonitor.browseId);
        this.mMonitor.sendSourceEvent("bddlna_browse_error", map2, map3, "");
    }

    public void trackSsdpErrorEvent(String str, int i, String str2) throws JSONException {
        HashMap map = new HashMap();
        map.put("error_code", String.valueOf(i));
        map.put(PushMessageHelper.ERROR_MESSAGE, str2);
        HashMap map2 = new HashMap();
        map2.put("browse_id", this.mMonitor.browseId);
        this.mMonitor.sendSourceEvent(str, map, map2, "");
    }

    public void trackBDDLNAParseUrlFailureInfo(String str, String str2, String str3, String str4) {
        HashMap map = new HashMap();
        map.put("type", str);
        HashMap map2 = new HashMap();
        map2.put("url", str2);
        map2.put("http_connection_error_message", str3);
        map2.put("http_request_error_message", str4);
        this.mMonitor.sendSourceEvent("bddlna_parse_url_failure_info", map, map2, "");
    }
}
