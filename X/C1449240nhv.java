package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0nhv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1449240nhv {
    public static boolean LIZ;
    public static boolean LIZJ;
    public static final Long LIZIZ = new SSettingKey<Long>() { // from class: X.04U5
    }.getValue();
    public static final String[] LIZLLL = {"com.bly.dkplat", "dkplugin.pke.nnp", "com.by.chaos", "com.lbe.parallel", "com.excelliance.dualaid", "com.lody.virtual", "com.qihoo.magic", "com.xuanmutech.fenkai", "info.red.virtual", "com.xunrui.duokai_box", "cn.chuci.and.wkfenshen"};

    public static String LIZ(String str) {
        if (str != null) {
            try {
                String strSubstringBefore$default = StringsKt__StringsKt.substringBefore$default(str, ".com", (String) null, 2, (Object) null);
                if (strSubstringBefore$default != null) {
                    String strSubstringAfter$default = StringsKt__StringsKt.substringAfter$default(strSubstringBefore$default, "://", (String) null, 2, (Object) null);
                    if (strSubstringAfter$default != null) {
                        return strSubstringAfter$default;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.gam.log.spe9", "padom", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return "";
    }
}
