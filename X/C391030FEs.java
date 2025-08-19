package X;

import Y.AConsumerS96S0100000_8;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0FEs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C391030FEs extends AbstractC397190Fb0<Object> implements InterfaceC1845330y0m<IMContact> {

    /* renamed from: t, reason: collision with root package name */
    public List<String> f1542t = new ArrayList();
    public final List<IMUser> u = new ArrayList();
    public final List<String> v = new ArrayList();
    public String w;

    @Override // X.AbstractC397190Fb0
    public final void search(String str) {
    }

    public C391030FEs() {
        new ArrayList();
        new ArrayList();
        this.w = "";
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [T, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.util.ArrayList] */
    @Override // X.AbstractC397190Fb0
    public final void refresh() {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new ArrayList();
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = new ArrayList();
        Observable.create(new ObservableOnSubscribe() { // from class: X.0FEr
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<Object> observe) {
                Intrinsics.checkNotNullParameter(observe, "observe");
                String secUid = C0FQE.LIZIZ().getSecUid();
                Ref.ObjectRef<List<IMUser>> objectRef3 = objectRef2;
                C397360FbH.LJFF().getClass();
                List listLJ = C397360FbH.LJ("ReduceRecommendViewModel-initReduceRecommendData");
                Intrinsics.checkNotNullExpressionValue(listLJ, "getAllFriends(...)");
                C391030FEs c391030FEs = this;
                ArrayList arrayList = new ArrayList();
                for (T t2 : listLJ) {
                    IMUser iMUser = (IMUser) t2;
                    if (!Intrinsics.areEqual(iMUser.getSecUid(), secUid) && CollectionsKt___CollectionsKt.contains(c391030FEs.f1542t, iMUser.getUid())) {
                        arrayList.add(t2);
                    }
                }
                objectRef3.element = (T) TypeIntrinsics.asMutableList(arrayList);
                List<String> list = this.f1542t;
                Ref.ObjectRef<List<IMUser>> objectRef4 = objectRef2;
                ArrayList arrayList2 = new ArrayList();
                for (T t3 : list) {
                    List<IMUser> list2 = objectRef4.element;
                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                    Iterator<T> it = list2.iterator();
                    while (it.hasNext()) {
                        arrayList3.add(((IMUser) it.next()).getUid());
                    }
                    if (!arrayList3.contains(t3)) {
                        arrayList2.add(t3);
                    }
                }
                C391030FEs c391030FEs2 = this;
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    String str = (String) it2.next();
                    C0FF8 c0ff8 = new C0FF8();
                    c0ff8.LIZ.LIZ = str;
                    c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB_NET);
                    UserRequestParam userRequestParam = c0ff8.LIZ;
                    userRequestParam.LJ = "reduec_recommend";
                    IMUser iMUserLJIILJJIL = IMUserRepository.LJIILJJIL(userRequestParam, null);
                    if (iMUserLJIILJJIL != null) {
                        ((ArrayList) c391030FEs2.u).add(iMUserLJIILJJIL);
                    }
                }
                objectRef2.element.addAll(this.u);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("??ylq selectedReduceReommendUserList  size = ");
                sb.append(objectRef2.element.size());
                IMLog.LIZ(StringBuilderCache.release(sb));
                objectRef.element.addAll(objectRef2.element);
                observe.onComplete();
            }
        }).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: X.04ZO
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
            }
        }, new AConsumerS96S0100000_8(AFLambdaS360S0000000_8.get$arr$(218), 22), new Action() { // from class: X.0FEt
            @Override // io.reactivex.functions.Action
            public final void run() {
                List<IMContact> list = objectRef.element;
                Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.MutableList<com.ss.android.ugc.aweme.im.service.model.IMContact>");
                List<IMContact> listAsMutableList = TypeIntrinsics.asMutableList(list);
                if (listAsMutableList != null) {
                    this.CO(listAsMutableList, false);
                }
            }
        });
    }

    @Override // X.InterfaceC1845330y0m
    public final void d6(Throwable t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
    }

    @Override // X.InterfaceC1845330y0m
    public final void onLoadError(Throwable t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
    }

    @Override // X.InterfaceC1845330y0m
    public final void Dh(List<IMContact> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
    }

    @Override // X.InterfaceC1845330y0m
    public final void CO(List<IMContact> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (this.f == 37) {
            if (!list.isEmpty()) {
                list.add(new IMUser());
            }
            this.g.postValue(list);
        }
    }
}
