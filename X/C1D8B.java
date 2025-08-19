package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1D8B, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D8B {
    public static final C1D83 LIZ = new C1D82() { // from class: X.1D83
        @Override // X.C1D82
        public final void dc() {
        }

        @Override // X.C1D82
        public final void onBackPressed() {
        }

        @Override // X.C1D82
        public final void LIZ(InterfaceC537170KvI iReturn, String name, JSONObject params) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(iReturn, "iReturn");
            iReturn.onFailed(-1, "Not Implement");
        }
    };
}
