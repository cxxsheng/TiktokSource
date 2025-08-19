package X;

import android.graphics.PointF;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Area;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0L7J, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L7J {
    public static final InteractStickerStruct LIZIZ(Area area) {
        Intrinsics.checkNotNullParameter(area, "<this>");
        InteractStickerStruct interactStickerStructLIZ = C739590St0.LIZ(area.getType(), area.getRotation(), area.getScale(), new PointF(area.getCenterX(), area.getCenterY()), new PointF(area.getWidth(), area.getHeight()), area.getStartTime(), area.getEndTime(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
        interactStickerStructLIZ.setAttr(area.getAttr());
        return interactStickerStructLIZ;
    }

    public static final List<TextExtraStruct> LIZ(String text) {
        String strSubstring;
        Intrinsics.checkNotNullParameter(text, "text");
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = 0;
        int length = 0;
        for (Object obj : StringsKt__StringsKt.split$default((CharSequence) text, new String[]{" "}, false, 0, 6, (Object) null)) {
            i++;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            String str = (String) obj;
            if (StringsKt__StringsJVMKt.startsWith$default(str, "#", false, 2, null)) {
                TextExtraStruct textExtraStruct = new TextExtraStruct();
                textExtraStruct.setStart(length);
                textExtraStruct.setEnd(str.length() + length);
                textExtraStruct.setType(1);
                if (str.length() > 1) {
                    strSubstring = str.substring(1, str.length());
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                } else {
                    strSubstring = str;
                }
                textExtraStruct.setHashTagName(strSubstring);
                arrayList.add(textExtraStruct);
            } else if (StringsKt__StringsJVMKt.startsWith$default(str, "@", false, 2, null)) {
                TextExtraStruct textExtraStruct2 = new TextExtraStruct();
                textExtraStruct2.setStart(length);
                textExtraStruct2.setEnd(str.length() + length);
                textExtraStruct2.setType(0);
                arrayList.add(textExtraStruct2);
            }
            length += str.length();
            i2 = i;
        }
        return arrayList;
    }

    public static final InteractStickerStruct LIZJ(com.ss.ugc.aweme.creation.base.Area area) {
        int iIntValue;
        float fFloatValue;
        float fFloatValue2;
        float fFloatValue3;
        float fFloatValue4;
        float fFloatValue5;
        float fFloatValue6;
        float fFloatValue7;
        Intrinsics.checkNotNullParameter(area, "<this>");
        Integer type = area.getType();
        if (type != null) {
            iIntValue = type.intValue();
        } else {
            iIntValue = 0;
        }
        Float rotation = area.getRotation();
        float fFloatValue8 = 0.0f;
        if (rotation != null) {
            fFloatValue = rotation.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        Float scale = area.getScale();
        if (scale != null) {
            fFloatValue2 = scale.floatValue();
        } else {
            fFloatValue2 = 1.0f;
        }
        Float centerX = area.getCenterX();
        if (centerX != null) {
            fFloatValue3 = centerX.floatValue();
        } else {
            fFloatValue3 = 0.0f;
        }
        Float centerY = area.getCenterY();
        if (centerY != null) {
            fFloatValue4 = centerY.floatValue();
        } else {
            fFloatValue4 = 0.0f;
        }
        PointF pointF = new PointF(fFloatValue3, fFloatValue4);
        Float width = area.getWidth();
        if (width != null) {
            fFloatValue5 = width.floatValue();
        } else {
            fFloatValue5 = 0.0f;
        }
        Float height = area.getHeight();
        if (height != null) {
            fFloatValue8 = height.floatValue();
        }
        PointF pointF2 = new PointF(fFloatValue5, fFloatValue8);
        Float startTime = area.getStartTime();
        if (startTime != null) {
            fFloatValue6 = startTime.floatValue();
        } else {
            fFloatValue6 = -1.0f;
        }
        Float endTime = area.getEndTime();
        if (endTime != null) {
            fFloatValue7 = endTime.floatValue();
        } else {
            fFloatValue7 = -1.0f;
        }
        InteractStickerStruct interactStickerStructLIZ = C739590St0.LIZ(iIntValue, fFloatValue, fFloatValue2, pointF, pointF2, fFloatValue6, fFloatValue7, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
        interactStickerStructLIZ.setAttr(area.getAttr());
        return interactStickerStructLIZ;
    }
}
