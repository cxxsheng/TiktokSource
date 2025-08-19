package X;

import android.text.SpannableStringBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.19RG, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19RG {
    public static final /* synthetic */ int LIZ = 0;

    public static SpannableStringBuilder LIZ(SpannableStringBuilder origin, String labelStr) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(labelStr, "labelStr");
        if (AwemeRawAdExtensions.LJIIZILJ(labelStr)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("...");
            sb.append(labelStr);
            if (StringsKt__StringsKt.endsWith$default((CharSequence) origin, (CharSequence) StringBuilderCache.release(sb), false, 2, (Object) null)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("...");
                sb2.append(labelStr);
                origin = FeedDescExternalKt.LJII(StringsKt__StringsKt.removeSuffix(origin, StringBuilderCache.release(sb2)), true);
            }
            if (StringsKt__StringsKt.endsWith$default((CharSequence) origin, (CharSequence) labelStr, false, 2, (Object) null)) {
                return FeedDescExternalKt.LJII(StringsKt__StringsKt.removeSuffix(origin, labelStr), true);
            }
            return origin;
        }
        return origin;
    }
}
