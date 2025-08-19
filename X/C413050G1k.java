package X;

import android.os.Message;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.interaction.mention.feed.api.MentionFeedApi;
import com.ss.android.ugc.aweme.interaction.mention.feed.bean.MentionFeedResponse;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0G1k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public class C413050G1k extends C0Z3G<Aweme, MentionFeedResponse> {
    public boolean a;
    public String c;
    public String d;
    public String e;
    public Boolean k;
    public Boolean l;

    /* renamed from: m, reason: collision with root package name */
    public int f1562m;
    public int n;
    public final CompositeDisposable o;
    public List<String> b = CollectionsKt__CollectionsKt.emptyList();
    public int f = 2;
    public final Set<String> g = new LinkedHashSet();
    public final List<Aweme> h = new ArrayList();
    public Long i = 0L;
    public Long j = 0L;

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return true;
    }

    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        return this.h;
    }

    @Override // X.C0Z3G
    public final boolean LJIILIIL() {
        return Intrinsics.areEqual(this.k, Boolean.TRUE);
    }

    @Override // X.AbstractC1023460cdB
    public boolean isHasMore() {
        return Intrinsics.areEqual(this.l, Boolean.TRUE);
    }

    public C413050G1k() {
        Boolean bool = Boolean.TRUE;
        this.k = bool;
        this.l = bool;
        this.o = new CompositeDisposable();
    }

    public final void LJJII(Object obj) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 0;
        messageObtain.obj = obj;
        handleMsg(messageObtain);
    }

    @Override // X.AbstractC1023460cdB
    public final void loadLatestList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LJIIZILJ(false, 3, 8, this.j);
    }

    @Override // X.AbstractC1023460cdB
    public void loadMoreList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LJIIZILJ(false, 2, 8, this.i);
    }

    @Override // X.AbstractC1023460cdB
    public void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LJIIZILJ(true, 1, 3, 0L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0G80
    /* renamed from: LJIJJ, reason: merged with bridge method [inline-methods] */
    public void handleData(MentionFeedResponse mentionFeedResponse) {
        C1072920dux c1072920dux;
        Aweme awemeLIZ;
        User userLJFF;
        List<C1072920dux> data;
        List<C1072920dux> data2;
        List<C1072920dux> data3;
        int i = this.mListQueryType;
        int size = 0;
        if (i != 1) {
            if (i != 2) {
                if (i == 4 && mentionFeedResponse != 0 && (data2 = mentionFeedResponse.getData()) != null) {
                    MentionFeedResponse mentionFeedResponse2 = (MentionFeedResponse) this.mData;
                    if (mentionFeedResponse2 != null && (data3 = mentionFeedResponse2.getData()) != null) {
                        size = data3.size();
                    }
                    LJIL(this, size, data2);
                    return;
                }
                return;
            }
            if (mentionFeedResponse == 0 || (data = mentionFeedResponse.getData()) == null) {
                return;
            }
            LJIL(this, 0, data);
            return;
        }
        if (mentionFeedResponse == 0) {
            return;
        }
        List<C1072920dux> data4 = mentionFeedResponse.getData();
        if (data4 != null) {
            int size2 = data4.size();
            while (size < size2) {
                List<C1072920dux> data5 = mentionFeedResponse.getData();
                if (data5 != null && (c1072920dux = data5.get(size)) != null && (awemeLIZ = c1072920dux.LIZ()) != null && (userLJFF = c1072920dux.LJFF()) != null) {
                    if (Intrinsics.areEqual(awemeLIZ.getAid(), CollectionsKt___CollectionsKt.firstOrNull((List) this.b)) && Intrinsics.areEqual(userLJFF.getUid(), this.c)) {
                        this.n = size;
                    }
                    if ((awemeLIZ.getAwemeType() == 13 && awemeLIZ.getForwardItem() == null) || !awemeLIZ.isCanPlay()) {
                        List<C1072920dux> data6 = mentionFeedResponse.getData();
                        if (data6 != null) {
                            data6.remove(size);
                        }
                        Aweme aweme = new Aweme();
                        aweme.setAid("mention_feed_empty_aid");
                        aweme.setAwemeType(5100);
                        C1072920dux c1072920dux2 = new C1072920dux(aweme, null, 1, null, 0, Boolean.TRUE, Boolean.FALSE, true, 0);
                        List<C1072920dux> data7 = mentionFeedResponse.getData();
                        if (data7 != null) {
                            data7.add(size, c1072920dux2);
                        }
                    }
                }
                size++;
            }
        }
        this.mData = mentionFeedResponse;
        List<C1072920dux> data8 = mentionFeedResponse.getData();
        if (data8 == null) {
            return;
        }
        Iterator<T> it = data8.iterator();
        while (it.hasNext()) {
            Aweme awemeLJJ = LJJ(this, ((C1072920dux) it.next()).LIZ());
            if (awemeLJJ != null) {
                ((ArrayList) this.h).add(awemeLJJ);
            }
        }
    }

    public static final Aweme LJJ(C413050G1k c413050G1k, Aweme aweme) {
        String aid;
        String aid2;
        Set<String> set = c413050G1k.g;
        String str = "";
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        if (!set.contains(aid)) {
            Set<String> set2 = c413050G1k.g;
            if (aweme != null && (aid2 = aweme.getAid()) != null) {
                str = aid2;
            }
            set2.add(str);
            return AwemeService.LJIJI().LLIIIZ(aweme);
        }
        return aweme;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void LJIL(C413050G1k c413050G1k, int i, List<C1072920dux> list) {
        List<C1072920dux> data;
        MentionFeedResponse mentionFeedResponse = (MentionFeedResponse) c413050G1k.mData;
        if (mentionFeedResponse != null && (data = mentionFeedResponse.getData()) != null) {
            data.addAll(i, list);
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Aweme awemeLJJ = LJJ(c413050G1k, ((C1072920dux) it.next()).LIZ());
            if (awemeLJJ != null) {
                ((ArrayList) c413050G1k.h).add(i, awemeLJJ);
                i++;
            }
        }
    }

    public final void LJIIZILJ(boolean z, final int i, final int i2, Long l) {
        Observable observableLIZIZ;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (z && this.a) {
            MentionFeedApi mentionFeedApi = C412280FzL.LIZ;
            observableLIZIZ = C412280FzL.LIZIZ(this.b, this.c, this.d, this.e, this.f, 0L, 1, Integer.valueOf(i2));
        } else {
            MentionFeedApi mentionFeedApi2 = C412280FzL.LIZ;
            observableLIZIZ = C412280FzL.LIZIZ(this.b, this.c, this.d, this.e, this.f, l, Integer.valueOf(i), Integer.valueOf(i2));
        }
        observableLIZIZ.subscribe(new Observer<MentionFeedResponse>() { // from class: X.0G1l
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.a.LJJII(e);
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
                this.a.o.add(d);
            }

            @Override // io.reactivex.Observer
            public final void onNext(MentionFeedResponse mentionFeedResponse) throws JSONException {
                boolean z2;
                boolean z3;
                int iIntValue;
                int i3;
                String uniqueId;
                boolean z4;
                boolean z5;
                MentionFeedResponse response = mentionFeedResponse;
                Intrinsics.checkNotNullParameter(response, "response");
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                boolean z6 = true;
                if (this.a.mListQueryType == 1 && response.getData() == null && response.getHasMore() == null) {
                    C413050G1k.LJJI((int) jCurrentTimeMillis2, i2, i, 1, this.a.f, false);
                    this.a.LJJII(new Exception("mentnion/feed response is empty data"));
                    return;
                }
                response.i = Integer.valueOf(i);
                int i4 = i;
                if (i4 != 1) {
                    if (i4 != 2) {
                        if (i4 == 3) {
                            this.a.j = response.LJJLJ();
                            C413050G1k c413050G1k = this.a;
                            Integer numLJJLJLI = response.LJJLJLI();
                            if (numLJJLJLI != null && numLJJLJLI.intValue() == 1) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            c413050G1k.k = Boolean.valueOf(z5);
                        }
                    } else {
                        this.a.i = response.LJJLIIIJLJLI();
                        C413050G1k c413050G1k2 = this.a;
                        Integer numLJJLIIIJLLLLLLLZ = response.LJJLIIIJLLLLLLLZ();
                        if (numLJJLIIIJLLLLLLLZ != null && numLJJLIIIJLLLLLLLZ.intValue() == 1) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        c413050G1k2.l = Boolean.valueOf(z4);
                    }
                    i3 = 0;
                } else {
                    this.a.i = response.LJJLIIIJLJLI();
                    this.a.j = response.LJJLJ();
                    C413050G1k c413050G1k3 = this.a;
                    Integer numLJJLIIIJLLLLLLLZ2 = response.LJJLIIIJLLLLLLLZ();
                    if (numLJJLIIIJLLLLLLLZ2 != null && numLJJLIIIJLLLLLLLZ2.intValue() == 1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    c413050G1k3.l = Boolean.valueOf(z2);
                    C413050G1k c413050G1k4 = this.a;
                    Integer numLJJLJLI2 = response.LJJLJLI();
                    if (numLJJLJLI2 != null && numLJJLJLI2.intValue() == 1) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    c413050G1k4.k = Boolean.valueOf(z3);
                    C413050G1k c413050G1k5 = this.a;
                    Integer numLJJLIIJ = response.LJJLIIJ();
                    if (numLJJLIIJ != null) {
                        iIntValue = numLJJLIIJ.intValue();
                    } else {
                        iIntValue = 1;
                    }
                    c413050G1k5.n = iIntValue;
                    i3 = 1;
                }
                C413050G1k.LJJI((int) jCurrentTimeMillis2, i2, i, i3, this.a.f, true);
                this.a.LJJII(response);
                Long lLJJLJ = response.LJJLJ();
                if (lLJJLJ == null || lLJJLJ.longValue() != 0 || response.getData() != null) {
                    z6 = false;
                }
                this.a.getClass();
                JSONObject jSONObject = new JSONObject();
                User curUser = AccountProxyService.userService().getCurUser();
                if (curUser == null || (uniqueId = curUser.getUniqueId()) == null) {
                    uniqueId = "";
                }
                try {
                    jSONObject.put("log_pb", C1972707hK.LIZ.LJI(uniqueId));
                    jSONObject.put("isEmpty", z6);
                    jSONObject.put("enterFrom", "");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.men2.f.mo.men13", "rapmag", "java/lang/Exception", ProfileManager.VERSION);
                }
                ApmAgent.monitorEvent("fetch_mention_feed", jSONObject, null, null);
            }
        });
    }

    public static void LJJI(int i, int i2, int i3, int i4, int i5, boolean z) {
        int i6;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("mention_feed_fetch_duration", i);
        if (z) {
            i6 = 1;
        } else {
            i6 = 0;
        }
        eventMapBuilderNewBuilder.appendParam("mention_feed_fetch_success", i6);
        eventMapBuilderNewBuilder.appendParam("mention_feed_fetch_count", i2);
        eventMapBuilderNewBuilder.appendParam("mention_feed_slide_type", i3);
        eventMapBuilderNewBuilder.appendParam("is_first_request", i4);
        eventMapBuilderNewBuilder.appendParam("enter_from", i5);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mention_feed_monitor", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.interaction.mention.feed.model.MentionFeedModel", "com.ss.android.ugc.aweme.interaction.mention.feed.model.MentionFeedModel", "mobMentionFeedReq", "(IZIIII)V", "0");
    }
}
