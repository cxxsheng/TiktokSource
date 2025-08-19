package X;

import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GJP, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GJP {
    public static final Keva LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ai_lora_multi_portrait_keva", 1);

    public static void LIZ() {
        String currentUserID = C2268221DjV.LIZ().getAccountService().getCurrentUserID();
        Keva keva = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(currentUserID);
        sb.append("_publish");
        keva.erase(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(currentUserID);
        sb2.append("_switch");
        keva.erase(StringBuilderCache.release(sb2));
        C0GIK c0gik = C0GIK.LIZIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("publish - clearPublishModelId userId: ");
        sb3.append(currentUserID);
        C1G59.LJIILJJIL(c0gik, "ai_lora_multi_portrait_keva", StringBuilderCache.release(sb3));
    }

    public static String LIZIZ() {
        String currentUserID = C2268221DjV.LIZ().getAccountService().getCurrentUserID();
        Keva keva = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(currentUserID);
        sb.append("_default");
        String string = keva.getString(StringBuilderCache.release(sb), null);
        C0GIK c0gik = C0GIK.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("default - getDefaultModelId: ");
        sb2.append(string);
        sb2.append(" userId: ");
        sb2.append(currentUserID);
        C1G59.LJIILJJIL(c0gik, "ai_lora_multi_portrait_keva", StringBuilderCache.release(sb2));
        return string;
    }

    public static Integer LIZJ() {
        String currentUserID = C2268221DjV.LIZ().getAccountService().getCurrentUserID();
        Keva keva = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(currentUserID);
        sb.append("_count");
        int i = keva.getInt(StringBuilderCache.release(sb), 0);
        C0GIK c0gik = C0GIK.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("count - count: ");
        sb2.append(i);
        sb2.append(" userId: ");
        sb2.append(currentUserID);
        ToolsLogUtil.i(c0gik, "ai_lora_multi_portrait_keva", StringBuilderCache.release(sb2));
        return Integer.valueOf(i);
    }

    public static String LIZLLL() {
        String currentUserID = C2268221DjV.LIZ().getAccountService().getCurrentUserID();
        Keva keva = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(currentUserID);
        sb.append("_publish");
        String string = keva.getString(StringBuilderCache.release(sb), null);
        if (string == null) {
            C0GIK c0gik = C0GIK.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getPublishModelId: ");
            sb2.append(Log.getStackTraceString(new Exception()));
            C1G59.LJII(c0gik, "ai_lora_multi_portrait_keva", StringBuilderCache.release(sb2));
        }
        C0GIK c0gik2 = C0GIK.LIZIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("publish - getPublishModelId: ");
        sb3.append(string);
        sb3.append(" userId: ");
        sb3.append(currentUserID);
        C1G59.LJIILJJIL(c0gik2, "ai_lora_multi_portrait_keva", StringBuilderCache.release(sb3));
        return string;
    }

    public static String LJ() {
        String currentUserID = C2268221DjV.LIZ().getAccountService().getCurrentUserID();
        Keva keva = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(currentUserID);
        sb.append("_switch");
        String string = keva.getString(StringBuilderCache.release(sb), null);
        C0GIK c0gik = C0GIK.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("switch - getUserSwitchModelId: ");
        sb2.append(string);
        sb2.append(" userId: ");
        sb2.append(currentUserID);
        ToolsLogUtil.i(c0gik, "ai_lora_multi_portrait_keva", StringBuilderCache.release(sb2));
        return string;
    }

    public static void LJFF(String modelId) {
        Intrinsics.checkNotNullParameter(modelId, "modelId");
        String currentUserID = C2268221DjV.LIZ().getAccountService().getCurrentUserID();
        String currentUserID2 = C2268221DjV.LIZ().getAccountService().getCurrentUserID();
        Keva keva = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(currentUserID2);
        sb.append("_list");
        String[] stringArray = keva.getStringArray(StringBuilderCache.release(sb), new String[]{""});
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        List mutableList = ArraysKt___ArraysKt.toMutableList(stringArray);
        mutableList.add(modelId);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(currentUserID);
        sb2.append("_list");
        keva.storeStringArray(StringBuilderCache.release(sb2), (String[]) mutableList.toArray(new String[0]));
    }

    public static void LJI(String str) {
        String currentUserID = C2268221DjV.LIZ().getAccountService().getCurrentUserID();
        if (str != null && !Intrinsics.areEqual(LIZIZ(), str)) {
            Keva keva = LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(currentUserID);
            sb.append("_default");
            keva.storeString(StringBuilderCache.release(sb), str);
            C0GIK c0gik = C0GIK.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("default - setDefaultModelId: ");
            sb2.append(str);
            sb2.append(" userId: ");
            sb2.append(currentUserID);
            C1G59.LJIILJJIL(c0gik, "ai_lora_multi_portrait_keva", StringBuilderCache.release(sb2));
            return;
        }
        C0GIK c0gik2 = C0GIK.LIZIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("default - setDefaultModelId: ");
        sb3.append(str);
        sb3.append(" userId: ");
        sb3.append(currentUserID);
        C1G59.LJIILJJIL(c0gik2, "ai_lora_multi_portrait_keva", StringBuilderCache.release(sb3));
    }

    public static void LJII(int i) {
        String currentUserID = C2268221DjV.LIZ().getAccountService().getCurrentUserID();
        Keva keva = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(currentUserID);
        sb.append("_count");
        keva.storeInt(StringBuilderCache.release(sb), i);
        C0GIK c0gik = C0GIK.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("count - count: ");
        sb2.append(i);
        sb2.append(" userId: ");
        sb2.append(currentUserID);
        ToolsLogUtil.i(c0gik, "ai_lora_multi_portrait_keva", StringBuilderCache.release(sb2));
    }

    public static void LJIIIZ(String str) {
        if (str != null && !Intrinsics.areEqual(LJ(), str)) {
            String currentUserID = C2268221DjV.LIZ().getAccountService().getCurrentUserID();
            Keva keva = LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(currentUserID);
            sb.append("_switch");
            keva.storeString(StringBuilderCache.release(sb), str);
            C0GIK c0gik = C0GIK.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("switch - setUserSwitchModelId: ");
            sb2.append(str);
            sb2.append(" userId: ");
            sb2.append(currentUserID);
            ToolsLogUtil.i(c0gik, "ai_lora_multi_portrait_keva", StringBuilderCache.release(sb2));
        }
    }

    public static void LJIIIIZZ(String str) {
        String currentUserID = C2268221DjV.LIZ().getAccountService().getCurrentUserID();
        if (str != null && !Intrinsics.areEqual(LIZLLL(), str)) {
            Keva keva = LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(currentUserID);
            sb.append("_publish");
            keva.storeString(StringBuilderCache.release(sb), str);
            C0GIK c0gik = C0GIK.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("publish - setPublishModelId: ");
            sb2.append(str);
            sb2.append(" userId: ");
            sb2.append(currentUserID);
            C1G59.LJIILJJIL(c0gik, "ai_lora_multi_portrait_keva", StringBuilderCache.release(sb2));
            return;
        }
        C0GIK c0gik2 = C0GIK.LIZIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("setPublishModelId: ");
        sb3.append(Log.getStackTraceString(new Exception()));
        C1G59.LJII(c0gik2, "ai_lora_multi_portrait_keva", StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("publish - setPublishModelId: ");
        sb4.append(str);
        sb4.append(" userId: ");
        sb4.append(currentUserID);
        C1G59.LJIILJJIL(c0gik2, "ai_lora_multi_portrait_keva", StringBuilderCache.release(sb4));
    }
}
