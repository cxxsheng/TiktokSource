package X;

import android.content.Context;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.discover.mixfeed.components.paragraph.scene.ParagraphTextScene;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xkd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public abstract class AbstractC861800Xkd<S> extends AbstractC861890Xkm<S> {
    @Override // X.AbstractC861890Xkm
    public final C865660Xqr LJII(SearchCardParams searchCardParams, final Aweme aweme) {
        int i;
        Intrinsics.checkNotNullParameter(searchCardParams, "searchCardParams");
        Context context = searchCardParams.a.fragment().getContext();
        if (context == null || aweme == null) {
            return null;
        }
        final int iLJFF = AbstractC861890Xkm.LJFF(context);
        InterfaceC860390XiM interfaceC860390XiM = new InterfaceC860390XiM(this) { // from class: X.0Xi6
            public final /* synthetic */ AbstractC861800Xkd<Object> LIZ;

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:105:0x021c  */
            /* JADX WARN: Removed duplicated region for block: B:106:0x0220  */
            /* JADX WARN: Removed duplicated region for block: B:107:0x0223  */
            /* JADX WARN: Removed duplicated region for block: B:111:0x0231  */
            /* JADX WARN: Removed duplicated region for block: B:126:0x026c  */
            /* JADX WARN: Removed duplicated region for block: B:128:0x0271  */
            /* JADX WARN: Removed duplicated region for block: B:129:0x0278  */
            /* JADX WARN: Removed duplicated region for block: B:22:0x0082  */
            /* JADX WARN: Removed duplicated region for block: B:45:0x0115  */
            /* JADX WARN: Removed duplicated region for block: B:49:0x0128  */
            /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.CharSequence] */
            /* JADX WARN: Type inference failed for: r22v0, types: [android.view.View, android.widget.TextView, com.ss.android.ugc.aweme.views.MaxLinesEllipsizeEndTextView, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r4v0, types: [android.text.SpannableStringBuilder, java.lang.CharSequence] */
            @Override // X.InterfaceC860390XiM
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(com.ss.android.ugc.aweme.kiwi.presenter.QContext r21, com.ss.android.ugc.aweme.views.MaxLinesEllipsizeEndTextView r22) {
                /*
                    Method dump skipped, instructions count: 638
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C860230Xi6.LIZ(com.ss.android.ugc.aweme.kiwi.presenter.QContext, com.ss.android.ugc.aweme.views.MaxLinesEllipsizeEndTextView):void");
            }

            {
                this.LIZ = this;
            }
        };
        String strLJ = AbstractC861890Xkm.LJ(aweme);
        C2190508bM c2190508bMLIZLLL = AbstractC861890Xkm.LIZLLL(context, aweme);
        float f = iLJFF;
        ParagraphTextScene paragraphTextScene = ParagraphTextScene.TEXT;
        if (C860150Xhy.LIZIZ) {
            i = 4;
        } else {
            i = C860150Xhy.LIZ;
        }
        return new C865660Xqr(null, 0, null, interfaceC860390XiM, null, null, i, f, false, strLJ, c2190508bMLIZLLL, null, paragraphTextScene, AbstractC861890Xkm.LIZJ(searchCardParams, aweme), 1591);
    }

    public static CharSequence LJIIIIZZ(CharSequence charSequence, TextPaint textPaint, int i, int i2) {
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequence, 0, ((SpannableStringBuilder) charSequence).length(), textPaint, i);
        Intrinsics.checkNotNullExpressionValue(builderObtain, "obtain(...)");
        builderObtain.setMaxLines(i2);
        builderObtain.setAlignment(Layout.Alignment.ALIGN_NORMAL);
        builderObtain.setEllipsize(TextUtils.TruncateAt.END);
        StaticLayout staticLayoutBuild = builderObtain.build();
        Intrinsics.checkNotNullExpressionValue(staticLayoutBuild, "build(...)");
        CharSequence text = staticLayoutBuild.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        return text;
    }
}
