package X;

import com.ss.android.ugc.aweme.music.core.download.TTMusicFileLoader;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13lo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20148513lo implements InterfaceC1095190eUs {
    public final TTMusicFileLoader LIZ = TTMusicFileLoader.LJII.getValue();

    @Override // X.InterfaceC1095190eUs
    public final String LIZ(String key, List<String> list) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (list != null && !list.isEmpty()) {
            C20141413kf c20141413kfLIZIZ = C20141413kf.LIZIZ();
            String[] strArr = (String[]) list.toArray(new String[0]);
            String strLIZLLL = c20141413kfLIZIZ.LIZLLL(key, true, (String[]) Arrays.copyOf(strArr, strArr.length));
            Intrinsics.checkNotNull(strLIZLLL);
            return strLIZLLL;
        }
        return "";
    }
}
