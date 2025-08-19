package X;

import com.ss.android.ugc.aweme.feed.anchor.framework.constant.AnchorEllipsisType;
import com.ss.android.ugc.aweme.feed.anchor.framework.constant.AnchorPreSeparatorType;
import com.ss.android.ugc.aweme.feed.anchor.framework.constant.AnchorTextBoldType;
import com.ss.android.ugc.aweme.feed.anchor.framework.exp.TemplateAnchorBigFontAdaptV2;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import com.ss.ugc.aweme.AnchorPreSeparator;
import com.ss.ugc.aweme.AnchorTextBackGround;
import com.ss.ugc.aweme.AnchorTextStyle;
import com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19fo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21640119fo {
    public static final AnchorTextStyle LIZ;
    public static final AnchorTextStyle LIZIZ;
    public static final AnchorPreSeparator LIZJ;
    public static final AnchorTextStyle LIZLLL;
    public static final AnchorTextStyle LJ;
    public static final AnchorPreSeparator LJFF;
    public static final AnchorTextStyle LJI;
    public static final AnchorTextBackGround LJII;
    public static final AnchorPreSeparator LJIIIIZZ;

    static {
        AnchorTextBoldType anchorTextBoldType = AnchorTextBoldType.Default;
        Integer numValueOf = Integer.valueOf(anchorTextBoldType.getValue());
        AnchorEllipsisType anchorEllipsisType = AnchorEllipsisType.End;
        LIZ = new AnchorTextStyle(4, 14, "#FFFFFFFF", numValueOf, Integer.valueOf(anchorEllipsisType.getValue()));
        LIZIZ = new AnchorTextStyle(0, 14, "#FFFFFFFF", Integer.valueOf(anchorTextBoldType.getValue()), Integer.valueOf(anchorEllipsisType.getValue()));
        LIZJ = new AnchorPreSeparator(Integer.valueOf(AnchorPreSeparatorType.Vertical.getValue()), "");
        LIZLLL = new AnchorTextStyle(0, 11, "#C0FFFFFF", Integer.valueOf(anchorTextBoldType.getValue()), Integer.valueOf(anchorEllipsisType.getValue()));
        Integer numValueOf2 = Integer.valueOf(anchorTextBoldType.getValue());
        AnchorEllipsisType anchorEllipsisType2 = AnchorEllipsisType.NoEllipsis;
        LJ = new AnchorTextStyle(0, 12, "#C0FFFFFF", numValueOf2, Integer.valueOf(anchorEllipsisType2.getValue()));
        LJFF = new AnchorPreSeparator(Integer.valueOf(AnchorPreSeparatorType.Dots.getValue()), "");
        LJI = new AnchorTextStyle(4, 12, "#FFFFFFFF", Integer.valueOf(anchorTextBoldType.getValue()), Integer.valueOf(anchorEllipsisType2.getValue()));
        LJII = new AnchorTextBackGround(4, "#26FFFFFF");
        LJIIIIZZ = new AnchorPreSeparator(Integer.valueOf(AnchorPreSeparatorType.NoPreSeparator.getValue()), "");
    }

    public static int LIZ(InterfaceC987230bgk fontScale) {
        Intrinsics.checkNotNullParameter(fontScale, "fontScale");
        if (fontScale == FeedFontMode.SCALE_115) {
            if (((Boolean) TemplateAnchorBigFontAdaptV2.LIZ.getValue()).booleanValue()) {
                return UtilityKotlinExtentionsKt.getDpInt(13);
            }
            return UtilityKotlinExtentionsKt.getDpInt(12);
        }
        if (fontScale == FeedFontMode.SCALE_130) {
            return UtilityKotlinExtentionsKt.getDpInt(14);
        }
        return UtilityKotlinExtentionsKt.getDpInt(11);
    }

    public static int LIZIZ(InterfaceC987230bgk fontScale) {
        Intrinsics.checkNotNullParameter(fontScale, "fontScale");
        if (fontScale == FeedFontMode.SCALE_115) {
            return UtilityKotlinExtentionsKt.getDpInt(22);
        }
        if (fontScale == FeedFontMode.SCALE_130) {
            return UtilityKotlinExtentionsKt.getDpInt(24);
        }
        return UtilityKotlinExtentionsKt.getDpInt(20);
    }
}
