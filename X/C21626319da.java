package X;

import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19da, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21626319da extends C14FC {
    public final ViewGroup b;
    public final InterfaceC1965107g6 c;
    public final String d;
    public final String e;
    public View f;

    static {
        new Object() { // from class: X.19db
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21626319da(ViewGroup viewContainer, InterfaceC1965107g6 viewPager, String aid, String enterFrom) {
        super(viewContainer);
        Intrinsics.checkNotNullParameter(viewContainer, "viewContainer");
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.b = viewContainer;
        this.c = viewPager;
        this.d = aid;
        this.e = enterFrom;
    }
}
