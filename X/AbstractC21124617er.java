package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS134S0000000_43;
import Y.AObjectS2S0600000_43;
import android.content.Context;
import com.bytedance.android.live.revenue.platform.schema.api.UIHandleStatus;
import com.bytedance.platform.aio.context.AioCallContext;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.subjects.BehaviorSubject;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17er, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public abstract class AbstractC21124617er implements InterfaceC21124717es, InterfaceC21082417Vj {
    public final InterfaceC210086172z a;
    public final Map<String, C21125017ev> b;
    public int c;

    public AbstractC21124617er(InterfaceC210086172z hybridService) {
        Intrinsics.checkNotNullParameter(hybridService, "hybridService");
        this.a = hybridService;
        this.b = new LinkedHashMap();
    }

    @Override // X.InterfaceC21082417Vj
    public final InterfaceC1641960sil r(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        C21125017ev c21125017ev = (C21125017ev) ((LinkedHashMap) this.b).get(id);
        if (c21125017ev != null) {
            return c21125017ev.LIZIZ;
        }
        return null;
    }

    @Override // X.InterfaceC21124717es, X.InterfaceC21124817et
    public final Single<Unit> closeSelfAsync(AioCallContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C21093317Zo c21093317Zo = C21093317Zo.LIZ;
        c21093317Zo.getClass();
        C17NE c17ne = (C17NE) context.get((AioCallContext.Key) C21093317Zo.LIZJ.getValue(c21093317Zo, C21093317Zo.LIZIZ[0]));
        if (c17ne != null) {
            c17ne.dispose();
        }
        Single<Unit> singleJust = Single.just(Unit.INSTANCE);
        Intrinsics.checkNotNullExpressionValue(singleJust, "just(t)");
        return singleJust;
    }

    @Override // X.InterfaceC21124717es, X.InterfaceC21124817et
    public final Observable<UIHandleStatus> observeUIHandleStatus(InterfaceC21125117ew uiHandle) {
        Intrinsics.checkNotNullParameter(uiHandle, "uiHandle");
        C21125017ev c21125017ev = (C21125017ev) ((LinkedHashMap) this.b).get(uiHandle.getId());
        if (c21125017ev == null) {
            Observable<UIHandleStatus> observableJust = Observable.just(LIZ(UIHandleStatus.HybridStatus.HybridStatusType.RELEASED, null));
            Intrinsics.checkNotNullExpressionValue(observableJust, "just(t)");
            return observableJust;
        }
        return c21125017ev.LIZ;
    }

    public static UIHandleStatus LIZ(UIHandleStatus.HybridStatus.HybridStatusType hybridStatusType, String str) {
        UIHandleStatus uIHandleStatus = (UIHandleStatus) C21248617yr.LIZLLL(UIHandleStatus.class);
        UIHandleStatus.HybridStatus hybridStatus = (UIHandleStatus.HybridStatus) C21248617yr.LIZLLL(UIHandleStatus.HybridStatus.class);
        hybridStatus.setType(hybridStatusType.getTag());
        if (str != null) {
            InterfaceC21126017f5 interfaceC21126017f5 = (InterfaceC21126017f5) C21248617yr.LIZLLL(InterfaceC21126017f5.class);
            interfaceC21126017f5.setMessage(str);
            hybridStatus.setFailedInfo(interfaceC21126017f5);
        }
        uIHandleStatus.setHybridStatus(hybridStatus);
        return uIHandleStatus;
    }

    @Override // X.InterfaceC21124717es, X.InterfaceC21124817et
    public final Single<InterfaceC21121717eO> handleSchemeAsync(AioCallContext aioCallContext, String uriString) {
        Intrinsics.checkNotNullParameter(aioCallContext, "aioCallContext");
        Intrinsics.checkNotNullParameter(uriString, "uriString");
        InterfaceC21248317yo interfaceC21248317yoLIZLLL = C21248617yr.LIZLLL(InterfaceC21121717eO.class);
        Object obj = aioCallContext.get(C21093317Zo.LIZ.LIZ());
        Intrinsics.checkNotNull(obj);
        ((InterfaceC21121717eO) interfaceC21248317yoLIZLLL).setSuccess(((C17MQ) this).S((Context) obj, uriString));
        Single<InterfaceC21121717eO> singleJust = Single.just(interfaceC21248317yoLIZLLL);
        Intrinsics.checkNotNullExpressionValue(singleJust, "just(t)");
        return singleJust;
    }

    @Override // X.InterfaceC21124717es, X.InterfaceC21124817et
    public final Single<InterfaceC21125117ew> openHybridDialogAsync(final AioCallContext aioCallContext, final String schema, final InterfaceC21126117f6 interfaceC21126117f6) {
        Intrinsics.checkNotNullParameter(aioCallContext, "aioCallContext");
        Intrinsics.checkNotNullParameter(schema, "schema");
        final InterfaceC21125117ew interfaceC21125117ew = (InterfaceC21125117ew) C21248617yr.LIZLLL(InterfaceC21125117ew.class);
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        int i = this.c + 1;
        this.c = i;
        interfaceC21125117ew.setId(String.valueOf(iCurrentTimeMillis + i));
        final BehaviorSubject behaviorSubjectCreateDefault = BehaviorSubject.createDefault(LIZ(UIHandleStatus.HybridStatus.HybridStatusType.LOADING, null));
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(value)");
        Single<InterfaceC21125117ew> singleCreate = Single.create(new SingleOnSubscribe<InterfaceC21125117ew>() { // from class: X.17eu
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<InterfaceC21125117ew> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                String url = schema;
                Object context = aioCallContext.get(C21093317Zo.LIZ.LIZ());
                Intrinsics.checkNotNull(context);
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(context, "context");
                Single singleCreate2 = Single.create(new C1483310oas(url));
                Intrinsics.checkNotNullExpressionValue(singleCreate2, "create(...)");
                singleCreate2.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS2S0600000_43(this, aioCallContext, this, emitter, interfaceC21125117ew, behaviorSubjectCreateDefault, interfaceC21126117f6, 0), 864), new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(241), 865));
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleCreate, "create(source)");
        return singleCreate;
    }
}
