package X;

import android.text.TextUtils;
import com.bytedance.android.live.performance.api.IPerfToolsService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.1I3i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2381231I3i {
    public static final IPerfToolsService LIZ;
    public static final HashMap<String, C2381241I3j> LIZIZ = new HashMap<>();
    public static final HashMap<Integer, List<String>> LIZJ;
    public static final List<Integer> LIZLLL;
    public static boolean LJ;
    public static boolean LJFF;
    public static final List<String> LJI;
    public static final HashMap<Integer, C1804940wxd> LJII;

    public static boolean LJIIIIZZ() {
        String strLJI = LJI("data_current_user_id");
        String strLJI2 = LJI("data_current_room_user_id");
        if (strLJI != null && strLJI.equals(strLJI2)) {
            return false;
        }
        return true;
    }

    public static void LIZIZ() {
        Iterator<Map.Entry<String, C2381241I3j>> it;
        C2381241I3j value;
        Set<Map.Entry<String, C2381241I3j>> setEntrySet = LIZIZ.entrySet();
        if (setEntrySet == null || (it = setEntrySet.iterator()) == null) {
            return;
        }
        while (it.hasNext()) {
            Map.Entry<String, C2381241I3j> next = it.next();
            if (next != null && (value = next.getValue()) != null && value.LIZLLL == 2) {
                it.remove();
            }
        }
    }

    static {
        HashMap<Integer, List<String>> map = new HashMap<>();
        LIZJ = map;
        LIZLLL = new ArrayList();
        LJ = true;
        LJFF = true;
        LJI = new ArrayList();
        LJII = new HashMap<>();
        LIZ = (IPerfToolsService) ServiceManager.getService(IPerfToolsService.class);
        map.put(0, Arrays.asList("data_host_version_code", "data_host_update_version_code", "data_push_client_sdk_version", "data_player_sdk_version", "data_live_sdk_version", "data_current_device_id", "data_current_user_id", "data_channel_id", "data_effect_sdk_version", "data_live_core_version", "data_android_release", "data_device_model", "data_device_brand", "data_device_score"));
        map.put(9, IPerfToolsService.baseAudienceInfo);
        map.put(10, IPerfToolsService.baseBroadcastInfo);
        map.put(11, Arrays.asList("data_channel_id", "data_inviter_established_time", "data_invitee_established_time", "data_end_to_end_delay", "data_mix_type"));
        map.put(12, Arrays.asList("data_channel_id", "data_inviter_established_time", "data_invitee_established_time", "data_end_to_end_delay", "data_mix_type"));
        map.put(13, Arrays.asList(LJ("gift_effect", "data_cpu_rate"), LJ("gift_effect", "data_cpu_speed"), LJ("gift_effect", "data_temperature"), LJ("gift_effect", "data_cpu_rate")));
        map.put(14, Arrays.asList("data_push_client_bitrate", "data_push_client_fps", LJ("ktv", "data_http_rtt")));
        map.put(4, Arrays.asList("surface_render_enabled", "data_pull_cdn_ip", "data_play_url", "data_stream_id"));
    }

    public static String LJI(String str) {
        C2381241I3j c2381241I3j;
        if (!TextUtils.isEmpty(str)) {
            HashMap<String, C2381241I3j> map = LIZIZ;
            if (map.containsKey(str) && (c2381241I3j = map.get(str)) != null && c2381241I3j.LIZLLL == 0) {
                return c2381241I3j.LIZ;
            }
        }
        return "";
    }

    public static boolean LJIIIZ(int i) {
        try {
            return TextUtils.isEmpty(LJII(i).get("data_performance_type"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.pe.ut.dat65", "not1con11spe3perty", "java/lang/Exception", ProfileManager.VERSION);
            return true;
        }
    }

    public static boolean LIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Iterator it = ((ArrayList) LIZLLL).iterator();
        while (it.hasNext()) {
            List<String> list = LIZJ.get(it.next());
            if (list != null && !list.isEmpty() && list.contains(str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:4:0x000b A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZLLL(java.lang.String r2) {
        /*
            r2.getClass()
            int r0 = r2.hashCode()
            r1 = -1
            switch(r0) {
                case -1828284544: goto L28;
                case 106541: goto L17;
                case 1194522754: goto Lc;
                default: goto Lb;
            }
        Lb:
            return r1
        Lc:
            java.lang.String r0 = "link_mic"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Lb
            r1 = 11
            return r1
        L17:
            java.lang.String r0 = "ktv"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Lb
            boolean r0 = LJIIIIZZ()
            if (r0 != 0) goto Lb
            r1 = 14
            return r1
        L28:
            java.lang.String r0 = "gift_effect"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Lb
            r1 = 13
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2381231I3i.LIZLLL(java.lang.String):int");
    }

    public static List<C2243731Cl6> LJFF(int i) {
        List<String> list;
        List<String> list2;
        C2381241I3j c2381241I3j;
        if (i == 2) {
            ArrayList arrayList = new ArrayList();
            Iterator it = ((ArrayList) LIZLLL).iterator();
            while (it.hasNext()) {
                Object next = it.next();
                HashMap<Integer, List<String>> map = LIZJ;
                if (map.containsKey(next) && (list2 = map.get(next)) != null && !list2.isEmpty()) {
                    for (String str : list2) {
                        HashMap<String, C2381241I3j> map2 = LIZIZ;
                        if (map2.containsKey(str) && (c2381241I3j = map2.get(str)) != null && c2381241I3j.LIZLLL == 0) {
                            C2243731Cl6 c2243731Cl6 = new C2243731Cl6();
                            c2243731Cl6.LIZ = str;
                            c2243731Cl6.LIZIZ = LIZJ(str);
                            c2243731Cl6.LIZJ = c2381241I3j.LIZ;
                            arrayList.add(c2243731Cl6);
                        }
                    }
                }
            }
            return arrayList;
        }
        LinkedList linkedList = new LinkedList();
        if (i == 1) {
            if (LJIIIIZZ()) {
                i = 9;
            } else {
                i = 10;
            }
        }
        HashMap<Integer, List<String>> map3 = LIZJ;
        if (map3.containsKey(Integer.valueOf(i)) && (list = map3.get(Integer.valueOf(i))) != null && !list.isEmpty()) {
            for (String str2 : list) {
                C2243731Cl6 c2243731Cl62 = new C2243731Cl6();
                c2243731Cl62.LIZ = str2;
                c2243731Cl62.LIZIZ = LIZJ(str2);
                c2243731Cl62.LIZJ = LJI(str2);
                linkedList.add(c2243731Cl62);
            }
        }
        return linkedList;
    }

    public static HashMap<String, String> LJII(int i) {
        String strLJJIII;
        String str;
        HashMap<String, String> map = new HashMap<>();
        switch (i) {
            case 1000:
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a9d4);
                str = "data_cpu_rate";
                break;
            case 1001:
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a9d6);
                str = "data_cpu_speed";
                break;
            case 1002:
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a9e7);
                str = "data_gpu_used";
                break;
            case 1003:
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11aa03);
                str = "data_pss_total";
                break;
            case 1004:
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a9e8);
                str = "data_graphics";
                break;
            case 1005:
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a9f0);
                str = "data_java_heap_summary";
                break;
            case 1006:
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a9fb);
                str = "data_native_heap_summary";
                break;
            case 1007:
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a9d3);
                str = "data_code_summary";
                break;
            case 1008:
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11aa17);
                str = "data_stack_summary";
                break;
            case 1009:
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11aa02);
                str = "data_private_other_summary";
                break;
            case 1010:
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11aa1d);
                str = "data_private_system_summary";
                break;
            case 1011:
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a9cc);
                str = "data_battery_health";
                break;
            case 1012:
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a9cb);
                str = "data_current";
                break;
            case 1013:
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a9cd);
                str = "data_temperature";
                break;
            case 1014:
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a9e6);
                str = "data_game_render_fps";
                break;
            case 1015:
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11aa01);
                str = "data_preview_fps";
                break;
            case 1016:
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11aa10);
                str = "data_avg_fps";
                break;
            case 1017:
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11aa06);
                str = "data_pull_download_speed";
                break;
            case 1018:
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a9eb);
                str = "data_http_rtt";
                break;
            case 1019:
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a9fc);
                str = "data_network_frequency";
                break;
            case 1020:
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a9fd);
                str = "data_network_status";
                break;
            default:
                strLJJIII = "";
                str = "";
                break;
        }
        map.put("data_performance_title", strLJJIII);
        map.put("data_performance_type", str);
        return map;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /* JADX WARN: Removed duplicated region for block: B:244:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x03d8  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x03dd  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x041d  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x0425  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x042d  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0435  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x043d  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0445  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x0455  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x045d  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x0462  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x046a  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0472  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x047a  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x0482  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x048a  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x0492  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x049a  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x04a2  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x04aa  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x04b2  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x04ba  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x04c2  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x04ca  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x04d2  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x04da  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x04e2  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x04ea  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x04f2  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x04fa  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x0502  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x050a  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x0512  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x051a  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x0522  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x052a  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x0532  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x053a  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x0542  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZJ(java.lang.String r4) {
        /*
            Method dump skipped, instructions count: 1822
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2381231I3i.LIZJ(java.lang.String):java.lang.String");
    }

    public static String LJ(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("@");
            sb.append(str2);
            return StringBuilderCache.release(sb);
        }
        return "";
    }

    public static void LJIIJ(String str, boolean z) {
        int iLIZLLL;
        if (TextUtils.isEmpty(str) || (iLIZLLL = LIZLLL(str)) < 0) {
            return;
        }
        if (z) {
            List<Integer> list = LIZLLL;
            if (!((ArrayList) list).contains(Integer.valueOf(iLIZLLL))) {
                ((ArrayList) list).add(Integer.valueOf(iLIZLLL));
                return;
            }
            return;
        }
        List<Integer> list2 = LIZLLL;
        if (!((ArrayList) list2).contains(Integer.valueOf(iLIZLLL))) {
            return;
        }
        ((ArrayList) list2).remove(Integer.valueOf(iLIZLLL));
    }
}
