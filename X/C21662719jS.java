package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* renamed from: X.19jS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21662719jS implements C0H2H {
    public final /* synthetic */ C21665019jp LIZ;

    @Override // X.C0H2H
    public final Object fetch() {
        String strRelease;
        String strRelease2;
        String strRelease3;
        String str;
        if (this.LIZ.LJ.getLong("app_log_last_config_time", 0L) <= 0) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject.put("appId", this.LIZ.LJIILIIL.LJIIIIZZ);
            long j = this.LIZ.LJ.getLong("session_interval", 0L);
            String strRelease4 = "--";
            if (j <= 0) {
                strRelease = "--";
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(j);
                sb.append("ms");
                strRelease = StringBuilderCache.release(sb);
            }
            jSONObject2.put("后台会话时长", strRelease);
            long j2 = this.LIZ.LJ.getLong("batch_event_interval", 0L);
            if (j2 <= 0) {
                strRelease2 = "--";
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(j2);
                sb2.append("ms");
                strRelease2 = StringBuilderCache.release(sb2);
            }
            jSONObject2.put("事件上报周期", strRelease2);
            long j3 = this.LIZ.LJ.getLong("abtest_fetch_interval", 0L);
            if (j3 <= 0) {
                strRelease3 = "--";
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(j3);
                sb3.append("ms");
                strRelease3 = StringBuilderCache.release(sb3);
            }
            jSONObject2.put("AB实验更新周期", strRelease3);
            jSONObject2.put("全埋点", this.LIZ.LJ.getBoolean("bav_log_collect", false));
            jSONObject2.put("AB实验", this.LIZ.LJ.getBoolean("bav_ab_config", false));
            jSONObject2.put("实时埋点事件", this.LIZ.LJ.getString("real_time_events", "[]"));
            jSONObject2.put("禁止采集手机详情", this.LIZ.LJ.getBoolean("forbid_report_phone_detail_info", false));
            long j4 = this.LIZ.LJ.getLong("fetch_interval", 0L);
            if (j4 > 0) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(j4);
                sb4.append("ms");
                strRelease4 = StringBuilderCache.release(sb4);
            }
            jSONObject2.put("服务端配置更新周期", strRelease4);
            int i = this.LIZ.LJ.getInt("content_encode_method", 0);
            boolean z = true;
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        str = "UNKNOWN";
                    } else {
                        str = "ZSTD+DICT";
                    }
                } else {
                    str = "ZSTD";
                }
            } else {
                str = "GZIP";
            }
            jSONObject2.put("日志压缩方式", str);
            jSONObject2.put("LogBack配置", this.LIZ.LJ.getString("log_back", ""));
            if (this.LIZ.LJ.getLong("max_pack_size", 0L) <= 0) {
                z = false;
            }
            jSONObject2.put("包大小限制", z);
            jSONObject2.put("包最大体积", this.LIZ.LJ.getLong("max_pack_size", 0L));
            jSONObject2.put("忽略分级", this.LIZ.LJ.getBoolean("ignore_event_priority", false));
            jSONObject.put("config", jSONObject2);
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.app1.man.ConfigManager$3", "fet", "java/lang/Throwable", ProfileManager.VERSION);
            return jSONObject;
        }
    }

    public C21662719jS(C21665019jp c21665019jp) {
        this.LIZ = c21665019jp;
    }
}
