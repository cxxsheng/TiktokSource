package X;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.ss.android.ugc.aweme.teen.homepage.bottomview.MainBottomTabView;
import java.util.HashMap;

/* renamed from: X.0k1X, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1307640k1X implements C14FI {
    public final /* synthetic */ MainBottomTabView LIZ;

    @Override // X.C14FI
    public final void onFailed() {
    }

    public C1307640k1X(MainBottomTabView mainBottomTabView) {
        this.LIZ = mainBottomTabView;
    }

    @Override // X.C14FI
    public final void LIZ(Drawable drawable, Drawable drawable2, HashMap<String, Bitmap> map, HashMap<String, Bitmap> map2) {
        MainBottomTabView mainBottomTabView = this.LIZ;
        mainBottomTabView.f = drawable;
        mainBottomTabView.g = drawable2;
        mainBottomTabView.i = map;
        mainBottomTabView.j = map2;
        mainBottomTabView.LIZIZ(true);
    }
}
