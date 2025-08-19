package X;

import android.view.View;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.block.StaggerVideoBottomBlock;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XsC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C866490XsC extends StaggerVideoBottomBlock {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C866490XsC(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00a6 A[PHI: r0
      0x00a6: PHI (r0v28 java.lang.String) = (r0v12 java.lang.String), (r0v29 java.lang.String) binds: [B:43:0x00a4, B:24:0x0050] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.block.StaggerBottomBlock
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r6) {
        /*
            r5 = this;
            java.lang.String r0 = "aweme"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.bytedance.dux.text.DuxTextView r1 = r5.LJIIIIZZ
            com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct r0 = r6.getSearchExtraStruct()
            r4 = 0
            if (r0 == 0) goto Laa
            java.lang.String r0 = r0.getAiVideoTitle()
        L12:
            java.lang.String r2 = ""
            r3 = 0
            if (r0 != 0) goto L33
            com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct r0 = r6.getSearchExtraStruct()
            if (r0 == 0) goto L23
            java.lang.String r0 = r0.getOptimizeTitleDesc()
            if (r0 != 0) goto L33
        L23:
            java.lang.String r0 = r6.getDesc()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 == 0) goto L33
            boolean r0 = com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.MixMultiColumnExperiment.LIZJ
            if (r0 != 0) goto L33
            r3 = 8
        L33:
            r1.setVisibility(r3)
            com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct r0 = r6.getSearchExtraStruct()
            if (r0 == 0) goto La8
            java.lang.String r0 = r0.getAiVideoTitle()
        L40:
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r0)
            if (r0 == 0) goto L7a
            com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct r0 = r6.getSearchExtraStruct()
            if (r0 == 0) goto L52
            java.lang.String r0 = r0.getAiVideoTitle()
        L50:
            if (r0 != 0) goto La6
        L52:
            java.lang.String r0 = com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.block.StaggerBottomBlock.LIZIZ(r2)
            r1.setText(r0)
            boolean r0 = com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.MixMultiColumnExperiment.LIZJ
            if (r0 == 0) goto L6c
            r5.LJ()
            com.bytedance.dux.text.DuxTextView r1 = r5.LJIIIIZZ
            r0 = 1099169792(0x41840000, float:16.5)
            float r0 = X.C901003Xh.LIZ(r0)
            int r0 = (int) r0
            r1.setLineHeight(r0)
        L6c:
            boolean r0 = com.ss.android.ugc.aweme.search.abtest.settings.SearchIterationCodeSettings.LIZ()
            if (r0 == 0) goto Lad
            java.lang.String r1 = "StaggerVideoImageBottom"
            java.lang.String r0 = "[bindDesc] fixMultiColumnUiDisable"
            X.C1181120gjT.LIZ(r1, r0)
            return
        L7a:
            com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct r0 = r6.getSearchExtraStruct()
            if (r0 == 0) goto L84
            java.lang.String r4 = r0.getOptimizeTitleDesc()
        L84:
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r4)
            if (r0 == 0) goto L95
            com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct r0 = r6.getSearchExtraStruct()
            if (r0 == 0) goto L52
            java.lang.String r0 = r0.getOptimizeTitleDesc()
            goto L50
        L95:
            java.lang.String r0 = r6.getDesc()
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r0)
            if (r0 == 0) goto La4
            java.lang.String r0 = r6.getDesc()
            goto L50
        La4:
            java.lang.String r0 = "发布了内容"
        La6:
            r2 = r0
            goto L52
        La8:
            r0 = r4
            goto L40
        Laa:
            r0 = r4
            goto L12
        Lad:
            r0 = 1077936128(0x40400000, float:3.0)
            float r2 = com.bytedance.dux.tools.DuxUnitExtensionKt.dp2px(r0)
            com.bytedance.dux.text.DuxTextView r1 = r5.LJIIIIZZ
            r0 = 1065353216(0x3f800000, float:1.0)
            r1.setLineSpacing(r2, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[bindDesc] setLineSpacing:"
            r1.append(r0)
            r1.append(r2)
            r0 = 32
            r1.append(r0)
            java.lang.String r0 = r5.LJIIJJI
            r1.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C866490XsC.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }
}
