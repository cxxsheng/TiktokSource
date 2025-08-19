package X;

import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.ec.core.bullet.widgets.ECBulletCenterDialog;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16N0, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16N0 {
    @JvmStatic
    public static ECBulletCenterDialog LIZ(FragmentManager fragmentManager, String ani, int i, int i2, String bgColor, boolean z, boolean z2, String bid, Uri uri, String str, boolean z3) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(ani, "ani");
        Intrinsics.checkNotNullParameter(bgColor, "bgColor");
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(uri, "uri");
        ECBulletCenterDialog eCBulletCenterDialog = new ECBulletCenterDialog();
        eCBulletCenterDialog.setMBid(bid);
        eCBulletCenterDialog.setMUri(uri);
        eCBulletCenterDialog.setMInitData(str);
        eCBulletCenterDialog.setFullScreen(z3);
        Bundle bundle = new Bundle();
        bundle.putString("animation", ani);
        bundle.putString("bg_color", bgColor);
        bundle.putInt("height", i);
        bundle.putInt("width", i2);
        bundle.putBoolean("clickable", z);
        bundle.putBoolean("has_dim", z2);
        eCBulletCenterDialog.setArguments(bundle);
        eCBulletCenterDialog.show(fragmentManager, "ECBulletCenterDialog");
        return eCBulletCenterDialog;
    }
}
