package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerTextWrap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07x5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2070407x5 {
    public final List<TextStickerTextWrap> LIZ;
    public final String LIZIZ;

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EffectTextChangeInfo(textWrapList=");
        sb.append(this.LIZ);
        sb.append(", effectTextId=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2070407x5)) {
            return false;
        }
        C2070407x5 c2070407x5 = (C2070407x5) obj;
        if (Intrinsics.areEqual(c2070407x5.LIZIZ, this.LIZIZ)) {
            List<TextStickerTextWrap> list = c2070407x5.LIZ;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((TextStickerTextWrap) it.next()).getStrPair());
            }
            List<TextStickerTextWrap> list2 = this.LIZ;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((TextStickerTextWrap) it2.next()).getStrPair());
            }
            if (Intrinsics.areEqual(arrayList, arrayList2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public C2070407x5(List<TextStickerTextWrap> textWrapList, String str) {
        Intrinsics.checkNotNullParameter(textWrapList, "textWrapList");
        this.LIZ = textWrapList;
        this.LIZIZ = str;
    }
}
