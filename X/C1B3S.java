package X;

import com.ss.android.ugc.aweme.ml.video.channel.repository.ProcessType;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B3S, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B3S implements C1B3P {
    public final List<C2Model> LIZ;
    public final ProcessType LIZIZ;

    public C1B3S(List list, ProcessType processType) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(processType, "processType");
        this.LIZ = list;
        this.LIZIZ = processType;
    }
}
