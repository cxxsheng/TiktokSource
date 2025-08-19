package com.bytedance.android.livesdk.live.listprovider;

import X.AbstractC272200Aet;
import X.C04OM;
import X.C04OV;
import X.C0B2E;
import X.C1125504Lq;
import X.C1130604Np;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C274870AjC;
import X.C275330Ajw;
import X.C275670AkU;
import X.C275840Akl;
import X.C277830Any;
import X.C277870Ao2;
import X.C278020AoH;
import X.C278840Apb;
import X.C278970Apo;
import X.C279290AqK;
import X.C279300AqL;
import X.C279350AqQ;
import X.C279370AqS;
import X.C279400AqV;
import X.C279530Aqi;
import X.C279770Ar6;
import X.C279780Ar7;
import X.C279790Ar8;
import X.C905203Yx;
import X.C915430Zow;
import X.InterfaceC1128504Mu;
import X.InterfaceC272870Afy;
import X.InterfaceC273300Agf;
import X.InterfaceC275820Akj;
import X.InterfaceC277140Amr;
import X.InterfaceC277890Ao4;
import X.InterfaceC278950Apm;
import X.InterfaceC279340AqP;
import X.InterfaceC279390AqU;
import Y.AConsumerS94S0100000_6;
import android.os.BaseBundle;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.feed.FeedExtra;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.feedback.FeedbackCard;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.core.utils.FeedDraw;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.business.depend.rerank.ILiveReRankService;
import com.bytedance.android.livehostapi.business.depend.rerank.IWebcastReRankDelegate;
import com.bytedance.android.livesdk.config.LIVE_FIX_START_ROOM_CONTEXT_ERROR;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.live.data.DrawRoomListModel;
import com.bytedance.android.livesdk.live.feedpersonalized.DrawRoomPersonalizedContext;
import com.bytedance.android.livesdk.live.rerank.LiveInnerReRankUtils;
import com.bytedance.android.livesdk.model.LoadMoreConfig;
import com.bytedance.android.livesdk.utils.landscape.LiveLandscapeSlideConfig;
import com.bytedance.android.livesdk.utils.personalfeed.PersonalizedFeedUtils;
import com.bytedance.android.livesdkapi.depend.log.LiveFeedMainMonitor;
import com.bytedance.android.livesdkapi.depend.model.live.GameCPData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.VerticalTypeInfo;
import com.bytedance.android.livesdkapi.feed.ArgumentsBuilder;
import com.bytedance.android.livesdkapi.feed.ILiveRoomPersonalizedBackup;
import com.bytedance.android.livesdkapi.feed.ILoadMore;
import com.bytedance.android.livesdkapi.feed.IPersonalizedContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS229S0300000_6;
import kotlin.jvm.internal.ALambdaS479S0200000_6;
import kotlin.jvm.internal.ALambdaS57S1000000_6;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public class DrawRoomListProvider extends AbstractC272200Aet implements InterfaceC275820Akj<Integer>, InterfaceC1128504Mu, InterfaceC272870Afy, InterfaceC273300Agf, ILoadMore, InterfaceC277890Ao4, ILiveRoomPersonalizedBackup {
    public static final List<String> x2 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_hot_live_cell", "homepage_follow_live_cell", "homepage_hot_video_head", "homepage_follow_video_head"});
    public String A;
    public final String B;
    public boolean C;
    public FeedExtra C1;
    public boolean D;
    public final CompositeDisposable E;
    public int F;
    public boolean G;
    public String H;
    public int H0;
    public ArrayList<FeedItem> H1;
    public long I;

    /* renamed from: J, reason: collision with root package name */
    public final long f6808J;
    public final String K;
    public final String L;
    public boolean L0;
    public Disposable L1;
    public final String M;
    public final Long N;

    /* renamed from: O, reason: collision with root package name */
    public final String f6809O;
    public final DrawRoomPersonalizedContext P;
    public boolean P0;
    public C279790Ar8 P1;
    public boolean Q;
    public InterfaceC279340AqP R;
    public final Lazy S;
    public final Lazy T;
    public int T1;
    public Pair<List<FeedItem>, FeedExtra> U;
    public final Lazy V;
    public final String V0;
    public boolean V1;
    public final Lazy W;

    /* renamed from: X, reason: collision with root package name */
    public long f6810X;

    /* renamed from: Y, reason: collision with root package name */
    public final boolean f6811Y;
    public C04OV Z;
    public boolean b1;
    public final List<String> b2;
    public final Bundle c;
    public final C275840Akl d;
    public final Room e;
    public C279290AqK f;
    public final boolean g;
    public final C279350AqQ g1;
    public boolean g2;
    public DrawRoomListModel h;
    public final ArrayList<Room> i;
    public final ArrayList<Bundle> j;
    public final ArrayList<FeedItem> k;
    public final List<Long> l;

    /* renamed from: m, reason: collision with root package name */
    public final long f6812m;
    public final HashSet<Long> n;
    public final HashMap<String, HashSet<Long>> o;
    public final HashSet<Long> p;
    public final Map<String, Object> p1;
    public boolean p2;
    public final HashMap<String, HashSet<Long>> q;
    public FeedExtra r;
    public Disposable s;

    /* renamed from: t, reason: collision with root package name */
    public long f6813t;
    public final int u;
    public boolean u1;
    public HashSet<Long> u2;
    public final int v;
    public ILoadMore.ILoadMoreCallback v1;
    public HashSet<Long> v2;
    public String w;
    public final long x;
    public C279300AqL x1;
    public final long y;
    public long y1;
    public final String z;

    @Override // X.AbstractC272200Aet
    public final void LJIJJLI(int i, FeedItem feedItem) {
    }

    @Override // X.AbstractC272200Aet
    public String LJJIJL() {
        return "DrawRoomListProvider";
    }

    @Override // X.AbstractC272200Aet
    public final List<FeedItem> B2() {
        return this.k;
    }

    @Override // X.AbstractC272200Aet
    public final FeedExtra LJJIFFI() {
        return this.r;
    }

    @Override // X.AbstractC272200Aet
    public final List<Room> LJJIIJ() {
        return this.i;
    }

    @Override // X.InterfaceC277890Ao4
    public final String getCurUrl() {
        return this.A;
    }

    @Override // com.bytedance.android.livesdkapi.feed.ILiveRoomPersonalizedBackup
    public final IPersonalizedContext getPersonalizedContext() {
        return this.P;
    }

    @Override // X.InterfaceC277890Ao4
    public final String getRequestFrom() {
        return this.B;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x01f1 A[PHI: r9
      0x01f1: PHI (r9v2 boolean) = (r9v1 boolean), (r9v1 boolean), (r9v5 boolean), (r9v5 boolean), (r9v5 boolean) binds: [B:14:0x0050, B:16:0x0056, B:97:0x01cd, B:99:0x01d2, B:408:0x01f1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x05cb  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x05e0  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0627  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0679  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x06c2  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x06cf  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x06eb  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x06ed  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x07a9  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x07fb  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x0736 A[EDGE_INSN: B:412:0x0736->B:344:0x0736 BREAK  A[LOOP:6: B:123:0x029a->B:188:0x0393], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJLIIIJJIZ(com.bytedance.android.livesdk.live.listprovider.DrawRoomListProvider r28, java.util.List r29, com.bytedance.android.live.base.model.feed.FeedExtra r30, boolean r31, int r32, boolean r33, boolean r34, int r35) {
        /*
            Method dump skipped, instructions count: 2055
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.live.listprovider.DrawRoomListProvider.LJJLIIIJJIZ(com.bytedance.android.livesdk.live.listprovider.DrawRoomListProvider, java.util.List, com.bytedance.android.live.base.model.feed.FeedExtra, boolean, int, boolean, boolean, int):void");
    }

    @Override // X.InterfaceC272870Afy
    public final int LJ() {
        return Math.max(this.T1, 0);
    }

    @Override // X.InterfaceC272740Afl
    public final int size() {
        return this.j.size();
    }

    @Override // X.InterfaceC272870Afy
    public final int LJII() {
        ArrayList<FeedItem> arrayList = this.H1;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // X.InterfaceC277890Ao4
    public final boolean LJIILIIL() {
        FeedExtra feedExtra = this.r;
        if (feedExtra == null || feedExtra.hasMore) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1128504Mu
    public final void LJIIZILJ() {
        this.D = false;
        Disposable disposable = this.s;
        if (disposable != null) {
            disposable.dispose();
        }
        this.s = null;
    }

    @Override // X.AbstractC272200Aet
    public final void LJJ() {
        LoadMoreConfig.INSTANCE.log("delayParseAndDispatch");
        LJJLIIIJILLIZJL(this.U);
    }

    @Override // X.AbstractC272200Aet
    public final void LJJIJIIJIL() {
        this.P0 = true;
        LJJIJ(0);
        this.L0 = false;
    }

    public final C279370AqS LJJJJL() {
        return (C279370AqS) this.S.getValue();
    }

    public static String LJJJJLL() {
        ILiveReRankService reRankWebcastService = ((IHostBusiness) ServiceManager.LJIIJ(IHostBusiness.class)).getReRankWebcastService();
        if (reRankWebcastService != null) {
            return reRankWebcastService.getRecentItems();
        }
        return null;
    }

    @Override // X.AbstractC272200Aet
    public final List<FeedItem> LJJII() {
        if (LiveInnerReRankUtils.LIZIZ()) {
            return this.g1.LIZJ;
        }
        return new ArrayList();
    }

    public final String LJJJJJ() {
        FeedExtra feedExtra = this.r;
        if (feedExtra != null && feedExtra.g != 0) {
            return "loadmore";
        }
        return "refresh";
    }

    public final long LJJJJJL() {
        if (this.k.size() > 1) {
            ArrayList<FeedItem> arrayList = this.k;
            return arrayList.get(arrayList.size() - 1).latestWatchTime;
        }
        return this.x;
    }

    public final String LJJJJIZL() {
        String strRelease = "";
        String string = this.c.getString("extra_enter_source_uniqueid", "");
        StringBuilder sb = StringBuilderCache.get();
        if (!TextUtils.isEmpty(string)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(string);
            sb2.append('_');
            strRelease = StringBuilderCache.release(sb2);
        }
        sb.append(strRelease);
        sb.append("Provider-");
        sb.append(hashCode());
        return StringBuilderCache.release(sb);
    }

    public final int LJJJJLI() {
        ArrayList<Long> arrayList;
        int i = 0;
        while (i < this.i.size() && this.i.get(i).withAggregateColumn) {
            i++;
        }
        if (i == 0) {
            C275840Akl c275840Akl = this.d;
            if (c275840Akl == null || (arrayList = c275840Akl.k) == null) {
                return 0;
            }
            return arrayList.size();
        }
        return i;
    }

    public final String LJJJJZ() {
        StringBuilder sb;
        if (TextUtils.isEmpty(this.B)) {
            sb = StringBuilderCache.get();
        } else {
            sb = StringBuilderCache.get();
            sb.append(this.B);
        }
        sb.append('_');
        sb.append(LJJJJJ());
        return StringBuilderCache.release(sb);
    }

    public final void LJJLIIIJ() {
        String str;
        if (!new SSettingKey<Boolean>() { // from class: X.0AqY
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            if (FeedDraw.needCollectUnRead(this.B)) {
                LJJLJ();
            }
        } else {
            FeedExtra feedExtra = this.r;
            if (feedExtra == null || (str = feedExtra.c) == null || str.length() == 0) {
                return;
            }
            LJJLJ();
        }
    }

    @Override // com.bytedance.android.livesdkapi.feed.ILiveRoomPersonalizedBackup
    public final int getPersonalizedUnreadCount() {
        DrawRoomPersonalizedContext drawRoomPersonalizedContext;
        ArrayList<FeedItem> arrayList;
        FeedItem feedItem;
        DrawRoomPersonalizedContext drawRoomPersonalizedContext2 = this.P;
        int i = 0;
        if (drawRoomPersonalizedContext2 != null && drawRoomPersonalizedContext2.LIZLLL && PersonalizedFeedUtils.isPersonalOpen() && (drawRoomPersonalizedContext = this.P) != null && (arrayList = this.k) != null) {
            long[] jArr = drawRoomPersonalizedContext.LJFF;
            int length = jArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                if (jArr[i2] == 0) {
                    if (i2 >= 0 && i2 < arrayList.size()) {
                        int size = arrayList.size();
                        i = 0;
                        while (i2 < size) {
                            if (i2 != 0 && (feedItem = arrayList.get(i2)) != null && feedItem.contentCategory == 6) {
                                i++;
                            }
                            i2++;
                        }
                        if (i > 0) {
                            drawRoomPersonalizedContext.LIZLLL(drawRoomPersonalizedContext.LJFF);
                        }
                    }
                } else {
                    i2++;
                }
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getPersonalizedUnreadCount, personalizedUnreadCount:");
        sb.append(i);
        PersonalizedFeedUtils.logI("DrawRoomListProvider", StringBuilderCache.release(sb));
        return i;
    }

    @Override // X.AbstractC272200Aet
    public void release() {
        DrawRoomPersonalizedContext drawRoomPersonalizedContext = this.P;
        if (drawRoomPersonalizedContext != null) {
            drawRoomPersonalizedContext.LJI.clear();
            drawRoomPersonalizedContext.LJFF = new long[16];
        }
        this.n.clear();
        this.o.clear();
        this.q.clear();
        this.p.clear();
        this.j.clear();
        this.i.clear();
        this.E.clear();
        this.C = false;
        this.Q = false;
        C279350AqQ c279350AqQ = this.g1;
        c279350AqQ.getClass();
        if (LiveInnerReRankUtils.LIZIZ()) {
            LiveInnerReRankUtils.LIZLLL("LiveInnerHideBucketCache clear ");
            ((ArrayList) c279350AqQ.LIZ).clear();
            ((ArrayList) c279350AqQ.LIZIZ).clear();
            ((ArrayList) c279350AqQ.LIZJ).clear();
        }
    }

    public final void LJJLJ() {
        String strSubstring;
        Observable observableLIZIZ;
        List listLIZ;
        HashMap<String, HashSet<Long>> map = this.o;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, HashSet<Long>> entry : map.entrySet()) {
            entry.getValue().removeAll(this.n);
            if (entry.getValue().size() > 0) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            try {
                strSubstring = ((String) entry2.getKey()).substring(0, StringsKt__StringsKt.lastIndexOf$default((CharSequence) entry2.getKey(), "_", 0, false, 6, (Object) null));
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.l.lis3.dra9", "upunreait", "java/lang/Exception", ProfileManager.VERSION);
                strSubstring = (String) entry2.getKey();
            }
            if (this.h == null) {
                this.h = new DrawRoomListModel();
            }
            ArrayList arrayList = new ArrayList((Collection) entry2.getValue());
            if (LiveInnerReRankUtils.LIZJ() > 0) {
                C279350AqQ c279350AqQ = this.g1;
                c279350AqQ.getClass();
                if (LiveInnerReRankUtils.LIZJ() > 0 && strSubstring != null) {
                    FeedExtra feedExtra = c279350AqQ.LIZLLL;
                    String str = null;
                    if (feedExtra != null) {
                        str = feedExtra.c;
                    }
                    if (Intrinsics.areEqual(strSubstring, str) && (listLIZ = C279350AqQ.LIZ(c279350AqQ)) != null && (!listLIZ.isEmpty())) {
                        arrayList.addAll(listLIZ);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("packIfInvalidHideBucketGids ");
                        sb.append(listLIZ);
                        sb.append(' ');
                        LiveInnerReRankUtils.LIZLLL(StringBuilderCache.release(sb));
                    }
                }
            }
            if (this.h != null && (observableLIZIZ = DrawRoomListModel.LIZIZ(this.f6813t, arrayList, this.w, strSubstring)) != null) {
                observableLIZIZ.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS57S1000000_6(strSubstring, 11), 399), new AConsumerS94S0100000_6((Function1) AFLambdaS356S0000000_4.get$arr$(111), 399));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0088  */
    @Override // X.InterfaceC272870Afy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILLIIL() {
        /*
            Method dump skipped, instructions count: 531
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.live.listprovider.DrawRoomListProvider.LJIILLIIL():void");
    }

    @Override // X.InterfaceC277890Ao4
    public final void LIZIZ(C277870Ao2 c277870Ao2) {
        this.R = c277870Ao2;
    }

    @Override // X.InterfaceC273300Agf
    public final void LJIIL(boolean z) {
        this.u1 = z;
    }

    @Override // X.AbstractC272200Aet
    public final void LJIL(C04OV c04ov) {
        this.Z = c04ov;
    }

    @Override // X.InterfaceC277890Ao4
    public final void LJFF(int i) {
        LJJIJ(i);
        this.b1 = true;
    }

    @Override // X.InterfaceC277890Ao4
    public final void LJIIIIZZ(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.A = url;
    }

    @Override // X.InterfaceC273300Agf
    public final void LJIILJJIL(C279300AqL retryConfig) {
        Intrinsics.checkNotNullParameter(retryConfig, "retryConfig");
        this.x1 = retryConfig;
    }

    public final void LJJLIIJ(FeedExtra feedExtra) {
        C275840Akl c275840Akl;
        if (feedExtra != null && (c275840Akl = this.d) != null) {
            c275840Akl.s = feedExtra;
        }
        this.r = feedExtra;
    }

    @Override // com.bytedance.android.livesdkapi.feed.ILoadMore
    public final void setLoadMoreCallback(ILoadMore.ILoadMoreCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.v1 == null) {
            this.v1 = callback;
        }
    }

    @Override // X.AbstractC272200Aet, X.InterfaceC272740Afl
    public final FeedItem LJIJI(int i) {
        if (i >= 0 && i < this.k.size()) {
            return this.k.get(i);
        }
        return null;
    }

    public final boolean LJJJI(FeedExtra feedExtra) {
        boolean z = false;
        if (C277830Any.LIZIZ(this.V0)) {
            if (!this.b1 || feedExtra == null || feedExtra.hasMore) {
                return true;
            }
            return false;
        }
        if (feedExtra != null && !feedExtra.hasMore) {
            z = true;
        }
        return !z;
    }

    public final boolean LJJJZ(int i) {
        String string;
        BaseBundle baseBundle = (BaseBundle) CollectionsKt___CollectionsKt.getOrNull(this.j, i);
        if (baseBundle != null && (string = baseBundle.getString("live.intent.extra.LIVE_FOLLOW_RECOMMEND_UNREAD_EXTRA", "")) != null) {
            return C277830Any.LJ(string);
        }
        return false;
    }

    public final boolean LJJL(int i) {
        ArrayList<Room> arrayList;
        FeedExtra feedExtra = this.r;
        if ((feedExtra == null || !feedExtra.hasMore) && !this.C && (arrayList = this.i) != null && arrayList.size() - 1 == i) {
            return true;
        }
        return false;
    }

    public final void LJJLIIIIJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Draw：");
        sb.append(str);
        C279780Ar7.LIZJ(StringBuilderCache.release(sb), "LiveLandScapeSlideExtUtil");
    }

    @Override // X.InterfaceC277890Ao4
    public final void LIZJ(int i) {
        if (PersonalizedFeedUtils.enableWillShow()) {
            DrawRoomPersonalizedContext drawRoomPersonalizedContext = this.P;
            if (drawRoomPersonalizedContext != null) {
                drawRoomPersonalizedContext.onItemShow(i);
            }
            String strValueOf = String.valueOf(this.f6813t);
            String strLJJJJIZL = LJJJJIZL();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("pos = ");
            sb.append(i);
            sb.append(", ");
            LiveFeedMainMonitor.printFeedLog("inder_draw", "onRoomWillShow", strValueOf, "", strLJJJJIZL, StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC272740Afl
    public final Bundle LJIIJJI(int i) {
        if (((Boolean) this.W.getValue()).booleanValue()) {
            if (i < this.j.size() && i >= 0) {
                Bundle bundle = this.j.get(i);
                Intrinsics.checkNotNull(bundle);
                return bundle;
            }
            return new Bundle();
        }
        Bundle bundle2 = this.j.get(i);
        Intrinsics.checkNotNullExpressionValue(bundle2, "get(...)");
        return bundle2;
    }

    @Override // X.AbstractC272200Aet
    public final void LJJIZ(long j) {
        ArrayList<Room> arrayList;
        FeedExtra feedExtra;
        if (!this.C && (arrayList = this.i) != null && arrayList.size() == 1 && (feedExtra = this.r) != null && !feedExtra.hasMore) {
            return;
        }
        LJJJIL(j, new ALambdaS837S0100000_6(this, 221));
    }

    public final void LJJLIIIJLLLLLLLZ(Bundle bundle) {
        boolean z = this.G;
        if (z && bundle != null) {
            bundle.putBoolean("live.intent.extra.FROM_NEW_STYLE", z);
            bundle.putString("enter_from_live_source", this.H);
            bundle.putString("live.intent.extra.FEED_URL", this.A);
            bundle.putString("live.intent.extra.WINDOW_MODE", "full_screen");
        }
    }

    public static void LJJJLIIL(FeedItem feedItem) {
        Room room;
        int i = feedItem.type;
        if (i == 1 || i == 2 || i == -1) {
            C0B2E c0b2e = feedItem.item;
            if (!(c0b2e instanceof Room) || (room = (Room) c0b2e) == null) {
                return;
            }
            room.setLog_pb(feedItem.logPb);
            User owner = room.getOwner();
            if (owner != null) {
                owner.setLogPb(feedItem.logPb);
            }
            room.setRequestId(feedItem.resId);
            room.isFromRecommendCard = feedItem.isRecommendCard;
            room.liveReason = feedItem.liveReason;
            room.liveRecommendInfo = feedItem.liveRecommendInfo;
            room.adRawString = feedItem.adRawString;
            C278970Apo c278970Apo = C278970Apo.LIZIZ;
            if (c278970Apo == null) {
                c278970Apo = new C278970Apo();
            }
            if (C278970Apo.LIZIZ == null) {
                C278970Apo.LIZIZ = c278970Apo;
            }
            c278970Apo.LIZ(feedItem.type, room.getId());
        }
    }

    @Override // X.InterfaceC272740Afl
    public final int LJIIIZ(Bundle bundle) {
        String string;
        if (LIVE_FIX_START_ROOM_CONTEXT_ERROR.INSTANCE.getValue().booleanValue()) {
            if (bundle != null && (string = bundle.getString("live.intent.extra.EXTRA_ROOM_UNIQUE_KEY")) != null && !StringsKt__StringsKt.isBlank(string)) {
                int size = this.j.size();
                for (int i = 0; i < size; i++) {
                    Bundle bundle2 = this.j.get(i);
                    if (Intrinsics.areEqual(bundle2.getString("live.intent.extra.EXTRA_ROOM_UNIQUE_KEY"), string) && bundle2 != null) {
                        return i;
                    }
                }
            }
            if (new SSettingKey<Boolean>() { // from class: X.0Aqa
                {
                    Boolean bool = Boolean.FALSE;
                }
            }.getValue().booleanValue()) {
                return -1;
            }
        }
        long j = -1;
        if (bundle != null) {
            j = bundle.getLong("live.intent.extra.ROOM_ID", -1L);
        }
        int size2 = this.j.size();
        for (int i2 = 0; i2 < size2; i2++) {
            Bundle bundle3 = this.j.get(i2);
            if (bundle3.getLong("live.intent.extra.ROOM_ID", 0L) == j && bundle3 != null) {
                return i2;
            }
        }
        return -1;
    }

    @Override // X.AbstractC272200Aet
    public final void LJJIL(FeedItem feedItem) {
        Long lValueOf;
        if (feedItem == null) {
            return;
        }
        String strValueOf = String.valueOf(this.f6813t);
        String strLJJJJIZL = LJJJJIZL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("room_id=");
        Room room = feedItem.getRoom();
        if (room != null) {
            lValueOf = Long.valueOf(room.getRoomId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        LiveFeedMainMonitor.printFeedLog("inder_draw", "removeFeedItem", strValueOf, "", strLJJJJIZL, StringBuilderCache.release(sb));
        Iterator<FeedItem> it = this.k.iterator();
        int i = 0;
        while (it.hasNext()) {
            FeedItem next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (C915430Zow.LIZJ(next, feedItem)) {
                if (i >= 0 && i < this.k.size()) {
                    this.k.remove(i);
                    this.i.remove(i);
                    this.j.remove(i);
                    LJJI();
                    return;
                }
                return;
            }
            i = i2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f9  */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    @Override // X.AbstractC272200Aet
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJIL(java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 251
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.live.listprovider.DrawRoomListProvider.LJJIJIL(java.lang.String):void");
    }

    @Override // X.AbstractC272200Aet
    public final void LJJIJLIJ(FeedItem feedItem) {
        Long lValueOf;
        if (feedItem == null) {
            return;
        }
        String strValueOf = String.valueOf(this.f6813t);
        String strLJJJJIZL = LJJJJIZL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("feedItem->roomId：");
        Room room = feedItem.getRoom();
        if (room != null) {
            lValueOf = Long.valueOf(room.getRoomId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        LiveFeedMainMonitor.printFeedLog("inder_draw", "removeAntiItem", strValueOf, "", strLJJJJIZL, StringBuilderCache.release(sb));
        Iterator<Room> it = this.i.iterator();
        int i = -1;
        int i2 = 0;
        while (it.hasNext()) {
            Room next = it.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (feedItem.getRoom().getId() == next.getId()) {
                i = i2;
            }
            i2 = i3;
        }
        if (i >= 0 && i <= this.k.size()) {
            this.i.remove(i);
            this.k.remove(i);
            this.j.remove(i);
            LJJI();
        }
    }

    public final boolean LJJJJI(long j) {
        FeedItem feedItemPrevious;
        List<String> listLIZIZ;
        long jLIZ = C275670AkU.LIZ.getValue().LIZ();
        ArrayList<FeedItem> arrayList = this.k;
        ListIterator<FeedItem> listIterator = arrayList.listIterator(arrayList.size());
        while (true) {
            if (listIterator.hasPrevious()) {
                feedItemPrevious = listIterator.previous();
                FeedItem feedItem = feedItemPrevious;
                Room room = feedItem.getRoom();
                if (room != null && room.getRoomId() == j && feedItem.lastPlayTime >= 0) {
                    break;
                }
            } else {
                feedItemPrevious = null;
                break;
            }
        }
        FeedItem feedItem2 = feedItemPrevious;
        if (feedItem2 == null) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("roomid = ");
        sb.append(j);
        sb.append("  checkTime =  ");
        long j2 = 1000 * jLIZ;
        sb.append(j2);
        sb.append("  curTime =  ");
        sb.append(jCurrentTimeMillis);
        sb.append("   enterSource = ");
        sb.append(this.K);
        ALogger.i("DrawRoomListDuplicateOpt", StringBuilderCache.release(sb));
        if (jLIZ > 0 && (listLIZIZ = C275670AkU.LIZ.getValue().LIZIZ()) != null && listLIZIZ.contains(this.K)) {
            long j3 = feedItem2.lastPlayTime;
            if (j3 == 0 || jCurrentTimeMillis - j3 < j2) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("roomid = ");
                sb2.append(j);
                sb2.append("  过滤新直播间");
                ALogger.i("DrawRoomListDuplicateOpt", StringBuilderCache.release(sb2));
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LJJJLZIJ(Pair<List<FeedItem>, FeedExtra> pair) {
        boolean z;
        Collection collection;
        FeedExtra feedExtra;
        String str;
        long roomId;
        Room room;
        Collection collection2;
        PersonalizedFeedUtils.logI("DrawRoomListProvider", "insertCacheRoomList response");
        DrawRoomPersonalizedContext drawRoomPersonalizedContext = this.P;
        int size = 0;
        if (drawRoomPersonalizedContext != null && drawRoomPersonalizedContext.LJ <= PersonalizedFeedUtils.personalizedLoadMoreCount()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (pair.second != null && (collection2 = (Collection) pair.first) != null && !collection2.isEmpty()) {
                PersonalizedFeedUtils.logI("DrawRoomListProvider", "insertCacheRoomList parseRoomStart");
                DrawRoomPersonalizedContext drawRoomPersonalizedContext2 = this.P;
                if (drawRoomPersonalizedContext2 != null) {
                    drawRoomPersonalizedContext2.LIZLLL = true;
                }
                Object first = pair.first;
                Intrinsics.checkNotNullExpressionValue(first, "first");
                Object second = pair.second;
                Intrinsics.checkNotNullExpressionValue(second, "second");
                LJJLIIIJJIZ(this, (List) first, (FeedExtra) second, true, 0, false, true, 24);
                LJJI();
                ILoadMore.ILoadMoreCallback iLoadMoreCallback = this.v1;
                if (iLoadMoreCallback != null) {
                    List list = (List) pair.first;
                    if (list != null) {
                        size = list.size();
                    }
                    iLoadMoreCallback.LIZ(size, LJJJI((FeedExtra) pair.second), true);
                }
                PersonalizedFeedUtils.logI("DrawRoomListProvider", "insertCacheRoomList success");
                return;
            }
            PersonalizedFeedUtils.logE("DrawRoomListProvider", "insertCacheRoomList response failed, data is empty");
            return;
        }
        if (pair.second != null && (collection = (Collection) pair.first) != null && !collection.isEmpty() && (feedExtra = (FeedExtra) pair.second) != null && (str = feedExtra.c) != null && str.length() != 0) {
            HashSet hashSet = new HashSet();
            Object first2 = pair.first;
            Intrinsics.checkNotNullExpressionValue(first2, "first");
            Iterable<FeedItem> iterable = (Iterable) first2;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
            for (FeedItem feedItem : iterable) {
                if (feedItem != null && (room = feedItem.getRoom()) != null) {
                    roomId = room.getRoomId();
                } else {
                    roomId = 0;
                }
                arrayList.add(Long.valueOf(roomId));
            }
            hashSet.addAll(arrayList);
            DrawRoomPersonalizedContext drawRoomPersonalizedContext3 = this.P;
            if (drawRoomPersonalizedContext3 != null) {
                drawRoomPersonalizedContext3.LJI(str, new ArrayList<>(hashSet));
            }
            PersonalizedFeedUtils.logI("DrawRoomListProvider", "insertCacheRoomList only report");
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        PersonalizedFeedUtils.logE("DrawRoomListProvider", "insertCacheRoomList only report, data is empty");
    }

    public final boolean LJJLI(long j) {
        boolean z;
        int iIntValue;
        int size = this.i.size();
        if (new SSettingKey<Boolean>() { // from class: X.0Aqb
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue() && size >= 2) {
            try {
                Integer value = C279400AqV.LIZ.getValue();
                if (!this.g2 && LiveLandscapeSlideConfig.optDuplicate()) {
                    z = true;
                } else {
                    z = false;
                }
                if ((this.P1 == null || !z) && size > value.intValue()) {
                    Intrinsics.checkNotNull(value);
                    iIntValue = size - value.intValue();
                } else {
                    iIntValue = 0;
                }
                int i = size - 1;
                if (iIntValue <= i) {
                    while (true) {
                        Room room = this.i.get(i);
                        if (room != null && j == room.getRoomId()) {
                            ALogger.i("DrawRoomListDuplicateOpt", "连续 " + value + "个直播间内出现相同直播间 roomid =  " + j);
                            return true;
                        }
                        if (i == iIntValue) {
                            break;
                        }
                        i--;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.l.lis3.dra9", "isremdupro", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("DrawRoomListDuplicateOpt", "Remove repeat continuously room " + j + " exception");
            }
        }
        return false;
    }

    public final void LJJLIIIJILLIZJL(Pair<List<FeedItem>, FeedExtra> pair) {
        IWebcastReRankDelegate delegate;
        int size;
        int i;
        if (pair == null) {
            return;
        }
        LoadMoreConfig.INSTANCE.log("parseAndDispatch");
        Object first = pair.first;
        Intrinsics.checkNotNullExpressionValue(first, "first");
        Object second = pair.second;
        Intrinsics.checkNotNullExpressionValue(second, "second");
        LJJLIIIJJIZ(this, (List) first, (FeedExtra) second, true, 0, false, false, 56);
        int iLIZIZ = ((C279530Aqi) this.V.getValue()).LIZIZ();
        if (((C279530Aqi) this.V.getValue()).LIZ() && this.i.size() > iLIZIZ && iLIZIZ > 0 && (i = this.H0) < (size = this.i.size() - iLIZIZ)) {
            for (i = this.H0; i < size; i++) {
                if (this.i.size() > i && this.k.size() > i) {
                    Room room = this.i.get(i);
                    Intrinsics.checkNotNullExpressionValue(room, "get(...)");
                    Room room2 = room;
                    FeedItem feedItem = this.k.get(i);
                    Intrinsics.checkNotNullExpressionValue(feedItem, "get(...)");
                    FeedItem feedItem2 = feedItem;
                    Room room3 = new Room();
                    room3.setId(room2.getRoomId());
                    room3.setUserCount(room2.getUserCount());
                    room3.setIdStr(room2.getIdStr());
                    room3.liveReason = room2.liveReason;
                    room3.itemExplicitInfo = room2.itemExplicitInfo;
                    room3.withAggregateColumn = room2.withAggregateColumn;
                    room3.mVerticalTypeInfo = room2.mVerticalTypeInfo;
                    room3.isSimilarRoom = room2.isSimilarRoom;
                    User user = new User();
                    user.setIdString(room2.getOwnerUserIdString());
                    room3.setOwner(user);
                    this.i.set(i, room3);
                    ArrayList<FeedItem> arrayList = this.k;
                    FeedItem feedItem3 = new FeedItem();
                    feedItem3.setRoom(room3);
                    feedItem3.isPseudoLiving = feedItem2.isPseudoLiving;
                    feedItem3.contentCategory = feedItem2.contentCategory;
                    arrayList.set(i, feedItem3);
                }
            }
            this.H0 = size;
        }
        LJJI();
        ILiveReRankService reRankWebcastService = ((IHostBusiness) ServiceManager.LJIIJ(IHostBusiness.class)).getReRankWebcastService();
        if (reRankWebcastService != null && (delegate = reRankWebcastService.getDelegate()) != null) {
            delegate.onLoadMore();
        }
        this.C = false;
        this.I++;
        DrawRoomPersonalizedContext drawRoomPersonalizedContext = this.P;
        if (drawRoomPersonalizedContext != null) {
            drawRoomPersonalizedContext.LJ++;
        }
        this.U = null;
    }

    public final void LJJLIIIJJI(Room room) {
        Room room2;
        C275840Akl c275840Akl;
        List<Room> list;
        FeedbackCard feedbackCard;
        if (room == null) {
            return;
        }
        FeedItem feedItem = new FeedItem();
        feedItem.setRoom(room);
        Room room3 = feedItem.getRoom();
        if (room3 != null && (feedbackCard = room3.mFeedbackCard) != null) {
            feedbackCard.feedbackType = feedbackCard.inflowFeedbackType;
        }
        FeedbackCard feedbackCard2 = feedItem.feedbackCard;
        if (feedbackCard2 != null) {
            feedbackCard2.feedbackType = feedbackCard2.inflowFeedbackType;
        }
        if (feedItem.item == null) {
            try {
                feedItem.item = feedItem.getRoom();
                LJJJLIIL(feedItem);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.l.lis3.dra9", "paro", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        C0B2E c0b2e = feedItem.item;
        if ((c0b2e instanceof Room) && (room2 = (Room) c0b2e) != null && !LJJLI(room2.getRoomId()) && !LJJJJI(room2.getRoomId())) {
            this.g1.LIZIZ(room2.getRoomId());
            C04OV c04ov = this.Z;
            if (c04ov != null && c04ov.LIZJ) {
                feedItem.replaceExtra = c04ov;
            }
            room2.isFromRecommendCard = feedItem.isRecommendCard;
            room2.liveReason = feedItem.liveReason;
            if (room2.withAggregateColumn && (c275840Akl = this.d) != null && c275840Akl.e) {
                Map<Long, VerticalTypeInfo> map = c275840Akl.j;
                if (map != null) {
                    Long lValueOf = Long.valueOf(room2.getId());
                    VerticalTypeInfo verticalTypeInfo = new VerticalTypeInfo();
                    verticalTypeInfo.name = this.c.getString("aggregate_column_title");
                    map.put(lValueOf, verticalTypeInfo);
                }
                C275840Akl c275840Akl2 = this.d;
                if (c275840Akl2 != null && (list = c275840Akl2.l) != null) {
                    ((ArrayList) list).add(room2);
                }
            }
            C275840Akl c275840Akl3 = this.d;
            if (c275840Akl3 != null && c275840Akl3.f && c275840Akl3.o) {
                ArrayList<Long> arrayList = c275840Akl3.k;
                if (arrayList != null) {
                    arrayList.add(Long.valueOf(room2.getId()));
                }
                room2.isSimilarRoom = true;
            }
            Bundle bundleLIZJ = ArgumentsBuilder.LIZJ(room2);
            Intrinsics.checkNotNull(bundleLIZJ);
            LJJLIIIJLLLLLLLZ(bundleLIZJ);
            bundleLIZJ.putString("enter_from_user_id", feedItem.getRoom().getOwnerUserIdString());
            if (feedItem.isPseudoLiving) {
                bundleLIZJ.putBoolean("live.intent.extra.IS_PSEUDO_LIVING", true);
            }
            LJJLIIIJLJLI(bundleLIZJ, room2);
            LJJJJZI(bundleLIZJ, room2);
            if (this.f6811Y) {
                bundleLIZJ.putBoolean("live.intent.extra.is_multi_tab_container", true);
            }
            bundleLIZJ.putString("extra_content_category", String.valueOf(feedItem.contentCategory));
            if (LiveFlavorUtils.isDouyin) {
                C279770Ar6.LIZ(bundleLIZJ, feedItem);
            }
            if (feedItem.isAd) {
                if (!((ArrayList) this.l).contains(Long.valueOf(room2.getRoomId()))) {
                    ((ArrayList) this.l).add(Long.valueOf(room2.getRoomId()));
                } else {
                    return;
                }
            }
            this.i.add(room2);
            this.j.add(bundleLIZJ);
            this.k.add(feedItem);
        }
    }

    public final void LJJLIL(Set<Long> outSet) {
        String strSubstring;
        Intrinsics.checkNotNullParameter(outSet, "outSet");
        if (C1125504Lq.LIZ.getValue().booleanValue()) {
            HashMap<String, HashSet<Long>> map = this.q;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, HashSet<Long>> entry : map.entrySet()) {
                entry.getValue().removeAll(this.n);
                if (entry.getValue().size() > 0) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                try {
                    strSubstring = ((String) entry2.getKey()).substring(0, StringsKt__StringsKt.lastIndexOf$default((CharSequence) entry2.getKey(), "_", 0, false, 6, (Object) null));
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.l.lis3.dra9", "trupunrrobpul", "java/lang/Exception", ProfileManager.VERSION);
                    strSubstring = (String) entry2.getKey();
                }
                if (this.h == null) {
                    this.h = new DrawRoomListModel();
                }
                this.p.addAll((Collection) entry2.getValue());
                outSet.addAll((Collection) entry2.getValue());
                if (this.h != null) {
                    Observable observableLIZIZ = DrawRoomListModel.LIZIZ(this.f6813t, new ArrayList((Collection) entry2.getValue()), this.w, strSubstring);
                    if (observableLIZIZ != null) {
                        observableLIZIZ.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS57S1000000_6(strSubstring, 10), 399), new AConsumerS94S0100000_6((Function1) AFLambdaS356S0000000_4.get$arr$(110), 399));
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:125:0x00a0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ab  */
    @Override // X.InterfaceC272870Afy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(int r33) {
        /*
            Method dump skipped, instructions count: 844
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.live.listprovider.DrawRoomListProvider.LIZ(int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:190:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0407  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0444  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0529  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0535 A[PHI: r12
      0x0535: PHI (r12v1 boolean) = (r12v0 boolean), (r12v4 boolean), (r12v4 boolean) binds: [B:224:0x0531, B:184:0x03ca, B:186:0x03d8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:236:0x052d A[EDGE_INSN: B:236:0x052d->B:222:0x052d BREAK  A[LOOP:0: B:192:0x0401->B:240:0x0401], SYNTHETIC] */
    @Override // X.AbstractC272200Aet
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJ(int r40) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 1358
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.live.listprovider.DrawRoomListProvider.LJJIJ(int):void");
    }

    public final void LJJLIIIJLJLI(Bundle bundle, Room room) {
        String string;
        Long promoteInstanceId;
        if (C1130604Np.LIZ.getValue().booleanValue()) {
            GameCPData gameCPData = room.gameCPData;
            if (gameCPData == null || (promoteInstanceId = gameCPData.getPromoteInstanceId()) == null || (string = promoteInstanceId.toString()) == null) {
                string = "";
            }
            bundle.putString("promote_instance_id", string);
        }
    }

    public static void LJJJJZI(Bundle bundle, Room room) {
        try {
            String str = room.itemExplicitInfo;
            String str2 = null;
            if (!C274870AjC.LIZJ(str)) {
                str = null;
            }
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("qpon_token");
            if (!C274870AjC.LIZJ(strOptString)) {
                strOptString = null;
            }
            bundle.putString("qpon_token", strOptString);
            String strOptString2 = jSONObject.optString("qpon_biz_tag");
            if (C274870AjC.LIZJ(strOptString2)) {
                str2 = strOptString2;
            }
            bundle.putString("qpon_biz_tag", str2);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.l.lis3.dra9", "hinnflo1qcpx", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // X.InterfaceC272870Afy
    public final void LIZLLL(int i, C279790Ar8 context) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.b2.contains(this.K) && !LJJJZ(i)) {
            z = true;
        } else {
            z = false;
        }
        this.g2 = z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initLand index: ");
        sb.append(i);
        sb.append(" list: ");
        sb.append(C279780Ar7.LJ(this.i, i, new DrawRoomListProvider$initLand$1(this)));
        LJJLIIIIJ(StringBuilderCache.release(sb));
        if (!this.g2) {
            this.y1 = this.I;
            this.C1 = this.r;
            this.I = 0L;
            LJJLIIJ(null);
        } else {
            this.u2 = new HashSet<>();
            this.v2 = new HashSet<>();
        }
        this.P1 = context;
        this.H1 = new ArrayList<>();
        this.T1 = i;
        LIZ(i);
    }

    public final void LJJJLL(Bundle bundle, Room room) {
        ArrayList<Long> arrayList;
        List<Room> list;
        List<Room> list2;
        Map<Long, VerticalTypeInfo> map;
        if (bundle != null) {
            if (bundle.getBoolean("open_merge_drawer", false)) {
                room.withAggregateColumn = true;
                VerticalTypeInfo verticalTypeInfo = new VerticalTypeInfo();
                verticalTypeInfo.name = bundle.getString("aggregate_column_title");
                C275840Akl c275840Akl = this.d;
                if (c275840Akl != null && (map = c275840Akl.j) != null) {
                    map.put(Long.valueOf(room.getId()), verticalTypeInfo);
                }
                room.mVerticalTypeInfo = verticalTypeInfo;
                C275840Akl c275840Akl2 = this.d;
                if (c275840Akl2 != null && (list2 = c275840Akl2.l) != null) {
                    list2.clear();
                }
                C275840Akl c275840Akl3 = this.d;
                if (c275840Akl3 != null && (list = c275840Akl3.l) != null) {
                    list.add(room);
                }
            }
            if (bundle.getLong("similar_room_id", 0L) == 0) {
                return;
            }
        }
        C275840Akl c275840Akl4 = this.d;
        if (c275840Akl4 != null && (arrayList = c275840Akl4.k) != null) {
            arrayList.add(Long.valueOf(room.getId()));
        }
        room.isSimilarRoom = true;
    }

    @Override // X.InterfaceC277890Ao4
    public final void LJI(int i, long j) {
        boolean z;
        int i2;
        HashSet<Long> hashSet;
        this.n.add(Long.valueOf(j));
        if (i >= 0 && i < this.k.size()) {
            z = this.k.get(i).isHideBucketItem;
        } else {
            z = false;
        }
        if (i >= 0 && i < this.k.size()) {
            i2 = this.k.get(i).contentCategory;
        } else {
            i2 = -1;
        }
        DrawRoomPersonalizedContext drawRoomPersonalizedContext = this.P;
        if (drawRoomPersonalizedContext != null) {
            drawRoomPersonalizedContext.onItemShow(i);
        }
        if (this.g2 && (hashSet = this.v2) != null) {
            hashSet.add(Long.valueOf(j));
        }
        String strValueOf = String.valueOf(this.f6813t);
        String strLJJJJIZL = LJJJJIZL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("roomId=");
        sb.append(j);
        sb.append(" is showing;pos=");
        sb.append(i);
        sb.append(", contentCategory:");
        sb.append(i2);
        sb.append(",isHideBucket =  ");
        sb.append(z);
        LiveFeedMainMonitor.printFeedLog("inder_draw", "onRoomShow", strValueOf, "", strLJJJJIZL, StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC275820Akj
    public final void LJIJ(InterfaceC278950Apm<Integer> callback, InterfaceC277140Amr interfaceC277140Amr) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ALogger.i("DrawRoomListProvider", "start pull to refresh");
        if (this.h == null) {
            this.h = new DrawRoomListModel();
        }
        interfaceC277140Amr.LIZIZ();
        HashMap<String, Object> map = new HashMap<>();
        long j = 0;
        map.put("room_offset", 0L);
        String strLIZIZ = C274870AjC.LIZIZ(this.N, null, -1, this.c);
        if (strLIZIZ != null) {
            map.put("sort_info", strLIZIZ);
        }
        String strLIZ = C274870AjC.LIZ(this.f6809O);
        if (strLIZ != null) {
            map.put("sati_info", strLIZ);
        }
        Long lValueOf = Long.valueOf(LJJJJJL());
        if (lValueOf.longValue() != 0) {
            map.put("latest_watch_time", Long.valueOf(lValueOf.longValue()));
        }
        FeedExtra feedExtra = this.r;
        if (feedExtra != null) {
            Boolean boolValueOf = Boolean.valueOf(feedExtra.q);
            if (boolValueOf.booleanValue()) {
                boolValueOf.booleanValue();
                map.put("content_category", 4);
            }
        }
        long j2 = this.f6808J;
        if (j2 > 0) {
            map.put("trigger_product_id", Long.valueOf(j2));
            map.put("related_gid", Long.valueOf(this.f6813t));
        }
        if (C278020AoH.LJIILL().LJIIIIZZ > 0) {
            map.put("trigger_stay_duration", Long.valueOf(C278020AoH.LJIILL().LJIIIIZZ));
        }
        String strLJJJJLL = LJJJJLL();
        if (strLJJJJLL != null) {
            map.put("recent_items", strLJJJJLL);
        }
        this.I = 0L;
        if (C278840Apb.LIZ.getValue().intValue() > 0) {
            map.put("viewed_history", C905203Yx.LIZ());
        }
        map.put("action_type", "pull_refresh");
        FeedExtra feedExtra2 = this.r;
        if (feedExtra2 != null) {
            j = feedExtra2.f5560m;
        }
        map.put("offset", Long.valueOf(j));
        String str = this.L;
        if (str != null) {
            map.put("content_category", str);
        }
        String str2 = this.M;
        if (str2 != null) {
            map.put("similar_anchor_id", str2);
        }
        DrawRoomListModel drawRoomListModel = this.h;
        if (drawRoomListModel != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.B);
            sb.append("_pull_refresh");
            Observable<Pair<List<FeedItem>, FeedExtra>> observableLJI = drawRoomListModel.LJI(0L, StringBuilderCache.release(sb), this.f6813t, this.w, this.A, null, map, this.y, this.z, this.f6812m, this.u, null, false, false);
            if (observableLJI != null) {
                LJJJJL().LJIIZILJ();
                this.E.add(observableLJI.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS229S0300000_6(this, (DrawRoomListProvider) callback, (InterfaceC278950Apm<Integer>) interfaceC277140Amr, (InterfaceC277140Amr) 17), 399), new AConsumerS94S0100000_6((Function1) new ALambdaS479S0200000_6(this, (DrawRoomListProvider) callback, (InterfaceC278950Apm<Integer>) 69), 399)));
            }
        }
    }

    public final void LJJJIL(long j, Function0<Unit> function0) {
        ArrayList<Bundle> arrayList;
        ArrayList<FeedItem> arrayList2;
        FeedbackCard feedbackCard;
        Long l;
        ArrayList<Long> arrayList3;
        ArrayList<Room> arrayList4 = this.i;
        if (arrayList4 != null && !arrayList4.isEmpty() && (arrayList = this.j) != null && !arrayList.isEmpty() && (arrayList2 = this.k) != null && !arrayList2.isEmpty()) {
            String strValueOf = String.valueOf(this.f6813t);
            String strLJJJJIZL = LJJJJIZL();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("room:");
            sb.append(j);
            LiveFeedMainMonitor.printFeedLog("inder_draw", "doRemoveRoom", strValueOf, "", strLJJJJIZL, StringBuilderCache.release(sb));
            int size = this.i.size();
            for (int i = 0; i < size; i++) {
                if (this.i.get(i).getId() == j) {
                    if (this.j.size() > i) {
                        this.j.remove(i);
                    }
                    if (this.i.size() > i) {
                        this.i.remove(i);
                    }
                    if (this.k.size() > i) {
                        this.k.remove(i);
                    }
                    C275840Akl c275840Akl = this.d;
                    if (c275840Akl != null && (arrayList3 = c275840Akl.k) != null) {
                        arrayList3.remove(Long.valueOf(j));
                    }
                    if (this.k.size() > i && (feedbackCard = this.k.get(i).feedbackCard) != null && (l = feedbackCard.roomId) != null && l.longValue() == j) {
                        this.k.remove(i);
                        if (this.i.size() > i) {
                            this.i.remove(i);
                        }
                        if (this.j.size() > i) {
                            this.j.remove(i);
                        }
                    }
                    ArrayList<FeedItem> arrayList5 = this.H1;
                    if (arrayList5 != null) {
                        int i2 = this.T1;
                        int i3 = -1;
                        if (i <= i2 && i2 > 0) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("doRemoveRoom: index degrade ");
                            sb2.append(this.T1);
                            LJJLIIIIJ(StringBuilderCache.release(sb2));
                            this.T1--;
                        }
                        Iterator<FeedItem> it = arrayList5.iterator();
                        int i4 = 0;
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            if (it.next().getRoom().getRoomId() == j) {
                                i3 = i4;
                                break;
                            }
                            i4++;
                        }
                        Integer numValueOf = Integer.valueOf(i3);
                        if (numValueOf.intValue() >= 0) {
                            arrayList5.remove(numValueOf.intValue());
                        }
                    }
                    function0.invoke();
                    return;
                }
            }
        }
    }

    @Override // X.InterfaceC1128504Mu
    public final void LJIIJ(final int i, final int i2) {
        Observable<Pair<List<FeedItem>, FeedExtra>> observableSubscribeOn;
        Observable<Pair<List<FeedItem>, FeedExtra>> observableObserveOn;
        int i3;
        long j = 0;
        if (this.f6813t <= 0) {
            return;
        }
        C275840Akl c275840Akl = this.d;
        if (c275840Akl != null && c275840Akl.e) {
            return;
        }
        FeedExtra feedExtra = this.r;
        if (feedExtra != null && !feedExtra.hasMore) {
            return;
        }
        if (this.h == null) {
            this.h = new DrawRoomListModel();
        }
        if (this.D) {
            return;
        }
        this.D = true;
        HashMap<String, Object> map = new HashMap<>();
        map.put("room_offset", Long.valueOf(this.I));
        long j2 = this.f6808J;
        if (j2 > 0) {
            map.put("trigger_product_id", Long.valueOf(j2));
            map.put("related_gid", Long.valueOf(this.f6813t));
        }
        if (C278020AoH.LJIILL().LJIIIIZZ > 0) {
            map.put("trigger_stay_duration", Long.valueOf(C278020AoH.LJIILL().LJIIIIZZ));
        }
        map.put("action_type", LJJJJJ());
        ArrayList arrayList = new ArrayList();
        HashMap<String, HashSet<Long>> map2 = this.o;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, HashSet<Long>> entry : map2.entrySet()) {
            entry.getValue().removeAll(this.n);
            if (entry.getValue().size() > 0) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.addAll((Collection) ((Map.Entry) it.next()).getValue());
        }
        final boolean zLIZJ = C275330Ajw.LIZ.getValue().LIZJ();
        if (zLIZJ && this.i.size() > (i3 = i + 1)) {
            arrayList.remove(Long.valueOf(this.i.get(i3).getId()));
        }
        arrayList.removeAll(this.l);
        if (C278840Apb.LIZ.getValue().intValue() > 0) {
            map.put("viewed_history", C905203Yx.LIZ());
        }
        String strLJJJJLL = LJJJJLL();
        if (strLJJJJLL != null) {
            map.put("recent_items", strLJJJJLL);
        }
        Disposable disposableSubscribe = null;
        String strLIZIZ = C274870AjC.LIZIZ(this.N, null, -1, this.c);
        if (strLIZIZ != null) {
            map.put("sort_info", strLIZIZ);
        }
        String strLIZ = C274870AjC.LIZ(this.f6809O);
        if (strLIZ != null) {
            map.put("sati_info", strLIZ);
        }
        Long lValueOf = Long.valueOf(LJJJJJL());
        if (lValueOf.longValue() != 0) {
            map.put("latest_watch_time", Long.valueOf(lValueOf.longValue()));
        }
        FeedExtra feedExtra2 = this.r;
        if (feedExtra2 != null) {
            Boolean boolValueOf = Boolean.valueOf(feedExtra2.q);
            if (boolValueOf.booleanValue()) {
                boolValueOf.booleanValue();
                map.put("content_category", 4);
            }
        }
        DrawRoomListModel drawRoomListModel = this.h;
        if (drawRoomListModel != null) {
            FeedExtra feedExtra3 = this.r;
            if (feedExtra3 != null) {
                j = feedExtra3.g;
            }
            Observable<Pair<List<FeedItem>, FeedExtra>> observableLJI = drawRoomListModel.LJI(j, LJJJJZ(), this.f6813t, this.w, this.A, arrayList, map, this.y, this.z, this.f6812m, this.u, null, false, false);
            if (observableLJI != null && (observableSubscribeOn = observableLJI.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
                disposableSubscribe = observableObserveOn.subscribe(new AConsumerS94S0100000_6((Function1) new Function1<Pair<List<? extends FeedItem>, FeedExtra>, Unit>() { // from class: com.bytedance.android.livesdk.live.listprovider.DrawRoomListProvider$autoLoadMore$8
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:106:0x040d  */
                    /* JADX WARN: Removed duplicated region for block: B:114:0x046a A[LOOP:11: B:112:0x0464->B:114:0x046a, LOOP_END] */
                    /* JADX WARN: Removed duplicated region for block: B:123:0x049e  */
                    /* JADX WARN: Removed duplicated region for block: B:126:0x04a8  */
                    /* JADX WARN: Removed duplicated region for block: B:130:0x04ee  */
                    /* JADX WARN: Removed duplicated region for block: B:141:0x053f A[Catch: Exception -> 0x0564, LOOP:13: B:139:0x0539->B:141:0x053f, LOOP_END, TryCatch #0 {Exception -> 0x0564, blocks: (B:138:0x051e, B:139:0x0539, B:141:0x053f, B:142:0x0551), top: B:166:0x051e }] */
                    /* JADX WARN: Removed duplicated region for block: B:144:0x055d  */
                    /* JADX WARN: Removed duplicated region for block: B:149:0x057e  */
                    /* JADX WARN: Removed duplicated region for block: B:152:0x05c2  */
                    /* JADX WARN: Removed duplicated region for block: B:156:0x0629  */
                    /* JADX WARN: Removed duplicated region for block: B:191:0x050a A[SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:40:0x0149 A[LOOP:4: B:38:0x0143->B:40:0x0149, LOOP_END] */
                    /* JADX WARN: Removed duplicated region for block: B:43:0x0164  */
                    @Override // kotlin.jvm.functions.Function1
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.util.Pair<java.util.List<? extends com.bytedance.android.live.base.model.feed.FeedItem>, com.bytedance.android.live.base.model.feed.FeedExtra> r29) {
                        /*
                            Method dump skipped, instructions count: 1619
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.live.listprovider.DrawRoomListProvider$autoLoadMore$8.invoke(java.lang.Object):java.lang.Object");
                    }
                }, 399), new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 631), 399));
            }
        }
        this.s = disposableSubscribe;
        if (disposableSubscribe != null) {
            this.E.add(disposableSubscribe);
        }
        C04OM.LIZ = System.currentTimeMillis();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("draw_order", String.valueOf(i));
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        linkedHashMap3.putAll(linkedHashMap2);
        linkedHashMap3.put("duration", String.valueOf(System.currentTimeMillis() - C04OM.LIZIZ));
        C2359291HGy.LIZLLL().sendLog("livesdk_internal_flow_refresh", linkedHashMap3, Room.class, C274780Aj3.class);
    }

    @Override // X.AbstractC272200Aet
    public final void LJJIIJZLJL(FeedItem feedItem, Room room, Bundle bundle, int i) {
        if (room != null && feedItem != null && bundle != null) {
            if (this.i.size() >= i && this.k.size() >= i && this.j.size() >= i && i >= 0) {
                this.i.add(i, room);
                this.k.add(i, feedItem);
                LJJLIIIJLLLLLLLZ(bundle);
                this.j.add(i, bundle);
                LJJI();
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("insert antiAddiction item error:index: ");
            sb.append(i);
            sb.append(", listSize");
            sb.append(this.k.size());
            ALogger.d("DrawRoomListProvider", StringBuilderCache.release(sb));
        }
    }

    @Override // X.AbstractC272200Aet
    public final void LJJIIZ(FeedItem feedItem, Room room, Bundle bundle, Long l) {
        Room room2;
        String idStr;
        if (feedItem != null && l != null) {
            l.longValue();
            Iterator<Room> it = this.i.iterator();
            int i = 0;
            while (it.hasNext()) {
                Room next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                if (l.longValue() == next.getRoomId()) {
                    if (i >= 0) {
                        if (i < this.k.size()) {
                            this.k.add(i + 1, feedItem);
                        }
                        if (room == null) {
                            room2 = feedItem.getRoom();
                        } else {
                            room2 = room;
                        }
                        if (i < this.i.size()) {
                            this.i.add(i + 1, room2);
                        }
                        if (bundle == null) {
                            bundle = ArgumentsBuilder.LIZJ(room2);
                        }
                        Intrinsics.checkNotNull(bundle);
                        LJJLIIIJLLLLLLLZ(bundle);
                        if (i < this.j.size()) {
                            this.j.add(i + 1, bundle);
                        }
                        String strValueOf = String.valueOf(this.f6813t);
                        String strLJJJJIZL = LJJJJIZL();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("room=");
                        if (room != null) {
                            idStr = room.getIdStr();
                        } else {
                            idStr = null;
                        }
                        sb.append(idStr);
                        LiveFeedMainMonitor.printFeedLog("inder_draw", "insertFeedItem", strValueOf, "", strLJJJJIZL, StringBuilderCache.release(sb));
                        LJJI();
                        return;
                    }
                    return;
                }
                i = i2;
            }
        }
    }

    @Override // X.AbstractC272200Aet
    public final void LJJIIZI(FeedItem feedItem, Room room, Bundle bundle, int i, Function1<? super Boolean, Unit> function1) {
        int iIntValue;
        int iIntValue2;
        if (room != null && feedItem != null) {
            if (this.i.size() >= i && this.k.size() >= i && this.j.size() >= i && i >= 0) {
                long roomId = room.getRoomId();
                Integer value = C279400AqV.LIZ.getValue();
                Intrinsics.checkNotNull(value);
                if (i - value.intValue() < 0) {
                    iIntValue = 0;
                } else {
                    iIntValue = i - value.intValue();
                }
                if (value.intValue() + i >= this.i.size()) {
                    iIntValue2 = this.i.size() - 1;
                } else {
                    iIntValue2 = value.intValue() + i;
                }
                if (iIntValue <= iIntValue2) {
                    while (true) {
                        Room room2 = this.i.get(iIntValue);
                        if (room2 != null && room2.getRoomId() == roomId) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Remove behind and after repeat continuously room ");
                            sb.append(roomId);
                            ALogger.i("DrawRoomListProvider", StringBuilderCache.release(sb));
                            if (LiveInfraSettingKeys.LIVE_INNER_TAB_GUIDE_DUPLICATE_ENABLE.getValue().booleanValue()) {
                                function1.invoke(Boolean.FALSE);
                                return;
                            }
                        } else if (iIntValue == iIntValue2) {
                            break;
                        } else {
                            iIntValue++;
                        }
                    }
                }
                this.i.add(i, room);
                this.k.add(i, feedItem);
                LJJLIIIJLLLLLLLZ(bundle);
                this.j.add(i, bundle);
                function1.invoke(Boolean.TRUE);
                LJJI();
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("insert feed item error:index: ");
            sb2.append(i);
            sb2.append(", listSize");
            sb2.append(this.k.size());
            ALogger.d("DrawRoomListProvider", StringBuilderCache.release(sb2));
            function1.invoke(Boolean.FALSE);
            return;
        }
        function1.invoke(Boolean.FALSE);
    }

    @Override // X.AbstractC272200Aet
    public final void LJJJ(int i, int i2, List<FeedItem> list, List<FeedItem> list2, InterfaceC279390AqU interfaceC279390AqU) {
        Integer numValueOf;
        Object objCreateFailure;
        long id;
        int i3;
        FeedItem feedItem;
        Bundle bundle;
        Long lValueOf;
        Long lValueOf2;
        Room room;
        int i4 = 0;
        boolean z = true;
        if (list != null && !list.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("feedItemList size ");
            Room room2 = null;
            if (list != null) {
                numValueOf = Integer.valueOf(list.size());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(", beginIndex = ");
            sb.append(i2);
            LiveInnerReRankUtils.LIZLLL(StringBuilderCache.release(sb));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            ArrayList arrayList = new ArrayList();
            for (FeedItem feedItem2 : list) {
                if (linkedHashMap.containsKey(feedItem2.getRoom().getIdStr())) {
                    arrayList.add(feedItem2.getRoom().getIdStr());
                }
                String idStr = feedItem2.getRoom().getIdStr();
                Intrinsics.checkNotNullExpressionValue(idStr, "<get-idStr>(...)");
                linkedHashMap.put(idStr, feedItem2);
            }
            if (!arrayList.isEmpty()) {
                interfaceC279390AqU.LIZ(CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            }
            int iLIZJ = LiveInnerReRankUtils.LIZJ();
            boolean zLIZLLL = LiveInnerReRankUtils.LIZ.LIZLLL();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("setting reRankHideBucketCount: ");
            sb2.append(iLIZJ);
            sb2.append(", useNewAdjust: ");
            sb2.append(zLIZLLL);
            LiveInnerReRankUtils.LIZLLL(StringBuilderCache.release(sb2));
            if (iLIZJ <= 0 && !zLIZLLL) {
                if (list.size() + i2 != this.k.size()) {
                    interfaceC279390AqU.onFail("data list has changed");
                    return;
                }
                try {
                    int size = list.size();
                    int i5 = 0;
                    while (true) {
                        if (i5 < size) {
                            i3 = i5 + i2;
                            if (list.get(i5).getRoom().getId() == this.k.get(i3).getRoom().getId()) {
                                i5++;
                            } else {
                                if (i5 != 0) {
                                    id = this.k.get(i3 - 1).getRoom().getId();
                                    z = false;
                                } else {
                                    id = this.k.get(i2 - 1).getRoom().getId();
                                }
                                feedItem = list.get(i5);
                            }
                        } else {
                            id = 0;
                            z = false;
                            i3 = 0;
                            feedItem = null;
                            break;
                        }
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.li.l.lis3.dra9", "repfeite", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (i3 <= i) {
                    interfaceC279390AqU.onFail("index is invalid, cannot replace");
                    return;
                }
                int size2 = this.k.size();
                while (true) {
                    if (i4 < size2) {
                        if (this.k.get(i4).getRoom() != null) {
                            Room room3 = this.k.get(i4).getRoom();
                            if (room3 != null) {
                                lValueOf = Long.valueOf(room3.getId());
                            } else {
                                lValueOf = null;
                            }
                            if (feedItem != null && (room = feedItem.getRoom()) != null) {
                                lValueOf2 = Long.valueOf(room.getId());
                            } else {
                                lValueOf2 = null;
                            }
                            if (Intrinsics.areEqual(lValueOf, lValueOf2)) {
                                bundle = this.j.get(i4);
                                room2 = this.i.get(i4);
                                LJJIL(this.k.get(i4));
                                break;
                            }
                        }
                        i4++;
                    } else {
                        bundle = null;
                        break;
                    }
                }
                LJJIIZ(feedItem, room2, bundle, Long.valueOf(id));
                interfaceC279390AqU.onSuccess(this.k);
                if (z) {
                    interfaceC279390AqU.LIZIZ();
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
                Result.m1865boximpl(objCreateFailure);
                return;
            }
            if (this.P1 != null) {
                LiveInnerReRankUtils.LIZLLL("current orientation is horizontal, landscape draw mode");
                interfaceC279390AqU.onFail("current orientation is horizontal, landscape draw mode");
                return;
            } else {
                LiveInnerReRankUtils.LJ(i, i2, list, list2, this.k, this.j, this.i, this.g1, interfaceC279390AqU, new ALambdaS837S0100000_6(this, 222));
                return;
            }
        }
        interfaceC279390AqU.onFail("return list is empty");
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x03ba  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x03f8  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0506  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0509  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x05ee  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public DrawRoomListProvider(android.os.Bundle r22, java.lang.String r23, java.lang.String r24, X.C275840Akl r25, com.bytedance.android.livesdkapi.depend.model.live.Room r26, X.C279290AqK r27, boolean r28) {
        /*
            Method dump skipped, instructions count: 1580
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.live.listprovider.DrawRoomListProvider.<init>(android.os.Bundle, java.lang.String, java.lang.String, X.0Akl, com.bytedance.android.livesdkapi.depend.model.live.Room, X.0AqK, boolean):void");
    }
}
