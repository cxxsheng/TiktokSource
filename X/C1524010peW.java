package X;

import android.net.Uri;
import android.os.Bundle;
import com.bytedance.ies.argus.api.params.ArgusContainerCreateType;
import com.bytedance.ies.argus.bean.ArgusVerifyAction;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0peW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1524010peW extends AbstractC1523670pdy {
    public final Uri LIZIZ;
    public final ArgusContainerCreateType LIZJ;
    public final String LIZLLL;
    public final Bundle LJ;

    @Override // X.AbstractC1524090pee
    public final JSONObject LIZJ(ArgusVerifyAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        JSONObject jSONObject = new JSONObject();
        C03BY.LIZIZ("schema", String.valueOf(this.LIZIZ), jSONObject);
        C03BY.LIZIZ("anniex_bid", this.LIZLLL, jSONObject);
        return jSONObject;
    }

    @Override // X.AbstractC1524090pee
    public final JSONObject LIZLLL(ArgusVerifyAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        JSONObject jSONObject = new JSONObject();
        C03BY.LIZIZ("schema", String.valueOf(this.LIZIZ), jSONObject);
        C03BY.LIZIZ("container_create_type", this.LIZJ.getStrValue(), jSONObject);
        C03BY.LIZIZ("anniex_bid", this.LIZLLL, jSONObject);
        return jSONObject;
    }

    @Override // X.AbstractC1524090pee, X.InterfaceC1525220pgT
    public final Object getValue(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (Intrinsics.areEqual(key, "container_create_type")) {
            return this.LIZJ.getStrValue();
        }
        if (Intrinsics.areEqual(key, "anniex_bid")) {
            return this.LIZLLL;
        }
        return null;
    }

    public C1524010peW(Uri uri, ArgusContainerCreateType createType, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(createType, "createType");
        this.LIZIZ = uri;
        this.LIZJ = createType;
        this.LIZLLL = str;
        this.LJ = bundle;
    }
}
