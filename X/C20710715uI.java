package X;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import com.ss.android.ugc.aweme.im.zoom.Reflect;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15uI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20710715uI extends ContextThemeWrapper {
    public final Context LIZ;
    public final Resources LIZIZ;
    public final Resources.Theme LIZJ;
    public final boolean LIZLLL;

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        return this.LIZIZ;
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Resources.Theme getTheme() {
        return this.LIZJ;
    }

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final String getSystemServiceName(Class<?> serviceClass) {
        Intrinsics.checkNotNullParameter(serviceClass, "serviceClass");
        return this.LIZ.getSystemServiceName(serviceClass);
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (Intrinsics.areEqual(name, "layout_inflater")) {
            return LayoutInflater.from(this.LIZ).cloneInContext(this);
        }
        return this.LIZ.getSystemService(name);
    }

    public C20710715uI(Context delegate) throws IllegalAccessException, IllegalArgumentException {
        Resources resources;
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.LIZ = delegate;
        attachBaseContext(delegate);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        displayMetrics.setTo(delegate.getResources().getDisplayMetrics());
        Configuration configuration = new Configuration();
        configuration.setTo(delegate.getResources().getConfiguration());
        if (OldPluginService.createIPluginServicebyMonsterPlugin(false).isMiraResources(delegate.getResources())) {
            resources = OldPluginService.createIPluginServicebyMonsterPlugin(false).wrapperWithMira(new Resources(delegate.getAssets(), displayMetrics, configuration));
            Intrinsics.checkNotNull(resources);
        } else {
            resources = new Resources(delegate.getAssets(), displayMetrics, configuration);
        }
        this.LIZIZ = resources;
        Resources.Theme themeNewTheme = resources.newTheme();
        themeNewTheme.setTo(delegate.getTheme());
        this.LIZJ = themeNewTheme;
        Object objLIZ = Reflect.LIZ().LIZ(delegate);
        if (objLIZ instanceof Integer) {
            Reflect.LIZ().LIZIZ(this, Integer.valueOf(((Number) objLIZ).intValue()));
        }
        this.LIZLLL = C619270OAo.LIZ(this);
    }
}
