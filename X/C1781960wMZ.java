package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.canvas.CanvasPermissionManager;
import com.lynx.canvas.KryptonLLog;
import com.lynx.canvas.KryptonPermissionService;

/* renamed from: X.0wMZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1781960wMZ implements KryptonPermissionService.Responder {
    public final /* synthetic */ boolean LIZ;
    public final /* synthetic */ boolean LIZIZ;
    public final /* synthetic */ long LIZJ;

    @Override // com.lynx.canvas.KryptonPermissionService.Responder
    public final void onResponse(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request permission video:");
        sb.append(this.LIZ);
        sb.append(" audio:");
        sb.append(this.LIZIZ);
        sb.append(" result ");
        sb.append(z);
        KryptonLLog.i("KryptonCanvasPermissionManager", StringBuilderCache.release(sb));
        CanvasPermissionManager.nativeOnUserMediaPermissionResponse(this.LIZJ, z);
    }

    public C1781960wMZ(boolean z, boolean z2, long j) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = j;
    }
}
