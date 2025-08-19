package X;

import android.net.Uri;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0Kv9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C537080Kv9 {
    public static final String LIZ(String resName) {
        Intrinsics.checkNotNullParameter(resName, "resName");
        String channelPath = GeckoUtils.getChannelPath(C1532150pre.LJ.LIZ(), "poi_detail_header");
        if (TextUtils.isEmpty(channelPath)) {
            return null;
        }
        File file = new File(channelPath);
        if (file.exists()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null && fileArrListFiles.length != 0) {
                File[] fileArrListFiles2 = file.listFiles();
                Intrinsics.checkNotNull(fileArrListFiles2);
                for (File file2 : fileArrListFiles2) {
                    if (StringsKt__StringsJVMKt.equals(resName, file2.getName(), true)) {
                        String string = Uri.fromFile(file2).toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        return string;
                    }
                }
            }
        }
        return null;
    }
}
