package com.alibaba.gaiax.render.view.container;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.gaiax.template.GXTemplateItem;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class GXViewHolder extends RecyclerView.ViewHolder {
    public Object childTag;
    public GXTemplateItem childTemplateItem;

    public final Object getChildTag() {
        return this.childTag;
    }

    public final GXTemplateItem getChildTemplateItem() {
        return this.childTemplateItem;
    }

    public final void setChildTag(Object obj) {
        this.childTag = obj;
    }

    public final void setChildTemplateItem(GXTemplateItem gXTemplateItem) {
        this.childTemplateItem = gXTemplateItem;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GXViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }
}
