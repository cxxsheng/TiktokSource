package X;

import com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.livesdk.message.model.IRoomTextBgMessage;
import com.bytedance.android.livesdk.message.model.RadioGiftCommentMessage;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.bytedance.android.livesdkapi.service.MessageHub;
import io.reactivex.subjects.BehaviorSubject;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Q7d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C669340Q7d implements InterfaceC666300Py5 {
    public final MessageHub LIZ;
    public final int LIZIZ;
    public final BehaviorSubject<List<C0CI6>> LIZJ;
    public final BehaviorSubject<List<ILinkPlayerInfoBridge>> LIZLLL;
    public final BehaviorSubject<List<C0CI6>> LJ;
    public final BehaviorSubject<List<LinkmicPositionItem>> LJFF;
    public final BehaviorSubject<ConcurrentHashMap<String, C0CIO>> LJI;
    public final BehaviorSubject<IRoomTextBgMessage> LJII;
    public final BehaviorSubject<RadioGiftCommentMessage> LJIIIIZZ;
    public final BehaviorSubject<C664610PvM> LJIIIZ;
    public final BehaviorSubject<C666110Pxm> LJIIJ;
    public final BehaviorSubject<SeiAppData> LJIIJJI;
    public final CopyOnWriteArrayList<C0Q8Q> LJIIL;

    @Override // X.InterfaceC666300Py5
    public final int LJJLIIIJLJLI() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC666300Py5
    public final BehaviorSubject<C664610PvM> LJJZ() {
        return this.LJIIIZ;
    }

    @Override // X.InterfaceC666300Py5
    public final BehaviorSubject<C666110Pxm> LJLIIIL() {
        return this.LJIIJ;
    }

    @Override // X.InterfaceC666300Py5
    public final BehaviorSubject<ConcurrentHashMap<String, C0CIO>> LJLIL() {
        return this.LJI;
    }

    @Override // X.InterfaceC666300Py5
    public final BehaviorSubject<List<C0CI6>> LJLJJL() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC666300Py5
    public final BehaviorSubject<List<LinkmicPositionItem>> LJLJJLL() {
        return this.LJFF;
    }

    @Override // X.InterfaceC666300Py5
    public final BehaviorSubject<List<C0CI6>> LJLJL() {
        return this.LJ;
    }

    @Override // X.InterfaceC666300Py5
    public final MessageHub getMessageHub() {
        return this.LIZ;
    }

    @Override // X.InterfaceC666300Py5
    public final C664610PvM LJJLIIJ() {
        C664610PvM value = this.LJIIIZ.getValue();
        if (value != null) {
            return value;
        }
        "Required value was null.".toString();
        throw new IllegalArgumentException("Required value was null.");
    }

    @Override // X.InterfaceC666300Py5
    public final List<C0CI6> LJJLJ() {
        List<C0CI6> value = this.LIZJ.getValue();
        if (value != null) {
            return value;
        }
        "Required value was null.".toString();
        throw new IllegalArgumentException("Required value was null.");
    }

    @Override // X.InterfaceC666300Py5
    public final List<C0CI6> LJJLJLI() {
        List<C0CI6> value = this.LJ.getValue();
        if (value != null) {
            return value;
        }
        "Required value was null.".toString();
        throw new IllegalArgumentException("Required value was null.");
    }

    @Override // X.InterfaceC666300Py5
    public final List<LinkmicPositionItem> LJJZZI() {
        List<LinkmicPositionItem> value = this.LJFF.getValue();
        if (value != null) {
            return value;
        }
        "Required value was null.".toString();
        throw new IllegalArgumentException("Required value was null.");
    }

    @Override // X.InterfaceC666300Py5
    public final Map<String, C0CIO> LJLI() {
        ConcurrentHashMap<String, C0CIO> value = this.LJI.getValue();
        if (value != null) {
            return value;
        }
        "Required value was null.".toString();
        throw new IllegalArgumentException("Required value was null.");
    }

    @Override // X.InterfaceC666300Py5
    public final C666110Pxm getRoomState() {
        C666110Pxm value = this.LJIIJ.getValue();
        if (value != null) {
            return value;
        }
        "Required value was null.".toString();
        throw new IllegalArgumentException("Required value was null.");
    }

    public final void LIZIZ() {
        Iterator<C0Q8Q> it = this.LJIIL.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().detach();
        }
        this.LJIIL.clear();
    }

    public final void LIZ(C0Q89 handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.LJIIL.add(handler);
        handler.LIZIZ();
    }

    @Override // X.InterfaceC666300Py5
    public final void LJJLIIIJLLLLLLLZ(List<? extends ILinkPlayerInfoBridge> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.LIZLLL.onNext(list);
    }

    @Override // X.InterfaceC666300Py5
    public final void LJJLIL(List<? extends LinkmicPositionItem> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.LJFF.onNext(list);
    }

    @Override // X.InterfaceC666300Py5
    public final void LJJLL(C664610PvM playModeStateItem) {
        Intrinsics.checkNotNullParameter(playModeStateItem, "playModeStateItem");
        this.LJIIIZ.onNext(playModeStateItem);
    }

    @Override // X.InterfaceC666300Py5
    public final void LJJZZIII(IRoomTextBgMessage roomTextBgMessage) {
        Intrinsics.checkNotNullParameter(roomTextBgMessage, "roomTextBgMessage");
        this.LJII.onNext(roomTextBgMessage);
    }

    @Override // X.InterfaceC666300Py5
    public final void LJL(C666110Pxm roomState) {
        Intrinsics.checkNotNullParameter(roomState, "roomState");
        this.LJIIJ.onNext(roomState);
    }

    @Override // X.InterfaceC666300Py5
    public final void LJLJI(RadioGiftCommentMessage radioGiftCommentMessage) {
        Intrinsics.checkNotNullParameter(radioGiftCommentMessage, "radioGiftCommentMessage");
        this.LJIIIIZZ.onNext(radioGiftCommentMessage);
    }

    @Override // X.InterfaceC666300Py5
    public final void LJLIIL(C0Q85 updateResult) {
        Intrinsics.checkNotNullParameter(updateResult, "updateResult");
        if (updateResult.LIZ) {
            this.LIZJ.onNext(updateResult.LIZIZ);
        }
    }

    @Override // X.InterfaceC666300Py5
    public final void LJLILLLLZI(C0Q85 updateResult) {
        Intrinsics.checkNotNullParameter(updateResult, "updateResult");
        if (updateResult.LIZ) {
            this.LJ.onNext(updateResult.LIZIZ);
        }
    }

    @Override // X.InterfaceC666300Py5
    public final void LJLJJI(String id, C0CIO item) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(item, "item");
        ConcurrentHashMap<String, C0CIO> value = this.LJI.getValue();
        if (value != null) {
            value.put(id, item);
        }
    }

    public C669340Q7d(MessageHub messageHub, int i) {
        this.LIZ = messageHub;
        this.LIZIZ = i;
        BehaviorSubject<List<C0CI6>> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(CollectionsKt__CollectionsKt.emptyList());
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(...)");
        this.LIZJ = behaviorSubjectCreateDefault;
        BehaviorSubject<List<ILinkPlayerInfoBridge>> behaviorSubjectCreateDefault2 = BehaviorSubject.createDefault(CollectionsKt__CollectionsKt.emptyList());
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault2, "createDefault(...)");
        this.LIZLLL = behaviorSubjectCreateDefault2;
        BehaviorSubject<List<C0CI6>> behaviorSubjectCreateDefault3 = BehaviorSubject.createDefault(CollectionsKt__CollectionsKt.emptyList());
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault3, "createDefault(...)");
        this.LJ = behaviorSubjectCreateDefault3;
        BehaviorSubject<List<LinkmicPositionItem>> behaviorSubjectCreateDefault4 = BehaviorSubject.createDefault(CollectionsKt__CollectionsKt.emptyList());
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault4, "createDefault(...)");
        this.LJFF = behaviorSubjectCreateDefault4;
        BehaviorSubject<ConcurrentHashMap<String, C0CIO>> behaviorSubjectCreateDefault5 = BehaviorSubject.createDefault(new ConcurrentHashMap());
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault5, "createDefault(...)");
        this.LJI = behaviorSubjectCreateDefault5;
        BehaviorSubject<IRoomTextBgMessage> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        this.LJII = behaviorSubjectCreate;
        BehaviorSubject<RadioGiftCommentMessage> behaviorSubjectCreate2 = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate2, "create(...)");
        this.LJIIIIZZ = behaviorSubjectCreate2;
        BehaviorSubject<C664610PvM> behaviorSubjectCreateDefault6 = BehaviorSubject.createDefault(new C664610PvM(0));
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault6, "createDefault(...)");
        this.LJIIIZ = behaviorSubjectCreateDefault6;
        BehaviorSubject<C666110Pxm> behaviorSubjectCreateDefault7 = BehaviorSubject.createDefault(new C666110Pxm(0, 0, CollectionsKt__CollectionsKt.emptyList()));
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault7, "createDefault(...)");
        this.LJIIJ = behaviorSubjectCreateDefault7;
        BehaviorSubject<SeiAppData> behaviorSubjectCreateDefault8 = BehaviorSubject.createDefault(new SeiAppData());
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault8, "createDefault(...)");
        this.LJIIJJI = behaviorSubjectCreateDefault8;
        this.LJIIL = new CopyOnWriteArrayList<>();
    }
}
