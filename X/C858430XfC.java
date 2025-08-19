package X;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.oscar.module.p015case.ViewInfo;
import com.tt.miniapp.activity.AbsOpenSchemaRelayActivity;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0XfC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C858430XfC implements Parcelable.Creator<ViewInfo> {
    @Override // android.os.Parcelable.Creator
    public final ViewInfo[] newArray(int i) {
        return new ViewInfo[i];
    }

    @Override // android.os.Parcelable.Creator
    public final ViewInfo createFromParcel(Parcel parcel) {
        String string = parcel.readString();
        if (string == null) {
            Intrinsics.throwNpe();
        }
        Intrinsics.checkExpressionValueIsNotNull(string, "parcel.readString()!!");
        String string2 = parcel.readString();
        if (string2 == null) {
            Intrinsics.throwNpe();
        }
        Intrinsics.checkExpressionValueIsNotNull(string2, "parcel.readString()!!");
        ViewInfo viewInfo = (ViewInfo) parcel.readParcelable(ViewInfo.class.getClassLoader());
        ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(ViewInfo.CREATOR);
        if (arrayListCreateTypedArrayList == null) {
            Intrinsics.throwNpe();
        }
        Intrinsics.checkExpressionValueIsNotNull(arrayListCreateTypedArrayList, "parcel.createTypedArrayList(CREATOR)!!");
        return new ViewInfo(string, string2, viewInfo, arrayListCreateTypedArrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.ArrayList] */
    public static ViewInfo LIZ(JSONObject jSONObject) {
        ViewInfo viewInfoLIZ;
        ?? EmptyList;
        String text;
        String className = JSONObjectProtectorUtils.getString(jSONObject, AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME);
        if (jSONObject.has("parent")) {
            JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "parent");
            Intrinsics.checkExpressionValueIsNotNull(jSONObject2, "json.getJSONObject(JSON_PARENT)");
            viewInfoLIZ = LIZ(jSONObject2);
        } else {
            viewInfoLIZ = null;
        }
        if (jSONObject.has("children")) {
            EmptyList = new ArrayList();
            JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, "children");
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject child = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                Intrinsics.checkExpressionValueIsNotNull(child, "child");
                EmptyList.add(LIZ(child));
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (jSONObject.has("text")) {
            text = JSONObjectProtectorUtils.getString(jSONObject, "text");
        } else {
            text = "";
        }
        Intrinsics.checkExpressionValueIsNotNull(className, "className");
        Intrinsics.checkExpressionValueIsNotNull(text, "text");
        return new ViewInfo(className, text, viewInfoLIZ, EmptyList);
    }
}
