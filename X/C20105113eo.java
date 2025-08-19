package X;

import android.view.View;
import com.ss.android.ugc.aweme.simkit.impl.player.SurfaceViewHolder;
import com.ss.android.ugc.aweme.simkit.impl.player.TextureViewHolder;
import java.util.WeakHashMap;

/* renamed from: X.13eo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20105113eo {
    public final WeakHashMap<C0ODB, String> LIZ = new WeakHashMap<>();

    public final InterfaceC20105613et LIZIZ(View view) {
        for (C0ODB c0odb : this.LIZ.keySet()) {
            if (c0odb == view) {
                return c0odb.getRelatedSurfaceHolder();
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final InterfaceC20105613et LIZ(Boolean bool) {
        InterfaceC20105613et textureViewHolder;
        C0XK2 c0xk2;
        if (!(!C01VX.LIZ().getConfig().getPlayerGlobalConfig().isUseSurfaceView()) && !bool.booleanValue()) {
            C0XK3 c0xk3 = new C0XK3(C20059413Tx.LIZ);
            c0xk3.setTag("VIDEO_VIEW_TAG");
            textureViewHolder = new SurfaceViewHolder(c0xk3);
            c0xk2 = c0xk3;
        } else {
            C0XK2 c0xk22 = new C0XK2(C20059413Tx.LIZ);
            c0xk22.setTag("VIDEO_VIEW_TAG");
            textureViewHolder = new TextureViewHolder(c0xk22);
            c0xk2 = c0xk22;
        }
        this.LIZ.put(c0xk2, "SurfaceHolderFactory");
        return textureViewHolder;
    }
}
