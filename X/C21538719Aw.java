package X;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ReplacementSpan;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.ss.android.mannor_data.model.ComponentData;
import com.ss.android.mannor_data.model.StyleTemplate;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.power.FeedAdComponentPowerDowngradeOpt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeAdData;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeTextLabelModel;
import com.ss.android.ugc.aweme.feed.quick.helper.DescCommonHelper;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19Aw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21538719Aw {
    public static final C21538719Aw LIZ = new C21538719Aw();

    public static boolean LIZIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (aweme.isAd()) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            Intrinsics.checkNotNull(awemeRawAdLIZIZ);
            if (awemeRawAdLIZIZ.getLabel() != null) {
                AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
                Intrinsics.checkNotNull(awemeRawAdLIZIZ2);
                if (awemeRawAdLIZIZ2.isRightStyle()) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static TextExtraStruct LIZJ(Aweme aweme) {
        int length;
        int length2;
        TextExtraStruct textExtraStruct = new TextExtraStruct();
        textExtraStruct.setType(65286);
        if (aweme != null && !TextUtils.isEmpty(aweme.getDesc())) {
            String desc = aweme.getDesc();
            if (desc == null) {
                desc = "";
            }
            length = desc.length();
            length2 = LJFF(aweme).length() + length;
        } else {
            length = 0;
            length2 = 0;
        }
        textExtraStruct.setStart(length);
        textExtraStruct.setEnd(length2);
        return textExtraStruct;
    }

    public static String LJ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeAdData awemeAdData;
        if (C1975207hj.LIZ(aweme) && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (awemeAdData = awemeRawAdLIZIZ.adData) != null && Intrinsics.areEqual(awemeAdData.getShowGuaranteeLabel(), Boolean.TRUE)) {
            return "    保障";
        }
        return " [t]";
    }

    public static String LJFF(Aweme aweme) {
        String labelName;
        String labelName2;
        AwemeRawAd awemeRawAdLIZIZ;
        if (SplashAdServices.LIZIZ().LIZ(aweme)) {
            return "";
        }
        if (C1975207hj.LIZ(aweme)) {
            Intrinsics.checkNotNull(aweme);
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
            Intrinsics.checkNotNull(awemeRawAdLIZIZ2);
            if (awemeRawAdLIZIZ2.getLabel() != null) {
                AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
                Intrinsics.checkNotNull(awemeRawAdLIZIZ3);
                AwemeTextLabelModel label = awemeRawAdLIZIZ3.getLabel();
                Integer numValueOf = null;
                if (label != null) {
                    labelName = label.getLabelName();
                } else {
                    labelName = null;
                }
                if (!TextUtils.isEmpty(labelName)) {
                    StringBuilder sb = new StringBuilder(" ");
                    AwemeRawAd awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme);
                    Intrinsics.checkNotNull(awemeRawAdLIZIZ4);
                    AwemeTextLabelModel label2 = awemeRawAdLIZIZ4.getLabel();
                    if (label2 != null) {
                        labelName2 = label2.getLabelName();
                    } else {
                        labelName2 = null;
                    }
                    sb.append(labelName2);
                    AwemeRawAd awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(aweme);
                    Intrinsics.checkNotNull(awemeRawAdLIZIZ5);
                    AwemeTextLabelModel label3 = awemeRawAdLIZIZ5.getLabel();
                    if (label3 != null) {
                        numValueOf = Integer.valueOf(label3.getStyleType());
                    }
                    if (numValueOf == 3 || ((awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getAdLabelStyle() == 1)) {
                        sb.append("   ");
                    }
                    String string = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    return string;
                }
                return " [t]";
            }
            return " [t]";
        }
        return " [t]";
    }

    public static C04G9 LIZLLL(AwemeTextLabelModel awemeLabelModel, FragmentActivity context, Integer num) {
        Intrinsics.checkNotNullParameter(awemeLabelModel, "awemeLabelModel");
        Intrinsics.checkNotNullParameter(context, "context");
        return new C04G9(context, awemeLabelModel.getBgColor(), awemeLabelModel.getLabelName(), awemeLabelModel.getTextColor(), R.drawable.__res_0x7f081286, num);
    }

    public static ReplacementSpan LJI(Aweme aweme, AwemeTextLabelModel awemeLabelModel, FragmentActivity context, Integer num) {
        AwemeRawAd awemeRawAdLIZIZ;
        StyleTemplate styleTemplate;
        Map<String, ComponentData> componentDataMap;
        ComponentData componentData;
        Intrinsics.checkNotNullParameter(awemeLabelModel, "awemeLabelModel");
        Intrinsics.checkNotNullParameter(context, "context");
        if (awemeLabelModel.getStyleType() == 3) {
            return new C04G9(context, awemeLabelModel.getBgColor(), awemeLabelModel.getLabelName(), awemeLabelModel.getTextColor(), R.drawable.__res_0x7f081478, num);
        }
        int iIntValue = 0;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (styleTemplate = awemeRawAdLIZIZ.styleTemplate) != null && (componentDataMap = styleTemplate.getComponentDataMap()) != null && (componentData = componentDataMap.get("1269")) != null && componentData.getMannorEnable() && !FeedAdComponentPowerDowngradeOpt.LIZIZ(aweme, "mannor")) {
            C191K c191k = new C191K();
            EventBusWrapper.post(c191k);
            return c191k.LIZ;
        }
        String bgColor = awemeLabelModel.getBgColor();
        String labelName = awemeLabelModel.getLabelName();
        String textColor = awemeLabelModel.getTextColor();
        if (num != null) {
            iIntValue = num.intValue();
        }
        C04BV c04bv = new C04BV(context, bgColor, labelName, textColor, iIntValue);
        c04bv.l = awemeLabelModel.isAdHollowText();
        return c04bv;
    }

    public static CharSequence LIZ(CharSequence charSequence, int i, Aweme aweme, FragmentActivity context) {
        SpannableStringBuilder spannableStringBuilder;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(context, "context");
        String strLJ = LJ(aweme);
        int length = strLJ.length() + i;
        if (charSequence == null || i < 0 || charSequence.length() < length || !TextUtils.equals(charSequence.subSequence(i, length).toString(), LJ(aweme)) || SplashAdServices.LIZIZ().LIZ(aweme)) {
            return charSequence;
        }
        if (charSequence instanceof SpannableStringBuilder) {
            spannableStringBuilder = (SpannableStringBuilder) charSequence;
        } else {
            spannableStringBuilder = new SpannableStringBuilder(charSequence);
        }
        AwemeTextLabelModel awemeTextLabelModel = new AwemeTextLabelModel();
        awemeTextLabelModel.setLabelName("保障");
        awemeTextLabelModel.setTextColor("#99FFFFFF");
        awemeTextLabelModel.setBgColor("#1AFFFFFF");
        Integer numLJIIIIZZ = C21620319cc.LIZIZ.LIZJ().LJIIIIZZ();
        if (numLJIIIIZZ == null) {
            DescCommonHelper.LIZ.getClass();
            C1679930ti0 c1679930ti0LIZLLL = DescCommonHelper.LIZLLL(true);
            if (c1679930ti0LIZLLL != null) {
                numLJIIIIZZ = Integer.valueOf(c1679930ti0LIZLLL.LIZIZ);
            } else {
                numLJIIIIZZ = null;
            }
        }
        spannableStringBuilder.setSpan(new C04G9(context, awemeTextLabelModel.getBgColor(), awemeTextLabelModel.getLabelName(), awemeTextLabelModel.getTextColor(), R.drawable.__res_0x7f081288, numLJIIIIZZ, true), i + 1, i + strLJ.length(), 17);
        return spannableStringBuilder;
    }
}
