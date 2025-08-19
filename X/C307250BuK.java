package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridgeKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BuK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C307250BuK extends C0CHR {
    @Override // X.C0CHV
    public final void LIZIZ() {
    }

    @Override // X.C0CHV
    public final void detach() {
    }

    @Override // X.C0CHR, X.C0CHV
    public final C315210CHc LIZJ(List<C0CI6> oldMergeDataList) {
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ;
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ;
        InterfaceC312270C5u value;
        C312290C5w c312290C5wLJJIII;
        InterfaceC312270C5u value2;
        C312290C5w c312290C5wLJJIII2;
        C0CCE value3;
        C0C5M c0c5mLJJIII;
        String idString;
        C0CCE value4;
        C0C5M c0c5mLJJIII2;
        Intrinsics.checkNotNullParameter(oldMergeDataList, "oldMergeDataList");
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ2 = C309360Bxj.LJFF().LLIIZ();
        boolean z = false;
        if ((interfaceC1702406epLLIIZ2 != null && (value4 = interfaceC1702406epLLIIZ2.getValue()) != null && (c0c5mLJJIII2 = value4.LJJIII()) != null && c0c5mLJJIII2.LIZ == 8) || ((interfaceC1702406epLLIIZ = C309360Bxj.LJFF().LLIIZ()) != null && (value3 = interfaceC1702406epLLIIZ.getValue()) != null && (c0c5mLJJIII = value3.LJJIII()) != null && c0c5mLJJIII.LIZ == 12)) {
            C307240BuJ.LIZIZ(oldMergeDataList, C309430Bxq.LJJI(), true);
        } else {
            InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ2 = C309360Bxj.LJFF().LJJ();
            if ((interfaceC1702406epLJJ2 != null && (value2 = interfaceC1702406epLJJ2.getValue()) != null && (c312290C5wLJJIII2 = value2.LJJIII()) != null && c312290C5wLJJIII2.LIZ == 5) || ((interfaceC1702406epLJJ = C309360Bxj.LJFF().LJJ()) != null && (value = interfaceC1702406epLJJ.getValue()) != null && (c312290C5wLJJIII = value.LJJIII()) != null && c312290C5wLJJIII.LIZ == 9)) {
                C307240BuJ.LIZIZ(oldMergeDataList, C309430Bxq.LJJI(), false);
            }
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(oldMergeDataList, 10));
        C0CI6 c0ci6 = null;
        for (C0CI6 c0ci62 : oldMergeDataList) {
            C0CI6 c0ci6LIZ = C0CI6.LIZ(c0ci62, ILinkPlayerInfoBridgeKt.copy(c0ci62.LIZ), null, null, null, 14);
            IBaseUser user = c0ci6LIZ.LIZ.getUser();
            if (user != null) {
                idString = user.getIdString();
            } else {
                idString = null;
            }
            if (Intrinsics.areEqual(idString, C307660Buz.LIZJ()) && c0ci6LIZ != c0ci62) {
                c0ci6 = c0ci6LIZ;
            }
            arrayList.add(c0ci6LIZ);
            z = true;
        }
        return new C315210CHc(z, arrayList, c0ci6);
    }
}
