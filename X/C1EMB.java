package X;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.bytedance.android.livesdk.feed.viewmodel.HSFeedTabViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.1EMB, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EMB implements ViewModelProvider.Factory {
    public final InterfaceC2284741EOf a;
    public final InterfaceC805830VcY<C2284211EMe> b;
    public final InterfaceC2284591ENq c;

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
        return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
        return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final <T extends ViewModel> T create(Class<T> cls) {
        if (cls.isAssignableFrom(C1EMD.class)) {
            final InterfaceC2284741EOf interfaceC2284741EOf = this.a;
            final InterfaceC805830VcY<C2284211EMe> interfaceC805830VcY = this.b;
            final InterfaceC2284591ENq interfaceC2284591ENq = this.c;
            return new C2284731EOe(interfaceC2284741EOf, interfaceC805830VcY, interfaceC2284591ENq) { // from class: X.1EMD
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(interfaceC2284741EOf, interfaceC805830VcY, interfaceC2284591ENq);
                    Intrinsics.checkNotNullParameter(interfaceC2284741EOf, "feedRepository");
                    Intrinsics.checkNotNullParameter(interfaceC805830VcY, "feedDataParams");
                    Intrinsics.checkNotNullParameter(interfaceC2284591ENq, "userCenter");
                }
            };
        }
        if (cls.isAssignableFrom(C1EMC.class)) {
            final InterfaceC2284741EOf interfaceC2284741EOf2 = this.a;
            final InterfaceC805830VcY<C2284211EMe> interfaceC805830VcY2 = this.b;
            final InterfaceC2284591ENq interfaceC2284591ENq2 = this.c;
            return new C2284731EOe(interfaceC2284741EOf2, interfaceC805830VcY2, interfaceC2284591ENq2) { // from class: X.1EMC
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(interfaceC2284741EOf2, interfaceC805830VcY2, interfaceC2284591ENq2);
                    Intrinsics.checkNotNullParameter(interfaceC2284741EOf2, "feedRepository");
                    Intrinsics.checkNotNullParameter(interfaceC805830VcY2, "feedDataParams");
                    Intrinsics.checkNotNullParameter(interfaceC2284591ENq2, "userCenter");
                }
            };
        }
        if (cls.isAssignableFrom(C2284731EOe.class)) {
            return new C2284731EOe(this.a, this.b, this.c);
        }
        if (cls.isAssignableFrom(HSFeedTabViewModel.class)) {
            return new HSFeedTabViewModel(this.a, this.b, this.c);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unknown model ");
        sb.append(cls.getName());
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public C1EMB(C2284821EOn c2284821EOn, C805840VcZ c805840VcZ, InterfaceC2284591ENq interfaceC2284591ENq) {
        this.a = c2284821EOn;
        this.b = c805840VcZ;
        this.c = interfaceC2284591ENq;
    }
}
