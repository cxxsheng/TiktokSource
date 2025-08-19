package X;

import android.os.Message;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.components.media.SearchVideoDataProvider;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y7p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C873300Y7p implements WeakHandler.IHandler, InterfaceC872110Y3a {
    public final InterfaceC873680Y9b a;
    public final SearchVideoDataProvider b;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 916));

    public final WeakHandler LIZ() {
        return (WeakHandler) this.c.getValue();
    }

    @Override // X.InterfaceC872110Y3a
    public final void LJIIIIZZ() {
        int iHashCode;
        QmiHandler.removeMessages2(LIZ(), 16);
        InterfaceC873680Y9b interfaceC873680Y9b = this.a;
        if (interfaceC873680Y9b != null) {
            interfaceC873680Y9b.LJIIIIZZ();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append('{');
        InterfaceC873680Y9b interfaceC873680Y9b2 = this.a;
        if (interfaceC873680Y9b2 != null) {
            iHashCode = interfaceC873680Y9b2.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        sb.append("} contextPause");
        StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC872110Y3a
    public final void LJIIIZ() {
        String nickname;
        Aweme aweme;
        User author;
        QmiHandler.removeMessages2(LIZ(), 16);
        InterfaceC873680Y9b interfaceC873680Y9b = this.a;
        if (interfaceC873680Y9b != null) {
            interfaceC873680Y9b.LJIIIZ();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append('{');
        SearchVideoDataProvider searchVideoDataProvider = this.b;
        if (searchVideoDataProvider != null && (aweme = searchVideoDataProvider.d) != null && (author = aweme.getAuthor()) != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        sb.append("} pauseMedia");
        StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC872110Y3a
    public final void LJJLI() {
        int iHashCode;
        InterfaceC873680Y9b interfaceC873680Y9b = this.a;
        if (interfaceC873680Y9b != null) {
            interfaceC873680Y9b.LJJLI();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append('{');
        InterfaceC873680Y9b interfaceC873680Y9b2 = this.a;
        if (interfaceC873680Y9b2 != null) {
            iHashCode = interfaceC873680Y9b2.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        sb.append("} contextResume");
        StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC872110Y3a
    public final void onDestroy() {
        int iHashCode;
        QmiHandler.removeCallbacksAndMessages2(LIZ(), null);
        QmiHandler.removeMessages2(LIZ(), 16);
        StringBuilder sb = StringBuilderCache.get();
        sb.append('{');
        InterfaceC873680Y9b interfaceC873680Y9b = this.a;
        if (interfaceC873680Y9b != null) {
            iHashCode = interfaceC873680Y9b.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        sb.append("} onDestroy");
        StringBuilderCache.release(sb);
        InterfaceC873680Y9b interfaceC873680Y9b2 = this.a;
        if (interfaceC873680Y9b2 != null) {
            interfaceC873680Y9b2.releaseMedia();
        }
    }

    @Override // X.InterfaceC872110Y3a
    public final void LJLJLLL(long j) {
        Aweme aweme;
        Aweme aweme2;
        User author;
        QmiHandler.removeMessages2(LIZ(), 16);
        Message message = new Message();
        message.what = 16;
        SearchVideoDataProvider searchVideoDataProvider = this.b;
        String nickname = null;
        if (searchVideoDataProvider != null) {
            aweme = searchVideoDataProvider.d;
        } else {
            aweme = null;
        }
        message.obj = aweme;
        LIZ().sendMessageDelayed(message, j);
        StringBuilder sb = StringBuilderCache.get();
        sb.append('{');
        SearchVideoDataProvider searchVideoDataProvider2 = this.b;
        if (searchVideoDataProvider2 != null && (aweme2 = searchVideoDataProvider2.d) != null && (author = aweme2.getAuthor()) != null) {
            nickname = author.getNickname();
        }
        sb.append(nickname);
        sb.append("} playMedia delayed ");
        sb.append(j);
        StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message msg) {
        String aid;
        int iHashCode;
        Function0<Unit> function0;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (msg.what == 16) {
            Object obj = msg.obj;
            if (obj instanceof Aweme) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.model.Aweme");
                String aid2 = ((Aweme) obj).getAid();
                SearchVideoDataProvider searchVideoDataProvider = this.b;
                if (searchVideoDataProvider != null && (aweme = searchVideoDataProvider.d) != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                if (Intrinsics.areEqual(aid2, aid)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append('{');
                    InterfaceC873680Y9b interfaceC873680Y9b = this.a;
                    if (interfaceC873680Y9b != null) {
                        iHashCode = interfaceC873680Y9b.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    sb.append(iHashCode);
                    sb.append("} playMedia");
                    StringBuilderCache.release(sb);
                    SearchVideoDataProvider searchVideoDataProvider2 = this.b;
                    if (searchVideoDataProvider2 != null && (function0 = searchVideoDataProvider2.C) != null) {
                        function0.invoke();
                    }
                    InterfaceC873680Y9b interfaceC873680Y9b2 = this.a;
                    if (interfaceC873680Y9b2 != null) {
                        interfaceC873680Y9b2.LJJLIIIJLJLI();
                    }
                    EventBusWrapper.post(new C873320Y7r());
                }
            }
        }
    }

    public C873300Y7p(InterfaceC872040Y2t interfaceC872040Y2t, SearchVideoDataProvider searchVideoDataProvider) {
        this.a = interfaceC872040Y2t;
        this.b = searchVideoDataProvider;
    }
}
