package com.bytedance.android.gamecp_business_impl.service.trace;

import X.C032S;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class GameTagTrackExtension extends C032S {
    public static volatile GameTagTrackExtension LIZIZ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(7));

    public static GameTagTrackExtension LJ() {
        if (LIZIZ == null) {
            synchronized (GameTagTrackExtension.class) {
                if (LIZIZ == null) {
                    LIZIZ = new GameTagTrackExtension();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final boolean LIZIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return ((Set) this.LIZ.getValue()).contains(eventName);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002c  */
    @Override // X.C032S
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(java.lang.String r10, X.C03B7 r11, com.ss.android.ugc.aweme.feed.model.Aweme r12, java.lang.String r13, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r14) {
        /*
            r9 = this;
            java.lang.String r0 = "eventName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "aweme"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r0 = "feedViewHolder"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            com.ss.ugc.aweme.GameTagSetStruct r2 = r12.gameTagInfo
            if (r2 == 0) goto L5b
            boolean r1 = r2.isGame
            com.ss.ugc.aweme.GameTagInfo r0 = r2.gameNameTag
            r3 = 0
            if (r0 == 0) goto L58
            long r6 = r0.tagId
            java.lang.String r8 = r0.tagName
            if (r8 != 0) goto L28
        L26:
            java.lang.String r8 = ""
        L28:
            com.ss.ugc.aweme.ContentTypeTagInfo r0 = r2.contentTypeTag
            if (r0 == 0) goto L2e
            long r3 = r0.tagId
        L2e:
            java.lang.String r2 = "is_game_video"
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r5 = 0
            java.lang.String r0 = "default"
            r11.LIZJ(r1, r2, r5, r0)
            java.lang.String r2 = "game_tag_id"
            java.lang.Long r1 = java.lang.Long.valueOf(r6)
            java.lang.String r0 = "default"
            r11.LIZJ(r1, r2, r5, r0)
            java.lang.String r1 = "game_tag_name"
            java.lang.String r0 = "default"
            r11.LIZJ(r8, r1, r5, r0)
            java.lang.String r2 = "game_tag_content_type"
            java.lang.Long r1 = java.lang.Long.valueOf(r3)
            java.lang.String r0 = "default"
            r11.LIZJ(r1, r2, r5, r0)
            return
        L58:
            r6 = 0
            goto L26
        L5b:
            java.lang.String r3 = "is_game_video"
            r2 = 0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            java.lang.String r0 = "default"
            r11.LIZJ(r1, r3, r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp_business_impl.service.trace.GameTagTrackExtension.LIZLLL(java.lang.String, X.03B7, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder):void");
    }
}
