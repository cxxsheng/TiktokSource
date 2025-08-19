package X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.pm.PackageManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.appjump.AppJumpEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.activity.IActivityResult;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0Ksr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C535660Ksr extends BaseCommonJavaMethod {
    public final Context a;

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public C535660Ksr(WeakReference<Context> weakReference, IESJsBridge iESJsBridge) {
        super(iESJsBridge);
        Context context = null;
        if (weakReference != null) {
            for (Context baseContext = weakReference.get(); baseContext != null; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
                if ((baseContext instanceof Activity) || !(baseContext instanceof ContextWrapper)) {
                    context = baseContext;
                    break;
                }
            }
        }
        this.a = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
    public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
        String strOptString;
        JSONArray jSONArrayOptJSONArray;
        Context context;
        Activity activity;
        PackageManager packageManager;
        List listLIZ;
        C535670Kss c535670Kss = new C535670Kss(this.a);
        c535670Kss.d = "";
        c535670Kss.e = "";
        c535670Kss.f = "";
        c535670Kss.g = "";
        Object obj = c535670Kss.a;
        if (obj instanceof IActivityResult) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.activity.IActivityResult");
            ((IActivityResult) obj).setActivityResultListener(c535670Kss);
        } else if (obj instanceof C14RO) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.appcompat.widget.TintContextWrapper");
            Context baseContext = ((ContextWrapper) obj).getBaseContext();
            if (baseContext instanceof IActivityResult) {
                ((IActivityResult) baseContext).setActivityResultListener(c535670Kss);
                c535670Kss.a = baseContext;
            } else {
                c535670Kss.LIZJ(1, null);
                return;
            }
        } else {
            c535670Kss.LIZJ(1, null);
            return;
        }
        c535670Kss.h = iReturn;
        if (jSONObject != null) {
            strOptString = jSONObject.optString("maxFileSize");
        } else {
            strOptString = null;
        }
        c535670Kss.b = strOptString;
        if (jSONObject != null) {
            jSONArrayOptJSONArray = jSONObject.optJSONArray("fileType");
        } else {
            jSONArrayOptJSONArray = null;
        }
        c535670Kss.c = jSONArrayOptJSONArray;
        if (jSONObject != null) {
            jSONObject.optJSONObject("serverRequest");
        }
        Context context2 = c535670Kss.a;
        if (context2 != null && (context2 instanceof Activity)) {
            ArrayList arrayList = new ArrayList();
            arrayList.add("android.intent.action.GET_CONTENT");
            arrayList.add("android.intent.action.OPEN_DOCUMENT");
            Iterator it = arrayList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                Object next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                String str = (String) next;
                StringsKt__StringsJVMKt.equals(str, "android.intent.action.PICK", true);
                Intent intent = new Intent();
                intent.setAction(str);
                intent.setType("*/*");
                intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", false);
                intent.putExtra("android.intent.extra.LOCAL_ONLY", false);
                if (StringsKt__StringsJVMKt.equals(str, "android.intent.action.OPEN_DOCUMENT", true) || StringsKt__StringsJVMKt.equals(str, "android.intent.action.GET_CONTENT", true)) {
                    intent.addCategory("android.intent.category.OPENABLE");
                }
                try {
                    context = c535670Kss.a;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.br.mus9", "pic2au", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    c535670Kss.LIZJ(2, null);
                }
                if (context == null || (packageManager = context.getPackageManager()) == null || (listLIZ = C535670Kss.LIZ(packageManager, intent)) == null || listLIZ.size() != 0) {
                    if ((context2 instanceof Activity) && (activity = (Activity) context2) != null) {
                        AppJumpEntry.startActivityForResult(activity, intent, 100, TokenCert.Companion.with("bpea-audio_upload_need_app_jump"));
                        return;
                    }
                    return;
                }
            }
            return;
        }
        c535670Kss.LIZJ(1, null);
    }
}
