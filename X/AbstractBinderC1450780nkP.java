package X;

import android.app.Service;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.os.Binder;
import android.view.SurfaceView;
import com.bytedance.android.livesdkapi.broadcastgame.Interceptor;

/* renamed from: X.0nkP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public abstract class AbstractBinderC1450780nkP extends Binder {
    public abstract void bindService(Service service);

    public abstract void closeLive();

    public abstract C1451290nlE getNotificationConfig();

    public abstract Intent getNotificationIntent();

    public abstract boolean isLiveFinished();

    public abstract void onConfigurationChanged(Configuration configuration);

    public abstract void onCreate();

    public abstract void onDestroy();

    public void setData(Intent intent, boolean z) {
    }

    public void setData(Intent intent, boolean z, Runnable runnable) {
    }

    public void setInterceptor(Interceptor interceptor) {
    }

    public abstract void setLiveStatusListener(InterfaceC1450320njf interfaceC1450320njf);

    public void setSurfaceView(SurfaceView surfaceView, Bitmap bitmap) {
    }

    public abstract void startAudio();

    public abstract void startBgActivity();

    public abstract boolean startStream(boolean z);

    public abstract void stopAudio();

    public abstract void stopService(String str);

    public abstract void stopStream(int i);

    public abstract void unBindService(Service service);
}
