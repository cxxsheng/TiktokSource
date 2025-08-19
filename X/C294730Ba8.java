package X;

import X.C0C58;
import X.C12M5;
import X.C293930BXg;
import X.C294730Ba8;
import X.C311760C3v;
import X.C316620CMn;
import Y.AConsumerS94S0100000_6;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.model.WaitingListSource;
import com.bytedance.android.live.liveinteract.plantform.model.WaitingListType;
import com.bytedance.android.live.liveinteract.plantform.model.WaitingListUser;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.model.IWaitingListResult;
import com.bytedance.android.livesdk.chatroom.model.WaitingListResult;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS35S0100100_6;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ba8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C294730Ba8 extends C1627510sLS {
    public long f;
    public final MutableLiveData<Text> h;
    public final MutableLiveData<Integer> i;
    public final MutableLiveData<WaitingListUser> j;
    public final MutableLiveData<List<Object>> k;
    public final MutableLiveData<Integer> l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<Integer> f1413m;
    public final CompositeDisposable n;
    public boolean o;
    public String b = "";
    public final C294260BYn c = new C294260BYn(0);
    public final C294260BYn d = new C294260BYn(1);
    public boolean e = true;
    public final List<WaitingListUser> g = new ArrayList();

    public C294730Ba8() {
        InterfaceC1162204Zt<Room> room;
        MutableLiveData<Text> mutableLiveData = new MutableLiveData<>();
        mutableLiveData.setValue(null);
        this.h = mutableLiveData;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
            room.getValue();
        }
        MutableLiveData<Integer> mutableLiveData2 = new MutableLiveData<>();
        mutableLiveData2.setValue(40);
        this.i = mutableLiveData2;
        MutableLiveData<WaitingListUser> mutableLiveData3 = new MutableLiveData<>();
        mutableLiveData3.setValue(null);
        this.j = mutableLiveData3;
        MutableLiveData<List<Object>> mutableLiveData4 = new MutableLiveData<>();
        mutableLiveData4.setValue(null);
        this.k = mutableLiveData4;
        MutableLiveData<Integer> mutableLiveData5 = new MutableLiveData<>();
        this.l = mutableLiveData5;
        this.f1413m = mutableLiveData5;
        this.n = new CompositeDisposable();
    }

    public final List<Long> al1(List<WaitingListUser> list) {
        String idString;
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                IBaseUser userFlex = ((WaitingListUser) it.next()).getUserFlex();
                if (userFlex != null) {
                    idString = userFlex.getIdString();
                } else {
                    idString = null;
                }
                arrayList.add(Long.valueOf(KtExtFunsKt.parseLong(idString)));
            }
        }
        return arrayList;
    }

    public static void Zk1(final C294730Ba8 c294730Ba8, boolean z, Room room, String str, int i, int i2) {
        int iOrdinal;
        long id;
        final int iOrdinal2 = i;
        String str2 = str;
        if ((i2 & 4) != 0) {
            str2 = "";
        }
        if ((i2 & 8) != 0) {
            iOrdinal2 = WaitingListType.UNKNOWN.ordinal();
        }
        if ((i2 & 16) != 0) {
            iOrdinal = WaitingListSource.AUDIENCE_PANEL.ordinal();
        } else {
            iOrdinal = 0;
        }
        if ((c294730Ba8.e || z) && room != null && !c294730Ba8.o) {
            c294730Ba8.o = true;
            final long jCurrentTimeMillis = System.currentTimeMillis();
            LinkApi linkApi = (LinkApi) LiveClient.get().getService(LinkApi.class);
            if (room != null) {
                id = room.getId();
            } else {
                id = 0;
            }
            Single<C12M5<IWaitingListResult>> waitingList = linkApi.getWaitingList(id, str2, 50L, iOrdinal2, iOrdinal);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            RxUtilKt.LIZIZ(waitingList.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new Function1<C12M5<IWaitingListResult>, Unit>() { // from class: com.bytedance.android.live.livepkaudience.vm.PkGuestApplyViewModel$fetchList$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(C12M5<IWaitingListResult> c12m5) {
                    IWaitingListResult iWaitingListResult;
                    int size;
                    C12M5<IWaitingListResult> c12m52 = c12m5;
                    if (c12m52 != null && (iWaitingListResult = c12m52.LIZJ) != null) {
                        long j = jCurrentTimeMillis;
                        C294730Ba8 c294730Ba82 = this.this$0;
                        int i3 = iOrdinal2;
                        C316620CMn.LJJ(j, c12m52.logId);
                        C0C58.LJIIL().LJJJIL = iWaitingListResult.getNow();
                        iWaitingListResult.getTotalCount();
                        c294730Ba82.getClass();
                        IText displayText = iWaitingListResult.getDisplayText();
                        if (displayText != null) {
                            LiveData liveData = c294730Ba82.h;
                            FlexModel flexOriginInstance = ModelXCastToKt.getFlexOriginInstance(displayText);
                            Intrinsics.checkNotNull(flexOriginInstance, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.message.Text");
                            liveData.setValue(flexOriginInstance);
                        }
                        c294730Ba82.i.setValue(Integer.valueOf(iWaitingListResult.getSortType()));
                        FlexModel flexOriginInstance2 = ModelXCastToKt.getFlexOriginInstance(iWaitingListResult);
                        Intrinsics.checkNotNull(flexOriginInstance2, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.model.WaitingListResult");
                        WaitingListResult waitingListResult = (WaitingListResult) flexOriginInstance2;
                        long totalCount = waitingListResult.getTotalCount();
                        List<WaitingListUser> waitingUserList = waitingListResult.getWaitingUserList();
                        if (waitingUserList != null) {
                            size = waitingUserList.size();
                        } else {
                            size = 0;
                        }
                        if (totalCount > size && c294730Ba82.e) {
                            if (!C311760C3v.LIZ(waitingListResult.getWaitingUserList()) && !C311760C3v.LIZ(c294730Ba82.g)) {
                                ArrayList arrayList = (ArrayList) c294730Ba82.al1(c294730Ba82.g);
                                arrayList.retainAll(c294730Ba82.al1(waitingListResult.getWaitingUserList()));
                                if (arrayList.size() > 0) {
                                    ((ArrayList) c294730Ba82.g).clear();
                                }
                            }
                        } else {
                            ((ArrayList) c294730Ba82.g).clear();
                        }
                        List<WaitingListUser> waitingUserList2 = waitingListResult.getWaitingUserList();
                        if (waitingUserList2 != null) {
                            ((ArrayList) c294730Ba82.g).addAll(waitingUserList2);
                        }
                        if (i3 == WaitingListType.UNKNOWN.ordinal()) {
                            c294730Ba82.l.setValue(Integer.valueOf(iWaitingListResult.getWaitingListType()));
                        }
                        List<WaitingListUser> list = c294730Ba82.g;
                        boolean hasMore = iWaitingListResult.getHasMore();
                        if (list == null || !((ArrayList) list).isEmpty()) {
                            ArrayList arrayList2 = new ArrayList();
                            Intrinsics.checkNotNull(list);
                            arrayList2.addAll(list);
                            if (arrayList2.size() > 0) {
                                arrayList2.add(0, new C293930BXg());
                            }
                            if (hasMore) {
                                arrayList2.add(c294730Ba82.c);
                            } else {
                                arrayList2.add(c294730Ba82.d);
                            }
                            c294730Ba82.k.setValue(arrayList2);
                            c294730Ba82.e = hasMore;
                        }
                        if (c294730Ba82.b.length() == 0) {
                            c294730Ba82.j.setValue(ModelXCastToKt.getFlexOriginInstance(iWaitingListResult.getCurrentUserWaitingInfo()));
                        }
                        String nextCursor = iWaitingListResult.getNextCursor();
                        if (nextCursor != null) {
                            c294730Ba82.b = nextCursor;
                        }
                        if (c294730Ba82.f == 0) {
                            c294730Ba82.f = iWaitingListResult.getTotalCount();
                        }
                    }
                    this.this$0.o = false;
                    return Unit.INSTANCE;
                }
            }, 243), new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(c294730Ba8, jCurrentTimeMillis, 96), 243)), c294730Ba8.n);
        }
    }
}
