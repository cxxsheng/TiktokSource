package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.mp4parser.iso14496.part15.SyncSampleEntry;
import com.ss.android.ugc.aweme.commercialize.anchors.feed.service.AdAnchorLandPageService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18NC, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18NC extends AbstractC1506330pC0 {
    public final String a;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18NC(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "ad.getAnchorPageInfo";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.18NB] */
    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, final InterfaceC537170KvI iReturn) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        final String strOptString = params.optString("ad_id");
        String strOptString2 = params.optString("component_id");
        try {
            String strLIZ = AdAnchorLandPageService.LJ().LIZ(strOptString, strOptString2);
            if (strLIZ != null && strLIZ.length() != 0) {
                LIZIZ(strLIZ, iReturn, true);
                AdAnchorLandPageService.LJ().LIZLLL(1, 1, strOptString, "");
            } else {
                AdAnchorLandPageService.LJ().LIZIZ(strOptString, strOptString2, new C18NA() { // from class: X.18NB
                    @Override // X.C18NA
                    public final void onSuccess(String str) throws JSONException {
                        if (str != null && str.length() != 0) {
                            C18NC c18nc = this.LIZ;
                            InterfaceC537170KvI interfaceC537170KvI = iReturn;
                            c18nc.getClass();
                            C18NC.LIZIZ(str, interfaceC537170KvI, false);
                            AdAnchorLandPageService.LJ().LIZLLL(1, 0, strOptString, "");
                        }
                    }
                });
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.br.ad.GetAdAnchorPageInfoMethod", "h", "java/lang/Exception", ProfileManager.VERSION);
            AdAnchorLandPageService.LJ().LIZLLL(0, 1, strOptString, e.toString());
        }
    }

    public static void LIZIZ(String str, InterfaceC537170KvI interfaceC537170KvI, boolean z) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("page_info", new JSONObject(str));
            jSONObject.put(SyncSampleEntry.TYPE, z);
            interfaceC537170KvI.onSuccess(jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.br.ad.GetAdAnchorPageInfoMethod", "senres", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
