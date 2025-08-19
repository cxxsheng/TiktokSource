package X;

import android.content.Context;

/* renamed from: X.0HZS, reason: invalid class name */
/* loaded from: classes3.dex */
public interface C0HZS {
    boolean checkThirdPushConfig(String str, Context context);

    boolean isPushAvailable(Context context, int i);

    void registerPush(Context context, int i);

    void setAlias(Context context, String str, int i);

    void trackPush(Context context, int i, Object obj);

    void unregisterPush(Context context, int i);
}
