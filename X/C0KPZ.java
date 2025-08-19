package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.autoemoji.AutoEmojiUselessKeywordCacheManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KPZ, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KPZ {
    public static int LIZIZ(C0KPY c0kpy) {
        IMModuleTag iMModuleTag = IMModuleTag.AUTO_EMOJI_USELESS_KEYWORD;
        IMLog2.LIZ(iMModuleTag, "trimSize", null);
        c0kpy.LIZ(AutoEmojiUselessKeywordCacheManager.LIZIZ());
        int size = c0kpy.size();
        int i = size - AutoEmojiUselessKeywordCacheManager.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("exceededSize=");
        sb.append(i);
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (i > 0) {
            c0kpy.LJI(i);
            return size - i;
        }
        return size;
    }

    public static boolean LIZ(C0KPY c0kpy, String keyword) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        if (keyword.length() > AutoEmojiUselessKeywordCacheManager.LIZIZ) {
            return false;
        }
        try {
            C521110KPa c521110KPa = (C521110KPa) CollectionsKt___CollectionsKt.firstOrNull(c0kpy.LIZJ(keyword));
            if (c521110KPa == null) {
                IMModuleTag iMModuleTag = IMModuleTag.AUTO_EMOJI_USELESS_KEYWORD;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("db entity for \"");
                sb.append(keyword);
                sb.append("\" not found");
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                return false;
            }
            if (c521110KPa.LIZIZ >= AutoEmojiUselessKeywordCacheManager.LIZIZ()) {
                AutoEmojiUselessKeywordCacheManager.LIZLLL(keyword, false);
                return true;
            }
            c0kpy.LJFF(c521110KPa);
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.emojihorizontal.aut20.hot5.da.iau", "con11", "java/lang/Exception", ProfileManager.VERSION);
            IMLog2.LJFF(IMModuleTag.AUTO_EMOJI_USELESS_KEYWORD, e);
            return false;
        }
    }
}
