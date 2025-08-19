package X;

import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DCK, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DCK {
    public static final void LIZ(C1DCL commonPanelData) {
        Intrinsics.checkNotNullParameter(commonPanelData, "commonPanelData");
        int i = commonPanelData.LIZ;
        Throwable th = commonPanelData.LJFF;
        C1DCO<User> c1dco = commonPanelData.LIZIZ;
        C1DCO<User> c1dco2 = commonPanelData.LIZJ;
        if (i == 0) {
            if (c1dco != null) {
                c1dco.onError(th);
            }
        } else {
            if (c1dco2 == null) {
                return;
            }
            c1dco2.onError(th);
        }
    }

    public static final void LIZIZ(C1DCL commonPanelData) {
        Intrinsics.checkNotNullParameter(commonPanelData, "commonPanelData");
        int i = commonPanelData.LIZ;
        List<User> list = commonPanelData.LJ;
        boolean z = commonPanelData.LIZLLL;
        C1DCO<User> c1dco = commonPanelData.LIZIZ;
        C1DCO<User> c1dco2 = commonPanelData.LIZJ;
        List<User> mutableList = null;
        if (i == 0) {
            if (c1dco != null) {
                if (list != null) {
                    mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
                }
                c1dco.LIZ(mutableList, z);
                return;
            }
            return;
        }
        if (c1dco2 == null) {
            return;
        }
        if (list != null) {
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
        }
        c1dco2.LIZ(mutableList, z);
    }
}
