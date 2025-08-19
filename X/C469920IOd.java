package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.bytedance.vcloud.strategy.IAppService;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0IOd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C469920IOd implements IAppService {
    public final WeakReference<C0IOS> LIZ;

    public C469920IOd(C0IOS c0ios) {
        this.LIZ = new WeakReference<>(c0ios);
    }

    @Override // com.bytedance.vcloud.strategy.IAppService
    public final String getPortrait(String str, String str2) {
        C0IOS c0ios = this.LIZ.get();
        if (c0ios != null && c0ios.LIZJ != null) {
            HashMap map = new HashMap();
            map.put("type", "one");
            map.put("from", str);
            map.put("name", str2);
            HashMap map2 = (HashMap) ((C13LA) c0ios.LIZJ).LIZ(map);
            if (map2.containsKey(str2)) {
                return (String) map2.get(str2);
            }
            return "";
        }
        return null;
    }

    @Override // com.bytedance.vcloud.strategy.IAppService
    public final String getPortraits(String str, String str2) {
        C0IOS c0ios = this.LIZ.get();
        if (c0ios != null && c0ios.LIZJ != null) {
            HashMap map = new HashMap();
            map.put("type", "group");
            map.put("name", str2);
            map.put("from", str);
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(((C13LA) c0ios.LIZJ).LIZ(map)));
        }
        return null;
    }

    @Override // com.bytedance.vcloud.strategy.IAppService
    public final String getMediaPortrait(String str, String str2, String str3) {
        C0IOS c0ios = this.LIZ.get();
        if (c0ios != null && c0ios.LIZJ != null) {
            HashMap map = new HashMap();
            map.put("type", "one");
            map.put("name", str3);
            map.put("video_id", str2);
            map.put("from", str);
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(((C13LA) c0ios.LIZJ).LIZ(map)));
        }
        return null;
    }

    @Override // com.bytedance.vcloud.strategy.IAppService
    public final String getMediaPortraits(String str, String str2, String str3) {
        C0IOS c0ios = this.LIZ.get();
        if (c0ios != null && c0ios.LIZJ != null) {
            HashMap map = new HashMap();
            map.put("type", "group");
            map.put("name", str3);
            map.put("video_id", str2);
            map.put("from", str);
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(((C13LA) c0ios.LIZJ).LIZ(map)));
        }
        return null;
    }

    @Override // com.bytedance.vcloud.strategy.IAppService
    public final void addGroupConfig(String str, String str2, String str3) {
        C0IOS c0ios = this.LIZ.get();
        if (c0ios != null && c0ios.LIZJ != null) {
            ArrayList arrayList = new ArrayList();
            try {
                JSONArray jSONArray = new JSONArray(str3);
                for (int i = 0; i < jSONArray.length(); i++) {
                    arrayList.add(JSONArrayProtectorUtils.getString(jSONArray, i));
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.tt.str1.str57", "agrcon", "java/lang/Throwable", ProfileManager.VERSION);
            }
            HashMap map = new HashMap();
            map.put("from", str);
            map.put("name", str2);
            c0ios.LIZJ.getClass();
            C13LB c13lb = C469930IOe.LIZ;
            c13lb.getClass();
            if (!map.isEmpty() && !arrayList.isEmpty()) {
                String str4 = (String) map.get("from");
                String str5 = (String) map.get("name");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("addGroupConfig param from = ");
                sb.append(str4);
                sb.append(",name = ");
                sb.append(str5);
                C13LB.LIZIZ(StringBuilderCache.release(sb));
                if (!TextUtils.isEmpty(str4) && !TextUtils.isEmpty(str5)) {
                    ArrayList arrayList2 = new ArrayList(arrayList);
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        String str6 = (String) it.next();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("addGroupConfig group name = ");
                        sb2.append(str5);
                        sb2.append(",key = ");
                        sb2.append(str6);
                        C13LB.LIZIZ(StringBuilderCache.release(sb2));
                    }
                    if (c13lb.LIZ != null && "smart".equals(str4)) {
                        c13lb.LIZ.addGroupConfig(str5, arrayList2);
                        return;
                    } else {
                        if (UGCMonitor.TYPE_VIDEO.equals(str4)) {
                            ((HashMap) c13lb.LIZIZ).put(str5, arrayList2);
                            return;
                        }
                        return;
                    }
                }
                C13LB.LIZIZ("addGroupConfig param(form or name) is null");
                return;
            }
            C13LB.LIZIZ("addGroupConfig param is null");
        }
    }
}
