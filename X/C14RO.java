package X;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Resources;

/* renamed from: X.14RO, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14RO extends ContextWrapper {
    public static final Object LIZ = new Object();

    public C14RO() {
        throw null;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        return null;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final AssetManager getAssets() {
        throw null;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources.Theme getTheme() {
        return super.getTheme();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void setTheme(int i) {
        super.setTheme(i);
    }

    public static void LIZ(Context context) {
        if (!(context instanceof C14RO) && !(context.getResources() instanceof C14RP)) {
            context.getResources();
        }
    }
}
