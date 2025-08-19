package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.bytedance.android.livesdkapi.model.SeiRegion;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0CIs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C315630CIs extends C0CHT {
    public final InterfaceC315330CHo LIZIZ;
    public final List<C315640CIt> LIZJ;
    public final CompositeDisposable LIZLLL;
    public final C315620CIr LJ;

    @Override // X.C0CHM
    public final void LIZIZ() {
        this.LIZIZ.LJJJZ(this.LJ);
    }

    @Override // X.C0CHM
    public final void detach() {
        this.LIZLLL.clear();
        this.LIZIZ.LJJIIJZLJL(this.LJ);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0CIr] */
    public C315630CIs(InterfaceC315330CHo rtcManagerForDataMerge) {
        Intrinsics.checkNotNullParameter(rtcManagerForDataMerge, "rtcManagerForDataMerge");
        this.LIZIZ = rtcManagerForDataMerge;
        this.LIZJ = new ArrayList();
        this.LIZLLL = new CompositeDisposable();
        this.LJ = new C315300CHl() { // from class: X.0CIr
            @Override // X.C315300CHl, X.C0CLD
            public final void LJ(String str) {
                super.LJ(str);
                C315630CIs c315630CIs = this.LIZ;
                if (!((ArrayList) c315630CIs.LIZJ).isEmpty()) {
                    C307660Buz.LIZ("RemoteSeiHandler", "clear", false);
                    ((ArrayList) c315630CIs.LIZJ).clear();
                    c315630CIs.LIZLLL();
                }
            }
        };
    }

    @Override // X.C0CHT, X.C0CHM
    public final C315210CHc LIZ(List<C0CI6> oldMergeDataList) {
        C0CI6 c0ci6LIZ;
        String idString;
        Intrinsics.checkNotNullParameter(oldMergeDataList, "oldMergeDataList");
        List<C315640CIt> list = this.LIZJ;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10)), 16));
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            linkedHashMap.put(((C315640CIt) next).LIZ, next);
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(oldMergeDataList, 10));
        boolean z = false;
        C0CI6 c0ci6 = null;
        for (C0CI6 c0ci62 : oldMergeDataList) {
            C315640CIt c315640CIt = (C315640CIt) linkedHashMap.get(c0ci62.LIZ.getInteractId());
            if (c0ci62.LIZLLL(c315640CIt)) {
                c0ci6LIZ = c0ci62;
            } else {
                c0ci6LIZ = C0CI6.LIZ(c0ci62, null, null, c315640CIt, null, 11);
                z = true;
            }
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
        }
        return new C315210CHc(z, arrayList, c0ci6);
    }

    public final void LJ(SeiAppData sei) {
        Long lValueOf;
        Object next;
        Intrinsics.checkNotNullParameter(sei, "sei");
        String strLIZJ = sei.LIZJ();
        IRoom iRoomLIZLLL = C309430Bxq.LIZLLL();
        Long lValueOf2 = null;
        if (iRoomLIZLLL != null) {
            lValueOf = Long.valueOf(iRoomLIZLLL.getId());
        } else {
            lValueOf = null;
        }
        if (!Intrinsics.areEqual(strLIZJ, String.valueOf(lValueOf))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sei channel id wrong ");
            sb.append(sei.LIZJ());
            sb.append(" room ");
            IRoom iRoomLIZLLL2 = C309430Bxq.LIZLLL();
            if (iRoomLIZLLL2 != null) {
                lValueOf2 = Long.valueOf(iRoomLIZLLL2.getId());
            }
            sb.append(lValueOf2);
            ALogger.d("RemoteSeiHandler", StringBuilderCache.release(sb));
            return;
        }
        ArrayList arrayList = new ArrayList();
        int size = sei.LJFF().size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            SeiRegion seiRegion = sei.LJFF().get(i);
            Iterator it = ((ArrayList) this.LIZJ).iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((C315640CIt) next).LIZ, seiRegion.getInteractId())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C315640CIt c315640CIt = (C315640CIt) next;
            if (c315640CIt != null) {
                if (seiRegion.getType() == c315640CIt.LIZJ && seiRegion.position == c315640CIt.LIZLLL && seiRegion.isTalking() == c315640CIt.LIZIZ && seiRegion.isVisible() == c315640CIt.LJ) {
                    arrayList.add(c315640CIt);
                } else {
                    arrayList.add(C315640CIt.LIZ(c315640CIt, seiRegion.isTalking(), seiRegion.getType(), seiRegion.position, seiRegion.isVisible(), 1));
                }
            } else {
                String interactId = seiRegion.getInteractId();
                Intrinsics.checkNotNullExpressionValue(interactId, "getInteractId(...)");
                arrayList.add(new C315640CIt(seiRegion.getType(), seiRegion.position, interactId, seiRegion.isTalking(), seiRegion.isVisible()));
            }
            z = true;
        }
        if (z || arrayList.isEmpty()) {
            ((ArrayList) this.LIZJ).clear();
            ((ArrayList) this.LIZJ).addAll(arrayList);
            if (z) {
                LIZLLL();
            }
        }
    }
}
