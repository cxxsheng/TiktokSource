package X;

import android.text.TextUtils;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonSyntaxException;
import java.io.File;

/* renamed from: X.0sfd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1640020sfd {
    public static final /* synthetic */ int LIZ = 0;

    public static C2354491GzM LIZ(String str) {
        if (str != null) {
            String strLIZ = C443490HKm.LIZ(str);
            if (new File(strLIZ).exists()) {
                String strLIZJ = C443490HKm.LIZJ(strLIZ);
                if (!TextUtils.isEmpty(strLIZJ)) {
                    try {
                        C1640320sg7 c1640320sg7 = (C1640320sg7) GsonProtectorUtils.fromJson(C0E5W.LIZJ, strLIZJ, C1640320sg7.class);
                        if (c1640320sg7 != null) {
                            int i = C1621630sBy.LJI().getResources().getConfiguration().orientation;
                            if (i != 1) {
                                if (i != 2) {
                                    return null;
                                }
                                if (PadConfigUtils.LIZJ()) {
                                    return c1640320sg7.LIZ;
                                }
                                return c1640320sg7.LIZIZ;
                            }
                            return c1640320sg7.LIZ;
                        }
                    } catch (JsonSyntaxException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.ef.ut.gif12", "g", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                        C21223317um.LIZJ(2, "GiftAudioVibrateSwitchUtils", null, e);
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:141:0x016c, code lost:
    
        if (android.text.TextUtils.isEmpty(r0) == false) goto L142;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0163 A[Catch: JsonSyntaxException -> 0x0171, TryCatch #0 {JsonSyntaxException -> 0x0171, blocks: (B:9:0x001e, B:11:0x002a, B:15:0x0041, B:17:0x0047, B:19:0x004b, B:21:0x004f, B:23:0x0057, B:25:0x005b, B:27:0x005f, B:29:0x0067, B:52:0x009a, B:54:0x009e, B:55:0x00a0, B:142:0x016e, B:32:0x006c, B:34:0x0070, B:36:0x0074, B:38:0x007c, B:40:0x0080, B:42:0x0084, B:44:0x008c, B:47:0x0091, B:49:0x0095, B:59:0x00aa, B:61:0x00ae, B:63:0x00b2, B:65:0x00ba, B:67:0x00be, B:69:0x00c2, B:71:0x00ca, B:94:0x00fd, B:96:0x0101, B:97:0x0103, B:74:0x00cf, B:76:0x00d3, B:78:0x00d7, B:80:0x00df, B:82:0x00e3, B:84:0x00e7, B:86:0x00ef, B:89:0x00f4, B:91:0x00f8, B:101:0x010c, B:103:0x0110, B:105:0x0114, B:107:0x011c, B:109:0x0120, B:111:0x0124, B:113:0x012c, B:136:0x015f, B:138:0x0163, B:139:0x0165, B:116:0x0131, B:118:0x0135, B:120:0x0139, B:122:0x0141, B:124:0x0145, B:126:0x0149, B:128:0x0151, B:131:0x0156, B:133:0x015a), top: B:147:0x001e }] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009e A[Catch: JsonSyntaxException -> 0x0171, TryCatch #0 {JsonSyntaxException -> 0x0171, blocks: (B:9:0x001e, B:11:0x002a, B:15:0x0041, B:17:0x0047, B:19:0x004b, B:21:0x004f, B:23:0x0057, B:25:0x005b, B:27:0x005f, B:29:0x0067, B:52:0x009a, B:54:0x009e, B:55:0x00a0, B:142:0x016e, B:32:0x006c, B:34:0x0070, B:36:0x0074, B:38:0x007c, B:40:0x0080, B:42:0x0084, B:44:0x008c, B:47:0x0091, B:49:0x0095, B:59:0x00aa, B:61:0x00ae, B:63:0x00b2, B:65:0x00ba, B:67:0x00be, B:69:0x00c2, B:71:0x00ca, B:94:0x00fd, B:96:0x0101, B:97:0x0103, B:74:0x00cf, B:76:0x00d3, B:78:0x00d7, B:80:0x00df, B:82:0x00e3, B:84:0x00e7, B:86:0x00ef, B:89:0x00f4, B:91:0x00f8, B:101:0x010c, B:103:0x0110, B:105:0x0114, B:107:0x011c, B:109:0x0120, B:111:0x0124, B:113:0x012c, B:136:0x015f, B:138:0x0163, B:139:0x0165, B:116:0x0131, B:118:0x0135, B:120:0x0139, B:122:0x0141, B:124:0x0145, B:126:0x0149, B:128:0x0151, B:131:0x0156, B:133:0x015a), top: B:147:0x001e }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0101 A[Catch: JsonSyntaxException -> 0x0171, TryCatch #0 {JsonSyntaxException -> 0x0171, blocks: (B:9:0x001e, B:11:0x002a, B:15:0x0041, B:17:0x0047, B:19:0x004b, B:21:0x004f, B:23:0x0057, B:25:0x005b, B:27:0x005f, B:29:0x0067, B:52:0x009a, B:54:0x009e, B:55:0x00a0, B:142:0x016e, B:32:0x006c, B:34:0x0070, B:36:0x0074, B:38:0x007c, B:40:0x0080, B:42:0x0084, B:44:0x008c, B:47:0x0091, B:49:0x0095, B:59:0x00aa, B:61:0x00ae, B:63:0x00b2, B:65:0x00ba, B:67:0x00be, B:69:0x00c2, B:71:0x00ca, B:94:0x00fd, B:96:0x0101, B:97:0x0103, B:74:0x00cf, B:76:0x00d3, B:78:0x00d7, B:80:0x00df, B:82:0x00e3, B:84:0x00e7, B:86:0x00ef, B:89:0x00f4, B:91:0x00f8, B:101:0x010c, B:103:0x0110, B:105:0x0114, B:107:0x011c, B:109:0x0120, B:111:0x0124, B:113:0x012c, B:136:0x015f, B:138:0x0163, B:139:0x0165, B:116:0x0131, B:118:0x0135, B:120:0x0139, B:122:0x0141, B:124:0x0145, B:126:0x0149, B:128:0x0151, B:131:0x0156, B:133:0x015a), top: B:147:0x001e }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0109  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZIZ(java.lang.String r8) {
        /*
            Method dump skipped, instructions count: 387
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1640020sfd.LIZIZ(java.lang.String):int");
    }
}
