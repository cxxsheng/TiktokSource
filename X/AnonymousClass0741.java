package X;

import android.content.Context;
import android.content.ContextWrapper;
import com.lynx.tasm.behavior.LynxContext;

/* renamed from: X.0741, reason: invalid class name */
/* loaded from: classes34.dex */
public final class AnonymousClass0741 implements C07VH, AnonymousClass0747 {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.AnonymousClass0747
    public final Context LIZ(Context context) {
        ContextWrapper contextWrapper;
        if (!(context instanceof LynxContext) || (contextWrapper = (ContextWrapper) context) == null) {
            return null;
        }
        return contextWrapper.getBaseContext();
    }
}
