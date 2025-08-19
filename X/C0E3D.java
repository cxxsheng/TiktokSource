package X;

import com.bytedance.android.ec.yata.common.popup.IPopupConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import java.util.UUID;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0E3D, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0E3D implements IPopupConfig {

    @SerializedName("popup_code")
    public final String LIZ;

    @SerializedName("id")
    public final String LIZIZ;

    @SerializedName("params")
    public final Map<String, Object> LIZJ;

    @SerializedName("initData")
    public Object LIZLLL;

    @Override // com.bytedance.android.ec.yata.common.popup.IPopupConfig
    public final String LIZJ() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.ec.yata.common.popup.IPopupConfig
    public final String LIZLLL() {
        return this.LIZ;
    }

    public C0E3D() {
        this(null, null, null, null);
    }

    @Override // com.bytedance.android.ec.yata.common.popup.IPopupConfig
    public final <T> T getData() {
        T t2 = (T) this.LIZLLL;
        if (!(t2 instanceof Object)) {
            return null;
        }
        return t2;
    }

    @Override // com.bytedance.android.ec.yata.common.popup.IPopupConfig
    public final String getUniqueId() {
        boolean z;
        Object obj;
        String str = this.LIZIZ;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        String string = null;
        if (z) {
            Map<String, Object> map = this.LIZJ;
            if (map != null) {
                obj = map.get("key");
            } else {
                obj = null;
            }
            if (!(obj instanceof String)) {
                obj = null;
            }
            str = (String) obj;
        }
        if (str == null || str.length() == 0) {
            UUID uuidRandomUUID = UUID.randomUUID();
            if (uuidRandomUUID != null) {
                string = uuidRandomUUID.toString();
            }
            str = string;
            if (str == null) {
                Intrinsics.throwNpe();
            }
        }
        return str;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        String str = this.LIZ;
        int iHashCode4 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        String str2 = this.LIZIZ;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        Map<String, Object> map = this.LIZJ;
        if (map != null) {
            iHashCode3 = map.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i3 = (i2 + iHashCode3) * 31;
        Object obj = this.LIZLLL;
        if (obj != null) {
            iHashCode4 = obj.hashCode();
        }
        return i3 + iHashCode4;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PopupConfig(popupCode=");
        sb.append(this.LIZ);
        sb.append(", nodeKey=");
        sb.append(this.LIZIZ);
        sb.append(", params=");
        sb.append(this.LIZJ);
        sb.append(", initData=");
        sb.append(this.LIZLLL);
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.ec.yata.common.popup.IPopupConfig
    public final void LIZIZ(C2348591Gpq c2348591Gpq) {
        this.LIZLLL = c2348591Gpq;
    }

    @Override // com.bytedance.android.ec.yata.common.popup.IPopupConfig
    public final Object LIZ(String str) {
        Map<String, Object> map = this.LIZJ;
        if (map != null) {
            return map.get(str);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C0E3D) {
                C0E3D c0e3d = (C0E3D) obj;
                if (Intrinsics.areEqual(this.LIZ, c0e3d.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0e3d.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0e3d.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0e3d.LIZLLL)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.ec.yata.common.popup.IPopupConfig
    public final void putParam(String str, Object obj) {
        Map<String, Object> map = this.LIZJ;
        if (map != null) {
            map.put(str, obj);
        }
    }

    @Override // com.bytedance.android.ec.yata.common.popup.IPopupConfig
    @Deprecated(message = "废弃，有Crash风险", replaceWith = @ReplaceWith(expression = "getParamValue(key)", imports = {}))
    public final <ParamType> ParamType getParam(String str, ParamType paramtype) {
        Map<String, Object> map = this.LIZJ;
        ParamType paramtype2 = null;
        if (map != null) {
            paramtype2 = (ParamType) map.get(str);
        }
        return (!(paramtype2 instanceof Object) || paramtype2 == null) ? paramtype : paramtype2;
    }

    public C0E3D(String str, String str2, Map<String, Object> map, Object obj) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = map;
        this.LIZLLL = obj;
    }
}
