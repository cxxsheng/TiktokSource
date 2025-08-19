package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;

/* renamed from: X.01fg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C433701fg {
    public int[] LIZ = new int[0];

    public final void LIZIZ() {
        int[] iArr = this.LIZ;
        if (iArr != null && iArr.length != 0) {
            ArrayList arrayList = new ArrayList();
            for (int i : this.LIZ) {
                if (i > 0 && i < 12) {
                    arrayList.add(Integer.valueOf(i));
                }
            }
            if (arrayList.size() == 0) {
                this.LIZ = null;
                return;
            }
            this.LIZ = new int[arrayList.size()];
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                this.LIZ[i2] = ((Integer) arrayList.get(i2)).intValue();
            }
        }
    }

    public static int[] LIZ(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
            return null;
        }
        String[] strArrSplit = str.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
        if (strArrSplit.length == 0) {
            return null;
        }
        int[] iArr = new int[strArrSplit.length];
        for (int i = 0; i < strArrSplit.length; i++) {
            try {
                iArr[i] = Integer.parseInt(strArrSplit[i]);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.yz.con1.AppConfigManager", "convertStringToIntArray", "java/lang/Throwable", ProfileManager.VERSION);
                return null;
            }
        }
        return iArr;
    }
}
