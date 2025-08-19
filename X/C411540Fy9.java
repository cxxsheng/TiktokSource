package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.InteractBarStruct;

/* renamed from: X.0Fy9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C411540Fy9 {
    public static final Keva LIZ = Keva.getRepo("llm_recommend");

    public static final int LIZ(Aweme aweme, Integer num) {
        int iIntValue = 0;
        if (aweme == null) {
            return 0;
        }
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            InteractBarStruct interactBarStruct = aweme.interactBar;
            if (interactBarStruct != null) {
                iIntValue = interactBarStruct.type;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aweme.getAid());
        sb.append('_');
        sb.append(iIntValue);
        return StringBuilderCache.release(sb).hashCode();
    }
}
