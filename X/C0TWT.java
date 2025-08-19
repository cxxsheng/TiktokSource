package X;

import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TWT, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TWT extends C0TW1 {
    public final String LIZJ;
    public final String LIZLLL;
    public final DraftResourceType LJ;
    public final boolean LJFF;
    public final Function1<String, Unit> LJI;
    public final List<String> LJII;

    @Override // X.C0TW1
    public final List<String> LIZ() {
        return this.LJII;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0TWT(String str, String str2, DraftResourceType resourceType, boolean z, Function1<? super String, Unit> onSavedCallback) {
        Intrinsics.checkNotNullParameter(resourceType, "resourceType");
        Intrinsics.checkNotNullParameter(onSavedCallback, "onSavedCallback");
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = resourceType;
        this.LJFF = z;
        this.LJI = onSavedCallback;
        this.LJII = CollectionsKt__CollectionsJVMKt.listOf(str);
    }
}
