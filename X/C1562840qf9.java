package X;

import android.net.Uri;
import com.bytedance.lynx.hybrid.IKitInitParam;
import com.bytedance.lynx.hybrid.base.HybridKitType;
import com.bytedance.lynx.hybrid.param.HybridSchemaParam;
import com.bytedance.lynx.hybrid.webkit.WebKitInitParams;
import java.util.Map;

/* renamed from: X.0qf9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1562840qf9 implements IKitInitParam {
    public final HybridKitType LIZ;
    public final WebKitInitParams LIZIZ;

    @Override // com.bytedance.lynx.hybrid.IKitInitParam
    public final boolean LIZJ() {
        return false;
    }

    @Override // com.bytedance.lynx.hybrid.IKitInitParam
    public final HybridSchemaParam LIZLLL() {
        return null;
    }

    @Override // com.bytedance.lynx.hybrid.IKitInitParam
    public final HybridKitType getType() {
        return this.LIZ;
    }

    @Override // com.bytedance.lynx.hybrid.IKitInitParam
    public final Map<String, Object> LJIIL() {
        return this.LIZIZ.LJIILL();
    }

    @Override // com.bytedance.lynx.hybrid.IKitInitParam
    public final Uri getLoadUri() {
        return this.LIZIZ.LJIIIIZZ;
    }

    public C1562840qf9() {
        WebKitInitParams webKitInitParams = new WebKitInitParams();
        this.LIZIZ = webKitInitParams;
        this.LIZ = webKitInitParams.LIZ;
    }

    @Override // com.bytedance.lynx.hybrid.IKitInitParam
    public final void setGlobalProps(Map<String, ? extends Object> map) {
        this.LIZIZ.setGlobalProps(map);
    }

    @Override // com.bytedance.lynx.hybrid.IKitInitParam
    public final void setLoadUri(Uri uri) {
        this.LIZIZ.LJIIIIZZ = uri;
    }
}
