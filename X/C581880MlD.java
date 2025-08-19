package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MlD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C581880MlD {
    public static final /* synthetic */ int LIZ = 0;

    public static C581640Mkp LIZ(boolean z) {
        StringBuilder sb = new StringBuilder("hand_");
        if (z) {
            sb.append("se");
        } else {
            sb.append("re");
        }
        sb.append(".json");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(C1754270vdu.LIZ().getProxy().getImPictureChannelPath("im_x_interactive_animation"));
        sb2.append('/');
        sb2.append(string);
        String strRelease = StringBuilderCache.release(sb2);
        if (!C0HQ8.LJIILL(strRelease)) {
            strRelease = null;
        }
        if (TextUtils.isEmpty(strRelease)) {
            return null;
        }
        Intrinsics.checkNotNull(strRelease);
        return new C581640Mkp(strRelease);
    }
}
