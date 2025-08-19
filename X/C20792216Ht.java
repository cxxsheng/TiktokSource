package X;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.photodraweeview.transition.TransitionPagerAdapter;
import com.bytedance.photodraweeview.transition.TransitionPhotoDraweeView;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Ht, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20792216Ht extends TransitionPagerAdapter<C20792316Hu> {
    public List<String> k;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<String> list = this.k;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "parent.context");
        return new C20792316Hu(new TransitionPhotoDraweeView(context, null, 6, 0));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        String str;
        C20792316Hu holder = (C20792316Hu) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        TransitionPhotoDraweeView transitionPhotoDraweeView = holder.a;
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        List<String> list = this.k;
        if (list != null) {
            str = list.get(i);
        } else {
            str = null;
        }
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(str);
        transitionPhotoDraweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
    }
}
