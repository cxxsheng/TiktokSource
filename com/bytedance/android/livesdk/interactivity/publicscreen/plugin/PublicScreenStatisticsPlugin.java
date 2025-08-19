package com.bytedance.android.livesdk.interactivity.publicscreen.plugin;

import X.AbstractC1587520rIx;
import X.AbstractC1588240rK7;
import X.C1588310rKE;
import X.C1588320rKF;
import X.C274780Aj3;
import X.C667850Q1k;
import X.InterfaceC1585630rFu;
import X.InterfaceC1588250rK8;
import X.InterfaceC1588520rKZ;
import Y.AConsumerS119S0100000_32;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.listener.ShowArea;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class PublicScreenStatisticsPlugin extends AbstractC1588240rK7 implements InterfaceC1588520rKZ {
    public static final /* synthetic */ int v = 0;
    public final boolean b;
    public final Set<String> c;
    public final int d;
    public final int e;
    public int f;
    public List<String> g;
    public List<String> h;
    public List<String> i;
    public List<String> j;
    public List<String> k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f6648m;
    public int n;
    public int o;
    public List<String> p;
    public List<String> q;
    public List<String> r;
    public List<String> s;

    /* renamed from: t, reason: collision with root package name */
    public List<String> f6649t;
    public Disposable u;

    @Override // X.InterfaceC1588520rKZ
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC1588520rKZ
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC1588520rKZ
    public final void LJFF(AbstractC1587520rIx<?> abstractC1587520rIx) {
    }

    @Override // X.InterfaceC1588520rKZ
    public final void LJIIJ(AbstractC1587520rIx<?> abstractC1587520rIx) {
    }

    @Override // X.AbstractC1588240rK7
    public final void LJIILLIIL() {
        ALogger.i("PublicScreenStatisticsPlugin", "onUnload");
        Intrinsics.checkNotNullParameter(this, "listener");
        InterfaceC1588250rK8 interfaceC1588250rK8 = this.a;
        if (interfaceC1588250rK8 != null) {
            interfaceC1588250rK8.tb0(this);
        }
        Disposable disposable = this.u;
        if (disposable != null) {
            disposable.dispose();
        }
        this.u = null;
        LJIJJ();
    }

    public final void LJIJJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryReport receiveCnt=");
        sb.append(this.l);
        sb.append(" showCnt=");
        sb.append(this.f);
        ALogger.i("PublicScreenStatisticsPlugin", StringBuilderCache.release(sb));
        if (this.l > 0) {
            LJIJ();
        }
        if (this.f > 0) {
            LJIJI();
        }
    }

    public final void LJIJI() {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final boolean z = this.b;
        final int i = this.f;
        final List<String> list = this.g;
        final List<String> list2 = this.h;
        final List<String> list3 = this.i;
        final List<String> list4 = this.j;
        final List<String> list5 = this.k;
        this.f = 0;
        this.g = new ArrayList();
        this.h = new ArrayList();
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.k = new ArrayList();
        Observable.just(1).observeOn(Schedulers.computation()).subscribe(new AConsumerS119S0100000_32((Function1) new Function1<Integer, Unit>() { // from class: com.bytedance.android.livesdk.interactivity.publicscreen.plugin.PublicScreenStatisticsPlugin$reportShowStatistics$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                String str;
                HashMap map = new HashMap();
                map.put("message_id_list", CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                map.put("message_type_list", CollectionsKt___CollectionsKt.joinToString$default(list2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                map.put("message_timestamp_list", CollectionsKt___CollectionsKt.joinToString$default(list3, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                map.put("message_user_id_list", CollectionsKt___CollectionsKt.joinToString$default(list4, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                map.put("message_user_nickname_list", CollectionsKt___CollectionsKt.joinToString$default(list5, "<sep>", null, null, 0, null, null, 62, null));
                if (z) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                map.put("is_anchor", str);
                MiddlewareLiveLogger.inst().sendLog("livesdk_screen_message_show_summary_detail_user", map, IRoom.class, C274780Aj3.class);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("reportShowStatistics showCnt=");
                sb.append(i);
                sb.append(" cost=");
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                ALogger.i("PublicScreenStatisticsPlugin", StringBuilderCache.release(sb));
                return Unit.INSTANCE;
            }
        }, 370), new AConsumerS119S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(291), 370));
    }

    public final void LJIJ() {
        final String currentUserIdStr;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService == null || (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) == null || (currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr()) == null) {
            currentUserIdStr = "";
        }
        final boolean z = this.b;
        final int i = this.l;
        final int i2 = this.f6648m;
        final int i3 = this.n;
        final int i4 = this.o;
        final List<String> list = this.p;
        final List<String> list2 = this.q;
        final List<String> list3 = this.r;
        final List<String> list4 = this.s;
        final List<String> list5 = this.f6649t;
        this.l = 0;
        this.f6648m = 0;
        this.n = 0;
        this.o = 0;
        this.p = new ArrayList();
        this.q = new ArrayList();
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.f6649t = new ArrayList();
        Observable.just(1).observeOn(Schedulers.computation()).subscribe(new AConsumerS119S0100000_32((Function1) new Function1<Integer, Unit>() { // from class: com.bytedance.android.livesdk.interactivity.publicscreen.plugin.PublicScreenStatisticsPlugin$reportReceiveStatistics$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                String str;
                HashMap map = new HashMap();
                map.put("receive_message_user_id", currentUserIdStr);
                map.put("message_id_list", CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                map.put("message_type_list", CollectionsKt___CollectionsKt.joinToString$default(list2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                map.put("message_timestamp_list", list3.toString());
                map.put("message_user_id_list", CollectionsKt___CollectionsKt.joinToString$default(list4, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                map.put("message_user_nickname_list", CollectionsKt___CollectionsKt.joinToString$default(list5, "<sep>", null, null, 0, null, null, 62, null));
                map.put("message_number", String.valueOf(i));
                map.put("comment_action_number", String.valueOf(i2));
                map.put("send_gift_action_number", String.valueOf(i3));
                map.put("interactive_action_number", String.valueOf(i4));
                if (z) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                map.put("is_anchor", str);
                MiddlewareLiveLogger.inst().sendLog("livesdk_screen_message_client_reception_summary", map, IRoom.class, C274780Aj3.class);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("reportReceiveStatistics. number=");
                sb.append(i);
                sb.append(", commentCnt=");
                sb.append(i2);
                sb.append(" sendGiftCnt=");
                sb.append(i3);
                sb.append(" interactiveActionCnt=");
                sb.append(i4);
                sb.append(" cost=");
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                ALogger.i("PublicScreenStatisticsPlugin", StringBuilderCache.release(sb));
                return Unit.INSTANCE;
            }
        }, 370), new AConsumerS119S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(290), 370));
    }

    @Override // X.InterfaceC1588520rKZ
    public final void LJI(IBaseLiveMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    @Override // X.AbstractC1588240rK7
    public final void LJIILL(InterfaceC1585630rFu publicScreenContext) {
        Intrinsics.checkNotNullParameter(publicScreenContext, "publicScreenContext");
        ALogger.i("PublicScreenStatisticsPlugin", "onLoad");
        Intrinsics.checkNotNullParameter(this, "listener");
        InterfaceC1588250rK8 interfaceC1588250rK8 = this.a;
        if (interfaceC1588250rK8 != null) {
            interfaceC1588250rK8.zh0(this);
        }
        if (this.e > 0) {
            Disposable disposable = this.u;
            if (disposable != null) {
                disposable.dispose();
            }
            this.u = Observable.interval(this.e, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 832), 370));
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a3  */
    @Override // X.InterfaceC1588520rKZ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIL(X.AbstractC1587520rIx<?> r7) {
        /*
            r6 = this;
            java.lang.String r0 = "message"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            X.0rKE r0 = r6.LJIIZILJ(r7)
            if (r0 != 0) goto Lc
            return
        Lc:
            java.lang.String r5 = r0.LIZ
            java.lang.String r1 = r0.LIZIZ
            java.lang.String r4 = r0.LIZJ
            java.lang.String r3 = r0.LIZLLL
            java.lang.String r2 = r0.LJ
            java.util.List<java.lang.String> r0 = r6.p
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.add(r5)
            java.util.List<java.lang.String> r0 = r6.q
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.add(r1)
            java.util.List<java.lang.String> r0 = r6.r
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.add(r2)
            java.util.List<java.lang.String> r0 = r6.s
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.add(r4)
            java.util.List<java.lang.String> r0 = r6.f6649t
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.add(r3)
            int r0 = r1.hashCode()
            switch(r0) {
                case -1975915993: goto L4e;
                case -1441604104: goto L57;
                case -1093540433: goto L60;
                case -414786051: goto L69;
                case -350533872: goto L72;
                case 41447196: goto L7b;
                case 799725124: goto L8a;
                case 1441356910: goto L9a;
                default: goto L40;
            }
        L40:
            int r0 = r6.l
            int r1 = r0 + 1
            r6.l = r1
            int r0 = r6.d
            if (r1 < r0) goto L4d
            r6.LJIJ()
        L4d:
            return
        L4e:
            java.lang.String r0 = "WebcastSocialMessage"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto La3
            goto L40
        L57:
            java.lang.String r0 = "GiftGroupMessage"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L93
            goto L40
        L60:
            java.lang.String r0 = "WebcastDiggMessage"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto La3
            goto L40
        L69:
            java.lang.String r0 = "WebcastLikeMessage"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto La3
            goto L40
        L72:
            java.lang.String r0 = "WebcastVideoShareMessage"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto La3
            goto L40
        L7b:
            java.lang.String r0 = "WebcastChatMessage"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L40
            int r0 = r6.f6648m
            int r0 = r0 + 1
            r6.f6648m = r0
            goto L40
        L8a:
            java.lang.String r0 = "WebcastGiftMessage"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L93
            goto L40
        L93:
            int r0 = r6.n
            int r0 = r0 + 1
            r6.n = r0
            goto L40
        L9a:
            java.lang.String r0 = "WebcastItemShareMessage"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto La3
            goto L40
        La3:
            int r0 = r6.o
            int r0 = r0 + 1
            r6.o = r0
            goto L40
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.publicscreen.plugin.PublicScreenStatisticsPlugin.LJIIL(X.0rIx):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0035 A[PHI: r9
      0x0035: PHI (r9v2 java.lang.String) = (r9v1 java.lang.String), (r9v0 java.lang.String) binds: [B:25:0x0068, B:15:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0098 A[PHI: r10
      0x0098: PHI (r10v3 java.lang.String) = (r10v0 java.lang.String), (r10v4 java.lang.String) binds: [B:37:0x0096, B:35:0x0093] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009e A[PHI: r10
      0x009e: PHI (r10v2 java.lang.String) = (r10v0 java.lang.String), (r10v3 java.lang.String) binds: [B:37:0x0096, B:39:0x009c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1588310rKE LJIIZILJ(X.AbstractC1587520rIx<?> r14) {
        /*
            r13 = this;
            X.0rKP r0 = r14.LJIJJ()
            r7 = 0
            if (r0 == 0) goto L6b
            java.lang.Long r3 = r0.LJ
            java.lang.String r5 = r0.LJFF
            com.bytedance.android.live.base.model.user.IBaseUser r6 = r0.LJI()
            java.lang.Long r1 = r0.LJI
        L11:
            java.lang.String r0 = "GiftGroupMessage"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            java.lang.String r9 = "WebcastGiftMessage"
            if (r0 == 0) goto L1c
            r5 = r9
        L1c:
            java.lang.String r0 = "WebcastRoomMessage"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            r4 = 1
            if (r0 == 0) goto L67
            T extends com.bytedance.android.live.base.model.message.IBaseLiveMessage r2 = r14.LIZIZ
            boolean r0 = r2 instanceof com.bytedance.android.live.base.model.message.IRoomMessage
            if (r0 == 0) goto L67
            com.bytedance.android.live.base.model.message.IRoomMessage r2 = (com.bytedance.android.live.base.model.message.IRoomMessage) r2
            if (r2 == 0) goto L67
            boolean r0 = r2.isGiftTypeMessage()
            if (r0 != r4) goto L67
        L35:
            int r0 = r9.length()
            if (r0 == 0) goto Lb6
            java.util.Set<java.lang.String> r0 = r13.c
            boolean r0 = r0.contains(r9)
            if (r0 == 0) goto Lb6
            boolean r0 = r14.LJJIIJ()
            if (r0 == 0) goto L8b
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "filter self message. id="
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = " type="
            r1.append(r0)
            r1.append(r9)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "PublicScreenStatisticsPlugin"
            com.bytedance.android.live.core.log.ALogger.i(r0, r1)
            return r7
        L67:
            r9 = r5
            if (r9 == 0) goto Lb6
            goto L35
        L6b:
            T extends com.bytedance.android.live.base.model.message.IBaseLiveMessage r2 = r14.LIZIZ
            if (r2 == 0) goto L88
            long r0 = r2.getMessageId()
            java.lang.Long r3 = java.lang.Long.valueOf(r0)
            java.lang.String r5 = r2.getMessageMethod()
        L7b:
            com.bytedance.android.live.base.model.user.IBaseUser r6 = r14.LJJIFFI()
            long r0 = r2.getTimestamp()
            java.lang.Long r1 = java.lang.Long.valueOf(r0)
            goto L11
        L88:
            r3 = r7
            r5 = r7
            goto L7b
        L8b:
            java.lang.String r12 = ""
            if (r6 == 0) goto L95
            java.lang.String r10 = r6.getIdString()
            if (r10 != 0) goto L98
        L95:
            r10 = r12
            if (r6 == 0) goto L9e
        L98:
            java.lang.String r11 = r6.getNickName()
            if (r11 != 0) goto L9f
        L9e:
            r11 = r12
        L9f:
            X.0rKE r7 = new X.0rKE
            if (r3 == 0) goto La9
            java.lang.String r8 = r3.toString()
            if (r8 != 0) goto Laa
        La9:
            r8 = r12
        Laa:
            if (r1 == 0) goto Lb3
            java.lang.String r0 = r1.toString()
            if (r0 == 0) goto Lb3
            r12 = r0
        Lb3:
            r7.<init>(r8, r9, r10, r11, r12)
        Lb6:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.publicscreen.plugin.PublicScreenStatisticsPlugin.LJIIZILJ(X.0rIx):X.0rKE");
    }

    @Override // X.InterfaceC1588520rKZ
    public final void LJ(AbstractC1587520rIx<?> message, ShowArea showArea) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(showArea, "showArea");
        C1588310rKE c1588310rKELJIIZILJ = LJIIZILJ(message);
        if (c1588310rKELJIIZILJ == null) {
            return;
        }
        String str = c1588310rKELJIIZILJ.LIZ;
        String str2 = c1588310rKELJIIZILJ.LIZIZ;
        String str3 = c1588310rKELJIIZILJ.LIZJ;
        String str4 = c1588310rKELJIIZILJ.LIZLLL;
        ((ArrayList) this.i).add(String.valueOf(C667850Q1k.LIZ()));
        ((ArrayList) this.g).add(str);
        ((ArrayList) this.h).add(str2);
        ((ArrayList) this.j).add(str3);
        ((ArrayList) this.k).add(str4);
        int i = this.f + 1;
        this.f = i;
        if (i >= this.d) {
            LJIJI();
        }
    }

    public PublicScreenStatisticsPlugin(C1588320rKF config, DataCenter dataCenter) {
        Set<String> setEmptySet;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        boolean zIsMiddlewareAnchor = DataCenterMiddlewareExKt.isMiddlewareAnchor(dataCenter, false);
        this.b = zIsMiddlewareAnchor;
        if (zIsMiddlewareAnchor) {
            List<String> listLIZ = config.LIZ();
            if (listLIZ == null || (setEmptySet = CollectionsKt___CollectionsKt.toSet(listLIZ)) == null) {
                setEmptySet = SetsKt__SetsKt.emptySet();
            }
        } else {
            List<String> listLIZIZ = config.LIZIZ();
            if (listLIZIZ == null || (setEmptySet = CollectionsKt___CollectionsKt.toSet(listLIZIZ)) == null) {
                setEmptySet = SetsKt__SetsKt.emptySet();
            }
        }
        this.c = setEmptySet;
        this.d = config.LIZJ();
        this.e = config.LIZLLL();
        this.g = new ArrayList();
        this.h = new ArrayList();
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.k = new ArrayList();
        this.p = new ArrayList();
        this.q = new ArrayList();
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.f6649t = new ArrayList();
    }
}
