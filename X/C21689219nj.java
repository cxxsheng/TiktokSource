package X;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.router.RouteManager;
import com.tt.appbrandimpl.MiniAppRedundantServiceImpl;
import java.util.Iterator;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.19nj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21689219nj implements InterfaceC290330BJk {
    @Override // X.InterfaceC290330BJk
    public final boolean match(String schema) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Uri uri = Uri.parse(schema);
        String scheme = uri.getScheme();
        String str = "";
        if (scheme == null) {
            scheme = "";
        }
        String host = uri.getHost();
        if (host != null) {
            str = host;
        }
        String scheme2 = RouteManager.getInstance().getRoutesConfig().getScheme();
        String[] otherSchemes = RouteManager.getInstance().getRoutesConfig().getOtherSchemes();
        Object[] objArr = (Object[]) SettingsManager.getInstance().getValueSafely("bdp_openSchema_use_deeplink_host", String[].class, null);
        if (objArr != null) {
            Iterator it = ArrayIteratorKt.iterator(objArr);
            while (it.hasNext()) {
                String str2 = (String) it.next();
                if (!TextUtils.isEmpty(str) && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) str2, false, 2, (Object) null)) {
                    z = true;
                    break;
                }
            }
            z = false;
        } else {
            z = false;
        }
        Iterator it2 = ArrayIteratorKt.iterator(otherSchemes);
        while (true) {
            if (it2.hasNext()) {
                if (Intrinsics.areEqual(scheme, it2.next())) {
                    z2 = true;
                    break;
                }
            } else {
                z2 = false;
                break;
            }
        }
        if ((!Intrinsics.areEqual(scheme, scheme2) && !z2) || z) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC290330BJk
    public final void LIZIZ(Activity activity, String str, String str2, Function2 function2, JSONObject jSONObject) {
        C290320BJj.LIZ(this, activity, str, str2, function2, jSONObject);
    }

    @Override // X.InterfaceC290330BJk
    public final boolean LIZ(Activity activity, String schema, String str, boolean z, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(schema, "schema");
        return MiniAppRedundantServiceImpl.createIMiniAppRedundantServicebyMonsterPlugin(false).openAdOpenUrl((Context) activity, schema, false);
    }
}
