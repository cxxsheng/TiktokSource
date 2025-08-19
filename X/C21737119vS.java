package X;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import com.GlobalProxyLancet;
import com.google.vr.dynamite.client.ILoadedInstanceCreator;
import com.google.vr.dynamite.client.d;
import java.lang.reflect.InvocationTargetException;

/* renamed from: X.19vS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21737119vS {
    public Context LIZ;
    public ILoadedInstanceCreator LIZIZ;
    public final C21737219vT LIZJ;

    public C21737119vS(C21737219vT c21737219vT) {
        this.LIZJ = c21737219vT;
    }

    public final synchronized Context LIZIZ(Context context) {
        if (this.LIZ == null) {
            try {
                this.LIZ = context.createPackageContext(this.LIZJ.LIZ, 3);
            } catch (PackageManager.NameNotFoundException unused) {
                throw new d();
            }
        }
        return this.LIZ;
    }

    public final synchronized ILoadedInstanceCreator LIZ(Context context) {
        ILoadedInstanceCreator c21737319vU;
        if (this.LIZIZ == null) {
            IBinder iBinderLIZJ = LIZJ(LIZIZ(context).getClassLoader());
            if (iBinderLIZJ == null) {
                c21737319vU = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinderLIZJ.queryLocalInterface("com.google.vr.dynamite.client.ILoadedInstanceCreator");
                if (iInterfaceQueryLocalInterface instanceof ILoadedInstanceCreator) {
                    c21737319vU = (ILoadedInstanceCreator) iInterfaceQueryLocalInterface;
                } else {
                    c21737319vU = new C21737319vU(iBinderLIZJ);
                }
            }
            this.LIZIZ = c21737319vU;
        }
        return this.LIZIZ;
    }

    public static IBinder LIZJ(ClassLoader classLoader) {
        try {
            return (IBinder) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(classLoader, "com.google.vr.dynamite.LoadedInstanceCreator").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (ClassNotFoundException e) {
            throw new IllegalStateException("Unable to find dynamic class ".concat("com.google.vr.dynamite.LoadedInstanceCreator"), e);
        } catch (IllegalAccessException e2) {
            throw new IllegalStateException("Unable to call the default constructor of ".concat("com.google.vr.dynamite.LoadedInstanceCreator"), e2);
        } catch (InstantiationException e3) {
            throw new IllegalStateException("Unable to instantiate the remote class ".concat("com.google.vr.dynamite.LoadedInstanceCreator"), e3);
        } catch (NoSuchMethodException e4) {
            throw new IllegalStateException("No constructor for dynamic class ".concat("com.google.vr.dynamite.LoadedInstanceCreator"), e4);
        } catch (InvocationTargetException e5) {
            throw new IllegalStateException("Unable to invoke constructor of dynamic class ".concat("com.google.vr.dynamite.LoadedInstanceCreator"), e5);
        }
    }
}
