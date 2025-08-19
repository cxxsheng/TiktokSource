package X;

import com.bytedance.android.window.shop.repository.tab.entity.WindowProductCategoryVODeprecated;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nka, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C606970Nka extends C0NPE {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f1881m = 0;
    public final WindowProductCategoryVODeprecated j;
    public final String k;
    public int l;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C606970Nka)) {
            return false;
        }
        C606970Nka c606970Nka = (C606970Nka) obj;
        return Intrinsics.areEqual(this.j, c606970Nka.j) && Intrinsics.areEqual(this.k, c606970Nka.k);
    }

    public final int hashCode() {
        int iHashCode = this.j.hashCode() * 31;
        String str = this.k;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WindowSubCategoryVO(subCategoryVO=");
        sb.append(this.j);
        sb.append(", selectCategoryId=");
        sb.append(this.k);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C606970Nka(WindowProductCategoryVODeprecated subCategoryVO, String str) {
        super(2510);
        Intrinsics.checkNotNullParameter(subCategoryVO, "subCategoryVO");
        this.j = subCategoryVO;
        this.k = str;
        if (str != null) {
            Iterator<C611000Nr5> it = subCategoryVO.j.iterator();
            int i = 0;
            while (it.hasNext()) {
                if (Intrinsics.areEqual(it.next().LIZ, str)) {
                    if (i >= 0) {
                        this.l = i;
                        return;
                    }
                    return;
                }
                i++;
            }
        }
    }
}
