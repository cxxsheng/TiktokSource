package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttve.vealgorithm.VEAlgorithm;
import com.ss.android.ttve.vealgorithm.params.VEAlgorithmResult;
import com.ss.android.ttve.vealgorithm.params.VEBachCommonImageParam;
import com.ss.android.ttve.vealgorithm.params.VEBachCommonImageResult;
import com.ss.android.ttve.vealgorithm.params.VEBachCommonImageType;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0TuN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C765920TuN {
    public static float[] LIZ(List resultFileList, String bachType) {
        float[] fArr;
        int i;
        VEBachCommonImageResult vEBachCommonImageResult;
        float[] fArr2;
        Intrinsics.checkNotNullParameter(resultFileList, "resultFileList");
        Intrinsics.checkNotNullParameter(bachType, "bachType");
        if (TextUtils.equals(bachType, "bach_hashtag")) {
            if (C765930TuO.LIZ.length() == 0) {
                ToolsLogUtil.LIZ("tt_hashtag model path empty");
            } else if (StringsKt__StringsJVMKt.startsWith$default(C765930TuO.LIZ, "asset://", false, 2, null)) {
                ToolsLogUtil.LIZ("tt_hashtag model not found");
            } else if (!new File(C765930TuO.LIZ).exists()) {
                ToolsLogUtil.LIZ("tt_hashtag model file path empty");
            }
            return new float[0];
        }
        if (TextUtils.equals(bachType, "bach_smart_soundtrack")) {
            if (C765940TuP.LIZ.length() == 0) {
                ToolsLogUtil.LIZ("tt_smart_soundtrack model path empty");
            } else if (StringsKt__StringsJVMKt.startsWith$default(C765940TuP.LIZ, "asset://", false, 2, null)) {
                ToolsLogUtil.LIZ("tt_smart_soundtrack model not found");
            } else if (!new File(C765940TuP.LIZ).exists()) {
                ToolsLogUtil.LIZ("tt_smart_soundtrack model file path empty");
            }
            return new float[0];
        }
        if (Intrinsics.areEqual(bachType, "bach_hashtag")) {
            fArr = new float[576];
        } else if (Intrinsics.areEqual(bachType, "bach_smart_soundtrack")) {
            fArr = new float[OpenOptimizeTakePhotoMaxH.OPTION_H];
        } else {
            return new float[0];
        }
        Iterator it = resultFileList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            VEAlgorithm vEAlgorithm = new VEAlgorithm();
            VEBachCommonImageParam vEBachCommonImageParam = new VEBachCommonImageParam();
            vEBachCommonImageParam.path = str;
            if (Intrinsics.areEqual(bachType, "bach_smart_soundtrack")) {
                i = VEBachCommonImageType.VEBachAlgorithmTypeSmartSound;
            } else if (Intrinsics.areEqual(bachType, "bach_hashtag")) {
                i = VEBachCommonImageType.VEBachAlgorithmTypeHashTag;
            } else {
                i = VEBachCommonImageType.VEBachAlgorithmTypeNone;
            }
            vEBachCommonImageParam.algorithmType = i;
            vEAlgorithm.init(vEBachCommonImageParam);
            vEAlgorithm.start();
            VEAlgorithmResult result = vEAlgorithm.getResult();
            if ((result instanceof VEBachCommonImageResult) && (vEBachCommonImageResult = (VEBachCommonImageResult) result) != null) {
                float[] fArr3 = vEBachCommonImageResult.vectorResult;
                if (fArr3 != null && fArr3.length != 0) {
                    int length = fArr3.length;
                    for (int i2 = 0; i2 < length; i2++) {
                        if (Float.isNaN(fArr3[i2])) {
                            fArr3[i2] = 0.0f;
                        }
                    }
                }
                if (vEBachCommonImageResult != null && (fArr2 = vEBachCommonImageResult.vectorResult) != null) {
                    int iMin = Math.min(fArr2.length, fArr.length);
                    ArrayList arrayList = new ArrayList(iMin);
                    for (int i3 = 0; i3 < iMin; i3++) {
                        arrayList.add(Float.valueOf(fArr2[i3] + fArr[i3]));
                    }
                    float[] floatArray = CollectionsKt___CollectionsKt.toFloatArray(arrayList);
                    if (floatArray != null) {
                        fArr = floatArray;
                    }
                }
            }
            C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bach VEAlgorithm destroy: ");
            sb.append(vEAlgorithm.hashCode());
            sb.append(", current thread: ");
            sb.append(ThreadMethodProxy.currentThread().getName());
            C1G59.LIZJ(c1776250wDM, StringBuilderCache.release(sb));
            vEAlgorithm.destroy();
        }
        return fArr;
    }
}
