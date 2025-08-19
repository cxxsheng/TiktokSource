package X;

import Y.AConsumerS53S0201000_6;
import Y.AConsumerS71S0101000_6;
import Y.AConsumerS94S0100000_6;
import Y.AObjectS298S0100000_6;
import android.os.BaseBundle;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.SparseArray;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.live.base.model.feed.FeedExtra;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.feedback.FeedbackCard;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.radio.api.IRadioService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.chatroom.RoomBundleUtilsKt;
import com.bytedance.android.livesdk.config.MULTIPLE_ROOM_INFO_API_SIZE_LIMIT;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.live.data.DrawRoomListModel;
import com.bytedance.android.livesdk.utils.config.LiveBundleOptUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.ILoadMore;
import com.bytedance.common.utility.Lists;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Aqm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C279570Aqm extends AbstractC272200Aet implements InterfaceC277890Ao4, InterfaceC272870Afy, ILoadMore, ByteXGenericLifecycleObserver {
    public long E;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public InterfaceC279340AqP f1364J;
    public final Bundle l;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public int f1367t;
    public boolean u;
    public String v;
    public FeedExtra x;
    public DrawRoomListModel y;
    public final List<Long> c = new ArrayList();
    public final List<Boolean> d = new ArrayList();
    public final List<Room> e = new ArrayList();
    public final List<Long> f = new ArrayList();
    public final List<Long> g = new ArrayList();
    public final LongSparseArray<Integer> h = new LongSparseArray<>();
    public final Map<Long, Room> i = new HashMap();
    public final Map<Long, Bundle> j = new HashMap();
    public final List<FeedItem> k = new ArrayList();

    /* renamed from: m, reason: collision with root package name */
    public boolean f1366m = false;
    public boolean n = false;
    public int o = 2;
    public final CompositeDisposable p = new CompositeDisposable();
    public InterfaceC278680ApL q = ((IRadioService) ServiceManager.getService(IRadioService.class)).createRadioBundleInserter();
    public boolean w = false;
    public long z = 0;
    public long A = 0;
    public String B = "0";
    public String C = "";
    public boolean D = false;
    public final boolean F = C04WB.LIZ.getValue().booleanValue();
    public final boolean G = new SSettingKey<Boolean>() { // from class: X.0Aqp
        {
            Boolean bool = Boolean.TRUE;
        }
    }.getValue().booleanValue();
    public ILoadMore.ILoadMoreCallback H = null;
    public List<Room> K = new ArrayList();
    public ArrayList<Room> L = null;
    public C279790Ar8 M = null;
    public int N = -1;

    /* renamed from: O, reason: collision with root package name */
    public boolean f1365O = false;
    public boolean P = false;
    public HashSet<Long> Q = null;
    public HashSet<Long> R = null;

    @Override // X.InterfaceC277890Ao4
    public final void LIZJ(int i) {
    }

    @Override // X.AbstractC272200Aet
    public final String LJJIJL() {
        return "RandomAccessRoomListProvider";
    }

    @Override // X.InterfaceC277890Ao4
    public final String getRequestFrom() {
        return "";
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // X.InterfaceC277890Ao4
    public final boolean LJIILIIL() {
        return this.w;
    }

    @Override // X.AbstractC272200Aet
    public final List<Room> LJJIII() {
        return this.K;
    }

    @Override // X.InterfaceC277890Ao4
    public final String getCurUrl() {
        return this.C;
    }

    @Override // X.InterfaceC272870Afy
    public final int LJ() {
        return Math.max(this.N, 0);
    }

    @Override // X.InterfaceC272870Afy
    public final int LJII() {
        ArrayList<Room> arrayList = this.L;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // X.AbstractC272200Aet
    public final List<Room> LJJIIJ() {
        List<Room> list = this.e;
        if (list == null) {
            return new ArrayList();
        }
        return list;
    }

    @Override // X.InterfaceC272740Afl
    public final int size() {
        List<Long> list = this.c;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        this.n = true;
        this.D = false;
        this.w = false;
        this.s = false;
        CompositeDisposable compositeDisposable = this.p;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        this.q = null;
    }

    public final void LJJJJZ() {
        List<Room> list = this.e;
        if (list != null && this.i != null && this.c != null) {
            list.clear();
            for (int i = 0; i < this.c.size(); i++) {
                long jLongValue = this.c.get(i).longValue();
                if (jLongValue < 0 || !this.i.containsKey(Long.valueOf(jLongValue))) {
                    break;
                }
                this.e.add(this.i.get(Long.valueOf(jLongValue)));
                if (this.F) {
                    FeedItem feedItem = new FeedItem();
                    feedItem.setRoom(this.i.get(Long.valueOf(jLongValue)));
                    this.k.add(feedItem);
                }
            }
            LJJI();
        }
    }

    @Override // X.AbstractC272200Aet
    public final void release() {
        IHostBusiness iHostBusiness;
        super.release();
        if (this.u && (iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class)) != null && iHostBusiness.getLiveFeedCacheHelper() != null && !TextUtils.isEmpty(this.v)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("removeCacheData ");
            sb.append(this.v);
            ALogger.i("RandomAccessRoomListProvider", StringBuilderCache.release(sb));
            String str = this.v;
            LiveOuterService.LLLLLLIL().LJJJJZI();
            if (str != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("removeCacheData key ");
                sb2.append(str);
                C1EWD.LIZJ(4, "LiveFeedDataCacheUtils", StringBuilderCache.release(sb2));
                C279590Aqo.LIZ.remove(str);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0116  */
    @Override // X.InterfaceC272870Afy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILLIIL() {
        /*
            Method dump skipped, instructions count: 372
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C279570Aqm.LJIILLIIL():void");
    }

    @Override // X.InterfaceC277890Ao4
    public final void LIZIZ(C277870Ao2 c277870Ao2) {
        this.f1364J = c277870Ao2;
    }

    @Override // X.InterfaceC277890Ao4
    public final void LJIIIIZZ(String str) {
        this.C = str;
    }

    @Override // com.bytedance.android.livesdkapi.feed.ILoadMore
    public final void setLoadMoreCallback(ILoadMore.ILoadMoreCallback iLoadMoreCallback) {
        if (this.H == null) {
            this.H = iLoadMoreCallback;
        }
    }

    @Override // X.AbstractC272200Aet
    public final void LJJIZ(long j) {
        LJJJIL(j, new C279580Aqn(this, j));
    }

    public final void LJJJJIZL(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Random: ");
        sb.append(str);
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        C279780Ar7.LIZJ(msg, "LiveLandScapeSlideExtUtil");
    }

    @Override // X.AbstractC272200Aet, X.InterfaceC272740Afl
    public final FeedItem LJIJI(int i) {
        if (this.F && this.k.size() > i) {
            return this.k.get(i);
        }
        if (i >= 0 && i < this.k.size()) {
            return this.k.get(i);
        }
        return null;
    }

    @Override // X.AbstractC272200Aet
    public final void LJIJJ(List<Room> list) {
        if (Lists.isEmpty(list)) {
            return;
        }
        if (this.K == null) {
            this.K = new ArrayList();
        }
        ((ArrayList) this.K).clear();
        ((ArrayList) this.K).addAll(list);
    }

    public final boolean LJJJJ(int i) {
        if (i >= 0 && i < ((ArrayList) this.e).size()) {
            BaseBundle baseBundle = (BaseBundle) ((HashMap) this.j).get(((ArrayList) this.c).get(i));
            if (baseBundle != null) {
                return C277830Any.LJ(baseBundle.getString("live.intent.extra.LIVE_FOLLOW_RECOMMEND_UNREAD_EXTRA", ""));
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC272740Afl
    public final int LJIIIZ(Bundle bundle) {
        long j = bundle.getLong("live.intent.extra.ROOM_ID", 0L);
        List<Boolean> list = this.d;
        if (list != null && ((ArrayList) list).size() == ((ArrayList) this.c).size()) {
            boolean z = bundle.getBoolean("live.intent.extra.IS_PSEUDO_LIVING", false);
            int iIndexOf = ((ArrayList) this.c).indexOf(Long.valueOf(j));
            if (iIndexOf == -1 || ((Boolean) ((ArrayList) this.d).get(iIndexOf)).booleanValue() != z) {
                return -1;
            }
            return iIndexOf;
        }
        return ((ArrayList) this.c).indexOf(Long.valueOf(j));
    }

    public final void LJJJI(Room room) {
        String string;
        String string2;
        Bundle bundle = this.l;
        if (bundle != null) {
            string2 = bundle.getString("live.intent.extra.REQUEST_ID");
            string = this.l.getString("live.intent.extra.LOG_PB");
            if (TextUtils.isEmpty(string2)) {
                string2 = this.l.getString("request_id");
            }
            if (TextUtils.isEmpty(string)) {
                string = this.l.getString("log_pb");
            }
        } else {
            string = "";
            string2 = "";
        }
        if (room.getLog_pb() == null || room.getLog_pb().length() == 0) {
            room.setLog_pb(string);
        }
        if (room.getRequestId() == null || room.getRequestId().length() == 0) {
            room.setRequestId(string2);
        }
    }

    @Override // X.InterfaceC272740Afl
    public final Bundle LJIIJJI(int i) {
        long jLongValue;
        LJJIJ(i);
        if (i >= 0 && i < this.c.size()) {
            jLongValue = this.c.get(i).longValue();
        } else {
            jLongValue = 0;
        }
        Bundle bundle = this.j.get(Long.valueOf(jLongValue));
        if (bundle == null) {
            bundle = new Bundle();
            LJJJJLI(jLongValue, bundle);
            LJJJJL(jLongValue, bundle);
            LJJJJJL(jLongValue, bundle);
        }
        if (i >= 0) {
            if (i < this.f.size() && this.f.get(i) != null && this.f.get(i).longValue() != 0) {
                bundle.putString("link_user_id", this.f.get(i).toString());
            }
            if (i < this.g.size() && this.g.get(i) != null && this.g.get(i).longValue() != 0) {
                bundle.putString("joint_anchor_id", this.g.get(i).toString());
            }
        }
        return bundle;
    }

    @Override // X.AbstractC272200Aet
    public final void LJJIL(FeedItem feedItem) {
        long jLongValue;
        Long l;
        if (!this.F || feedItem == null) {
            return;
        }
        for (int i = 0; i < this.k.size(); i++) {
            FeedItem feedItem2 = this.k.get(i);
            if (feedItem2 != null && C915430Zow.LIZJ(feedItem2, feedItem)) {
                if (i >= 0 && i < this.k.size()) {
                    this.k.remove(i);
                    FeedbackCard feedbackCard = feedItem.feedbackCard;
                    if (feedbackCard != null && (l = feedbackCard.feedbackId) != null) {
                        jLongValue = l.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    Room room = new Room();
                    room.setId(jLongValue);
                    if (i < this.e.size() && this.e.get(i) != null && this.e.get(i).getRoomId() == room.getRoomId()) {
                        this.e.remove(i);
                    }
                    if (i < this.c.size() && this.c.get(i) != null && this.c.get(i).longValue() == room.getRoomId()) {
                        this.c.remove(i);
                    }
                    if (room.getRoomId() > 0) {
                        this.j.remove(Long.valueOf(room.getRoomId()));
                    }
                    LJJI();
                    return;
                }
                return;
            }
        }
    }

    @Override // X.InterfaceC272870Afy
    public final void LIZ(int i) {
        int i2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadLand index: ");
        sb.append(i);
        sb.append(" isLimit: ");
        sb.append(this.f1365O);
        sb.append(" isEnough: ");
        sb.append(this.P);
        LJJJJIZL(StringBuilderCache.release(sb));
        if (this.f1365O) {
            if (!this.P) {
                if (this.L != null && this.Q != null) {
                    int iLJ = LJ() + LJII() + 1;
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    int i3 = 2;
                    int i4 = iLJ;
                    int i5 = iLJ;
                    while (true) {
                        if (i4 < ((ArrayList) this.e).size()) {
                            if (i3 <= 0) {
                                break;
                            }
                            if (LJJJJ(i4)) {
                                break;
                            }
                            Room room = (Room) ((ArrayList) this.e).get(i4);
                            Iterator<Room> it = this.L.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (it.next().getRoomId() == room.getRoomId()) {
                                        break;
                                    }
                                } else if (C279780Ar7.LIZIZ(room, "loadmore")) {
                                    if (i5 == i4) {
                                        this.Q.add(Long.valueOf(room.getRoomId()));
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("loading skip ");
                                        sb2.append(i5);
                                        sb2.append(" ");
                                        sb2.append(room.getRoomId());
                                        LJJJJIZL(StringBuilderCache.release(sb2));
                                        i5++;
                                    } else {
                                        if (this.F) {
                                            arrayList.add(((ArrayList) this.k).get(i4));
                                        }
                                        arrayList2.add(room);
                                    }
                                    this.L.add(room);
                                    i3--;
                                }
                            }
                            i4++;
                        } else if (i3 > 0) {
                            break;
                        }
                    }
                    this.P = true;
                    LJJJJIZL("limit land is enough");
                    for (i2 = 0; i2 < arrayList2.size(); i2++) {
                        Room room2 = (Room) arrayList2.get(i2);
                        ((ArrayList) this.e).add(i5, room2);
                        ((ArrayList) this.c).add(i5, Long.valueOf(room2.getRoomId()));
                        if (this.F) {
                            ((ArrayList) this.k).add(i5, arrayList.get(i2));
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("loading insert ");
                        sb3.append(i5);
                        sb3.append(" ");
                        sb3.append(room2.getRoomId());
                        LJJJJIZL(StringBuilderCache.release(sb3));
                        i5++;
                    }
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("load done size: ");
                    sb4.append(this.L.size());
                    sb4.append(" insert: ");
                    sb4.append(iLJ);
                    LJJJJIZL(StringBuilderCache.release(sb4));
                    if (!this.L.isEmpty()) {
                        this.M.fl1().setValue(Boolean.TRUE);
                        this.M.el1().setValue(Boolean.FALSE);
                    } else {
                        this.M.el1().setValue(Boolean.TRUE);
                    }
                    if (!arrayList2.isEmpty()) {
                        LJJI();
                        return;
                    }
                    return;
                }
                return;
            }
            if (!this.w) {
                LJJIJ(i);
                return;
            }
            return;
        }
        LJFF(i);
    }

    @Override // X.InterfaceC277890Ao4
    public final void LJFF(int i) {
        C279790Ar8 c279790Ar8;
        String str;
        long j;
        long j2;
        String strLIZ;
        if (!this.n && !this.D) {
            FeedExtra feedExtra = this.x;
            if (feedExtra != null && !feedExtra.hasMore) {
                C277830Any.LJII("RandomAccess loadMoreForRecommend hasmore is false");
                return;
            }
            if ((this.M == null && i + 2 < ((ArrayList) this.e).size()) || ((c279790Ar8 = this.M) != null && !c279790Ar8.al1(2))) {
                C277830Any.LJII("RandomAccess loadMoreForRecommend unread has count > 2");
                return;
            }
            if (this.y == null) {
                this.y = new DrawRoomListModel();
            }
            C277830Any.LJII("RandomAccess loadMoreForRecommend common load");
            HashMap<String, Object> map = new HashMap<>();
            map.put("room_offset", Long.valueOf(this.z));
            if (C278020AoH.LJIILL().LJIIIIZZ > 0) {
                map.put("trigger_stay_duration", Long.valueOf(C278020AoH.LJIILL().LJIIIIZZ));
            }
            FeedExtra feedExtra2 = this.x;
            if (feedExtra2 != null && feedExtra2.g != 0) {
                str = "loadmore";
            } else {
                str = "refresh";
            }
            map.put("action_type", str);
            if (C278840Apb.LIZ.getValue().intValue() > 0) {
                map.put("viewed_history", C905203Yx.LIZ());
            }
            FeedExtra feedExtra3 = this.x;
            if (feedExtra3 != null) {
                j = feedExtra3.f5560m;
            } else {
                j = 0;
            }
            map.put("offset", Long.valueOf(j));
            if (((ArrayList) this.k).size() > 1) {
                ArrayList arrayList = (ArrayList) this.k;
                long j3 = ((FeedItem) arrayList.get(arrayList.size() - 1)).latestWatchTime;
                if (j3 > 0) {
                    map.put("latest_watch_time", Long.valueOf(j3));
                }
            }
            FeedExtra feedExtra4 = this.x;
            if (feedExtra4 != null && feedExtra4.q) {
                map.put("content_category", 4);
            }
            FeedExtra feedExtra5 = this.x;
            if (feedExtra5 != null) {
                j2 = feedExtra5.g;
            } else {
                j2 = 0;
            }
            if (this.A == 0 && ((ArrayList) this.e).size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.e;
                Room room = (Room) arrayList2.get(arrayList2.size() - 1);
                if (room != null) {
                    this.A = room.getRoomId();
                    User owner = room.getOwner();
                    if (owner != null) {
                        this.B = owner.getIdStr();
                    }
                }
            }
            InterfaceC279340AqP interfaceC279340AqP = this.f1364J;
            if (interfaceC279340AqP != null) {
                strLIZ = interfaceC279340AqP.LIZ();
            } else {
                strLIZ = "";
            }
            DrawRoomListModel drawRoomListModel = this.y;
            if (drawRoomListModel != null) {
                this.D = true;
                this.p.add(drawRoomListModel.LJI(j2, "", this.A, this.B, this.C, null, map, -1L, null, 1L, 0, strLIZ, false, false).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6(this, 427), new AConsumerS94S0100000_6(this, 428)));
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RandomAccess  loadMoreForRecommend is isLoadMoreRunning = ");
        sb.append(this.D);
        sb.append(", mDestroyFlag = ");
        sb.append(this.n);
        C277830Any.LJII(StringBuilderCache.release(sb));
    }

    @Override // X.AbstractC272200Aet
    public final void LJJIJ(int i) {
        boolean zLIZIZ;
        long jLongValue;
        String string;
        String string2;
        Bundle enterLiveExtra;
        if (!this.n && !this.f1366m) {
            List<Room> list = this.e;
            if (list != null && !((ArrayList) list).isEmpty() && this.r && this.s) {
                if (!this.n && !this.D && !this.f1366m) {
                    if (this.y == null) {
                        C279620Aqr.LIZ("listModel is null, create a new instance");
                        this.y = new DrawRoomListModel();
                    }
                    C279620Aqr.LIZ("start top list loading");
                    Bundle bundle = this.l;
                    if (bundle != null && (enterLiveExtra = RoomBundleUtilsKt.getEnterLiveExtra(bundle)) != null) {
                        string = enterLiveExtra.getString("enter_from_merge");
                        string2 = enterLiveExtra.getString("enter_method");
                    } else {
                        string = "";
                        string2 = "";
                    }
                    if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2)) {
                        this.D = true;
                        this.f1366m = true;
                        this.p.add(this.y.LIZJ(string, string2, new ArrayList(this.c)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6(this, 429), new AConsumerS94S0100000_6(this, 430)));
                    } else {
                        C279620Aqr.LIZ("empty enterFromMerge or empty enterMethod");
                    }
                } else {
                    C279620Aqr.LIZ("pre condition intercept, maybe is requesting or destroyed");
                }
                this.r = false;
                return;
            }
            InterfaceC279340AqP interfaceC279340AqP = this.f1364J;
            if (interfaceC279340AqP != null) {
                zLIZIZ = interfaceC279340AqP.LIZIZ();
            } else {
                zLIZIZ = false;
            }
            if (this.w && zLIZIZ) {
                C277840Anz c277840Anz = C277830Any.LIZ;
                return;
            }
            List<Room> list2 = this.e;
            if (list2 != null && this.c != null && ((ArrayList) list2).size() < ((ArrayList) this.c).size()) {
                if (this.M != null || i + 5 > ((ArrayList) this.e).size()) {
                    C279790Ar8 c279790Ar8 = this.M;
                    if (c279790Ar8 != null && !c279790Ar8.al1(5)) {
                        return;
                    }
                    int size = ((ArrayList) this.e).size();
                    if (C274750Aj0.LIZ.getValue().booleanValue() && (size == 1 || size == this.f1367t)) {
                        size = 0;
                    }
                    int iMin = Math.min(((ArrayList) this.c).size(), Math.max(MULTIPLE_ROOM_INFO_API_SIZE_LIMIT.INSTANCE.getValue().intValue(), 1) + size) - size;
                    final long[] jArr = new long[iMin];
                    for (int i2 = 0; i2 < iMin; i2++) {
                        Long l = (Long) ((ArrayList) this.c).get(size + i2);
                        if (l == null) {
                            jLongValue = 0;
                        } else {
                            jLongValue = l.longValue();
                        }
                        jArr[i2] = jLongValue;
                    }
                    if (this.u) {
                        String str = this.v;
                        this.f1366m = true;
                        IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
                        if (iHostBusiness != null && iHostBusiness.getLiveFeedCacheHelper() != null) {
                            ALogger.i("RandomAccessRoomListProvider", "getRoomFromFollowSkyFeedData is direct");
                            LiveOuterService.LLLLLLIL().LJJJJZI();
                            ConcurrentHashMap<String, Map<Long, Room>> concurrentHashMap = C279590Aqo.LIZ;
                            if (str == null) {
                                str = "null";
                            }
                            final Map<Long, Room> map = concurrentHashMap.get(str);
                            Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.023p
                                @Override // io.reactivex.ObservableOnSubscribe
                                public final void subscribe(ObservableEmitter<Map<String, Room>> it) {
                                    Intrinsics.checkNotNullParameter(it, "it");
                                    Map<Long, Room> map2 = map;
                                    if (map2 != null && map2.isEmpty()) {
                                        it.onError(new Throwable("reuseFollowSkyDataKey related cache is empty"));
                                    }
                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                    long[] jArr2 = jArr;
                                    if (jArr2 != null) {
                                        Map<Long, Room> map3 = map;
                                        for (long j : jArr2) {
                                            Intrinsics.checkNotNull(map3);
                                            Room room = map3.get(Long.valueOf(j));
                                            if (room != null) {
                                                linkedHashMap.put(String.valueOf(j), room);
                                            }
                                        }
                                    }
                                    it.onNext(linkedHashMap);
                                    it.onComplete();
                                }
                            });
                            Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
                            Disposable disposableSubscribe = observableCreate.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS53S0201000_6(i, this, jArr, 1), new AConsumerS53S0201000_6(i, this, jArr, 2));
                            CompositeDisposable compositeDisposable = this.p;
                            if (compositeDisposable != null) {
                                compositeDisposable.add(disposableSubscribe);
                                return;
                            }
                            return;
                        }
                        LJJJJI(i, jArr);
                        return;
                    }
                    LJJJJI(i, jArr);
                    return;
                }
                return;
            }
            C277840Anz c277840Anz2 = C277830Any.LIZ;
            this.w = true;
        }
    }

    @Override // X.InterfaceC277890Ao4
    public final void LJI(int i, long j) {
        HashSet<Long> hashSet;
        if (this.f1365O && (hashSet = this.R) != null) {
            hashSet.add(Long.valueOf(j));
        }
    }

    public final void LJJJJI(int i, long[] jArr) {
        if (ServiceManager.getService(IRoomModuleService.class) == null) {
            return;
        }
        this.f1366m = true;
        Disposable disposableSubscribe = ((IRoomModuleService) ServiceManager.getService(IRoomModuleService.class)).getRoomManager().getMultipleRoomInfo(jArr).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS53S0201000_6(i, this, jArr, 0), new AConsumerS71S0101000_6(this, i, 1));
        CompositeDisposable compositeDisposable = this.p;
        if (compositeDisposable != null) {
            compositeDisposable.add(disposableSubscribe);
        }
    }

    public final void LJJJJJL(long j, Bundle bundle) {
        if (this.c != null && this.d != null && this.h.get(j) != null && this.h.get(j).intValue() >= 0) {
            bundle.putInt("live.intent.extra.ITEM_TYPE", this.h.get(j).intValue());
        }
    }

    public final void LJJJJL(long j, Bundle bundle) {
        List<Long> list = this.c;
        if (list != null && this.d != null) {
            int iIndexOf = ((ArrayList) list).indexOf(Long.valueOf(j));
            if (iIndexOf >= 0 && iIndexOf < ((ArrayList) this.d).size()) {
                bundle.putBoolean("live.intent.extra.IS_PSEUDO_LIVING", ((Boolean) ((ArrayList) this.d).get(iIndexOf)).booleanValue());
            }
        }
    }

    public final void LJJJJLI(long j, Bundle bundle) {
        Map<Long, Room> map;
        bundle.putLong("live.intent.extra.ROOM_ID", j);
        if (!UserIdCompat.CC.isValidUid(UserIdCompat.CC.readUidStrFromBundle(bundle, "anchor_id")) && (map = this.i) != null) {
            if (((HashMap) map).get(Long.valueOf(j)) != null) {
                bundle.putString("anchor_id", ((Room) ((HashMap) this.i).get(Long.valueOf(j))).getOwnerUserIdString());
            }
        }
    }

    public final void LJJJJLL(int i, FeedExtra feedExtra) {
        boolean z;
        ILoadMore.ILoadMoreCallback iLoadMoreCallback = this.H;
        if (iLoadMoreCallback != null) {
            if (C277830Any.LIZIZ(this.I)) {
                if (this.w && feedExtra != null) {
                    z = feedExtra.hasMore;
                } else {
                    z = true;
                }
            } else if (feedExtra != null) {
                z = feedExtra.hasMore;
            } else {
                z = this.w;
            }
            iLoadMoreCallback.LIZ(i, z, false);
        }
    }

    @Override // X.InterfaceC272870Afy
    public final void LIZLLL(int i, C279790Ar8 c279790Ar8) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initLand index: ");
        sb.append(i);
        sb.append(" list: ");
        sb.append(C279780Ar7.LJ(this.e, i, new AObjectS298S0100000_6(this, 5)));
        LJJJJIZL(StringBuilderCache.release(sb));
        boolean z = !LJJJJ(i);
        this.f1365O = z;
        if (z) {
            this.Q = new HashSet<>();
            this.R = new HashSet<>();
        }
        this.M = c279790Ar8;
        this.L = new ArrayList<>();
        this.N = i;
        LIZ(i);
    }

    public final void LJJJIL(long j, Function1<Integer, Void> function1) {
        List<Long> list;
        if (j <= 0 || (list = this.c) == null || this.e == null || this.j == null || ((ArrayList) list).size() == 1) {
            return;
        }
        int iIndexOf = ((ArrayList) this.c).indexOf(Long.valueOf(j));
        if (iIndexOf != -1) {
            if (iIndexOf < ((ArrayList) this.c).size()) {
                ((ArrayList) this.c).remove(iIndexOf);
            }
            if (iIndexOf < ((ArrayList) this.d).size()) {
                ((ArrayList) this.d).remove(iIndexOf);
            }
            if (iIndexOf < ((ArrayList) this.e).size()) {
                ((ArrayList) this.e).remove(iIndexOf);
            }
            List<Long> list2 = this.f;
            if (list2 != null && ((ArrayList) list2).size() > iIndexOf) {
                ((ArrayList) this.f).remove(iIndexOf);
            }
            List<Long> list3 = this.g;
            if (list3 != null && ((ArrayList) list3).size() > iIndexOf) {
                ((ArrayList) this.g).remove(iIndexOf);
            }
            if (this.F && ((ArrayList) this.k).size() > iIndexOf) {
                ((ArrayList) this.k).remove(iIndexOf);
            }
            ((HashMap) this.i).remove(Long.valueOf(j));
            ((HashMap) this.j).remove(Long.valueOf(j));
            if (function1 != null) {
                ((C279580Aqn) function1).invoke(Integer.valueOf(iIndexOf));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0141  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJJ(int r12, android.util.Pair r13) {
        /*
            Method dump skipped, instructions count: 356
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C279570Aqm.LJJJJJ(int, android.util.Pair):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b2  */
    @Override // X.AbstractC272200Aet
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIZ(com.bytedance.android.live.base.model.feed.FeedItem r9, com.bytedance.android.livesdkapi.depend.model.live.Room r10, android.os.Bundle r11, java.lang.Long r12) {
        /*
            r8 = this;
            boolean r0 = r8.F
            if (r0 != 0) goto L5
            return
        L5:
            if (r9 == 0) goto Lc4
            long r1 = r12.longValue()
            r6 = 0
            int r0 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r0 == 0) goto Lc4
            r5 = 0
        L12:
            java.util.List<com.bytedance.android.livesdkapi.depend.model.live.Room> r0 = r8.e
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r0 = r0.size()
            if (r5 >= r0) goto Ld0
            java.util.List<com.bytedance.android.livesdkapi.depend.model.live.Room> r0 = r8.e
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.lang.Object r0 = r0.get(r5)
            if (r0 == 0) goto Lcc
            java.util.List<com.bytedance.android.livesdkapi.depend.model.live.Room> r0 = r8.e
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.lang.Object r0 = r0.get(r5)
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = (com.bytedance.android.livesdkapi.depend.model.live.Room) r0
            long r3 = r0.getRoomId()
            long r1 = r12.longValue()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto Lcc
            if (r5 < 0) goto Ld0
            java.util.List<com.bytedance.android.live.base.model.feed.FeedItem> r0 = r8.k
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r0 = r0.size()
            if (r5 >= r0) goto Lc5
            long r1 = r10.getRoomId()
            int r0 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r0 <= 0) goto L59
            java.util.List<com.bytedance.android.live.base.model.feed.FeedItem> r1 = r8.k
            int r0 = r5 + 1
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            r1.add(r0, r9)
        L59:
            r4 = r10
        L5a:
            java.util.List<com.bytedance.android.livesdkapi.depend.model.live.Room> r0 = r8.e
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r0 = r0.size()
            if (r5 >= r0) goto L6d
            java.util.List<com.bytedance.android.livesdkapi.depend.model.live.Room> r1 = r8.e
            int r0 = r5 + 1
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            r1.add(r0, r4)
        L6d:
            java.util.List<java.lang.Long> r0 = r8.c
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r0 = r0.size()
            if (r5 >= r0) goto L90
            long r1 = r10.getRoomId()
            int r0 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r0 <= 0) goto L90
            java.util.List<java.lang.Long> r3 = r8.c
            int r2 = r5 + 1
            long r0 = r10.getRoomId()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            r3.add(r2, r0)
        L90:
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            if (r11 != 0) goto L9b
            android.os.Bundle r11 = com.bytedance.android.livesdkapi.feed.ArgumentsBuilder.LIZJ(r4)
        L9b:
            long r1 = r10.getRoomId()
            int r0 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r0 <= 0) goto Laa
            long r0 = r10.getRoomId()
            r8.LJJJJLI(r0, r11)
        Laa:
            long r1 = r10.getRoomId()
            int r0 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r0 <= 0) goto Lc1
            java.util.Map<java.lang.Long, android.os.Bundle> r2 = r8.j
            long r0 = r10.getRoomId()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.util.HashMap r2 = (java.util.HashMap) r2
            r2.put(r0, r11)
        Lc1:
            r8.LJJI()
        Lc4:
            return
        Lc5:
            if (r10 != 0) goto L59
            com.bytedance.android.livesdkapi.depend.model.live.Room r4 = r9.getRoom()
            goto L5a
        Lcc:
            int r5 = r5 + 1
            goto L12
        Ld0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C279570Aqm.LJJIIZ(com.bytedance.android.live.base.model.feed.FeedItem, com.bytedance.android.livesdkapi.depend.model.live.Room, android.os.Bundle, java.lang.Long):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C279570Aqm(Lifecycle lifecycle, List<Long> list, List<Integer> list2, List<Boolean> list3, Bundle bundle, List<Long> list4, List<Long> list5) {
        SparseArray sparseArrayBinderData;
        boolean zBooleanValue;
        boolean z;
        this.l = null;
        this.r = false;
        this.s = false;
        this.f1367t = 1;
        this.u = false;
        String strRelease = "";
        this.v = "";
        this.E = 0L;
        this.I = "";
        int i = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) list;
            if (i >= arrayList.size()) {
                break;
            }
            ((ArrayList) this.c).add(arrayList.get(i));
            ArrayList arrayList2 = (ArrayList) list2;
            if (i < arrayList2.size()) {
                this.h.put(((Long) arrayList.get(i)).longValue(), arrayList2.get(i));
            }
            ArrayList arrayList3 = (ArrayList) list4;
            if (i < arrayList3.size()) {
                ((ArrayList) this.f).add(arrayList3.get(i));
            }
            ArrayList arrayList4 = (ArrayList) list5;
            if (i < arrayList4.size()) {
                ((ArrayList) this.g).add(arrayList4.get(i));
            }
            i++;
        }
        int i2 = 0;
        while (true) {
            ArrayList arrayList5 = (ArrayList) list3;
            if (i2 >= arrayList5.size()) {
                break;
            }
            ((ArrayList) this.d).add(arrayList5.get(i2));
            i2++;
        }
        this.l = bundle;
        if (bundle != null) {
            if (((ArrayList) list).size() == 1) {
                this.s = true;
            }
            if (bundle.getInt("request_feed_once", 0) == 1) {
                z = true;
            } else {
                z = false;
            }
            this.r = z;
            if (z) {
                bundle.putInt("request_feed_once", 0);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("requestFeedOnce = ");
            sb.append(this.r);
            C279620Aqr.LIZ(StringBuilderCache.release(sb));
        }
        if (bundle != null) {
            if (this.i != null && this.j != null && bundle.getLong("live.intent.extra.ROOM_ID", 0L) != 0) {
                long j = bundle.getLong("live.intent.extra.ROOM_ID", 0L);
                this.E = j;
                if (((ArrayList) this.c).indexOf(Long.valueOf(j)) != -1) {
                    ((HashMap) this.j).put(Long.valueOf(j), new Bundle(bundle));
                    Room room = new Room();
                    room.setId(j);
                    room.setIdStr(String.valueOf(j));
                    ((HashMap) this.i).put(Long.valueOf(j), room);
                    this.f1367t = 1;
                    LJJJJZ();
                }
            }
            this.u = bundle.getBoolean("live.intent.extra.EXTRA_FOLLOW_SKY_FEED_DATA_KEY", false);
            this.v = bundle.getString("live.intent.extra.EXTRA_FOLLOW_SKY_FEED_DATA_EXTRA_TOKEN", "");
            Bundle enterLiveExtra = RoomBundleUtilsKt.getEnterLiveExtra(bundle);
            if (enterLiveExtra != null) {
                String string = enterLiveExtra.getString("enter_from_merge", "");
                String string2 = enterLiveExtra.getString("enter_method", "");
                if (string2 != null && string != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(string);
                    sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                    sb2.append(string2);
                    strRelease = StringBuilderCache.release(sb2);
                }
                this.I = strRelease;
            }
            if (this.i != null && this.j != null && !this.u && (sparseArrayBinderData = LiveBundleOptUtils.getSparseArrayBinderData(bundle, "live.intent.extra.MORE_BUNDLE")) != null) {
                for (int i3 = 0; i3 < sparseArrayBinderData.size(); i3++) {
                    Bundle bundle2 = (Bundle) sparseArrayBinderData.get(i3);
                    long j2 = bundle2.getLong("live.intent.extra.ROOM_ID", 0L);
                    if (j2 > 0) {
                        if (((ArrayList) this.c).contains(Long.valueOf(j2))) {
                            this.f1367t++;
                            Room room2 = new Room();
                            room2.setId(j2);
                            room2.setIdStr(String.valueOf(j2));
                            room2.isFromRecommendCard = !TextUtils.isEmpty(bundle2.getString("enter_from_merge_recommend", null));
                            room2.liveReason = bundle2.getString("live_reason", null);
                            new User().setIdString(room2.getOwnerUserIdString());
                            room2.setOwner(new User());
                            LJJJI(room2);
                            Bundle bundle3 = (Bundle) ((HashMap) this.j).get(Long.valueOf(j2));
                            bundle3 = bundle3 == null ? new Bundle() : bundle3;
                            bundle3.putString("live.intent.extra.REQUEST_ID", room2.getRequestId());
                            bundle3.putString("live.intent.extra.LOG_PB", room2.getLog_pb());
                            bundle3.putAll(bundle2);
                            LJJJJJL(j2, bundle3);
                            LJJJJL(j2, bundle3);
                            if (i3 < ((ArrayList) this.d).size()) {
                                zBooleanValue = ((Boolean) ((ArrayList) this.d).get(i3)).booleanValue();
                            } else {
                                zBooleanValue = false;
                            }
                            bundle3.putBoolean("live.intent.extra.IS_PSEUDO_LIVING", zBooleanValue);
                            LJJJJL(j2, bundle3);
                            ((HashMap) this.i).put(Long.valueOf(j2), room2);
                            ((HashMap) this.j).put(Long.valueOf(j2), bundle3);
                        }
                    }
                }
                LJJJJZ();
            }
        }
        lifecycle.addObserver(this);
        LJJIJ(0);
    }
}
