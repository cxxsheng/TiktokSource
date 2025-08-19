package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.HangoutSequenceConfigProvider;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.ReadSequenceRecordInBackGroundConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.SearchSequenceConfigProvider;
import com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.handler.CommonReadSequenceHandler;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03TS, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03TS extends CommonReadSequenceHandler implements InterfaceC889903Ta {
    public static final C03TS LJIIIZ = new C03TS();
    public static final C994703ny<String> LJIIJ;
    public static final ConcurrentHashMap<String, Object> LJIIJJI;

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.handler.CommonReadSequenceHandler
    public final boolean LJIILIIL() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.handler.CommonReadSequenceHandler
    public final Map<String, Object> LJIIJJI() {
        return LJIIJJI;
    }

    static {
        C994703ny<String> c994703ny = new C994703ny<>();
        LJIIJ = c994703ny;
        ConcurrentHashMap<String, Object> concurrentHashMap = new ConcurrentHashMap<>();
        concurrentHashMap.put("enter", c994703ny);
        LJIIJJI = concurrentHashMap;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.handler.CommonReadSequenceHandler, com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.handler.CommonSequenceHandler
    public final List<C03TT> LJII() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new C03TT[]{HangoutSequenceConfigProvider.LIZIZ.provideSequenceConfig(), SearchSequenceConfigProvider.LIZIZ.provideSequenceConfig()});
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.handler.CommonReadSequenceHandler, X.C03RL
    public final void LIZJ(final Aweme aweme, final String tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        final long j = this.LJIIIIZZ;
        final long j2 = this.LJII;
        if (ReadSequenceRecordInBackGroundConfig.LIZ()) {
            ThreadPoolHelper.getBackgroundExecutor().submit(new Runnable() { // from class: X.03TX
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C03TS.LJIIIZ.LJIIZILJ(j, j2, aweme, tab);
                }
            });
        } else {
            LJIIZILJ(j, j2, aweme, tab);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.handler.CommonReadSequenceHandler, X.C03RL
    public final void LJI(String tab, String awemeId) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        C994703ny<String> c994703ny = LJIIJ;
        c994703ny.b.lock();
        try {
            c994703ny.a.put(awemeId, null);
        } finally {
            c994703ny.b.unlock();
        }
    }

    @Override // X.InterfaceC889903Ta
    public final void LJFF(final String eventType, final Aweme aweme, final C03TP sequence) {
        String aid;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(sequence, "sequence");
        if (eventType.length() == 0 || (aid = aweme.getAid()) == null) {
            return;
        }
        C994703ny<String> c994703ny = LJIIJ;
        c994703ny.b.lock();
        try {
            c994703ny.a.put(aid, null);
            c994703ny.b.unlock();
            if (ReadSequenceRecordInBackGroundConfig.LIZ()) {
                ThreadPoolHelper.getBackgroundExecutor().submit(new Runnable() { // from class: X.03TW
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C03TS.LJIIIZ.LJIILLIIL(eventType, aweme, sequence);
                    }
                });
            } else {
                LJIILLIIL(eventType, aweme, sequence);
            }
        } catch (Throwable th) {
            c994703ny.b.unlock();
            throw th;
        }
    }
}
