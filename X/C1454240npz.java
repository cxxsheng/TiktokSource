package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.NotImplementedError;

/* renamed from: X.0npz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1454240npz extends AbstractC1617620s5V {
    public static final C1454240npz a = new C1454240npz();

    @Override // X.InterfaceC1447650nfM
    public final View getView() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("An operation is not implemented: ");
        sb.append("Not implement");
        throw new NotImplementedError(StringBuilderCache.release(sb));
    }
}
