package X;

import android.content.Context;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope;
import com.bytedance.android.livesdk.chatroom.vs_base.base.util.ReplayRoomFragmentScopeUtil;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06eR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1700006eR {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final List LIZ(Context context, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC1700606eX.LIZ.getClass();
        List<C1700406eV> listLIZLLL = new C1700106eS().LIZ(dataCenter).LIZLLL(context, dataCenter);
        for (C1700406eV c1700406eV : listLIZLLL) {
            C078W c078w = c1700406eV.LIZIZ;
            if (c078w != null) {
                C1673506aA.LIZJ().LIZIZ(c1700406eV.LIZ, c078w);
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLIZLLL) {
            if (((C1700406eV) obj).LIZ.a) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C1673606aB c1673606aB = ((C1700406eV) it.next()).LIZ;
            Intrinsics.checkNotNull(c1673606aB, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton.LocalIcon");
            arrayList2.add(c1673606aB.i);
        }
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        return C1703806f3.LIZLLL(dataCenter, arrayList2, 1, !ReplayRoomFragmentScopeUtil.LIZ(C1709706g0.class).LJFF());
    }

    public static List LIZIZ(Context context, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC1700606eX.LIZ.getClass();
        List<C1700406eV> listLJFF = new C1700106eS().LIZ(dataCenter).LJFF(context, dataCenter);
        for (C1700406eV c1700406eV : listLJFF) {
            C078W c078w = c1700406eV.LIZIZ;
            if (c078w != null) {
                C1673506aA.LIZJ().LIZIZ(c1700406eV.LIZ, c078w);
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJFF) {
            if (((C1700406eV) obj).LIZ.a) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C1673606aB c1673606aB = ((C1700406eV) it.next()).LIZ;
            Intrinsics.checkNotNull(c1673606aB, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton.LocalIcon");
            arrayList2.add(c1673606aB.i);
        }
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        return C1703806f3.LIZLLL(dataCenter, arrayList2, 1, !ReplayRoomFragmentScopeUtil.LIZ(C1709706g0.class).LJFF());
    }

    @JvmStatic
    public static final List LIZJ(Context context, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC1700606eX.LIZ.getClass();
        List<C1700406eV> listLIZJ = new C1700106eS().LIZ(dataCenter).LIZJ(context, dataCenter);
        for (C1700406eV c1700406eV : listLIZJ) {
            C078W c078w = c1700406eV.LIZIZ;
            if (c078w != null) {
                C1673506aA.LIZLLL().LIZIZ(c1700406eV.LIZ, c078w);
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLIZJ) {
            if (((C1700406eV) obj).LIZ.a) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C1673606aB c1673606aB = ((C1700406eV) it.next()).LIZ;
            Intrinsics.checkNotNull(c1673606aB, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton.LocalIcon");
            arrayList2.add(c1673606aB.i);
        }
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        return C1703806f3.LIZLLL(dataCenter, arrayList2, 3, !ReplayRoomFragmentScopeUtil.LIZ(C1709706g0.class).LJFF());
    }

    @JvmStatic
    public static final List LIZLLL(Context context, DataCenter dataCenter) {
        List<C1700406eV> listLJ;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC1700606eX.LIZ.getClass();
        InterfaceC1700206eT config = new C1700106eS().LIZ(dataCenter);
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        AbstractC1711206gF abstractC1711206gFLIZ = ReplayRoomFragmentScopeUtil.LIZ(C1709706g0.class);
        abstractC1711206gFLIZ.getClass();
        Intrinsics.checkNotNullParameter(config, "config");
        if (abstractC1711206gFLIZ.LJII() && (abstractC1711206gFLIZ.LJIIL() || abstractC1711206gFLIZ.LIZJ())) {
            listLJ = config.LIZ(context, dataCenter);
        } else {
            listLJ = config.LJ(context, dataCenter);
        }
        for (C1700406eV c1700406eV : listLJ) {
            C078W c078w = c1700406eV.LIZIZ;
            if (c078w != null) {
                C1673506aA.LJFF().LIZIZ(c1700406eV.LIZ, c078w);
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJ) {
            if (((C1700406eV) obj).LIZ.a) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C1673606aB c1673606aB = ((C1700406eV) it.next()).LIZ;
            Intrinsics.checkNotNull(c1673606aB, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton.LocalIcon");
            arrayList2.add(c1673606aB.i);
        }
        ReplayFragmentScope replayFragmentScope2 = ReplayRoomFragmentScopeUtil.LIZ;
        return C1703806f3.LIZLLL(dataCenter, arrayList2, 2, !ReplayRoomFragmentScopeUtil.LIZ(C1709706g0.class).LJFF());
    }
}
