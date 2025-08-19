package X;

import android.content.Context;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;

/* renamed from: X.120O, reason: invalid class name */
/* loaded from: classes35.dex */
public interface C120O {
    public static final C120N LIZ = new C120O() { // from class: X.120N
        @Override // X.C120O
        public final void LIZ(Context context) {
        }

        @Override // X.C120O
        public final boolean LIZIZ(BDNetworkTagContextProviderAdapter bDNetworkTagContextProviderAdapter) {
            return true;
        }

        @Override // X.C120O
        public final boolean LIZJ() {
            return false;
        }

        @Override // X.C120O
        public final void LIZLLL(Context context, String str) {
        }

        @Override // X.C120O
        public final boolean isUpdating() {
            return false;
        }
    };

    void LIZ(Context context);

    boolean LIZIZ(BDNetworkTagContextProviderAdapter bDNetworkTagContextProviderAdapter);

    boolean LIZJ();

    void LIZLLL(Context context, String str);

    boolean isUpdating();
}
