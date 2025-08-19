package X;

import android.app.Activity;
import android.content.Context;
import io.reactivex.Observable;
import java.util.List;

/* renamed from: X.0qZr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1559560qZr {
    void LIZ();

    List<Activity> getActivityStack();

    Observable<Boolean> getAppEnterBackgroundOb();

    int getAppId();

    String getAppName();

    Context getApplicationContext();

    String getBussinessVersionName();

    String getChannel();

    String getColdLaunchTime();

    Activity getCurrentActivity();

    String getDeviceId();

    String getInstallId();

    long getUpdateVersionCode();
}
