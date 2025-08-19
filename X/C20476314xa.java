package X;

import android.app.Activity;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.time.TimeManager;
import com.bytedance.ug.sdk.luckydog.api.util.LuckyDogEventHelper;
import com.bytedance.ug.sdk.luckydog.api.util.SharePrefHelper;
import com.bytedance.ug.sdk.luckydog.api.util.ToastUtil;
import com.bytedance.ug.sdk.luckyhost.api.api.countTimer.LuckyCounterTaskStatus;
import com.bytedance.ug.sdk.luckyhost.api.api.countTimer.LuckyCounterTimerStatus;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK;
import com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.14xa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20476314xa extends EmptyLifecycleCallback implements InterfaceC20479214y3 {
    public boolean a;
    public final String b;
    public final C20473914xC c;
    public final C20476814xf d;
    public final String e;
    public final JSONObject f;

    @Override // X.InterfaceC20479214y3
    public final void LJIIIIZZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onTaskCounterChange count = ");
        sb.append(1);
        LuckyDogLogger.i("LuckyCounterReportWrapper", StringBuilderCache.release(sb));
        if (str != null && str.length() != 0) {
            C20473214x5.c.LJJIIJ(this.c.LIZLLL(), new JSONArray().put(str), "cache_unique_ids");
        }
        LJIJ(true, true, LuckyCounterTimerStatus.TIMER_DONE);
    }

    @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback, com.bytedance.ug.sdk.tools.lifecycle.callback.AppStatusCallback
    public final void onEnterBackground(Activity activity) {
        super.onEnterBackground(activity);
        if (!this.c.LJFF() && !this.c.LJIIIIZZ()) {
            C20473214x5 c20473214x5 = C20473214x5.c;
            String strLIZLLL = this.c.LIZLLL();
            c20473214x5.getClass();
            JSONArray jSONArrayLJIJJ = C20473214x5.LJIJJ(strLIZLLL, "cache_count_interval");
            if (jSONArrayLJIJJ != null && jSONArrayLJIJJ.length() > 0) {
                LJIJ(false, false, LuckyCounterTimerStatus.TIMER_SUPPLEMENT);
                return;
            }
            return;
        }
        LifecycleSDK.unRegisterAppLifecycleCallback(this);
    }

    public final void LJIJ(final boolean z, final boolean z2, final LuckyCounterTimerStatus luckyCounterTimerStatus) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("report count = ");
        sb.append(1);
        LuckyDogLogger.i("LuckyCounterReportWrapper", StringBuilderCache.release(sb));
        TimeManager timeManagerInst = TimeManager.inst();
        Intrinsics.checkExpressionValueIsNotNull(timeManagerInst, "TimeManager.inst()");
        long currentTimeStamp = timeManagerInst.getCurrentTimeStamp();
        if (currentTimeStamp == 0) {
            currentTimeStamp = System.currentTimeMillis();
        }
        C20473214x5 c20473214x5 = C20473214x5.c;
        String strLIZLLL = this.c.LIZLLL();
        c20473214x5.getClass();
        JSONArray jSONArrayLJIJJ = C20473214x5.LJIJJ(strLIZLLL, "cache_count_interval");
        C20473214x5.LJJI(1, currentTimeStamp, new InterfaceC20472814x1() { // from class: X.14xb
            @Override // X.InterfaceC20472814x1
            public final void LIZIZ(C20309314Sa c20309314Sa) throws JSONException {
                LuckyDogLogger.i("LuckyCounterReportWrapper", "report onSuccess");
                this.LIZ.c.LJIIJJI(c20309314Sa.LIZIZ());
                this.LIZ.c.LJIIJ(c20309314Sa.LIZ());
                this.LIZ.d.LIZJ(luckyCounterTimerStatus);
                String strLIZLLL2 = this.LIZ.c.LIZLLL();
                if (strLIZLLL2 != null) {
                    C20473214x5.c.LJIJ(strLIZLLL2);
                }
                String strOptString = this.LIZ.f.optString("activity_id");
                if (c20309314Sa.LIZIZ()) {
                    C20476314xa c20476314xa = this.LIZ;
                    LuckyDogEventHelper.LIZLLL("done_fail", "token_expire", c20476314xa.b, c20476314xa.c.LIZLLL(), this.LIZ.e, strOptString);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("STATUS_TYPE = done_fail, MSG = token_expire, token = ");
                    sb2.append(this.LIZ.b);
                    sb2.append(", taskKey = ");
                    sb2.append(this.LIZ.c.LIZLLL());
                    sb2.append(", taskTag = ");
                    sb2.append(this.LIZ.e);
                    sb2.append(", activityId = ");
                    sb2.append(strOptString);
                    LuckyDogLogger.i("LuckyCounterReportWrapper", StringBuilderCache.release(sb2));
                    InterfaceC20477814xp interfaceC20477814xp = (InterfaceC20477814xp) C1127650fLE.LIZ(InterfaceC20477814xp.class);
                    if (interfaceC20477814xp != null) {
                        interfaceC20477814xp.LIZ(this.LIZ.b, LuckyCounterTaskStatus.TASK_STATUS_EXPIRED);
                        return;
                    }
                    return;
                }
                if (c20309314Sa.LIZLLL()) {
                    InterfaceC20477814xp interfaceC20477814xp2 = (InterfaceC20477814xp) C1127650fLE.LIZ(InterfaceC20477814xp.class);
                    if (interfaceC20477814xp2 != null) {
                        interfaceC20477814xp2.LIZ(this.LIZ.b, LuckyCounterTaskStatus.TASK_STATUS_COMPLETE);
                    }
                    C20476314xa c20476314xa2 = this.LIZ;
                    LuckyDogEventHelper.LIZLLL("done_success", "done_success", c20476314xa2.b, c20476314xa2.c.LIZLLL(), this.LIZ.e, strOptString);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("STATUS_TYPE = done_success, MSG = done_success, token = ");
                    sb3.append(this.LIZ.b);
                    sb3.append(", taskKey = ");
                    sb3.append(this.LIZ.c.LIZLLL());
                    sb3.append(", taskTag = ");
                    sb3.append(this.LIZ.e);
                    sb3.append(", activityId = ");
                    sb3.append(strOptString);
                    LuckyDogLogger.i("LuckyCounterReportWrapper", StringBuilderCache.release(sb3));
                }
            }

            @Override // X.InterfaceC20472814x1
            public final void LIZ(int i, String str, JSONObject jSONObject) {
                LuckyDogLogger.i("LuckyCounterReportWrapper", "report onFail");
                this.LIZ.d.LIZJ(luckyCounterTimerStatus);
                if (i == 19000 && str != null && str.length() != 0) {
                    C20473214x5.c.LJIJ(str);
                    return;
                }
                C20476314xa c20476314xa = this.LIZ;
                if (!c20476314xa.a && z2) {
                    C20473214x5.c.LJJIIJ(c20476314xa.c.LIZLLL(), new JSONArray().put(jSONObject), "cache_count_interval");
                    JSONArray jSONArrayLJIJJ2 = C20473214x5.LJIJJ(this.LIZ.c.LIZLLL(), "cache_count_interval");
                    if (jSONArrayLJIJJ2 != null && jSONArrayLJIJJ2.length() + this.LIZ.c.LIZ() >= this.LIZ.c.LJIIIZ()) {
                        LuckyDogLogger.i("LuckyCounterReportWrapper", "上报失败, 且为最后一次");
                        C20476314xa c20476314xa2 = this.LIZ;
                        c20476314xa2.a = true;
                        C20476814xf c20476814xf = c20476314xa2.d;
                        LuckyCounterTaskStatus luckyCounterTaskStatus = LuckyCounterTaskStatus.TASK_STATUS_ACK_FAILED;
                        Iterator<InterfaceC20476514xc> it = c20476814xf.LIZ.iterator();
                        while (it.hasNext()) {
                            it.next().LJ(luckyCounterTaskStatus);
                        }
                    }
                    Context appContext = LuckyDogApiConfigManager.INSTANCE.getAppContext();
                    if (appContext != null && z) {
                        ToastUtil.showToast(appContext, "网络异常请稍后重试");
                    }
                }
            }
        }, this.b, this.c.LIZLLL(), jSONArrayLJIJJ, z2, false);
    }

    public C20476314xa(String str, C20473914xC c20473914xC, C20476814xf c20476814xf, String str2, JSONObject jSONObject) throws JSONException {
        this.b = str;
        this.c = c20473914xC;
        this.d = c20476814xf;
        this.e = str2;
        this.f = jSONObject;
        LifecycleSDK.registerAppLifecycleCallback(this);
        JSONObject jSONObject2 = new JSONObject();
        long jLJ = c20473914xC.LJ();
        C20473214x5 c20473214x5 = C20473214x5.c;
        String strLIZLLL = c20473914xC.LIZLLL();
        c20473214x5.getClass();
        jSONObject2.put("cache_count_interval", C20473214x5.LJIJJ(strLIZLLL, "cache_count_interval"));
        jSONObject2.put("cache_unique_ids", C20473214x5.LJIJJ(c20473914xC.LIZLLL(), "cache_unique_ids"));
        jSONObject2.put("expire_at", jLJ);
        String strLIZLLL2 = c20473914xC.LIZLLL();
        if (strLIZLLL2 != null) {
            SharePrefHelper sharePrefHelper = SharePrefHelper.getInstance();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("lucky_cache_count_");
            sb.append(strLIZLLL2);
            sharePrefHelper.setPref(StringBuilderCache.release(sb), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
            String pref = SharePrefHelper.getInstance().getPref("lucky_cache_keys", "");
            if (pref != null && pref.length() != 0) {
                List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) StringsKt__StringsKt.split$default((CharSequence) pref, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null));
                if (!mutableList.contains(strLIZLLL2)) {
                    mutableList.add(strLIZLLL2);
                    SharePrefHelper.getInstance().setPref("lucky_cache_keys", CollectionsKt___CollectionsKt.joinToString$default(mutableList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                }
            } else {
                SharePrefHelper.getInstance().setPref("lucky_cache_keys", strLIZLLL2);
            }
        }
        synchronized (c20476814xf) {
            if (!c20476814xf.LIZJ.contains(this)) {
                c20476814xf.LIZJ.add(this);
            }
        }
    }
}
