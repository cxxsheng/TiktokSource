package X;

import com.google.common.base.Supplier;
import com.ss.android.ugc.aweme.services.IExternalService;

/* renamed from: X.0TtJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public class C765260TtJ implements Supplier<IExternalService> {
    public IExternalService a;

    public C765260TtJ() {
        throw null;
    }

    @Override // com.google.common.base.Supplier
    public final IExternalService get() {
        if (this.a == null) {
            this.a = IExternalService.Companion.getOrDefault();
        }
        return this.a;
    }
}
