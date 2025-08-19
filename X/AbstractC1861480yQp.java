package X;

import com.ss.android.ugc.aweme.im.service.rips.SessionInteract;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yQp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1861480yQp extends SessionInteract implements InterfaceC1862270yS6 {
    public long h;
    public int i;
    public AnonymousClass1591 j;
    public String k;

    public void LJIJ() {
    }

    public void LJIJJ(boolean z) {
    }

    public final long LJFF() {
        return this.h;
    }

    public final int LJIJI() {
        InterfaceC1861800yRL interfaceC1861800yRL;
        Integer tabName;
        WeakReference<InterfaceC1861800yRL> weakReference = this.e;
        if (weakReference != null && (interfaceC1861800yRL = weakReference.get()) != null && (tabName = interfaceC1861800yRL.getTabName()) != null) {
            return tabName.intValue();
        }
        return 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1861480yQp(String id, int i, long j, int i2) {
        super(id, i, 0L);
        Intrinsics.checkNotNullParameter(id, "id");
        this.h = j;
        this.i = i2;
    }

    public /* synthetic */ AbstractC1861480yQp(String str, int i, long j, int i2, int i3) {
        this(str, i, (i3 & 4) != 0 ? 0L : j, (i3 & 8) != 0 ? 0 : i2);
    }
}
