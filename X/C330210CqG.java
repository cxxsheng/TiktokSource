package X;

import android.text.TextUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CqG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C330210CqG implements InterfaceC330220CqH {
    @Override // X.InterfaceC330220CqH
    public final String LIZ(String param) {
        Intrinsics.checkNotNullParameter(param, "param");
        if (TextUtils.isEmpty(param) || Intrinsics.areEqual("null", param)) {
            return "";
        }
        return param;
    }
}
