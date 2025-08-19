package X;

import android.text.TextUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CqF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C330200CqF {
    public static final /* synthetic */ C330200CqF LIZ = new C330200CqF();
    public static final C330210CqG LIZIZ = new C330210CqG();
    public static final C330060Cq1 LIZJ = new InterfaceC330220CqH() { // from class: X.0Cq1
        @Override // X.InterfaceC330220CqH
        public final String LIZ(String param) {
            Intrinsics.checkNotNullParameter(param, "param");
            if (TextUtils.isEmpty(param) || Intrinsics.areEqual("null", param) || Intrinsics.areEqual("0", param)) {
                return "";
            }
            return param;
        }
    };
}
