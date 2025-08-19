package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.sdk.abtest.EmojiConfig;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import com.ss.android.ugc.aweme.im.sdk.resource.IMResourceManager;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uhm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1718230uhm {
    @JvmStatic
    public static void LIZ(InputPanelParams params, C1719920ukV c1719920ukV) {
        Intrinsics.checkNotNullParameter(params, "params");
        C1724620us5 c1724620us5 = new C1724620us5();
        c1724620us5.LJIIZILJ = params.LIZ.getSecondPreviousPage();
        c1724620us5.LJIJ = params.LIZ.isPeerStrange();
        if (IMResourceManager.LJIIIIZZ()) {
            EmojiConfig emojiConfigLJFF = IMResourceManager.LJFF();
            if (emojiConfigLJFF != null) {
                EmojiContent emojiContentObtain = EmojiContent.obtain(emojiConfigLJFF.LIZLLL(), 506);
                emojiContentObtain.setLightId(emojiConfigLJFF.LIZIZ());
                emojiContentObtain.setLightIcon(emojiConfigLJFF.LIZ());
                emojiContentObtain.setLightResUrl(emojiConfigLJFF.LIZJ());
                C1743650vMm c1743650vMmLIZIZ = C1743660vMn.LIZIZ(null);
                c1743650vMmLIZIZ.LIZ.LIZIZ = params.LIZ.getConversationId();
                c1743650vMmLIZIZ.LJIIJ(emojiContentObtain);
                c1743650vMmLIZIZ.LJI(c1724620us5);
                if (c1719920ukV != null) {
                    c1743650vMmLIZIZ.LJFF(c1719920ukV);
                    return;
                } else {
                    c1743650vMmLIZIZ.LJII();
                    return;
                }
            }
            return;
        }
        try {
            EmojiConfig emojiConfig = (EmojiConfig) SettingsManager.getInstance().getValue("im_lite_emoji_setting_01", EmojiConfig.class);
            if (emojiConfig == null) {
                return;
            }
            EmojiContent emojiContentObtain2 = EmojiContent.obtain(emojiConfig.LIZLLL(), 505);
            C1743650vMm c1743650vMmLIZIZ2 = C1743660vMn.LIZIZ(null);
            c1743650vMmLIZIZ2.LIZ.LIZIZ = params.LIZ.getConversationId();
            c1743650vMmLIZIZ2.LJIIJ(emojiContentObtain2);
            c1743650vMmLIZIZ2.LJI(c1724620us5);
            if (c1719920ukV != null) {
                c1743650vMmLIZIZ2.LJFF(c1719920ukV);
            } else {
                c1743650vMmLIZIZ2.LJII();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.ab.lit10", "glitmsgifani1con", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
