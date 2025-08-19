package X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.AnnieEnv;
import com.lynx.tasm.LynxEnv;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0ofb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1486240ofb {
    public static String LIZ(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        Uri uri = Uri.parse(url);
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Uri.Builder builderBuildUpon = uri.buildUpon();
        Map<String, String> mapLJJLIIIJLJLI = ((InterfaceC1923607Yp) Annie.LJIIIZ(InterfaceC1923607Yp.class, "host")).LJJLIIIJLJLI();
        C1484260ocP.LIZLLL("LynxComponent", "===LynxComponent 拼接公共参数===", false);
        if (mapLJJLIIIJLJLI != null) {
            C1484260ocP.LIZLLL("LynxComponent", mapLJJLIIIJLJLI.toString(), false);
        }
        Iterator<T> it = mapLJJLIIIJLJLI.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            CharSequence charSequence = (CharSequence) entry.getValue();
            if (charSequence != null && !StringsKt__StringsKt.isBlank(charSequence) && !queryParameterNames.contains(entry.getKey())) {
                builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
        }
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "uriBuilder.build().toString()");
        return string;
    }

    public static C2399231IpK LIZIZ(Context context, String str, String url, String containerId, C1538380q1h annieContext, boolean z) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        Intrinsics.checkNotNullParameter(annieContext, "annieContext");
        Bundle bundle = annieContext.getBundle();
        if (bundle != null) {
            lValueOf = Long.valueOf(bundle.getLong("open_time"));
        } else {
            lValueOf = null;
        }
        return LIZJ(context, str, url, containerId, lValueOf, z, annieContext.getBizKey());
    }

    public static C2399231IpK LIZJ(Context context, String str, String url, String containerId, Long l, boolean z, String bizKey) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        Intrinsics.checkNotNullParameter(bizKey, "bizKey");
        if (str == null) {
            str = "";
        }
        C2399231IpK c2399231IpKLIZ = AnnieEnv.LIZ(context, str, url, bizKey, false);
        String lynxVersion = LynxEnv.inst().getLynxVersion();
        Intrinsics.checkNotNullExpressionValue(lynxVersion, "inst().lynxVersion");
        c2399231IpKLIZ.LLJILLL(lynxVersion);
        c2399231IpKLIZ.LLIIIJ(containerId);
        c2399231IpKLIZ.LLJJIJIIJIL(z ? 1 : 0);
        c2399231IpKLIZ.LLJILJIL(url);
        if (l != null) {
            c2399231IpKLIZ.LLIZLLLIL(l.toString());
            c2399231IpKLIZ.LLIIIL(l.toString());
        }
        return c2399231IpKLIZ;
    }
}
