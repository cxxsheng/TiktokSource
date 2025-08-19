package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ffl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1140380ffl {
    public static final /* synthetic */ int LJI = 0;

    @SerializedName("item_id")
    public final String LIZ;

    @SerializedName("url_model")
    public final UrlModel LIZIZ;

    @SerializedName("author_nickname")
    public final String LIZJ;

    @SerializedName("author_uid")
    public final String LIZLLL;

    @SerializedName("is_video")
    public final int LJ;

    @SerializedName("author_cover_url")
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1140380ffl)) {
            return false;
        }
        C1140380ffl c1140380ffl = (C1140380ffl) obj;
        return Intrinsics.areEqual(this.LIZ, c1140380ffl.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1140380ffl.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1140380ffl.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1140380ffl.LIZLLL) && this.LJ == c1140380ffl.LJ && Intrinsics.areEqual(this.LJFF, c1140380ffl.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        UrlModel urlModel = this.LIZIZ;
        int iHashCode2 = (iHashCode + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.LJ) * 31;
        String str4 = this.LJFF;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FriendVideoShareAwemeInfoModel(itemId=");
        sb.append(this.LIZ);
        sb.append(", urlModel=");
        sb.append(this.LIZIZ);
        sb.append(", authorNickname=");
        sb.append(this.LIZJ);
        sb.append(", authorUid=");
        sb.append(this.LIZLLL);
        sb.append(", isVideo=");
        sb.append(this.LJ);
        sb.append(", authorCoverUrl=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1140380ffl() {
        this(null, null, null, null, 1, null);
    }

    public final String LIZ() {
        try {
            String json = GsonUtil.toJson(this);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            return json;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.friend_video_share.vm.FriendVideoShareAwemeInfoModel", "tjstr", "java/lang/Throwable", ProfileManager.VERSION);
            ALog.e("FriendVideoShareAwemeInfoModel", "toJsonString failed, t=" + th);
            return "{}";
        }
    }

    public C1140380ffl(String str, UrlModel urlModel, String str2, String str3, int i, String str4) {
        this.LIZ = str;
        this.LIZIZ = urlModel;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = i;
        this.LJFF = str4;
    }
}
