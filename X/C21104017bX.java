package X;

import com.bytedance.android.live.revenue.platform.interacteffect.api.MessageType;
import com.bytedance.android.live.revenue.platform.interacteffect.api.Scene;
import io.reactivex.Observable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.17bX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21104017bX implements InterfaceC21103617bT, InterfaceC1439720nSZ {
    public final List<InterfaceC21104417bb> a = new ArrayList();
    public final C21104217bZ b = new InterfaceC1439730nSa() { // from class: X.17bZ
        @Override // X.InterfaceC1439730nSa
        public final void LIZ(int i, int i2, int i3, String str) {
            Scene scene;
            MessageType messageType;
            PublishSubject<C21104117bY> publishSubject = this.LIZ.d;
            Scene.Companion.getClass();
            if (i2 == 100) {
                scene = Scene.GIFT;
            } else {
                scene = Scene.UNKNOWN;
            }
            MessageType.Companion.getClass();
            if (i != 40) {
                if (i != 57) {
                    messageType = MessageType.UNKNOWN;
                } else {
                    messageType = MessageType.MSG_TYPE_LIVE_GIFT_NOTIFY;
                }
            } else {
                messageType = MessageType.MSG_TYPE_LIVE_INTERACTION;
            }
            publishSubject.onNext(new C21104117bY(i3, messageType, scene, str));
        }
    };
    public final PublishSubject<JSONObject> c;
    public final PublishSubject<C21104117bY> d;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.InterfaceC21103617bT
    public final PublishSubject c30() {
        return this.d;
    }

    @Override // X.InterfaceC21103617bT
    public final Observable<JSONObject> observeGiftMsgContent() {
        return this.c;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.17bZ] */
    public C21104017bX() {
        PublishSubject<JSONObject> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.c = publishSubjectCreate;
        PublishSubject<C21104117bY> publishSubjectCreate2 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2, "create(...)");
        this.d = publishSubjectCreate2;
    }

    @Override // X.C07VH
    public final void onStop() {
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            ((InterfaceC21104417bb) it.next()).LIZIZ(this.b);
        }
        ((ArrayList) this.a).clear();
    }

    @Override // X.InterfaceC21103617bT
    public final void Pl(JSONObject content) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.c.onNext(content);
    }

    @Override // X.InterfaceC1439720nSZ
    public final void LLJJIJI(InterfaceC21104417bb engine) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        if (((ArrayList) this.a).contains(engine)) {
            engine.LIZIZ(this.b);
            ((ArrayList) this.a).remove(engine);
        }
    }

    @Override // X.InterfaceC1439720nSZ
    public final void v0(InterfaceC21104417bb engine) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        if (!((ArrayList) this.a).contains(engine)) {
            engine.LIZ(this.b);
            ((ArrayList) this.a).add(engine);
        }
    }

    @Override // X.InterfaceC21103617bT
    public final void ce0(int i, MessageType messageType, Scene scene, String str) {
        Intrinsics.checkNotNullParameter(messageType, "messageType");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            ((InterfaceC21104417bb) it.next()).LIZJ(messageType.getValue(), scene.getValue(), i, str);
        }
    }
}
