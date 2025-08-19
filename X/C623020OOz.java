package X;

import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.utils.JsonUtil;
import com.bytedance.android.ec.model.BenefitLabelSetting;
import com.bytedance.android.ec.model.ColorPattern;
import com.bytedance.android.ec.model.DivLinePattern;
import com.bytedance.android.ec.model.PromotionBenefitLabel;
import com.bytedance.android.ec.model.TextPattern;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0OOz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C623020OOz {
    public static BenefitLabelSetting LIZ;

    public static void LIZ(PromotionBenefitLabel benefitLabel) {
        TextPattern textPattern;
        ColorPattern colorPattern;
        Intrinsics.checkNotNullParameter(benefitLabel, "benefitLabel");
        if (benefitLabel.getTextPattern() != null && benefitLabel.getColorPattern() != null && benefitLabel.getDivLinePattern() != null) {
            return;
        }
        BenefitLabelSetting benefitLabelSetting = LIZ;
        DivLinePattern divLinePattern = null;
        if (benefitLabelSetting == null) {
            JsonUtil jsonUtil = JsonUtil.INSTANCE;
            String benefit_label_style_setting = ECSettingKeys.getBENEFIT_LABEL_STYLE_SETTING();
            if (!(!StringsKt__StringsKt.isBlank(benefit_label_style_setting)) || benefit_label_style_setting == null) {
                benefit_label_style_setting = "{  \"text_style\": {    \"1\": {      \"height\": 16,      \"text_size\": 10,      \"inner_padding\": 4    },    \"2\": {      \"height\": 20,      \"text_size\": 11,      \"inner_padding\": 4    }  },  \"color_style\": {    \"1\": {      \"left_text_color\": \"#FFFE2C55\",      \"right_text_color\": \"#FFFE2C55\",      \"left_bg_color\": \"\",      \"right_bg_color\": \"\",      \"border_color\": \"#33FE2C55\"    },    \"2\": {      \"left_text_color\": \"#FFFE2C55\",      \"right_text_color\": \"#FFFE2C55\",      \"left_bg_color\": \"\",      \"right_bg_color\": \"#14FE2C55\",      \"border_color\": \"#33FE2C55\"    },    \"3\": {      \"left_text_color\": \"#FFFE522C\",      \"right_text_color\": \"#FFFE522C\",      \"left_bg_color\": \"#14FE522C\",      \"right_bg_color\": \"#14FE522C\",      \"border_color\": \"#33FE522C\"    },    \"4\": {      \"left_text_color\": \"\",      \"right_text_color\": \"#FFAE7228\",      \"left_bg_color\": \"\",      \"right_bg_color\": \"#14AE7228\",      \"border_color\": \"#33AE7228\"    },    \"5\": {      \"left_text_color\": \"#FFFE522C\",      \"right_text_color\": \"#FFFE522C\",      \"left_bg_color\": \"#29FE522C\",      \"right_bg_color\": \"#14FE522C\",      \"border_color\": \"#33FE522C\"    },    \"6\": {      \"left_text_color\": \"#FFFF6B00\",      \"right_text_color\": \"#FFFF6B00\",      \"left_bg_color\": \"#14FF7A00\",      \"right_bg_color\": \"#14FF7A00\",      \"border_color\": \"#33FF7A00\"    },    \"7\": {      \"left_text_color\": \"#FFFE2C55\",      \"right_text_color\": \"#FFFE2C55\",      \"left_bg_color\": \"#21FE2C55\",      \"right_bg_color\": \"#0DFE2C55\",      \"border_color\": \"#33FE2C55\"    }  },  \"div_line\": {    \"1\": {      \"div_line_color\": \"#33FE2C55\",      \"div_line_style\": 1,      \"div_line_height\": 16    },    \"2\": {      \"div_line_color\": \"#33FE2C55\",      \"div_line_style\": 0,      \"div_line_height\": 16    },    \"3\": {      \"div_line_color\": \"#33FE522C\",      \"div_line_style\": 1,      \"div_line_height\": 16    },    \"4\": {      \"div_line_color\": \"#00000000\",      \"div_line_style\": 1,      \"div_line_height\": 16    },    \"5\": {      \"div_line_color\": \"#33FF7A00\",      \"div_line_style\": 1,      \"div_line_height\": 16    },    \"6\": {      \"div_line_color\": \"#33FE2C55\",      \"div_line_style\": 0,      \"div_line_height\": 10    },    \"7\": {      \"div_line_color\": \"#33FE522C\",      \"div_line_style\": 0,      \"div_line_height\": 10    }  }}";
            }
            benefitLabelSetting = (BenefitLabelSetting) jsonUtil.fromJson(benefit_label_style_setting, BenefitLabelSetting.class);
            if (benefitLabelSetting == null) {
                return;
            }
        }
        if (LIZ == null) {
            LIZ = benefitLabelSetting;
        }
        Map<Integer, TextPattern> textStyleMap = benefitLabelSetting.getTextStyleMap();
        if (textStyleMap != null) {
            textPattern = textStyleMap.get(Integer.valueOf(benefitLabel.getTextStyle()));
        } else {
            textPattern = null;
        }
        benefitLabel.setTextPattern(textPattern);
        Map<Integer, ColorPattern> colorStyleMap = benefitLabelSetting.getColorStyleMap();
        if (colorStyleMap != null) {
            colorPattern = colorStyleMap.get(Integer.valueOf(benefitLabel.getColorStyle()));
        } else {
            colorPattern = null;
        }
        benefitLabel.setColorPattern(colorPattern);
        Map<Integer, DivLinePattern> divLineMap = benefitLabelSetting.getDivLineMap();
        if (divLineMap != null) {
            divLinePattern = divLineMap.get(Integer.valueOf(benefitLabel.getDivLineStyle()));
        }
        benefitLabel.setDivLinePattern(divLinePattern);
    }
}
