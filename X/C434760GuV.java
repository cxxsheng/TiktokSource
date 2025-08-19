package X;

import android.os.Build;
import android.text.TextUtils;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* renamed from: X.0GuV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C434760GuV {
    public static final Boolean LIZ;

    static {
        List listSingletonList;
        String[] strArr = Build.SUPPORTED_ABIS;
        if (strArr != null && strArr.length > 0) {
            listSingletonList = Arrays.asList(strArr);
        } else {
            String str = Build.CPU_ABI2;
            if (!TextUtils.isEmpty(str)) {
                listSingletonList = Collections.singletonList(str);
            } else {
                listSingletonList = Collections.singletonList(Build.CPU_ABI);
            }
        }
        LIZ = Boolean.valueOf(listSingletonList.contains("arm64-v8a"));
    }
}
