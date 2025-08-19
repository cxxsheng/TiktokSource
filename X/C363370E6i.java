package X;

import android.net.Uri;
import com.bytedance.android.ec.yata.common.biz.IYaTaInstance;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0E6i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C363370E6i {
    public String LIZ;
    public String LIZIZ;
    public Map<String, ? extends Object> LIZJ;
    public final IYaTaInstance LIZLLL;

    public C363370E6i(IYaTaInstance iYaTaInstance) {
        this.LIZLLL = iYaTaInstance;
    }

    public static String LIZ(String str, Map map) {
        String string;
        if (map != null && !map.isEmpty()) {
            Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    String str2 = (String) entry.getKey();
                    Object value = entry.getValue();
                    if (value != null) {
                        string = value.toString();
                    } else {
                        string = null;
                    }
                    builderBuildUpon.appendQueryParameter(str2, string);
                }
            }
            String string2 = builderBuildUpon.build().toString();
            Intrinsics.checkExpressionValueIsNotNull(string2, "uriBuilder.build().toString()");
            return string2;
        }
        return str;
    }
}
