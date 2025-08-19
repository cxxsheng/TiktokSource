package com.bytedance.android.ec.core.gallery2.opt;

import X.C0DS8;
import X.C291570BOe;
import X.C291590BOg;
import X.InterfaceC291580BOf;
import Y.ASListenerS2S0100000_6;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.model.GalleryModel;
import com.bytedance.android.ui.ec.widget.photodraweeview.PhotoViewerDialog;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener;
import java.util.List;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public class GalleryViewerV2 extends PhotoViewerDialog implements TransitionListener {
    public final InterfaceC291580BOf galleryAbilityProvider;
    public final C0DS8 galleyAdapter;
    public final C291570BOe indexIndicator;
    public final boolean showDetailEntrance;
    public final C291590BOg titleIndicator;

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

    public final InterfaceC291580BOf getGalleryAbilityProvider() {
        return this.galleryAbilityProvider;
    }

    public final C0DS8 getGalleyAdapter() {
        return this.galleyAdapter;
    }

    public final C291570BOe getIndexIndicator() {
        return this.indexIndicator;
    }

    public final boolean getShowDetailEntrance() {
        return this.showDetailEntrance;
    }

    public final C291590BOg getTitleIndicator() {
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
    public GalleryViewerV2(Context context, InterfaceC291580BOf interfaceC291580BOf, boolean z, C0DS8 galleyAdapter) {
        super(context, galleyAdapter);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(galleyAdapter, "galleyAdapter");
        this.galleryAbilityProvider = interfaceC291580BOf;
        this.showDetailEntrance = z;
        this.galleyAdapter = galleyAdapter;
        galleyAdapter.addTransitionListener(this);
        C291570BOe c291570BOe = new C291570BOe(context, z, interfaceC291580BOf);
        c291570BOe.setOnBackPressListener(new ALambdaS838S0100000_7(this, 43));
        this.indexIndicator = c291570BOe;
        C291590BOg c291590BOg = new C291590BOg(context);
        this.titleIndicator = c291590BOg;
        galleyAdapter.setOnScrollListener(new ASListenerS2S0100000_6(this, 0));
        addIndicatorView(c291570BOe);
        addIndicatorView(c291590BOg);
    }
}
