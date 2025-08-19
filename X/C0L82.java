package X;

import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.ugc.aweme.creation.base.TextExtra;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L82, reason: invalid class name */
/* loaded from: classes5.dex */
public class C0L82 {
    public final String LIZ;
    public final List<TextExtra> LIZIZ;
    public final List<TextExtraStruct> LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C0L82(String content, List<? extends TextExtra> list, List<? extends TextExtraStruct> list2) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.LIZ = content;
        this.LIZIZ = list;
        this.LIZJ = list2;
    }
}
