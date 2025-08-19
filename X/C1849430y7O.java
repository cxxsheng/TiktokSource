package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.service.experiment.ImDebugShareBtnSetting;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y7O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1849430y7O {
    public static final boolean LIZIZ(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (!TextUtils.equals(eventType, "homepage_hot") && !TextUtils.equals(eventType, "homepage_follow")) {
            List<String> list = C801602xv.LIZ;
            if (!C801602xv.LIZ.contains(eventType)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static final String LIZ(String caller, String str) {
        Intrinsics.checkNotNullParameter(caller, "caller");
        if (str == null) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(caller);
        sb.append('_');
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static final boolean LIZJ(int i, Aweme aweme) {
        if (ImDebugShareBtnSetting.LIZLLL(Integer.valueOf(i))) {
            return false;
        }
        if ((aweme == null || aweme.getGuideBtnType() != i) && !ImDebugShareBtnSetting.LJ(Integer.valueOf(i))) {
            return false;
        }
        return true;
    }
}
