package X;

import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.api.AddictionMaskStructList;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kI8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1317930kI8 implements InterfaceC1317960kIB<C1318000kIF> {
    public static final /* synthetic */ int LIZIZ = 0;
    public final C1317990kIE LIZ = new InterfaceC1317970kIC<C1318000kIF>() { // from class: X.0kIE
        @Override // X.InterfaceC1317970kIC
        public final String LIZ(C1318000kIF c1318000kIF) {
            C1318000kIF config = c1318000kIF;
            Intrinsics.checkNotNullParameter(config, "config");
            return config.LIZ();
        }

        @Override // X.InterfaceC1317970kIC
        public final String LIZIZ(C1318000kIF c1318000kIF) {
            C1318000kIF config = c1318000kIF;
            Intrinsics.checkNotNullParameter(config, "config");
            return config.LIZIZ();
        }

        @Override // X.InterfaceC1317970kIC
        public final Integer LIZJ(C1318000kIF c1318000kIF) {
            C1318000kIF config = c1318000kIF;
            Intrinsics.checkNotNullParameter(config, "config");
            return config.LJ();
        }

        @Override // X.InterfaceC1317970kIC
        public final String LIZLLL(C1318000kIF c1318000kIF) {
            C1318000kIF config = c1318000kIF;
            Intrinsics.checkNotNullParameter(config, "config");
            return config.LIZJ();
        }

        @Override // X.InterfaceC1317970kIC
        public final Integer LJ(C1318000kIF c1318000kIF) {
            C1318000kIF config = c1318000kIF;
            Intrinsics.checkNotNullParameter(config, "config");
            return config.LIZLLL();
        }
    };

    @Override // X.InterfaceC1317960kIB
    public final List<C1318000kIF> LIZ() {
        C1317950kIA c1317950kIALIZIZ;
        AddictionMaskStructList addictionMaskStructListLJ;
        C1317980kID c1317980kIDLIZIZ = C1317910kI6.LIZIZ();
        if (c1317980kIDLIZIZ != null && (c1317950kIALIZIZ = c1317980kIDLIZIZ.LIZIZ()) != null && (addictionMaskStructListLJ = c1317950kIALIZIZ.LJ()) != null) {
            return addictionMaskStructListLJ;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.InterfaceC1317960kIB
    public final List<C1318000kIF> LIZIZ() {
        C1317950kIA c1317950kIALIZIZ;
        AddictionMaskStructList addictionMaskStructListLIZIZ;
        C1317980kID c1317980kIDLIZIZ = C1317910kI6.LIZIZ();
        if (c1317980kIDLIZIZ != null && (c1317950kIALIZIZ = c1317980kIDLIZIZ.LIZIZ()) != null && (addictionMaskStructListLIZIZ = c1317950kIALIZIZ.LIZIZ()) != null) {
            return addictionMaskStructListLIZIZ;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.InterfaceC1317960kIB
    public final List<C1318000kIF> LIZJ() {
        C1317950kIA c1317950kIALIZIZ;
        AddictionMaskStructList addictionMaskStructListLIZ;
        C1317980kID c1317980kIDLIZIZ = C1317910kI6.LIZIZ();
        if (c1317980kIDLIZIZ != null && (c1317950kIALIZIZ = c1317980kIDLIZIZ.LIZIZ()) != null && (addictionMaskStructListLIZ = c1317950kIALIZIZ.LIZ()) != null) {
            return addictionMaskStructListLIZ;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.InterfaceC1317960kIB
    public final List<C1318000kIF> LIZLLL() {
        C1317950kIA c1317950kIALIZIZ;
        AddictionMaskStructList addictionMaskStructListLIZLLL;
        C1317980kID c1317980kIDLIZIZ = C1317910kI6.LIZIZ();
        if (c1317980kIDLIZIZ != null && (c1317950kIALIZIZ = c1317980kIDLIZIZ.LIZIZ()) != null && (addictionMaskStructListLIZLLL = c1317950kIALIZIZ.LIZLLL()) != null) {
            return addictionMaskStructListLIZLLL;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.InterfaceC1317960kIB
    public final List<C1318000kIF> LJ() {
        C1317950kIA c1317950kIALIZIZ;
        AddictionMaskStructList addictionMaskStructListLIZJ;
        C1317980kID c1317980kIDLIZIZ = C1317910kI6.LIZIZ();
        if (c1317980kIDLIZIZ != null && (c1317950kIALIZIZ = c1317980kIDLIZIZ.LIZIZ()) != null && (addictionMaskStructListLIZJ = c1317950kIALIZIZ.LIZJ()) != null) {
            return addictionMaskStructListLIZJ;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.InterfaceC1317960kIB
    public final Aweme LJFF(C1318000kIF c1318000kIF) {
        C1318000kIF config = c1318000kIF;
        Intrinsics.checkNotNullParameter(config, "config");
        return getAwemeById(config.LIZ());
    }

    @Override // X.InterfaceC1317960kIB
    public final Aweme getAwemeById(String str) {
        Map<String, Aweme> mapLIZ;
        C1317980kID c1317980kIDLIZIZ = C1317910kI6.LIZIZ();
        if (c1317980kIDLIZIZ != null && (mapLIZ = c1317980kIDLIZIZ.LIZ()) != null) {
            return mapLIZ.get(str);
        }
        return null;
    }
}
