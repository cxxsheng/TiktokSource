package X;

import com.ss.android.ugc.aweme.beauty.ComposerBeauty;
import com.ss.android.ugc.aweme.tools.beauty.BeautyCategory;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LYB, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LYB {
    public static final boolean LIZ(BeautyCategory beautyCategory) {
        Intrinsics.checkNotNullParameter(beautyCategory, "<this>");
        ComposerBeauty composerBeauty = (ComposerBeauty) CollectionsKt___CollectionsKt.firstOrNull((List) beautyCategory.getBeautyList());
        if (composerBeauty == null || !composerBeauty.isBeautyMode()) {
            return false;
        }
        return true;
    }
}
