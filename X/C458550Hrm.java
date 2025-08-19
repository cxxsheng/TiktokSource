package X;

import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Hrm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C458550Hrm extends ContextWrapper {
    public final Context LIZ;
    public Resources.Theme LIZIZ;

    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        Resources resources = getApplicationContext().getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        return resources;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources.Theme getTheme() throws PackageManager.NameNotFoundException {
        Resources.Theme theme = this.LIZIZ;
        if (theme != null) {
            Intrinsics.checkNotNull(theme);
            return theme;
        }
        PackageManager packageManager = this.LIZ.getPackageManager();
        Context context = this.LIZ;
        ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, context.getClass()), 0);
        Intrinsics.checkNotNullExpressionValue(activityInfo, "getActivityInfo(...)");
        activityInfo.getThemeResource();
        Resources.Theme themeNewTheme = getResources().newTheme();
        this.LIZIZ = themeNewTheme;
        Intrinsics.checkNotNull(themeNewTheme);
        themeNewTheme.applyStyle(activityInfo.getThemeResource(), true);
        Resources.Theme theme2 = this.LIZIZ;
        Intrinsics.checkNotNull(theme2);
        return theme2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C458550Hrm(Context base) {
        super(base);
        Intrinsics.checkNotNullParameter(base, "base");
        this.LIZ = base;
    }
}
