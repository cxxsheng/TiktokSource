package X;

import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.ies.ugc.aweme.book.book.model.BookUserCommentStruct;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.setting.model.CommonResponse;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1040, reason: invalid class name */
/* loaded from: classes33.dex */
public final class AnonymousClass1040 extends CommonResponse implements InterfaceC1167540gNZ {

    @SerializedName("book_model")
    public final AnonymousClass1044 a;

    @SerializedName("header_info")
    public final AnonymousClass1041 b;

    @SerializedName("tabs")
    public final C1577330r2W c;

    @SerializedName("video_tab")
    public final C414070G5i d;

    @SerializedName("tab_data")
    public final List<AnonymousClass1041> e;

    @SerializedName(BgAudioManagerClient.API_CALLBACK_EXCEPTION)
    public Throwable f;

    @SerializedName("log_pb")
    public LogPbBean g;

    @SerializedName("book_detail")
    public C10EY h;

    @SerializedName("user_comment")
    public BookUserCommentStruct i;
    public BaseHttpRequestInfo<?> j;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnonymousClass1040)) {
            return false;
        }
        AnonymousClass1040 anonymousClass1040 = (AnonymousClass1040) obj;
        return Intrinsics.areEqual(this.a, anonymousClass1040.a) && Intrinsics.areEqual(this.b, anonymousClass1040.b) && Intrinsics.areEqual(this.c, anonymousClass1040.c) && Intrinsics.areEqual(this.d, anonymousClass1040.d) && Intrinsics.areEqual(this.e, anonymousClass1040.e) && Intrinsics.areEqual(this.f, anonymousClass1040.f) && Intrinsics.areEqual(this.g, anonymousClass1040.g) && Intrinsics.areEqual(this.h, anonymousClass1040.h) && Intrinsics.areEqual(this.i, anonymousClass1040.i);
    }

    @Override // X.InterfaceC1167540gNZ
    public final /* synthetic */ C1167510gNW getRequestLog() {
        return C1167560gNb.LIZ(this);
    }

    public final int hashCode() {
        AnonymousClass1044 anonymousClass1044 = this.a;
        int iHashCode = (anonymousClass1044 == null ? 0 : anonymousClass1044.hashCode()) * 31;
        AnonymousClass1041 anonymousClass1041 = this.b;
        int iHashCode2 = (iHashCode + (anonymousClass1041 == null ? 0 : anonymousClass1041.hashCode())) * 31;
        C1577330r2W c1577330r2W = this.c;
        int iHashCode3 = (iHashCode2 + (c1577330r2W == null ? 0 : c1577330r2W.hashCode())) * 31;
        C414070G5i c414070G5i = this.d;
        int iHashCode4 = (iHashCode3 + (c414070G5i == null ? 0 : c414070G5i.hashCode())) * 31;
        List<AnonymousClass1041> list = this.e;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        Throwable th = this.f;
        int iHashCode6 = (iHashCode5 + (th == null ? 0 : th.hashCode())) * 31;
        LogPbBean logPbBean = this.g;
        int iHashCode7 = (iHashCode6 + (logPbBean == null ? 0 : logPbBean.hashCode())) * 31;
        C10EY c10ey = this.h;
        int iHashCode8 = (iHashCode7 + (c10ey == null ? 0 : c10ey.hashCode())) * 31;
        BookUserCommentStruct bookUserCommentStruct = this.i;
        return iHashCode8 + (bookUserCommentStruct != null ? bookUserCommentStruct.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BookDetailResponse(bookModel=");
        sb.append(this.a);
        sb.append(", headerInfo=");
        sb.append(this.b);
        sb.append(", tabs=");
        sb.append(this.c);
        sb.append(", videoTab=");
        sb.append(this.d);
        sb.append(", tabData=");
        sb.append(this.e);
        sb.append(", exception=");
        sb.append(this.f);
        sb.append(", logPB=");
        sb.append(this.g);
        sb.append(", bookDetail=");
        sb.append(this.h);
        sb.append(", userComment=");
        sb.append(this.i);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C10EY LIZ() {
        return this.h;
    }

    public final AnonymousClass1044 LIZIZ() {
        return this.a;
    }

    public final AnonymousClass1041 LIZJ() {
        return this.b;
    }

    public final LogPbBean LIZLLL() {
        return this.g;
    }

    public final List<AnonymousClass1041> LJ() {
        return this.e;
    }

    public final C1577330r2W LJFF() {
        return this.c;
    }

    public final C414070G5i LJI() {
        return this.d;
    }

    @Override // X.InterfaceC1167540gNZ
    public final BaseHttpRequestInfo<?> getRequestInfo() {
        return this.j;
    }

    public final BookUserCommentStruct getUserComment() {
        return this.i;
    }

    public AnonymousClass1040() {
        this(null, null, null, null, null, null, null, null, null);
    }

    @Override // X.InterfaceC1167540gNZ
    public final void setRequestInfo(BaseHttpRequestInfo<?> baseHttpRequestInfo) {
        this.j = baseHttpRequestInfo;
    }

    public AnonymousClass1040(AnonymousClass1044 anonymousClass1044, AnonymousClass1041 anonymousClass1041, C1577330r2W c1577330r2W, C414070G5i c414070G5i, List<AnonymousClass1041> list, Throwable th, LogPbBean logPbBean, C10EY c10ey, BookUserCommentStruct bookUserCommentStruct) {
        this.a = anonymousClass1044;
        this.b = anonymousClass1041;
        this.c = c1577330r2W;
        this.d = c414070G5i;
        this.e = list;
        this.f = th;
        this.g = logPbBean;
        this.h = c10ey;
        this.i = bookUserCommentStruct;
    }
}
