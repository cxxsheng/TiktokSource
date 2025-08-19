package X;

import Y.ACListenerS540S0100000_12;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.target.adapt.TargetSdkAdaptKt;
import com.ss.android.ugc.dynamic.network.api.ActivityInfoApi;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS12S0401000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0Ks2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C535150Ks2 {
    public static final List<String> LIZLLL(ActivityInfoApi.ActivityInfo activityInfo) {
        ActivityInfoApi.TemplateConfig templateConfig;
        ActivityInfoApi.ShootConfig shootConfig;
        ActivityInfoApi.TemplateConfig templateConfig2;
        ActivityInfoApi.ShootConfig shootConfig2;
        ActivityInfoApi.TemplateConfig templateConfig3;
        ActivityInfoApi.ShootConfig shootConfig3;
        ArrayList arrayList = new ArrayList();
        if (activityInfo == null) {
            return arrayList;
        }
        ActivityInfoApi.CommonConfig commonConfig = activityInfo.getCommonConfig();
        if (commonConfig != null && (templateConfig3 = commonConfig.getTemplateConfig()) != null && (shootConfig3 = templateConfig3.getShootConfig()) != null && shootConfig3.getCheckCameraAuth()) {
            arrayList.add("android.permission.CAMERA");
        }
        ActivityInfoApi.CommonConfig commonConfig2 = activityInfo.getCommonConfig();
        if (commonConfig2 != null && (templateConfig2 = commonConfig2.getTemplateConfig()) != null && (shootConfig2 = templateConfig2.getShootConfig()) != null && shootConfig2.getCheckMicroAuth()) {
            arrayList.add("android.permission.RECORD_AUDIO");
        }
        ActivityInfoApi.CommonConfig commonConfig3 = activityInfo.getCommonConfig();
        if (commonConfig3 != null && (templateConfig = commonConfig3.getTemplateConfig()) != null && (shootConfig = templateConfig.getShootConfig()) != null && shootConfig.getCheckStorageAuth()) {
            arrayList.add("android.permission.READ_EXTERNAL_STORAGE");
        }
        return arrayList;
    }

    public static final List LIZIZ(Context activity, List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(activity, "activity");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (Intrinsics.areEqual(obj, "storage")) {
                if (TargetSdkAdaptKt.needAdaptToTarget33()) {
                    arrayList.add("android.permission.READ_MEDIA_VIDEO");
                    arrayList.add("android.permission.READ_MEDIA_IMAGES");
                    if (Build.VERSION.SDK_INT >= 34) {
                        arrayList.add("android.permission.READ_MEDIA_VISUAL_USER_SELECTED");
                    }
                } else {
                    arrayList.add("android.permission.READ_EXTERNAL_STORAGE");
                }
            } else {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final List LIZJ(Context context, int i, List dynamicPermissionToCheck) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dynamicPermissionToCheck, "dynamicPermissionToCheck");
        ArrayList arrayList = new ArrayList();
        if (dynamicPermissionToCheck.contains("android.permission.CAMERA") && !CreativePermissionManager.LJ(i, context)) {
            arrayList.add("android.permission.CAMERA");
        }
        if (dynamicPermissionToCheck.contains("android.permission.RECORD_AUDIO") && !CreativePermissionManager.LIZLLL(i, context)) {
            arrayList.add("android.permission.RECORD_AUDIO");
        }
        if (dynamicPermissionToCheck.contains("storage")) {
            if (TargetSdkAdaptKt.needAdaptToTarget33()) {
                if (!CreativePermissionManager.LJIIJ(i, context) || !CreativePermissionManager.LJIIL(i, context)) {
                    arrayList.add("storage");
                }
            } else if (!CreativePermissionManager.LJIIJJI(i, context)) {
                arrayList.add("storage");
                return arrayList;
            }
        }
        return arrayList;
    }

    public static final void LJFF(boolean z, StringBuilder sb, Ref.IntRef intRef, String str) {
        if (z) {
            StringBuilder sb2 = StringBuilderCache.get();
            int i = intRef.element;
            intRef.element = i + 1;
            sb2.append(i);
            sb2.append((char) 12289);
            sb.append(StringBuilderCache.release(sb2));
        }
        sb.append(str);
        sb.append('\n');
    }

    public static final void LJ(FragmentActivity activity, final Function0 onNegative, Function0 onPositive, String[] permissions) {
        boolean z;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(onNegative, "onNegative");
        Intrinsics.checkNotNullParameter(onPositive, "onPositive");
        StringBuilder sb = new StringBuilder();
        sb.append(activity.getString(R.string.__res_0x7f1166cf));
        sb.append('\n');
        if (permissions.length > 1) {
            z = true;
        } else {
            z = false;
        }
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = 1;
        if (ArraysKt___ArraysKt.contains(permissions, "android.permission.CAMERA")) {
            String string = activity.getString(R.string.__res_0x7f1166ae);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            LJFF(z, sb, intRef, string);
            String string2 = activity.getString(R.string.__res_0x7f1166af);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            LJFF(z, sb, intRef, string2);
        }
        if (ArraysKt___ArraysKt.contains(permissions, "android.permission.RECORD_AUDIO")) {
            String string3 = activity.getString(R.string.__res_0x7f1166c0);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            LJFF(z, sb, intRef, string3);
        }
        if (ArraysKt___ArraysKt.contains(permissions, "storage")) {
            String string4 = activity.getString(R.string.__res_0x7f1166cc);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            LJFF(z, sb, intRef, string4);
            String string5 = activity.getString(R.string.__res_0x7f1166cd);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            LJFF(z, sb, intRef, string5);
        }
        C1DRD c1drd = new C1DRD();
        c1drd.LIZ.LIZ = sb.toString();
        c1drd.LIZ(activity.getString(R.string.__res_0x7f110cca), new ACListenerS540S0100000_12(onNegative, 41));
        c1drd.LIZIZ(activity.getString(R.string.__res_0x7f111e64), new ACListenerS540S0100000_12(onPositive, 42));
        c1drd.LIZ.LJIJJLI = new DialogInterface.OnCancelListener() { // from class: X.0Ks3
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
            }
        };
        CreativeStyleDialogFactory.LIZ(activity, 1101, c1drd).show();
    }

    public static final void LIZ(Function0 allPermissionGrantedCallback, FragmentActivity activity, List permissions, int i, Function0 permissionDeniedCallback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(allPermissionGrantedCallback, "allPermissionGrantedCallback");
        Intrinsics.checkNotNullParameter(permissionDeniedCallback, "permissionDeniedCallback");
        List listLIZJ = LIZJ(activity, i, permissions);
        if (((ArrayList) listLIZJ).isEmpty()) {
            allPermissionGrantedCallback.invoke();
            return;
        }
        final ALambdaS12S0401000_12 aLambdaS12S0401000_12 = new ALambdaS12S0401000_12(allPermissionGrantedCallback, (Function0<Unit>) activity, (FragmentActivity) permissions, (List<String>) i, (int) permissionDeniedCallback, (Function0<Unit>) 1);
        CreativePermissionManager.LJJIIJ();
        CreativePermissionManager.LJJI(activity, (String[]) ((ArrayList) LIZIZ(activity, listLIZJ)).toArray(new String[0]), i, new PermissionResultListener() { // from class: X.07wX
            @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
            public final void onResult(boolean z, List<String> list, List<String> list2) {
                Intrinsics.checkNotNullParameter(list, "<unused var>");
                Intrinsics.checkNotNullParameter(list2, "<unused var>");
                aLambdaS12S0401000_12.invoke(Boolean.valueOf(z));
            }
        });
    }
}
