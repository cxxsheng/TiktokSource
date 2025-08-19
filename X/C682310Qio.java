package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.shortvideo.ui.RecordAsyncLoadingScene;
import com.ss.android.ugc.gamora.recorder.effect.RecordAsyncState;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qio, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C682310Qio implements InterfaceC682800Qjb {
    public boolean a;
    public final /* synthetic */ C682340Qir b;

    public C682310Qio(C682340Qir c682340Qir) {
        this.b = c682340Qir;
    }

    @Override // X.InterfaceC682800Qjb
    public final void LJZL(Scene scene, Scene to, boolean z) {
        String simpleName;
        Intrinsics.checkNotNullParameter(to, "to");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("from: ");
        if (scene != null) {
            simpleName = scene.getClass().getSimpleName();
        } else {
            simpleName = null;
        }
        sb.append(simpleName);
        sb.append("  to: ");
        sb.append(to.getClass().getSimpleName());
        sb.append(" isPush: ");
        sb.append(z);
        StringBuilderCache.release(sb);
        if ((to instanceof RecordAsyncLoadingScene) && z) {
            this.a = true;
            Iterator it = ((ArrayList) this.b.g).iterator();
            while (it.hasNext()) {
                ((InterfaceC682330Qiq) it.next()).LIZ(RecordAsyncState.OPEN);
            }
        }
        if ((scene instanceof RecordAsyncLoadingScene) && !z) {
            this.a = false;
            Iterator it2 = ((ArrayList) this.b.g).iterator();
            while (it2.hasNext()) {
                ((InterfaceC682330Qiq) it2.next()).LIZ(RecordAsyncState.CLOSE);
            }
        }
    }
}
