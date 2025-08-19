package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.bytedance.android.ec.core.hybrid.utils.SchemaOpenHelper;
import com.bytedance.android.ec.core.utils.ECLocationHelper;
import com.bytedance.android.ec.core.utils.ECUrlUtil;
import com.bytedance.android.ec.core.utils.ProductPoiInfoHelper;
import com.bytedance.android.shopping.anchorv4.dto.base.Action;
import com.bytedance.android.shopping.anchorv4.tracker.AnchorV4TrackerImpl;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.car.AnchorV4CarAddressBusinessMeta;
import com.bytedance.android.shopping.anchorv4.voavhs.car.AnchorV4CarAddressMeta;
import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0CfG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C323390CfG implements InterfaceC319430CXi {
    public final AnchorV4CarAddressMeta a;
    public final Context b;
    public final AnchorV4VM c;

    @Override // X.InterfaceC319430CXi
    public final void G(Action action, Object obj) {
    }

    @Override // X.InterfaceC319430CXi
    public final Function0<Unit> I(Action action) {
        return null;
    }

    public C323390CfG(AnchorV4CarAddressMeta anchorV4CarAddressMeta, Context context, AnchorV4VM viewModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.a = anchorV4CarAddressMeta;
        this.b = context;
        this.c = viewModel;
    }

    @Override // X.InterfaceC319430CXi
    public final void h0(View view, Action action, Object obj) {
        AnchorV4CarAddressMeta anchorV4CarAddressMeta;
        AnchorV4CarAddressBusinessMeta businessMeta;
        String linkUrl;
        String str;
        Activity activity;
        AnchorV4CarAddressMeta anchorV4CarAddressMeta2;
        AnchorV4CarAddressBusinessMeta businessMeta2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(action, "action");
        if (Intrinsics.areEqual(action.getId(), "car_address_title") && (anchorV4CarAddressMeta = this.a) != null && (businessMeta = anchorV4CarAddressMeta.getBusinessMeta()) != null && (linkUrl = businessMeta.getLinkUrl()) != null) {
            new Ref.ObjectRef();
            ECUrlUtil eCUrlUtil = ECUrlUtil.INSTANCE;
            if (ECLocationHelper.INSTANCE.isLocationEnabled(this.b)) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            String strReplaceOrAppend = eCUrlUtil.replaceOrAppend(linkUrl, "gpsOn", str);
            String poiSelectedId = ProductPoiInfoHelper.INSTANCE.getPoiSelectedId();
            if (poiSelectedId == null && ((anchorV4CarAddressMeta2 = this.a) == null || (businessMeta2 = anchorV4CarAddressMeta2.getBusinessMeta()) == null || (poiSelectedId = businessMeta2.getSelectedShopId()) == null)) {
                poiSelectedId = "";
            }
            String strReplaceOrAppend2 = eCUrlUtil.replaceOrAppend(strReplaceOrAppend, "selectedShopId", poiSelectedId);
            Context context = this.b;
            if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                SchemaOpenHelper.openLiveLynxContainer(strReplaceOrAppend2, activity);
            }
            C326810Ckm c326810Ckm = C326810Ckm.LIZ;
            AnchorV4VM anchorV4VM = this.c;
            c326810Ckm.getClass();
            AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
            if (anchorV4TrackerImplLIZIZ != null) {
                anchorV4TrackerImplLIZIZ.LIZ("click_offline_store_entrance", true, "", false, null);
            }
        }
    }
}
