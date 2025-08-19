package X;

import android.app.Activity;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.target.adapt.TargetSdkAdaptKt;
import com.ss.android.ugc.aweme.utils.permission.AwemePermissionUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0l2f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1346780l2f extends AbstractC1506330pC0 {
    public static final String[] b;
    public final String a;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    static {
        String[] strArr;
        boolean booleanValue = false;
        try {
            booleanValue = SettingsManager.getInstance().getBooleanValue("start_commerce_publish_permission_settings", false);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.set1.sta101", "ispedow2", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (booleanValue && !TargetSdkAdaptKt.needAdaptToTarget33()) {
            strArr = new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO", "android.permission.WRITE_EXTERNAL_STORAGE"};
        } else {
            strArr = new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO"};
        }
        b = strArr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1346780l2f(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "startCommercePublish";
    }

    public final void LIZJ(final InterfaceC537170KvI interfaceC537170KvI, final JSONObject jSONObject) throws JSONException {
        final Activity activity = ViewUtils.getActivity(getContext());
        if (activity != null && !AwemePermissionUtils.LIZ(activity, b)) {
            EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(activity, TokenCert.Companion.with("bpea-commercialize_star_js_startcommercepublishmethod"));
            String[] strArr = b;
            ezPermissionRequestBuilderWith.permissions((String[]) Arrays.copyOf(strArr, strArr.length));
            ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.07wb
                @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                public final void onResult(boolean z, List<String> list, List<String> list2) {
                    Intrinsics.checkNotNullParameter(list, "<unused var>");
                    Intrinsics.checkNotNullParameter(list2, "<unused var>");
                    if (z) {
                        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                        QmiHandler.setName2(transmitHandler, "StartCommercePublishMethodV3$goToShoot$1_onResult");
                        final C1346780l2f c1346780l2f = this;
                        final JSONObject jSONObject2 = jSONObject;
                        final InterfaceC537170KvI interfaceC537170KvI2 = interfaceC537170KvI;
                        transmitHandler.post(new Runnable() { // from class: X.07wc
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() throws JSONException {
                                c1346780l2f.LIZLLL(interfaceC537170KvI2, jSONObject2);
                            }
                        });
                        return;
                    }
                    AdALogHelper.LIZJ("startCommercePublish", "Request Mission Permissions Failed");
                    interfaceC537170KvI.onFailed(0, "request missino permissions failed");
                    TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler2, "StartCommercePublishMethodV3$goToShoot$1_onResult");
                    final Activity activity2 = activity;
                    transmitHandler2.post(new Runnable() { // from class: X.07le
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            UIUtils.displayToast(activity2, R.string.__res_0x7f117651);
                        }
                    });
                }
            });
            return;
        }
        LIZLLL(interfaceC537170KvI, jSONObject);
    }

    public final void LIZIZ(JSONObject jSONObject, C1440650nU4 c1440650nU4) throws JSONException {
        if (jSONObject != null && jSONObject.length() != 0) {
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj = jSONObject.get(next);
                if (obj instanceof Integer) {
                    c1440650nU4.LIZIZ(next, ((Number) obj).intValue());
                } else if (obj instanceof Long) {
                    c1440650nU4.LIZJ(next, ((Number) obj).longValue());
                } else if (obj instanceof Double) {
                    c1440650nU4.LIZ(next, ((Number) obj).doubleValue());
                } else if (obj instanceof String) {
                    c1440650nU4.LIZLLL(next, (String) obj);
                } else if (obj instanceof Boolean) {
                    c1440650nU4.LIZLLL(next, String.valueOf(((Boolean) obj).booleanValue()));
                } else if (obj instanceof JSONObject) {
                    LIZIZ((JSONObject) obj, c1440650nU4);
                }
            }
        }
    }

    public final void LIZLLL(InterfaceC537170KvI interfaceC537170KvI, JSONObject jSONObject) throws JSONException {
        Activity activity;
        C1440650nU4 c1440650nU4 = new C1440650nU4("sslocal://openRecord");
        LIZIZ(jSONObject, c1440650nU4);
        String strLJ = c1440650nU4.LJ();
        Intrinsics.checkNotNullExpressionValue(strLJ, "build(...)");
        try {
            Context context = getContext();
            if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                if ((activity instanceof AbsActivity) && !((AbsActivity) activity).isActive()) {
                    AdALogHelper.LIZJ("startCommercePublish", "activity isn't active");
                    interfaceC537170KvI.onFailed(0, "activity isn't active");
                    return;
                } else if (C811950VmQ.LIZ().startAdsAppActivity(activity, strLJ)) {
                    AdALogHelper.LJIIIIZZ("startCommercePublish", "open schema success");
                    interfaceC537170KvI.onSuccess(null);
                    return;
                } else {
                    AdALogHelper.LIZJ("startCommercePublish", "open startAdsAppActivity fail");
                    interfaceC537170KvI.onFailed(0, "startAdsAppActivity fail");
                    return;
                }
            }
            AdALogHelper.LIZJ("startCommercePublish", "context isn't activity");
            interfaceC537170KvI.onFailed(0, "context isn't activity");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.sta8.js.sta38", "opsc", "java/lang/Exception", ProfileManager.VERSION);
            AdALogHelper.LIZJ("startCommercePublish", "open schema exception");
            interfaceC537170KvI.onFailed(0, "open schema exception");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[RETURN, SYNTHETIC] */
    @Override // X.AbstractC1506330pC0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(org.json.JSONObject r22, X.InterfaceC537170KvI r23) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 475
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1346780l2f.handle(org.json.JSONObject, X.0KvI):void");
    }
}
