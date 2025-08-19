package X;

import Y.AComparatorS65S0000000_11;
import Y.AObjectS137S0000000_46;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.BitmapFactory;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.Lists;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0mJt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1395900mJt {
    public static C1392740mEn[] LIZIZ(String str, boolean z) throws Resources.NotFoundException {
        TypedArray typedArrayObtainTypedArray = C2317371Fga.LIZ.getResources().obtainTypedArray(((Integer) AwemePaasTargetUtilsKt.call(new AObjectS137S0000000_46(11))).intValue());
        int length = typedArrayObtainTypedArray.length();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < length; i++) {
            C1392740mEn c1392740mEn = new C1392740mEn();
            c1392740mEn.LIZ(str, BitmapFactory.decodeResource(C2317371Fga.LIZ.getResources(), typedArrayObtainTypedArray.getResourceId(i, 0), null), z);
            arrayList.add(c1392740mEn);
        }
        typedArrayObtainTypedArray.recycle();
        return (C1392740mEn[]) arrayList.toArray(new C1392740mEn[arrayList.size()]);
    }

    public static String[] LIZJ(C1392740mEn[] c1392740mEnArr, String str, String str2) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < c1392740mEnArr.length; i++) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str2);
            sb.append(i);
            sb.append(".png");
            String path = new File(str, StringBuilderCache.release(sb)).getPath();
            if (c1392740mEnArr[i].LIZIZ(path)) {
                arrayList.add(path);
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public static String[] LIZ(String str, String str2, String str3, String str4, boolean z) {
        C1392740mEn[] c1392740mEnArrLIZIZ;
        int i;
        ArrayList arrayList = null;
        if (FileUtils.LIZJ(str4)) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it = ArrayIteratorKt.iterator(new File(str4).listFiles());
            while (it.hasNext()) {
                File file = (File) it.next();
                if (!file.isHidden()) {
                    String name = file.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    if (StringsKt__StringsJVMKt.startsWith$default(name, "dynamic_watermark_", false, 2, null)) {
                        String path = file.getPath();
                        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
                        if (StringsKt__StringsJVMKt.endsWith$default(path, ".png", false, 2, null)) {
                            String name2 = file.getName();
                            Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                            String strSubstringBeforeLast$default = StringsKt__StringsKt.substringBeforeLast$default(StringsKt__StringsKt.substringAfterLast$default(name2, "dynamic_watermark_", (String) null, 2, (Object) null), ".png", (String) null, 2, (Object) null);
                            if (StringsKt__StringNumberConversionsKt.toIntOrNull(strSubstringBeforeLast$default) == null) {
                                i = 0;
                            } else {
                                i = Integer.parseInt(strSubstringBeforeLast$default);
                            }
                            String path2 = file.getPath();
                            Intrinsics.checkNotNullExpressionValue(path2, "getPath(...)");
                            arrayList2.add(new C0IQX(i, path2));
                        }
                    }
                }
            }
            if (arrayList2.size() > 1) {
                CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList2, new AComparatorS65S0000000_11(5));
            }
            arrayList = arrayList2;
        }
        if (Lists.isEmpty(arrayList)) {
            c1392740mEnArrLIZIZ = LIZIZ(str, z);
        } else {
            ArrayList arrayList3 = new ArrayList();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                C1392740mEn c1392740mEn = new C1392740mEn();
                c1392740mEn.LIZ(str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(((C0IQX) arrayList.get(i2)).LIZIZ), z);
                arrayList3.add(c1392740mEn);
            }
            c1392740mEnArrLIZIZ = (C1392740mEn[]) arrayList3.toArray(new C1392740mEn[arrayList3.size()]);
        }
        return LIZJ(c1392740mEnArrLIZIZ, str2, str3);
    }
}
