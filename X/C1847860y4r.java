package X;

import com.ss.android.ugc.aweme.im.sdk.relations.core.SortWeightRelationModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y4r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1847860y4r implements InterfaceC20605115dG {
    public SortWeightRelationModel LIZ;

    @Override // X.InterfaceC20605115dG
    public final void search(String keyword) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        SortWeightRelationModel sortWeightRelationModel = this.LIZ;
        if (sortWeightRelationModel != null) {
            sortWeightRelationModel.search(keyword);
        }
    }
}
