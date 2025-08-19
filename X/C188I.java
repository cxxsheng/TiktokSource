package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.chat.view.dtxt.utils.DouSystemEmojiUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.viewholder.ReadStateEmojiBreakExpr;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;
import kotlin.Lazy;

/* renamed from: X.188I, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C188I {
    public static final Set<Character> LIZ = new HashSet();

    public C188I() {
        int i = 0;
        do {
            ((HashSet) LIZ).add(Character.valueOf("，。、；：,.;”’!?！？)）".charAt(i)));
            i++;
        } while (i < 16);
    }

    public static boolean LIZIZ(Character ch) {
        if ((ch.charValue() >= '0' && ch.charValue() <= '9') || (ch.charValue() >= 'a' && ch.charValue() <= 'z')) {
            return true;
        }
        if (ch.charValue() >= 'A' && ch.charValue() <= 'Z') {
            return true;
        }
        return false;
    }

    public static boolean LIZ(String str) {
        boolean zFind = false;
        if (((Boolean) ReadStateEmojiBreakExpr.LIZ.getValue()).booleanValue()) {
            try {
                zFind = C194978119x.LIZJ().matcher(str).find();
                return zFind;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.rel.uit1.CharacterUtil", "containEmojiCharacter", "java/lang/Throwable", ProfileManager.VERSION);
                return zFind;
            }
        }
        Lazy lazy = DouSystemEmojiUtils.LIZ;
        if (str != null && str.length() != 0) {
            try {
                zFind = ((Pattern) DouSystemEmojiUtils.LIZ.getValue()).matcher(str).find();
                return zFind;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.v.dtx.ut.dou18", "iscon11sys2em", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return zFind;
    }
}
