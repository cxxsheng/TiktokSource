package com.bytedance.android.ec.core.photodraweeview.commentpagespecialuse;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class SaasCommentLinearLayoutManager extends LinearLayoutManager {
    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final int getExtraLayoutSpace(RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (getOrientation() == 0) {
            throw null;
        }
        throw null;
    }
}
