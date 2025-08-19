package X;

import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TWU, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TWU extends C0TW1 {
    public final List<String> LIZJ;
    public final List<String> LIZLLL;
    public final DraftResourceType LJ;
    public final boolean LJFF;
    public final Function1<List<String>, Unit> LJI;

    @Override // X.C0TW1
    public final List<String> LIZ() {
        return this.LIZJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0TWU(List<String> oldPaths, List<String> list, DraftResourceType resourceType, boolean z, Function1<? super List<String>, Unit> onSavedCallback) {
        Intrinsics.checkNotNullParameter(oldPaths, "oldPaths");
        Intrinsics.checkNotNullParameter(resourceType, "resourceType");
        Intrinsics.checkNotNullParameter(onSavedCallback, "onSavedCallback");
        this.LIZJ = oldPaths;
        this.LIZLLL = list;
        this.LJ = resourceType;
        this.LJFF = z;
        this.LJI = onSavedCallback;
    }
}
