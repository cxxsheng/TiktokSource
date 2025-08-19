package X;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import io.reactivex.Observable;

/* renamed from: X.0vI1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public interface InterfaceC1740700vI1 {
    boolean LIZ(Context context);

    Observable<Boolean> LIZIZ(boolean z);

    boolean LIZJ(Context context);

    void LIZLLL();

    Observable<Application> LJ();

    Activity LJFF();

    void LJI();

    Observable<Activity> LJII();

    boolean LJIIIIZZ();

    String LJIIIZ();

    boolean LJIIJ();

    long LJIIJJI();

    boolean LJIIL();

    boolean LJIILIIL(Context context);

    void LJIILJJIL(boolean z);

    long LJIILL();

    int getAppId();

    String getAppName();

    int getAppVersionCode();

    Application getApplication();

    Context getApplicationContext();

    String getBusinessVersionName();

    String getChannel();

    Activity getCurrentActivity();

    Resources getResources();

    Activity getTopActivity();

    long getUpdateVersionCode();

    long getVersionCode();

    String getVersionName();

    boolean isAppBackground();

    boolean isAppHot();

    void isDebug();

    boolean isNightMode();

    boolean isPerformancePoor();

    void restartApp(Context context);

    void supportAssetManager(AssetManager assetManager);
}
