package com.bytedance.android.ec.core.bullet.widgets;

import X.C16N0;
import android.net.Uri;
import androidx.fragment.app.FragmentManager;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.JvmStatic;

/* loaded from: classes38.dex */
public final class ECBulletCenterDialog extends ECBulletBaseDialog {
    public static final C16N0 Companion = new C16N0();

    @JvmStatic
    public static final ECBulletBaseDialog show(FragmentManager fragmentManager, String str, int i, int i2, String str2, boolean z, boolean z2, String str3, Uri uri, String str4, boolean z3) {
        Companion.getClass();
        return C16N0.LIZ(fragmentManager, str, i, i2, str2, z, z2, str3, uri, str4, z3);
    }

    @Override // com.bytedance.android.ec.core.bullet.widgets.ECBulletBaseDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d0c64;
    }

    @Override // com.bytedance.android.ec.core.bullet.widgets.ECBulletBaseDialog
    public int gravityType() {
        return 17;
    }
}
