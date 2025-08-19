package X;

import android.os.Message;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.ugc.aweme.learning.feed.card.view.LearningSimpleVideoView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13rd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20184613rd implements WeakHandler.IHandler, C1AIS {
    public final InterfaceC20184713re a;
    public final AbstractC20184113rY b;
    public final Lazy c;

    public final String LIZIZ() {
        return this.b.LIZ();
    }

    public final WeakHandler LIZ() {
        return (WeakHandler) this.c.getValue();
    }

    @Override // X.C1AIS
    public final void LJIIIIZZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("contextPause: {");
        sb.append(LIZIZ());
        sb.append('}');
        C105Y.LIZ(this, StringBuilderCache.release(sb));
        QmiHandler.removeMessages2(LIZ(), 16);
        this.a.LJIIIIZZ();
    }

    @Override // X.C1AIS
    public final void LJIIIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pauseMedia: {");
        sb.append(LIZIZ());
        sb.append('}');
        C105Y.LIZ(this, StringBuilderCache.release(sb));
        QmiHandler.removeMessages2(LIZ(), 16);
        this.a.LJIIIZ();
    }

    @Override // X.C1AIS
    public final void releaseMedia() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("releaseMedia: {");
        sb.append(LIZIZ());
        sb.append('}');
        C105Y.LIZ(this, StringBuilderCache.release(sb));
        QmiHandler.removeCallbacksAndMessages2(LIZ(), null);
        QmiHandler.removeMessages2(LIZ(), 16);
        this.a.releaseMedia();
    }

    @Override // X.C1AIS
    public final void LJLJLLL(long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("playMedia: {");
        sb.append(LIZIZ());
        sb.append("} delayed ");
        sb.append(j);
        C105Y.LIZ(this, StringBuilderCache.release(sb));
        QmiHandler.removeMessages2(LIZ(), 16);
        Message message = new Message();
        message.what = 16;
        message.obj = this.b.LIZLLL;
        LIZ().sendMessageDelayed(message, j);
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message msg) {
        String aid;
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleMsg: {");
        sb.append(LIZIZ());
        sb.append("} msg.what=");
        sb.append(msg.what);
        C105Y.LIZ(this, StringBuilderCache.release(sb));
        if (msg.what == 16) {
            Object obj = msg.obj;
            if (obj instanceof Aweme) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.model.Aweme");
                String aid2 = ((Aweme) obj).getAid();
                Aweme aweme = this.b.LIZLLL;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                if (Intrinsics.areEqual(aid2, aid)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("handleMsg: {");
                    sb2.append(LIZIZ());
                    sb2.append("} playMedia");
                    C105Y.LIZ(this, StringBuilderCache.release(sb2));
                    this.a.LJJLIIIJLJLI();
                }
            }
        }
    }

    public C20184613rd(LearningSimpleVideoView mediaView, AbstractC20184113rY dataProvider) {
        Intrinsics.checkNotNullParameter(mediaView, "mediaView");
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        this.a = mediaView;
        this.b = dataProvider;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 44));
    }
}
