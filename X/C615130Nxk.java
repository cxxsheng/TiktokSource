package X;

import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nxk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C615130Nxk {

    @SerializedName("config_type")
    public final String LIZ;

    @SerializedName("width")
    public final Integer LIZIZ;

    @SerializedName("height")
    public final Integer LIZJ;

    @SerializedName("background_color")
    public final String LIZLLL;

    @SerializedName("corner_radius")
    public final C615170Nxo LJ;

    @SerializedName("actions")
    public final List<C0A9D> LJFF;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final C615140Nxl LJI;

    public final List<C0A9D> LIZ() {
        return this.LJFF;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final AbstractC615220Nxt<?> LIZIZ() {
        int iIntValue;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        String strLJII;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2;
        int iIntValue2;
        Integer numLJIIIZ;
        String strLJIIIIZZ;
        Boolean boolLIZIZ;
        int iIntValue3;
        int iIntValue4;
        int iIntValue5;
        boolean zBooleanValue;
        int iIntValue6;
        Integer numLIZ;
        Boolean boolLIZJ;
        Integer numLJFF;
        Integer numLJI;
        Integer numLJIIJ;
        final ECUrlModel eCUrlModelLJ;
        C615170Nxo c615170NxoLIZLLL;
        Integer num = this.LIZIZ;
        int iIntValue7 = -2;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -2;
        }
        Integer num2 = this.LIZJ;
        if (num2 != null) {
            iIntValue7 = num2.intValue();
        }
        String str = this.LIZLLL;
        boolean zBooleanValue2 = false;
        if (str != null) {
            try {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
            } catch (IllegalArgumentException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.w.po.ent1.WindowFullConfigDTO", "tcolint3", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            }
        } else {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = 0;
        }
        final C615160Nxn c615160NxnLIZ = C615150Nxm.LIZ(this.LJ);
        String str2 = this.LIZ;
        switch (str2.hashCode()) {
            case 102102:
                if (str2.equals("gap")) {
                    return new C615120Nxj(iIntValue);
                }
                return null;
            case 3556653:
                if (str2.equals("text")) {
                    C615140Nxl c615140Nxl = this.LJI;
                    if (c615140Nxl != null) {
                        strLJII = c615140Nxl.LJII();
                    } else {
                        strLJII = null;
                    }
                    C615140Nxl c615140Nxl2 = this.LJI;
                    if (c615140Nxl2 != null && (boolLIZIZ = c615140Nxl2.LIZIZ()) != null) {
                        zBooleanValue2 = boolLIZIZ.booleanValue();
                    }
                    if (strLJII == null) {
                        return null;
                    }
                    C615140Nxl c615140Nxl3 = this.LJI;
                    if (c615140Nxl3 != null && (strLJIIIIZZ = c615140Nxl3.LJIIIIZZ()) != null) {
                        try {
                            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLJIIIIZZ);
                        } catch (IllegalArgumentException e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.a.wi.sho1.w.po.ent1.WindowFullConfigDTO", "tcolint3", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                        }
                    } else {
                        iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = ViewCompat.MEASURED_STATE_MASK;
                    }
                    C615140Nxl c615140Nxl4 = this.LJI;
                    if (c615140Nxl4 != null && (numLJIIIZ = c615140Nxl4.LJIIIZ()) != null) {
                        iIntValue2 = numLJIIIZ.intValue();
                    } else {
                        iIntValue2 = 13;
                    }
                    return new C615240Nxv(iIntValue, iIntValue7, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, c615160NxnLIZ, iIntValue2, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2, strLJII, zBooleanValue2);
                }
                return null;
            case 98629247:
                if (str2.equals("group")) {
                    C615140Nxl c615140Nxl5 = this.LJI;
                    if (c615140Nxl5 != null && (numLJIIJ = c615140Nxl5.LJIIJ()) != null) {
                        iIntValue3 = numLJIIJ.intValue();
                    } else {
                        iIntValue3 = 0;
                    }
                    C615140Nxl c615140Nxl6 = this.LJI;
                    if (c615140Nxl6 != null && (numLJI = c615140Nxl6.LJI()) != null) {
                        iIntValue4 = numLJI.intValue();
                    } else {
                        iIntValue4 = 0;
                    }
                    C615140Nxl c615140Nxl7 = this.LJI;
                    if (c615140Nxl7 != null && (numLJFF = c615140Nxl7.LJFF()) != null) {
                        iIntValue5 = numLJFF.intValue();
                    } else {
                        iIntValue5 = 0;
                    }
                    C615140Nxl c615140Nxl8 = this.LJI;
                    if (c615140Nxl8 != null && (boolLIZJ = c615140Nxl8.LIZJ()) != null) {
                        zBooleanValue = boolLIZJ.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    C615140Nxl c615140Nxl9 = this.LJI;
                    if (c615140Nxl9 != null && (numLIZ = c615140Nxl9.LIZ()) != null) {
                        iIntValue6 = numLIZ.intValue();
                    } else {
                        iIntValue6 = 10;
                    }
                    return new C615250Nxw(iIntValue, iIntValue7, iIntValue3, iIntValue4, iIntValue5, iIntValue6, zBooleanValue, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, c615160NxnLIZ);
                }
                return null;
            case 100313435:
                if (str2.equals("image")) {
                    C615140Nxl c615140Nxl10 = this.LJI;
                    if (c615140Nxl10 != null) {
                        eCUrlModelLJ = c615140Nxl10.LJ();
                    } else {
                        eCUrlModelLJ = null;
                    }
                    C615140Nxl c615140Nxl11 = this.LJI;
                    if (c615140Nxl11 != null) {
                        c615170NxoLIZLLL = c615140Nxl11.LIZLLL();
                    } else {
                        c615170NxoLIZLLL = null;
                    }
                    final C615160Nxn c615160NxnLIZ2 = C615150Nxm.LIZ(c615170NxoLIZLLL);
                    if (eCUrlModelLJ == null) {
                        return null;
                    }
                    final int i = iIntValue;
                    final int i2 = iIntValue7;
                    final int i3 = iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
                    return new AbstractC615220Nxt<C615210Nxs>(i, i2, i3, c615160NxnLIZ, eCUrlModelLJ, c615160NxnLIZ2) { // from class: X.0Nxu
                        {
                            Intrinsics.checkNotNullParameter(c615160NxnLIZ, "cornerRadius");
                            Intrinsics.checkNotNullParameter(eCUrlModelLJ, "url");
                            Intrinsics.checkNotNullParameter(c615160NxnLIZ2, "imageCornerRadius");
                            C615210Nxs c615210Nxs = new C615210Nxs(eCUrlModelLJ, c615160NxnLIZ2);
                        }
                    };
                }
                return null;
            default:
                return null;
        }
    }

    public C615130Nxk(String type, Integer num, Integer num2, String str, C615170Nxo c615170Nxo, List<C0A9D> list, C615140Nxl c615140Nxl) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = num;
        this.LIZJ = num2;
        this.LIZLLL = str;
        this.LJ = c615170Nxo;
        this.LJFF = list;
        this.LJI = c615140Nxl;
    }
}
