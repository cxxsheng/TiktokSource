package X;

import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Egq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C375330Egq implements InterfaceC375350Egs {
    public final String LIZ;
    public final List<IMContact> LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C375330Egq(String keyword, List<? extends IMContact> list) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(list, "list");
        this.LIZ = keyword;
        this.LIZIZ = list;
    }
}
