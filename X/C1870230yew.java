package X;

import android.app.Application;
import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;

/* renamed from: X.0yew, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1870230yew implements InterfaceC1870110yek {
    public static final C1870230yew LIZ = new C1870230yew();

    public final Application LIZ() {
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        if (applicationContext instanceof Application) {
            return (Application) applicationContext;
        }
        return null;
    }
}
