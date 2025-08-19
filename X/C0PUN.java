package X;

import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;

/* renamed from: X.0PUN, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PUN implements BaseStatefulMethod.Provider {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ C654240Ped b;

    public C0PUN(boolean z, C654240Ped c654240Ped) {
        this.a = z;
        this.b = c654240Ped;
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
    public final BaseStatefulMethod provideMethod() {
        return new C0Q34(this.a, this.b, 4);
    }
}
