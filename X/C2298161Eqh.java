package X;

import com.bytedance.memoryx.StringBuilderCache;
import io.noties.markwon.MarkwonConfiguration;
import io.noties.markwon.RenderProps;
import io.noties.markwon.SpanFactory;
import io.noties.markwon.core.CoreProps;
import io.noties.markwon.core.MarkwonTheme;
import io.noties.markwon.core.spans.BulletListItemSpan;
import io.noties.markwon.core.spans.ListMarginInfo;

/* renamed from: X.1Eqh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2298161Eqh implements SpanFactory {
    @Override // io.noties.markwon.SpanFactory
    public Object getSpans(MarkwonConfiguration markwonConfiguration, RenderProps renderProps) {
        int iLIZ = LIZ(markwonConfiguration, renderProps, null);
        boolean zBooleanValue = CoreProps.LJ.require(renderProps).booleanValue();
        if (CoreProps.ListItemType.BULLET == CoreProps.LIZ.require(renderProps)) {
            MarkwonTheme markwonThemeTheme = markwonConfiguration.theme();
            int iIntValue = ((Integer) renderProps.LIZ(CoreProps.LIZJ, -1)).intValue();
            if (iIntValue == 0 || iIntValue == -1) {
                iIntValue = CoreProps.LIZIZ.require(renderProps).intValue();
            }
            return new BulletListItemSpan(markwonThemeTheme, iIntValue, iLIZ, zBooleanValue);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(CoreProps.LIZLLL.require(renderProps));
        sb.append(".");
        sb.append((char) 160);
        return new C2297741Eq1(markwonConfiguration.theme(), null, StringBuilderCache.release(sb), iLIZ, zBooleanValue);
    }

    public static int LIZ(MarkwonConfiguration markwonConfiguration, RenderProps renderProps, ListMarginInfo listMarginInfo) {
        int listMargin;
        try {
            int iIntValue = ((Integer) renderProps.LIZ(CoreProps.LIZIZ, -1)).intValue();
            int iIntValue2 = ((Integer) renderProps.LIZ(CoreProps.LIZJ, -1)).intValue();
            if (iIntValue != -1 && iIntValue2 != -1) {
                if (listMarginInfo != null) {
                    listMargin = listMarginInfo.getListMargin();
                } else {
                    listMargin = markwonConfiguration.theme().LIZJ;
                }
                if (iIntValue == 0 && iIntValue2 != 0) {
                    return iIntValue2 * listMargin;
                }
                return 0;
            }
            return 0;
        } catch (Exception unused) {
            return 0;
        }
    }
}
