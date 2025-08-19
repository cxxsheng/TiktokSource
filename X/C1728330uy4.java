package X;

import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.im.core.model.Message;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.im.creama.PineappleTaskParams;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.task.core.api.IUploadCallback;
import com.ss.android.ugc.aweme.task.core.impl.TaskServiceImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uy4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1728330uy4 {
    public static final ConcurrentHashMap<String, PineappleTaskParams> LIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, Boolean> LIZIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, List<String>> LIZJ = new ConcurrentHashMap<>();
    public static volatile boolean LIZLLL;

    public static Keva LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("im_pfp_activity_repo");
        sb.append(AccountProxyService.userService().getCurUserId());
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(StringBuilderCache.release(sb), 1);
    }

    public static void LIZLLL() {
        String strLJIIJJI = GsonUtil.LJIIJJI(new C319200CWl(LIZ, LIZIZ, LIZJ));
        Keva kevaLIZIZ = LIZIZ();
        if (kevaLIZIZ != null) {
            kevaLIZIZ.storeString("im_pfp_activity_data_key", strLJIIJJI);
        }
    }

    public static void LIZJ(C319200CWl c319200CWl) {
        Map<String, PineappleTaskParams> mapLIZIZ;
        long jLongValue;
        if (c319200CWl != null && (mapLIZIZ = c319200CWl.LIZIZ()) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, PineappleTaskParams> entry : mapLIZIZ.entrySet()) {
                Long timeStamp = entry.getValue().getTimeStamp();
                if (timeStamp != null) {
                    jLongValue = timeStamp.longValue();
                } else {
                    jLongValue = 0;
                }
                if (jLongValue + 86400000 > System.currentTimeMillis()) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            c319200CWl.LIZLLL(MapsKt__MapsKt.toMutableMap(linkedHashMap));
        }
    }

    public static void LIZ(Message message) {
        String pineappleControlId;
        PineappleTaskParams pineappleTaskParams;
        final String pineappleControlId2;
        if (message.getMsgStatus() != 2) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("判断活动状态， msg.uuid = ");
        sb.append(message.getUuid());
        IMLog.i(StringBuilderCache.release(sb));
        ConcurrentHashMap<String, PineappleTaskParams> concurrentHashMap = LIZ;
        PineappleTaskParams pineappleTaskParams2 = concurrentHashMap.get(message.getUuid());
        if (pineappleTaskParams2 == null || !StringUtilKt.isNotNullOrEmpty(pineappleTaskParams2.getPineappleControlId()) || !StringUtilKt.isNotNullOrEmpty(pineappleTaskParams2.getPineappleTaskEnterFrom()) || !StringUtilKt.isNotNullOrEmpty(pineappleTaskParams2.getPineappleTaskToken()) || !StringUtilKt.isNotNullOrEmpty(pineappleTaskParams2.getPineappleTaskId()) || (pineappleControlId = pineappleTaskParams2.getPineappleControlId()) == null || !(!Intrinsics.areEqual(LIZIZ.get(pineappleControlId), Boolean.TRUE)) || (pineappleTaskParams = concurrentHashMap.get(message.getUuid())) == null) {
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("开始上报， msg.uuid = ");
        sb2.append(message.getUuid());
        IMLog.i(StringBuilderCache.release(sb2));
        String pineappleTaskToken = pineappleTaskParams.getPineappleTaskToken();
        if (pineappleTaskToken != null && (pineappleControlId2 = pineappleTaskParams.getPineappleControlId()) != null) {
            HashMap map = new HashMap();
            map.put("token", pineappleTaskToken);
            map.put("unique_id", Long.valueOf(System.currentTimeMillis()));
            if (Intrinsics.areEqual(LIZIZ.get(pineappleControlId2), Boolean.TRUE)) {
                IMLog.i("上报成功");
            } else {
                TaskServiceImpl.LJJII().LJJIFFI(map, new IUploadCallback() { // from class: X.0uy5
                    @Override // com.ss.android.ugc.aweme.task.core.api.IUploadCallback
                    public final void LIZ(Integer num, final List list, List list2, final boolean z) {
                        final String str = pineappleControlId2;
                        C470940ISb.LIZIZ(new Runnable() { // from class: X.0uy3
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                List<String> list3;
                                String str2;
                                if (z) {
                                    IMLog.i("上报成功");
                                    String str3 = str;
                                    C1728330uy4.LIZIZ.put(str3, Boolean.TRUE);
                                    List<String> list4 = C1728330uy4.LIZJ.get(str3);
                                    if (list4 != null) {
                                        Iterator<T> it = list4.iterator();
                                        while (it.hasNext()) {
                                            C1728330uy4.LIZ.remove(it.next());
                                        }
                                    }
                                    C1728330uy4.LIZJ.remove(str3);
                                    C1736950vBy c1736950vByLIZJ = C579310Mh4.LIZJ();
                                    Activity activityLIZ = C1728540uyP.LIZ();
                                    c1736950vByLIZJ.getClass();
                                    if (C1736950vBy.LJI(activityLIZ, false, false) && (list3 = list) != null && (str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) list3)) != null) {
                                        C1726060uuP.LIZJ(str2, "photo_task", "smart_router");
                                    }
                                    C1728330uy4.LIZLLL();
                                    return;
                                }
                                IMLog.i("上报失败");
                            }
                        });
                    }

                    @Override // com.ss.android.ugc.aweme.task.core.api.IUploadCallback
                    public final void uploadTaskResult2(boolean z, List<String> list, List<C1105170eky> list2, Integer num, String str) {
                        IUploadCallback.DefaultImpls.uploadTaskResult2(this, z, list, list2, num, str);
                    }
                }, "https://activity-ag.awemeughun.com", "/aweme/ug/task/do_action");
            }
        }
    }
}
