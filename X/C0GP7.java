package X;

import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcGenerationStruct;
import com.ss.android.ugc.aweme.servicimpl.aicreation.profile.model.ItemSelectStatus;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GP7, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GP7<T> {
    public ItemSelectStatus LIZ;
    public List<String> LIZIZ;
    public final T LIZJ;

    public C0GP7() {
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0GP7(ItemSelectStatus selectedStatus, AigcGenerationStruct aigcGenerationStruct) {
        List<String> coverList = CollectionsKt__CollectionsKt.emptyList();
        Intrinsics.checkNotNullParameter(selectedStatus, "selectedStatus");
        Intrinsics.checkNotNullParameter(coverList, "coverList");
        this.LIZ = selectedStatus;
        this.LIZIZ = coverList;
        this.LIZJ = aigcGenerationStruct;
    }
}
