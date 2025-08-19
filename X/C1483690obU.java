package X;

import Y.AConsumerS117S0100000_30;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.vivo.push.BuildConfig;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0obU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1483690obU implements C07VH {
    public final C1483680obT a;
    public final InterfaceC1642330sjM b;
    public final PublishSubject<C903280ZOx> c;
    public final PropertyOwner<C1424950n4k> d;

    @Override // X.C07VH
    public final void onStop() {
        C1483680obT c1483680obT = this.a;
        c1483680obT.c.clear();
        c1483680obT.b = null;
    }

    @Override // X.C07VH
    public final void onStart() {
        Disposable disposableSubscribe;
        C1483680obT c1483680obT = this.a;
        c1483680obT.getClass();
        c1483680obT.b = this;
        PublishSubject<C903280ZOx> publishSubject = this.c;
        if (publishSubject != null && (disposableSubscribe = publishSubject.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(c1483680obT, 1117), BuildConfig.VERSION_CODE))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, c1483680obT.c);
        }
    }

    public final void LIZ(C1424950n4k state) {
        Intrinsics.checkNotNullParameter(state, "state");
        PropertyOwner<C1424950n4k> propertyOwner = this.d;
        propertyOwner.getClass();
        propertyOwner.LIZJ(state);
        if (this.b.isAnchor()) {
            String idStr = this.b.k6().getIdStr();
            Intrinsics.checkNotNullExpressionValue(idStr, "<get-idStr>(...)");
            C1483700obV.LIZIZ.clear();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("room_id", idStr);
            jSONObject.put("type", state.LIZIZ);
            jSONObject.put("payload", state.LIZJ);
            PluginProperty<String> pluginProperty = C1483700obV.LIZ;
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        }
    }

    public C1483690obU(C1483680obT externalService, InterfaceC1642330sjM roomDataService) {
        Intrinsics.checkNotNullParameter(externalService, "externalService");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        this.a = externalService;
        this.b = roomDataService;
        PublishSubject<C903280ZOx> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.c = publishSubjectCreate;
        this.d = new PropertyOwner<>(new C1424950n4k(0));
    }
}
