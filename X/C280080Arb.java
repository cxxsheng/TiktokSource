package X;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.livelite.settings.LiveLiteSettings;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Arb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C280080Arb<T> {
    public final String LIZ;
    public final Type LIZIZ;
    public final T LIZJ;

    public final T LIZ() {
        String strOptString = ((JSONObject) LiveLiteSettings.LIZJ.getValue()).optString(this.LIZ, null);
        if (strOptString != null && strOptString.length() != 0) {
            return (T) GsonProtectorUtils.fromJson(GsonHelper.get(), strOptString, this.LIZIZ);
        }
        return this.LIZJ;
    }

    public final T LIZIZ() {
        String strOptString = ((JSONObject) LiveLiteSettings.LIZJ.getValue()).optString(this.LIZ, null);
        if (strOptString == null || strOptString.length() == 0) {
            return null;
        }
        return (T) GsonProtectorUtils.fromJson(GsonHelper.get(), strOptString, this.LIZIZ);
    }

    public C280080Arb(String key, Type clazz, T t2) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        this.LIZ = key;
        this.LIZIZ = clazz;
        this.LIZJ = t2;
    }
}
