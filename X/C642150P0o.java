package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P0o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class C642150P0o extends AbstractC642280P1b {
    public final String f;

    @Override // X.C0P1W
    public final String getName() {
        return this.f;
    }

    @Override // X.C0P1W
    public void init() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.f);
        sb.append(" init");
        C0P9S.LIZJ("Video_VideoSubscribeMixerFilterNode", StringBuilderCache.release(sb));
        C0P1U.LIZ(this);
    }

    @Override // X.C0P1W
    public final void pause() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.f);
        sb.append(" pause");
        C0P9S.LIZJ("Video_VideoSubscribeMixerFilterNode", StringBuilderCache.release(sb));
        C0P1U.LIZIZ(this);
    }

    @Override // X.C0P1W
    public void release() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.f);
        sb.append(" destroy");
        C0P9S.LIZJ("Video_VideoSubscribeMixerFilterNode", StringBuilderCache.release(sb));
    }

    @Override // X.C0P1W
    public final void resume() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.f);
        sb.append(" resume");
        C0P9S.LIZJ("Video_VideoSubscribeMixerFilterNode", StringBuilderCache.release(sb));
        C0P1U.LJ(this);
    }

    @Override // X.C0P1W
    public final void start() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.f);
        sb.append(" start");
        C0P9S.LIZJ("Video_VideoSubscribeMixerFilterNode", StringBuilderCache.release(sb));
        C0P1U.LJFF(this);
    }

    @Override // X.C0P1W
    public void stop() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.f);
        sb.append(" stop");
        C0P9S.LIZJ("Video_VideoSubscribeMixerFilterNode", StringBuilderCache.release(sb));
        C0P1U.LJI(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C642150P0o(InterfaceC642470P1u linkService) {
        super(linkService);
        Intrinsics.checkNotNullParameter(linkService, "linkService");
        this.f = "VideoSubscribeMixerFilterNode";
    }
}
