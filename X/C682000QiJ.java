package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.album.MvChoosePhotoScene;
import com.ss.android.ugc.aweme.album.als.AlbumState;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QiJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C682000QiJ implements InterfaceC682800Qjb {
    public boolean a;
    public final /* synthetic */ C681990QiI b;

    public C682000QiJ(C681990QiI c681990QiI) {
        this.b = c681990QiI;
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
        if ((to instanceof MvChoosePhotoScene) && z) {
            this.a = true;
            Iterator it = ((ArrayList) this.b.d).iterator();
            while (it.hasNext()) {
                ((InterfaceC682010QiK) it.next()).LIZ(AlbumState.OPEN);
            }
        }
        if ((scene instanceof MvChoosePhotoScene) && !z) {
            this.a = false;
            Iterator it2 = ((ArrayList) this.b.d).iterator();
            while (it2.hasNext()) {
                ((InterfaceC682010QiK) it2.next()).LIZ(AlbumState.CLOSE);
            }
        }
    }
}
