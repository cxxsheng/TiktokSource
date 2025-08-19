package X;

import com.bytedance.android.livelite.settings.LiveLiteSettings;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0ArW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C280030ArW {
    public final String LIZ;
    public final boolean LIZIZ;

    public final Boolean LIZ() {
        return Boolean.valueOf(((JSONObject) LiveLiteSettings.LIZJ.getValue()).optBoolean(this.LIZ, Boolean.valueOf(this.LIZIZ).booleanValue()));
    }

    public C280030ArW(String key, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ = key;
        this.LIZIZ = z;
    }
}
