package X;

import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.ugc.aweme.creation.base.TextExtra;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L83, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L83 extends C0L82 {
    public final boolean LIZLLL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0L83(String content, boolean z, List<? extends TextExtra> list, List<? extends TextExtraStruct> list2) {
        super(content, list, list2);
        Intrinsics.checkNotNullParameter(content, "content");
        this.LIZLLL = z;
    }
}
