package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.preload.ActionMultiThreadMode;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.preload.PreloadScene;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0udV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1715580udV<Result> extends AbstractC1715550udS<Object> {
    public final AbstractC1715550udS<Result> LIZIZ;
    public final C1715600udX LIZJ;

    @Override // X.AbstractC1715550udS
    public final String LIZIZ() {
        return this.LIZIZ.LIZIZ();
    }

    @Override // X.AbstractC1715550udS
    public final ActionMultiThreadMode LJ(PreloadScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return this.LIZIZ.LJ(scene);
    }

    @Override // X.AbstractC1715550udS
    public final boolean LIZ(Conversation conversation, Object obj) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        AbstractC1715550udS<Result> abstractC1715550udS = this.LIZIZ;
        if (obj == null) {
            obj = null;
        }
        return abstractC1715550udS.LIZ(conversation, obj);
    }

    public C1715580udV(AbstractC1715550udS<Result> action, C1715600udX monitor) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(monitor, "monitor");
        this.LIZIZ = action;
        this.LIZJ = monitor;
        monitor.LIZIZ(action.LIZIZ());
    }

    @Override // X.AbstractC1715550udS
    public final boolean LIZLLL(Conversation conversation, Object obj, PreloadScene scene) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(scene, "scene");
        AbstractC1715550udS<Result> abstractC1715550udS = this.LIZIZ;
        if (obj == null) {
            obj = null;
        }
        return abstractC1715550udS.LIZLLL(conversation, obj, scene);
    }

    @Override // X.AbstractC1715550udS
    public final Object LIZJ(Conversation conversation, Object obj, PreloadScene scene) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(scene, "scene");
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.LIZJ.LIZ(this.LIZIZ.LIZIZ());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preload task ");
        sb.append(this.LIZIZ.LIZIZ());
        sb.append(" start at ");
        sb.append(jCurrentTimeMillis);
        IMLog.LIZIZ("IMPreloadManager", StringBuilderCache.release(sb));
        try {
            AbstractC1715550udS<Result> abstractC1715550udS = this.LIZIZ;
            if (obj == null) {
                obj = null;
            }
            return abstractC1715550udS.LIZJ(conversation, obj, scene);
        } finally {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("preload task ");
            sb2.append(this.LIZIZ.LIZIZ());
            sb2.append(" action finish cast ");
            sb2.append(jCurrentTimeMillis2 - jCurrentTimeMillis);
            IMLog.i("IMPreloadManager", StringBuilderCache.release(sb2));
            this.LIZJ.LIZJ(this.LIZIZ.LIZIZ());
        }
    }
}
