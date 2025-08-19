package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vIA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1740790vIA {
    public static final C1741080vId LIZ = new C1741080vId();
    public static int LIZIZ;
    public static int LIZJ;
    public static boolean LIZLLL;
    public static String LJ;
    public static boolean LJFF;

    public static boolean LIZ() {
        C1741080vId c1741080vId = LIZ;
        if (c1741080vId.LIZIZ > 0 && c1741080vId.LIZ != null) {
            return true;
        }
        return false;
    }

    public static void LJ(AbstractC1739910vGk emojiType, C1739890vGi holder) {
        Intrinsics.checkNotNullParameter(emojiType, "emojiType");
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (LIZ()) {
            C1741080vId c1741080vId = LIZ;
            c1741080vId.LJI.put(Integer.valueOf(holder.LIZ), holder);
            String strLIZJ = emojiType.LIZJ();
            if (c1741080vId.LJII.containsKey(strLIZJ)) {
                Integer num = c1741080vId.LJII.get(strLIZJ);
                if (num != null) {
                    c1741080vId.LJII.put(strLIZJ, Integer.valueOf(num.intValue() + holder.LIZIZ));
                    return;
                }
                return;
            }
            c1741080vId.LJII.put(strLIZJ, Integer.valueOf(holder.LIZIZ));
        }
    }

    public static void LIZLLL(int i, AbstractC1739910vGk emojiType, int i2) {
        Intrinsics.checkNotNullParameter(emojiType, "emojiType");
        if (LIZ()) {
            if (LJ == null) {
                LJ = emojiType.LIZJ();
            }
            C1741080vId c1741080vId = LIZ;
            C1739890vGi c1739890vGi = c1741080vId.LJI.get(Integer.valueOf(i));
            String emojiTypeKey = emojiType.LIZJ();
            if (c1739890vGi != null) {
                Intrinsics.checkNotNullParameter(emojiTypeKey, "emojiTypeKey");
            }
            if (c1741080vId.LJIIIIZZ.containsKey(emojiTypeKey)) {
                HashMap<String, Integer> map = c1741080vId.LJIIIIZZ;
                Integer num = map.get(emojiTypeKey);
                Intrinsics.checkNotNull(num);
                map.put(emojiTypeKey, Integer.valueOf(num.intValue() + i2));
                return;
            }
            c1741080vId.LJIIIIZZ.put(emojiTypeKey, Integer.valueOf(i2));
        }
    }

    public static void LIZJ(String str, String str2, boolean z) {
        Integer numValueOf;
        if (LIZLLL) {
            IMLog.LIZIZ("EmojiPerformanceMonitor", "hasMobFirstFrame");
            return;
        }
        if (LIZ() && Intrinsics.areEqual(str2, LJ)) {
            if (z) {
                LIZJ++;
            }
            if (LIZJ == LIZIZ && LJFF) {
                IMLog.LIZIZ("EmojiPerformanceMonitor", "mob first frame");
                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                InterfaceC1866720yZH mobEvent = platformAbility.getMobEvent();
                C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
                long jCurrentTimeMillis = System.currentTimeMillis();
                C1741080vId c1741080vId = LIZ;
                c1849320y7DLJI.LJIJJLI(jCurrentTimeMillis - c1741080vId.LIZIZ, "duration");
                c1849320y7DLJI.LJJIFFI("emoji_type", str);
                EmojiChooseParams emojiChooseParams = c1741080vId.LIZ;
                if (emojiChooseParams != null) {
                    numValueOf = Integer.valueOf(emojiChooseParams.getCallerType());
                } else {
                    numValueOf = null;
                }
                c1849320y7DLJI.LJI(numValueOf, "caller_type");
                mobEvent.onEventV3("emoji_panel_first_frame", c1849320y7DLJI.builder());
                LIZLLL = true;
                EventBusWrapper.post(new Object() { // from class: X.0vI6
                });
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("canRecord: ");
        sb.append(LIZ());
        sb.append(", loadedEmojiCnt: ");
        sb.append(LIZJ);
        sb.append(", emojiCnt: ");
        sb.append(LIZIZ);
        sb.append(", emojiType: ");
        sb.append(str);
        sb.append(", emojiTypeKey: ");
        sb.append(str2);
        sb.append(", emojiTypeKeyStr: ");
        sb.append(LJ);
        sb.append(", bindFinish: ");
        sb.append(LJFF);
        IMLog.LIZIZ("EmojiPerformanceMonitor", StringBuilderCache.release(sb));
    }

    public static void LIZIZ(boolean z, AbstractC1739910vGk emojiType, int i, Integer num) {
        C1849320y7D c1849320y7DLJI;
        Intrinsics.checkNotNullParameter(emojiType, "emojiType");
        if (LIZ() && z) {
            Lazy lazy = EmojiBusinessMobHelper.LIZ;
            Integer numValueOf = null;
            String strLJFF = EmojiBusinessMobHelper.LJFF(emojiType.LIZIZ(), null, num);
            String strLIZJ = emojiType.LIZJ();
            if (Intrinsics.areEqual(strLIZJ, LJ)) {
                LJFF = true;
                IMLog.LIZIZ("EmojiPerformanceMonitor", "bindFinish, mobFirstFrame");
                LIZJ(strLJFF, strLIZJ, false);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mobBindFinish, currentEmojiType: ");
            sb.append(strLJFF);
            sb.append(", emojiTypeKeyStr: ");
            sb.append(LJ);
            sb.append(", currentEmojiTypeKey: ");
            sb.append(strLIZJ);
            IMLog.LIZIZ("EmojiPerformanceMonitor", StringBuilderCache.release(sb));
            long jCurrentTimeMillis = System.currentTimeMillis();
            C1741080vId c1741080vId = LIZ;
            if (c1741080vId.LJFF) {
                c1741080vId.LJFF = false;
                c1849320y7DLJI = PlatformAbility.LIZIZ.getMobEvent().LJI();
                c1849320y7DLJI.LJI(Boolean.TRUE, "is_first");
                c1849320y7DLJI.LJIJJLI(jCurrentTimeMillis - c1741080vId.LIZIZ, "duration");
            } else {
                if (c1741080vId.LIZJ <= 0) {
                    return;
                }
                c1849320y7DLJI = PlatformAbility.LIZIZ.getMobEvent().LJI();
                c1849320y7DLJI.LJI(Boolean.FALSE, "is_first");
                c1849320y7DLJI.LJIJJLI(jCurrentTimeMillis - c1741080vId.LIZJ, "duration");
            }
            InterfaceC1866720yZH mobEvent = PlatformAbility.LIZIZ.getMobEvent();
            c1849320y7DLJI.LJIL(emojiType.LIZIZ(), "emoji_type");
            c1849320y7DLJI.LJJIFFI("emoji_type_key", emojiType.LIZJ());
            c1849320y7DLJI.LJIL(i, "position");
            EmojiChooseParams emojiChooseParams = c1741080vId.LIZ;
            if (emojiChooseParams != null) {
                numValueOf = Integer.valueOf(emojiChooseParams.getCallerType());
            }
            c1849320y7DLJI.LJI(numValueOf, "call_type");
            c1849320y7DLJI.LJI(c1741080vId.LJII.get(emojiType.LIZJ()), "create_time");
            c1849320y7DLJI.LJI(c1741080vId.LJIIIIZZ.get(emojiType.LIZJ()), "bind_time");
            mobEvent.onEventV3("emoji_panel_show", c1849320y7DLJI.builder());
            c1741080vId.LIZJ = 0L;
        }
    }
}
