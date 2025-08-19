package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.ss.android.ugc.aweme.requestcombine.model.SettingCombineModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jgw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1294870jgw {
    public final SettingCombineModel LIZ;
    public final SettingCombineModel LIZIZ;
    public final JsonElement LIZJ;

    public C1294870jgw() {
        this(null, null, null, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1294870jgw)) {
            return false;
        }
        C1294870jgw c1294870jgw = (C1294870jgw) obj;
        return Intrinsics.areEqual(this.LIZ, c1294870jgw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1294870jgw.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1294870jgw.LIZJ);
    }

    public final int hashCode() {
        SettingCombineModel settingCombineModel = this.LIZ;
        int iHashCode = (settingCombineModel == null ? 0 : settingCombineModel.hashCode()) * 31;
        SettingCombineModel settingCombineModel2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (settingCombineModel2 == null ? 0 : settingCombineModel2.hashCode())) * 31;
        JsonElement jsonElement = this.LIZJ;
        return iHashCode2 + (jsonElement != null ? jsonElement.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AfterHandlerModel(settingCombineModel=");
        sb.append(this.LIZ);
        sb.append(", optSettingModels=");
        sb.append(this.LIZIZ);
        sb.append(", freeFlowSettings=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1294870jgw(SettingCombineModel settingCombineModel, SettingCombineModel settingCombineModel2, JsonElement jsonElement, int i) {
        settingCombineModel = (i & 1) != 0 ? null : settingCombineModel;
        settingCombineModel2 = (i & 2) != 0 ? null : settingCombineModel2;
        jsonElement = (i & 4) != 0 ? null : jsonElement;
        this.LIZ = settingCombineModel;
        this.LIZIZ = settingCombineModel2;
        this.LIZJ = jsonElement;
    }
}
