package X;

import android.app.Activity;
import android.os.Bundle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0JX4, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0JX4 {
    void fetchActivityInfo(String str);

    void fetchActivityInfo(String str, String str2, Function1<? super Bundle, Unit> function1, Function0<Unit> function0);

    void preload(String str);

    void startPublishEndActivity(Activity activity, Bundle bundle, String str, String str2);

    boolean startPublishEndActivityIfNeed(Activity activity, String str, String str2, String str3, String str4);
}
