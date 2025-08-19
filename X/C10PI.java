package X;

import com.bytedance.dux.popover.DuxPopover;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView;
import com.ss.android.ugc.aweme.profile.panda.utils.CollectBubblePosition;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10PI, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10PI {
    public static DuxPopover LIZIZ;
    public static final C10PI LIZ = new C10PI();
    public static final Set<String> LIZJ = new LinkedHashSet();
    public static final ConcurrentHashMap<String, Long> LIZLLL = new ConcurrentHashMap<>();
    public static final Set<String> LJ = new LinkedHashSet();

    public static void LIZ() {
        String curUserId = AccountProxyService.userService().getCurUserId();
        if (curUserId == null) {
            return;
        }
        LJ.add(curUserId);
    }

    public static void LIZIZ(boolean z) {
        String curUserId = AccountProxyService.userService().getCurUserId();
        if (curUserId == null) {
            return;
        }
        if (z) {
            LIZLLL.put(curUserId, Long.valueOf(System.currentTimeMillis()));
        } else {
            LIZJ.add(curUserId);
        }
    }

    public static void LIZLLL(final IProfileCardEntryView iProfileCardEntryView, CollectBubblePosition position) {
        Intrinsics.checkNotNullParameter(position, "position");
        int i = C10PE.LIZ[position.ordinal()];
        if (i != 1) {
            if (i == 2 && iProfileCardEntryView != null) {
                iProfileCardEntryView.LIZLLL("收藏的内容移动到这里了", true, 0L, new Runnable() { // from class: X.10PN
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C10PI.LIZ.getClass();
                        C10PI.LIZIZ(true);
                        C10PI.LIZ();
                    }
                });
                return;
            }
            return;
        }
        if (iProfileCardEntryView == null) {
            return;
        }
        iProfileCardEntryView.LIZLLL("收藏的内容移动到这里了", true, 0L, new Runnable() { // from class: X.10PM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                iProfileCardEntryView.LJIIIIZZ();
                C10PI.LIZ.getClass();
                C10PI.LIZ();
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(boolean r9, final com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView r10, com.ss.android.ugc.aweme.profile.panda.utils.CollectBubblePosition r11) {
        /*
            Method dump skipped, instructions count: 245
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C10PI.LIZJ(boolean, com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView, com.ss.android.ugc.aweme.profile.panda.utils.CollectBubblePosition):void");
    }
}
