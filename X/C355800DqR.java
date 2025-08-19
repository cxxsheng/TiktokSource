package X;

import com.bytedance.android.shopping.base.event.EventActionImpl;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DqR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C355800DqR extends EventActionImpl {
    public final InterfaceC355980Dqj c;
    public final Set<String> d;

    public C355800DqR(InterfaceC355980Dqj platformContainerDelegate, String pageBtm) {
        Intrinsics.checkNotNullParameter(platformContainerDelegate, "platformContainerDelegate");
        Intrinsics.checkNotNullParameter(pageBtm, "pageBtm");
        this.c = platformContainerDelegate;
        this.d = new LinkedHashSet();
    }
}
