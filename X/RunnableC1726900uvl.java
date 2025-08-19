package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.abtest.ImGroupActivitySetting;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uvl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class RunnableC1726900uvl implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;

    public RunnableC1726900uvl(String str) {
        this.a = str;
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [X.0uvv] */
    @Override // java.lang.Runnable
    public final void run() {
        boolean zLJFF;
        int memberCount;
        String strLIZLLL;
        final String str = this.a;
        if (str != null) {
            if (!C1726890uvk.LIZIZ()) {
                IMLog.i("doActivityWorkInner !isActivityOpen()");
                return;
            }
            if (!C1726940uvp.LIZLLL(str)) {
                IMLog.i("doActivityWorkInner !isActivityGroup");
                return;
            }
            IMLog.i("doActivityWorkInner start");
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (!C1726890uvk.LIZIZ()) {
                IMLog.i("!isActivityOpen");
            } else {
                C1726920uvn c1726920uvnLIZ = C1726940uvp.LIZ(str);
                if (c1726920uvnLIZ == null || !c1726920uvnLIZ.LJ()) {
                    if (!C1726890uvk.LIZIZ()) {
                        IMLog.i("!isActivityOpen");
                    } else {
                        C1726920uvn c1726920uvnLIZ2 = C1726940uvp.LIZ(str);
                        if (c1726920uvnLIZ2 == null || !c1726920uvnLIZ2.LJII()) {
                            IMLog.i("doActivityWorkInner !isSendRoleNotice");
                            C1726890uvk.LJFF(str, ImGroupActivitySetting.LIZ().LIZIZ(), true);
                        }
                    }
                    C1726920uvn c1726920uvnLIZ3 = C1726940uvp.LIZ(str);
                    if (c1726920uvnLIZ3 != null) {
                        zLJFF = c1726920uvnLIZ3.LJFF();
                    } else {
                        zLJFF = false;
                    }
                    Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
                    if (conversationLJII != null) {
                        memberCount = conversationLJII.getMemberCount();
                    } else {
                        memberCount = 0;
                    }
                    if (zLJFF && memberCount >= ImGroupActivitySetting.LIZ().LJ()) {
                        IMLog.i("doActivityWorkInner matchCondition");
                        if (!C1726890uvk.LIZIZ()) {
                            IMLog.i("!isActivityOpen");
                        } else {
                            C1726920uvn c1726920uvnLIZ4 = C1726940uvp.LIZ(str);
                            if (c1726920uvnLIZ4 == null || !c1726920uvnLIZ4.LJ()) {
                                IMLog.i("doActivityWorkInner !isReportStatus");
                                final ?? r4 = new Callback() { // from class: X.0uvv
                                    @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
                                    public final void run(Object obj) {
                                        C1726890uvk.LJI(str);
                                    }
                                };
                                if (!C1726890uvk.LIZIZ()) {
                                    IMLog.i("!isActivityOpen");
                                } else if (!C1726940uvp.LIZLLL(str)) {
                                    IMLog.i("reportStatus !isActivityGroup");
                                } else if (C1726890uvk.LIZIZ && System.currentTimeMillis() - C1726890uvk.LIZJ < 2000) {
                                    IMLog.i("reportStatus isReportTask,filter");
                                } else {
                                    IMLog.i("reportStatus start");
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(C568800MCl.LIZJ());
                                    sb.append('_');
                                    sb.append(str);
                                    String strRelease = StringBuilderCache.release(sb);
                                    C1726920uvn c1726920uvnLIZ5 = C1726940uvp.LIZ(str);
                                    if (c1726920uvnLIZ5 != null) {
                                        strLIZLLL = c1726920uvnLIZ5.LIZLLL();
                                    } else {
                                        strLIZLLL = null;
                                    }
                                    HashMap map = new HashMap();
                                    map.put("token", strLIZLLL);
                                    map.put("unique_id", strRelease);
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("reportStatus token ");
                                    sb2.append(strLIZLLL);
                                    sb2.append(" uid ");
                                    sb2.append(strRelease);
                                    IMLog.i(StringBuilderCache.release(sb2));
                                    C1726890uvk.LIZIZ = true;
                                    C1726890uvk.LIZJ = System.currentTimeMillis();
                                    PlatformAbility.LIZIZ.getUg().LJIILIIL(map, new InterfaceC1120380f9V() { // from class: X.0uvt
                                        @Override // X.InterfaceC1120380f9V
                                        public final void LIZIZ(boolean z, Integer num, String str2) {
                                        }

                                        @Override // X.InterfaceC1120380f9V
                                        public final void LIZ(Integer num, final List list, final boolean z) {
                                            final Callback<Boolean> callback = r4;
                                            final String str2 = str;
                                            C470940ISb.LIZIZ(new Runnable() { // from class: X.0uvo
                                                public CallbackRunnable _d_p;

                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    Map<String, C1726920uvn> mapLIZ;
                                                    List<String> listLIZIZ;
                                                    StringBuilder sb3 = StringBuilderCache.get();
                                                    sb3.append("reportStatus uploadTaskResult ");
                                                    sb3.append(z);
                                                    IMLog.i(StringBuilderCache.release(sb3));
                                                    C1726890uvk.LIZIZ = false;
                                                    if (z) {
                                                        callback.run(Boolean.TRUE);
                                                        String str3 = str2;
                                                        List<String> list2 = list;
                                                        C1726920uvn c1726920uvnLIZ6 = C1726940uvp.LIZ(str3);
                                                        if (c1726920uvnLIZ6 != null && !c1726920uvnLIZ6.LJ()) {
                                                            c1726920uvnLIZ6.LJIIIZ();
                                                            if (C1748690vUu.LIZIZ(list2) && ((listLIZIZ = c1726920uvnLIZ6.LIZIZ()) == null || listLIZIZ.isEmpty())) {
                                                                StringBuilder sb4 = StringBuilderCache.get();
                                                                sb4.append("storeActivityReportedStatus save schema list ");
                                                                sb4.append(list2);
                                                                IMLog.i(StringBuilderCache.release(sb4));
                                                                ArrayList arrayList = new ArrayList();
                                                                Intrinsics.checkNotNull(list2);
                                                                arrayList.addAll(CollectionsKt___CollectionsKt.toMutableList((Collection) list2));
                                                                c1726920uvnLIZ6.LJIIJJI(arrayList);
                                                            }
                                                            C1726990uvu c1726990uvu = C1726940uvp.LIZ;
                                                            if (c1726990uvu != null && (mapLIZ = c1726990uvu.LIZ()) != null) {
                                                                mapLIZ.size();
                                                            }
                                                            C1726940uvp.LJ(str3);
                                                        }
                                                    }
                                                }
                                            });
                                        }
                                    });
                                }
                            }
                        }
                        IMLog.i("doActivityWorkInner has reportStatus");
                        C1726890uvk.LJI(str);
                    } else {
                        IMLog.i("doActivityWorkInner !isMatchCondition");
                    }
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("doActivityWorkInner finish, cost ");
                    sb3.append(jCurrentTimeMillis2 - jCurrentTimeMillis);
                    IMLog.i(StringBuilderCache.release(sb3));
                    return;
                }
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("doActivityWorkInner isFinishActivity,cost ");
            sb4.append(System.currentTimeMillis() - jCurrentTimeMillis);
            IMLog.i(StringBuilderCache.release(sb4));
        }
    }
}
