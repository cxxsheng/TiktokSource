package X;

import android.app.Service;
import android.os.Binder;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0HlL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractBinderC454560HlL extends Binder {
    public abstract void bindService(Service service);

    public abstract void onCreate();

    public abstract void onDestroy();

    public abstract void startRecord(Function0<Unit> function0);

    public abstract void stopRecord();

    public abstract void unBindService(Service service);
}
