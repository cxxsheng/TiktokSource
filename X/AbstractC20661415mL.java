package X;

import android.content.Context;
import android.os.Bundle;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.AnchorV3GoodSharePackage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.15mL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public abstract class AbstractC20661415mL {
    public void LIZ(Bundle bundle, C20660015m7 c20660015m7) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
    }

    public void LIZJ(boolean z, Bundle bundle, AnchorV3GoodSharePackage sharePackage, C20660015m7 c20660015m7, Context context) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public boolean LJ(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        return false;
    }

    public C20661215mJ LIZIZ(AnchorV3GoodSharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return new C20661215mJ(new C20660715mE());
    }

    public C20658615lt LIZLLL(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        return new C20658615lt(0, 0, (String) null, (String) null, (String) null, (String) null, (String) null, (JSONObject) null, (String) null, 1023);
    }
}
