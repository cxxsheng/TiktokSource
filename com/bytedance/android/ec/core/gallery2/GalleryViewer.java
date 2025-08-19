package com.bytedance.android.ec.core.gallery2;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.model.GalleryModel;
import com.bytedance.android.ui.ec.widget.photodraweeview.PhotoViewerDialog;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public class GalleryViewer extends PhotoViewerDialog implements TransitionListener {
    public final GalleryAdapter galleyAdapter;
    public final IndexIndicator indexIndicator;
    public final TitleIndicator titleIndicator;

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.PhotoViewerDialog
    public void onPageSelected(int i) {
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.PhotoViewerDialog, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener
    public void onTransitionBegin(int i) {
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener
    public void onTransitionChanged(int i, float f) {
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener
    public void onTransitionEnd(int i) {
    }

    public final GalleryAdapter getGalleyAdapter() {
        return this.galleyAdapter;
    }

    public final IndexIndicator getIndexIndicator() {
        return this.indexIndicator;
    }

    public final TitleIndicator getTitleIndicator() {
        return this.titleIndicator;
    }

    public void setOpenLocation(int i) {
        this.galleyAdapter.getClass();
    }

    public void setMedias(List<? extends GalleryModel> medias) {
        Intrinsics.checkNotNullParameter(medias, "medias");
        this.galleyAdapter.a = medias;
        this.indexIndicator.setCount(medias.size());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GalleryViewer(Context context, GalleryAdapter galleyAdapter) {
        super(context, galleyAdapter);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(galleyAdapter, "galleyAdapter");
        this.galleyAdapter = galleyAdapter;
        galleyAdapter.addTransitionListener(this);
        IndexIndicator indexIndicator = new IndexIndicator(context, null, 0);
        this.indexIndicator = indexIndicator;
        TitleIndicator titleIndicator = new TitleIndicator(context, null, 0);
        this.titleIndicator = titleIndicator;
        addIndicatorView(indexIndicator);
        addIndicatorView(titleIndicator);
    }
}
