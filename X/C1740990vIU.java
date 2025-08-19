package X;

import bolts.Task;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiExtParams;
import com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.store.model.response.ResourcesListAggregationResponse;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vIU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1740990vIU extends AbstractC1740950vIQ {
    public final List<InterfaceC1742070vKE> LIZJ;
    public final C1741220vIr LIZLLL;

    @Override // X.AbstractC1740950vIQ
    public final String LIZIZ() {
        return "STORE";
    }

    @Override // X.AbstractC1740950vIQ
    public final void LIZLLL() {
        this.LIZIZ = null;
        ((ArrayList) this.LIZJ).clear();
    }

    @Override // X.AbstractC1740950vIQ
    public final void LIZJ(InterfaceC1742070vKE observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        ((ArrayList) this.LIZJ).add(observer);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0vIr, java.lang.Object] */
    public C1740990vIU(EmojiChooseParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZJ = new ArrayList();
        ?? r1 = new InterfaceC1742070vKE() { // from class: X.0vIr
            @Override // X.InterfaceC1742070vKE
            public final void LIZ(C1740410vHY updateCase) {
                Intrinsics.checkNotNullParameter(updateCase, "updateCase");
                Iterator it = ((ArrayList) this.LIZ.LIZJ).iterator();
                while (it.hasNext()) {
                    ((InterfaceC1742070vKE) it.next()).LIZ(updateCase);
                }
            }
        };
        this.LIZLLL = r1;
        C1741020vIX c1741020vIX = C1741020vIX.LIZ;
        C1741020vIX.LIZLLL.add(r1);
    }

    @Override // X.AbstractC1740950vIQ
    public final void LJFF(C1742290vKa reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (Intrinsics.areEqual(reason, C1742290vKa.LIZ)) {
            C1741020vIX.LIZ.LJFF(this.LIZLLL);
        }
    }

    @Override // X.AbstractC1740950vIQ
    public final void LJI(AbstractC1741360vJ5 fetchReason) {
        final Long convShortId;
        Intrinsics.checkNotNullParameter(fetchReason, "fetchReason");
        if (Intrinsics.areEqual(fetchReason, C1741950vK2.LIZ) || Intrinsics.areEqual(fetchReason, C1741990vK6.LIZ)) {
            C1741020vIX c1741020vIX = C1741020vIX.LIZ;
            EmojiExtParams emojiExtParams = this.LIZ.extParams;
            if (emojiExtParams != null) {
                convShortId = emojiExtParams.getConvShortId();
            } else {
                convShortId = null;
            }
            final boolean zIsIMScene = this.LIZ.isIMScene();
            Task.callInBackground(new Callable() { // from class: X.0vIW
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    List<Emoji> stickerList;
                    LinkedList<Resources> linkedList = C1741020vIX.LIZJ;
                    if (linkedList.size() != C1741020vIX.LIZIZ.size() || linkedList.size() <= 0) {
                        if (!C1741020vIX.LJ) {
                            C1741020vIX.LIZ.LIZLLL();
                        }
                        IMLog.i("EmoticonSourceManager", "加载本地商店表情本地缓存数据");
                        ArrayList arrayList = new ArrayList();
                        C1741020vIX c1741020vIX2 = C1741020vIX.LIZ;
                        Long l = convShortId;
                        boolean z = zIsIMScene;
                        synchronized (c1741020vIX2) {
                            Iterator<Resources> it = linkedList.iterator();
                            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                            while (it.hasNext()) {
                                Resources next = it.next();
                                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                                Resources resources = next;
                                C1741020vIX c1741020vIX3 = C1741020vIX.LIZ;
                                if (resources.getStickerType() != 19 && resources.getStickerType() != 18) {
                                    stickerList = C1737220vCP.LIZIZ("STORE", resources);
                                } else {
                                    stickerList = resources.getStickerList();
                                    if (stickerList == null) {
                                        stickerList = CollectionsKt__CollectionsKt.emptyList();
                                    }
                                }
                                arrayList.add(Long.valueOf(resources.getId()));
                                C1741020vIX.LIZIZ.put(resources, stickerList);
                                C1741020vIX.LIZJ(z, resources.getStickerType(), l);
                            }
                        }
                        Iterator<InterfaceC1742070vKE> it2 = C1741020vIX.LIZLLL.iterator();
                        while (it2.hasNext()) {
                            it2.next().LIZ(new C1740410vHY(new C1741410vJA(arrayList)));
                        }
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }

    @Override // X.AbstractC1740950vIQ
    public final Integer LJ(ResourcesListAggregationResponse resourcesListAggregationResponse, boolean z) {
        return Integer.valueOf(C1741020vIX.LIZ.LJ(resourcesListAggregationResponse, z));
    }
}
