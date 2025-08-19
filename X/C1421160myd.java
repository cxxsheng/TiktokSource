package X;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import androidx.fragment.app.DialogFragment;
import com.bytedance.android.annie.container.fragment.AnnieFragmentManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.ies.web.jsbridge2.JsBridgeException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0myd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1421160myd extends BaseStatelessMethod<JSONObject, Object> {
    public final Activity a;
    public final DialogFragment b;

    public C1421160myd(Activity activity) {
        this.a = activity;
    }

    public C1421160myd(DialogFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.b = fragment;
    }

    public C1421160myd(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        DialogFragment dialogFragment = (DialogFragment) providerFactory.provideInstance(DialogFragment.class);
        if (dialogFragment != null) {
            this.b = dialogFragment;
        }
        Activity activity = (Activity) providerFactory.provideInstance(Activity.class);
        if (activity != null) {
            this.a = activity;
        }
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
    public final Object invoke(JSONObject jSONObject, CallContext context) throws JsBridgeException {
        JSONObject params = jSONObject;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String strOptString = params.optString("containerID");
        String strOptString2 = params.optString("schema");
        if (strOptString != null && !StringsKt__StringsKt.isBlank(strOptString)) {
            if (!AnnieFragmentManager.LIZ(strOptString, 6, false)) {
                terminate("containerID is invalid");
            }
        } else {
            DialogFragment dialogFragment = this.b;
            if (dialogFragment != null) {
                dialogFragment.dismissAllowingStateLoss();
            } else {
                Activity activity = this.a;
                if (activity != null) {
                    activity.finish();
                } else {
                    terminate();
                }
            }
        }
        if (strOptString2 == null || strOptString2.length() == 0) {
            terminate("schema is null");
            if (strOptString2 == null) {
                return null;
            }
        }
        Context context2 = context.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "context.context");
        Uri uri = Uri.parse(strOptString2);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(schema)");
        Boolean.valueOf(C839040Wp1.LIZ.LJLJL(context2, uri, null, null)).booleanValue();
        return null;
    }
}
