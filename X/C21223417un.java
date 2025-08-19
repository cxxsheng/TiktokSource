package X;

import com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo;
import com.bytedance.android.livesdk.gift.model.PluginInfo;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17un, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21223417un implements InterfaceC21226917vM, C07VH {
    public final InterfaceC21225117v4 a;
    public final HashMap<String, List<DIYGiftCardInfo>> b;
    public final HashMap<String, List<PluginInfo>> c;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        this.b.clear();
        this.c.clear();
    }

    public C21223417un(InterfaceC21225117v4 giftDetailRepository) {
        Intrinsics.checkNotNullParameter(giftDetailRepository, "giftDetailRepository");
        this.a = giftDetailRepository;
        this.b = new HashMap<>();
        this.c = new HashMap<>();
    }
}
