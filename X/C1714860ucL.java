package X;

import Y.ACallableS421S0100000_34;
import Y.AConsumerS121S0100000_34;
import Y.AFunctionS466S0100000_34;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.emoji.model.AudioEmoji;
import com.ss.android.ugc.aweme.im.abtest.IMAbAwemeSafetyCheck;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApi;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiUtil;
import com.ss.android.ugc.aweme.rips.DI;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0ucL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1714860ucL implements DI {
    public static final /* synthetic */ KProperty<Object>[] h;
    public final InjectionAware a;
    public final ReadOnlyProperty b;
    public final ReadOnlyProperty c;
    public boolean d;
    public boolean e;
    public final MutableLiveData<Message> f;
    public final RunnableC1715370udA g;

    @Override // com.ss.android.ugc.aweme.rips.DI
    public final InjectionAware getInjectionAware() {
        return this.a;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1714860ucL.class, "listApi", "getListApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C1714860ucL.class, "listLogicApi", "getListLogicApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        h = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public final void LIZ() {
        if (this.d && this.e) {
            C580930Mjg.LIZJ(this.g, Math.max(((C2029807qX) IMAbAwemeSafetyCheck.LIZIZ.getValue()).LIZIZ() * 1000, 30000L));
        }
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0udA] */
    public C1714860ucL(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.a = injectionAware;
        this.b = injectionAware.LJIIIZ(this, ListApi.class, null);
        this.c = injectionAware.LJIIIZ(this, ListLogicApi.class, null);
        this.e = true;
        this.f = new MutableLiveData<>();
        this.g = new Runnable() { // from class: X.0udA
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1714860ucL c1714860ucL = this.a;
                ReadOnlyProperty readOnlyProperty = c1714860ucL.c;
                KProperty<?>[] kPropertyArr = C1714860ucL.h;
                int iSwitchPositionInAdapter = ((ListLogicApi) readOnlyProperty.getValue(c1714860ucL, kPropertyArr[1])).switchPositionInAdapter(((ListApi) c1714860ucL.b.getValue(c1714860ucL, kPropertyArr[0])).findFirstVisibleItemPosition());
                int iSwitchPositionInAdapter2 = ((ListLogicApi) c1714860ucL.c.getValue(c1714860ucL, kPropertyArr[1])).switchPositionInAdapter(((ListApi) c1714860ucL.b.getValue(c1714860ucL, kPropertyArr[0])).findLastVisibleItemPosition());
                List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) ((ListLogicApi) c1714860ucL.c.getValue(c1714860ucL, kPropertyArr[1])).getMessageList());
                if (iSwitchPositionInAdapter2 >= 0 && iSwitchPositionInAdapter < mutableList.size() && iSwitchPositionInAdapter2 <= iSwitchPositionInAdapter) {
                    List listSubList = mutableList.subList(iSwitchPositionInAdapter2, iSwitchPositionInAdapter + 1);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listSubList) {
                        Message message = (Message) obj;
                        if (C1729600v07.LJJIJ(message) && C1732790v5G.LJIIIIZZ(message)) {
                            arrayList.add(obj);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        Message message2 = (Message) it.next();
                        arrayList2.add(TuplesKt.to(C1729600v07.LJIIIIZZ(message2), message2));
                    }
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        Object first = ((Pair) it2.next()).getFirst();
                        if (first != null) {
                            arrayList3.add(first);
                        }
                    }
                    List<String> listDistinct = CollectionsKt___CollectionsKt.distinct(arrayList3);
                    ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listDistinct, 10));
                    for (String str : listDistinct) {
                        if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) Constants.COLON_SEPARATOR, false, 2, (Object) null) && (str = (String) CollectionsKt___CollectionsKt.firstOrNull(StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null))) == null) {
                            str = "";
                        }
                        arrayList4.add(new C20201213uJ(str, 0, 0, 0, null));
                    }
                    ChatRoomApi chatRoomApi = ChatRoomApiUtil.LIZ;
                    Observable.fromCallable(new ACallableS421S0100000_34(arrayList4, (List<AudioEmoji>) 52)).subscribeOn(Schedulers.io()).flatMap(new Function() { // from class: X.0udB
                        @Override // io.reactivex.functions.Function
                        public final Object apply(Object obj2) {
                            return ChatRoomApiUtil.LIZ.requestVideoSafetyCheck((String) obj2, "chat_polling");
                        }
                    }).map(new AFunctionS466S0100000_34(new ALambdaS888S0100000_4(arrayList2, (List<Pair<String, Message>>) 261), 4)).observeOn(AndroidSchedulers.mainThread()).doOnNext(new AConsumerS121S0100000_34(new ALambdaS918S0100000_34(c1714860ucL, 179), 29)).doOnError(new AConsumerS121S0100000_34(new ALambdaS888S0100000_4(arrayList2, (List<Pair<String, Message>>) 262), 29)).onErrorResumeNext(Observable.empty()).subscribe();
                }
                this.a.LIZ();
            }
        };
    }
}
