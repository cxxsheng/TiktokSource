package X;

import android.text.TextUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DUj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C344140DUj {
    public static final /* synthetic */ C344140DUj LIZ = new C344140DUj();
    public static final C0DPF LIZIZ = new InterfaceC344160DUl() { // from class: X.0DPF
        @Override // X.InterfaceC344160DUl
        public final String LIZ(String param) {
            Intrinsics.checkNotNullParameter(param, "param");
            if (TextUtils.isEmpty(param) || Intrinsics.areEqual("null", param)) {
                return "";
            }
            return param;
        }
    };
    public static final C344150DUk LIZJ = new InterfaceC344160DUl() { // from class: X.0DUk
        @Override // X.InterfaceC344160DUl
        public final String LIZ(String param) {
            Intrinsics.checkNotNullParameter(param, "param");
            if (TextUtils.isEmpty(param) || Intrinsics.areEqual("null", param) || Intrinsics.areEqual("0", param)) {
                return "";
            }
            return param;
        }
    };
}
