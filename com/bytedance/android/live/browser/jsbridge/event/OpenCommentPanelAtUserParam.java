package com.bytedance.android.live.browser.jsbridge.event;

import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class OpenCommentPanelAtUserParam {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;

    public OpenCommentPanelAtUserParam() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OpenCommentPanelAtUserParam)) {
            return false;
        }
        OpenCommentPanelAtUserParam openCommentPanelAtUserParam = (OpenCommentPanelAtUserParam) obj;
        return Intrinsics.areEqual(this.LIZ, openCommentPanelAtUserParam.LIZ) && Intrinsics.areEqual(this.LIZIZ, openCommentPanelAtUserParam.LIZIZ) && Intrinsics.areEqual(this.LIZJ, openCommentPanelAtUserParam.LIZJ) && Intrinsics.areEqual(this.LIZLLL, openCommentPanelAtUserParam.LIZLLL) && Intrinsics.areEqual(this.LJ, openCommentPanelAtUserParam.LJ) && Intrinsics.areEqual(this.LJFF, openCommentPanelAtUserParam.LJFF) && Intrinsics.areEqual(this.LJI, openCommentPanelAtUserParam.LJI) && Intrinsics.areEqual(this.LJII, openCommentPanelAtUserParam.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, openCommentPanelAtUserParam.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, openCommentPanelAtUserParam.LJIIIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.LJIIIZ;
        return iHashCode9 + (str10 != null ? str10.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OpenCommentPanelAtUserParam(replyUserId=");
        sb.append(this.LIZ);
        sb.append(", replyUserName=");
        sb.append(this.LIZIZ);
        sb.append(", switchType=");
        sb.append(this.LIZJ);
        sb.append(", preAtUserId=");
        sb.append(this.LIZLLL);
        sb.append(", preAtSecUserId=");
        sb.append(this.LJ);
        sb.append(", preAtUserName=");
        sb.append(this.LJFF);
        sb.append(", commentId=");
        sb.append(this.LJI);
        sb.append(", vsEventPage=");
        sb.append(this.LJII);
        sb.append(", toCommentCategory=");
        sb.append(this.LJIIIIZZ);
        sb.append(", vsReplyClickPosition=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ OpenCommentPanelAtUserParam(int i) {
        this(GeckoXAdapter.INVALID_BUCKET_ID, "", "unknown", "", "", "", "", "", "", "");
    }

    public OpenCommentPanelAtUserParam(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = str7;
        this.LJII = str8;
        this.LJIIIIZZ = str9;
        this.LJIIIZ = str10;
    }
}
