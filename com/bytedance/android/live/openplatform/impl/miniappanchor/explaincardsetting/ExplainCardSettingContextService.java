package com.bytedance.android.live.openplatform.impl.miniappanchor.explaincardsetting;

import X.AbstractC1465370o7w;
import X.C1468710oDK;
import X.C1468790oDS;
import X.C1469650oEq;
import X.C1469690oEu;
import X.C1469970oFM;
import X.C1470640oGR;
import X.C1470650oGS;
import X.C1470660oGT;
import X.C1473370oKq;
import X.C268930AZc;
import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfMicroAppInfo;
import com.bytedance.android.live.openplatform.api.utils.SchemaInfo;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.base.perf.PerformanceScene;
import com.bytedance.android.livesdk.utils.JsonUtilsKt;
import com.google.gson.JsonObject;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS253S0300000_30;
import kotlin.jvm.internal.ALambdaS25S1400000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class ExplainCardSettingContextService extends AbstractC1465370o7w {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExplainCardSettingContextService(OpenPlatformContext openPlatformContext) {
        super(openPlatformContext);
        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
    }

    public final void LJIIIIZZ(ExplainCardSettingsInfo explainCardSettingsInfo) {
        Intrinsics.checkNotNullParameter(explainCardSettingsInfo, "explainCardSettingsInfo");
        if (!explainCardSettingsInfo.LJII()) {
            C1468790oDS.LIZ(getOpenPlatformContext().LJ());
            C1468710oDK.LJII((C1468710oDK) getOpenPlatformContext().LIZIZ(C1468710oDK.class), "kill_miniapp");
        }
        C1470660oGT c1470660oGT = new C1470660oGT(getOpenPlatformContext().b, explainCardSettingsInfo);
        Context context = c1470660oGT.LIZ;
        Intent intent = new Intent(c1470660oGT.LIZ, (Class<?>) ExplainCardSettingDialog.class);
        intent.putExtra("explain_card_info", c1470660oGT.LIZIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }

    public final void LJI(C1470640oGR mountInfo) {
        String strLIZ;
        String strLIZ2;
        String strLIZIZ;
        String strLIZ3;
        String strLJII;
        String strLIZIZ2;
        String strLIZIZ3;
        String strLIZIZ4;
        ShelfInfo.MountType mountType;
        String strLJIJI;
        String str;
        String string;
        JSONObject jsonObject;
        Intrinsics.checkNotNullParameter(mountInfo, "mountInfo");
        C1473370oKq.LIZIZ(PerformanceScene.EXPLAIN_CARD_SETTING_DIALOG).LJIILL();
        C1468790oDS.LIZ(getOpenPlatformContext().LJ());
        String strLJFF = mountInfo.LJFF();
        ShelfCardInfo shelfCardInfo = null;
        if (strLJFF != null) {
            strLIZ = C1469650oEq.LIZ(strLJFF);
        } else {
            strLIZ = null;
        }
        String strLIZ4 = mountInfo.LIZ();
        C1470650oGS c1470650oGSLIZLLL = mountInfo.LIZLLL();
        if (c1470650oGSLIZLLL != null) {
            strLIZ2 = c1470650oGSLIZLLL.LIZ();
        } else {
            strLIZ2 = null;
        }
        C1470650oGS c1470650oGSLIZLLL2 = mountInfo.LIZLLL();
        if (c1470650oGSLIZLLL2 != null) {
            strLIZIZ = c1470650oGSLIZLLL2.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        ImageModel imageModel = new ImageModel(strLIZ2, CollectionsKt__CollectionsJVMKt.listOf(strLIZIZ));
        C1469690oEu c1469690oEu = new C1469690oEu();
        String strLJFF2 = mountInfo.LJFF();
        String str2 = "";
        if (strLJFF2 == null) {
            strLIZ3 = "";
        } else {
            strLIZ3 = C1469650oEq.LIZ(strLJFF2);
        }
        c1469690oEu.LIZ(strLIZ3);
        SchemaInfo schemaInfoLIZJ = c1469690oEu.LIZJ();
        if (schemaInfoLIZJ != null) {
            strLJII = schemaInfoLIZJ.LJII();
        } else {
            strLJII = null;
        }
        ShelfMicroAppInfo shelfMicroAppInfo = new ShelfMicroAppInfo(strLIZ, strLIZ4, imageModel, strLJII, -1, null);
        ShelfCardInfo[] shelfCardInfoArr = new ShelfCardInfo[1];
        String strLJFF3 = mountInfo.LJFF();
        String strLIZ5 = mountInfo.LIZ();
        String strLJI = mountInfo.LJI();
        C1470650oGS c1470650oGSLIZLLL3 = mountInfo.LIZLLL();
        if (c1470650oGSLIZLLL3 != null) {
            strLIZIZ2 = c1470650oGSLIZLLL3.LIZIZ();
        } else {
            strLIZIZ2 = null;
        }
        C1470650oGS c1470650oGSLIZLLL4 = mountInfo.LIZLLL();
        if (c1470650oGSLIZLLL4 != null) {
            strLIZIZ3 = c1470650oGSLIZLLL4.LIZIZ();
        } else {
            strLIZIZ3 = null;
        }
        C1470650oGS c1470650oGSLIZIZ = mountInfo.LIZIZ();
        if (c1470650oGSLIZIZ != null) {
            strLIZIZ4 = c1470650oGSLIZIZ.LIZIZ();
        } else {
            strLIZIZ4 = null;
        }
        String string2 = null;
        shelfCardInfoArr[0] = new ShelfCardInfo(0L, C1469970oFM.LIZ.getAndIncrement(), strLJFF3, strLIZ5, strLIZIZ2, strLJI, false, strLIZIZ4, null, null, 0, false, true, 0L, null, ShelfCardInfo.Source.Phone.getValue(), null, null, 0, null, null, null, null, null, 0, 0, 0, false, null, null, null, null, strLIZIZ3, 0, 0);
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(shelfCardInfoArr);
        JsonObject jsonObjectLIZJ = mountInfo.LIZJ();
        if (jsonObjectLIZJ != null && (string = jsonObjectLIZJ.toString()) != null && (jsonObject = JsonUtilsKt.toJsonObject(string)) != null && jsonObject.optJSONObject("from_open_taskbox") != null) {
            mountType = ShelfInfo.MountType.TalentMount;
        } else {
            mountType = ShelfInfo.MountType.UnsetMount;
        }
        int value = mountType.getValue();
        JsonObject jsonObjectLIZJ2 = mountInfo.LIZJ();
        if (jsonObjectLIZJ2 != null) {
            string2 = jsonObjectLIZJ2.toString();
        }
        ShelfInfo shelfInfo = new ShelfInfo(shelfMicroAppInfo, listMutableListOf, 0L, 0L, 0L, 0, value, null, null, null, null, 0, 0, null, null, null, false, string2, null, mountInfo.LJ());
        List<ShelfCardInfo> list = shelfInfo.b;
        if (list == null || (shelfCardInfo = (ShelfCardInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list)) == null || (strLJIJI = shelfCardInfo.LJIJI()) == null) {
            strLJIJI = "";
        }
        C268930AZc.LIZJ("ExplainCardSettingContextService", "on handle card cover based on mountInfo");
        Context context = getOpenPlatformContext().b;
        ShelfMicroAppInfo shelfMicroAppInfo2 = shelfInfo.a;
        if (shelfMicroAppInfo2 != null && (str = shelfMicroAppInfo2.a) != null) {
            str2 = str;
        }
        TextPosterHelper.LIZJ(context, str2, strLJIJI, new ALambdaS25S1400000_30(this, shelfInfo, shelfCardInfo, strLJIJI, mountInfo, 1), new ALambdaS253S0300000_30(this, shelfInfo, mountInfo, 34));
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x010f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo r29, X.C1470640oGR r30) {
        /*
            Method dump skipped, instructions count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.openplatform.impl.miniappanchor.explaincardsetting.ExplainCardSettingContextService.LJII(com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo, X.0oGR):void");
    }
}
