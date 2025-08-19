package X;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;

/* renamed from: X.0pSH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1516420pSH implements InterfaceC1516480pSN {
    public static final C1516420pSH LIZ = new C1516420pSH();

    public final Activity LIZIZ() {
        return HostServiceUtilsKt.LJJII().getCurrentActivity();
    }

    public final Application LIZ() {
        Context applicationContext = HostServiceUtilsKt.LJJII().getApplicationContext();
        if (applicationContext instanceof Application) {
            return (Application) applicationContext;
        }
        return null;
    }
}
