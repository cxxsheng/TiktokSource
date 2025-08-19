package X;

import com.bytedance.ies.ugc.aweme.classroom.homework.model.HomeworkDraft;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0xet, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1831760xet {
    public static HomeworkDraft LIZ(JSONObject json) {
        ArrayList arrayList;
        ArrayList arrayList2;
        Intrinsics.checkNotNullParameter(json, "json");
        HomeworkDraft homeworkDraft = new HomeworkDraft();
        homeworkDraft.LIZIZ = json.optLong("item_id");
        json.optInt("question_answer_type");
        homeworkDraft.LIZJ = json.optString("text");
        JSONArray jSONArrayOptJSONArray = json.optJSONArray("video_answer_list");
        ArrayList arrayList3 = null;
        if (jSONArrayOptJSONArray != null) {
            arrayList = new ArrayList();
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i);
                Intrinsics.checkNotNullExpressionValue(jSONObject, "this.getJSONObject(i)");
                arrayList.add(C1831670xek.LIZ(jSONObject));
            }
        } else {
            arrayList = null;
        }
        homeworkDraft.LIZLLL = arrayList;
        JSONArray jSONArrayOptJSONArray2 = json.optJSONArray("image_answer_list");
        if (jSONArrayOptJSONArray2 != null) {
            arrayList2 = new ArrayList();
            int length2 = jSONArrayOptJSONArray2.length();
            for (int i2 = 0; i2 < length2; i2++) {
                JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray2, i2);
                Intrinsics.checkNotNullExpressionValue(jSONObject2, "this.getJSONObject(i)");
                arrayList2.add(C1831670xek.LIZ(jSONObject2));
            }
        } else {
            arrayList2 = null;
        }
        homeworkDraft.LJ = arrayList2;
        JSONArray jSONArrayOptJSONArray3 = json.optJSONArray("audio_answer_list");
        if (jSONArrayOptJSONArray3 != null) {
            arrayList3 = new ArrayList();
            int length3 = jSONArrayOptJSONArray3.length();
            for (int i3 = 0; i3 < length3; i3++) {
                JSONObject jSONObject3 = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray3, i3);
                Intrinsics.checkNotNullExpressionValue(jSONObject3, "this.getJSONObject(i)");
                arrayList3.add(C1831670xek.LIZ(jSONObject3));
            }
        }
        homeworkDraft.LJFF = arrayList3;
        return homeworkDraft;
    }
}
