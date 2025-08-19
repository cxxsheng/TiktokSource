package X;

import com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.livesdk.message.model.IRoomTextBgMessage;
import com.bytedance.android.livesdk.message.model.RadioGiftCommentMessage;
import com.bytedance.android.livesdkapi.depend.message.IRoomLinkMicSyncData;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.bytedance.android.livesdkapi.service.MessageHub;
import io.reactivex.subjects.BehaviorSubject;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Q7c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C669330Q7c implements InterfaceC666300Py5 {
    public final MessageHub LIZ;
    public final int LIZIZ;
    public final IVoiceLiveTheme LIZJ;
    public final BehaviorSubject<IRoomLinkMicSyncData> LIZLLL;
    public final BehaviorSubject<List<C0CI6>> LJ;
    public final BehaviorSubject<List<ILinkPlayerInfoBridge>> LJFF;
    public final BehaviorSubject<List<C0CI6>> LJI;
    public final BehaviorSubject<List<LinkmicPositionItem>> LJII;
    public final BehaviorSubject<ConcurrentHashMap<String, C0CIO>> LJIIIIZZ;
    public final BehaviorSubject<C664610PvM> LJIIIZ;
    public final BehaviorSubject<IRoomTextBgMessage> LJIIJ;
    public final BehaviorSubject<RadioGiftCommentMessage> LJIIJJI;
    public final BehaviorSubject<C666110Pxm> LJIIL;
    public final CopyOnWriteArrayList<C0Q8Q> LJIILIIL;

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
        return this.LJIIL;
    }

    @Override // X.InterfaceC666300Py5
    public final BehaviorSubject<ConcurrentHashMap<String, C0CIO>> LJLIL() {
        return this.LJIIIIZZ;
    }

    @Override // X.InterfaceC666300Py5
    public final BehaviorSubject<List<C0CI6>> LJLJJL() {
        return this.LJ;
    }

    @Override // X.InterfaceC666300Py5
    public final BehaviorSubject<List<LinkmicPositionItem>> LJLJJLL() {
        return this.LJII;
    }

    @Override // X.InterfaceC666300Py5
    public final BehaviorSubject<List<C0CI6>> LJLJL() {
        return this.LJI;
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
        List<C0CI6> value = this.LJ.getValue();
        if (value != null) {
            return value;
        }
        "Required value was null.".toString();
        throw new IllegalArgumentException("Required value was null.");
    }

    @Override // X.InterfaceC666300Py5
    public final List<C0CI6> LJJLJLI() {
        List<C0CI6> value = this.LJI.getValue();
        if (value != null) {
            return value;
        }
        "Required value was null.".toString();
        throw new IllegalArgumentException("Required value was null.");
    }

    @Override // X.InterfaceC666300Py5
    public final List<LinkmicPositionItem> LJJZZI() {
        List<LinkmicPositionItem> value = this.LJII.getValue();
        if (value != null) {
            return value;
        }
        "Required value was null.".toString();
        throw new IllegalArgumentException("Required value was null.");
    }

    @Override // X.InterfaceC666300Py5
    public final Map<String, C0CIO> LJLI() {
        ConcurrentHashMap<String, C0CIO> value = this.LJIIIIZZ.getValue();
        if (value != null) {
            return value;
        }
        "Required value was null.".toString();
        throw new IllegalArgumentException("Required value was null.");
    }

    @Override // X.InterfaceC666300Py5
    public final C666110Pxm getRoomState() {
        C666110Pxm value = this.LJIIL.getValue();
        if (value != null) {
            return value;
        }
        "Required value was null.".toString();
        throw new IllegalArgumentException("Required value was null.");
    }

    public final void LIZ(C0Q89 handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.LJIILIIL.add(handler);
        handler.LIZIZ();
    }

    public final void LIZIZ(C0Q89 handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.LJIILIIL.remove(handler);
        handler.detach();
    }

    @Override // X.InterfaceC666300Py5
    public final void LJJLIIIJLLLLLLLZ(List<? extends ILinkPlayerInfoBridge> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.LJFF.onNext(list);
    }

    @Override // X.InterfaceC666300Py5
    public final void LJJLIL(List<? extends LinkmicPositionItem> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.LJII.onNext(list);
    }

    @Override // X.InterfaceC666300Py5
    public final void LJJLL(C664610PvM playModeStateItem) {
        Intrinsics.checkNotNullParameter(playModeStateItem, "playModeStateItem");
        this.LJIIIZ.onNext(playModeStateItem);
    }

    @Override // X.InterfaceC666300Py5
    public final void LJJZZIII(IRoomTextBgMessage roomTextBgMessage) {
        Intrinsics.checkNotNullParameter(roomTextBgMessage, "roomTextBgMessage");
        this.LJIIJ.onNext(roomTextBgMessage);
    }

    @Override // X.InterfaceC666300Py5
    public final void LJL(C666110Pxm roomState) {
        Intrinsics.checkNotNullParameter(roomState, "roomState");
        this.LJIIL.onNext(roomState);
    }

    @Override // X.InterfaceC666300Py5
    public final void LJLJI(RadioGiftCommentMessage radioGiftCommentMessage) {
        Intrinsics.checkNotNullParameter(radioGiftCommentMessage, "radioGiftCommentMessage");
        this.LJIIJJI.onNext(radioGiftCommentMessage);
    }

    @Override // X.InterfaceC666300Py5
    public final void LJLIIL(C0Q85 updateResult) {
        Intrinsics.checkNotNullParameter(updateResult, "updateResult");
        if (updateResult.LIZ) {
            this.LJ.onNext(updateResult.LIZIZ);
        }
    }

    @Override // X.InterfaceC666300Py5
    public final void LJLILLLLZI(C0Q85 updateResult) {
        Intrinsics.checkNotNullParameter(updateResult, "updateResult");
        if (updateResult.LIZ) {
            this.LJI.onNext(updateResult.LIZIZ);
        }
    }

    @Override // X.InterfaceC666300Py5
    public final void LJLJJI(String id, C0CIO item) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(item, "item");
        ConcurrentHashMap<String, C0CIO> value = this.LJIIIIZZ.getValue();
        if (value != null) {
            value.put(id, item);
        }
    }

    public C669330Q7c(MessageHub messageHub, int i, IVoiceLiveTheme iVoiceLiveTheme) {
        this.LIZ = messageHub;
        this.LIZIZ = i;
        this.LIZJ = iVoiceLiveTheme;
        BehaviorSubject<IRoomLinkMicSyncData> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        this.LIZLLL = behaviorSubjectCreate;
        BehaviorSubject<List<C0CI6>> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(CollectionsKt__CollectionsKt.emptyList());
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(...)");
        this.LJ = behaviorSubjectCreateDefault;
        BehaviorSubject<List<ILinkPlayerInfoBridge>> behaviorSubjectCreateDefault2 = BehaviorSubject.createDefault(CollectionsKt__CollectionsKt.emptyList());
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault2, "createDefault(...)");
        this.LJFF = behaviorSubjectCreateDefault2;
        BehaviorSubject<List<C0CI6>> behaviorSubjectCreateDefault3 = BehaviorSubject.createDefault(CollectionsKt__CollectionsKt.emptyList());
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault3, "createDefault(...)");
        this.LJI = behaviorSubjectCreateDefault3;
        BehaviorSubject<List<LinkmicPositionItem>> behaviorSubjectCreateDefault4 = BehaviorSubject.createDefault(CollectionsKt__CollectionsKt.emptyList());
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault4, "createDefault(...)");
        this.LJII = behaviorSubjectCreateDefault4;
        BehaviorSubject<ConcurrentHashMap<String, C0CIO>> behaviorSubjectCreateDefault5 = BehaviorSubject.createDefault(new ConcurrentHashMap());
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault5, "createDefault(...)");
        this.LJIIIIZZ = behaviorSubjectCreateDefault5;
        BehaviorSubject<C664610PvM> behaviorSubjectCreateDefault6 = BehaviorSubject.createDefault(new C664610PvM(0));
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault6, "createDefault(...)");
        this.LJIIIZ = behaviorSubjectCreateDefault6;
        BehaviorSubject<IRoomTextBgMessage> behaviorSubjectCreate2 = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate2, "create(...)");
        this.LJIIJ = behaviorSubjectCreate2;
        BehaviorSubject<RadioGiftCommentMessage> behaviorSubjectCreate3 = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate3, "create(...)");
        this.LJIIJJI = behaviorSubjectCreate3;
        BehaviorSubject<C666110Pxm> behaviorSubjectCreateDefault7 = BehaviorSubject.createDefault(new C666110Pxm(0, 0, CollectionsKt__CollectionsKt.emptyList()));
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault7, "createDefault(...)");
        this.LJIIL = behaviorSubjectCreateDefault7;
        Intrinsics.checkNotNullExpressionValue(BehaviorSubject.createDefault(new SeiAppData()), "createDefault(...)");
        this.LJIILIIL = new CopyOnWriteArrayList<>();
    }
}
