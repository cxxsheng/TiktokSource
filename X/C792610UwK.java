package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UwK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C792610UwK implements InterfaceC792720UwV {
    /* JADX WARN: Type inference failed for: r0v0, types: [X.0V20] */
    @Override // X.InterfaceC792720UwV
    public final C0V20 LIZ() {
        return new InterfaceC815030VrO() { // from class: X.0V20
            @Override // X.InterfaceC815030VrO
            public final Drawable LIZ(Context context, Aweme aweme) {
                Intrinsics.checkNotNullParameter(context, "context");
                return C795400V1z.LIZ(context, aweme);
            }
        };
    }
}
