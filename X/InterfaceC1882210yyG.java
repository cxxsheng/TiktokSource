package X;

import android.os.Bundle;
import java.io.IOException;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0yyG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public interface InterfaceC1882210yyG<T, R> extends InterfaceC1882230yyI {
    C1233480i5v getPreloadStrategy();

    boolean handleException(IOException iOException);

    R preload(Bundle bundle, Function1<? super Class<T>, ? extends T> function1);
}
