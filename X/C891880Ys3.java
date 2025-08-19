package X;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ys3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C891880Ys3 {
    public static final void LIZ(JsonObject jsonObject, DynamicCardData target) {
        String string;
        String asString;
        String asString2;
        String string2;
        Intrinsics.checkNotNullParameter(jsonObject, "<this>");
        Intrinsics.checkNotNullParameter(target, "target");
        Lazy lazy = SearchTools.LIZ;
        JsonElement jsonElement = jsonObject.get("height");
        String str = "";
        if (jsonElement == null || (string = jsonElement.toString()) == null) {
            string = "";
        }
        target.setHeight(SearchTools.LJIJJ(string));
        JsonElement jsonElement2 = jsonObject.get("width");
        if (jsonElement2 != null && (string2 = jsonElement2.toString()) != null) {
            str = string2;
        }
        target.setWidth(SearchTools.LJIJJ(str));
        JsonElement jsonElement3 = jsonObject.get("schema");
        String asString3 = null;
        if ((jsonElement3 instanceof JsonPrimitive) && jsonElement3 != null) {
            asString = jsonElement3.getAsString();
        } else {
            asString = null;
        }
        target.setSchema(asString);
        JsonElement jsonElement4 = jsonObject.get("card_type_name");
        if ((jsonElement4 instanceof JsonPrimitive) && jsonElement4 != null) {
            asString2 = jsonElement4.getAsString();
        } else {
            asString2 = null;
        }
        target.setCardTypeName(asString2);
        JsonElement jsonElement5 = jsonObject.get("template");
        if (jsonElement5 != null) {
            asString3 = jsonElement5.getAsString();
        }
        target.geckoTemplateSource = asString3;
    }
}
