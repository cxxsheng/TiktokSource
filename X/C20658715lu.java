package X;

import android.os.Bundle;
import com.bytedance.android.ec.sdk.helper.ECommerceLogUtil;
import com.bytedance.android.ec.sdk.helper.ECommerceScene;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15lu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20658715lu {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        C0O4A c0o4a = new C0O4A() { // from class: X.15lw
            @Override // X.C0O4A
            public final void LJ() {
            }
        };
        c0o4a.LIZ(LIZ(bundle));
        c0o4a.LJI();
    }

    public static Map LIZ(Bundle bundle) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (bundle != null) {
            linkedHashMap.put("error_code", bundle.getString("error_code", ""));
            linkedHashMap.put("request_page", String.valueOf(bundle.getInt("request_page", -1)));
            linkedHashMap.put(PushMessageHelper.ERROR_TYPE, bundle.getString(PushMessageHelper.ERROR_TYPE, ""));
            linkedHashMap.put("error_msg", bundle.getString("error_msg", ""));
            linkedHashMap.put(Scene.SCENE_SERVICE, bundle.getString(Scene.SCENE_SERVICE, ""));
            linkedHashMap.put("status", bundle.getString("status", ""));
        }
        return linkedHashMap;
    }

    public static void LIZIZ(long j, Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        C1027740ck5 c1027740ck5 = new C1027740ck5();
        c1027740ck5.LJ = j;
        c1027740ck5.LIZ(LIZ(bundle));
        c1027740ck5.LJI();
    }

    public static void LIZLLL(Bundle bundle, C20660015m7 c20660015m7) {
        String str;
        C20661015mH c20661015mHLIZ;
        C20659815m5 c20659815m5LJFF;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        C20658815lv c20658815lv = new C20658815lv();
        if (c20660015m7 != null && (c20661015mHLIZ = c20660015m7.LIZ()) != null && (c20659815m5LJFF = c20661015mHLIZ.LJFF()) != null && c20659815m5LJFF.LIZLLL()) {
            str = "marketing_share";
        } else {
            str = "general_share";
        }
        c20658815lv.LJ = str;
        c20658815lv.LIZ(LIZ(bundle));
        c20658815lv.LJI();
    }

    public static void LJFF(Bundle bundle, String errorType, String errorLog) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        Intrinsics.checkNotNullParameter(errorLog, "errorLog");
        bundle.putString(PushMessageHelper.ERROR_TYPE, errorType);
        ECommerceLogUtil.INSTANCE.getClass();
        ECLogService eCLogService = ECLogService.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(ECommerceScene.COMMENT.getTag());
        sb.append('_');
        sb.append("screen_shot_qr_fail");
        eCLogService.tag(StringBuilderCache.release(sb)).i(errorLog);
        C0O4A c0o4a = new C0O4A() { // from class: X.15lx
            @Override // X.C0O4A
            public final void LJ() {
            }
        };
        c0o4a.LIZ(LIZ(bundle));
        c0o4a.LJI();
    }

    public static void LJ(String errorCode, Bundle bundle, String errorType, String errorMsg, String errorLog) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(errorLog, "errorLog");
        bundle.putString(PushMessageHelper.ERROR_TYPE, errorType);
        bundle.putString("error_code", errorCode);
        bundle.putString("error_msg", errorMsg);
        ECommerceLogUtil.INSTANCE.iForCommentScene("before_share_fail", errorLog);
        LIZJ(bundle);
    }
}
