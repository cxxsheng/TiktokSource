package X;

import android.view.View;
import android.widget.ImageView;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0TT8, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TT8 implements C0TTA {
    public final DuxPopupNotice LIZ;
    public final /* synthetic */ Ref.ObjectRef<ImageView> LIZIZ;

    @Override // X.C0TTA
    public final ImageView LIZ() {
        return this.LIZIZ.element;
    }

    @Override // X.C0TTA
    public final View LIZIZ() {
        return this.LIZ.originView();
    }

    @Override // X.C0TTA
    public final void hide() {
        this.LIZ.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
    }

    @Override // X.C0TTA
    public final void show() {
        this.LIZ.show();
    }

    public C0TT8(DuxPopupNotice duxPopupNotice, Ref.ObjectRef<ImageView> objectRef) {
        this.LIZIZ = objectRef;
        this.LIZ = duxPopupNotice;
    }
}
