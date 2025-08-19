package X;

import android.content.Context;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DUr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2260941DUr {
    public final Context LIZ;
    public String LIZIZ;
    public String LIZJ;

    public C2260941DUr(Context application) {
        Intrinsics.checkNotNullParameter(application, "application");
        this.LIZ = application;
        this.LIZIZ = "";
        String string = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(application).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.LIZJ = string;
    }
}
