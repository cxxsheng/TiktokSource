package X;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0IbE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C473770IbE {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String currentVersion, String filesDir) {
        Intrinsics.checkNotNullParameter(currentVersion, "currentVersion");
        Intrinsics.checkNotNullParameter(filesDir, "filesDir");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("try clean package, current= ");
        sb.append(currentVersion);
        BdpLogger.i("StarkFilesystem", StringBuilderCache.release(sb));
        File file = new File(filesDir);
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                Intrinsics.checkNotNullExpressionValue(file2, "dirs[i]");
                String str = String.format("check dir %s, currentversion %s", Arrays.copyOf(new Object[]{file2.getPath(), currentVersion}, 2));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                BdpLogger.d("StarkFilesystem", str);
                String filename = file2.getName();
                if (!Intrinsics.areEqual(filename, "0")) {
                    Intrinsics.checkNotNullExpressionValue(filename, "filename");
                    String[] strArr = (String[]) StringsKt__StringsKt.split$default((CharSequence) filename, new String[]{"."}, false, 0, 6, (Object) null).toArray(new String[0]);
                    if (strArr.length == 3) {
                        int length = strArr.length;
                        int i = 0;
                        while (true) {
                            if (i < length) {
                                Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(strArr[i]);
                                if (intOrNull != null) {
                                    intOrNull.intValue();
                                    i++;
                                }
                            } else if (!TextUtils.equals(filename, currentVersion)) {
                            }
                        }
                    }
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Del dir ");
                    sb2.append(file2.getPath());
                    BdpLogger.i("StarkFilesystem", StringBuilderCache.release(sb2));
                    C491680J9v.LIZLLL(file2);
                }
            }
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Clear External file dir but dir is invalid:");
        sb3.append(file.getPath());
        BdpLogger.e("StarkFilesystem", StringBuilderCache.release(sb3));
    }
}
