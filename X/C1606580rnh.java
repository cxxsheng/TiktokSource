package X;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.interactivity.chatchannel.manager.ChatChannelAnimManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import java.util.PriorityQueue;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rnh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1606580rnh implements InterfaceC1580200r79 {
    public final Context LIZ;
    public final ViewGroup LIZIZ;
    public final long LIZJ;
    public final C1606590rni LIZLLL;
    public InterfaceC1605650rmC LJ;
    public boolean LJFF;
    public final RunnableC1606600rnj LJI;
    public final /* synthetic */ ChatChannelAnimManager LJII;

    @Override // X.InterfaceC1580200r79
    public final void release() {
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            this.LJII.LIZIZ().post(new Runnable() { // from class: X.0rnm
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.release();
                }
            });
            return;
        }
        ChatChannelAnimManager chatChannelAnimManager = this.LJII;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("release ");
        sb.append(this);
        String strRelease = StringBuilderCache.release(sb);
        chatChannelAnimManager.getClass();
        ChatChannelAnimManager.LIZJ(strRelease);
        if (this.LJFF) {
            this.LJFF = false;
            QmiHandler.removeCallbacks2(this.LJII.LIZIZ(), this.LJI);
        }
        InterfaceC1605650rmC interfaceC1605650rmC = this.LJ;
        if (interfaceC1605650rmC != null) {
            C2354331Gz6 c2354331Gz6 = (C2354331Gz6) interfaceC1605650rmC;
            c2354331Gz6.LIZIZ(this.LIZIZ);
            c2354331Gz6.LIZJ = null;
            c2354331Gz6.LIZLLL();
            this.LJ = null;
        }
        this.LJII.LIZLLL(this);
        this.LJII.LJ(this);
    }

    @Override // X.InterfaceC1580200r79
    public final void LIZ(C1580300r7J params) {
        Intrinsics.checkNotNullParameter(params, "params");
        final ChatChannelAnimManager chatChannelAnimManager = this.LJII;
        final ChatChannelAnimManager.AnimTask animTask = new ChatChannelAnimManager.AnimTask(this, params);
        if (chatChannelAnimManager.LIZLLL) {
            chatChannelAnimManager.LIZIZ().post(new Runnable() { // from class: X.0rng
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ChatChannelAnimManager chatChannelAnimManager2 = chatChannelAnimManager;
                    ChatChannelAnimManager.AnimTask animTask2 = animTask;
                    if (chatChannelAnimManager2.LIZLLL) {
                        if (chatChannelAnimManager2.LIZIZ == null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("submit. exec task ");
                            sb.append(animTask2.LIZIZ);
                            ChatChannelAnimManager.LIZJ(StringBuilderCache.release(sb));
                            chatChannelAnimManager2.LIZIZ = animTask2;
                            animTask2.LIZIZ(new ALambdaS916S0100000_32(chatChannelAnimManager2, 558));
                            return;
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("submit. queue task ");
                        sb2.append(animTask2.LIZIZ);
                        ChatChannelAnimManager.LIZJ(StringBuilderCache.release(sb2));
                        ((PriorityQueue) chatChannelAnimManager2.LIZ).add(animTask2);
                    }
                }
            });
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0rni] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0rnj] */
    public C1606580rnh(final ChatChannelAnimManager chatChannelAnimManager, Context activity, ViewGroup container, final InterfaceC1606650rno listener, long j) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJII = chatChannelAnimManager;
        this.LIZ = activity;
        this.LIZIZ = container;
        this.LIZJ = j;
        this.LIZLLL = new InterfaceC1606650rno() { // from class: X.0rni
            @Override // X.InterfaceC1606650rno
            public final /* synthetic */ void LIZIZ(Map map) {
            }

            @Override // X.InterfaceC1606650rno
            public final /* synthetic */ void onFirstFrame() {
            }

            @Override // X.InterfaceC1606650rno
            public final void onStop() {
                listener.onStop();
            }

            @Override // X.InterfaceC1606650rno
            public final void onStart() {
                chatChannelAnimManager.getClass();
                ChatChannelAnimManager.LIZJ("onStart");
                listener.onStart();
            }

            @Override // X.InterfaceC1606650rno
            public final void onEnd() {
                chatChannelAnimManager.getClass();
                ChatChannelAnimManager.LIZJ("onEnd");
                listener.onEnd();
                C1606580rnh c1606580rnh = this;
                if (!c1606580rnh.LJFF) {
                    c1606580rnh.LJFF = true;
                    Handler handlerLIZIZ = chatChannelAnimManager.LIZIZ();
                    C1606580rnh c1606580rnh2 = this;
                    handlerLIZIZ.postDelayed(c1606580rnh2.LJI, c1606580rnh2.LIZJ);
                }
                chatChannelAnimManager.LJ(this);
            }

            @Override // X.InterfaceC1606650rno
            public final void LIZ(int i, int i2) {
                listener.LIZ(i, i2);
            }

            @Override // X.InterfaceC1606650rno
            public final void LIZJ(float f, float f2, float f3, float f4) {
                listener.LIZJ(f, f2, f3, f4);
            }
        };
        this.LJI = new Runnable() { // from class: X.0rnj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                chatChannelAnimManager.getClass();
                ChatChannelAnimManager.LIZJ("releaseRunnable");
                C1606580rnh c1606580rnh = this;
                InterfaceC1605650rmC interfaceC1605650rmC = c1606580rnh.LJ;
                if (interfaceC1605650rmC != null) {
                    C2354331Gz6 c2354331Gz6 = (C2354331Gz6) interfaceC1605650rmC;
                    c2354331Gz6.LIZIZ(c1606580rnh.LIZIZ);
                    c2354331Gz6.LIZJ = null;
                    c2354331Gz6.LIZLLL();
                    c1606580rnh.LJ = null;
                }
            }
        };
    }
}
