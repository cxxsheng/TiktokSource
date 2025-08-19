package X;

import androidx.lifecycle.Lifecycle;
import com.bytedance.android.ec.sdk.helper.ECUserService;
import com.bytedance.android.shopping.anchorv4.dto.components.TagsScrollBoxComponent;
import com.bytedance.android.shopping.anchorv4.nav.controls.TopRightControlsMeta;
import com.bytedance.android.shopping.anchorv4.params.AnchorV4Param;
import com.bytedance.android.shopping.anchorv4.params.V4NativeParams;
import com.bytedance.android.shopping.anchorv4.tracker.AnchorV4TrackerImpl;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.base.components.TagsScrollBoxComponentView;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0CiN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C325320CiN implements InterfaceC327460Clp {
    public final AnchorV4VM LIZ;
    public final C325280CiJ LIZIZ;
    public final List<InterfaceC325420CiX> LIZJ;

    @Override // X.InterfaceC327460Clp
    public final C325280CiJ LIZ() {
        return this.LIZIZ;
    }

    /* JADX WARN: Type inference failed for: r7v0, types: [X.0Ckn] */
    public C325320CiN(TagsScrollBoxComponentView tagsScrollBoxComponentView, TagsScrollBoxComponent tagsScrollBoxComponent, TopRightControlsMeta topRightControlsMeta, Lifecycle lifecycle, AnchorV4VM anchorV4VM) {
        String productId;
        AnchorV4Param anchorV4Param;
        V4NativeParams nativeParams;
        this.LIZ = anchorV4VM;
        if (anchorV4VM != null && (anchorV4Param = anchorV4VM.e) != null && (nativeParams = anchorV4Param.getNativeParams()) != null) {
            productId = nativeParams.getProductId();
        } else {
            productId = null;
        }
        C325280CiJ c325280CiJ = new C325280CiJ(productId, tagsScrollBoxComponentView, tagsScrollBoxComponent, topRightControlsMeta, lifecycle, new InterfaceC325270CiI() { // from class: X.0Ckn
            @Override // X.InterfaceC325270CiI
            public final void LIZIZ() {
                AnchorV4TrackerImpl anchorV4TrackerImplLJFF;
                C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                AnchorV4VM anchorV4VM2 = this.LIZ.LIZ;
                c326810Ckm.getClass();
                AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM2);
                if (anchorV4TrackerImplLIZIZ != null && (anchorV4TrackerImplLJFF = anchorV4TrackerImplLIZIZ.LJFF("ecom_share_head_show")) != null) {
                    anchorV4TrackerImplLJFF.LIZLLL = MapsKt__MapsKt.mapOf(TuplesKt.to("share_with_head", ProfileManager.VERSION), TuplesKt.to("share_content", "product_detail"), TuplesKt.to("share_action_type", "click"), TuplesKt.to("user_id", ECUserService.INSTANCE.getCurrentUserId()));
                    anchorV4TrackerImplLJFF.LIZ("ecom_share_head_show", true, "", false, null);
                }
            }

            @Override // X.InterfaceC325270CiI
            public final void LIZ(boolean z) {
                String str;
                C328220Cn3 c328220Cn3Pl1;
                InterfaceC328930CoC interfaceC328930CoC;
                C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                AnchorV4VM anchorV4VM2 = this.LIZ.LIZ;
                if (z) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                c326810Ckm.getClass();
                AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM2);
                if (anchorV4TrackerImplLIZIZ != null && (interfaceC328930CoC = anchorV4TrackerImplLIZIZ.LIZIZ) != null) {
                    interfaceC328930CoC.X91(str);
                }
                AnchorV4VM anchorV4VM3 = this.LIZ.LIZ;
                if (anchorV4VM3 != null && (c328220Cn3Pl1 = anchorV4VM3.pl1()) != null) {
                    c328220Cn3Pl1.LJIILJJIL = Boolean.valueOf(z);
                }
            }
        });
        this.LIZIZ = c325280CiJ;
        this.LIZJ = CollectionsKt__CollectionsJVMKt.listOf(c325280CiJ);
    }
}
