package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.room.api.ILiveShareService;
import com.bytedance.android.live.room.api.share.model.LiveShareType;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.android.livehostapi.business.depend.share.ShareSubScene;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.share.ILiveQrCodeShareHelper;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.web.jsbridge2.CallContext;
import java.util.HashMap;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0od8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1484710od8 extends AbstractC1409650mg4<C1484720od9, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        ILiveQrCodeShareHelper qrCodeShareHelper;
        String relatedReviewContent;
        Activity activity;
        InterfaceC1618870s7W interfaceC1618870s7W;
        C1484720od9 params = (C1484720od9) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        HashMap<String, String> map = new HashMap<>();
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        if (filter != null) {
            map.putAll(filter.getMap());
        }
        ILiveLogFilter filter2 = C2359291HGy.LIZLLL().getFilter(Room.class);
        if (filter != null) {
            map.putAll(filter2.getMap());
        }
        map.put("enter_from", "sjb_afterheat");
        map.put("room_type", "h5_activity");
        map.put("content_type", "sjb_afterheat");
        map.put("sjb_content_type", "sjb_afterheat");
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null) {
            qrCodeShareHelper = liveService.getQrCodeShareHelper(5);
        } else {
            qrCodeShareHelper = null;
        }
        if (LoaderUtil.INSTANCE.isNotNullOrEmpty(params.LIZLLL())) {
            if (qrCodeShareHelper != null) {
                qrCodeShareHelper.LJI(new ImageModel(params.LIZLLL(), CollectionsKt__CollectionsJVMKt.listOf(params.LIZLLL())));
                qrCodeShareHelper.LJII(new ImageModel(params.LIZ(), CollectionsKt__CollectionsJVMKt.listOf(params.LIZ())));
            }
        } else if (qrCodeShareHelper != null) {
            qrCodeShareHelper.LJII(new ImageModel(params.LIZ(), CollectionsKt__CollectionsJVMKt.listOf(params.LIZ())));
        }
        C1484740odB c1484740odB = new C1484740odB();
        c1484740odB.LIZ = 4;
        if ((qrCodeShareHelper instanceof InterfaceC1618870s7W) && (interfaceC1618870s7W = (InterfaceC1618870s7W) qrCodeShareHelper) != null) {
            c1484740odB.LJ = interfaceC1618870s7W;
        }
        C20675715oe c20675715oeBuilder = ShareParams.builder();
        if (c20675715oeBuilder != null) {
            c20675715oeBuilder.LJIILJJIL = params.LIZIZ();
            c20675715oeBuilder.LJJIL = params.LIZJ();
            c20675715oeBuilder.LLFFF = c1484740odB;
            c20675715oeBuilder.LJJIJLIJ = ShareSubScene.LiveAfterMatch;
            c20675715oeBuilder.LJJJI = map;
            c20675715oeBuilder.LJLJJI = "sjb_afterheat";
            C0LDV c0ldv = new C0LDV();
            if (qrCodeShareHelper == null || (relatedReviewContent = qrCodeShareHelper.getRelatedReviewContent()) == null) {
                relatedReviewContent = "";
            }
            c0ldv.LJIIIZ = relatedReviewContent;
            c20675715oeBuilder.LJJJJJ = c0ldv;
            ShareParams shareParamsLIZ = c20675715oeBuilder.LIZ();
            C1873907Fm c1873907Fm = new C1873907Fm(null);
            Context context2 = context.getContext();
            if ((context2 instanceof Activity) && (activity = (Activity) context2) != null) {
                c1873907Fm.LIZIZ = activity;
            }
            ILiveShareService iLiveShareService = (ILiveShareService) ServiceManager.LJIIJ(ILiveShareService.class);
            c1873907Fm.LIZLLL = shareParamsLIZ;
            iLiveShareService.share(c1873907Fm.LIZ(), "ShareImageUrlToPanelMethod", LiveShareType.SHARE_DIALOG, null);
        }
        finishWithSuccess();
    }
}
