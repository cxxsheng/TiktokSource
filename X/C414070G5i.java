package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G5i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C414070G5i implements InterfaceC422200GaF {

    @SerializedName("tab_id")
    public final String a;

    @SerializedName("next_offset")
    public final Integer b;

    @SerializedName("has_more")
    public final boolean c;

    @SerializedName("video_list")
    public final List<Aweme> d;

    @SerializedName("log_pb")
    public LogPbBean e;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C414070G5i)) {
            return false;
        }
        C414070G5i c414070G5i = (C414070G5i) obj;
        return Intrinsics.areEqual(this.a, c414070G5i.a) && Intrinsics.areEqual(this.b, c414070G5i.b) && this.c == c414070G5i.c && Intrinsics.areEqual(this.d, c414070G5i.d) && Intrinsics.areEqual(this.e, c414070G5i.e);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.b;
        int iHashCode2 = (((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + (this.c ? 1231 : 1237)) * 31;
        List<Aweme> list = this.d;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        LogPbBean logPbBean = this.e;
        return iHashCode3 + (logPbBean != null ? logPbBean.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BookVideoTab(tabId=");
        sb.append(this.a);
        sb.append(", nextOffset=");
        sb.append(this.b);
        sb.append(", hasMore=");
        sb.append(this.c);
        sb.append(", videoList=");
        sb.append(this.d);
        sb.append(", logPB=");
        sb.append(this.e);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.c;
    }

    public final Integer LIZIZ() {
        return this.b;
    }

    public final String LIZJ() {
        return this.a;
    }

    public final List<Aweme> LIZLLL() {
        return this.d;
    }

    @Override // X.InterfaceC422200GaF
    public final LogPbBean getLogPb() {
        return this.e;
    }

    public C414070G5i() {
        this(null, null, false, null, null);
    }

    public final void LJ(LogPbBean logPbBean) {
        this.e = logPbBean;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C414070G5i(String str, Integer num, boolean z, List<? extends Aweme> list, LogPbBean logPbBean) {
        this.a = str;
        this.b = num;
        this.c = z;
        this.d = list;
        this.e = logPbBean;
    }
}
