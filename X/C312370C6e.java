package X;

import com.bytedance.android.livesdk.config.FunctionType2Config;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0C6e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C312370C6e {
    public static FunctionType2Config LIZ() {
        ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(0, 1, 2, 5, 7, 21, 22);
        FunctionType2Config functionType2Config = new FunctionType2Config();
        List<Integer> needChangeUiLayout = functionType2Config.getNeedChangeUiLayout();
        if (needChangeUiLayout != null) {
            needChangeUiLayout.addAll(arrayListArrayListOf);
        }
        Map<String, String> targetFunctionType = functionType2Config.getTargetFunctionType();
        if (targetFunctionType != null) {
            targetFunctionType.put("8_*", "radio");
        }
        Map<String, String> targetFunctionType2 = functionType2Config.getTargetFunctionType();
        if (targetFunctionType2 != null) {
            targetFunctionType2.put("12_*", "party");
        }
        Map<String, String> targetFunctionType3 = functionType2Config.getTargetFunctionType();
        if (targetFunctionType3 != null) {
            targetFunctionType3.put("13_*", "ktv");
        }
        Map<String, String> targetFunctionType4 = functionType2Config.getTargetFunctionType();
        if (targetFunctionType4 != null) {
            targetFunctionType4.put("5_21", "radio");
        }
        Map<String, String> targetFunctionType5 = functionType2Config.getTargetFunctionType();
        if (targetFunctionType5 != null) {
            targetFunctionType5.put("5_22", "party");
        }
        Map<String, String> targetFunctionType6 = functionType2Config.getTargetFunctionType();
        if (targetFunctionType6 != null) {
            targetFunctionType6.put("9_*", "ktv");
        }
        Map<String, String> targetFunctionType7 = functionType2Config.getTargetFunctionType();
        if (targetFunctionType7 != null) {
            targetFunctionType7.put("4_*", "audience");
        }
        return functionType2Config;
    }
}
