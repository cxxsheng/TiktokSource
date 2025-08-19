package X;

import com.bytedance.photodraweeview.transition.TransitionPhotoDraweeView;
import com.bytedance.photodraweeview.transition.TransitionViewHolder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Hu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20792316Hu extends TransitionViewHolder {
    public final TransitionPhotoDraweeView a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20792316Hu(TransitionPhotoDraweeView transitionPhotoDraweeView) {
        super(transitionPhotoDraweeView);
        Intrinsics.checkNotNullParameter(transitionPhotoDraweeView, "transitionPhotoDraweeView");
        this.a = transitionPhotoDraweeView;
        transitionPhotoDraweeView.setMaxScaleFactor(4.0f);
    }
}
