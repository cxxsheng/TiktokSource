package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yXw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public class C1865890yXw extends AbstractC1865860yXt {
    public final String a;
    public final int[] b;

    @Override // com.bytedance.nita.api.INitaView
    public final int[] layoutResIds() {
        return this.b;
    }

    @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
    public final String viewTag() {
        return this.a;
    }

    public C1865890yXw(String viewTag, int[] layoutResIds) {
        Intrinsics.checkNotNullParameter(viewTag, "viewTag");
        Intrinsics.checkNotNullParameter(layoutResIds, "layoutResIds");
        this.a = viewTag;
        this.b = layoutResIds;
    }
}
