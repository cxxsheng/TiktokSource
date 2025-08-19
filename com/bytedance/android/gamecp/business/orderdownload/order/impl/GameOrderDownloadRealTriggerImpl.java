package com.bytedance.android.gamecp.business.orderdownload.order.impl;

import X.C11LO;
import X.C11ME;
import X.C11MS;
import X.C11NV;
import X.C11OW;
import X.C11OX;
import X.C11UI;
import X.C19550011Tz;
import X.C646030PFm;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.android.gamecp.base.core.service.IDownloadOuterService;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.business.orderdownload.order.model.GameCustomOrderItem;
import com.bytedance.android.gamecp.business.orderdownload.order.model.GameOrderDownloadTriggerFrom;
import com.bytedance.android.gamecp.business.orderdownload.order.multistrategy.GameOrderDownloadByClientRecordManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class GameOrderDownloadRealTriggerImpl {
    public static final GameOrderDownloadRealTriggerImpl LIZ = new GameOrderDownloadRealTriggerImpl();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(137));

    public static void LIZIZ(C11OX c11ox) {
        String strOptString;
        JSONObject jSONObject;
        C11UI c11ui = c11ox.LJFF;
        if (c11ui != null && (jSONObject = c11ui.LJIIIZ) != null) {
            strOptString = jSONObject.optString("unified_game_id");
        } else {
            strOptString = null;
        }
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(C11NV.LIZ(), "sp_g_order_download", 0);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        Map<String, ?> all = sharedPreferences.getAll();
        Intrinsics.checkNotNull(all);
        Iterator<Map.Entry<String, ?>> it = all.entrySet().iterator();
        while (it.hasNext()) {
            Object value = it.next().getValue();
            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.String");
            GameCustomOrderItem gameCustomOrderItemLIZIZ = GameCustomOrderItem.LIZIZ((String) value);
            Intrinsics.checkNotNullExpressionValue(gameCustomOrderItemLIZIZ, "fromString(...)");
            JSONObject jSONObject2 = gameCustomOrderItemLIZIZ.LJI.LJIIIZ;
            if (Intrinsics.areEqual("live_union", jSONObject2.optString("product_type")) && Intrinsics.areEqual(jSONObject2.optString("game_id"), strOptString)) {
                ((ConcurrentHashMap) GameOrderDownloadByClientRecordManager.LIZJ.LIZ).remove(gameCustomOrderItemLIZIZ.LIZ());
                editorEdit.remove(gameCustomOrderItemLIZIZ.LIZ()).apply();
            }
        }
    }

    public static void LIZ(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        if (jSONObject != null && jSONObject2 != null) {
            try {
                Iterator<String> itKeys = jSONObject2.keys();
                Intrinsics.checkNotNull(itKeys);
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject.putOpt(next, jSONObject2.opt(next));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.orderdownload.ord.im.GameOrderDownloadRealTriggerImpl", "appendJsonObjectParams", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("appendJsonObjectParams exception ");
                sb.append(e);
                C11LO.LIZIZ("OrderDownloadRealTriggerImpl", StringBuilderCache.release(sb), null);
            }
        }
    }

    public static void LJ(C11OX c11ox, GameOrderDownloadTriggerFrom gameOrderDownloadTriggerFrom, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2;
        String strOptString;
        String str;
        IDownloadOuterService iDownloadOuterServiceP;
        C11UI c11ui = c11ox.LJFF;
        if (c11ui != null && (jSONObject2 = c11ui.LJIIIZ) != null && Intrinsics.areEqual("live_union", jSONObject2.optString("product_type"))) {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.putOpt("is_connected", Integer.valueOf(gameOrderDownloadTriggerFrom.getValue()));
            jSONObject3.putOpt("status", "failed");
            jSONObject3.putOpt("failed_reason", "has_download_task");
            JSONObject jSONObject4 = c11ox.LJII;
            if (jSONObject4 != null) {
                strOptString = jSONObject4.optString("task_group", "");
            } else {
                strOptString = null;
            }
            IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
            if (iGameCPService != null && (iDownloadOuterServiceP = iGameCPService.p()) != null && iDownloadOuterServiceP.LL(strOptString)) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            jSONObject3.putOpt("has_recorded", str);
            LIZ(jSONObject3, jSONObject);
            C11OW.LJFF("real_trigger_order_download", jSONObject3, c11ox.LJFF);
        }
    }

    public static void LJFF(C11OX c11ox, GameOrderDownloadTriggerFrom gameOrderDownloadTriggerFrom, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2;
        String strOptString;
        String str;
        List<String> list;
        IDownloadOuterService iDownloadOuterServiceP;
        C11UI c11ui = c11ox.LJFF;
        boolean zLL = false;
        if (c11ui != null && (jSONObject2 = c11ui.LJIIIZ) != null && Intrinsics.areEqual("live_union", jSONObject2.optString("product_type"))) {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.putOpt("is_connected", Integer.valueOf(gameOrderDownloadTriggerFrom.getValue()));
            jSONObject3.putOpt("status", "success");
            JSONObject jSONObject4 = c11ox.LJII;
            JSONObject jSONObjectPutOpt = null;
            if (jSONObject4 != null) {
                strOptString = jSONObject4.optString("task_group", "");
            } else {
                strOptString = null;
            }
            IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
            if (iGameCPService != null && (iDownloadOuterServiceP = iGameCPService.p()) != null) {
                zLL = iDownloadOuterServiceP.LL(strOptString);
            }
            if (zLL) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            jSONObject3.putOpt("has_recorded", str);
            try {
                C11UI c11ui2 = c11ox.LJFF;
                if (c11ui2 != null && (list = c11ui2.LJIIJJI) != null) {
                    jSONObjectPutOpt = jSONObject3.putOpt("backup_urls", C11ME.LIZ(list));
                }
                Result.m1866constructorimpl(jSONObjectPutOpt);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.g.bu.orderdownload.ord.im.GameOrderDownloadRealTriggerImpl", "rrea1tridowsu", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            LIZ(jSONObject3, jSONObject);
            C11OW.LJFF("real_trigger_order_download", jSONObject3, c11ox.LJFF);
        }
    }

    public final void LIZJ(final C11MS listener, final C11OX item, final GameOrderDownloadTriggerFrom triggerFrom, final JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(triggerFrom, "triggerFrom");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(listener, "listener");
        C19550011Tz.LJIIIIZZ().LIZ.post(new Runnable() { // from class: X.11MG
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:74:0x0119 A[Catch: all -> 0x0146, DONT_GENERATE, TryCatch #1 {all -> 0x0146, blocks: (B:3:0x0008, B:5:0x0012, B:7:0x0016, B:8:0x001c, B:10:0x0020, B:11:0x0022, B:13:0x0029, B:14:0x002f, B:16:0x0038, B:18:0x003e, B:20:0x004c, B:25:0x006c, B:27:0x007c, B:30:0x0085, B:32:0x0089, B:33:0x008b, B:35:0x008f, B:36:0x0091, B:38:0x0095, B:39:0x0097, B:41:0x009b, B:44:0x00a1, B:46:0x00a5, B:51:0x00b4, B:53:0x00b8, B:54:0x00bd, B:59:0x00c9, B:60:0x00cd, B:50:0x00ae, B:61:0x00cf, B:63:0x00e5, B:64:0x00ed, B:69:0x0114, B:74:0x0119, B:72:0x0117, B:73:0x0118, B:75:0x011a, B:77:0x0134, B:78:0x0136, B:66:0x00f0, B:68:0x00f6), top: B:85:0x0008, inners: #0 }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 346
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C11MG.run():void");
            }
        });
    }

    public static void LIZLLL(JSONObject jSONObject, GameOrderDownloadTriggerFrom gameOrderDownloadTriggerFrom, JSONObject jSONObject2, String str) throws JSONException {
        Map<String, ?> all;
        boolean z = false;
        try {
            if (!TextUtils.isEmpty(str) && (all = KevaSpAopHook.getSharedPreferences(C11NV.LIZ(), "sp_g_order_download", 0).getAll()) != null && !all.isEmpty()) {
                Iterator<Map.Entry<String, ?>> it = all.entrySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    String str2 = (String) it.next().getValue();
                    if (!TextUtils.isEmpty(str2)) {
                        JSONObject jSONObject3 = GameCustomOrderItem.LIZIZ(str2).LJI.LJIIIZ;
                        if ("live_union".equals(jSONObject3.optString("product_type")) && jSONObject3.optString("game_id").equals(str)) {
                            z = true;
                            break;
                        }
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.orderdownload.ord.ut.GameOrderDownloaderUtils", "haveReserveRecord", "java/lang/Exception", ProfileManager.VERSION);
            C11LO.LIZIZ("GAppOrderDownloaderUtils", "check reserve record exception = " + e, null);
        }
        if (jSONObject != null) {
            jSONObject.putOpt("is_dygame_connected", Integer.valueOf(gameOrderDownloadTriggerFrom.getValue()));
            jSONObject.putOpt("have_client_reserve_record", Boolean.valueOf(z));
        }
        if (jSONObject != null) {
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.putOpt("current_page", "silent_download");
            jSONObject.putOpt("location", jSONObject4);
            jSONObject.putOpt("page", "silent_download");
        }
        LIZ(jSONObject, jSONObject2);
    }
}
