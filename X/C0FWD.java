package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.DialogMobEventModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FWD, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FWD {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZ;

    @SerializedName("action_type")
    public int LIZIZ;

    @SerializedName("action_schema")
    public String LIZJ;

    @SerializedName("action_mob_event")
    public DialogMobEventModel LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0FWD)) {
            return false;
        }
        C0FWD c0fwd = (C0FWD) obj;
        return Intrinsics.areEqual(this.LIZ, c0fwd.LIZ) && this.LIZIZ == c0fwd.LIZIZ && Intrinsics.areEqual(this.LIZJ, c0fwd.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0fwd.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        DialogMobEventModel dialogMobEventModel = this.LIZLLL;
        return iHashCode2 + (dialogMobEventModel != null ? dialogMobEventModel.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PopupButton(text=");
        sb.append(this.LIZ);
        sb.append(", actionType=");
        sb.append(this.LIZIZ);
        sb.append(", actionSchema=");
        sb.append(this.LIZJ);
        sb.append(", actionMobEvent=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final DialogMobEventModel LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public C0FWD() {
        this("", 0, "", null);
    }

    public C0FWD(String str, int i, String str2, DialogMobEventModel dialogMobEventModel) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = str2;
        this.LIZLLL = dialogMobEventModel;
    }
}
