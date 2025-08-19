package X;

import com.bytedance.scene.Scene;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ugc.android.ckresource.CKConfig;
import com.ss.ugc.android.ckresource.network.BaseRequestModel;
import com.ss.ugc.android.ckresource.network.CKRequestUtil;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* renamed from: X.0GbV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C422980GbV extends BaseRequestModel {
    public final int LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI = null;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZJ), this.LIZLLL, this.LJ, this.LJFF, this.LJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C422980GbV) {
            return CheckNpe.checkEqual(((C422980GbV) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CKTemplateUpdateFavoriteRequest:%s,%s,%s,%s,%s", LIZ());
    }

    @Override // com.ss.ugc.android.ckresource.network.BaseRequestModel
    public final HashMap<String, Object> toParamsMap(CKConfig cKConfig, Map<String, ? extends Object> map, boolean z) {
        HashMap<String, Object> map2 = new HashMap<>();
        if (z && cKConfig != null) {
            CKRequestUtil.LIZ.getClass();
            CKRequestUtil.LIZ(map2, cKConfig);
        }
        map2.put("action", Integer.valueOf(this.LIZJ));
        map2.put("template_ids", this.LIZLLL);
        String str = this.LJ;
        if (str != null) {
            map2.put("panel_key", str);
        }
        String str2 = this.LJFF;
        if (str2 != null) {
            map2.put("cut_same_sdk_version", str2);
        }
        String str3 = this.LJI;
        if (str3 != null) {
            map2.put(Scene.SCENE_SERVICE, str3);
        }
        if (map != null) {
            map2.putAll(map);
        }
        return map2;
    }

    public C422980GbV(int i, String str, String str2, String str3) {
        this.LIZJ = i;
        this.LIZLLL = str;
        this.LJ = str2;
        this.LJFF = str3;
    }
}
