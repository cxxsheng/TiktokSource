package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerTextWrap;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SqR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C738000SqR {
    public final List<TextStickerTextWrap> LIZ;
    public final List<TextExtraStruct> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C738000SqR)) {
            return false;
        }
        C738000SqR c738000SqR = (C738000SqR) obj;
        return Intrinsics.areEqual(this.LIZ, c738000SqR.LIZ) && Intrinsics.areEqual(this.LIZIZ, c738000SqR.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        List<TextExtraStruct> list = this.LIZIZ;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ContentSetData(textWrapList=");
        sb.append(this.LIZ);
        sb.append(", textExtraList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C738000SqR(List<TextStickerTextWrap> textWrapList, List<? extends TextExtraStruct> list) {
        Intrinsics.checkNotNullParameter(textWrapList, "textWrapList");
        this.LIZ = textWrapList;
        this.LIZIZ = list;
    }
}
