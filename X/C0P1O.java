package X;

import com.bytedance.live.livelink.kmp.api.base.config.Character;
import com.bytedance.live.livelink.kmp.api.base.event.EventCategory;
import com.bytedance.live.livelink.kmp.api.base.video.Status;
import com.bytedance.live.livelink.kmp.api.core.mixer.MixStreamType;
import com.bytedance.live.livelink.kmp.impl.core.instance.LiveLinkService;
import com.bytedance.live.livelink.kmp.impl.core.video.CommonVideoSubscribeManager$init$3;
import com.bytedance.live.livelink.kmp.impl.core.video.CommonVideoSubscribeManager$init$4;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.realx.base.ThreadUtils;
import com.ss.avframework.livestreamv2.utils.TinyGLTextureFrameBufferPool;
import com.ss.avframework.livestreamv2.utils.TinyTextureBufferPool;
import com.ss.avframework.opengl.GLThreadManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P1O, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P1O extends C0P1L {
    public final void LJIJI() {
        InterfaceC642540P2b interfaceC642540P2bLJIILL;
        this.LIZIZ.LJIIIZ();
        for (String str : this.LIZJ) {
            if (str != null && (interfaceC642540P2bLJIILL = this.LIZ.LJIILL()) != null) {
                interfaceC642540P2bLJIILL.LIZIZ(str);
            }
        }
        this.LIZJ.clear();
    }

    public final void LJIJJLI() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stop call subscribeVideoSinkMap size=");
        sb.append(this.LJI.size());
        C0P9S.LIZJ("Video_VideoSubscribeManager", StringBuilderCache.release(sb));
        C0P1R c0p1r = this.LIZIZ;
        c0p1r.getClass();
        c0p1r.LIZLLL = Status.STOPPED;
        Iterator<C0P1W> it = c0p1r.LIZJ.iterator();
        while (it.hasNext()) {
            it.next().stop();
        }
        Iterator<Map.Entry<String, C642180P0r>> it2 = this.LJI.entrySet().iterator();
        while (it2.hasNext()) {
            C642180P0r value = it2.next().getValue();
            value.g.LIZIZ = null;
            InterfaceC642720P2t interfaceC642720P2t = value.h;
            if (interfaceC642720P2t != null) {
                interfaceC642720P2t.release();
            }
        }
        this.LJI.clear();
    }

    public final void LJIJ() {
        String strLIZ;
        C0P9S.LIZJ("Video_AndroidVideoSubscribeManager", "init call");
        final InterfaceC642470P1u interfaceC642470P1u = this.LIZ;
        C0P1S c0p1s = new C0P1S(interfaceC642470P1u) { // from class: X.0P12
            public final String f;

            @Override // X.C0P1W
            public final String getName() {
                return this.f;
            }

            @Override // X.C0P1S, X.C0P1W
            public final void init() {
                C0P1U.LIZ(this);
            }

            @Override // X.C0P1S, X.C0P1W
            public final void pause() {
                C0P1U.LIZIZ(this);
            }

            @Override // X.C0P1S, X.C0P1W
            public final void release() {
                C0P1U.LIZLLL(this);
            }

            @Override // X.C0P1S, X.C0P1W
            public final void resume() {
                C0P1U.LJ(this);
            }

            @Override // X.C0P1S, X.C0P1W
            public final void start() {
                C0P1U.LJFF(this);
            }

            @Override // X.C0P1S, X.C0P1W
            public final void stop() {
                C0P1U.LJI(this);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(interfaceC642470P1u);
                Intrinsics.checkNotNullParameter(interfaceC642470P1u, "linkService");
                this.f = "VideoSubscribeReceiverNode";
            }

            @Override // X.C0P1S, X.C0P1W
            public final void LIZJ(C0P0K frame) {
                Intrinsics.checkNotNullParameter(frame, "frame");
                C0P1U.LIZJ(this, frame);
            }
        };
        final InterfaceC642470P1u interfaceC642470P1u2 = this.LIZ;
        AbstractC642280P1b abstractC642280P1b = new AbstractC642280P1b(interfaceC642470P1u2) { // from class: X.0P13
            public final String f;

            @Override // X.C0P1W
            public final String getName() {
                return this.f;
            }

            @Override // X.C0P1W
            public final void init() {
                C0P1U.LIZ(this);
            }

            @Override // X.C0P1W
            public final void pause() {
                C0P1U.LIZIZ(this);
            }

            @Override // X.C0P1W
            public final void release() {
                C0P1U.LIZLLL(this);
            }

            @Override // X.C0P1W
            public final void resume() {
                C0P1U.LJ(this);
            }

            @Override // X.C0P1W
            public final void start() {
                C0P1U.LJFF(this);
            }

            @Override // X.C0P1W
            public final void stop() {
                C0P1U.LJI(this);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(interfaceC642470P1u2);
                Intrinsics.checkNotNullParameter(interfaceC642470P1u2, "linkService");
                this.f = "VideoSubscribeProcessNode";
            }

            @Override // X.C0P1W
            public final void LIZJ(C0P0K frame) {
                C0P1O c0p1oLJFF;
                Intrinsics.checkNotNullParameter(frame, "frame");
                C0P1Y c0p1yLJIJJ = this.a.LJIJJ();
                if (c0p1yLJIJJ == null || (c0p1oLJFF = c0p1yLJIJJ.LJFF()) == null || c0p1oLJFF.LJIIJJI(frame)) {
                    C0P1U.LIZJ(this, frame);
                }
            }
        };
        final InterfaceC642470P1u interfaceC642470P1u3 = this.LIZ;
        C0P1T c0p1t = new C0P1T(interfaceC642470P1u3) { // from class: X.0P14
            public final String f;

            @Override // X.C0P1W
            public final String getName() {
                return this.f;
            }

            @Override // X.C0P1T, X.C0P1W
            public final void init() {
                C0P1U.LIZ(this);
            }

            @Override // X.C0P1T, X.C0P1W
            public final void pause() {
                C0P1U.LIZIZ(this);
            }

            @Override // X.C0P1T, X.C0P1W
            public final void release() {
                C0P1U.LIZLLL(this);
            }

            @Override // X.C0P1T, X.C0P1W
            public final void resume() {
                C0P1U.LJ(this);
            }

            @Override // X.C0P1T, X.C0P1W
            public final void start() {
                C0P1U.LJFF(this);
            }

            @Override // X.C0P1T, X.C0P1W
            public final void stop() {
                C0P1U.LJI(this);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(interfaceC642470P1u3);
                Intrinsics.checkNotNullParameter(interfaceC642470P1u3, "linkService");
                this.f = "VideoSubscribeRenderNode";
            }

            @Override // X.C0P1T, X.C0P1W
            public final void LIZJ(C0P0K frame) {
                C0P1O c0p1oLJFF;
                Intrinsics.checkNotNullParameter(frame, "frame");
                C0P1Y c0p1yLJIJJ = this.a.LJIJJ();
                if (c0p1yLJIJJ != null && (c0p1oLJFF = c0p1yLJIJJ.LJFF()) != null) {
                    c0p1oLJFF.LJIIL(frame);
                }
            }
        };
        this.LIZIZ.LIZLLL(c0p1s, new ArrayList(), new ArrayList());
        C0P1R c0p1r = this.LIZIZ;
        ArrayList arrayList = new ArrayList();
        arrayList.add(c0p1s);
        c0p1r.LIZLLL(abstractC642280P1b, arrayList, new ArrayList());
        C0P1R c0p1r2 = this.LIZIZ;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(abstractC642280P1b);
        c0p1r2.LIZLLL(c0p1t, arrayList2, new ArrayList());
        C0P1R c0p1r3 = this.LIZIZ;
        c0p1r3.getClass();
        c0p1r3.LIZLLL = Status.READY;
        Iterator<C0P1W> it = c0p1r3.LIZJ.iterator();
        while (it.hasNext()) {
            it.next().init();
        }
        this.LIZIZ.LJIIIIZZ("Video_VideoSubscribeManager");
        this.LIZIZ.LJII("Video_VideoSubscribeManager");
        Set<String> set = this.LIZJ;
        InterfaceC642540P2b interfaceC642540P2bLJIILL = this.LIZ.LJIILL();
        String strLIZ2 = null;
        if (interfaceC642540P2bLJIILL != null) {
            strLIZ = interfaceC642540P2bLJIILL.LIZ(EventCategory.RTC_MIXER_EVENT, null, new CommonVideoSubscribeManager$init$3(this));
        } else {
            strLIZ = null;
        }
        set.add(strLIZ);
        Set<String> set2 = this.LIZJ;
        InterfaceC642540P2b interfaceC642540P2bLJIILL2 = this.LIZ.LJIILL();
        if (interfaceC642540P2bLJIILL2 != null) {
            strLIZ2 = interfaceC642540P2bLJIILL2.LIZ(EventCategory.RTC_ROOM_EVENT_EX, null, new CommonVideoSubscribeManager$init$4(this));
        }
        set2.add(strLIZ2);
    }

    public final void LJIJJ() {
        Character characterLIZIZ;
        C0P9S.LIZJ("Video_AndroidVideoSubscribeManager", "start call");
        C0P1R c0p1r = this.LIZIZ;
        c0p1r.getClass();
        c0p1r.LIZLLL = Status.STARTED;
        Iterator<C0P1W> it = c0p1r.LIZJ.iterator();
        while (it.hasNext()) {
            it.next().start();
        }
        C0P1M c0p1mLIZ = this.LIZ.LIZ();
        if (c0p1mLIZ != null && c0p1mLIZ.LIZIZ) {
            this.LJII = (TinyTextureBufferPool) ThreadUtils.invokeAtFrontUninterruptibly(GLThreadManager.getMainGlHandle(), new Callable() { // from class: X.0P3Q
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return new TinyTextureBufferPool();
                }
            });
        }
        C0P1M c0p1mLIZ2 = this.LIZ.LIZ();
        if (c0p1mLIZ2 != null && c0p1mLIZ2.LIZJ) {
            this.LJIIIIZZ = (TinyGLTextureFrameBufferPool) ThreadUtils.invokeAtFrontUninterruptibly(GLThreadManager.getMainGlHandle(), new Callable() { // from class: X.0P3P
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return new TinyGLTextureFrameBufferPool();
                }
            });
        }
        C0P1M c0p1mLIZ3 = this.LIZ.LIZ();
        MixStreamType mixStreamTypeLJI = null;
        if (c0p1mLIZ3 != null) {
            characterLIZIZ = c0p1mLIZ3.LIZIZ();
        } else {
            characterLIZIZ = null;
        }
        if (characterLIZIZ == Character.ANCHOR) {
            C0P1M c0p1mLIZ4 = this.LIZ.LIZ();
            if (c0p1mLIZ4 != null) {
                mixStreamTypeLJI = c0p1mLIZ4.LJI();
            }
            if (mixStreamTypeLJI == MixStreamType.RTC_CLIENT_MIX) {
                LIZJ();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0P1O(LiveLinkService linkService) {
        super(linkService);
        Intrinsics.checkNotNullParameter(linkService, "linkService");
    }
}
