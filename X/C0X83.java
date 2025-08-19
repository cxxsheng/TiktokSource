package X;

import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X83, reason: invalid class name */
/* loaded from: classes14.dex */
public abstract class C0X83 implements C0X84 {
    public final C0X84 LIZ;

    public abstract boolean LIZIZ(FragmentActivity fragmentActivity, C0X86 c0x86, Uri uri);

    public C0X83(C0X83 c0x83) {
        this.LIZ = c0x83;
    }

    @Override // X.C0X84
    public final boolean LIZ(FragmentActivity context, C0X86 model, Uri uri) {
        C0X84 c0x84;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (!LIZIZ(context, model, uri) && ((c0x84 = this.LIZ) == null || !c0x84.LIZ(context, model, uri))) {
            return false;
        }
        return true;
    }
}
