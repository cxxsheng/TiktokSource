package X;

import com.bytedance.android.ecom.arch.slice.action.ActionContext;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.GalleryFragment;

/* renamed from: X.0CqD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C330180CqD implements InterfaceC329210Coe {
    public final /* synthetic */ GalleryFragment LIZ;

    @Override // X.InterfaceC329210Coe
    public final String LIZ() {
        return this.LIZ.getCallback().LIZJ();
    }

    public final AnchorV4VM LIZIZ() {
        return this.LIZ.getCallback().getAnchorV4VM();
    }

    public final ActionContext LIZJ() {
        return this.LIZ.getCallback().LJI();
    }

    public C330180CqD(GalleryFragment galleryFragment) {
        this.LIZ = galleryFragment;
    }
}
