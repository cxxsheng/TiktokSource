package X;

import X.AbstractC1602990rhu;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.IAssetsManager;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r7E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1580250r7E<T extends AbstractC1602990rhu> {
    public final boolean LIZ;
    public final IAssetsManager LIZIZ;
    public final LinkedList<C1580260r7F<T>> LIZJ;
    public final C1580280r7H LIZLLL;

    public C1580250r7E(boolean z, IAssetsManager assetManager) {
        Intrinsics.checkNotNullParameter(assetManager, "assetManager");
        this.LIZ = z;
        this.LIZIZ = assetManager;
        this.LIZJ = new LinkedList<>();
        this.LIZLLL = new C1580280r7H(this);
    }
}
