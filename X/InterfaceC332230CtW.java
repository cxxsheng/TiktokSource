package X;

import android.graphics.Rect;
import android.view.View;
import com.bytedance.android.ecom.arch.slice.action.ActionContext;
import com.bytedance.android.shopping.anchorv4.dto.business.GalleryVO;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.GalleryFromType;

/* renamed from: X.0CtW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public interface InterfaceC332230CtW {
    Rect LIZ(C332170CtQ c332170CtQ);

    void LIZIZ(View view);

    String LIZJ();

    GalleryVO LIZLLL();

    boolean LJ();

    boolean LJFF(Boolean bool, boolean z);

    ActionContext LJI();

    void LJII(boolean z);

    void LJIIIIZZ(C332170CtQ c332170CtQ, C330730Cr6 c330730Cr6);

    void LJIIIZ(int i, C332170CtQ c332170CtQ, boolean z);

    AnchorV4VM getAnchorV4VM();

    GalleryFromType getFromType();
}
