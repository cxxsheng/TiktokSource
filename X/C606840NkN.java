package X;

import com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NkN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C606840NkN extends C0NPE {

    /* renamed from: m, reason: collision with root package name */
    public static final C606850NkO f1880m = new C606850NkO();
    public final C606710NkA j;
    public WindowLayoutType k;
    public final List<C284780AzB> l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C606840NkN(C606710NkA sortBarVO, WindowLayoutType layout, List<C284780AzB> list) {
        super(2503);
        Intrinsics.checkNotNullParameter(sortBarVO, "sortBarVO");
        Intrinsics.checkNotNullParameter(layout, "layout");
        this.j = sortBarVO;
        this.k = layout;
        this.l = list;
    }
}
