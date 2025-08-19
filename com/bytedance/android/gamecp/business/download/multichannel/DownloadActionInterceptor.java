package com.bytedance.android.gamecp.business.download.multichannel;

import X.C1104730ekG;
import X.C11TQ;
import X.C19543711Ro;
import X.C19545211Sd;
import Y.ADListenerS712S0100000_28;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.core.service.depend.PackageType;
import com.bytedance.android.gamecp.base.core.service.depend.PlatformSupportPkg;
import com.bytedance.android.gamecp.business.download.DownloadListManager;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.utils.ToastUtil;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class DownloadActionInterceptor {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(44));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(45));

    public static String LIZIZ(C19545211Sd c19545211Sd) throws JSONException {
        if (!c19545211Sd.LIZIZ.isEmpty()) {
            String str = c19545211Sd.LIZIZ.get("location");
            try {
                if (!TextUtils.isEmpty(str)) {
                    JSONObject jSONObject = new JSONObject();
                    JSONObject jSONObject2 = new JSONObject(str);
                    String strOptString = jSONObject2.optString("current_module");
                    Intrinsics.checkNotNull(strOptString);
                    if (StringsKt__StringsKt.contains$default((CharSequence) strOptString, (CharSequence) "game_ad", false, 2, (Object) null)) {
                        JSONArray jSONArray = new JSONArray();
                        jSONArray.put("game_ad");
                        jSONArray.put("download");
                        jSONObject.put("previous_module", jSONArray);
                    } else {
                        JSONArray jSONArray2 = new JSONArray();
                        jSONArray2.put("download");
                        jSONObject.put("previous_module", jSONArray2);
                    }
                    jSONObject.put("previous_page", jSONObject2.optString("current_page"));
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                    return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                }
                return "";
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.do.mul5.dow21", "group", "java/lang/Exception", ProfileManager.VERSION);
                return "";
            }
        }
        return "";
    }

    public static String LIZ(C19545211Sd c19545211Sd) throws JSONException {
        JSONObject jSONObject;
        boolean z;
        HashMap map = new HashMap();
        if (c19545211Sd.LIZJ.isEmpty()) {
            GamecpTracker gamecpTracker = GamecpTracker.LIZ;
            GamecpTracker.LIZLLL(map);
        } else {
            map.putAll(C11TQ.LIZIZ(c19545211Sd.LIZJ));
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            if (!map.isEmpty()) {
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    String str2 = (String) entry.getValue();
                    if (str.length() > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z && str2 != null) {
                        jSONObject2.put(str, str2);
                    }
                }
            }
            String strOptString = jSONObject2.optString("user_info");
            if (TextUtils.isEmpty(strOptString)) {
                jSONObject = new JSONObject();
            } else {
                jSONObject = new JSONObject(strOptString);
            }
            Map mapLJFF = C19543711Ro.LJFF(c19545211Sd.LJIIJ);
            if (mapLJFF != null) {
                for (Map.Entry entry2 : mapLJFF.entrySet()) {
                    jSONObject.put((String) entry2.getKey(), (String) entry2.getValue());
                }
            }
            jSONObject2.put("user_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.do.mul5.dow21", "grp", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    public static boolean LIZLLL(C19545211Sd downloadInfo, boolean z) {
        Object next;
        int iIntValue;
        Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
        Iterator<T> it = downloadInfo.LIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((PlatformSupportPkg) next).getType() == PackageType.UnionPackage.getValue()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        PlatformSupportPkg platformSupportPkg = (PlatformSupportPkg) next;
        if (platformSupportPkg == null) {
            return false;
        }
        if (Intrinsics.areEqual(platformSupportPkg.getName(), downloadInfo.LJJLIIIJJIZ)) {
            return false;
        }
        Boolean forceTransferGameUser = platformSupportPkg.getForceTransferGameUser();
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(forceTransferGameUser, bool) || !Intrinsics.areEqual(platformSupportPkg.getUserHasPkgAccount(), bool) || platformSupportPkg.getUserPkgAccountTransferred()) {
            return false;
        }
        if (z) {
            return true;
        }
        String str = downloadInfo.LJIIJ;
        String curUserId = HostProxy.getHostService().getUserService().getCurUserId();
        Keva keva = (Keva) LIZIZ.getValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(curUserId);
        int i = keva.getInt(StringBuilderCache.release(sb), 0);
        Integer numLIZ = ((C1104730ekG) LIZ.getValue()).LIZ();
        if (numLIZ != null) {
            iIntValue = numLIZ.intValue();
        } else {
            iIntValue = 0;
        }
        if (i < iIntValue) {
            return true;
        }
        return false;
    }

    public static void LIZJ(C19545211Sd c19545211Sd, boolean z, Runnable runnable) {
        Integer numValueOf;
        if (c19545211Sd != null && !TextUtils.isEmpty(c19545211Sd.LJJLIIIJLLLLLLLZ)) {
            if (Intrinsics.areEqual(c19545211Sd.LJIILIIL, "cloud_game")) {
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            }
            if (!LIZLLL(c19545211Sd, false)) {
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            }
            if (c19545211Sd.LJLJL.LIZLLL) {
                if (runnable != null) {
                    runnable.run();
                }
                AtomicBoolean atomicBoolean = DownloadListManager.LIZ;
                String str = c19545211Sd.LJJLIIIJLLLLLLLZ;
                Intrinsics.checkNotNull(str);
                C19545211Sd c19545211SdLIZJ = DownloadListManager.LIZJ(str);
                if (c19545211SdLIZJ != null && (numValueOf = Integer.valueOf(c19545211SdLIZJ.LJJZZIII)) != null) {
                    if (numValueOf.intValue() == 7 || numValueOf.intValue() == 0 || numValueOf.intValue() == 3 || numValueOf.intValue() == 6) {
                        ToastUtil.LIZIZ("游戏服务升级，请在新包体内关联原抖音账号后登录", 1);
                        return;
                    }
                    return;
                }
                return;
            }
            Context appContext = HostProxy.getHostService().getHostContext().getAppContext();
            if (z) {
                LJ(appContext, c19545211Sd.LJIIJ, LIZIZ(c19545211Sd), LIZ(c19545211Sd), false, runnable);
                return;
            }
            AtomicBoolean atomicBoolean2 = DownloadListManager.LIZ;
            String str2 = c19545211Sd.LJJLIIIJLLLLLLLZ;
            Intrinsics.checkNotNull(str2);
            C19545211Sd c19545211SdLIZJ2 = DownloadListManager.LIZJ(str2);
            if (c19545211SdLIZJ2 != null) {
                int i = c19545211SdLIZJ2.LJJZZIII;
                if (i != 6 && i != 3 && i != 12 && i != 13) {
                    int i2 = c19545211SdLIZJ2.LJJZZIII;
                    if (i2 != 0 && i2 != 7) {
                        if (runnable != null) {
                            runnable.run();
                            return;
                        }
                        return;
                    }
                } else {
                    LJ(appContext, c19545211Sd.LJIIJ, LIZIZ(c19545211Sd), LIZ(c19545211Sd), true, runnable);
                    return;
                }
            }
            LJ(appContext, c19545211Sd.LJIIJ, LIZIZ(c19545211Sd), LIZ(c19545211Sd), false, runnable);
            return;
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    public static void LJ(Context context, String str, String route, String report, boolean z, Runnable runnable) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(route, "route");
        Intrinsics.checkNotNullParameter(report, "report");
        String strLIZIZ = ((C1104730ekG) LIZ.getValue()).LIZIZ();
        if (TextUtils.isEmpty(strLIZIZ)) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        try {
            Uri uriBuild = Uri.parse(strLIZIZ).buildUpon().appendQueryParameter("game_id", str).appendQueryParameter("route_params", route).appendQueryParameter("custom_track_context", report).build();
            if (!z) {
                if (runnable != null) {
                    runnable.run();
                }
                runnable = null;
            }
            String curUserId = HostProxy.getHostService().getUserService().getCurUserId();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append('_');
            sb.append(curUserId);
            String strRelease = StringBuilderCache.release(sb);
            Lazy lazy = LIZIZ;
            ((Keva) lazy.getValue()).storeInt(strRelease, ((Keva) lazy.getValue()).getInt(strRelease, 0) + 1);
            if (!HostProxy.getHostService().getActionHandleService().handleWithCallback(context, uriBuild, new ADListenerS712S0100000_28(runnable, 0)) && runnable != null) {
                runnable.run();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.do.mul5.dow21", "sdi", "java/lang/Exception", ProfileManager.VERSION);
            if (runnable != null) {
                runnable.run();
            }
        }
    }
}
