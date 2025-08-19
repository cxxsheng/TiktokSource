package X;

import android.util.LruCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.presenter.CommonPrioritySearchBarModel;
import com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19QX, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19QX {
    public static final /* synthetic */ int LIZ = 0;

    public static InterfaceC21579719Qq LIZJ(InterfaceC20352514dc interfaceC20352514dc, SearchBarModel searchBarModel) {
        if (interfaceC20352514dc != null && searchBarModel != null) {
            return searchBarModel.LJIJJLI(interfaceC20352514dc);
        }
        return null;
    }

    public static C19QZ LIZIZ(SearchBarModel.SubClassType type, Aweme aweme) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        int i = C19QR.LIZ[type.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return C21578319Qc.LIZJ(aweme);
            }
            throw new NoWhenBranchMatchedException();
        }
        return C21578319Qc.LIZLLL(aweme);
    }

    public static boolean LJ(SearchBarModel.SubClassType type, Aweme aweme, String str) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        InterfaceC20352514dc interfaceC20352514dc = LIZIZ(type, aweme).LIZ;
        return LIZLLL(type, aweme, LIZJ(interfaceC20352514dc, LIZ(type, aweme, str, interfaceC20352514dc)));
    }

    public static boolean LIZLLL(SearchBarModel.SubClassType type, Aweme aweme, InterfaceC21579719Qq interfaceC21579719Qq) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (interfaceC21579719Qq == null) {
            return false;
        }
        int i = C19QR.LIZ[type.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return C21578319Qc.LIZJ(aweme).LIZIZ;
            }
            throw new NoWhenBranchMatchedException();
        }
        if (C21578319Qc.LIZIZ(aweme) == null) {
            return false;
        }
        return C21578319Qc.LIZLLL(aweme).LIZIZ;
    }

    public static SearchBarModel LIZ(SearchBarModel.SubClassType type, Aweme aweme, String str, InterfaceC20352514dc interfaceC20352514dc) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        int i = C19QR.LIZ[type.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return new C21578719Qg(interfaceC20352514dc);
            }
            throw new NoWhenBranchMatchedException();
        }
        Lazy<LruCache<String, CommonPrioritySearchBarModel>> lazy = CommonPrioritySearchBarModel.LJFF;
        return C21578619Qf.LIZ(aweme, interfaceC20352514dc, str);
    }
}
