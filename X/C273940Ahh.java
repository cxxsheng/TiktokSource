package X;

import Y.ACallableS2S1100000_6;
import Y.ACallableS393S0100000_6;
import android.os.Handler;
import android.text.TextUtils;
import bolts.Task;
import com.bytedance.android.livehostapi.business.ICheckLiveCallBack;
import com.bytedance.android.livehostapi.business.IHostCheckLive;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.utils.LiveInnerFeedHelper;
import com.bytedance.android.livesdk.widget.LiveVerticalViewPager;
import com.bytedance.android.livesdkapi.depend.message.LiveStatusPushEvent;
import com.bytedance.android.livesdkapi.depend.message.SubscribeRequest;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ahh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C273940Ahh implements InterfaceC272860Afx {
    public final String a;
    public final C1161304Zk b;
    public final C271670Ae2 c;
    public final C272640Afb d;
    public final RunnableC275830Akk e;
    public final C275740Akb f;
    public final C274930AjI g;
    public final C273950Ahi h;
    public final RunnableC273930Ahg i;

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    @Override // X.InterfaceC272860Afx
    public final void Bu() {
        Handler handler;
        C1161304Zk c1161304Zk = this.b;
        if (c1161304Zk != null && (handler = c1161304Zk.LJIJI) != null) {
            QmiHandler.removeCallbacks2(handler, this.i);
        }
    }

    @Override // X.InterfaceC272860Afx
    public final void WY() {
        Handler handler;
        C272640Afb c272640Afb;
        C273910Ahe value = C273560Ah5.LIZ.getValue();
        if (value != null && value.LIZLLL()) {
            if (value.LJFF() == 0 || ((c272640Afb = this.d) != null && c272640Afb.LIZLLL)) {
                Bu();
                long jLIZJ = value.LIZJ();
                C1161304Zk c1161304Zk = this.b;
                if (c1161304Zk != null && (handler = c1161304Zk.LJIJI) != null) {
                    handler.postDelayed(this.i, jLIZJ);
                }
            }
        }
    }

    @Override // X.InterfaceC272860Afx
    public final void Dw(boolean z) {
        C272640Afb c272640Afb = this.d;
        if (c272640Afb != null) {
            c272640Afb.LIZLLL = z;
        }
    }

    @Override // X.InterfaceC272860Afx
    public final void tI(long j) {
        Handler handler;
        C1161304Zk c1161304Zk = this.b;
        if (c1161304Zk != null && (handler = c1161304Zk.LJIJI) != null) {
            handler.postDelayed(this.i, j);
        }
    }

    @Override // X.InterfaceC272860Afx
    public final void js0(String triggerReason) {
        String str;
        Handler handler;
        Handler handler2;
        LiveInnerFeedHelper liveInnerFeedHelper;
        Intrinsics.checkNotNullParameter(triggerReason, "triggerReason");
        C275330Ajw c275330Ajw = C275330Ajw.LIZ;
        if (c275330Ajw.getValue().LJII()) {
            Task.callInBackground(new ACallableS2S1100000_6(this, triggerReason, 3));
            return;
        }
        C1161304Zk c1161304Zk = this.b;
        String str2 = null;
        if (c1161304Zk != null) {
            str = c1161304Zk.LJFF;
        } else {
            str = null;
        }
        if (TextUtils.equals(str, "live_cover")) {
            C1161304Zk c1161304Zk2 = this.b;
            if (c1161304Zk2 != null) {
                str2 = c1161304Zk2.LJ;
            }
            if (TextUtils.equals(str2, "homepage_follow")) {
                return;
            }
        }
        C271670Ae2 c271670Ae2 = this.c;
        if (c271670Ae2 != null && (liveInnerFeedHelper = c271670Ae2.LJIL) != null) {
            C275740Akb callBack = this.f;
            Intrinsics.checkNotNullParameter(callBack, "callBack");
            if (!liveInnerFeedHelper.LJI) {
                liveInnerFeedHelper.LJI = true;
                IHostCheckLive iHostCheckLiveLIZLLL = liveInnerFeedHelper.LIZLLL();
                if (iHostCheckLiveLIZLLL != null) {
                    iHostCheckLiveLIZLLL.registerCallback("inner_draw", callBack);
                }
            }
        }
        C1161304Zk c1161304Zk3 = this.b;
        if (c1161304Zk3 != null && (handler2 = c1161304Zk3.LJIJI) != null) {
            QmiHandler.removeCallbacks2(handler2, this.e);
        }
        long httpRequestDelayTime = c275330Ajw.getValue().getHttpRequestDelayTime();
        C1161304Zk c1161304Zk4 = this.b;
        if (c1161304Zk4 == null || (handler = c1161304Zk4.LJIJI) == null) {
            return;
        }
        handler.postDelayed(this.e, httpRequestDelayTime * 1000);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0Akk] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0Akb] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0AjI] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0Ahi] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0Ahg] */
    public C273940Ahh(final C1161304Zk c1161304Zk, C272640Afb checkLiveContext, final C271670Ae2 c271670Ae2) {
        Intrinsics.checkNotNullParameter(checkLiveContext, "checkLiveContext");
        this.a = "CheckLiveService";
        this.b = c1161304Zk;
        this.c = c271670Ae2;
        this.d = checkLiveContext;
        this.e = new Runnable() { // from class: X.0Akk
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LiveInnerFeedHelper liveInnerFeedHelper;
                C273940Ahh c273940Ahh = this.a;
                c273940Ahh.getClass();
                if (TTLiveSDKContext.getHostService() != null) {
                    SubscribeRequest subscribeRequest = new SubscribeRequest();
                    C271670Ae2 c271670Ae22 = c273940Ahh.c;
                    if (c271670Ae22 != null) {
                        ArrayList arrayList = new ArrayList();
                        Iterator it = ((ArrayList) c271670Ae22.LJJIIJZLJL).iterator();
                        while (it.hasNext()) {
                            Room room = (Room) it.next();
                            C0AGR c0agr = new C0AGR();
                            String ownerUserIdString = room.getOwnerUserIdString();
                            Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
                            c0agr.LIZ(ownerUserIdString);
                            c0agr.b = 3L;
                            c0agr.c = 1L;
                            c0agr.d = room.getCreateTime();
                            c0agr.e = System.currentTimeMillis();
                            c0agr.f = room.getRoomId();
                            arrayList.add(c0agr);
                        }
                        subscribeRequest.a = arrayList;
                    }
                    C271670Ae2 c271670Ae23 = c273940Ahh.c;
                    if (c271670Ae23 != null && (liveInnerFeedHelper = c271670Ae23.LJIL) != null) {
                        liveInnerFeedHelper.LJI(subscribeRequest);
                    }
                }
            }
        };
        this.f = new ICheckLiveCallBack() { // from class: X.0Akb
            @Override // com.bytedance.android.livehostapi.business.ICheckLiveCallBack
            public final void LIZ(int i, LiveStatusPushEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                C271670Ae2 c271670Ae22 = c271670Ae2;
                C1161304Zk c1161304Zk2 = c1161304Zk;
                if (event.b == 5 && event.c == 1) {
                    C274920AjH.LIZ(c271670Ae22, c1161304Zk2, event.a);
                }
            }
        };
        this.g = new InterfaceC938700aQT() { // from class: X.0AjI
            @Override // X.InterfaceC938700aQT
            public final void LIZ(C0AG6 message) {
                Integer num;
                long jLongValue;
                Intrinsics.checkNotNullParameter(message, "message");
                Integer num2 = message.c;
                if (num2 != null && num2.intValue() == 0 && (num = message.d) != null && num.intValue() == 1) {
                    C271670Ae2 c271670Ae22 = c271670Ae2;
                    C1161304Zk c1161304Zk2 = c1161304Zk;
                    Long l = message.b;
                    if (l != null) {
                        jLongValue = l.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    C274920AjH.LIZ(c271670Ae22, c1161304Zk2, jLongValue);
                    C271670Ae2 c271670Ae23 = this.c;
                    if (c271670Ae23 != null && c271670Ae23.LJIL != null) {
                        Task.callInBackground(new ACallableS393S0100000_6(message, 2));
                    }
                }
            }
        };
        this.h = new InterfaceC2257751DIk() { // from class: X.0Ahi
            @Override // X.InterfaceC2257751DIk
            public final void LIZ() {
                String str = this.LIZ.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onRegisterFailure: ");
                sb.append("ws timeout");
                ALog.i(str, StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC2257751DIk
            public final void LIZIZ(boolean z) {
                String str = this.LIZ.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onRegisterSuccess: ");
                sb.append(z);
                ALog.i(str, StringBuilderCache.release(sb));
            }
        };
        this.i = new Runnable() { // from class: X.0Ahg
            public CallbackRunnable _d_p;
            public long a;
            public final Map<String, String> b = new HashMap();

            @Override // java.lang.Runnable
            public final void run() {
                C273910Ahe c273910Ahe;
                boolean z;
                C276200AlL c276200AlL;
                String str;
                AbstractC272200Aet abstractC272200Aet;
                List<Room> listLJJIIJ;
                int watchedIndex;
                LiveVerticalViewPager liveVerticalViewPager;
                C273940Ahh c273940Ahh = this.c;
                C271670Ae2 c271670Ae22 = c273940Ahh.c;
                if (c271670Ae22 != null && (c273910Ahe = c271670Ae22.LJIJI) != null) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (jCurrentTimeMillis - this.a >= c273910Ahe.LJ()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (c273910Ahe.LJ() == 0 || z) {
                        C272640Afb c272640Afb = c273940Ahh.d;
                        if (c272640Afb != null && c272640Afb.LJI == 0) {
                            c272640Afb.LJI = System.currentTimeMillis();
                        }
                        ArrayList arrayList = new ArrayList(30);
                        C271670Ae2 c271670Ae23 = c273940Ahh.c;
                        String str2 = null;
                        if (c271670Ae23 != null && c271670Ae23.LIZJ != null && c271670Ae23 != null && (abstractC272200Aet = c271670Ae23.LIZJ) != null && (listLJJIIJ = abstractC272200Aet.LJJIIJ()) != null) {
                            ArrayList arrayList2 = new ArrayList(listLJJIIJ);
                            if (!Lists.isEmpty(arrayList2)) {
                                try {
                                    C271670Ae2 c271670Ae24 = c273940Ahh.c;
                                    if (c271670Ae24 != null && (liveVerticalViewPager = c271670Ae24.LJ) != null) {
                                        watchedIndex = liveVerticalViewPager.getWatchedIndex();
                                        if (watchedIndex >= 0) {
                                        }
                                    } else {
                                        watchedIndex = 0;
                                    }
                                    if (watchedIndex < arrayList2.size() - 1) {
                                        arrayList.addAll(arrayList2.subList(watchedIndex + 1, arrayList2.size()));
                                    }
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.a.li.ch.new2.bu.com21.inn6.abi.CheckLiveService$mRefreshRoomStatsTimer$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                }
                            }
                        }
                        C272640Afb c272640Afb2 = c273940Ahh.d;
                        if (c272640Afb2 != null) {
                            c272640Afb2.LJII++;
                        }
                        this.a = jCurrentTimeMillis;
                        ((HashMap) this.b).put("use_ai_mode", String.valueOf(c273910Ahe.LJFF()));
                        ((HashMap) this.b).put("ai_bottom_mode", String.valueOf(c273910Ahe.LIZ()));
                        ((HashMap) this.b).put("use_online_logic_enable", String.valueOf(c273910Ahe.LJI()));
                        ((HashMap) this.b).put("refresh_interval", String.valueOf(c273910Ahe.LJ()));
                        C2359291HGy.LIZLLL().sendLog("livesdk_inner_feed_explore", this.b, new C274780Aj3(), Room.class);
                        C272640Afb c272640Afb3 = c273940Ahh.d;
                        if (c272640Afb3 != null && (c276200AlL = c272640Afb3.LIZJ) != null) {
                            C1161304Zk c1161304Zk2 = c273940Ahh.b;
                            if (c1161304Zk2 != null) {
                                str = c1161304Zk2.LJ;
                                str2 = c1161304Zk2.LJFF;
                            } else {
                                str = null;
                            }
                            c276200AlL.Zk1(str, str2, arrayList);
                        }
                    }
                }
            }
        };
    }
}
