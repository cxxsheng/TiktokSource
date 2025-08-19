package X;

import X.C611020Nr7;
import X.C614240NwJ;
import X.C614570Nwq;
import Y.AConsumerS101S0100000_14;
import Y.AFunctionS447S0100000_14;
import Y.AOSubscribeS10S2200000_14;
import Y.AOSubscribeS363S0200000_14;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.sdk.helper.ECUserService;
import com.bytedance.android.ec.window.base.db.WindowDatabase;
import com.bytedance.android.ec.window.base.setting.WindowSettingKeys;
import com.bytedance.android.window.shop.home.ECWindowParam;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS96S1200000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0Nr7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C611020Nr7 {
    public final List<Runnable> LIZ = new ArrayList();

    /* JADX WARN: Type inference failed for: r8v0, types: [T, java.lang.Object, java.lang.String] */
    public final void LIZ(ECWindowParam shopParam) {
        Map mapEmptyMap;
        String strLIZ;
        Observable observableCreate;
        Intrinsics.checkNotNullParameter(shopParam, "shopParam");
        C611170NrM c611170NrM = C611030Nr8.LIZJ;
        String json = WindowSettingKeys.getEC_COMMERCE_WINDOW_COMMENT_GUIDE_TOAST();
        synchronized (c611170NrM) {
            Intrinsics.checkNotNullParameter(json, "json");
            try {
                Object objFromJson = C611030Nr8.LJ.fromJson(json, C611030Nr8.LIZLLL);
                Intrinsics.checkNotNull(objFromJson);
                mapEmptyMap = (Map) objFromJson;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.wi.ba.win15", "decjtma", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
        }
        final String componentName = shopParam.getEntranceLocation();
        C611030Nr8 c611030Nr8 = (C611030Nr8) mapEmptyMap.get(componentName);
        if (c611030Nr8 == null || (strLIZ = c611030Nr8.LIZ()) == null) {
            return;
        }
        final ?? secAuthorId = shopParam.getSecAuthorId();
        final long jLIZIZ = c611030Nr8.LIZIZ();
        final String userId = ECUserService.INSTANCE.getCurrentSecUserId();
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(secAuthorId, "secAuthorId");
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = secAuthorId;
        if (C606980Nkb.LIZ()) {
            objectRef.element = "";
        }
        WindowDatabase windowDatabaseLIZ = C614570Nwq.LIZ.LIZ();
        if (windowDatabaseLIZ == null) {
            observableCreate = Observable.just(CollectionsKt__CollectionsKt.emptyList());
            Intrinsics.checkNotNullExpressionValue(observableCreate, "just(...)");
        } else {
            observableCreate = Observable.create(new AOSubscribeS10S2200000_14(windowDatabaseLIZ, objectRef, userId, componentName, 1));
            Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        }
        Observable map = observableCreate.subscribeOn(Schedulers.io()).map(new AFunctionS447S0100000_14(new Function1<List<? extends C614240NwJ>, Boolean>() { // from class: com.bytedance.android.window.shop.home.PendingTaskViewModel$shouldShowExitInterceptPage$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(List<? extends C614240NwJ> list) {
                Observable observableCreate2;
                Observable observableCreate3;
                List<? extends C614240NwJ> entities = list;
                Intrinsics.checkNotNullParameter(entities, "entities");
                C611020Nr7 c611020Nr7 = this.this$0;
                String str = userId;
                String str2 = secAuthorId;
                String str3 = componentName;
                long j = jLIZIZ;
                c611020Nr7.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                C614240NwJ c614240NwJ = (C614240NwJ) CollectionsKt___CollectionsKt.firstOrNull((List) entities);
                boolean z = true;
                if (c614240NwJ == null) {
                    C614240NwJ c614240NwJ2 = new C614240NwJ(str, str2, str3, jCurrentTimeMillis);
                    WindowDatabase windowDatabaseLIZ2 = C614570Nwq.LIZ.LIZ();
                    if (windowDatabaseLIZ2 == null) {
                        observableCreate3 = Observable.just(-1L);
                        Intrinsics.checkNotNullExpressionValue(observableCreate3, "just(...)");
                    } else {
                        observableCreate3 = Observable.create(new AOSubscribeS363S0200000_14(windowDatabaseLIZ2, c614240NwJ2, 3));
                        Intrinsics.checkNotNullExpressionValue(observableCreate3, "create(...)");
                    }
                    observableCreate3.subscribeOn(Schedulers.io()).subscribe();
                } else if (c614240NwJ.LIZLLL > jCurrentTimeMillis - j) {
                    z = false;
                } else {
                    C614240NwJ c614240NwJ3 = new C614240NwJ(str, str2, str3, jCurrentTimeMillis);
                    WindowDatabase windowDatabaseLIZ3 = C614570Nwq.LIZ.LIZ();
                    if (windowDatabaseLIZ3 == null) {
                        observableCreate2 = Observable.just(-1);
                        Intrinsics.checkNotNullExpressionValue(observableCreate2, "just(...)");
                    } else {
                        observableCreate2 = Observable.create(new AOSubscribeS363S0200000_14(windowDatabaseLIZ3, c614240NwJ3, 4));
                        Intrinsics.checkNotNullExpressionValue(observableCreate2, "create(...)");
                    }
                    observableCreate2.subscribeOn(Schedulers.io()).subscribe();
                }
                return Boolean.valueOf(z);
            }
        }, 12));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        SchedulerUtilKt.io2main(map).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS96S1200000_14(this, strLIZ, shopParam, 12), 85), new AConsumerS101S0100000_14((Function1) AFLambdaS368S0000000_14.get$arr$(206), 85));
    }
}
