package X;

import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.ml.video.channel.component.jingxuan.insert.InsertType;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B5U, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B5U {
    public final InsertType LIZ;
    public final List<C2Model> LIZIZ;
    public final List<C2Model> LIZJ;
    public Function0<Unit> LIZLLL;
    public Function1<? super RecyclerView, Unit> LJ;
    public Function0<Unit> LJFF;

    public C1B5U() {
        throw null;
    }

    public C1B5U(InsertType insertType, List newInsertedList, List insertElement) {
        Intrinsics.checkNotNullParameter(insertType, "insertType");
        Intrinsics.checkNotNullParameter(newInsertedList, "newInsertedList");
        Intrinsics.checkNotNullParameter(insertElement, "insertElement");
        this.LIZ = insertType;
        this.LIZIZ = newInsertedList;
        this.LIZJ = insertElement;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
    }
}
