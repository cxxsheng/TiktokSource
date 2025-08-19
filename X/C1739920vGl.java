package X;

import O.O;
import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vGl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1739920vGl {
    public static C1739920vGl LIZJ;
    public static volatile long LIZLLL;
    public final SharedPreferences LIZ;
    public final SharedPreferences LIZIZ;

    public final List<Emoji> LIZIZ() {
        return C1742360vKh.LIZIZ(Emoji[].class, this.LIZ.getString("recent_gif_emojis", ""));
    }

    public C1739920vGl() {
        LIZLLL = C1740940vIP.LIZLLL();
        Context contextLIZJ = C1740710vI2.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme_emoji_");
        sb.append(LIZLLL);
        this.LIZ = KevaSpAopHook.getSharedPreferences(contextLIZJ, StringBuilderCache.release(sb), 0);
        this.LIZIZ = KevaSpAopHook.getSharedPreferences(C1740710vI2.LIZJ(), "aweme_emoji", 0);
    }

    public static synchronized C1739920vGl LIZ() {
        long jLIZLLL = C1740940vIP.LIZLLL();
        if (LIZJ == null || jLIZLLL != LIZLLL) {
            synchronized (C1739920vGl.class) {
                if (LIZJ == null || jLIZLLL != LIZLLL) {
                    LIZJ = new C1739920vGl();
                }
            }
        }
        return LIZJ;
    }

    public final List<String> LIZJ() {
        String emojiText = this.LIZ.getString("recent_system_small_emojis", "");
        try {
            return C1742360vKh.LIZIZ(String[].class, emojiText);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.ut.bus", "grec5syssma1emo", "java/lang/Exception", ProfileManager.VERSION);
            ArrayList arrayList = new ArrayList();
            IMLog.e(e);
            Lazy lazy = EmojiBusinessMobHelper.LIZ;
            Intrinsics.checkNotNullParameter(emojiText, "emojiText");
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            InterfaceC1866720yZH mobEvent = platformAbility.getMobEvent();
            C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
            c1849320y7DLJI.LJJIFFI("invalid_emoji_text", emojiText);
            mobEvent.onEventV3("small_emoji_json_exception", c1849320y7DLJI.builder());
            return arrayList;
        }
    }

    public final void LIZLLL(List<String> list) {
        if (list != null && !list.isEmpty()) {
            try {
                this.LIZ.edit().putString("recent_hades_emoji_list", C1742360vKh.LIZJ(list)).commit();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.ut.bus", "serec5hademkli", "java/lang/Exception", ProfileManager.VERSION);
                IMLog.LIZJ(O.C("setRecentHadesEmojiKeyList failed.reason->", e.getMessage()));
            }
        }
    }

    public final void LJ(C1739510vG6 c1739510vG6) {
        List listLIZIZ = C1742360vKh.LIZIZ(C1739510vG6[].class, this.LIZ.getString("single_heycan_emoji_data", ""));
        if (listLIZIZ.isEmpty()) {
            listLIZIZ.add(c1739510vG6);
        } else {
            listLIZIZ.remove(c1739510vG6);
            listLIZIZ.add(0, c1739510vG6);
            if (listLIZIZ.size() > 20) {
                listLIZIZ = listLIZIZ.subList(0, 20);
            }
        }
        this.LIZ.edit().putString("single_heycan_emoji_data", C1742360vKh.LIZJ(listLIZIZ)).commit();
    }
}
