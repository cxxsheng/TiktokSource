package X;

import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionPhotoDraweeView;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionViewHolder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DTZ, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DTZ extends TransitionViewHolder {
    public final TransitionPhotoDraweeView a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DTZ(TransitionPhotoDraweeView transitionPhotoDraweeView) {
        super(transitionPhotoDraweeView);
        Intrinsics.checkNotNullParameter(transitionPhotoDraweeView, "transitionPhotoDraweeView");
        this.a = transitionPhotoDraweeView;
        transitionPhotoDraweeView.setMaxScaleFactor(4.0f);
    }
}
