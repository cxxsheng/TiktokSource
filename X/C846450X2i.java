package X;

import android.content.Context;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import java.util.List;

/* renamed from: X.0X2i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C846450X2i {
    public final /* synthetic */ Context LIZ;
    public final /* synthetic */ Integer LIZIZ;
    public final /* synthetic */ CommentColorMode LIZJ;
    public final /* synthetic */ List<String> LIZLLL;

    /* JADX WARN: Removed duplicated region for block: B:41:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.drawable.Drawable LIZ(java.lang.String r9) {
        /*
            r8 = this;
            android.content.Context r3 = r8.LIZ
            java.lang.Integer r5 = r8.LIZIZ
            com.ss.android.ugc.aweme.comment.constants.CommentColorMode r7 = r8.LIZJ
            java.util.List<java.lang.String> r1 = r8.LIZLLL
            if (r3 == 0) goto L1c
            r6 = 1
            r2 = 0
            if (r9 == 0) goto L1c
            int r0 = r9.length()
            if (r0 == 0) goto L1c
            if (r1 == 0) goto L1e
            boolean r0 = r1.contains(r9)
            if (r0 != r6) goto L1e
        L1c:
            r4 = 0
            return r4
        L1e:
            java.util.Map<java.lang.String, X.0X2h> r0 = X.C846490X2m.LIZJ
            java.lang.Object r4 = r0.get(r9)
            X.0X2h r4 = (X.C846440X2h) r4
            if (r4 == 0) goto L1c
            java.lang.String r0 = "colorMode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            int[] r1 = X.C846430X2g.LIZ
            int r0 = r7.ordinal()
            r1 = r1[r0]
            if (r1 == r6) goto L9e
            r0 = 2
            if (r1 == r0) goto L95
            java.lang.Integer r0 = r4.LIZIZ
            if (r0 == 0) goto Lb6
            int r0 = r0.intValue()
        L42:
            android.graphics.drawable.Drawable r4 = androidx.core.content.ContextCompat.getDrawable(r3, r0)
            if (r4 == 0) goto L1c
            r6 = 0
            if (r5 == 0) goto L8e
            int r0 = r4.getIntrinsicWidth()
            float r3 = (float) r0
            float r3 = r3 + r6
            int r0 = r4.getIntrinsicHeight()
            float r0 = (float) r0
            float r3 = r3 / r0
            int r0 = r5.intValue()
            float r1 = (float) r0
            float r1 = r1 * r3
            r0 = 1056964608(0x3f000000, float:0.5)
            float r1 = r1 + r0
            int r1 = (int) r1
            int r0 = r5.intValue()
            r4.setBounds(r2, r2, r1, r0)
        L68:
            int r0 = r4.getIntrinsicWidth()
            float r3 = (float) r0
            float r3 = r3 + r6
            int r0 = r4.getIntrinsicHeight()
            float r0 = (float) r0
            float r3 = r3 / r0
            com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService r1 = com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService.LIZ()
            java.lang.String r0 = "comment"
            float r1 = r1.getSpecialFontScale(r0)
            float r0 = X.C846490X2m.LIZIZ
            float r0 = r0 * r1
            float r3 = r3 * r0
            int r1 = com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt.LJFF(r3)
            int r0 = com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt.LJFF(r0)
            r4.setBounds(r2, r2, r1, r0)
            return r4
        L8e:
            float r0 = X.C846490X2m.LIZ
            int r0 = (int) r0
            r4.setBounds(r2, r2, r0, r0)
            goto L68
        L95:
            java.lang.Integer r0 = r4.LIZJ
            if (r0 == 0) goto Lb6
            int r0 = r0.intValue()
            goto L42
        L9e:
            boolean r0 = com.ss.android.ugc.aweme.setting.TiktokSkinHelper.isNightMode()
            if (r0 == 0) goto Lad
            java.lang.Integer r0 = r4.LIZJ
            if (r0 == 0) goto Lb6
            int r0 = r0.intValue()
            goto L42
        Lad:
            java.lang.Integer r0 = r4.LIZIZ
            if (r0 == 0) goto Lb6
            int r0 = r0.intValue()
            goto L42
        Lb6:
            r0 = 0
            goto L42
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C846450X2i.LIZ(java.lang.String):android.graphics.drawable.Drawable");
    }

    public C846450X2i(Context context, Integer num, CommentColorMode commentColorMode, List<String> list) {
        this.LIZ = context;
        this.LIZIZ = num;
        this.LIZJ = commentColorMode;
        this.LIZLLL = list;
    }
}
