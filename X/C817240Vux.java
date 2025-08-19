package X;

import com.ss.android.ugc.aweme.feed.presenter.DiggRequestParams;

/* renamed from: X.0Vux, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C817240Vux {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(C0W3N c0w3n, String str, int i, boolean z, String str2, String str3, Integer num, Integer num2, String str4, int i2) {
        int iIntValue;
        int iIntValue2;
        boolean zBooleanValue;
        String str5 = str4;
        String str6 = str3;
        String str7 = str2;
        Boolean bool = null;
        if ((i2 & 8) != 0) {
            str7 = null;
        }
        if ((i2 & 16) != 0) {
            str6 = null;
        }
        if ((i2 & 32) != 0) {
            num = 0;
        }
        if ((i2 & 64) != 0) {
            num2 = 0;
        }
        if ((i2 & 128) != 0) {
            str5 = "";
        }
        if ((i2 & 256) != 0) {
            bool = Boolean.FALSE;
        }
        if (c0w3n != null) {
            Object[] objArr = new Object[1];
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            if (num2 != null) {
                iIntValue2 = num2.intValue();
            } else {
                iIntValue2 = 0;
            }
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            objArr[0] = new DiggRequestParams(str, z, i, str6, str7, iIntValue, iIntValue2, str5, zBooleanValue, null, 65024);
            c0w3n.sendRequest(objArr);
        }
    }
}
