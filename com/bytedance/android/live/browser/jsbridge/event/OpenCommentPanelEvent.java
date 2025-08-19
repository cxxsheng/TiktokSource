package com.bytedance.android.live.browser.jsbridge.event;

import X.C01F8;
import X.InterfaceC1578390r4E;
import com.google.gson.JsonObject;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class OpenCommentPanelEvent {
    public final String LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final CommentCallback LJ;
    public final List<String> LJFF;
    public final int LJI;
    public final OpenCommentPanelAtUserParam LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final long LJIIJ;
    public final boolean LJIIJJI;
    public final JsonObject LJIIL;
    public boolean LJIILIIL;

    public interface CommentCallback {

        public static class Adapter implements CommentCallback {
            @Override // com.bytedance.android.live.browser.jsbridge.event.OpenCommentPanelEvent.CommentCallback
            public final void onCommentCanceled() {
            }

            @Override // com.bytedance.android.live.browser.jsbridge.event.OpenCommentPanelEvent.CommentCallback
            public final void onCommentFailed(String reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
            }

            @Override // com.bytedance.android.live.browser.jsbridge.event.OpenCommentPanelEvent.CommentCallback
            public final void onCommentSuccess(CharSequence charSequence, InterfaceC1578390r4E interfaceC1578390r4E, List<C01F8> list) {
            }
        }

        void onCommentCanceled();

        void onCommentFailed(String str);

        void onCommentSuccess(CharSequence charSequence, InterfaceC1578390r4E interfaceC1578390r4E, List<C01F8> list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OpenCommentPanelEvent)) {
            return false;
        }
        OpenCommentPanelEvent openCommentPanelEvent = (OpenCommentPanelEvent) obj;
        return Intrinsics.areEqual(this.LIZ, openCommentPanelEvent.LIZ) && this.LIZIZ == openCommentPanelEvent.LIZIZ && Intrinsics.areEqual(this.LIZJ, openCommentPanelEvent.LIZJ) && Intrinsics.areEqual(this.LIZLLL, openCommentPanelEvent.LIZLLL) && Intrinsics.areEqual(this.LJ, openCommentPanelEvent.LJ) && Intrinsics.areEqual(this.LJFF, openCommentPanelEvent.LJFF) && this.LJI == openCommentPanelEvent.LJI && Intrinsics.areEqual(this.LJII, openCommentPanelEvent.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, openCommentPanelEvent.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, openCommentPanelEvent.LJIIIZ) && this.LJIIJ == openCommentPanelEvent.LJIIJ && this.LJIIJJI == openCommentPanelEvent.LJIIJJI && Intrinsics.areEqual(this.LJIIL, openCommentPanelEvent.LJIIL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((((((((str == null ? 0 : str.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31;
        List<String> list = this.LJFF;
        int iHashCode2 = (((((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.LJI) * 31) + this.LJII.hashCode()) * 31;
        String str2 = this.LJIIIIZZ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJIIIZ;
        int iHashCode4 = str3 == null ? 0 : str3.hashCode();
        long j = this.LJIIJ;
        int i = (((((iHashCode3 + iHashCode4) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + (this.LJIIJJI ? 1231 : 1237)) * 31;
        JsonObject jsonObject = this.LJIIL;
        return i + (jsonObject != null ? jsonObject.hashCode() : 0);
    }

    public final String toString() {
        return "OpenCommentPanelEvent(content=" + this.LIZ + ", emojiDisplay=" + this.LIZIZ + ", requestPage=" + this.LIZJ + ", messageSource=" + this.LIZLLL + ", commentCallback=" + this.LJ + ", topicIds=" + this.LJFF + ", fromVsDiscussion=" + this.LJI + ", atUserParam=" + this.LJII + ", requestSource=" + this.LJIIIIZZ + ", defaultPanel=" + this.LJIIIZ + ", createTime=" + this.LJIIJ + ", isFromJsb=" + this.LJIIJJI + ", trackParams=" + this.LJIIL + ')';
    }

    public final CommentCallback getCommentCallback() {
        return this.LJ;
    }

    public final String getContent() {
        return this.LIZ;
    }

    public final long getCreateTime() {
        return this.LJIIJ;
    }

    public final String getMessageSource() {
        return this.LIZLLL;
    }

    public final String getRequestPage() {
        return this.LIZJ;
    }

    public final String getRequestSource() {
        return this.LJIIIIZZ;
    }

    public final boolean isFromPreview() {
        return this.LJIILIIL;
    }

    public final void setFromPreview(boolean z) {
        this.LJIILIIL = z;
    }

    public OpenCommentPanelEvent(String str, boolean z, String requestPage, String messageSource, CommentCallback commentCallback, List<String> list, int i, OpenCommentPanelAtUserParam atUserParam, String str2, String str3, long j, boolean z2, JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Intrinsics.checkNotNullParameter(messageSource, "messageSource");
        Intrinsics.checkNotNullParameter(commentCallback, "commentCallback");
        Intrinsics.checkNotNullParameter(atUserParam, "atUserParam");
        this.LIZ = str;
        this.LIZIZ = z;
        this.LIZJ = requestPage;
        this.LIZLLL = messageSource;
        this.LJ = commentCallback;
        this.LJFF = list;
        this.LJI = i;
        this.LJII = atUserParam;
        this.LJIIIIZZ = str2;
        this.LJIIIZ = str3;
        this.LJIIJ = j;
        this.LJIIJJI = z2;
        this.LJIIL = jsonObject;
    }
}
