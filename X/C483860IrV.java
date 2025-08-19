package X;

import android.view.Surface;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0IrV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C483860IrV {
    public static final /* synthetic */ int LJFF = 0;
    public final String LIZ;
    public final BdpAppContext LIZIZ;
    public InterfaceC483850IrU<Surface> LIZJ;
    public InterfaceC483850IrU<Object> LIZLLL;
    public InterfaceC483870IrW LJ;

    public C483860IrV(String appId, BdpAppContext bdpContext) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(bdpContext, "bdpContext");
        this.LIZ = appId;
        this.LIZIZ = bdpContext;
    }

    public final void LIZ(boolean z, Surface surface, JSONObject jSONObject) {
        String strOptString;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveCasterDelegate onReceivedLiveBizCastStart success:");
        sb.append(z);
        sb.append("  surface:");
        sb.append(surface);
        sb.append(" extraParam");
        sb.append(jSONObject);
        BdpLogger.i("live_cast_importance_key", StringBuilderCache.release(sb));
        synchronized (this) {
            InterfaceC483850IrU<Surface> interfaceC483850IrU = this.LIZJ;
            if (interfaceC483850IrU != null) {
                if (!z) {
                    if (jSONObject == null || (strOptString = jSONObject.optString("err_msg")) == null) {
                        strOptString = "empty msg";
                    }
                    InterfaceC483850IrU<Surface> interfaceC483850IrU2 = this.LIZJ;
                    if (interfaceC483850IrU2 != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("request start live cast error:");
                        sb2.append(strOptString);
                        interfaceC483850IrU2.onError(new Throwable(StringBuilderCache.release(sb2)));
                    }
                } else {
                    interfaceC483850IrU.onSucceed(surface);
                }
                this.LIZJ = null;
            }
        }
    }
}
