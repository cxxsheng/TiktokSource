package X;

import android.view.View;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.ecom.arch.slice.ISlice;
import com.bytedance.android.ecom.arch.slice.action.ActionContext;
import com.bytedance.android.ecom.arch.slice.action.ActionExtensionKt;
import com.bytedance.android.ecom.arch.slice.action.ActionUIContext;
import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import com.bytedance.android.shopping.anchorv4.dto.business.GalleryBottom;
import com.bytedance.android.shopping.anchorv4.dto.business.GalleryBottomConfig;
import com.bytedance.android.shopping.anchorv4.dto.business.GalleryPendants;
import com.bytedance.android.shopping.anchorv4.dto.business.GallerySliceVisibilityConfig;
import com.bytedance.android.shopping.anchorv4.dto.business.GalleryVO;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.GalleryContext;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.GalleryLayerItemStateManager;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.GalleryViewModel;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS944S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Coa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C329170Coa {
    public static final /* synthetic */ int LJIIIZ = 0;
    public final GalleryLayerItemStateManager LIZ;
    public final GalleryContext LIZIZ;
    public final InterfaceC329210Coe LIZJ;
    public final C324850Chc LIZLLL;
    public final C326040CjX LJ;
    public C329180Cob LJFF;
    public final C326050CjY LJI;
    public GalleryVO LJII;
    public String LJIIIIZZ;

    public final void LIZJ(String str) {
        if (Intrinsics.areEqual(this.LJIIIIZZ, str)) {
            return;
        }
        this.LJIIIIZZ = str;
        ActionContext actionContext = this.LIZLLL.LIZIZ.getActionContext();
        if (actionContext != null) {
            C324500Ch3 c324500Ch3 = C0CXH.LIZLLL;
            Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("spec_id", str));
            c324500Ch3.getClass();
            SlcCommonAction slcCommonActionLIZ = C324500Ch3.LIZ("gallery_sku_preview", null, mapMapOf);
            ActionUIContext actionUIContext = new ActionUIContext(null, null, null, 4, null);
            ActionExtensionKt.setSlcContext(actionUIContext, this.LIZLLL.LIZIZ);
            actionContext.handleAction(slcCommonActionLIZ, actionUIContext, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [X.0Cob, X.0CvH] */
    public final void LIZ(GalleryVO galleryVO) {
        boolean z;
        GalleryBottom bottom;
        List<ISlice> slices;
        GalleryBottom bottom2;
        GalleryBottomConfig config;
        Map<String, GallerySliceVisibilityConfig> visibility;
        final GallerySliceVisibilityConfig gallerySliceVisibilityConfig;
        GalleryLayerItemStateManager galleryLayerItemStateManager;
        GalleryPendants pendants;
        List<ISlice> slices2;
        if (this.LJII == null) {
            z = true;
        } else {
            z = false;
        }
        this.LJII = galleryVO;
        C326040CjX c326040CjX = this.LJ;
        if (galleryVO != null) {
            bottom = galleryVO.getBottom();
        } else {
            bottom = null;
        }
        C326000CjT c326000CjT = c326040CjX.LIZIZ;
        if (bottom != null) {
            slices = bottom.getSlices();
        } else {
            slices = null;
        }
        c326000CjT.LIZ(slices, c326040CjX.LIZJ);
        GalleryContext galleryContext = this.LIZIZ;
        if (galleryContext != null && galleryContext.LIZ()) {
            C326050CjY c326050CjY = this.LJI;
            if (galleryVO != null) {
                pendants = galleryVO.getPendants();
            } else {
                pendants = null;
            }
            C326000CjT c326000CjT2 = c326050CjY.LIZJ;
            if (pendants != null) {
                slices2 = pendants.getSlices();
            } else {
                slices2 = null;
            }
            c326000CjT2.LIZ(slices2, null);
        }
        C329180Cob c329180Cob = this.LJFF;
        if (c329180Cob != null && (galleryLayerItemStateManager = this.LIZ) != null) {
            galleryLayerItemStateManager.LJI(c329180Cob);
        }
        GalleryVO galleryVO2 = this.LJII;
        if (galleryVO2 != null && (bottom2 = galleryVO2.getBottom()) != null && (config = bottom2.getConfig()) != null && (visibility = config.getVisibility()) != null && (gallerySliceVisibilityConfig = visibility.get("bottom")) != null) {
            final LinearLayout linearLayout = this.LJ.LIZ;
            final C333310CvG c333310CvG = new C333310CvG(false, gallerySliceVisibilityConfig.getAnimType(), true, false, false, 52);
            ?? r1 = new AbstractC333320CvH(linearLayout, c333310CvG) { // from class: X.0Cob
                @Override // X.AbstractC333320CvH
                public final boolean LIZ(int i) {
                    C329170Coa c329170Coa = this.LIZJ;
                    GallerySliceVisibilityConfig gallerySliceVisibilityConfig2 = gallerySliceVisibilityConfig;
                    c329170Coa.getClass();
                    return C329170Coa.LIZIZ(gallerySliceVisibilityConfig2, i);
                }
            };
            this.LJFF = r1;
            GalleryLayerItemStateManager galleryLayerItemStateManager2 = this.LIZ;
            if (galleryLayerItemStateManager2 != 0) {
                galleryLayerItemStateManager2.LIZ(r1);
            }
        }
        if (z) {
            String strLIZ = this.LIZJ.LIZ();
            if (strLIZ == null) {
                strLIZ = "";
            }
            LIZJ(strLIZ);
        }
    }

    public static boolean LIZIZ(GallerySliceVisibilityConfig gallerySliceVisibilityConfig, int i) {
        if (gallerySliceVisibilityConfig.getShow() != null && (!r0.isEmpty())) {
            return gallerySliceVisibilityConfig.getShow().contains(Integer.valueOf(i));
        }
        if (gallerySliceVisibilityConfig.getHide() != null && (!r0.isEmpty()) && gallerySliceVisibilityConfig.getHide().contains(Integer.valueOf(i))) {
            return false;
        }
        return true;
    }

    public C329170Coa(FragmentActivity activity, GalleryLayerItemStateManager galleryLayerItemStateManager, GalleryContext galleryContext, C330180CqD callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = galleryLayerItemStateManager;
        this.LIZIZ = galleryContext;
        this.LIZJ = callback;
        C324850Chc c324850Chc = new C324850Chc(activity, callback.LIZIZ(), callback.LIZJ());
        this.LIZLLL = c324850Chc;
        C326040CjX c326040CjX = new C326040CjX(activity, c324850Chc.LIZIZ);
        c326040CjX.LIZ.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0CuN
            public Integer a;

            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                GalleryViewModel galleryViewModel;
                if (view != null) {
                    int height = view.getHeight();
                    Integer num = this.a;
                    if (num == null || height != num.intValue()) {
                        this.a = Integer.valueOf(view.getHeight());
                        GalleryContext galleryContext2 = this.b.LIZIZ;
                        if (galleryContext2 != null && (galleryViewModel = galleryContext2.LJ) != null) {
                            GalleryViewModel.Yk1(galleryViewModel.b, Integer.valueOf(view.getHeight()));
                        }
                    }
                }
            }
        });
        this.LJ = c326040CjX;
        this.LJI = new C326050CjY(activity, c324850Chc.LIZIZ, new ALambdaS944S0100000_7(this, 98));
        c324850Chc.LIZIZ.LIZ = new ALambdaS838S0100000_7(this, 467);
    }
}
