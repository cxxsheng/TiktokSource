package X;

import android.text.TextUtils;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.StartNodeInfo;
import com.bytedance.android.ecom.bcm.track.api.EcomBcmTracker;
import com.ss.android.ugc.aweme.deeplink.DeepLinkEnv$FromScene;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0jJU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1280330jJU {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZIZ(DeepLinkEnv$FromScene deepLinkEnv$FromScene, boolean z, boolean z2, boolean z3, String schema) {
        String str;
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (deepLinkEnv$FromScene != DeepLinkEnv$FromScene.INNER_PUSH && deepLinkEnv$FromScene != DeepLinkEnv$FromScene.SHARE && !z3) {
            if (z2) {
                str = "push";
            } else if (!z) {
                str = "deep_link";
            } else {
                str = "";
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            StartNodeInfo startNodeInfo = new StartNodeInfo();
            startNodeInfo.setType(str);
            if (!TextUtils.isEmpty(schema)) {
                startNodeInfo.getExtraInfo().putOpt("schema", schema);
            }
            BtmSDK.INSTANCE.externalEvoke(startNodeInfo);
        }
    }

    @JvmStatic
    public static final String LIZ(DeepLinkEnv$FromScene deepLinkEnv$FromScene, boolean z, boolean z2, boolean z3, String schema) {
        String str;
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (deepLinkEnv$FromScene != DeepLinkEnv$FromScene.INNER_PUSH && !z3) {
            if (z2) {
                str = "push";
            } else if (StringsKt__StringsKt.contains$default((CharSequence) schema, (CharSequence) "bcm_share_id", false, 2, (Object) null)) {
                str = "share";
            } else if (z) {
                str = "";
            } else {
                str = "external_evoke";
            }
            EcomBcmTracker.LIZJ.getClass();
            String strCreateExternalEvokeBtmToken = BtmSDK.INSTANCE.createExternalEvokeBtmToken(schema, str, EcomBcmTracker.LIZ().parseBcmParamsFromLink(schema));
            if (strCreateExternalEvokeBtmToken != null && strCreateExternalEvokeBtmToken.length() != 0) {
                return strCreateExternalEvokeBtmToken;
            }
        }
        return null;
    }
}
