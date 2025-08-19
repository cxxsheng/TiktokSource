package X;

import com.bytedance.ies.ckresource_combined_impl.model.CategoryInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectCategoryModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fgb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C400660Fgb extends GenericEffectCategoryModel {
    public final CategoryInfo LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C400660Fgb) && Intrinsics.areEqual(this.LJFF, ((C400660Fgb) obj).LJFF);
    }

    public final int hashCode() {
        CategoryInfo categoryInfo = this.LJFF;
        if (categoryInfo == null) {
            return 0;
        }
        return categoryInfo.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniGenericEffectCategoryModel(categoryModel=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C400660Fgb(CategoryInfo categoryInfo) {
        Long lValueOf;
        String name = null;
        if (categoryInfo != null) {
            lValueOf = Long.valueOf(categoryInfo.getId());
            name = categoryInfo.getName();
        } else {
            lValueOf = null;
        }
        super(lValueOf, name, null, null, null, 124);
        this.LJFF = categoryInfo;
    }
}
