package X;

import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.13ZG, reason: invalid class name */
/* loaded from: classes36.dex */
public class C13ZG {
    public int LIZ;
    public int LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public final StringBuffer LJ = new StringBuffer();
    public final StringBuffer LJFF = new StringBuffer();

    public final void LIZ(String str) {
        if (!TextUtils.isEmpty(str)) {
            StringBuffer stringBuffer = this.LJFF;
            stringBuffer.append(str);
            stringBuffer.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
    }

    public final void LIZIZ(String str) {
        if (!TextUtils.isEmpty(str)) {
            StringBuffer stringBuffer = this.LJ;
            stringBuffer.append(str);
            stringBuffer.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
    }
}
