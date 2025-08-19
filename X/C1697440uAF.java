package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.exp.PlayletIAASendKeySettings;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.playlet.mob.MobTrackerChain;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0uAF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1697440uAF {
    public final String LIZ;
    public final Aweme LIZIZ;
    public final List<String> LIZJ;
    public final List<String> LIZLLL;
    public String LJ;

    public final Map<String, Object> LIZJ() {
        Map<String, Object> mutableMap = MapsKt__MapsKt.toMutableMap(MobTrackerChain.Companion.LJFF(this.LIZ, "send_data", this.LIZIZ, false, 24));
        if (mutableMap != null) {
            mutableMap.put("ce_unique_key", LIZLLL());
            return mutableMap;
        }
        return null;
    }

    public final String LIZLLL() {
        String str = this.LJ;
        if (str == null || str.length() == 0) {
            String curUserId = AccountProxyService.userService().getCurUserId();
            String deviceId = DeviceRegisterManager.getDeviceId();
            long jCurrentTimeMillis = System.currentTimeMillis();
            int iNextInt = Random.Default.nextInt(100);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(deviceId);
            sb.append('_');
            sb.append(curUserId);
            sb.append('_');
            sb.append(jCurrentTimeMillis);
            sb.append('_');
            sb.append(iNextInt);
            this.LJ = StringBuilderCache.release(sb);
        }
        return this.LJ;
    }

    public final Map<String, Object> LIZIZ() {
        Object objCreateFailure;
        long jLongValue;
        Object objValueOf;
        Map<String, Object> mapLIZJ = LIZJ();
        LinkedHashMap linkedHashMap = null;
        if (mapLIZJ != null) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(mapLIZJ.size()));
            Iterator<T> it = mapLIZJ.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Object key = entry.getKey();
                if (this.LIZJ.contains(entry.getKey())) {
                    try {
                        objCreateFailure = StringsKt__StringNumberConversionsKt.toLongOrNull(entry.getValue().toString());
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pay.basement.StreamData", "getEncourageSendParams", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = null;
                    }
                    Long l = (Long) objCreateFailure;
                    if (l != null) {
                        jLongValue = l.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    objValueOf = Long.valueOf(jLongValue);
                } else {
                    objValueOf = entry.getValue();
                }
                linkedHashMap2.put(key, objValueOf);
            }
            linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                if (this.LIZLLL.contains(entry2.getKey())) {
                    linkedHashMap.put(entry2.getKey(), entry2.getValue());
                }
            }
        }
        return linkedHashMap;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, java.lang.Object> LIZ(X.C1691750u14 r11) {
        /*
            Method dump skipped, instructions count: 428
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1697440uAF.LIZ(X.0u14):java.util.Map");
    }

    public C1697440uAF(String eventType, Aweme aweme) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.LIZ = eventType;
        this.LIZIZ = aweme;
        this.LIZJ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"playlet_id", "from_group_id", "enter_timestamp", "series_detail_source_episode", "playlet_item_id", "playlet_author_id", "playlet_origin_ad_id"});
        List<String> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf("episode_rank", "enter_timestamp", "from_group_id", "playlet_id", "ce_current_group_id", "from_group_material_type", "enter_from", "previous_page", "innerplay_enter_method", "first_page", "ce_unique_key", "native_playlet_trigger_reqid", "native_playlet_trigger_cid", "playlet_origin_ad_id");
        listMutableListOf.addAll((List) PlayletIAASendKeySettings.LIZIZ.getValue());
        this.LIZLLL = listMutableListOf;
        this.LJ = "";
    }
}
