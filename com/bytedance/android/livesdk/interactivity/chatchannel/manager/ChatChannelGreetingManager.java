package com.bytedance.android.livesdk.interactivity.chatchannel.manager;

import X.AbstractC1602990rhu;
import X.C05F3;
import X.C1576660r1R;
import X.C1578730r4m;
import X.C1579050r5I;
import X.C1579060r5J;
import X.C1579100r5N;
import X.C1579370r5o;
import X.C636650OrM;
import X.InterfaceC1162204Zt;
import X.InterfaceC1485280oe3;
import X.InterfaceC1575560qzf;
import X.InterfaceC1576200r0h;
import X.InterfaceC1579000r5D;
import X.InterfaceC1579180r5V;
import android.content.Context;
import android.os.Handler;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.depend.im.IMEmoji;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.ContainerType;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.utils.ChatChannelUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class ChatChannelGreetingManager implements InterfaceC1575560qzf, OnMessageListener {
    public final InterfaceC1579000r5D a;
    public final DataCenter b;
    public final RoomContext c;
    public final Context d;
    public final int e;
    public final int f;
    public final long g;
    public final Lazy h;
    public final Lazy i;
    public boolean j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public int f6597m;
    public boolean n;
    public long o;
    public final Lazy p;
    public InterfaceC1579180r5V q;
    public final Lazy r;
    public final CompositeDisposable s;

    /* renamed from: t, reason: collision with root package name */
    public final C1579060r5J[] f6598t;
    public C1579060r5J u;

    public final LinearLayout LJ() {
        return (LinearLayout) this.h.getValue();
    }

    public final Runnable LJFF() {
        return (Runnable) this.r.getValue();
    }

    public final Handler LJII() {
        return (Handler) this.p.getValue();
    }

    @Override // X.InterfaceC1575560qzf
    public final boolean isShowing() {
        if (!this.k && this.j) {
            return true;
        }
        return false;
    }

    public final boolean LIZLLL() {
        long jLJIIIZ;
        InterfaceC1579180r5V interfaceC1579180r5V = this.q;
        if (interfaceC1579180r5V != null) {
            jLJIIIZ = interfaceC1579180r5V.LJIIIZ();
        } else {
            jLJIIIZ = -1;
        }
        if (jLJIIIZ - System.currentTimeMillis() > 0) {
            return true;
        }
        return false;
    }

    public final void LJIIJ() {
        C1579050r5I c1579050r5IEe;
        List<IMEmoji> listLIZJ;
        int iZ1;
        InterfaceC1576200r0h interfaceC1576200r0h;
        InterfaceC1579000r5D interfaceC1579000r5DLIZIZ = ChatChannelUtils.LIZIZ(this.c);
        if (interfaceC1579000r5DLIZIZ != null && (c1579050r5IEe = interfaceC1579000r5DLIZIZ.ee()) != null && (listLIZJ = c1579050r5IEe.LIZJ()) != null && (!listLIZJ.isEmpty())) {
            C1579060r5J c1579060r5J = this.u;
            if (c1579060r5J != null && (interfaceC1576200r0h = c1579060r5J.LIZJ) != null) {
                iZ1 = interfaceC1576200r0h.z1();
            } else {
                iZ1 = 0;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("availableWidth=");
            sb.append(iZ1);
            LJIIIZ(StringBuilderCache.release(sb));
            int iMin = Math.min(iZ1 / (this.e + this.f), Math.min(4, listLIZJ.size()));
            if (iMin > 0) {
                if (this.l && this.f6597m == iMin) {
                    LJIIIZ("emojiLoaded and num did not change");
                    LJIIL(true);
                    return;
                }
                this.l = true;
                this.f6597m = iMin;
                int i = 0;
                for (Object obj : (List) this.i.getValue()) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    ImageView imageView = (ImageView) obj;
                    if (i < iMin) {
                        IMEmoji iMEmoji = listLIZJ.get(i);
                        UtilityKotlinExtentionsKt.LJIL(imageView);
                        ImageUtil.LJ(imageView, iMEmoji.getStaticUrl(), 0);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, C05F3.LIZ(500L, new ALambdaS505S0200000_32(this, iMEmoji, 156)));
                        LiveAccessibilityHelper.LIZIZ(imageView, iMEmoji.LIZIZ, true);
                    } else {
                        UtilityKotlinExtentionsKt.LJIJI(imageView);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, null);
                    }
                    i = i2;
                }
                LJIIIZ("show " + iMin + " emoji");
                LJIIL(true);
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("show IMEmoji failed. emojiListSize=");
            sb2.append(listLIZJ.size());
            sb2.append(". availableWidth=");
            sb2.append(iZ1);
            LJIIIZ(StringBuilderCache.release(sb2));
            LJIIL(false);
        }
    }

    public final void LJIIIZ(String str) {
        ALogger.i("ChatChannelGreetingManager", str);
    }

    public static int LJI(ContainerType containerType) {
        int i = C1576660r1R.LIZ[containerType.ordinal()];
        if (i != 1 && i == 2) {
            return 1;
        }
        return 0;
    }

    @Override // X.InterfaceC1575560qzf
    public final void LIZ(ContainerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unregister ");
        sb.append(type);
        LJIIIZ(StringBuilderCache.release(sb));
        int iLJI = LJI(type);
        C1579060r5J[] c1579060r5JArr = this.f6598t;
        C1579060r5J c1579060r5J = c1579060r5JArr[iLJI];
        if (c1579060r5J == null) {
            return;
        }
        c1579060r5JArr[iLJI] = null;
        if (Intrinsics.areEqual(this.u, c1579060r5J)) {
            LJIIL(false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(c1579060r5J.LIZIZ, LJ());
            this.u = null;
        }
    }

    public final void LJIIIIZZ(final C1579060r5J c1579060r5J) {
        if (c1579060r5J == null) {
            return;
        }
        C1579060r5J c1579060r5J2 = this.u;
        if (c1579060r5J2 != null) {
            LJIIL(false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(c1579060r5J2.LIZIZ, LJ());
        }
        c1579060r5J.LIZIZ.addView(LJ());
        this.u = c1579060r5J;
        LJII().post(new Runnable() { // from class: X.0r5K
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:15:0x0062  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    r4 = this;
                    com.bytedance.android.livesdk.interactivity.chatchannel.manager.ChatChannelGreetingManager r0 = r4.a
                    X.0r5J r1 = r0.u
                    X.0r5J r0 = r2
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 == 0) goto L62
                    com.bytedance.android.livesdk.interactivity.chatchannel.manager.ChatChannelGreetingManager r0 = r4.a
                    boolean r0 = r0.LIZLLL()
                    if (r0 == 0) goto L62
                    com.bytedance.android.livesdk.interactivity.chatchannel.manager.ChatChannelGreetingManager r1 = r4.a
                    boolean r0 = r1.k
                    if (r0 != 0) goto L62
                    boolean r0 = r1.j
                    if (r0 != 0) goto L62
                    r3 = 1
                L1f:
                    com.bytedance.android.livesdk.interactivity.chatchannel.manager.ChatChannelGreetingManager r2 = r4.a
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "loadContainer shouldShowEmojiEntry="
                    r1.append(r0)
                    r1.append(r3)
                    java.lang.String r0 = " canShow="
                    r1.append(r0)
                    com.bytedance.android.livesdk.interactivity.chatchannel.manager.ChatChannelGreetingManager r0 = r4.a
                    boolean r0 = r0.LIZLLL()
                    r1.append(r0)
                    java.lang.String r0 = " disabled="
                    r1.append(r0)
                    com.bytedance.android.livesdk.interactivity.chatchannel.manager.ChatChannelGreetingManager r0 = r4.a
                    boolean r0 = r0.k
                    r1.append(r0)
                    java.lang.String r0 = " showing="
                    r1.append(r0)
                    com.bytedance.android.livesdk.interactivity.chatchannel.manager.ChatChannelGreetingManager r0 = r4.a
                    boolean r0 = r0.j
                    r1.append(r0)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    r2.LJIIIZ(r0)
                    if (r3 == 0) goto L61
                    com.bytedance.android.livesdk.interactivity.chatchannel.manager.ChatChannelGreetingManager r0 = r4.a
                    r0.LJIIJ()
                L61:
                    return
                L62:
                    r3 = 0
                    goto L1f
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1579070r5K.run():void");
            }
        });
    }

    @Override // X.InterfaceC1575560qzf
    public final void LIZJ(ContainerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAvailableWidthChange. type=");
        sb.append(type);
        sb.append(" curType=");
        C1579060r5J c1579060r5J = this.u;
        ContainerType containerType = null;
        if (c1579060r5J != null) {
            containerType = c1579060r5J.LIZ;
        }
        sb.append(containerType);
        sb.append(" showing=");
        sb.append(this.j);
        LJIIIZ(StringBuilderCache.release(sb));
        C1579060r5J c1579060r5J2 = this.u;
        if (c1579060r5J2 != null && c1579060r5J2.LIZ == type && this.j) {
            LJIIJ();
        }
    }

    public final void LJIIL(boolean z) {
        int i;
        InterfaceC1576200r0h interfaceC1576200r0h;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[updateEmojiContainerVisibility] toVisible=");
        sb.append(z);
        sb.append(", showing=");
        sb.append(this.j);
        LJIIIZ(StringBuilderCache.release(sb));
        if (this.j == z) {
            return;
        }
        if (z) {
            if (this.k) {
                LJIIIZ("[updateIMEmojiContainerVisibility] visible but cannot show");
                return;
            } else if (this.u == null) {
                LJIIIZ("[updateIMEmojiContainerVisibility] visible but not attached");
                return;
            }
        }
        this.j = z;
        LinearLayout linearLayoutLJ = LJ();
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        linearLayoutLJ.setVisibility(i);
        C1579060r5J c1579060r5J = this.u;
        if (c1579060r5J != null && (interfaceC1576200r0h = c1579060r5J.LIZJ) != null) {
            interfaceC1576200r0h.d8(z);
        }
        if (z) {
            C1578730r4m.LJII("livesdk_match_chat_hello_emoji_panel_show", null);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        User user;
        String secUid;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        IUser currentUser;
        if (iMessage instanceof C1579370r5o) {
            C1579370r5o c1579370r5o = (C1579370r5o) iMessage;
            if (!c1579370r5o.isFromFirstRequest() && c1579370r5o.d == 1 && (user = c1579370r5o.b) != null) {
                String secUid2 = user.getSecUid();
                IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
                if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null && (currentUser = interfaceC1485280oe3User.getCurrentUser()) != null) {
                    secUid = currentUser.getSecUid();
                } else {
                    secUid = null;
                }
                if (!Intrinsics.areEqual(secUid2, secUid)) {
                    long jLIZ = C1579100r5N.LIZ((AbstractC1602990rhu) iMessage);
                    InterfaceC1579180r5V interfaceC1579180r5VPB = this.a.PB(jLIZ);
                    if (interfaceC1579180r5VPB != null) {
                        interfaceC1579180r5VPB.LJI(System.currentTimeMillis() + this.g);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[onUserAccess],channelId:");
                    sb.append(jLIZ);
                    LJIIIZ(StringBuilderCache.release(sb));
                    LJIIJJI(Long.valueOf(jLIZ));
                }
            }
        }
    }

    public final void LJIIJJI(Long l) {
        Long lValueOf;
        long jLJIIIZ;
        if (!this.k) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[tryShowGreetingEmoji],channelId:");
            sb.append(l);
            sb.append(",currentChannelId:");
            InterfaceC1579180r5V interfaceC1579180r5V = this.q;
            Long lValueOf2 = null;
            if (interfaceC1579180r5V != null) {
                lValueOf = Long.valueOf(interfaceC1579180r5V.getChannelId());
            } else {
                lValueOf = null;
            }
            sb.append(lValueOf);
            sb.append(",showing:");
            sb.append(this.j);
            sb.append(",canShow:");
            sb.append(LIZLLL());
            LJIIIZ(StringBuilderCache.release(sb));
            InterfaceC1579180r5V interfaceC1579180r5V2 = this.q;
            if (interfaceC1579180r5V2 != null) {
                lValueOf2 = Long.valueOf(interfaceC1579180r5V2.getChannelId());
            }
            if (Intrinsics.areEqual(l, lValueOf2) && !this.j && LIZLLL()) {
                if (!this.l) {
                    LJIIIZ("tryShowGreetingEmoji,call showEmojiEntry()");
                    LJIIJ();
                } else {
                    LJIIIZ("tryShowGreetingEmoji,updateEmojiContainerVisibility");
                    LJIIL(true);
                }
                LJIIIZ("tryShowGreetingEmoji,call showEmojiEntry()");
                QmiHandler.removeCallbacks2(LJII(), LJFF());
                Handler handlerLJII = LJII();
                Runnable runnableLJFF = LJFF();
                InterfaceC1579180r5V interfaceC1579180r5V3 = this.q;
                if (interfaceC1579180r5V3 != null) {
                    jLJIIIZ = interfaceC1579180r5V3.LJIIIZ();
                } else {
                    jLJIIIZ = -1;
                }
                handlerLJII.postDelayed(runnableLJFF, jLJIIIZ - System.currentTimeMillis());
                return;
            }
            LJIIIZ("[tryShowGreetingEmoji], can not show");
            QmiHandler.removeCallbacks2(LJII(), LJFF());
        }
    }

    @Override // X.InterfaceC1575560qzf
    public final void LIZIZ(ContainerType type, ViewGroup container, InterfaceC1576200r0h callback) {
        ContainerType containerTypeLIZ;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("register ");
        sb.append(type);
        LJIIIZ(StringBuilderCache.release(sb));
        int iLJI = LJI(type);
        if (this.f6598t[iLJI] != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("GreetingManager: register ");
            sb2.append(type);
            sb2.append(" twice");
            LJIIIZ(StringBuilderCache.release(sb2));
            return;
        }
        C1579060r5J c1579060r5J = new C1579060r5J(type, container, callback);
        this.f6598t[iLJI] = c1579060r5J;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJ = ChatChannelUtils.LJ(this.c);
        if (interfaceC1162204ZtLJ != null && interfaceC1162204ZtLJ.getValue().booleanValue()) {
            containerTypeLIZ = ContainerType.MultiTab;
        } else {
            containerTypeLIZ = ChatChannelUtils.LIZ(this.c);
        }
        if (type == containerTypeLIZ) {
            LJIIIIZZ(c1579060r5J);
        }
    }

    public ChatChannelGreetingManager(Context context, RoomContext roomContext, InterfaceC1579000r5D channelManager, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(channelManager, "channelManager");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = channelManager;
        this.b = dataCenter;
        this.c = roomContext;
        this.d = context;
        this.e = UtilityKotlinExtentionsKt.LJIIJ(34);
        this.f = UtilityKotlinExtentionsKt.LJIIJ(4);
        boolean z = C636650OrM.LIZ;
        this.g = C636650OrM.LJII * 1000;
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 231));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 232));
        this.k = true;
        this.o = -1L;
        this.p = LazyKt__LazyJVMKt.lazy((ChatChannelGreetingManager$mainHandler$2) new Function0<Handler>() { // from class: com.bytedance.android.livesdk.interactivity.chatchannel.manager.ChatChannelGreetingManager$mainHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "ChatChannelGreetingManager$mainHandler$2_invoke");
                return transmitHandler;
            }
        });
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 233));
        this.s = new CompositeDisposable();
        C1579060r5J[] c1579060r5JArr = new C1579060r5J[2];
        int i = 0;
        do {
            c1579060r5JArr[i] = null;
            i++;
        } while (i < 2);
        this.f6598t = c1579060r5JArr;
    }
}
