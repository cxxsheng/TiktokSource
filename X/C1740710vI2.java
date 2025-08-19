package X;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import com.im.platform.PlatformAbility;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0vI2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1740710vI2 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final int LIZ() {
        return PlatformAbility.LIZIZ.getApplication().getAppId();
    }

    @JvmStatic
    public static final Application LIZIZ() {
        return PlatformAbility.LIZIZ.getApplication().getApplication();
    }

    @JvmStatic
    public static final Context LIZJ() {
        return PlatformAbility.LIZIZ.getApplication().getApplicationContext();
    }

    @JvmStatic
    public static final long LIZLLL() {
        return PlatformAbility.LIZIZ.getApplication().LJIIJJI();
    }

    @JvmStatic
    public static final Activity LJ() {
        return PlatformAbility.LIZIZ.getApplication().getCurrentActivity();
    }

    @JvmStatic
    public static final Resources LJFF() {
        return PlatformAbility.LIZIZ.getApplication().getResources();
    }

    @JvmStatic
    public static final long LJI() {
        return PlatformAbility.LIZIZ.getApplication().getUpdateVersionCode();
    }

    @JvmStatic
    public static final long LJII() {
        return PlatformAbility.LIZIZ.getApplication().getVersionCode();
    }

    @JvmStatic
    public static final String LJIIIIZZ() {
        return PlatformAbility.LIZIZ.getApplication().getVersionName();
    }

    @JvmStatic
    public static final boolean LJIIIZ() {
        PlatformAbility.LIZIZ.getApplication().isDebug();
        return false;
    }
}
