package X;

import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory;
import java.util.HashSet;

/* renamed from: X.0tdZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1677180tdZ {
    public final HashSet<IBulletHolderProviderFactory> LIZ = new HashSet<>();

    public final void LIZ(IBulletHolderProviderFactory iBulletHolderProviderFactory) {
        synchronized (this.LIZ) {
            this.LIZ.add(iBulletHolderProviderFactory);
        }
    }
}
