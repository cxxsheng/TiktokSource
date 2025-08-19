package com.byted.cast.mediacommon;

import android.os.Build;
import com.GlobalProxyLancet;
import com.byted.cast.common.CastMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class MediaMonitor {
    public static final Object mMonitorLock = new Object();
    public static ArrayList<CastMonitor> CastMonitors = new ArrayList<>();

    public static void addMonitor(CastMonitor castMonitor) {
        synchronized (mMonitorLock) {
            ArrayList<CastMonitor> arrayList = CastMonitors;
            if (arrayList != null) {
                Iterator<CastMonitor> it = arrayList.iterator();
                while (it.hasNext()) {
                    if (it.next() == castMonitor) {
                        return;
                    }
                }
                CastMonitors.add(castMonitor);
            }
        }
    }

    public static void removeMonitor(CastMonitor castMonitor) {
        synchronized (mMonitorLock) {
            ArrayList<CastMonitor> arrayList = CastMonitors;
            if (arrayList != null) {
                Iterator<CastMonitor> it = arrayList.iterator();
                while (it.hasNext()) {
                    CastMonitor next = it.next();
                    if (next == castMonitor) {
                        CastMonitors.remove(next);
                        return;
                    }
                }
            }
        }
    }

    public static void onSinkMonitor(String str, String str2) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FINGERPRINT:");
        sb.append(Build.FINGERPRINT);
        sb.append("\nandroid:");
        sb.append(Build.VERSION.SDK_INT);
        sb.append("\ncontent:");
        sb.append(str2);
        try {
            CastMonitor.getInstance().sendSinkEvent(str, StringBuilderCache.release(sb));
        } catch (NoClassDefFoundError unused) {
        }
    }

    public static void onMonitor(String str, String str2) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("finger", Build.FINGERPRINT);
            jSONObject.put("android", Build.VERSION.SDK_INT);
            jSONObject.put(MiPushMessage.KEY_CONTENT, str2);
            synchronized (mMonitorLock) {
                ArrayList<CastMonitor> arrayList = CastMonitors;
                if (arrayList != null) {
                    Iterator<CastMonitor> it = arrayList.iterator();
                    while (it.hasNext()) {
                        it.next().sendSourceEvent(str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    }
                }
            }
        } catch (NoClassDefFoundError unused) {
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public static void onSinkMonitor(String str, int i, String str2, String str3) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FINGERPRINT:");
        sb.append(Build.FINGERPRINT);
        sb.append("\nandroid:");
        sb.append(Build.VERSION.SDK_INT);
        sb.append("\ntype:");
        sb.append(i);
        sb.append("\nreason:");
        sb.append(str2);
        sb.append("\ntrace:");
        sb.append(str3);
        try {
            CastMonitor.getInstance().sendSinkEvent(str, StringBuilderCache.release(sb));
        } catch (NoClassDefFoundError unused) {
        }
    }

    public static void onMonitor(String str, int i, String str2, String str3) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("finger", Build.FINGERPRINT);
            jSONObject.put("android", Build.VERSION.SDK_INT);
            jSONObject.put("type", i);
            jSONObject.put(MiPushCommandMessage.KEY_REASON, str2);
            jSONObject.put("trace", str3);
            synchronized (mMonitorLock) {
                ArrayList<CastMonitor> arrayList = CastMonitors;
                if (arrayList != null) {
                    Iterator<CastMonitor> it = arrayList.iterator();
                    while (it.hasNext()) {
                        it.next().sendSourceEvent(str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    }
                }
            }
        } catch (NoClassDefFoundError unused) {
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }
}
