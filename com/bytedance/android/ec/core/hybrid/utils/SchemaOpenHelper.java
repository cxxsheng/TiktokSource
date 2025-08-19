package com.bytedance.android.ec.core.hybrid.utils;

import android.app.Activity;
import com.bytedance.android.ec.core.utils.ECUrlUtil;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SchemaOpenHelper {
    public static final SchemaOpenHelper INSTANCE = new SchemaOpenHelper();

    @JvmStatic
    public static final String appendParamToUrlToResolveSchemaActivityWillFinished(String str) {
        String strAppendOrReplaceParamsToSchema;
        if (str != null && ECAppInfoService.INSTANCE.isHuoshan() && (strAppendOrReplaceParamsToSchema = ECUrlUtil.INSTANCE.appendOrReplaceParamsToSchema(str, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_will_finish", ProfileManager.VERSION)))) != null) {
            return strAppendOrReplaceParamsToSchema;
        }
        return str;
    }

    @JvmStatic
    public static final void openLiveLynxContainer(String str, Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        ECRouterService.INSTANCE.openAllSchema(appendParamToUrlToResolveSchemaActivityWillFinished(str), activity);
    }
}
