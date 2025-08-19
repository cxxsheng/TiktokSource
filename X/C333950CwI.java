package X;

import android.view.View;
import android.view.ViewGroup;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CwI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C333950CwI {
    public final ViewGroup LIZ;
    public final ViewGroup LIZIZ;
    public final ViewGroup LIZJ;
    public final List<ViewGroup> LIZLLL;

    public final void LIZ(boolean z) {
        int childCount;
        View childAt;
        float f;
        for (ViewGroup viewGroup : this.LIZLLL) {
            if (viewGroup != null && (childCount = viewGroup.getChildCount()) > 0 && viewGroup != null && (childAt = viewGroup.getChildAt(childCount - 1)) != null) {
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                childAt.setAlpha(f);
            }
        }
    }

    public C333950CwI(ViewGroup content, ViewGroup viewGroup, ViewGroup viewGroup2) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.LIZ = content;
        this.LIZIZ = viewGroup;
        this.LIZJ = viewGroup2;
        this.LIZLLL = CollectionsKt__CollectionsKt.listOf((Object[]) new ViewGroup[]{content, viewGroup, viewGroup2});
    }
}
