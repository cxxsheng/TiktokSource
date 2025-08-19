package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.user.engagement.common.exception.DataInvalidException;
import com.bytedance.user.engagement.sys.suggestion.model.DonateType;
import com.google.gson.annotations.SerializedName;
import com.huawei.hms.kit.awareness.donate.message.InsightIntent;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0I0O, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I0O extends C0I0P<InsightIntent> {

    @SerializedName("priority")
    public final int LIZ;

    @SerializedName("donate_type")
    public final String LIZIZ;

    @SerializedName("intent_name")
    public final String LIZJ;

    @SerializedName("intent_version")
    public final String LIZLLL;

    @SerializedName("identifier")
    public final String LJ;

    @SerializedName("action_info")
    public final JSONObject LJFF;

    @SerializedName("entity_info")
    public final JSONObject LJI;

    @SerializedName("custom_form_info")
    public final JSONObject LJII;

    @SerializedName("intent_target_info")
    public final JSONObject LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0I0O)) {
            return false;
        }
        C0I0O c0i0o = (C0I0O) obj;
        return this.LIZ == c0i0o.LIZ && Intrinsics.areEqual(this.LIZIZ, c0i0o.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0i0o.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0i0o.LIZLLL) && Intrinsics.areEqual(this.LJ, c0i0o.LJ) && Intrinsics.areEqual(this.LJFF, c0i0o.LJFF) && Intrinsics.areEqual(this.LJI, c0i0o.LJI) && Intrinsics.areEqual(this.LJII, c0i0o.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c0i0o.LJIIIIZZ);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31;
        JSONObject jSONObject = this.LJII;
        int iHashCode2 = (iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        JSONObject jSONObject2 = this.LJIIIIZZ;
        return iHashCode2 + (jSONObject2 != null ? jSONObject2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XiaoyiInsightIntent(priority=");
        sb.append(this.LIZ);
        sb.append(", donateType=");
        sb.append(this.LIZIZ);
        sb.append(", intentName=");
        sb.append(this.LIZJ);
        sb.append(", intentVersion=");
        sb.append(this.LIZLLL);
        sb.append(", identifier=");
        sb.append(this.LJ);
        sb.append(", actionInfo=");
        sb.append(this.LJFF);
        sb.append(", entityInfo=");
        sb.append(this.LJI);
        sb.append(", customFormInfo=");
        sb.append(this.LJII);
        sb.append(", intentTargetInfo=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZLLL() {
        return this.LJ;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    public final DonateType LIZJ() {
        C0I0N c0i0n = DonateType.Companion;
        String donateType = this.LIZIZ;
        c0i0n.getClass();
        Intrinsics.checkNotNullParameter(donateType, "donateType");
        DonateType[] donateTypeArrValues = DonateType.values();
        int length = donateTypeArrValues.length;
        int i = 0;
        while (i < length) {
            DonateType donateType2 = donateTypeArrValues[i];
            i++;
            if (TextUtils.equals(donateType2.getDonateType(), donateType)) {
                return donateType2;
            }
        }
        return DonateType.UNKNOWN;
    }

    public final void LIZ() throws DataInvalidException {
        C463590Hzu.LIZIZ(Integer.valueOf(this.LIZ), "priority");
        C463590Hzu.LIZIZ(this.LIZIZ, "donate_type");
        C463590Hzu.LIZIZ(this.LIZJ, "intent_name");
        C463590Hzu.LIZIZ(this.LIZLLL, "intent_version");
        if (LIZJ() == DonateType.INSERT) {
            C463590Hzu.LIZIZ(this.LJ, "identifier");
            C463590Hzu.LIZIZ(this.LJFF, "action_info");
            C463590Hzu.LIZIZ(this.LJI, "entity_info");
            if (this.LJII == null && this.LJIIIIZZ == null) {
                C463590Hzu.LIZJ("custom_form_info/intent_target_info", "at least one of custom_form_info and intent_target_info is not null");
                throw null;
            }
        }
    }

    public final InsightIntent LIZIZ() throws JSONException {
        InsightIntent insightIntent = new InsightIntent(this.LIZJ);
        insightIntent.setIntentVersion(this.LIZLLL);
        insightIntent.setIdentifier(this.LJ);
        insightIntent.setIntentActionInfo(this.LJFF);
        insightIntent.setIntentEntityInfo(this.LJI);
        insightIntent.setCustomFormInfo(this.LJII);
        insightIntent.setIntentTargetInfo(this.LJIIIIZZ);
        C463210HzI c463210HzI = C463110Hz8.LIZIZ;
        Intrinsics.checkNotNull(c463210HzI);
        if (c463210HzI.LIZJ) {
            JSONObject jSONObjectPut = new JSONObject().put("intentName", insightIntent.getIntentName()).put("intentVersion", insightIntent.getIntentVersion()).put("identifier", insightIntent.getIdentifier()).put("intentActionInfo", insightIntent.getIntentActionInfo()).put("intentEntityInfo", insightIntent.getIntentEntityInfo()).put("customFormInfo", insightIntent.getCustomFormInfo()).put("intentTargetInfo", insightIntent.getIntentTargetInfo());
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "JSONObject().put(\"intent…tInfo\", intentTargetInfo)");
            C463080Hz5.LIZ("XiaoyiInsightIntent", Intrinsics.stringPlus("insightIntent to hw:", jSONObjectPut));
        }
        return insightIntent;
    }

    public C0I0O(int i, String donateType, String intentName, String intentVersion, String identifier, JSONObject actionInfo, JSONObject entityInfo, JSONObject jSONObject, JSONObject jSONObject2) {
        Intrinsics.checkNotNullParameter(donateType, "donateType");
        Intrinsics.checkNotNullParameter(intentName, "intentName");
        Intrinsics.checkNotNullParameter(intentVersion, "intentVersion");
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(actionInfo, "actionInfo");
        Intrinsics.checkNotNullParameter(entityInfo, "entityInfo");
        this.LIZ = i;
        this.LIZIZ = donateType;
        this.LIZJ = intentName;
        this.LIZLLL = intentVersion;
        this.LJ = identifier;
        this.LJFF = actionInfo;
        this.LJI = entityInfo;
        this.LJII = jSONObject;
        this.LJIIIIZZ = jSONObject2;
    }
}
