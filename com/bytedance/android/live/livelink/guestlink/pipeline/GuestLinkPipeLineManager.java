package com.bytedance.android.live.livelink.guestlink.pipeline;

import X.AbstractC299700Bi9;
import X.C299110BhC;
import X.C299350Bha;
import X.C299410Bhg;
import X.C299420Bhh;
import X.C299440Bhj;
import X.C299650Bi4;
import X.C299720BiB;
import X.InterfaceC299490Bho;
import X.InterfaceC299520Bhr;
import X.InterfaceC299540Bht;
import X.InterfaceC299630Bi2;
import X.InterfaceC299640Bi3;
import X.InterfaceC299660Bi5;
import X.InterfaceC299670Bi6;
import X.InterfaceC299690Bi8;
import X.InterfaceC299710BiA;
import X.InterfaceC299770BiG;
import X.InterfaceC299850BiO;
import X.RunnableC299480Bhn;
import android.content.Context;
import com.bytedance.android.live.base.model.message.guestlink.IGuestLinkChannelInfo;
import com.bytedance.android.live.base.model.message.guestlink.ILinkmicGuestLinkMessage;
import com.bytedance.android.live.base.model.message.guestlink.ILinkmicGuestLinkUser;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.plantform.linksecurity.LinkSecurityManager;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.OperateType;
import com.bytedance.android.live.livelink.api.guestlink.model.ChannelFinishReason;
import com.bytedance.android.live.livelink.guestlink.pipeline.GuestLinkPipeLineManager;
import com.bytedance.android.livesdk.multilink.base.model.guestlink.IGuestLinkEnterChannelResponse;
import com.bytedance.android.livesdk.utils.TimeUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class GuestLinkPipeLineManager extends AbstractC299700Bi9 implements InterfaceC299850BiO {
    public final Context LIZIZ;
    public final InterfaceC299710BiA LIZJ;
    public final InterfaceC299640Bi3 LIZLLL;
    public final InterfaceC299690Bi8 LJ;
    public final InterfaceC299630Bi2 LJFF;
    public final InterfaceC299520Bhr LJI;
    public final Lazy LJII;
    public C299720BiB LJIIIIZZ;
    public Long LJIIIZ;
    public Long LJIIJ;
    public RunnableC299480Bhn LJIIJJI;
    public final C299440Bhj LJIIL;

    @Override // X.AbstractC299700Bi9, X.InterfaceC299870BiQ
    public final void LIZIZ() {
        this.LJ.LJJIIZ(this.LJIIL);
    }

    @Override // X.InterfaceC299850BiO
    public final C299410Bhg LJIJJLI() {
        return LJJIJIIJIL();
    }

    public final C299410Bhg LJJIJIIJIL() {
        return (C299410Bhg) this.LJII.getValue();
    }

    @Override // X.InterfaceC299850BiO
    public final boolean LJIIIIZZ() {
        Long l;
        boolean zLJJIJ = this.LJFF.LJJIJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkChannel: ");
        sb.append(zLJJIJ);
        ALogger.i("GuestLinkPipeLineManager", StringBuilderCache.release(sb));
        if (!zLJJIJ && (l = this.LJIIIZ) != null) {
            long jLongValue = l.longValue();
            Long l2 = this.LJIIJ;
            if (l2 != null) {
                LJI(jLongValue, l2.longValue(), "checkChannelFailed", ChannelFinishReason.CLIENT_CHECK.getRequestSource(), false);
            }
        }
        return zLJJIJ;
    }

    @Override // X.AbstractC299700Bi9, X.InterfaceC299870BiQ
    public final void detach() {
        super.detach();
        LJIILIIL("GuestLinkPipeLineManager#detach");
        this.LJ.LJJIII(this.LJIIL);
        LJJIJIIJIL().LIZ();
        RunnableC299480Bhn runnableC299480Bhn = this.LJIIJJI;
        if (runnableC299480Bhn != null) {
            MainThreadPostUtils.LIZLLL(runnableC299480Bhn);
            this.LJIIJJI = null;
        }
    }

    @Override // X.InterfaceC299850BiO
    public final void LJIIZILJ(C299720BiB linkConfig) {
        Intrinsics.checkNotNullParameter(linkConfig, "linkConfig");
        this.LJIIIIZZ = linkConfig;
    }

    @Override // X.InterfaceC299850BiO
    public final void LIZJ(C299350Bha listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C299720BiB c299720BiB = this.LJIIIIZZ;
        if (c299720BiB != null) {
            Iterator<C299650Bi4> it = c299720BiB.LIZ.iterator();
            while (it.hasNext()) {
                C299650Bi4 next = it.next();
                if (Intrinsics.areEqual(next.LIZ, listener)) {
                    if (next != null) {
                        c299720BiB.LIZ.remove(next);
                        return;
                    }
                    return;
                }
            }
        }
    }

    @Override // X.InterfaceC299850BiO
    public final void LJIILIIL(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (LJJIJIIJIL().LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("releaseRtcEngine, reason: ");
            sb.append(source);
            ALogger.i("GuestLinkPipeLineManager", StringBuilderCache.release(sb));
            this.LJFF.LJII();
            this.LJFF.destroyEngine();
            this.LJI.release();
        }
    }

    public final void LJJIJIL(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("releaseChannel, reason: ");
        sb.append(str);
        ALogger.i("GuestLinkPipeLineManager", StringBuilderCache.release(sb));
        RunnableC299480Bhn runnableC299480Bhn = this.LJIIJJI;
        if (runnableC299480Bhn != null) {
            MainThreadPostUtils.LIZLLL(runnableC299480Bhn);
            this.LJIIJJI = null;
        }
        if (LJJIJIIJIL().LIZ) {
            IGuestLinkChannelInfo iGuestLinkChannelInfo = LJJIJIIJIL().LJFF;
            if (!(iGuestLinkChannelInfo instanceof C299420Bhh) && iGuestLinkChannelInfo != null) {
                LJI(LinkSecurityManager.LIZJ(), iGuestLinkChannelInfo.d, str, ChannelFinishReason.CLIENT_CHECK.getRequestSource(), false);
            }
        }
        if (LJJIJIIJIL().LIZJ) {
            IGuestLinkChannelInfo iGuestLinkChannelInfo2 = LJJIJIIJIL().LJFF;
            if (!(iGuestLinkChannelInfo2 instanceof C299420Bhh) && iGuestLinkChannelInfo2 != null) {
                LJIIJJI(LinkSecurityManager.LIZJ(), iGuestLinkChannelInfo2.d, str, false);
            }
        }
    }

    @Override // X.InterfaceC299850BiO
    public final void LJ(int i, C299110BhC c299110BhC) {
        this.LIZJ.LJIILLIIL(this.LIZIZ, OperateType.JOIN, i, c299110BhC);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002b, code lost:
    
        r4.LIZ.add(new X.C299650Bi4(r6, r7));
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0035, code lost:
    
        return;
     */
    @Override // X.InterfaceC299850BiO
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(X.C299350Bha r6, boolean r7) {
        /*
            r5 = this;
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            X.0BiB r4 = r5.LJIIIIZZ
            if (r4 == 0) goto L2a
            java.util.concurrent.CopyOnWriteArraySet<X.0Bi4> r0 = r4.LIZ
            java.util.Iterator r3 = r0.iterator()
        Lf:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L2b
            java.lang.Object r2 = r3.next()
            r1 = r2
            X.0Bi4 r1 = (X.C299650Bi4) r1
            X.0Bi7 r0 = r1.LIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r0 == 0) goto Lf
            boolean r0 = r1.LIZIZ
            if (r0 != r7) goto Lf
            if (r2 == 0) goto L2b
        L2a:
            return
        L2b:
            java.util.concurrent.CopyOnWriteArraySet<X.0Bi4> r1 = r4.LIZ
            X.0Bi4 r0 = new X.0Bi4
            r0.<init>(r6, r7)
            r1.add(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.livelink.guestlink.pipeline.GuestLinkPipeLineManager.LIZLLL(X.0Bha, boolean):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [X.0Bhs] */
    @Override // X.InterfaceC299850BiO
    public final void enterChannel(final long j, final long j2, long j3, long j4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enterChannel, roomId: ");
        sb.append(j);
        sb.append(", curChannelId: ");
        sb.append(j2);
        sb.append(", toChannelId: ");
        sb.append(j3);
        sb.append(", enterType: ");
        sb.append(j4);
        ALogger.i("GuestLinkPipeLineManager", StringBuilderCache.release(sb));
        this.LIZLLL.LJIJI(j, j2, j3, j4, new InterfaceC299540Bht() { // from class: X.0Bhs
            @Override // X.InterfaceC299540Bht
            public final void LJIJI(long j5, Throwable throwable, long j6) {
                CopyOnWriteArraySet<C299650Bi4> copyOnWriteArraySet;
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onEnterChannelFailed, duration: ");
                sb2.append(j5);
                ALogger.e("GuestLinkPipeLineManager", StringBuilderCache.release(sb2), throwable);
                if (j6 == 3) {
                    this.LIZ.LJJIJIIJIL().LIZJ = false;
                }
                C299720BiB c299720BiB = this.LIZ.LJIIIIZZ;
                if (c299720BiB != null && (copyOnWriteArraySet = c299720BiB.LIZ) != null) {
                    Iterator<C299650Bi4> it = copyOnWriteArraySet.iterator();
                    while (it.hasNext()) {
                        it.next().LIZ.LJIJI(j5, throwable, j6);
                    }
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC299540Bht
            public final void LJIIJ(long j5, C12M5<? extends IGuestLinkEnterChannelResponse> response, long j6) {
                IGuestLinkChannelInfo iGuestLinkChannelInfo;
                final IGuestLinkChannelInfo iGuestLinkChannelInfo2;
                CopyOnWriteArraySet<C299650Bi4> copyOnWriteArraySet;
                IGuestLinkChannelInfo iGuestLinkChannelInfo3;
                Intrinsics.checkNotNullParameter(response, "response");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onEnterChannelSuccess, duration: ");
                sb2.append(j5);
                ALogger.i("GuestLinkPipeLineManager", StringBuilderCache.release(sb2));
                if (j6 == 1 || j6 == 2) {
                    ALogger.i("GuestLinkPipeLineManager", "onEnterChannelSuccess, leaveChannel");
                    this.LIZ.LIZLLL.LJJ(j, j2, "enterChannelUpDown", null);
                }
                this.LIZ.LJJIJIIJIL().LIZJ = true;
                IGuestLinkEnterChannelResponse iGuestLinkEnterChannelResponse = (IGuestLinkEnterChannelResponse) response.LIZJ;
                if (iGuestLinkEnterChannelResponse != null) {
                    this.LIZ.LJJIJIIJIL().LIZLLL = iGuestLinkEnterChannelResponse;
                }
                IGuestLinkEnterChannelResponse iGuestLinkEnterChannelResponse2 = (IGuestLinkEnterChannelResponse) response.LIZJ;
                if (iGuestLinkEnterChannelResponse2 != null && (iGuestLinkChannelInfo3 = iGuestLinkEnterChannelResponse2.b) != null) {
                    this.LIZ.LJJIJIIJIL().LIZIZ(iGuestLinkChannelInfo3, "enterChannel");
                }
                C299720BiB c299720BiB = this.LIZ.LJIIIIZZ;
                if (c299720BiB != null && (copyOnWriteArraySet = c299720BiB.LIZ) != null) {
                    Iterator<C299650Bi4> it = copyOnWriteArraySet.iterator();
                    while (it.hasNext()) {
                        it.next().LIZ.LJIIJ(j5, response, j6);
                    }
                }
                IGuestLinkEnterChannelResponse iGuestLinkEnterChannelResponse3 = (IGuestLinkEnterChannelResponse) response.LIZJ;
                if (iGuestLinkEnterChannelResponse3 != null && (iGuestLinkChannelInfo2 = iGuestLinkEnterChannelResponse3.b) != null) {
                    final GuestLinkPipeLineManager guestLinkPipeLineManager = this.LIZ;
                    final long j7 = j;
                    guestLinkPipeLineManager.LJI.LJIILL(iGuestLinkChannelInfo2.g, iGuestLinkChannelInfo2.h);
                    guestLinkPipeLineManager.LJI.LJJIIJ(new InterfaceC299550Bhu() { // from class: X.0Bhm
                        @Override // X.InterfaceC299550Bhu
                        public final void onCountDownEnd() {
                            CopyOnWriteArraySet<C299650Bi4> copyOnWriteArraySet2;
                            guestLinkPipeLineManager.LJIIJJI(j7, iGuestLinkChannelInfo2.d, "onCountDownEnd", true);
                            C299720BiB c299720BiB2 = guestLinkPipeLineManager.LJIIIIZZ;
                            if (c299720BiB2 != null && (copyOnWriteArraySet2 = c299720BiB2.LIZ) != null) {
                                Iterator<C299650Bi4> it2 = copyOnWriteArraySet2.iterator();
                                while (it2.hasNext()) {
                                    it2.next().LIZ.onCountDownEnd();
                                }
                            }
                        }

                        @Override // X.InterfaceC299550Bhu
                        public final void LJIILL(long j8, long j9) {
                            CopyOnWriteArraySet<C299650Bi4> copyOnWriteArraySet2;
                            C299720BiB c299720BiB2 = guestLinkPipeLineManager.LJIIIIZZ;
                            if (c299720BiB2 != null && (copyOnWriteArraySet2 = c299720BiB2.LIZ) != null) {
                                Iterator<C299650Bi4> it2 = copyOnWriteArraySet2.iterator();
                                while (it2.hasNext()) {
                                    it2.next().LIZ.LJIILL(j8, j9);
                                }
                            }
                        }
                    });
                }
                IGuestLinkEnterChannelResponse iGuestLinkEnterChannelResponse4 = (IGuestLinkEnterChannelResponse) response.LIZJ;
                if (iGuestLinkEnterChannelResponse4 != null && (iGuestLinkChannelInfo = iGuestLinkEnterChannelResponse4.b) != null) {
                    this.LIZ.LJ.LJIL(iGuestLinkChannelInfo.d, "enterChannel");
                }
            }
        });
    }

    @Override // X.InterfaceC299850BiO
    public final void LJIIJJI(long j, long j2, String source, boolean z) {
        Intrinsics.checkNotNullParameter(source, "source");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("leaveChannel, roomId: ");
        sb.append(j);
        sb.append(", channelId: ");
        sb.append(j2);
        sb.append(", source: ");
        sb.append(source);
        sb.append(", needSendLeaveChannelReq: ");
        sb.append(z);
        ALogger.i("GuestLinkPipeLineManager", StringBuilderCache.release(sb));
        if (!LJJIJIIJIL().LIZJ) {
            ALogger.e("GuestLinkPipeLineManager", "leaveChannel return, cause: isEnterChannel is false");
            return;
        }
        LJJIJIIJIL().LIZJ = false;
        if (z) {
            this.LIZLLL.LJJ(j, j2, source, new InterfaceC299670Bi6() { // from class: X.0Bhy
                @Override // X.InterfaceC299670Bi6
                public final void LJIILJJIL(long j3, C12M5<? extends C2521009nZ> response) {
                    CopyOnWriteArraySet<C299650Bi4> copyOnWriteArraySet;
                    Intrinsics.checkNotNullParameter(response, "response");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onLeaveChannelSuccess, duration: ");
                    sb2.append(j3);
                    ALogger.i("GuestLinkPipeLineManager", StringBuilderCache.release(sb2));
                    C299720BiB c299720BiB = this.LIZ.LJIIIIZZ;
                    if (c299720BiB != null && (copyOnWriteArraySet = c299720BiB.LIZ) != null) {
                        Iterator<C299650Bi4> it = copyOnWriteArraySet.iterator();
                        while (it.hasNext()) {
                            it.next().LIZ.LJIILJJIL(j3, response);
                        }
                    }
                }

                @Override // X.InterfaceC299670Bi6
                public final void LJIILLIIL(long j3, Throwable throwable) {
                    CopyOnWriteArraySet<C299650Bi4> copyOnWriteArraySet;
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onLeaveChannelFailed, duration: ");
                    sb2.append(j3);
                    ALogger.e("GuestLinkPipeLineManager", StringBuilderCache.release(sb2), throwable);
                    C299720BiB c299720BiB = this.LIZ.LJIIIIZZ;
                    if (c299720BiB != null && (copyOnWriteArraySet = c299720BiB.LIZ) != null) {
                        Iterator<C299650Bi4> it = copyOnWriteArraySet.iterator();
                        while (it.hasNext()) {
                            it.next().LIZ.LJIILLIIL(j3, throwable);
                        }
                    }
                }
            });
        }
        LJJIJIIJIL().LIZ();
        this.LJI.release();
        this.LJ.LJIIJ("leaveChannel");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [X.0Bhx] */
    @Override // X.InterfaceC299850BiO
    public final void LJIIL(long j, long j2, String source, String requestSource) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(requestSource, "requestSource");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendFinishChannelReq, roomId: ");
        sb.append(j);
        sb.append(", channelId: ");
        sb.append(j2);
        sb.append(", source: ");
        sb.append(source);
        sb.append(", requestSource: ");
        sb.append(requestSource);
        ALogger.i("GuestLinkPipeLineManager", StringBuilderCache.release(sb));
        this.LIZLLL.LJJIFFI(j, j2, source, requestSource, new InterfaceC299660Bi5() { // from class: X.0Bhx
            @Override // X.InterfaceC299660Bi5
            public final void LJIILIIL(long j3, Throwable throwable) {
                CopyOnWriteArraySet<C299650Bi4> copyOnWriteArraySet;
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("sendFinishChannelReq failed, duration: ");
                sb2.append(j3);
                ALogger.e("GuestLinkPipeLineManager", StringBuilderCache.release(sb2), throwable);
                C299720BiB c299720BiB = this.LIZ.LJIIIIZZ;
                if (c299720BiB != null && (copyOnWriteArraySet = c299720BiB.LIZ) != null) {
                    Iterator<C299650Bi4> it = copyOnWriteArraySet.iterator();
                    while (it.hasNext()) {
                        it.next().LIZ.LJIILIIL(j3, throwable);
                    }
                }
            }

            @Override // X.InterfaceC299660Bi5
            public final void LJII(long j3, String requestSource2, C12M5<? extends C2520809nX> response) {
                CopyOnWriteArraySet<C299650Bi4> copyOnWriteArraySet;
                Intrinsics.checkNotNullParameter(requestSource2, "requestSource");
                Intrinsics.checkNotNullParameter(response, "response");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("sendFinishChannelReq success, duration: ");
                sb2.append(j3);
                ALogger.i("GuestLinkPipeLineManager", StringBuilderCache.release(sb2));
                C299720BiB c299720BiB = this.LIZ.LJIIIIZZ;
                if (c299720BiB != null && (copyOnWriteArraySet = c299720BiB.LIZ) != null) {
                    Iterator<C299650Bi4> it = copyOnWriteArraySet.iterator();
                    while (it.hasNext()) {
                        it.next().LIZ.LJII(j3, requestSource2, response);
                    }
                }
            }
        });
    }

    @Override // X.InterfaceC299850BiO
    public final void LJI(long j, long j2, String source, String requestSource, boolean z) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(requestSource, "requestSource");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("finishChannel, roomId: ");
        sb.append(j);
        sb.append(", channelId: ");
        sb.append(j2);
        sb.append(", reason: ");
        sb.append(source);
        sb.append(", requestSource: ");
        sb.append(requestSource);
        sb.append(", needSendFinishChannelReq: ");
        sb.append(z);
        ALogger.i("GuestLinkPipeLineManager", StringBuilderCache.release(sb));
        if (z) {
            LJIIL(j, j2, source, requestSource);
        }
        RunnableC299480Bhn runnableC299480Bhn = this.LJIIJJI;
        if (runnableC299480Bhn != null) {
            MainThreadPostUtils.LIZLLL(runnableC299480Bhn);
            this.LJIIJJI = null;
        }
        LJIILIIL(source);
        this.LJ.LJIIJ("finishChannel");
        this.LJI.release();
        LJJIJIIJIL().LIZ();
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0Bhj] */
    public GuestLinkPipeLineManager(Context context, InterfaceC299710BiA permissionManager, InterfaceC299640Bi3 apiManager, InterfaceC299690Bi8 msgManager, InterfaceC299630Bi2 mediaManager, InterfaceC299520Bhr countDownManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(permissionManager, "permissionManager");
        Intrinsics.checkNotNullParameter(apiManager, "apiManager");
        Intrinsics.checkNotNullParameter(msgManager, "msgManager");
        Intrinsics.checkNotNullParameter(mediaManager, "mediaManager");
        Intrinsics.checkNotNullParameter(countDownManager, "countDownManager");
        this.LIZIZ = context;
        this.LIZJ = permissionManager;
        this.LIZLLL = apiManager;
        this.LJ = msgManager;
        this.LJFF = mediaManager;
        this.LJI = countDownManager;
        this.LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(165));
        this.LJIIL = new InterfaceC299490Bho() { // from class: X.0Bhj
            @Override // X.InterfaceC299490Bho
            public final void LJI(ILinkmicGuestLinkMessage msg) {
                C2520309nS c2520309nS;
                String str;
                String str2;
                String str3;
                IGuestLinkChannelInfo iGuestLinkChannelInfo;
                CopyOnWriteArraySet<C299650Bi4> copyOnWriteArraySet;
                Intrinsics.checkNotNullParameter(msg, "msg");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("received LinkmicGuestLinkMessage, msgType: ");
                sb.append(msg.b);
                sb.append(", messageId: ");
                sb.append(msg.getMessageId());
                ALogger.i("GuestLinkPipeLineManager", StringBuilderCache.release(sb));
                C299720BiB c299720BiB = this.LIZ.LJIIIIZZ;
                if (c299720BiB != null && (copyOnWriteArraySet = c299720BiB.LIZ) != null) {
                    Iterator<C299650Bi4> it = copyOnWriteArraySet.iterator();
                    while (it.hasNext()) {
                        it.next().LIZ.LJI(msg);
                    }
                }
                int i = msg.b;
                if (i == ILinkmicGuestLinkMessage.LinkChannelMessageType.LinkmicGuestLink_ChannelInfoUpdate.getValue()) {
                    ILinkmicGuestLinkMessage.ILinkmicGuestChannelInfoUpdateContent iLinkmicGuestChannelInfoUpdateContent = msg.j;
                    if (iLinkmicGuestChannelInfoUpdateContent != null && (iGuestLinkChannelInfo = iLinkmicGuestChannelInfoUpdateContent.b) != null) {
                        this.LIZ.LJJIJIIJIL().LIZIZ(iGuestLinkChannelInfo, "LinkmicGuestLink_ChannelInfoUpdate");
                        return;
                    }
                    return;
                }
                if (i == ILinkmicGuestLinkMessage.LinkChannelMessageType.LinkmicGuestLink_ChannelFinish.getValue()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("received LinkmicGuestLinkMessage, finish_channel_content: ");
                    sb2.append(msg.i);
                    ALogger.i("GuestLinkPipeLineManager", StringBuilderCache.release(sb2));
                    if (this.LIZ.LJJIJIIJIL().LIZ) {
                        C2520309nS c2520309nS2 = msg.i;
                        if (c2520309nS2 != null && (str3 = c2520309nS2.c) != null && str3.length() > 0) {
                            ToastUtil.centerToast(str3);
                        }
                    } else if (this.LIZ.LJJIJIIJIL().LIZJ && (c2520309nS = msg.i) != null && (str = c2520309nS.d) != null && str.length() > 0) {
                        ToastUtil.centerToast(str);
                    }
                    GuestLinkPipeLineManager guestLinkPipeLineManager = this.LIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("LinkmicGuestLink_ChannelFinish#");
                    C2520309nS c2520309nS3 = msg.i;
                    if (c2520309nS3 != null) {
                        str2 = c2520309nS3.b;
                    } else {
                        str2 = null;
                    }
                    sb3.append(str2);
                    guestLinkPipeLineManager.LJJIJIL(StringBuilderCache.release(sb3));
                    return;
                }
                if (i != ILinkmicGuestLinkMessage.LinkChannelMessageType.LinkmicGuestLink_Finish.getValue()) {
                    return;
                }
                this.LIZ.LJJIJIL("LinkmicGuestLink_Finish");
            }
        };
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [X.0Bi0] */
    @Override // X.InterfaceC299850BiO
    public final void LJFF(final long j, final long j2, final int i, final int i2, final String rtcExtInfo, final String str, long j3, boolean z) {
        Intrinsics.checkNotNullParameter(rtcExtInfo, "rtcExtInfo");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("joinChannel, roomId: ");
        sb.append(j);
        sb.append(", channelId: ");
        sb.append(j2);
        sb.append(", rtcExtInfo: ");
        sb.append(rtcExtInfo);
        sb.append(", liveCoreInfo: ");
        sb.append(str);
        sb.append(", needCheckPermission: ");
        sb.append(z);
        ALogger.i("GuestLinkPipeLineManager", StringBuilderCache.release(sb));
        this.LJI.LJIIIZ(j3);
        LJJIJIIJIL().LIZ = true;
        LJJIJIIJIL().LIZIZ = true;
        this.LJIIIZ = Long.valueOf(j);
        this.LJIIJ = Long.valueOf(j2);
        final ?? r4 = new Runnable(j2, j, i, i2, rtcExtInfo, str) { // from class: X.0Bi0
            public CallbackRunnable _d_p;
            public final /* synthetic */ long b;
            public final /* synthetic */ long c;
            public final /* synthetic */ int d;
            public final /* synthetic */ int e;
            public final /* synthetic */ String f;

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v8, types: [X.0Bi1] */
            /* JADX WARN: Type inference failed for: r11v0, types: [X.0Bhz] */
            /* JADX WARN: Type inference failed for: r3v1, types: [X.0Bhp] */
            @Override // java.lang.Runnable
            public final void run() {
                ALogger.i("GuestLinkPipeLineManager", "start joinChannelTask");
                this.a.LJ.LJIL(this.b, "joinChannel");
                final GuestLinkPipeLineManager guestLinkPipeLineManager = this.a;
                long j4 = this.c;
                long j5 = this.b;
                int i3 = this.d;
                final int i4 = this.e;
                guestLinkPipeLineManager.getClass();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("sendJoinChannelReq, roomId: ");
                sb2.append(j4);
                sb2.append(", channelId: ");
                sb2.append(j5);
                ALogger.i("GuestLinkPipeLineManager", StringBuilderCache.release(sb2));
                guestLinkPipeLineManager.LIZLLL.LJJIIZI(j4, j5, i3, new InterfaceC299570Bhw() { // from class: X.0Bhz
                    @Override // X.InterfaceC299570Bhw
                    public final void LLFII(long j6, Throwable throwable) {
                        CopyOnWriteArraySet<C299650Bi4> copyOnWriteArraySet;
                        Intrinsics.checkNotNullParameter(throwable, "throwable");
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("sendJoinChannelReq failed, duration: ");
                        sb3.append(j6);
                        ALogger.e("GuestLinkPipeLineManager", StringBuilderCache.release(sb3), throwable);
                        guestLinkPipeLineManager.LJIILIIL("sendJoinChannelReqFailed");
                        guestLinkPipeLineManager.LJI.release();
                        guestLinkPipeLineManager.LJ.LJIIJ("onJoinChannelFailed");
                        guestLinkPipeLineManager.LJJIJIIJIL().LIZ();
                        C299720BiB c299720BiB = guestLinkPipeLineManager.LJIIIIZZ;
                        if (c299720BiB != null && (copyOnWriteArraySet = c299720BiB.LIZ) != null) {
                            Iterator<C299650Bi4> it = copyOnWriteArraySet.iterator();
                            while (it.hasNext()) {
                                it.next().LIZ.LLFII(j6, throwable);
                            }
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:53:0x00f6  */
                    @Override // X.InterfaceC299570Bhw
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LLZZ(long r12, X.C12M5<? extends com.bytedance.android.livesdk.multilink.base.model.guestlink.IGuestLinkJoinLinkedChannelResponse> r14) {
                        /*
                            Method dump skipped, instructions count: 291
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C299600Bhz.LLZZ(long, X.12M5):void");
                    }
                });
                final GuestLinkPipeLineManager guestLinkPipeLineManager2 = this.a;
                final long j6 = this.c;
                final long j7 = this.b;
                String str2 = this.f;
                guestLinkPipeLineManager2.getClass();
                ALogger.i("GuestLinkPipeLineManager", "startRtcEngine");
                guestLinkPipeLineManager2.LJFF.LJJII(new InterfaceC299510Bhq() { // from class: X.0Bhp
                    @Override // X.InterfaceC299510Bhq
                    public final void LJFF() {
                        CopyOnWriteArraySet<C299650Bi4> copyOnWriteArraySet;
                        ALogger.e("GuestLinkPipeLineManager", "startRtcEngine onInitFailed");
                        guestLinkPipeLineManager2.LJI(j6, j7, "onInitFailed", ChannelFinishReason.SELF_RTC_EXCEPTION.getRequestSource(), true);
                        C299720BiB c299720BiB = guestLinkPipeLineManager2.LJIIIIZZ;
                        if (c299720BiB != null && (copyOnWriteArraySet = c299720BiB.LIZ) != null) {
                            Iterator<C299650Bi4> it = copyOnWriteArraySet.iterator();
                            while (it.hasNext()) {
                                it.next().LIZ.LJFF();
                            }
                        }
                    }

                    @Override // X.InterfaceC299510Bhq
                    public final void LJIIIZ() {
                        ALogger.i("GuestLinkPipeLineManager", "startRtcEngine onBothJoinRtcRoomSuccess");
                        guestLinkPipeLineManager2.LJI.setStartTime(TimeUtil.LIZJ());
                        InterfaceC299520Bhr interfaceC299520Bhr = guestLinkPipeLineManager2.LJI;
                        interfaceC299520Bhr.LJJIIJZLJL(interfaceC299520Bhr.LJIJ(), guestLinkPipeLineManager2.LJI.getStartTime());
                        final GuestLinkPipeLineManager guestLinkPipeLineManager3 = guestLinkPipeLineManager2;
                        InterfaceC299520Bhr interfaceC299520Bhr2 = guestLinkPipeLineManager3.LJI;
                        final long j8 = j6;
                        final long j9 = j7;
                        interfaceC299520Bhr2.LJJIIJ(new InterfaceC299550Bhu() { // from class: X.0Bhk
                            @Override // X.InterfaceC299550Bhu
                            public final void onCountDownEnd() {
                                CopyOnWriteArraySet<C299650Bi4> copyOnWriteArraySet;
                                List<ILinkmicGuestLinkUser> list;
                                ILinkmicGuestLinkUser iLinkmicGuestLinkUser;
                                IBaseUser iBaseUser;
                                IGuestLinkChannelInfo iGuestLinkChannelInfo = guestLinkPipeLineManager3.LJJIJIIJIL().LJFF;
                                String idString = null;
                                if (iGuestLinkChannelInfo instanceof C299420Bhh) {
                                    iGuestLinkChannelInfo = null;
                                }
                                boolean z2 = false;
                                if (iGuestLinkChannelInfo != null && (list = iGuestLinkChannelInfo.b) != null && list.size() == 2) {
                                    List<ILinkmicGuestLinkUser> list2 = iGuestLinkChannelInfo.b;
                                    if (list2 != null && (iLinkmicGuestLinkUser = (ILinkmicGuestLinkUser) CollectionsKt___CollectionsKt.getOrNull(list2, 0)) != null && (iBaseUser = iLinkmicGuestLinkUser.b) != null) {
                                        idString = iBaseUser.getIdString();
                                    }
                                    if (Intrinsics.areEqual(idString, LinkSecurityManager.LIZLLL())) {
                                        z2 = true;
                                        C293090BUa.LJ(true, iGuestLinkChannelInfo, "timeout", (TimeUtil.LIZJ() - iGuestLinkChannelInfo.h) / 1000);
                                    }
                                }
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("onCountDownEnd, needFinishChannel: ");
                                sb3.append(z2);
                                ALogger.i("GuestLinkPipeLineManager", StringBuilderCache.release(sb3));
                                if (z2) {
                                    guestLinkPipeLineManager3.LJI(j8, j9, "onCountDownEnd", ChannelFinishReason.CLIENT_TIME_OUT.getRequestSource(), true);
                                } else {
                                    guestLinkPipeLineManager3.LJIILIIL("onCountDownEnd");
                                }
                                C299720BiB c299720BiB = guestLinkPipeLineManager3.LJIIIIZZ;
                                if (c299720BiB != null && (copyOnWriteArraySet = c299720BiB.LIZ) != null) {
                                    Iterator<C299650Bi4> it = copyOnWriteArraySet.iterator();
                                    while (it.hasNext()) {
                                        it.next().LIZ.onCountDownEnd();
                                    }
                                }
                            }

                            @Override // X.InterfaceC299550Bhu
                            public final void LJIILL(long j10, long j11) {
                                CopyOnWriteArraySet<C299650Bi4> copyOnWriteArraySet;
                                C299720BiB c299720BiB = guestLinkPipeLineManager3.LJIIIIZZ;
                                if (c299720BiB != null && (copyOnWriteArraySet = c299720BiB.LIZ) != null) {
                                    Iterator<C299650Bi4> it = copyOnWriteArraySet.iterator();
                                    while (it.hasNext()) {
                                        it.next().LIZ.LJIILL(j10, j11);
                                    }
                                }
                            }
                        });
                    }

                    @Override // X.InterfaceC299510Bhq
                    public final void LJIJ() {
                        CopyOnWriteArraySet<C299650Bi4> copyOnWriteArraySet;
                        ALogger.e("GuestLinkPipeLineManager", "onSelfConnectionStateLostOrFailed");
                        guestLinkPipeLineManager2.LJI(j6, j7, "onSelfConnectionStateLostOrFailed", ChannelFinishReason.SELF_RTC_EXCEPTION.getRequestSource(), false);
                        C299720BiB c299720BiB = guestLinkPipeLineManager2.LJIIIIZZ;
                        if (c299720BiB != null && (copyOnWriteArraySet = c299720BiB.LIZ) != null) {
                            Iterator<C299650Bi4> it = copyOnWriteArraySet.iterator();
                            while (it.hasNext()) {
                                it.next().LIZ.LJIJ();
                            }
                        }
                    }

                    @Override // X.InterfaceC299510Bhq
                    public final void onInitSuccess() {
                        CopyOnWriteArraySet<C299650Bi4> copyOnWriteArraySet;
                        ALogger.i("GuestLinkPipeLineManager", "startRtcEngine onInitSuccess");
                        C299720BiB c299720BiB = guestLinkPipeLineManager2.LJIIIIZZ;
                        if (c299720BiB != null && (copyOnWriteArraySet = c299720BiB.LIZ) != null) {
                            Iterator<C299650Bi4> it = copyOnWriteArraySet.iterator();
                            while (it.hasNext()) {
                                it.next().LIZ.onInitSuccess();
                            }
                        }
                    }

                    @Override // X.InterfaceC299510Bhq
                    public final void LIZ(String str3) {
                        CopyOnWriteArraySet<C299650Bi4> copyOnWriteArraySet;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("startRtcEngine onRemoteRtcUserJoined, rtcUserId: ");
                        sb3.append(str3);
                        ALogger.i("GuestLinkPipeLineManager", StringBuilderCache.release(sb3));
                        C299720BiB c299720BiB = guestLinkPipeLineManager2.LJIIIIZZ;
                        if (c299720BiB != null && (copyOnWriteArraySet = c299720BiB.LIZ) != null) {
                            Iterator<C299650Bi4> it = copyOnWriteArraySet.iterator();
                            while (it.hasNext()) {
                                it.next().LIZ.LIZ(str3);
                            }
                        }
                    }

                    @Override // X.InterfaceC299510Bhq
                    public final void LJIJJ(String rtcRoomId) {
                        CopyOnWriteArraySet<C299650Bi4> copyOnWriteArraySet;
                        Intrinsics.checkNotNullParameter(rtcRoomId, "rtcRoomId");
                        ALogger.i("GuestLinkPipeLineManager", "startRtcEngine onSelfLeaveRtcRoomSuccess");
                        C299720BiB c299720BiB = guestLinkPipeLineManager2.LJIIIIZZ;
                        if (c299720BiB != null && (copyOnWriteArraySet = c299720BiB.LIZ) != null) {
                            Iterator<C299650Bi4> it = copyOnWriteArraySet.iterator();
                            while (it.hasNext()) {
                                it.next().LIZ.LJIJJ(rtcRoomId);
                            }
                        }
                    }

                    @Override // X.InterfaceC299510Bhq
                    public final void LJIIL(String rtcRoomId, int i5) {
                        CopyOnWriteArraySet<C299650Bi4> copyOnWriteArraySet;
                        Intrinsics.checkNotNullParameter(rtcRoomId, "rtcRoomId");
                        ALogger.e("GuestLinkPipeLineManager", "startRtcEngine onSelfJoinRtcRoomFailed");
                        guestLinkPipeLineManager2.LJI(j6, j7, "onSelfJoinRtcRoomFailed", ChannelFinishReason.SELF_RTC_EXCEPTION.getRequestSource(), true);
                        C299720BiB c299720BiB = guestLinkPipeLineManager2.LJIIIIZZ;
                        if (c299720BiB != null && (copyOnWriteArraySet = c299720BiB.LIZ) != null) {
                            Iterator<C299650Bi4> it = copyOnWriteArraySet.iterator();
                            while (it.hasNext()) {
                                it.next().LIZ.LJIIL(rtcRoomId, i5);
                            }
                        }
                    }

                    @Override // X.InterfaceC299510Bhq
                    public final void LIZJ(String rtcRoomId, String rtcUserId) {
                        CopyOnWriteArraySet<C299650Bi4> copyOnWriteArraySet;
                        Intrinsics.checkNotNullParameter(rtcRoomId, "rtcRoomId");
                        Intrinsics.checkNotNullParameter(rtcUserId, "rtcUserId");
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("startRtcEngine onSelfJoinRtcRoomSuccess, rtcRoomId: ");
                        sb3.append(rtcRoomId);
                        sb3.append(", rtcUserId: ");
                        sb3.append(rtcUserId);
                        ALogger.i("GuestLinkPipeLineManager", StringBuilderCache.release(sb3));
                        C299720BiB c299720BiB = guestLinkPipeLineManager2.LJIIIIZZ;
                        if (c299720BiB != null && (copyOnWriteArraySet = c299720BiB.LIZ) != null) {
                            Iterator<C299650Bi4> it = copyOnWriteArraySet.iterator();
                            while (it.hasNext()) {
                                it.next().LIZ.LIZJ(rtcRoomId, rtcUserId);
                            }
                        }
                    }

                    /* JADX WARN: Type inference failed for: r2v1, types: [X.0Bhn, java.lang.Runnable] */
                    @Override // X.InterfaceC299510Bhq
                    public final void LJIIZILJ(String str3, int i5) {
                        CopyOnWriteArraySet<C299650Bi4> copyOnWriteArraySet;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("startRtcEngine onRemoteRtcUserLeave, rtcUserId: ");
                        sb3.append(str3);
                        sb3.append(", reason: ");
                        sb3.append(i5);
                        ALogger.e("GuestLinkPipeLineManager", StringBuilderCache.release(sb3));
                        if (i5 != 0) {
                            guestLinkPipeLineManager2.LJI(j6, j7, "onRemoteRtcUserLeave", ChannelFinishReason.REMOTE_USER_LEAVE.getRequestSource(), true);
                        } else {
                            guestLinkPipeLineManager2.LJIILIIL("onRemoteRtcUserLeave");
                            long j8 = C0Q6W.LJJIL().LIZJ;
                            if (j8 > 0) {
                                final GuestLinkPipeLineManager guestLinkPipeLineManager3 = guestLinkPipeLineManager2;
                                final long j9 = j6;
                                final long j10 = j7;
                                ?? r2 = new Runnable() { // from class: X.0Bhn
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        if (guestLinkPipeLineManager3.LJJIJIIJIL().LIZ) {
                                            guestLinkPipeLineManager3.LJI(j9, j10, "onRemoteRtcUserLeave#delay", ChannelFinishReason.REMOTE_USER_LEAVE.getRequestSource(), true);
                                        }
                                    }
                                };
                                guestLinkPipeLineManager3.LJIIJJI = r2;
                                MainThreadPostUtils.LIZJ(r2, j8);
                            }
                        }
                        C299720BiB c299720BiB = guestLinkPipeLineManager2.LJIIIIZZ;
                        if (c299720BiB != null && (copyOnWriteArraySet = c299720BiB.LIZ) != null) {
                            Iterator<C299650Bi4> it = copyOnWriteArraySet.iterator();
                            while (it.hasNext()) {
                                it.next().LIZ.LJIIZILJ(str3, i5);
                            }
                        }
                    }
                });
                guestLinkPipeLineManager2.LJFF.LIZ(new InterfaceC299760BiF() { // from class: X.0Bi1
                    @Override // X.InterfaceC299760BiF
                    public final void LIZIZ(boolean z2) {
                    }

                    @Override // X.InterfaceC299760BiF
                    public final void LIZLLL(boolean z2) {
                    }

                    @Override // X.InterfaceC299760BiF
                    public final void LJ() {
                    }

                    @Override // X.InterfaceC299760BiF
                    public final void LJIIIIZZ(String interactId, Boolean bool) {
                        CopyOnWriteArraySet<C299650Bi4> copyOnWriteArraySet;
                        InterfaceC299680Bi7 interfaceC299680Bi7;
                        Intrinsics.checkNotNullParameter(interactId, "interactId");
                        C299720BiB c299720BiB = guestLinkPipeLineManager2.LJIIIIZZ;
                        if (c299720BiB != null && (copyOnWriteArraySet = c299720BiB.LIZ) != null) {
                            Iterator<C299650Bi4> it = copyOnWriteArraySet.iterator();
                            while (it.hasNext()) {
                                C299650Bi4 next = it.next();
                                if (next != null && (interfaceC299680Bi7 = next.LIZ) != null) {
                                    interfaceC299680Bi7.LJIIIIZZ(interactId, bool);
                                }
                            }
                        }
                    }

                    @Override // X.InterfaceC299760BiF
                    public final void LJIIJJI(String[] strArr, boolean[] zArr, int[] iArr) {
                        CopyOnWriteArraySet<C299650Bi4> copyOnWriteArraySet;
                        InterfaceC299680Bi7 interfaceC299680Bi7;
                        C299720BiB c299720BiB = guestLinkPipeLineManager2.LJIIIIZZ;
                        if (c299720BiB != null && (copyOnWriteArraySet = c299720BiB.LIZ) != null) {
                            Iterator<C299650Bi4> it = copyOnWriteArraySet.iterator();
                            while (it.hasNext()) {
                                C299650Bi4 next = it.next();
                                if (next != null && (interfaceC299680Bi7 = next.LIZ) != null) {
                                    interfaceC299680Bi7.LJIIJJI(strArr, zArr, iArr);
                                }
                            }
                        }
                    }
                });
                guestLinkPipeLineManager2.LJFF.LJJI(str2);
            }
        };
        if (z) {
            this.LIZJ.LJIILLIIL(this.LIZIZ, OperateType.JOIN, i, new InterfaceC299770BiG() { // from class: X.0Bhv
                @Override // X.InterfaceC299770BiG
                public final void LLLLLLLLL(long j4, OperateType operationType) {
                    Intrinsics.checkNotNullParameter(operationType, "operationType");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onPermissionCheckSuccess, duration: ");
                    sb2.append(j4);
                    ALogger.i("GuestLinkPipeLineManager", StringBuilderCache.release(sb2));
                    r4.run();
                }

                @Override // X.InterfaceC299770BiG
                public final void LLLLL(long j4, OperateType operationType, BaseCheckException exception) {
                    CopyOnWriteArraySet<C299650Bi4> copyOnWriteArraySet;
                    Intrinsics.checkNotNullParameter(operationType, "operationType");
                    Intrinsics.checkNotNullParameter(exception, "exception");
                    this.LJJIJIIJIL().LIZ = false;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onPermissionCheckFailed, duration: ");
                    sb2.append(j4);
                    ALogger.e("GuestLinkPipeLineManager", StringBuilderCache.release(sb2), exception);
                    C299720BiB c299720BiB = this.LJIIIIZZ;
                    if (c299720BiB != null && (copyOnWriteArraySet = c299720BiB.LIZ) != null) {
                        Iterator<C299650Bi4> it = copyOnWriteArraySet.iterator();
                        while (it.hasNext()) {
                            it.next().LIZ.LLFII(j4, new Throwable("onPermissionCheckFailed"));
                        }
                    }
                }
            });
        } else {
            r4.run();
        }
    }
}
