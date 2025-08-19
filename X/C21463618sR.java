package X;

import com.ss.android.excitingvideo.utils.extensions.ExtensionsKt;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.18sR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public class C21463618sR implements InterfaceC21462618sH {
    public final /* synthetic */ C21462818sJ LIZ;

    public C21463618sR(C21462818sJ c21462818sJ) {
        this.LIZ = c21462818sJ;
    }

    public final boolean LIZ(boolean z, Map<String, ?> map, Map<String, ?> map2) {
        if (map != null) {
            C21462818sJ c21462818sJ = this.LIZ;
            if (c21462818sJ.G == null) {
                c21462818sJ.G = new JSONObject();
            }
            ExtensionsKt.putAll(this.LIZ.G, (Map<String, ? extends Object>) map);
        }
        if (map2 != null) {
            C21462818sJ c21462818sJ2 = this.LIZ;
            if (c21462818sJ2.H == null) {
                c21462818sJ2.H = new JSONObject();
            }
            ExtensionsKt.putAll(this.LIZ.H, (Map<String, ? extends Object>) map2);
        }
        if (z) {
            if (this.LIZ.BV() || this.LIZ.wV()) {
                int inspireTime = this.LIZ.e.getInspireTime();
                this.LIZ.zV(inspireTime, inspireTime, inspireTime);
                return true;
            }
            return false;
        }
        return false;
    }
}
