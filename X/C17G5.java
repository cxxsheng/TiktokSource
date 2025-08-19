package X;

import Y.AConsumerS130S0100000_43;
import Y.AFunctionS475S0100000_43;
import Y.AObjectS134S0000000_43;
import Y.AObjectS332S0100000_43;
import android.content.Context;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.revenue.room.RevPadOrientation;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomCart;
import com.bytedance.android.livesdkapi.depend.model.live.IToolbarComponentData;
import com.bytedance.android.livesdkapi.model.BackendGeneratedData;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.google.gson.annotations.SerializedName;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17G5, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17G5 implements C07VH, InterfaceC1642330sjM, C17G6 {
    public final InterfaceC1487320ohL a;
    public C17G4 b;
    public Context c;
    public DataCenter d;

    @Override // X.InterfaceC1642330sjM
    public final boolean isGameRoom() {
        return false;
    }

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.InterfaceC1642330sjM
    public final long LJJIJ() {
        return getRoomContext().LJJIJ();
    }

    @Override // X.InterfaceC1642330sjM
    public final InterfaceC671010QDo LLIIZ() {
        return getRoomContext().LLIIZ();
    }

    @Override // X.InterfaceC1642330sjM
    public final boolean N5() {
        return getRoomContext().N5();
    }

    @Override // X.InterfaceC1642330sjM
    public final String Ph0() {
        return getRoomContext().uD0();
    }

    @Override // X.InterfaceC1642330sjM
    public final long Si() {
        return getRoomContext().Si();
    }

    @Override // X.InterfaceC1642330sjM
    public final long ae() {
        return getRoomContext().ae();
    }

    @Override // X.InterfaceC1642330sjM
    public final InterfaceC1643940slx getActivityRoomSkinInfo() {
        return getRoomContext().getActivityRoomSkinInfo();
    }

    @Override // X.InterfaceC1636450sZs
    public final Context getContext() {
        Context context = this.c;
        if (context == null) {
            return this.a.getContext();
        }
        return context;
    }

    @Override // X.InterfaceC1642330sjM
    public final DataCenter getDataCenter() {
        DataCenter dataCenter = this.d;
        if (dataCenter == null) {
            return this.a.getDataCenter();
        }
        return dataCenter;
    }

    @Override // X.InterfaceC1642330sjM
    public final long getForbiddenBeforeEnd() {
        return getRoomContext().getForbiddenBeforeEnd();
    }

    @Override // X.InterfaceC1642330sjM
    public final C17NH getLiveMode() {
        return getRoomContext().getLiveMode();
    }

    @Override // X.InterfaceC1642330sjM
    public final String getLogPb() {
        return getRoomContext().getLogPb();
    }

    @Override // X.InterfaceC1636430sZq
    /* renamed from: getRoom, reason: merged with bridge method [inline-methods] */
    public final IRoom k6() {
        return getRoomContext().getRoom().getValue();
    }

    public final C17G4 getRoomContext() {
        C17G4 c17g4 = this.b;
        if (c17g4 == null) {
            return this.a.getRoomContext();
        }
        return c17g4;
    }

    @Override // X.InterfaceC1642330sjM
    public final List<IToolbarComponentData> getToolbarDataList() {
        return getRoomContext().getToolbarDataList();
    }

    @Override // X.InterfaceC1636450sZs
    /* renamed from: getUser, reason: merged with bridge method [inline-methods] */
    public final IBaseUser m51() {
        return getRoomContext().getUser().getValue();
    }

    @Override // X.InterfaceC1642330sjM
    /* renamed from: if */
    public final Observable<InterfaceC671020QDp> mo20if() {
        return getRoomContext().mo24if();
    }

    @Override // X.InterfaceC1642330sjM
    public final boolean isLiveTypeSandbox() {
        return getRoomContext().isLiveTypeSandbox();
    }

    @Override // X.InterfaceC1642330sjM
    public final RevPadOrientation k5() {
        return getRoomContext().k5();
    }

    @Override // X.InterfaceC1642330sjM
    public final long la() {
        return getRoomContext().la();
    }

    @Override // X.InterfaceC1642330sjM
    public final long G2() {
        return getRoomContext().G2().getValue().longValue();
    }

    @Override // X.InterfaceC1642330sjM
    public final boolean LJI() {
        return getRoomContext().LJI().getValue().booleanValue();
    }

    @Override // X.InterfaceC1642330sjM
    public final boolean LJJJJZI() {
        return getRoomContext().LJJJJZI().getValue().booleanValue();
    }

    @Override // X.InterfaceC1642330sjM
    public final boolean Nu0() {
        return Intrinsics.areEqual(getRoomContext().getRoom().getValue().getStreamType().sceneName, "audio");
    }

    @Override // X.InterfaceC1642330sjM
    public final Observable<Boolean> Pq0() {
        Observable observableOnValueChanged = getRoomContext().LJJJJZI().onValueChanged();
        Intrinsics.checkNotNull(observableOnValueChanged, "null cannot be cast to non-null type io.reactivex.Observable<kotlin.Boolean>");
        return observableOnValueChanged;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.17G7, java.lang.Object] */
    @Override // X.C17G6
    public final Single<C17G7> getCurrentRoom() {
        ?? r1 = new Object() { // from class: X.17G7

            @SerializedName("room")
            public IRoom LIZ;

            public final void LIZ(IRoom iRoom) {
                this.LIZ = iRoom;
            }
        };
        r1.LIZ(k6());
        Single<C17G7> singleJust = Single.just(r1);
        Intrinsics.checkNotNullExpressionValue(singleJust, "just(...)");
        return singleJust;
    }

    @Override // X.InterfaceC1642330sjM, X.InterfaceC1636450sZs
    public final boolean isAnchor() {
        return getRoomContext().isAnchor().getValue().booleanValue();
    }

    @Override // X.C07VH
    public final void onStop() {
        this.c = this.a.getContext();
        this.b = this.a.getRoomContext();
        this.d = this.a.getDataCenter();
    }

    @Override // X.InterfaceC1642330sjM
    public final boolean ys() {
        IRoomCart roomCart = getRoomContext().getRoom().getValue().getRoomCart();
        if (roomCart == null || roomCart.getShowCartExt() != 1) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1642330sjM, X.InterfaceC1636450sZs
    public final Observable<IBaseUser> Oh() {
        Observable map = getRoomContext().getUser().onValueChanged().map(new AFunctionS475S0100000_43((Object) new AObjectS134S0000000_43(29), 42));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.17G8, java.lang.Object] */
    @Override // X.C17G6
    public final Single<C17G8> getOrientation() {
        int i;
        ?? r1 = new Object() { // from class: X.17G8
            public static final /* synthetic */ int LIZIZ = 0;

            @SerializedName("orientation_type")
            public int LIZ = 1;

            public final void LIZ(int i2) {
                this.LIZ = i2;
            }
        };
        if (this.a.getRoomContext().LJJJJZI().getValue().booleanValue()) {
            i = 1;
        } else {
            i = 0;
        }
        r1.LIZ(i);
        Single<C17G8> singleJust = Single.just(r1);
        Intrinsics.checkNotNullExpressionValue(singleJust, "just(...)");
        return singleJust;
    }

    public C17G5(InterfaceC1487320ohL revRoomService) {
        BehaviorSubject behaviorSubjectCreateDefault;
        Intrinsics.checkNotNullParameter(revRoomService, "revRoomService");
        this.a = revRoomService;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        BackendGeneratedData value = getRoomContext().j50().getValue();
        if (value == null) {
            behaviorSubjectCreateDefault = BehaviorSubject.create();
        } else {
            behaviorSubjectCreateDefault = BehaviorSubject.createDefault(value);
        }
        RxUtilKt.LIZIZ(getRoomContext().j50().onValueChanged().subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(behaviorSubjectCreateDefault, 49), 152)), compositeDisposable);
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "apply(...)");
    }
}
