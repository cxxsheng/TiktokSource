package com.bytedance.android.annie.business;

import X.C1484260ocP;
import X.C2337961GWx;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import com.bytedance.android.monitorV2.HybridMultiMonitor;
import com.bytedance.android.monitorV2.entity.CustomInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.assembler.settings.BulletMixSwitch;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class AnnieBusinessUtil {
    public static final AnnieBusinessUtil INSTANCE = new AnnieBusinessUtil();

    public static void LIZ() {
        ArrayList<String> arrayList;
        ArrayList<String> arrayList2;
        ArrayList<String> arrayList3;
        ArrayList<String> arrayList4;
        BulletMixSwitch bulletMixSwitch = BulletMixSwitch.INSTANCE;
        if (bulletMixSwitch.getANNIEX_PAGE_ALLOW_LIST() != null) {
            ArrayList<String> anniex_page_allow_list = bulletMixSwitch.getANNIEX_PAGE_ALLOW_LIST();
            Intrinsics.checkNotNull(anniex_page_allow_list);
            if (!anniex_page_allow_list.isEmpty()) {
                return;
            }
        }
        Boolean boolLIZ = AnnieConfigSettingKeys.ENABLE_FORCE_RUN_WEBCAST_WITH_SCHEMA.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "ENABLE_FORCE_RUN_WEBCAST_WITH_SCHEMA.value");
        bulletMixSwitch.setENABLE_FORCE_RUN_WEBCAST_WITH_SCHEMA(boolLIZ.booleanValue());
        List<String> listLIZ = AnnieConfigSettingKeys.ANNIEX_PAGE_ALLOW_LIST.LIZ();
        ArrayList<String> arrayList5 = null;
        if (listLIZ instanceof ArrayList) {
            arrayList = (ArrayList) listLIZ;
        } else {
            arrayList = null;
        }
        bulletMixSwitch.setANNIEX_PAGE_ALLOW_LIST(arrayList);
        List<String> listLIZ2 = AnnieConfigSettingKeys.ANNIEX_PAGE_BLOCK_LIST.LIZ();
        if (listLIZ2 instanceof ArrayList) {
            arrayList2 = (ArrayList) listLIZ2;
        } else {
            arrayList2 = null;
        }
        bulletMixSwitch.setANNIEX_PAGE_BLOCK_LIST(arrayList2);
        List<String> listLIZ3 = AnnieConfigSettingKeys.ANNIEX_CARD_ALLOW_LIST.LIZ();
        if (listLIZ3 instanceof ArrayList) {
            arrayList3 = (ArrayList) listLIZ3;
        } else {
            arrayList3 = null;
        }
        bulletMixSwitch.setANNIEX_CARD_ALLOW_LIST(arrayList3);
        List<String> listLIZ4 = AnnieConfigSettingKeys.ANNIEX_CARD_BLOCK_LIST.LIZ();
        if (listLIZ4 instanceof ArrayList) {
            arrayList4 = (ArrayList) listLIZ4;
        } else {
            arrayList4 = null;
        }
        bulletMixSwitch.setANNIEX_CARD_BLOCK_LIST(arrayList4);
        List<String> listLIZ5 = AnnieConfigSettingKeys.ANNIEX_CARD_BID_ALLOW_LIST.LIZ();
        if (listLIZ5 instanceof ArrayList) {
            arrayList5 = (ArrayList) listLIZ5;
        }
        bulletMixSwitch.setANNIEX_CARD_BID_ALLOW_LIST(arrayList5);
    }

    public final void initBulletSDK(Context context, Uri schema, String scene) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(scene, "scene");
        try {
            BulletSdk bulletSdk = BulletSdk.INSTANCE;
            if (bulletSdk.isDefaultBidReady()) {
                return;
            }
            String queryParameter = schema.getQueryParameter("url");
            if (queryParameter == null) {
                queryParameter = "unknown";
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (context != null) {
                bulletSdk.ensureDefaultBidReady(context);
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            CustomInfo.Builder builder = new CustomInfo.Builder("init_bullet_sdk");
            builder.setBid("webcast_cn_container");
            builder.setSample(0);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(Scene.SCENE_SERVICE, scene);
            jSONObject.put("url", queryParameter);
            builder.setCategory(jSONObject);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("cost", jCurrentTimeMillis2);
            builder.setMetric(jSONObject2);
            builder.setUrl(queryParameter);
            HybridMultiMonitor.getInstance().customReport(builder.build());
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann.bu.ann22", "inbulsdk", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0014  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean isNewAnnie(android.content.Context r7, android.net.Uri r8, com.bytedance.ies.bullet.assembler.settings.BulletMixSwitch.ContainerType r9) {
        /*
            Method dump skipped, instructions count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.business.AnnieBusinessUtil.isNewAnnie(android.content.Context, android.net.Uri, com.bytedance.ies.bullet.assembler.settings.BulletMixSwitch$ContainerType):boolean");
    }

    public static void LIZIZ(String scene, boolean z, String errorMsg, Uri schema, Throwable th) {
        Unit unit;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(schema, "schema");
        try {
            String queryParameter = schema.getQueryParameter("url");
            if (queryParameter == null) {
                queryParameter = "unknown";
            }
            CustomInfo.Builder builder = new CustomInfo.Builder("hybrid_container_create_failed");
            builder.setBid("webcast_cn_container");
            builder.setSample(0);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("url", queryParameter);
            jSONObject.put("is_new_annie", z);
            jSONObject.put(Scene.SCENE_SERVICE, scene);
            jSONObject.put("errorMsg", errorMsg);
            builder.setCategory(jSONObject);
            builder.setUrl(queryParameter);
            HybridMultiMonitor.getInstance().customReport(builder.build());
            Method method = C2337961GWx.LIZ;
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("url", queryParameter);
            jSONObject2.put("is_new_annie", z);
            jSONObject2.put(Scene.SCENE_SERVICE, scene);
            jSONObject2.put("errorMsg", errorMsg);
            C2337961GWx.LJ("hybrid_container_create_failed", jSONObject2);
            if (th != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("============get hybrid");
                sb.append(scene);
                sb.append(" error: ");
                sb.append(th.getMessage());
                C1484260ocP.LIZLLL("BulletMixSwitch", StringBuilderCache.release(sb), false);
                StackTraceElement[] stackTrace = th.getStackTrace();
                Intrinsics.checkNotNullExpressionValue(stackTrace, "_throwable.stackTrace");
                for (StackTraceElement stackTraceElement : stackTrace) {
                    String string = stackTraceElement.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "_stackTraceElement.toString()");
                    C1484260ocP.LIZLLL("BulletMixSwitch", string, false);
                }
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.ann.bu.ann22", "rhycon4cfai", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th2));
        }
    }
}
