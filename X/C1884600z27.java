package X;

import com.bytedance.android.ecom.arch.slice.render.widget.fresco.SlcPipelineDraweeController;
import com.facebook.common.internal.Objects;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.interfaces.DraweeHierarchy;

/* renamed from: X.0z27, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1884600z27<DH extends DraweeHierarchy> {
    public volatile boolean LIZ;
    public boolean LIZIZ;
    public DH LIZJ;
    public SlcPipelineDraweeController LIZLLL;

    public final boolean LIZ() {
        SlcPipelineDraweeController slcPipelineDraweeController = this.LIZLLL;
        if (slcPipelineDraweeController != null && slcPipelineDraweeController.d == this.LIZJ) {
            return true;
        }
        return false;
    }

    public final String toString() {
        Objects.ToStringHelper stringHelper = Objects.toStringHelper(this);
        stringHelper.add("controllerAttached", this.LIZ);
        stringHelper.add("holderAttached", this.LIZIZ);
        return stringHelper.toString();
    }

    public C1884600z27(GenericDraweeHierarchy genericDraweeHierarchy) {
        if (genericDraweeHierarchy != null) {
            boolean zLIZ = LIZ();
            this.LIZJ = genericDraweeHierarchy;
            if (zLIZ) {
                this.LIZLLL.LJI(genericDraweeHierarchy);
            }
        }
    }
}
