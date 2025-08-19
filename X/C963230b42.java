package X;

import com.bytedance.ies.logic.model.api.BaseResponse;
import com.bytedance.ies.logic.model.api.response.ProfileNaviStuffDataModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b42, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963230b42 extends BaseResponse {

    @SerializedName("data")
    public List<ProfileNaviStuffDataModel> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C963230b42) && Intrinsics.areEqual(this.LIZ, ((C963230b42) obj).LIZ);
    }

    public final int hashCode() {
        List<ProfileNaviStuffDataModel> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @Override // com.bytedance.ies.logic.model.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProfileNaviUserStuffListResponse(userStuffList=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<ProfileNaviStuffDataModel> LIZ() {
        return this.LIZ;
    }

    public C963230b42() {
        this(new ArrayList());
    }

    public C963230b42(List<ProfileNaviStuffDataModel> list) {
        this.LIZ = list;
    }
}
