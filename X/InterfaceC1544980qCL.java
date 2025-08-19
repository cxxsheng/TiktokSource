package X;

import android.net.Uri;
import android.webkit.ValueCallback;
import androidx.appcompat.app.AppCompatActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0qCL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1544980qCL {
    void BU(ValueCallback<Uri> valueCallback);

    void Wl(String str, String str2);

    boolean gv(AppCompatActivity appCompatActivity, ValueCallback<Uri[]> valueCallback, String[] strArr);

    void setCallback(Function1<? super InterfaceC1544980qCL, Unit> function1);
}
