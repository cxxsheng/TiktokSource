package X;

import com.ss.android.ugc.aweme.sticker.slideslip.refactor.SlideDataProcessSession;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RiM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public class C707510RiM implements InterfaceC707270Rhy<SlipEffect> {
    public final C2301191Eva LIZ;

    public boolean LIZIZ(SlipEffect slipEffect) {
        Intrinsics.checkNotNullParameter(slipEffect, "slipEffect");
        return false;
    }

    public boolean LIZJ(SlipEffect slipEffect) {
        Intrinsics.checkNotNullParameter(slipEffect, "slipEffect");
        return true;
    }

    @Override // X.InterfaceC707270Rhy
    public final int getPriority() {
        return C707490RiK.LIZ();
    }

    public C707510RiM(C2301191Eva slideConfig) {
        Intrinsics.checkNotNullParameter(slideConfig, "slideConfig");
        this.LIZ = slideConfig;
    }

    @Override // X.InterfaceC707270Rhy
    public C707430RiE LIZ(SlideDataProcessSession session, C707230Rhu chain) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(chain, "chain");
        Collection collection = session.LJII;
        int iIntValue = this.LIZ.LIZ.LIZ.invoke().intValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collection) {
            if (!(!LIZJ((SlipEffect) obj))) {
                arrayList.add(obj);
            }
            if (arrayList.size() >= iIntValue) {
                break;
            }
        }
        List<T> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        Intrinsics.checkNotNullParameter(mutableList, "<set-?>");
        session.LJII = mutableList;
        Collection collection2 = session.LJI;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : collection2) {
            if (LIZIZ((SlipEffect) obj2)) {
                arrayList2.add(obj2);
            }
        }
        List<T> mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
        Intrinsics.checkNotNullParameter(mutableList2, "<set-?>");
        session.LJI = mutableList2;
        return chain.LIZ(session);
    }
}
