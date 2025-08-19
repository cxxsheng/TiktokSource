package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.log.ToolsLogger;
import com.ss.android.ugc.aweme.tools.music.ability.uniplayer.player.UniMusicPlaySession;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.14Is, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20285114Is extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public final /* synthetic */ UniMusicPlaySession a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20285114Is(CoroutineExceptionHandler.Key key, UniMusicPlaySession uniMusicPlaySession) {
        super(key);
        this.a = uniMusicPlaySession;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        String strLIZ;
        String strLIZ2;
        try {
            AbstractC20284114Ii abstractC20284114Ii = this.a.LIZIZ;
            if (abstractC20284114Ii == null || (strLIZ2 = abstractC20284114Ii.LIZ()) == null) {
                strLIZ2 = "Unknown";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.a.LIZ.LIZ);
            sb.append(" | ");
            sb.append(strLIZ2);
            sb.append("}. Coroutine exception occurred: ");
            sb.append(th.getMessage());
            String strRelease = StringBuilderCache.release(sb);
            C20148813lr tag = C20148813lr.LIZIZ;
            Intrinsics.checkNotNullParameter(tag, "tag");
            ToolsLogger.LIZ.LJIIIIZZ(C729530Scm.LIZIZ, "uni_player", strRelease);
            C14J1 c14j1 = this.a.LIZJ;
            if (c14j1 != null) {
                c14j1.onError(-1, th.getMessage());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.mu.abi.uniplayer.pl.UniMusicPlaySession$special$$inlined$CoroutineExceptionHandler$1", "hexc", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.a.LIZ.LIZ);
            sb2.append(" | ");
            AbstractC20284114Ii abstractC20284114Ii2 = this.a.LIZIZ;
            if (abstractC20284114Ii2 != null) {
                strLIZ = abstractC20284114Ii2.LIZ();
            } else {
                strLIZ = null;
            }
            sb2.append(strLIZ);
            sb2.append(". Error while handling coroutine exception: ");
            sb2.append(e.getMessage());
            String strRelease2 = StringBuilderCache.release(sb2);
            C20148813lr tag2 = C20148813lr.LIZIZ;
            Intrinsics.checkNotNullParameter(tag2, "tag");
            ToolsLogger.LIZ.LJIIIIZZ(C729530Scm.LIZIZ, "uni_player", strRelease2);
        }
    }
}
