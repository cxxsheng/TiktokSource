package X;

import com.bytedance.android.ec.adapter.api.message.wrapper.LiveShoppingMessageWrapper;
import java.util.List;

/* renamed from: X.1Gio, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2344231Gio implements InterfaceC2344291Giu<LiveShoppingMessageWrapper> {
    public final List<InterfaceC2344221Gin> LIZ;
    public final LiveShoppingMessageWrapper LIZIZ;
    public final int LIZJ;

    @Override // X.InterfaceC2344291Giu
    public final LiveShoppingMessageWrapper getMessage() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC2344291Giu
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public final boolean LIZ(LiveShoppingMessageWrapper liveShoppingMessageWrapper) {
        if (this.LIZJ >= this.LIZ.size()) {
            return false;
        }
        List<InterfaceC2344221Gin> list = this.LIZ;
        int i = this.LIZJ;
        return list.get(i).LIZ(new C2344231Gio(list, i + 1, liveShoppingMessageWrapper));
    }

    public C2344231Gio(List<InterfaceC2344221Gin> list, int i, LiveShoppingMessageWrapper liveShoppingMessageWrapper) {
        this.LIZ = list;
        this.LIZJ = i;
        this.LIZIZ = liveShoppingMessageWrapper;
    }
}
