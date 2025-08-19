package X;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.ss.android.ugc.aweme.compliance.business.guestmode.homepage.BFMainBottomTabView;
import java.util.HashMap;

/* renamed from: X.0k9x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1312860k9x implements C14FI {
    public final /* synthetic */ BFMainBottomTabView LIZ;

    @Override // X.C14FI
    public final void onFailed() {
    }

    public C1312860k9x(BFMainBottomTabView bFMainBottomTabView) {
        this.LIZ = bFMainBottomTabView;
    }

    @Override // X.C14FI
    public final void LIZ(Drawable drawable, Drawable drawable2, HashMap<String, Bitmap> map, HashMap<String, Bitmap> map2) {
        BFMainBottomTabView bFMainBottomTabView = this.LIZ;
        bFMainBottomTabView.i = drawable;
        bFMainBottomTabView.j = drawable2;
        bFMainBottomTabView.k = map;
        bFMainBottomTabView.l = map2;
        bFMainBottomTabView.LIZ();
    }
}
