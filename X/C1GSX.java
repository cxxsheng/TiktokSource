package X;

import com.ss.android.ugc.aweme.virgo.tasker.TaskManagerImpl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GSX, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GSX implements InterfaceC2336751GSg {
    public final /* synthetic */ C1GSY LIZ;
    public final /* synthetic */ Map<String, Object> LIZIZ;

    @Override // X.InterfaceC2336751GSg
    public final void run() {
        String key = this.LIZ.LIZJ;
        Map<String, ? extends Object> map = this.LIZIZ;
        Intrinsics.checkNotNullParameter(key, "key");
        Iterator it = ((ArrayList) TaskManagerImpl.LIZLLL).iterator();
        while (it.hasNext() && !((C0JXZ) it.next()).LIZ(key, map)) {
        }
    }

    public C1GSX(C1GSY c1gsy, Map<String, ? extends Object> map) {
        this.LIZ = c1gsy;
        this.LIZIZ = map;
    }
}
