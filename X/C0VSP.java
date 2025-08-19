package X;

import com.ss.android.ugc.aweme.account.constant.PlatformMno;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0VSP, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VSP {
    @JvmStatic
    public static String LIZ(int i) {
        PlatformMno platformMno = PlatformMno.MOBILE;
        if (i == platformMno.getMnoType()) {
            return platformMno.getPlatform();
        }
        PlatformMno platformMno2 = PlatformMno.UNICOM;
        if (i == platformMno2.getMnoType()) {
            return platformMno2.getPlatform();
        }
        PlatformMno platformMno3 = PlatformMno.TELECOM;
        if (i == platformMno3.getMnoType()) {
            return platformMno3.getPlatform();
        }
        return PlatformMno.OTHERS.getPlatform();
    }
}
