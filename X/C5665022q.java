package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImSocialEffectSetting;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.IExternalService;

/* renamed from: X.022q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5665022q {
    public static void LIZIZ(String str) {
        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("effect_game ");
        sb.append(str);
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
    }

    public static String LIZ(boolean z) {
        String strLJI;
        C1DDX c1ddxLIZ = ImSocialEffectSetting.LIZ();
        if (!z ? (strLJI = c1ddxLIZ.LJI()) == null : (strLJI = c1ddxLIZ.LIZLLL()) == null) {
            strLJI = "";
        }
        String uid = null;
        String effectSDKVersion = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).getEffectSDKVersion();
        if (TextUtils.isEmpty(effectSDKVersion)) {
            effectSDKVersion = C5664022p.f.LJIIIIZZ();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLJI);
        sb.append('_');
        sb.append(effectSDKVersion);
        sb.append('_');
        User userLIZIZ = C0FQE.LIZIZ();
        if (userLIZIZ != null) {
            uid = userLIZIZ.getUid();
        }
        sb.append(uid);
        return StringBuilderCache.release(sb);
    }
}
