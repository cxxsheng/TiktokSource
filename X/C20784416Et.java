package X;

import Y.ADListenerS722S0100000_42;
import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemepaas_adapt.douyin.DefaultMainFlavorService;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.poi.IPoiSearchService;
import com.ss.android.ugc.aweme.poi.PoiMobServiceImpl;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.model.AnchorPostRole;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.search.PoiSearchDialog;
import com.ss.android.ugc.aweme.poi.services.PoiSearchService;
import com.ss.android.ugc.aweme.services.IExternalService;
import java.util.Map;

/* renamed from: X.16Et, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20784416Et {
    public static volatile C20784416Et LIZJ;
    public InterfaceC20784616Ev LIZ;
    public long LIZIZ;

    public static C20784416Et LIZ() {
        if (LIZJ == null) {
            synchronized (C20784416Et.class) {
                LIZJ = new C20784416Et();
            }
        }
        return LIZJ;
    }

    public final void LIZIZ(final FragmentActivity fragmentActivity, final Bundle bundle) {
        if (!SimpleLocationHelper.isLocationEnabled()) {
            SimpleLocationHelper.Companion.getINSTANCE().requestLocationPermissionWithCertification(fragmentActivity, TokenCert.with("bpea-poi_sticker_search_request_location"), new C0L2B() { // from class: X.16Eu
                @Override // X.C0L2B
                public final void onPermissionGranted() {
                    this.LIZJ.LIZJ(fragmentActivity, bundle);
                }

                @Override // X.C0L2B
                public final void onPermissionDenied() {
                    DefaultMainFlavorService.LJIILIIL().LJ();
                    DmtToast.makeNegativeToast(fragmentActivity, R.string.__res_0x7f110813).show();
                }
            });
        } else {
            LIZJ(fragmentActivity, bundle);
        }
    }

    public final void LIZJ(final Activity activity, Bundle bundle) {
        IPoiSearchService iPoiSearchServiceLJII;
        if (System.currentTimeMillis() - this.LIZIZ < 1000) {
            return;
        }
        this.LIZIZ = System.currentTimeMillis();
        InterfaceC20784616Ev interfaceC20784616Ev = this.LIZ;
        if (interfaceC20784616Ev != null) {
            interfaceC20784616Ev.onShow();
        }
        if (activity == null || activity.isFinishing() || (iPoiSearchServiceLJII = PoiSearchService.LJII()) == null) {
            return;
        }
        if (bundle == null) {
            bundle = new Bundle();
        }
        PoiSearchDialog poiSearchDialogLIZ = iPoiSearchServiceLJII.LIZ(activity, bundle, new C160X() { // from class: X.16F8
            @Override // X.C160X
            public final void LIZ(IPoiSearchService.ResultType resultType, PoiStruct poiStruct, String str, int i) {
                String str2;
                String str3;
                C20784416Et c20784416Et = this.LIZ;
                Activity activity2 = activity;
                InterfaceC20784616Ev interfaceC20784616Ev2 = c20784416Et.LIZ;
                if (interfaceC20784616Ev2 != null) {
                    interfaceC20784616Ev2.LIZ(poiStruct, str);
                    if (activity2 != null && !activity2.isFinishing()) {
                        String strLJLL = PoiServiceImpl.LLJJJJLIIL().LJLL("keyword", poiStruct);
                        if (TextUtils.isEmpty(strLJLL)) {
                            str2 = "default_search_poi";
                        } else {
                            str2 = "search_poi";
                        }
                        if (!"NULL".equalsIgnoreCase(poiStruct.getPoiId())) {
                            String strLJLL2 = PoiServiceImpl.LLJJJJLIIL().LJLL("order", poiStruct);
                            Map<Object, Object> dataMapForEditActivity = IExternalService.Companion.getOrDefault().infoService().getDataMapForEditActivity(activity2);
                            if (dataMapForEditActivity != null && dataMapForEditActivity.containsKey("creation_id")) {
                                str3 = (String) dataMapForEditActivity.get("creation_id");
                            } else {
                                str3 = "";
                            }
                            if (TextUtils.isEmpty(strLJLL2)) {
                                strLJLL2 = GeckoXAdapter.INVALID_BUCKET_ID;
                            }
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            AnchorPostRole.Companion.getClass();
                            String label = C16XQ.LIZ(i).getLabel();
                            eventMapBuilderNewBuilder.appendParam("enter_from", "poi_sticker");
                            eventMapBuilderNewBuilder.appendParam("creation_id", str3);
                            eventMapBuilderNewBuilder.appendParam("poi_type", String.valueOf(poiStruct.iconType));
                            eventMapBuilderNewBuilder.appendParam("poi_id", poiStruct.poiId);
                            eventMapBuilderNewBuilder.appendParam("enter_method", str2);
                            eventMapBuilderNewBuilder.appendParam("content_type", UGCMonitor.TYPE_VIDEO);
                            eventMapBuilderNewBuilder.appendParam("log_pb", PoiServiceImpl.LLJJJJLIIL().LJLL("logpb", poiStruct));
                            eventMapBuilderNewBuilder.appendParam("is_sticker_poi", 1);
                            eventMapBuilderNewBuilder.appendParam("order", strLJLL2);
                            eventMapBuilderNewBuilder.appendParam("key_word", strLJLL);
                            eventMapBuilderNewBuilder.appendParam("is_media_location", poiStruct.isCandidate());
                            eventMapBuilderNewBuilder.appendParam("distance_info", poiStruct.getDistance());
                            eventMapBuilderNewBuilder.appendParam("user_type", label);
                            eventMapBuilderNewBuilder.appendParam("search_region_type", str);
                            PoiMobServiceImpl.LJJIJIL().LJIILIIL(poiStruct, "choose_poi", eventMapBuilderNewBuilder);
                        }
                    }
                }
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(poiSearchDialogLIZ, new ADListenerS722S0100000_42(this, 0));
        PoiServiceImpl.LLJJJJLIIL().LJJ(poiSearchDialogLIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(poiSearchDialogLIZ);
    }
}
