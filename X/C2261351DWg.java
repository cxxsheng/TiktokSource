package X;

import android.view.View;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DWg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2261351DWg extends AbstractC2261431DWo {
    public C1693150u3K LIZJ;
    public DuxTextView LIZLLL;

    @Override // X.C1DY5
    public final boolean LJJLIIIJILLIZJL(boolean z, boolean z2, Aweme aweme, int i, C1DXQ awemeViewHolder) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(awemeViewHolder, "awemeViewHolder");
        return false;
    }

    @Override // X.C1DY5
    public final boolean isVisible() {
        return ViewUtils.LJI(this.LIZLLL);
    }

    @Override // X.C1DY5
    public final String LJJLIIIIJ() {
        DuxTextView duxTextView;
        CharSequence text;
        if (!isVisible() || (duxTextView = this.LIZLLL) == null || (text = duxTextView.getText()) == null) {
            return null;
        }
        return text.toString();
    }

    @Override // X.AbstractC2261431DWo, X.C1DY5
    public final void LIZ(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super.LIZ(itemView);
        ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2jo_res_0x7f0ab990);
        if (viewStub == null) {
            return;
        }
        this.LIZJ = new C1693150u3K(viewStub);
        viewStub.setLayoutResource(R.layout.__res_0x7f0d2ae7);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x005c  */
    @Override // X.C1DY5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJLIIIJ(com.ss.android.ugc.aweme.feed.model.Aweme r9, boolean r10) {
        /*
            r8 = this;
            java.lang.String r0 = "aweme"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            com.bytedance.dux.text.DuxTextView r0 = r8.LIZLLL
            if (r0 == 0) goto Lc
            com.bytedance.dux.tools.ViewExtensionsKt.makeGone(r0)
        Lc:
            r2 = 0
            if (r10 == 0) goto L10
            return r2
        L10:
            X.1DYI r0 = r8.LIZIZ
            if (r0 == 0) goto Lb7
            X.1DXT r0 = X.C1DXD.LIZ(r0)
            if (r0 == 0) goto Lb7
            int r1 = r0.LJIIIIZZ
            r0 = 2
            if (r1 == r0) goto L26
            r0 = 16
            if (r1 == r0) goto L26
            if (r1 == 0) goto L26
            return r2
        L26:
            boolean r0 = r9.isCopyRightLongVideo()
            if (r0 != 0) goto L2d
            return r2
        L2d:
            com.bytedance.dux.text.DuxTextView r1 = r8.LIZLLL
            r0 = 0
            if (r1 != 0) goto L41
            X.0u3K r1 = r8.LIZJ
            if (r1 == 0) goto L3f
            r0 = 2131408358(0x7f0ab5e6, float:1.8437793E38)
            android.view.View r0 = r1.LIZ(r0)
            com.bytedance.dux.text.DuxTextView r0 = (com.bytedance.dux.text.DuxTextView) r0
        L3f:
            r8.LIZLLL = r0
        L41:
            com.ss.ugc.aweme.LVideoBriefStruct r0 = r9.lvideoBrief
            r5 = 1
            if (r0 == 0) goto L5c
            com.ss.ugc.aweme.AlbumInfoStruct r7 = r0.albumInfo
            if (r7 == 0) goto L5c
            com.ss.ugc.aweme.EpisodeInfoStructNew r6 = r0.episodeInfo
            if (r6 == 0) goto L5c
            com.ss.ugc.aweme.EpisodeTitle r1 = r6.titleInfo
            if (r1 == 0) goto L7a
            java.lang.String r0 = r1.seqOnly
            if (r0 == 0) goto L7a
            if (r1 == 0) goto L5c
            java.lang.String r1 = r1.seqOnly
            if (r1 != 0) goto L5e
        L5c:
            java.lang.String r1 = ""
        L5e:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            r5 = r5 ^ r0
            if (r5 == 0) goto L75
            if (r1 == 0) goto L75
            com.bytedance.dux.text.DuxTextView r0 = r8.LIZLLL
            if (r0 == 0) goto L6e
            com.bytedance.dux.tools.ViewExtensionsKt.LJIIIIZZ(r0)
        L6e:
            com.bytedance.dux.text.DuxTextView r0 = r8.LIZLLL
            if (r0 == 0) goto L75
            r0.setText(r1)
        L75:
            boolean r0 = r8.isVisible()
            return r0
        L7a:
            long r3 = r6.episodeType
            r1 = 2
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L85
            java.lang.String r1 = "预告片"
            goto L5e
        L85:
            java.util.List<java.lang.Integer> r0 = r7.typeList
            if (r0 == 0) goto Lb4
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto Lb4
            int r1 = r0.intValue()
            r0 = 4
            if (r1 != r0) goto Lb4
            java.lang.String r2 = "期"
        L9a:
            int r0 = r7.seqsCount
            if (r0 <= r5) goto L5c
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r0 = 31532(0x7b2c, float:4.4186E-41)
            r1.append(r0)
            int r0 = r6.rank
            r1.append(r0)
            r1.append(r2)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            goto L5e
        Lb4:
            java.lang.String r2 = "集"
            goto L9a
        Lb7:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2261351DWg.LJJLIIIJ(com.ss.android.ugc.aweme.feed.model.Aweme, boolean):boolean");
    }
}
