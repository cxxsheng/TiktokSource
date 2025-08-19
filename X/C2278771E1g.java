package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;

/* renamed from: X.1E1g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2278771E1g implements C1E22 {
    public final /* synthetic */ C2278791E1i LIZ;

    @Override // X.C1E22
    public final boolean isVisible() {
        C1E22 cover;
        InterfaceC2278951E1y interfaceC2278951E1y = this.LIZ.LIZIZ;
        if (interfaceC2278951E1y != null && (cover = interfaceC2278951E1y.getCover()) != null) {
            return cover.isVisible();
        }
        return false;
    }

    public C2278771E1g(C2278791E1i c2278791E1i) {
        this.LIZ = c2278791E1i;
    }

    @Override // X.C1E22
    public final void LIZ(Map<String, ? extends Object> map) {
        C1E22 cover;
        C1322350kPG.LIZIZ("VIEW_ACT", "cover.setupContent ");
        C2278791E1i c2278791E1i = this.LIZ;
        c2278791E1i.LIZ.LJIIJ = map;
        InterfaceC2278951E1y interfaceC2278951E1y = c2278791E1i.LIZIZ;
        if (interfaceC2278951E1y != null && (cover = interfaceC2278951E1y.getCover()) != null) {
            cover.LIZ(map);
        }
    }

    @Override // X.C1E22
    public final void setVisible(boolean z, boolean z2) {
        C1E22 cover;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cover.setVisible ");
        sb.append(z);
        sb.append(' ');
        sb.append(z2);
        sb.append(' ');
        C1322350kPG.LIZIZ("VIEW_ACT", StringBuilderCache.release(sb));
        C2278791E1i c2278791E1i = this.LIZ;
        c2278791E1i.LIZ.LJIIIZ = z;
        InterfaceC2278951E1y interfaceC2278951E1y = c2278791E1i.LIZIZ;
        if (interfaceC2278951E1y != null && (cover = interfaceC2278951E1y.getCover()) != null) {
            cover.setVisible(z, z2);
        }
    }
}
