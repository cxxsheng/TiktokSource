package X;

import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;

/* renamed from: X.0Imt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C481000Imt {
    public static boolean LIZJ() {
        String appId = HostAppInfoUtil.getHostInfo().getAppId();
        if (appId == null) {
            return false;
        }
        if (!appId.equals("5085") && !appId.equals("5086")) {
            return false;
        }
        return true;
    }

    public static boolean LIZ(String str) {
        if (str == null) {
            return false;
        }
        return str.equals("1128");
    }

    public static boolean LIZIZ(String str) {
        if (str == null) {
            return false;
        }
        return str.equals("2329");
    }
}
