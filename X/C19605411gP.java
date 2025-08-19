package X;

import com.bytedance.android.gamecp.host_api.HostProxy;
import java.util.Map;

/* renamed from: X.11gP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19605411gP {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(Map map) {
        int currentScene = HostProxy.getHostService().getLiveService().getCurrentScene();
        if (currentScene != 4) {
            if (currentScene != 5) {
                if (currentScene != 12) {
                    switch (currentScene) {
                        case 8:
                            map.put("function_type", "radio");
                            break;
                        case 9:
                            map.put("function_type", "ktv");
                            break;
                        case 10:
                            map.put("function_type", "watch");
                            break;
                    }
                    return;
                }
                map.put("function_type", "party");
                return;
            }
            map.put("function_type", "radio");
            if (!HostProxy.getHostService().getLiveService().isEqualOnVoice()) {
                return;
            }
            map.put("function_type", "party");
            return;
        }
        map.put("function_type", "audience");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0178  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(java.lang.String r11, X.C0AED r12) {
        /*
            Method dump skipped, instructions count: 389
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19605411gP.LIZ(java.lang.String, X.0AED):void");
    }
}
