package X;

import bolts.Continuation;
import bolts.Task;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.emoji.aiemoji.AIEmojiModel;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.panel.EmoticonPanelVM;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;
import com.ss.android.ugc.aweme.im.service.model.ArtStyleSingle;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vGm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1739930vGm extends AbstractC1739910vGk {
    public final C1739980vGr LJIIL;

    @Override // com.ss.android.ugc.aweme.emoji.base.IEmojiType
    public final int LIZIZ() {
        return 23;
    }

    @Override // X.AbstractC1739910vGk
    public final void LJIIIZ() {
        super.LJIIIZ();
        AIEmojiModel aIEmojiModel = AIEmojiModel.LIZ;
        C1739980vGr observer = this.LJIIL;
        Intrinsics.checkNotNullParameter(observer, "observer");
        ((Set) AIEmojiModel.LIZIZ.getValue()).remove(observer);
    }

    @Override // X.AbstractC1739910vGk
    public final void LJIILL(String str) {
        AIEmojiModel aIEmojiModel = AIEmojiModel.LIZ;
        if (C1740940vIP.LJ() && AIEmojiModel.LIZLLL != 2) {
            AIEmojiModel.LIZLLL = 0;
            Task.call(new Callable() { // from class: X.0vFz
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    IIMInternalService.Companion.getClass();
                    return C1844710xzm.LIZ().getEmojiService().getAIEmojiArtList();
                }
            }, ThreadPoolHelper.getIOExecutor()).continueWith((Continuation) new Continuation() { // from class: X.0vGK
                @Override // bolts.Continuation
                public final Object then(Task task) {
                    AIEmojiModel.LIZLLL = 2;
                    ArrayList arrayList = (ArrayList) AIEmojiModel.LIZJ;
                    arrayList.clear();
                    BaseEmoji baseEmoji = new BaseEmoji();
                    baseEmoji.LJIIJ = 7;
                    arrayList.add(baseEmoji);
                    Object result = task.getResult();
                    Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
                    Iterable<ArtStyleSingle> iterable = (Iterable) result;
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
                    for (ArtStyleSingle artStyleSingle : iterable) {
                        C1739630vGI c1739630vGI = new C1739630vGI();
                        c1739630vGI.LJIIJJI = artStyleSingle.getArtId();
                        c1739630vGI.LJIIL = artStyleSingle.getUrl();
                        c1739630vGI.LJIILIIL = artStyleSingle.getDisplayName();
                        arrayList2.add(c1739630vGI);
                    }
                    ((ArrayList) AIEmojiModel.LIZJ).addAll(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2));
                    AIEmojiModel.LIZ.LIZ();
                    return Unit.INSTANCE;
                }
            }, Task.UI_THREAD_EXECUTOR);
        }
    }

    public final void LJIILLIIL(C1740520vHj c1740520vHj) {
        List<BaseEmoji> list = AIEmojiModel.LIZJ;
        if (CollectionUtils.isEmpty(list)) {
            this.LJFF.setValue(new C1739970vGq(c1740520vHj, CollectionsKt__CollectionsKt.emptyList()));
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Emoji detailEmoji = ((BaseEmoji) it.next()).getDetailEmoji();
            if (detailEmoji != null) {
                detailEmoji.setStickerInfoSource("shoot_generated");
            }
        }
        arrayList.addAll(list);
        this.LJFF.setValue(new C1739970vGq(C1740530vHk.LIZ, arrayList));
    }

    @Override // X.AbstractC1739910vGk
    public final void LJIILJJIL(String str, C1740410vHY c1740410vHY) {
        LJIILLIIL(C1740520vHj.LIZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0vGr, java.lang.Object] */
    public C1739930vGm(EmoticonPanelVM panelVM, AbstractC1740950vIQ abstractC1740950vIQ) {
        super(panelVM, abstractC1740950vIQ);
        Intrinsics.checkNotNullParameter(panelVM, "panelVM");
        ?? r1 = new InterfaceC1739690vGO() { // from class: X.0vGr
            @Override // X.InterfaceC1739690vGO
            public final void LIZ() {
                this.LIZ.LJIILLIIL(C1740520vHj.LIZ);
            }
        };
        this.LJIIL = r1;
        AIEmojiModel aIEmojiModel = AIEmojiModel.LIZ;
        ((Set) AIEmojiModel.LIZIZ.getValue()).add(r1);
    }
}
