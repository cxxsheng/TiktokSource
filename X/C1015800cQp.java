package X;

import android.view.View;
import com.bytedance.locallife.biz.btm.ErrorUploader;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.host.btm.SaasBtmItem;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0cQp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1015800cQp {
    public final String LIZ;
    public String LIZIZ;
    public final SaasBtmItem.SaasBtmItemBuilder LIZJ;
    public View LIZLLL;
    public Object LJ;

    public final JSONObject LIZ() {
        SaasBtmItem saasBtmItemBuild = this.LIZJ.build();
        saasBtmItemBuild.LIZLLL.LIZ = this.LIZIZ;
        JSONObject jSONObjectLJII = HostServiceUtilsKt.LJIIL().LJII(saasBtmItemBuild);
        if (jSONObjectLJII.length() == 0) {
            if (C028N.LIZ(saasBtmItemBuild.LIZLLL.LIZ)) {
                ErrorUploader.LIZ(this.LIZLLL, this.LIZ, this.LJ);
                return jSONObjectLJII;
            }
            String strLIZJ = C1015820cQr.LIZJ(saasBtmItemBuild.LIZLLL.LIZJ);
            if (strLIZJ != null && strLIZJ.length() != 0) {
                saasBtmItemBuild.LIZLLL.LIZ = strLIZJ;
                jSONObjectLJII = HostServiceUtilsKt.LJIIL().LJII(saasBtmItemBuild);
                if (jSONObjectLJII.length() == 0) {
                    ErrorUploader.LIZ(this.LIZLLL, this.LIZ, this.LJ);
                }
            } else {
                ErrorUploader.LIZ(this.LIZLLL, this.LIZ, this.LJ);
                return jSONObjectLJII;
            }
        }
        return jSONObjectLJII;
    }

    public C1015800cQp(String btm, Boolean bool) {
        Intrinsics.checkNotNullParameter(btm, "btm");
        this.LIZ = btm;
        this.LIZJ = new SaasBtmItem.SaasBtmItemBuilder(btm, bool);
    }
}
