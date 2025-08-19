package X;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17RR, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17RR implements C07VH, C17RS {
    public final C17RQ a;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public C17RR(C17RQ service) {
        Intrinsics.checkNotNullParameter(service, "service");
        this.a = service;
    }

    @Override // X.C17RS
    public final void removeStorage(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.a.Fn(key);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [X.17RT] */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.17RT] */
    @Override // X.C17RS
    public final C17RT getStorage(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Object objIg = this.a.ig(key, Object.class);
        if (objIg == null) {
            final String str = null;
            return new Object(str) { // from class: X.17RT

                @SerializedName("value")
                public final String LIZ;

                {
                    this.LIZ = str;
                }
            };
        }
        final String json = GsonProtectorUtils.toJson(GsonHelper.get(), objIg);
        json.toString();
        return new Object(json) { // from class: X.17RT

            @SerializedName("value")
            public final String LIZ;

            {
                this.LIZ = json;
            }
        };
    }

    @Override // X.C17RS
    public final void setStorage(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.a.EI(key, value, String.class);
    }
}
