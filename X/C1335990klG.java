package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.choosepopup.EventConfig;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0klG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1335990klG {

    @SerializedName("icon_light")
    public final UrlModel LIZ;

    @SerializedName("icon_dark")
    public final UrlModel LIZIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZJ;

    @SerializedName("subtitle")
    public final String LIZLLL;

    @SerializedName("schema")
    public final String LJ;

    @SerializedName("is_normal_shot")
    public final Boolean LJFF;

    @SerializedName("click_event")
    public final EventConfig LJI;

    @Expose(deserialize = false, serialize = false)
    public final transient Integer LJII;

    @Expose(deserialize = false, serialize = false)
    public final transient Function0<Boolean> LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1335990klG)) {
            return false;
        }
        C1335990klG c1335990klG = (C1335990klG) obj;
        return Intrinsics.areEqual(this.LIZ, c1335990klG.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1335990klG.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1335990klG.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1335990klG.LIZLLL) && Intrinsics.areEqual(this.LJ, c1335990klG.LJ) && Intrinsics.areEqual(this.LJFF, c1335990klG.LJFF) && Intrinsics.areEqual(this.LJI, c1335990klG.LJI) && Intrinsics.areEqual(this.LJII, c1335990klG.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1335990klG.LJIIIIZZ);
    }

    public final int hashCode() {
        UrlModel urlModel = this.LIZ;
        int iHashCode = (urlModel == null ? 0 : urlModel.hashCode()) * 31;
        UrlModel urlModel2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (urlModel2 == null ? 0 : urlModel2.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.LJFF;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        EventConfig eventConfig = this.LJI;
        int iHashCode7 = (iHashCode6 + (eventConfig == null ? 0 : eventConfig.hashCode())) * 31;
        Integer num = this.LJII;
        int iHashCode8 = (iHashCode7 + (num == null ? 0 : num.hashCode())) * 31;
        Function0<Boolean> function0 = this.LJIIIIZZ;
        return iHashCode8 + (function0 != null ? function0.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ItemConfig(iconLight=");
        sb.append(this.LIZ);
        sb.append(", iconDark=");
        sb.append(this.LIZIZ);
        sb.append(", title=");
        sb.append(this.LIZJ);
        sb.append(", subtitle=");
        sb.append(this.LIZLLL);
        sb.append(", schema=");
        sb.append(this.LJ);
        sb.append(", isNormalShot=");
        sb.append(this.LJFF);
        sb.append(", clickEvent=");
        sb.append(this.LJI);
        sb.append(", iconRes=");
        sb.append(this.LJII);
        sb.append(", action=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final EventConfig LIZ() {
        return this.LJI;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    public final Boolean LJFF() {
        return this.LJFF;
    }

    public C1335990klG() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public final UrlModel LIZIZ() {
        if (TiktokSkinHelper.isNightMode()) {
            return this.LIZIZ;
        }
        return this.LIZ;
    }

    public C1335990klG(UrlModel urlModel, UrlModel urlModel2, String str, String str2, String str3, Boolean bool, EventConfig eventConfig, Integer num, Function0<Boolean> function0) {
        this.LIZ = urlModel;
        this.LIZIZ = urlModel2;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = bool;
        this.LJI = eventConfig;
        this.LJII = num;
        this.LJIIIIZZ = function0;
    }
}
