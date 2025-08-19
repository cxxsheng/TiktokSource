package X;

import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Arrays;
import java.util.List;

/* renamed from: X.01fX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public class C432801fX {
    public final List<String> LIZ;

    public C432801fX() {
        String str = C00FD.LIZ;
        if (!TextUtils.isEmpty(str)) {
            this.LIZ = Arrays.asList(str.split(Constants.ACCEPT_TIME_SEPARATOR_SP));
        }
    }
}
