package X;

import com.bytedance.im.core.model.Attachment;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vCi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1737410vCi {
    public final Function0<List<Attachment>> LIZ;
    public final Function0<Map<String, String>> LIZIZ;
    public final Function0<C1724660us9> LIZJ;
    public final Function0<Map<String, String>> LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    public C1737410vCi(Function0<? extends List<? extends Attachment>> attachmentList, Function0<? extends Map<String, String>> ext, Function0<? extends C1724660us9> mobParams, Function0<? extends Map<String, String>> localExt) {
        Intrinsics.checkNotNullParameter(attachmentList, "attachmentList");
        Intrinsics.checkNotNullParameter(ext, "ext");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        Intrinsics.checkNotNullParameter(localExt, "localExt");
        this.LIZ = attachmentList;
        this.LIZIZ = ext;
        this.LIZJ = mobParams;
        this.LIZLLL = localExt;
    }
}
