package X;

import android.text.TextUtils;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.core.utils.JsonUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;

/* renamed from: X.02Tz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C637602Tz {
    public static final Keva LIZ = Keva.getRepo("common_card_params_record");

    @JvmStatic
    public static final long LIZIZ(Integer num, String str, boolean z) {
        String str2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(num);
        String strRelease = StringBuilderCache.release(sb);
        long j = 0;
        if (num != null) {
            num.intValue();
            Keva keva = LIZ;
            if (keva != null) {
                j = keva.getLong(strRelease, 0L);
            }
            if (jCurrentTimeMillis - j > 86400000 && keva != null) {
                keva.erase(strRelease);
            }
            if (z && keva != null) {
                keva.storeLong(strRelease, jCurrentTimeMillis);
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        if (z) {
            str2 = "put";
        } else {
            str2 = FetchV3Method.METHOD_GET;
        }
        sb2.append(str2);
        sb2.append(" CardLastShowTime ");
        sb2.append(j);
        sb2.append(" in keva");
        ALogger.d("RecordCardParamsHelper", StringBuilderCache.release(sb2));
        return j;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00cb A[Catch: Exception -> 0x00f5, TryCatch #0 {Exception -> 0x00f5, blocks: (B:15:0x0050, B:18:0x005d, B:20:0x0063, B:31:0x00b4, B:34:0x00cb, B:36:0x00cf, B:37:0x00e2, B:39:0x00e6), top: B:53:0x0050 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x012c  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int LIZ(java.lang.Integer r21, java.lang.String r22, boolean r23) {
        /*
            Method dump skipped, instructions count: 335
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C637602Tz.LIZ(java.lang.Integer, java.lang.String, boolean):int");
    }

    @JvmStatic
    public static final boolean LIZJ(String str, Integer num, String str2, boolean z) {
        String string;
        String str3;
        Set<Map.Entry<String, Pair<Object, Long>>> setEntrySet;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        sb.append(num);
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        Keva keva = LIZ;
        if (keva != null) {
            string = keva.getString("is_same_anchor_info", "");
        } else {
            string = null;
        }
        C02U0 c02u0 = (C02U0) JsonUtil.parse(string, C02U0.class);
        if (c02u0 == null) {
            c02u0 = new C02U0();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            if (Math.abs(jCurrentTimeMillis - c02u0.LIZ) > 86400000) {
                c02u0.LIZIZ = new HashMap<>();
            }
            HashMap<String, Pair<Object, Long>> map = c02u0.LIZIZ;
            c02u0.LIZ = jCurrentTimeMillis;
            if (map != null && (setEntrySet = map.entrySet()) != null) {
                Iterator<Map.Entry<String, Pair<Object, Long>>> it = setEntrySet.iterator();
                while (it != null && it.hasNext()) {
                    Map.Entry<String, Pair<Object, Long>> next = it.next();
                    if (Math.abs(jCurrentTimeMillis - next.getValue().getSecond().longValue()) > 86400000) {
                        it.remove();
                    } else if (TextUtils.equals(strRelease, next.getKey())) {
                        return true;
                    }
                }
            }
            if (z) {
                if (map != null) {
                    map.put(strRelease, new Pair<>(strRelease, Long.valueOf(jCurrentTimeMillis)));
                }
                Keva keva2 = LIZ;
                if (keva2 != null) {
                    keva2.storeString("is_same_anchor_info", GsonHelper.get().toJson(c02u0));
                    return false;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.mes3.bu.uti.rec61", "gorpuissamanci", "java/lang/Exception", ProfileManager.VERSION);
            SafetyGuard.ensureNotReachHere(e, (String) null);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("error ");
            if (z) {
                str3 = "put";
            } else {
                str3 = FetchV3Method.METHOD_GET;
            }
            sb2.append(str3);
            sb2.append(" card ");
            sb2.append(num);
            sb2.append(" IsSameAnchorInfo in keva");
            ALogger.e("RecordCardParamsHelper", StringBuilderCache.release(sb2));
        }
        return false;
    }
}
