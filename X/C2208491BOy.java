package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.homepage.experiment.HpRenderReqWaitToken;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BOy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2208491BOy {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZIZ(int i, long j, boolean z) {
        String str;
        String str2;
        if (!((Boolean) HpRenderReqWaitToken.LIZIZ.getValue()).booleanValue()) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("status", i);
        boolean zHasTTTokenInited = AccountProxyService.get().hasTTTokenInited();
        String str3 = ProfileManager.VERSION;
        if (!zHasTTTokenInited) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("inited", str);
        eventMapBuilderNewBuilder.appendParam("cost_time", j);
        if (!((Boolean) HpRenderReqWaitToken.LIZJ.getValue()).booleanValue()) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("wait_token", str2);
        if (!z) {
            str3 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("time_out", str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("hp_render_token_state", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.tab.mob.HomeDataMonitorHelper", "com.ss.android.ugc.aweme.homepage.tab.mob.HomeDataMonitorHelper", "mobRenderReqTokenState", "(IJZ)V", ProfileManager.VERSION);
    }

    public static void LIZ(List list, EventMapBuilder eventMapBuilder, boolean z) {
        String str;
        List<C1BOZ> listLIZJ;
        String str2;
        String str3;
        if (list != null) {
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C1BOY c1boy = (C1BOY) obj;
                if (!TextUtils.isEmpty(c1boy.LIZ())) {
                    String str4 = "order";
                    if (Intrinsics.areEqual(c1boy.LIZ(), "homepage_home") && (listLIZJ = c1boy.LIZJ()) != null) {
                        int i3 = 0;
                        for (Object obj2 : listLIZJ) {
                            int i4 = i3 + 1;
                            if (i3 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            C2208251BOa c2208251BOa = (C2208251BOa) obj2;
                            StringBuilder sb = StringBuilderCache.get();
                            if (z) {
                                str2 = "order";
                            } else {
                                str2 = "old_order";
                            }
                            sb.append(str2);
                            sb.append('_');
                            sb.append(i4);
                            eventMapBuilder.appendParam(StringBuilderCache.release(sb), c2208251BOa.LIZ());
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(c2208251BOa.LIZ());
                            sb2.append('_');
                            if (z) {
                                str3 = "order";
                            } else {
                                str3 = "old_order";
                            }
                            sb2.append(str3);
                            eventMapBuilder.appendParam(StringBuilderCache.release(sb2), i4);
                            i3 = i4;
                        }
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    if (z) {
                        str = "bottom_order";
                    } else {
                        str = "bottom_old_order";
                    }
                    sb3.append(str);
                    sb3.append('_');
                    sb3.append(i2);
                    eventMapBuilder.appendParam(StringBuilderCache.release(sb3), c1boy.LIZ());
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("bottom_");
                    sb4.append(c1boy.LIZ());
                    sb4.append('_');
                    if (!z) {
                        str4 = "old_order";
                    }
                    sb4.append(str4);
                    eventMapBuilder.appendParam(StringBuilderCache.release(sb4), i2);
                }
                i = i2;
            }
        }
    }

    @JvmStatic
    public static final void LIZJ(int i, int i2, String reason, String str, long j) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        LIZLLL(reason, i, i2, false, false, j, null, null, str);
    }

    @JvmStatic
    public static final void LIZLLL(String reason, int i, int i2, boolean z, boolean z2, long j, C1BOO c1boo, List<C1BOY> list, String str) {
        List<C1BNJ> listLJFF;
        C1BOD c1bodLJIILIIL;
        List<C2208231BNy> listLJFF2;
        List listReversed;
        String strLIZLLL;
        Intrinsics.checkNotNullParameter(reason, "reason");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(MiPushCommandMessage.KEY_REASON, reason);
        eventMapBuilderNewBuilder.appendParam("status", i);
        eventMapBuilderNewBuilder.appendParam("code", i2);
        eventMapBuilderNewBuilder.appendParam("change", z ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("hot_switch", z2 ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("interval", j);
        eventMapBuilderNewBuilder.appendParam("exception_name", str);
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        LIZ(list, eventMapBuilderNewBuilder, false);
        if (c1boo != null && (listLJFF = c1boo.LJFF()) != null) {
            int i3 = 0;
            for (Object obj : listLJFF) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C1BNJ c1bnj = (C1BNJ) obj;
                if (!TextUtils.isEmpty(c1bnj.LIZLLL())) {
                    if (Intrinsics.areEqual(c1bnj.LIZLLL(), "homepage_home") && (c1bodLJIILIIL = c1bnj.LJIILIIL()) != null && (listLJFF2 = c1bodLJIILIIL.LJFF()) != null) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj2 : listLJFF2) {
                            C2208231BNy c2208231BNy = (C2208231BNy) obj2;
                            if (c2208231BNy.LJIILL() && (strLIZLLL = c2208231BNy.LIZLLL()) != null && strLIZLLL.length() != 0 && c2208231BNy.LIZ) {
                                arrayList.add(obj2);
                            }
                        }
                        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
                        if (mutableList != null && (listReversed = CollectionsKt___CollectionsKt.reversed(mutableList)) != null) {
                            int i5 = 0;
                            for (Object obj3 : listReversed) {
                                int i6 = i5 + 1;
                                if (i5 < 0) {
                                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                                }
                                C1BNK c1bnk = (C1BNK) obj3;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("order_");
                                sb.append(i6);
                                eventMapBuilderNewBuilder.appendParam(StringBuilderCache.release(sb), c1bnk.LIZLLL());
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(c1bnk.LIZLLL());
                                sb2.append("_order");
                                eventMapBuilderNewBuilder.appendParam(StringBuilderCache.release(sb2), i6);
                                i5 = i6;
                            }
                        }
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("bottom_order_");
                    sb3.append(i4);
                    eventMapBuilderNewBuilder.appendParam(StringBuilderCache.release(sb3), c1bnj.LIZLLL());
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("bottom_");
                    sb4.append(c1bnj.LIZLLL());
                    sb4.append("_order");
                    eventMapBuilderNewBuilder.appendParam(StringBuilderCache.release(sb4), i4);
                }
                i3 = i4;
            }
        }
        if (!z && c1boo == null && list != null) {
            LIZ(list, eventMapBuilderNewBuilder, true);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_req_render_result", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.tab.mob.HomeDataMonitorHelper", "com.ss.android.ugc.aweme.homepage.tab.mob.HomeDataMonitorHelper", "mobReqRenderResult", "(Ljava/lang/String;IIZZJLcom/ss/android/ugc/aweme/homepage/tab/data/model/HomeTabData;Ljava/util/List;Ljava/lang/String;)V", ProfileManager.VERSION);
    }
}
