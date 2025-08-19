package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.shortvideo.beauty.BeautifySegmentInfo;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TM4, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TM4 {
    public static final BeautifySegmentInfo LIZ(C0TM6 c0tm6) {
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(c0tm6, "<this>");
        BeautifySegmentInfo beautifySegmentInfo = new BeautifySegmentInfo("", "", "", "", "", "", "", false, false, false, false, "", "");
        for (C0TM5 c0tm5 : c0tm6.LIZIZ()) {
            if (!c0tm5.LIZLLL().isEmpty()) {
                beautifySegmentInfo.setBeautify(true);
            }
            String strLJII = c0tm5.LJII();
            int iHashCode = strLJII.hashCode();
            if (iHashCode != 1032581) {
                if (iHashCode != 1051342) {
                    if (iHashCode == 38442520 && strLJII.equals("风格妆")) {
                        beautifySegmentInfo.setMobShootMakeupName(TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, c0tm5.LIZLLL()));
                        beautifySegmentInfo.setMobShootMakeupValue(TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, c0tm5.LJ()));
                    }
                } else if (strLJII.equals("美颜")) {
                    beautifySegmentInfo.setMobShootBeautifyName(TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, c0tm5.LIZLLL()));
                    beautifySegmentInfo.setMobShootBeautifyValue(TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, c0tm5.LJ()));
                    if (c0tm5.LIZ()) {
                        strLIZIZ = "自定义";
                    } else {
                        strLIZIZ = c0tm5.LIZIZ();
                    }
                    beautifySegmentInfo.setMobShootBeautifyCategory(strLIZIZ);
                    beautifySegmentInfo.setMobShootBeautifyStyleId(c0tm5.LJFF());
                    beautifySegmentInfo.setMobShootBeautifyStyleName(c0tm5.LJI());
                }
            } else if (strLJII.equals("美体")) {
                beautifySegmentInfo.setMobShootBodyShapeNameList(TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, c0tm5.LIZLLL()));
                beautifySegmentInfo.setMobShootBodyShapeValueList(TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, c0tm5.LJ()));
            }
        }
        return beautifySegmentInfo;
    }
}
