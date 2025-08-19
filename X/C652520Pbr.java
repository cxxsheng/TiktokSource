package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.ktv.common.util.MusicInfoError;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Pbr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C652520Pbr implements InterfaceC649400PSl {
    public static final C652520Pbr LIZ = new C652520Pbr();

    @Override // X.InterfaceC649400PSl
    public final void LIZLLL(MusicPanel musicPanel, String path, HashMap map) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
    }

    @Override // X.InterfaceC649400PSl
    public final void LJ(String keyword) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
    }

    @Override // X.InterfaceC649400PSl
    public final void LJII(MusicPanel musicPanel) {
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
    }

    @Override // X.InterfaceC649400PSl
    public final void LJIIIZ(KtvMusic ktvMusic, MusicInfoError errorInfo) {
        Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
    }

    public static void LJIIJJI(JSONObject extra) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(extra, "extra");
        C653580PdZ.G.getClass();
        Long l = C652510Pbq.LIZ().p;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        extra.put("session_id", jLongValue);
    }

    public final void LJIIL(JSONObject jSONObject) {
        String str;
        C653580PdZ.G.getClass();
        C653580PdZ c653580PdZLIZ = C652510Pbq.LIZ();
        Long l = c653580PdZLIZ.i.LIZIZ;
        if (l != null) {
            jSONObject.put("room_id", l.longValue());
        }
        Integer value = c653580PdZLIZ.dl1().getValue();
        if (value != null) {
            int iIntValue = value.intValue();
            if (iIntValue != 2) {
                if (iIntValue != 3) {
                    str = "";
                } else {
                    str = "record";
                }
            } else {
                str = "middle";
            }
            jSONObject.put("scene_id", str);
        }
    }

    public final void LJIILIIL(int i) {
        JSONObject jSONObject = new JSONObject();
        LJIIL(jSONObject);
        jSONObject.put("error_code", i);
        C0CKT c0ckt = C0CKT.LIZ;
        LinkMonitorData linkMonitorData = LinkMonitorData.BusinessSoloKtvEnterPracticePageResult;
        C0CKT.LJIJJLI(c0ckt, linkMonitorData, jSONObject, LiveTracingMonitor.EventModule.SOLO_KTV, 0, null, false, null, 120);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("api call fail:");
        sb.append(linkMonitorData.getEventTypeValue());
        sb.append(", extra:");
        sb.append(jSONObject);
        String strRelease = StringBuilderCache.release(sb);
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("SoloKtvFullLinkMonitor");
        sb2.append(" :");
        sb2.append(strRelease);
        sb2.append(", invoke class :");
        sb2.append(C652520Pbr.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
    }

    public final void LJIILJJIL(int i, String failReason) {
        Intrinsics.checkNotNullParameter(failReason, "failReason");
        JSONObject jSONObject = new JSONObject();
        LJIIL(jSONObject);
        jSONObject.put("error_code", i);
        jSONObject.put(MiPushCommandMessage.KEY_REASON, failReason);
        C0CKT c0ckt = C0CKT.LIZ;
        LinkMonitorData linkMonitorData = LinkMonitorData.BusinessSoloKtvExportFail;
        C0CKT.LJIJJLI(c0ckt, linkMonitorData, jSONObject, LiveTracingMonitor.EventModule.SOLO_KTV, 0, null, false, null, 120);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("api call fail:");
        sb.append(linkMonitorData.getEventTypeValue());
        sb.append(", extra:");
        sb.append(jSONObject);
        String strRelease = StringBuilderCache.release(sb);
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("SoloKtvFullLinkMonitor");
        sb2.append(" :");
        sb2.append(strRelease);
        sb2.append(", invoke class :");
        sb2.append(C652520Pbr.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
    }

    @Override // X.InterfaceC649400PSl
    public final void LIZ(long j, long j2, String url) throws JSONException {
        Intrinsics.checkNotNullParameter(url, "url");
        JSONObject jSONObject = new JSONObject();
        LJIIL(jSONObject);
        jSONObject.put("download_url", url);
        jSONObject.put("type", "lyric");
        jSONObject.put("resource_key", j);
        jSONObject.put("error_code", 0);
        jSONObject.put("duration", j2);
        C0CKT.LJIJJLI(C0CKT.LIZ, LinkMonitorData.BusinessSoloKtvDownloadResult, jSONObject, LiveTracingMonitor.EventModule.SOLO_KTV, 0, null, false, null, 120);
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SoloKtvFullLinkMonitor");
        sb.append(" :");
        sb.append("type: lyric download success");
        sb.append(", invoke class :");
        sb.append(C652520Pbr.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
    }

    public final void LJIILL(float f, float f2, long j) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        LJIIL(jSONObject);
        jSONObject.put("video_duration", j);
        jSONObject.put("duration", Float.valueOf(f));
        jSONObject.put("speed", Float.valueOf(f2));
        C0CKT c0ckt = C0CKT.LIZ;
        LinkMonitorData linkMonitorData = LinkMonitorData.BusinessSoloKtvExportSuccess;
        C0CKT.LJIJJLI(c0ckt, linkMonitorData, jSONObject, LiveTracingMonitor.EventModule.SOLO_KTV, 0, null, false, null, 120);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("api call success:");
        sb.append(linkMonitorData.getEventTypeValue());
        sb.append(", extra:");
        sb.append(jSONObject);
        String strRelease = StringBuilderCache.release(sb);
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("SoloKtvFullLinkMonitor");
        sb2.append(" :");
        sb2.append(strRelease);
        sb2.append(", invoke class :");
        sb2.append(C652520Pbr.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
    }

    @Override // X.InterfaceC649400PSl
    public final void LIZJ(long j, String page, Map extraParams) throws JSONException {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("page", page);
        jSONObject.put("duration", j);
        for (Map.Entry entry : extraParams.entrySet()) {
            jSONObject.put((String) entry.getKey(), entry.getValue());
        }
        LJIIL(jSONObject);
        LinkMonitorData data = LinkMonitorData.BusinessFirstFrameTime;
        Intrinsics.checkNotNullParameter(data, "data");
        LIZ.LJIIL(jSONObject);
        C0CKT.LJIJJLI(C0CKT.LIZ, data, jSONObject, LiveTracingMonitor.EventModule.SOLO_KTV, 0, null, false, null, 120);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("businessName:");
        sb.append(data.getEventTypeValue());
        sb.append(", extra:");
        sb.append(jSONObject);
        String strRelease = StringBuilderCache.release(sb);
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("SoloKtvFullLinkMonitor");
        sb2.append(" :");
        sb2.append(strRelease);
        sb2.append(", invoke class :");
        sb2.append(C652520Pbr.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
    }

    @Override // X.InterfaceC649400PSl
    public final void LJFF(int i, long j, String url, String errorMsg) throws JSONException {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        JSONObject jSONObject = new JSONObject();
        LJIIL(jSONObject);
        jSONObject.put("download_url", url);
        jSONObject.put("type", "lyric");
        jSONObject.put("resource_key", j);
        jSONObject.put("error_code", i);
        jSONObject.put(MiPushCommandMessage.KEY_REASON, errorMsg);
        C0CKT.LJIJJLI(C0CKT.LIZ, LinkMonitorData.BusinessSoloKtvDownloadResult, jSONObject, LiveTracingMonitor.EventModule.SOLO_KTV, 0, null, false, null, 120);
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SoloKtvFullLinkMonitor");
        sb.append(" :");
        sb.append("type: lyric download failed");
        sb.append(", invoke class :");
        sb.append(C652520Pbr.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC649400PSl
    public final void LJI(LinkMonitorData data, long j, Throwable th, JSONObject extra) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(extra, "extra");
        LJIIL(extra);
        C0CKT.LIZ.LJJ(data, LiveTracingMonitor.EventModule.SOLO_KTV, j, th, extra, false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("api call fail:");
        sb.append(data.getEventTypeValue());
        sb.append(", extra:");
        sb.append(extra);
        String strRelease = StringBuilderCache.release(sb);
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("SoloKtvFullLinkMonitor");
        sb2.append(" :");
        sb2.append(strRelease);
        sb2.append(", invoke class :");
        sb2.append(C652520Pbr.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
    }

    @Override // X.InterfaceC649400PSl
    public final void LJIIJ(LinkMonitorData data, long j, String logId, JSONObject extra) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(logId, "logId");
        Intrinsics.checkNotNullParameter(extra, "extra");
        LJIIL(extra);
        C0CKT.LJJIFFI(data, LiveTracingMonitor.EventModule.SOLO_KTV, j, logId, extra, 96);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("api call success:");
        sb.append(data.getEventTypeValue());
        sb.append(", extra:");
        sb.append(extra);
        String strRelease = StringBuilderCache.release(sb);
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("SoloKtvFullLinkMonitor");
        sb2.append(" :");
        sb2.append(strRelease);
        sb2.append(", invoke class :");
        sb2.append(C652520Pbr.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
    }

    @Override // X.InterfaceC649400PSl
    public final void LIZIZ(long j, MusicPanel musicPanel, String type, String downloadUrl) throws JSONException {
        String string;
        KtvMusic music;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
        JSONObject jSONObject = new JSONObject();
        LJIIL(jSONObject);
        jSONObject.put("type", type);
        jSONObject.put("download_url", downloadUrl);
        if (musicPanel == null || (music = musicPanel.getMusic()) == null || (string = Long.valueOf(music.LJIILIIL()).toString()) == null) {
            string = "";
        }
        jSONObject.put("resource_key", string);
        jSONObject.put("error_code", 0);
        jSONObject.put("duration", j);
        C0CKT.LJIJJLI(C0CKT.LIZ, LinkMonitorData.BusinessSoloKtvDownloadResult, jSONObject, LiveTracingMonitor.EventModule.SOLO_KTV, 0, null, false, null, 120);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("type: ");
        sb.append(type);
        sb.append(" download success");
        String strRelease = StringBuilderCache.release(sb);
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("SoloKtvFullLinkMonitor");
        sb2.append(" :");
        sb2.append(strRelease);
        sb2.append(", invoke class :");
        sb2.append(C652520Pbr.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
    }

    @Override // X.InterfaceC649400PSl
    public final void LJIIIIZZ(MusicPanel musicPanel, String type, String downloadUrl, int i, String errorMsg) {
        String string;
        KtvMusic music;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        JSONObject jSONObject = new JSONObject();
        LJIIL(jSONObject);
        jSONObject.put("download_url", downloadUrl);
        jSONObject.put("type", type);
        if (musicPanel == null || (music = musicPanel.getMusic()) == null || (string = Long.valueOf(music.LJIILIIL()).toString()) == null) {
            string = "";
        }
        jSONObject.put("resource_key", string);
        jSONObject.put("error_code", i);
        jSONObject.put(MiPushCommandMessage.KEY_REASON, errorMsg);
        C0CKT.LJIJJLI(C0CKT.LIZ, LinkMonitorData.BusinessSoloKtvDownloadResult, jSONObject, LiveTracingMonitor.EventModule.SOLO_KTV, 0, null, false, null, 120);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("type: ");
        sb.append(type);
        sb.append(" download failed");
        String strRelease = StringBuilderCache.release(sb);
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("SoloKtvFullLinkMonitor");
        sb2.append(" :");
        sb2.append(strRelease);
        sb2.append(", invoke class :");
        sb2.append(C652520Pbr.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
    }
}
