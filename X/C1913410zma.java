package X;

import android.content.Context;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import io.reactivex.Observable;

/* renamed from: X.0zma, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1913410zma {
    public static final C1913410zma LIZ = new C1913410zma();

    public final Observable<Boolean> LIZ() {
        return HostServiceUtilsKt.LJJII().getAppEnterBackgroundOb();
    }

    public final Context LIZIZ() {
        return HostServiceUtilsKt.LJJII().getApplicationContext();
    }
}
