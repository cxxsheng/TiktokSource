package com.alibaba.gaiax.template;

import X.C14PH;
import X.C2283341EIv;
import X.C2296551Eo6;
import app.visly.stretch.AlignContent;
import app.visly.stretch.AlignItems;
import app.visly.stretch.AlignSelf;
import app.visly.stretch.Direction;
import app.visly.stretch.Display;
import app.visly.stretch.FlexDirection;
import app.visly.stretch.FlexWrap;
import app.visly.stretch.JustifyContent;
import app.visly.stretch.Overflow;
import app.visly.stretch.PositionType;
import com.alibaba.gaiax.template.GXSize;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class GXFlexBoxConvert {
    public static final GXFlexBoxConvert INSTANCE = new GXFlexBoxConvert();

    public final C14PH flexBasis(JSONObject cssJson) {
        Intrinsics.checkNotNullParameter(cssJson, "cssJson");
        String strOptString = cssJson.optString("flex-basis", null);
        if (strOptString == null) {
            return null;
        }
        return GXSize.Companion.create(strOptString).getValueDimension();
    }

    public final Float flexGrow(JSONObject cssJson) {
        Intrinsics.checkNotNullParameter(cssJson, "cssJson");
        String strOptString = cssJson.optString("flex-grow", null);
        if (strOptString == null) {
            return null;
        }
        return Float.valueOf(Float.parseFloat(strOptString));
    }

    public final Float flexShrink(JSONObject cssJson) {
        Intrinsics.checkNotNullParameter(cssJson, "cssJson");
        String strOptString = cssJson.optString("flex-shrink", null);
        if (strOptString == null) {
            return null;
        }
        return Float.valueOf(Float.parseFloat(strOptString));
    }

    public final Display display(JSONObject cssJson) {
        Intrinsics.checkNotNullParameter(cssJson, "cssJson");
        String strOptString = cssJson.optString("display");
        if (strOptString != null) {
            int iHashCode = strOptString.hashCode();
            if (iHashCode != 3145721) {
                if (iHashCode == 3387192 && strOptString.equals("none")) {
                    return Display.None;
                }
                return null;
            }
            if (strOptString.equals("flex")) {
                return Display.Flex;
            }
            return null;
        }
        return null;
    }

    public final PositionType positionType(JSONObject cssJson) {
        Intrinsics.checkNotNullParameter(cssJson, "cssJson");
        String strOptString = cssJson.optString("position");
        if (strOptString != null) {
            int iHashCode = strOptString.hashCode();
            if (iHashCode != -554435892) {
                if (iHashCode == 1728122231 && strOptString.equals("absolute")) {
                    return PositionType.Absolute;
                }
                return null;
            }
            if (strOptString.equals("relative")) {
                return PositionType.Relative;
            }
            return null;
        }
        return null;
    }

    public final AlignContent alignContent(JSONObject cssJson) {
        Intrinsics.checkNotNullParameter(cssJson, "cssJson");
        String strOptString = cssJson.optString("align-content");
        if (strOptString == null) {
            return null;
        }
        switch (strOptString.hashCode()) {
            case -1881872635:
                if (!strOptString.equals("stretch")) {
                    return null;
                }
                return AlignContent.Stretch;
            case -1364013995:
                if (!strOptString.equals("center")) {
                    return null;
                }
                return AlignContent.Center;
            case -46581362:
                if (!strOptString.equals("flex-start")) {
                    return null;
                }
                return AlignContent.FlexStart;
            case 441309761:
                if (!strOptString.equals("space-between")) {
                    return null;
                }
                return AlignContent.SpaceBetween;
            case 1742952711:
                if (!strOptString.equals("flex-end")) {
                    return null;
                }
                return AlignContent.FlexEnd;
            case 1937124468:
                if (!strOptString.equals("space-around")) {
                    return null;
                }
                return AlignContent.SpaceAround;
            default:
                return null;
        }
    }

    public final AlignItems alignItems(JSONObject cssJson) {
        Intrinsics.checkNotNullParameter(cssJson, "cssJson");
        String strOptString = cssJson.optString("align-items");
        if (strOptString == null) {
            return null;
        }
        switch (strOptString.hashCode()) {
            case -1881872635:
                if (!strOptString.equals("stretch")) {
                    return null;
                }
                return AlignItems.Stretch;
            case -1720785339:
                if (!strOptString.equals("baseline")) {
                    return null;
                }
                return AlignItems.Baseline;
            case -1364013995:
                if (!strOptString.equals("center")) {
                    return null;
                }
                return AlignItems.Center;
            case -46581362:
                if (!strOptString.equals("flex-start")) {
                    return null;
                }
                return AlignItems.FlexStart;
            case 1742952711:
                if (!strOptString.equals("flex-end")) {
                    return null;
                }
                return AlignItems.FlexEnd;
            default:
                return null;
        }
    }

    public final AlignSelf alignSelf(JSONObject cssJson) {
        Intrinsics.checkNotNullParameter(cssJson, "cssJson");
        String strOptString = cssJson.optString("align-self");
        if (strOptString == null) {
            return null;
        }
        switch (strOptString.hashCode()) {
            case -1881872635:
                if (!strOptString.equals("stretch")) {
                    return null;
                }
                return AlignSelf.Stretch;
            case -1720785339:
                if (!strOptString.equals("baseline")) {
                    return null;
                }
                return AlignSelf.Baseline;
            case -1364013995:
                if (!strOptString.equals("center")) {
                    return null;
                }
                return AlignSelf.Center;
            case -46581362:
                if (!strOptString.equals("flex-start")) {
                    return null;
                }
                return AlignSelf.FlexStart;
            case 3005871:
                if (!strOptString.equals("auto")) {
                    return null;
                }
                return AlignSelf.Auto;
            case 1742952711:
                if (!strOptString.equals("flex-end")) {
                    return null;
                }
                return AlignSelf.FlexEnd;
            default:
                return null;
        }
    }

    public final Float aspectRatio(JSONObject cssJson) {
        Intrinsics.checkNotNullParameter(cssJson, "cssJson");
        String strOptString = cssJson.optString("aspect-ratio", null);
        if (strOptString != null) {
            try {
                return Float.valueOf(Float.parseFloat(strOptString));
            } catch (Exception unused) {
                try {
                    if (StringsKt__StringsKt.contains$default((CharSequence) strOptString, (CharSequence) Constants.COLON_SEPARATOR, false, 2, (Object) null)) {
                        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strOptString, new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null);
                        return Float.valueOf(Float.parseFloat((String) listSplit$default.get(0)) / Float.parseFloat((String) listSplit$default.get(1)));
                    }
                } catch (Exception unused2) {
                }
            }
        }
        return null;
    }

    public final Direction direction(JSONObject cssJson) {
        Intrinsics.checkNotNullParameter(cssJson, "cssJson");
        String strOptString = cssJson.optString("direction");
        if (strOptString != null) {
            int iHashCode = strOptString.hashCode();
            if (iHashCode != 107498) {
                if (iHashCode != 1728122231) {
                    if (iHashCode == 1946980603 && strOptString.equals("inherit")) {
                        return Direction.Inherit;
                    }
                    return null;
                }
                if (strOptString.equals("absolute")) {
                    return Direction.RTL;
                }
                return null;
            }
            if (strOptString.equals("ltr")) {
                return Direction.LTR;
            }
            return null;
        }
        return null;
    }

    public final FlexDirection flexDirection(JSONObject cssJson) {
        Intrinsics.checkNotNullParameter(cssJson, "cssJson");
        String strOptString = cssJson.optString("flex-direction");
        if (strOptString == null) {
            return null;
        }
        switch (strOptString.hashCode()) {
            case -1448970769:
                if (!strOptString.equals("row-reverse")) {
                    return null;
                }
                return FlexDirection.RowReverse;
            case -1354837162:
                if (!strOptString.equals("column")) {
                    return null;
                }
                return FlexDirection.Column;
            case 113114:
                if (!strOptString.equals("row")) {
                    return null;
                }
                return FlexDirection.Row;
            case 1272730475:
                if (!strOptString.equals("column-reverse")) {
                    return null;
                }
                return FlexDirection.ColumnReverse;
            default:
                return null;
        }
    }

    public final FlexWrap flexWrap(JSONObject cssJson) {
        Intrinsics.checkNotNullParameter(cssJson, "cssJson");
        String strOptString = cssJson.optString("flex-wrap");
        if (strOptString != null) {
            int iHashCode = strOptString.hashCode();
            if (iHashCode != -1039592053) {
                if (iHashCode != -749527969) {
                    if (iHashCode == 3657802 && strOptString.equals("wrap")) {
                        return FlexWrap.Wrap;
                    }
                    return null;
                }
                if (strOptString.equals("wrap-reverse")) {
                    return FlexWrap.WrapReverse;
                }
                return null;
            }
            if (strOptString.equals("nowrap")) {
                return FlexWrap.NoWrap;
            }
            return null;
        }
        return null;
    }

    public final JustifyContent justifyContent(JSONObject cssJson) {
        Intrinsics.checkNotNullParameter(cssJson, "cssJson");
        String strOptString = cssJson.optString("justify-content");
        if (strOptString == null) {
            return null;
        }
        switch (strOptString.hashCode()) {
            case -1364013995:
                if (!strOptString.equals("center")) {
                    return null;
                }
                return JustifyContent.Center;
            case -46581362:
                if (!strOptString.equals("flex-start")) {
                    return null;
                }
                return JustifyContent.FlexStart;
            case 441309761:
                if (!strOptString.equals("space-between")) {
                    return null;
                }
                return JustifyContent.SpaceBetween;
            case 1742952711:
                if (!strOptString.equals("flex-end")) {
                    return null;
                }
                return JustifyContent.FlexEnd;
            case 1937124468:
                if (!strOptString.equals("space-around")) {
                    return null;
                }
                return JustifyContent.SpaceAround;
            case 2055030478:
                if (!strOptString.equals("space-evenly")) {
                    return null;
                }
                return JustifyContent.SpaceEvenly;
            default:
                return null;
        }
    }

    public final C2296551Eo6<C14PH> maxSize(JSONObject cssJson) {
        Intrinsics.checkNotNullParameter(cssJson, "cssJson");
        String strOptString = cssJson.optString("max-width", null);
        String strOptString2 = cssJson.optString("max-height", null);
        if (strOptString != null) {
            if (strOptString2 != null) {
                GXSize.Companion companion = GXSize.Companion;
                return new C2296551Eo6<>(companion.create(strOptString).getValueDimension(), companion.create(strOptString2).getValueDimension());
            }
            return new C2296551Eo6<>(GXSize.Companion.create(strOptString).getValueDimension(), GXSize.Auto.INSTANCE.getValueDimension());
        }
        if (strOptString2 == null || strOptString != null) {
            return null;
        }
        return new C2296551Eo6<>(GXSize.Auto.INSTANCE.getValueDimension(), GXSize.Companion.create(strOptString2).getValueDimension());
    }

    public final C2296551Eo6<C14PH> minSize(JSONObject cssJson) {
        Intrinsics.checkNotNullParameter(cssJson, "cssJson");
        String strOptString = cssJson.optString("min-width", null);
        String strOptString2 = cssJson.optString("min-height", null);
        if (strOptString != null) {
            if (strOptString2 != null) {
                GXSize.Companion companion = GXSize.Companion;
                return new C2296551Eo6<>(companion.create(strOptString).getValueDimension(), companion.create(strOptString2).getValueDimension());
            }
            return new C2296551Eo6<>(GXSize.Companion.create(strOptString).getValueDimension(), GXSize.Auto.INSTANCE.getValueDimension());
        }
        if (strOptString2 == null || strOptString != null) {
            return null;
        }
        return new C2296551Eo6<>(GXSize.Auto.INSTANCE.getValueDimension(), GXSize.Companion.create(strOptString2).getValueDimension());
    }

    public final Overflow overflow(JSONObject cssJson) {
        Intrinsics.checkNotNullParameter(cssJson, "cssJson");
        String strOptString = cssJson.optString("overflow");
        if (strOptString != null) {
            int iHashCode = strOptString.hashCode();
            if (iHashCode != -1217487446) {
                if (iHashCode != -907680051) {
                    if (iHashCode == 466743410 && strOptString.equals("visible")) {
                        return Overflow.Visible;
                    }
                    return null;
                }
                if (strOptString.equals("scroll")) {
                    return Overflow.Scroll;
                }
                return null;
            }
            if (strOptString.equals("hidden")) {
                return Overflow.Hidden;
            }
            return null;
        }
        return null;
    }

    public final C2283341EIv<C14PH> position(JSONObject cssJson) {
        Intrinsics.checkNotNullParameter(cssJson, "cssJson");
        if (positionType(cssJson) == PositionType.Absolute) {
            String strOptString = cssJson.optString("left", null);
            String strOptString2 = cssJson.optString("right", null);
            String strOptString3 = cssJson.optString("top", null);
            String strOptString4 = cssJson.optString("bottom", null);
            if ((strOptString != null && strOptString.length() != 0) || ((strOptString2 != null && strOptString2.length() != 0) || ((strOptString3 != null && strOptString3.length() != 0) || (strOptString4 != null && strOptString4.length() != 0)))) {
                GXSize.Companion companion = GXSize.Companion;
                if (strOptString == null) {
                    strOptString = "";
                }
                C14PH valueDimension = companion.create(strOptString).getValueDimension();
                if (strOptString2 == null) {
                    strOptString2 = "";
                }
                C14PH valueDimension2 = companion.create(strOptString2).getValueDimension();
                if (strOptString3 == null) {
                    strOptString3 = "";
                }
                C14PH valueDimension3 = companion.create(strOptString3).getValueDimension();
                if (strOptString4 == null) {
                    strOptString4 = "";
                }
                return new C2283341EIv<>(valueDimension, valueDimension2, valueDimension3, companion.create(strOptString4).getValueDimension());
            }
        }
        return null;
    }

    public final C2283341EIv<C14PH> positionByExtend(JSONObject cssJson) {
        Intrinsics.checkNotNullParameter(cssJson, "cssJson");
        String strOptString = cssJson.optString("left", null);
        String strOptString2 = cssJson.optString("right", null);
        String strOptString3 = cssJson.optString("top", null);
        String strOptString4 = cssJson.optString("bottom", null);
        if ((strOptString == null || strOptString.length() == 0) && ((strOptString2 == null || strOptString2.length() == 0) && ((strOptString3 == null || strOptString3.length() == 0) && (strOptString4 == null || strOptString4.length() == 0)))) {
            return null;
        }
        GXSize.Companion companion = GXSize.Companion;
        if (strOptString == null) {
            strOptString = "";
        }
        C14PH valueDimension = companion.create(strOptString).getValueDimension();
        if (strOptString2 == null) {
            strOptString2 = "";
        }
        C14PH valueDimension2 = companion.create(strOptString2).getValueDimension();
        if (strOptString3 == null) {
            strOptString3 = "";
        }
        C14PH valueDimension3 = companion.create(strOptString3).getValueDimension();
        if (strOptString4 == null) {
            strOptString4 = "";
        }
        return new C2283341EIv<>(valueDimension, valueDimension2, valueDimension3, companion.create(strOptString4).getValueDimension());
    }

    public final C2296551Eo6<C14PH> size(JSONObject cssJson) {
        Intrinsics.checkNotNullParameter(cssJson, "cssJson");
        String strOptString = cssJson.optString("width", null);
        String strOptString2 = cssJson.optString("height", null);
        if (strOptString != null) {
            if (strOptString2 != null) {
                GXSize.Companion companion = GXSize.Companion;
                return new C2296551Eo6<>(companion.create(strOptString).getValueDimension(), companion.create(strOptString2).getValueDimension());
            }
            return new C2296551Eo6<>(GXSize.Companion.create(strOptString).getValueDimension(), GXSize.Auto.INSTANCE.getValueDimension());
        }
        if (strOptString2 == null || strOptString != null) {
            return null;
        }
        return new C2296551Eo6<>(GXSize.Auto.INSTANCE.getValueDimension(), GXSize.Companion.create(strOptString2).getValueDimension());
    }

    public final C2283341EIv<C14PH> border(JSONObject cssJson) {
        Intrinsics.checkNotNullParameter(cssJson, "cssJson");
        String strOptString = cssJson.optString("border", null);
        if (strOptString != null) {
            C14PH valueDimension = GXSize.Companion.create(strOptString).getValueDimension();
            return new C2283341EIv<>(valueDimension, valueDimension, valueDimension, valueDimension);
        }
        String strOptString2 = cssJson.optString("border-left", null);
        String strOptString3 = cssJson.optString("border-right", null);
        String strOptString4 = cssJson.optString("border-top", null);
        String strOptString5 = cssJson.optString("border-bottom", null);
        if ((strOptString2 == null || strOptString2.length() == 0) && ((strOptString3 == null || strOptString3.length() == 0) && ((strOptString4 == null || strOptString4.length() == 0) && (strOptString5 == null || strOptString5.length() == 0)))) {
            return null;
        }
        GXSize.Companion companion = GXSize.Companion;
        if (strOptString2 == null) {
            strOptString2 = "";
        }
        C14PH valueDimension2 = companion.create(strOptString2).getValueDimension();
        if (strOptString3 == null) {
            strOptString3 = "";
        }
        C14PH valueDimension3 = companion.create(strOptString3).getValueDimension();
        if (strOptString4 == null) {
            strOptString4 = "";
        }
        C14PH valueDimension4 = companion.create(strOptString4).getValueDimension();
        if (strOptString5 == null) {
            strOptString5 = "";
        }
        return new C2283341EIv<>(valueDimension2, valueDimension3, valueDimension4, companion.create(strOptString5).getValueDimension());
    }

    public final C2283341EIv<C14PH> margin(JSONObject cssJson) {
        Intrinsics.checkNotNullParameter(cssJson, "cssJson");
        String strOptString = cssJson.optString("margin", null);
        if (strOptString != null) {
            C14PH valueDimension = GXSize.Companion.create(strOptString).getValueDimension();
            return new C2283341EIv<>(valueDimension, valueDimension, valueDimension, valueDimension);
        }
        String strOptString2 = cssJson.optString("margin-left", null);
        String strOptString3 = cssJson.optString("margin-right", null);
        String strOptString4 = cssJson.optString("margin-top", null);
        String strOptString5 = cssJson.optString("margin-bottom", null);
        if ((strOptString2 == null || strOptString2.length() == 0) && ((strOptString3 == null || strOptString3.length() == 0) && ((strOptString4 == null || strOptString4.length() == 0) && (strOptString5 == null || strOptString5.length() == 0)))) {
            return null;
        }
        GXSize.Companion companion = GXSize.Companion;
        if (strOptString2 == null) {
            strOptString2 = "";
        }
        C14PH valueDimension2 = companion.create(strOptString2).getValueDimension();
        if (strOptString3 == null) {
            strOptString3 = "";
        }
        C14PH valueDimension3 = companion.create(strOptString3).getValueDimension();
        if (strOptString4 == null) {
            strOptString4 = "";
        }
        C14PH valueDimension4 = companion.create(strOptString4).getValueDimension();
        if (strOptString5 == null) {
            strOptString5 = "";
        }
        return new C2283341EIv<>(valueDimension2, valueDimension3, valueDimension4, companion.create(strOptString5).getValueDimension());
    }

    public final C2283341EIv<C14PH> padding(JSONObject cssJson) {
        Intrinsics.checkNotNullParameter(cssJson, "cssJson");
        String strOptString = cssJson.optString("padding", null);
        if (strOptString != null) {
            C14PH valueDimension = GXSize.Companion.create(strOptString).getValueDimension();
            return new C2283341EIv<>(valueDimension, valueDimension, valueDimension, valueDimension);
        }
        String strOptString2 = cssJson.optString("padding-left", null);
        String strOptString3 = cssJson.optString("padding-right", null);
        String strOptString4 = cssJson.optString("padding-top", null);
        String strOptString5 = cssJson.optString("padding-bottom", null);
        if ((strOptString2 == null || strOptString2.length() == 0) && ((strOptString3 == null || strOptString3.length() == 0) && ((strOptString4 == null || strOptString4.length() == 0) && (strOptString5 == null || strOptString5.length() == 0)))) {
            return null;
        }
        GXSize.Companion companion = GXSize.Companion;
        if (strOptString2 == null) {
            strOptString2 = "";
        }
        C14PH valueDimension2 = companion.create(strOptString2).getValueDimension();
        if (strOptString3 == null) {
            strOptString3 = "";
        }
        C14PH valueDimension3 = companion.create(strOptString3).getValueDimension();
        if (strOptString4 == null) {
            strOptString4 = "";
        }
        C14PH valueDimension4 = companion.create(strOptString4).getValueDimension();
        if (strOptString5 == null) {
            strOptString5 = "";
        }
        return new C2283341EIv<>(valueDimension2, valueDimension3, valueDimension4, companion.create(strOptString5).getValueDimension());
    }
}
