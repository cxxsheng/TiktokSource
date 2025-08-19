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
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.ss.android.ugc.aweme.target.adapt.TargetSdkAdaptKt;
import com.ss.android.ugc.aweme.utils.permission.AwemePermissionUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0l2e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1346770l2e extends BaseCommonJavaMethod {
    public static final String[] a;

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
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
        a = strArr;
    }

    public C1346770l2e(IESJsBridge iESJsBridge) {
        super(iESJsBridge);
    }

    public final void LJIIIZ(final JSONObject jSONObject) throws JSONException {
        Context context;
        WeakReference<Context> weakReference = this.mContextRef;
        if (weakReference != null) {
            context = weakReference.get();
        } else {
            context = null;
        }
        final Activity activity = ViewUtils.getActivity(context);
        if (activity != null && !AwemePermissionUtils.LIZ(activity, a)) {
            EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(activity, TokenCert.Companion.with("bpea-commercialize_star_js_startcommercepublishmethod"));
            String[] strArr = a;
            ezPermissionRequestBuilderWith.permissions((String[]) Arrays.copyOf(strArr, strArr.length));
            ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.07wY
                @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                public final void onResult(boolean z, List<String> list, List<String> list2) {
                    Intrinsics.checkNotNullParameter(list, "<unused var>");
                    Intrinsics.checkNotNullParameter(list2, "<unused var>");
                    if (z) {
                        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                        QmiHandler.setName2(transmitHandler, "StartCommercePublishMethod$goToShoot$1_onResult");
                        final C1346770l2e c1346770l2e = this.a;
                        final JSONObject jSONObject2 = jSONObject;
                        transmitHandler.post(new Runnable() { // from class: X.07wZ
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() throws JSONException {
                                c1346770l2e.LJIIJ(jSONObject2);
                            }
                        });
                        return;
                    }
                    AdALogHelper.LIZJ("StartMissionMethod", "Request Mission Permissions Failed");
                    TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler2, "StartCommercePublishMethod$goToShoot$1_onResult");
                    final Activity activity2 = activity;
                    transmitHandler2.post(new Runnable() { // from class: X.07ld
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
        LJIIJ(jSONObject);
    }

    public final void LJIIJ(JSONObject jSONObject) throws JSONException {
        Activity activity;
        if (jSONObject == null) {
            return;
        }
        C1440650nU4 c1440650nU4 = new C1440650nU4("sslocal://openRecord");
        LJIIIIZZ(jSONObject, c1440650nU4);
        String strLJ = c1440650nU4.LJ();
        Intrinsics.checkNotNullExpressionValue(strLJ, "build(...)");
        try {
            WeakReference<Context> weakReference = this.mContextRef;
            Context context = null;
            if (weakReference != null) {
                context = weakReference.get();
            }
            if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                if ((activity instanceof AbsActivity) && !((AbsActivity) activity).isActive()) {
                    return;
                }
                C811950VmQ.LIZ().startAdsAppActivity(activity, strLJ);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.sta8.js.sta23", "opsc", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LJIIIIZZ(JSONObject jSONObject, C1440650nU4 c1440650nU4) throws JSONException {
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
                    LJIIIIZZ((JSONObject) obj, c1440650nU4);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x016b  */
    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(org.json.JSONObject r22, com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod.IReturn r23) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 460
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1346770l2e.handle(org.json.JSONObject, com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod$IReturn):void");
    }
}
