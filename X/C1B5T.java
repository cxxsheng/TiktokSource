package X;

import com.ss.android.ugc.aweme.ml.video.channel.component.jingxuan.insert.InsertType;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B5T, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B5T implements InterfaceC23453090u {
    public final InsertType LIZ;
    public final List<C2Model> LIZIZ;
    public final int LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1B5T(InsertType insertType, List<? extends C2Model> insertElement, int i) {
        Intrinsics.checkNotNullParameter(insertType, "insertType");
        Intrinsics.checkNotNullParameter(insertElement, "insertElement");
        this.LIZ = insertType;
        this.LIZIZ = insertElement;
        this.LIZJ = i;
    }
}
