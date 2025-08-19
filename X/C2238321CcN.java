package X;

import X.InterfaceC1328090kYW;
import Y.AConsumerS135S0100000_48;
import Y.AFunctionS479S0100000_48;
import Y.AOSubscribeS773S0100000_27;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.interaction.profilevisitor.api.ProfileVisitorApi;
import com.ss.android.ugc.aweme.interaction.profilevisitor.api.ProfileVisitorListApi;
import com.ss.android.ugc.aweme.interaction.profilevisitor.api.bean.ProfileVisitorFirstListResponse;
import com.ss.android.ugc.aweme.interaction.profilevisitor.api.bean.ProfileVisitorSimpleFirstResponse;
import com.ss.android.ugc.aweme.profile.model.User;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS250S0300000_27;
import kotlin.jvm.internal.ALambdaS911S0100000_27;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.1CcN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2238321CcN extends C0G80<C2238331CcO> {
    public final int a = 1;
    public final int b = 2;
    public InterfaceC1328090kYW c;
    public final CompositeDisposable d;

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return true;
    }

    public C2238321CcN() {
        new ArrayList();
        new ArrayList();
        this.d = new CompositeDisposable();
    }

    public final void LJIIJJI(int i) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("hit_type", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("visitor_list_disk_cache", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.interaction.profilevisitor.model.ProfileVisitorFirstRequestModel", "com.ss.android.ugc.aweme.interaction.profilevisitor.model.ProfileVisitorFirstRequestModel", "mobOnHitDiskCache", "(I)V", "0");
        ALog.i("profile_visitor_disk_cache", "hit use profile visitor cache, hit_type = " + i);
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [T, X.1CcO, java.lang.Object] */
    @Override // X.C0G80
    public final void handleData(C2238331CcO c2238331CcO) {
        List<User> newVisitorList;
        List<Long> visitorNewTimestamp;
        List<User> oldVisitorList;
        C2238331CcO c2238331CcO2 = c2238331CcO;
        super.handleData(c2238331CcO2);
        if (c2238331CcO2 != 0) {
            ProfileVisitorFirstListResponse profileVisitorFirstListResponse = c2238331CcO2.LIZ;
            List<Long> visitorOldTimestamp = null;
            if (profileVisitorFirstListResponse != null) {
                newVisitorList = profileVisitorFirstListResponse.getNewVisitorList();
            } else {
                newVisitorList = null;
            }
            ProfileVisitorFirstListResponse profileVisitorFirstListResponse2 = c2238331CcO2.LIZ;
            if (profileVisitorFirstListResponse2 != null) {
                visitorNewTimestamp = profileVisitorFirstListResponse2.getVisitorNewTimestamp();
            } else {
                visitorNewTimestamp = null;
            }
            c2238331CcO2.LIZIZ = C2032207qv.LIZ(newVisitorList, visitorNewTimestamp);
            ProfileVisitorFirstListResponse profileVisitorFirstListResponse3 = c2238331CcO2.LIZ;
            if (profileVisitorFirstListResponse3 != null) {
                oldVisitorList = profileVisitorFirstListResponse3.getOldVisitorList();
            } else {
                oldVisitorList = null;
            }
            ProfileVisitorFirstListResponse profileVisitorFirstListResponse4 = c2238331CcO2.LIZ;
            if (profileVisitorFirstListResponse4 != null) {
                visitorOldTimestamp = profileVisitorFirstListResponse4.getVisitorOldTimestamp();
            }
            c2238331CcO2.LIZJ = C2032207qv.LIZ(oldVisitorList, visitorOldTimestamp);
            this.mData = c2238331CcO2;
        }
    }

    public final void LJIILIIL(final Integer num, final Integer num2, final String str) {
        final int iLIZIZ = C19343610fH.LIZIZ.LIZIZ().LIZIZ();
        boolean zLIZLLL = AnonymousClass1164.LIZIZ.LJJIFFI().LIZLLL();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        Observable observableOnErrorReturn = Observable.create(new AOSubscribeS773S0100000_27(objectRef, 1)).onErrorReturn(new AFunctionS479S0100000_48(new Function1<Throwable, List<? extends String>>() { // from class: com.ss.android.ugc.aweme.interaction.profilevisitor.model.ProfileVisitorFirstRequestModel$requestFirstPage$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ List<? extends String> invoke(Throwable th) {
                Throwable it = th;
                Intrinsics.checkNotNullParameter(it, "it");
                return CollectionsKt__CollectionsKt.emptyList();
            }
        }, 14));
        final int i = zLIZLLL ? 1 : 0;
        this.d.add(observableOnErrorReturn.flatMap(new AFunctionS479S0100000_48((Function1) new Function1<List<? extends String>, ObservableSource<? extends ProfileVisitorFirstListResponse>>() { // from class: com.ss.android.ugc.aweme.interaction.profilevisitor.model.ProfileVisitorFirstRequestModel$requestFirstPage$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ ObservableSource<? extends ProfileVisitorFirstListResponse> invoke(List<? extends String> list) {
                List<? extends String> cachedUids = list;
                Intrinsics.checkNotNullParameter(cachedUids, "cachedUids");
                InterfaceC1328090kYW interfaceC1328090kYW = this.this$0.c;
                if (interfaceC1328090kYW != null) {
                    interfaceC1328090kYW.LIZ("first_request_start", null);
                }
                Integer numValueOf = Integer.valueOf(iLIZIZ);
                Integer numValueOf2 = Integer.valueOf(i);
                String str2 = str;
                Integer num3 = num;
                Integer num4 = num2;
                Integer numValueOf3 = Integer.valueOf(i);
                Lazy lazy = ProfileVisitorListApi.LIZ;
                return ((ProfileVisitorApi) ProfileVisitorListApi.LIZ.getValue()).fetchFirstProfileVisitorList(numValueOf, 20, numValueOf2, str2, num3, num4, numValueOf3, CollectionsKt___CollectionsKt.joinToString$default(cachedUids, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            }
        }, 14)).map(new AFunctionS479S0100000_48((Function1) new ALambdaS250S0300000_27(booleanRef, (Ref.BooleanRef) objectRef, (Ref.ObjectRef<ProfileVisitorSimpleFirstResponse>) this, (C2238321CcN) 5), 14)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doOnNext(new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(this, 243), 39)).doOnError(new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(this, 244), 39)).observeOn(Schedulers.io()).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS911S0100000_27(booleanRef, 51), 39), new AConsumerS135S0100000_48((Function1) AFLambdaS383S0000000_25.get$arr$(422), 39)));
    }
}
