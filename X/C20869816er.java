package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS521S0100000_43;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.revlink.impl.pk.linkout.PkAudienceLoadDataContext;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomBase;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import kotlin.Pair;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.16er, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20869816er extends AbstractC20995816zB {
    public final CompositeDisposable a = new CompositeDisposable();
    public PkAudienceLoadDataContext b;
    public IRoom c;

    @Override // X.AbstractC20995816zB, X.AbstractC670800QCt, X.C0QCL, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C0QCL, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        this.a.dispose();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        IRoom iRoom;
        InterfaceC1616790s4A<Pair<C20892016iR, C20870216ev>> interfaceC1616790s4AZk1;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe;
        C17G4 roomContext;
        IRoomBase iRoomBaseSF0;
        super.onCreate();
        C21223317um.LIZLLL("PkAudienceControlService", "onCreate");
        InterfaceC1487320ohL interfaceC1487320ohL = (InterfaceC1487320ohL) Kg(Reflection.getOrCreateKotlinClass(InterfaceC1487320ohL.class));
        if (interfaceC1487320ohL != null && (roomContext = interfaceC1487320ohL.getRoomContext()) != null && (iRoomBaseSF0 = roomContext.sF0()) != null) {
            iRoom = (IRoom) iRoomBaseSF0;
        } else {
            iRoom = null;
        }
        this.c = iRoom;
        Pair pairLIZ = C183P.LIZ(new AObjectS521S0100000_43(this, 98));
        PkAudienceLoadDataContext pkAudienceLoadDataContext = (PkAudienceLoadDataContext) pairLIZ.getFirst();
        this.b = pkAudienceLoadDataContext;
        if (pkAudienceLoadDataContext != null) {
            C20974516vk.LIZ(pkAudienceLoadDataContext, "IPkAudienceLoadService", (InterfaceC20901816k1) Jg(Reflection.getOrCreateKotlinClass(InterfaceC20901816k1.class)));
        }
        this.a.add((Disposable) pairLIZ.getSecond());
        PkAudienceLoadDataContext pkAudienceLoadDataContext2 = this.b;
        if (pkAudienceLoadDataContext2 != null && (interfaceC1616790s4AZk1 = pkAudienceLoadDataContext2.Zk1()) != null && (publishSubjectOnEvent = interfaceC1616790s4AZk1.onEvent()) != null && (disposableSubscribe = publishSubjectOnEvent.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 151), 333))) != null) {
            DisposableKt.bind(disposableSubscribe, this.a);
        }
        PkAudienceLoadDataContext pkAudienceLoadDataContext3 = this.b;
        if (pkAudienceLoadDataContext3 != null) {
            KProperty<Object>[] kPropertyArr = PkAudienceLoadDataContext.u;
            pkAudienceLoadDataContext3.bl1(false);
        }
    }
}
