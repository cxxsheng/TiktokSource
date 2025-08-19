package X;

import android.view.View;
import com.ss.android.ugc.aweme.memories.component.data.MemoriesPlaceHolderView;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l2D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1346500l2D {
    public final Function1<Pair<? extends MemoriesPlaceHolderView.StatusType, ? extends View>, Unit> LIZ;
    public final Function0<Unit> LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1346500l2D(Function1<? super Pair<? extends MemoriesPlaceHolderView.StatusType, ? extends View>, Unit> changeStatus, Function0<Unit> agreeLocalMemory) {
        Intrinsics.checkNotNullParameter(changeStatus, "changeStatus");
        Intrinsics.checkNotNullParameter(agreeLocalMemory, "agreeLocalMemory");
        this.LIZ = changeStatus;
        this.LIZIZ = agreeLocalMemory;
    }
}
