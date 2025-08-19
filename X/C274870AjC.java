package X;

import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.RoomBundleUtilsKt;
import com.bytedance.android.livesdkapi.feed.tabviewmodel.LiveInnerMultiTabConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Collection;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0AjC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C274870AjC {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZJ(String str) {
        if (str != null && str.length() > 0) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final String LIZ(String str) {
        JSONObject jSONObject;
        Object objCreateFailure;
        Object obj = null;
        if (str != null) {
            try {
                jSONObject = new JSONObject(str);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.l.lis6", "gsat2i", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
        } else {
            jSONObject = null;
        }
        if (jSONObject == null) {
            objCreateFailure = null;
        } else {
            objCreateFailure = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        }
        Result.m1866constructorimpl(objCreateFailure);
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }

    @JvmStatic
    public static final void LIZLLL(Long l, Bundle bundle) {
        List<String> listLIZLLL;
        if (l != null) {
            l.longValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadMorePreLoad is called roomId = ");
            sb.append(l);
            C278210Aoa.LIZJ(StringBuilderCache.release(sb));
            C274880AjD c274880AjD = C272560AfT.LIZ;
            if (!c274880AjD.LIZJ()) {
                return;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (l.longValue() <= 0) {
                return;
            }
            Bundle enterLiveExtra = RoomBundleUtilsKt.getEnterLiveExtra(bundle);
            String string = "";
            String string2 = bundle.getString("live.intent.extra.ENTER_LIVE_SOURCE", "");
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            if (enterLiveExtra != null) {
                string2 = enterLiveExtra.getString("enter_from_merge", "");
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                string = enterLiveExtra.getString("enter_method", "");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            boolean zIsSupportMultiTab = LiveInnerMultiTabConfig.LJIIIIZZ.isSupportMultiTab(string2, string);
            boolean z = bundle.getBoolean("extra_preview_lande_scape_enter", false);
            boolean z2 = bundle.getBoolean("extra_preview_clean_screen_enter", false);
            boolean z3 = bundle.getBoolean("extra_enter_from_preview_live_mix", false);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("isSupportPreloadd. enterFromMerge = ");
            sb2.append(string2);
            sb2.append(", enterMethod = ");
            sb2.append(string);
            sb2.append(", isMultiTabContainer = ");
            sb2.append(zIsSupportMultiTab);
            sb2.append(", isPreviewLandscapeEnter = ");
            sb2.append(z);
            C278210Aoa.LIZJ(StringBuilderCache.release(sb2));
            AbstractC272200Aet abstractC272200Aet = null;
            if (!zIsSupportMultiTab && !z && !z2 && !z3) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(string2);
                sb3.append('_');
                sb3.append(string);
                String strRelease = StringBuilderCache.release(sb3);
                if (c274880AjD.LIZJ() && (listLIZLLL = c274880AjD.LIZLLL()) != null && (!listLIZLLL.isEmpty())) {
                    for (String str : listLIZLLL) {
                        if (Intrinsics.areEqual(str, strRelease) || ((StringsKt__StringsJVMKt.startsWith$default(str, "*", false, 2, null) && StringsKt__StringsJVMKt.endsWith$default(strRelease, StringsKt__StringsJVMKt.replace$default(str, "*", "", false, 4, (Object) null), false, 2, null)) || ((StringsKt__StringsJVMKt.endsWith$default(str, "*", false, 2, null) && StringsKt__StringsJVMKt.startsWith$default(strRelease, StringsKt__StringsJVMKt.replace$default(str, "*", "", false, 4, (Object) null), false, 2, null)) || Intrinsics.areEqual(str, "*")))) {
                            C278210Aoa.LIZJ("loadMorePreLoad preloadFeed start");
                            if (enterLiveExtra == null) {
                                enterLiveExtra = new Bundle();
                            }
                            C277130Amq c277130AmqLIZ = C278110AoQ.LIZ(bundle, enterLiveExtra, string2, string);
                            if (c277130AmqLIZ.LIZ) {
                                boolean zLJI = C277830Any.LJI(string2, string);
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("loadMorePreLoad preloadFeed isSingleRoomDrawFeed = ");
                                sb4.append(zLJI);
                                C278210Aoa.LIZJ(StringBuilderCache.release(sb4));
                                AbstractC272200Aet abstractC272200AetLIZIZ = C278210Aoa.LIZIZ(new C278220Aob(bundle, enterLiveExtra, string2, string, c277130AmqLIZ, true, null, null, null, null, zLJI));
                                if (abstractC272200AetLIZIZ != null) {
                                    C278210Aoa.LIZJ("loadMorePreLoad roomListProvider preLoad is called.");
                                    abstractC272200AetLIZIZ.LJJIJIIJIL();
                                    abstractC272200AetLIZIZ.LJJIJIL(c277130AmqLIZ.LJ);
                                    abstractC272200Aet = abstractC272200AetLIZIZ;
                                }
                            }
                            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("loadMorePreLoad preloadFeed endTime cost = ");
                            sb5.append(jElapsedRealtime2);
                            sb5.append(", roomListProvider = ");
                            sb5.append(abstractC272200Aet);
                            C278210Aoa.LIZJ(StringBuilderCache.release(sb5));
                            return;
                        }
                    }
                }
            }
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("loadMorePreLoad preloadFeed not support,  skip enterFromMerge=");
            sb6.append(string2);
            sb6.append(", ");
            sb6.append(string);
            C278210Aoa.LIZJ(StringBuilderCache.release(sb6));
        }
    }

    @JvmStatic
    public static final String LIZIZ(Long l, List<Long> list, int i, Bundle bundle) {
        Object objCreateFailure;
        Bundle enterLiveExtra;
        String string;
        boolean z;
        Object obj = null;
        try {
            JSONObject jSONObject = new JSONObject();
            boolean z2 = true;
            if (l != null) {
                if (l.longValue() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    l = null;
                }
                if (l != null) {
                    jSONObject.put("livehead_video_gid", l.longValue());
                }
            }
            if (list != null) {
                if (list.size() <= 0) {
                    z2 = false;
                }
                if (!z2) {
                    list = null;
                }
                if (list != null) {
                    jSONObject.put("hide_bucket_gids", new JSONArray((Collection) list));
                }
            }
            if (i > 0) {
                jSONObject.put("hide_bucket_count", i);
            }
            if (bundle != null && (enterLiveExtra = RoomBundleUtilsKt.getEnterLiveExtra(bundle)) != null && (string = enterLiveExtra.getString("filter_info")) != null && !TextUtils.isEmpty(string)) {
                try {
                    jSONObject.put("filter_info", new JSONObject(string));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.l.lis6", "gsori", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            objCreateFailure = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.l.lis6", "gsori", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }
}
