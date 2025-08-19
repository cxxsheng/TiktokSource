package X;

import android.net.Uri;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.profile.model.CardEntry;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.share.command.Schema;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0cvS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1034790cvS implements InterfaceC1034840cvX {
    public final String LIZ = "personal_detail";

    @Override // X.InterfaceC1034840cvX
    public final Map<String, String> LJ() {
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("share_content", this.LIZ));
    }

    @Override // X.InterfaceC1034840cvX
    public final Map<String, String> LJI() {
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("share_content", this.LIZ));
    }

    @Override // X.InterfaceC1034840cvX
    public final Map<String, String> LJIIIZ(Map<String, String> ecParams) {
        Intrinsics.checkNotNullParameter(ecParams, "ecParams");
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("share_content", this.LIZ));
    }

    @Override // X.InterfaceC1034840cvX
    public final Map<String, String> LIZIZ(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("share_content", this.LIZ));
        String queryParameter = uri.getQueryParameter("object_id");
        if (StringUtilKt.isNotNullOrEmpty(queryParameter) && queryParameter != null) {
            mapMutableMapOf.put("author_id", queryParameter);
        }
        return mapMutableMapOf;
    }

    @Override // X.InterfaceC1034840cvX
    public final JSONObject LIZJ(String str) throws JSONException {
        JSONObject jSONObjectLJ = C1027390cjW.LJ(str);
        if (jSONObjectLJ == null || jSONObjectLJ.length() <= 0 || !Intrinsics.areEqual(jSONObjectLJ.optString("is_ec_shopping"), ProfileManager.VERSION)) {
            return null;
        }
        jSONObjectLJ.put("share_content", this.LIZ);
        return jSONObjectLJ;
    }

    @Override // X.InterfaceC1034840cvX
    public final JSONObject LJFF(Object obj) throws JSONException {
        String strLIZLLL;
        C2329411G0a c2329411G0a;
        if (obj == null || !(obj instanceof User)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        User user = (User) obj;
        List<CardEntry> list = user.cardEntries;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (((CardEntry) obj2).type == 1) {
                    arrayList.add(obj2);
                }
            }
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    String str = ((CardEntry) it.next()).cardData;
                    if (str != null && (c2329411G0a = (C2329411G0a) GsonProtectorUtils.fromJson(new Gson(), str, C2329411G0a.class)) != null) {
                        strLIZLLL = c2329411G0a.LIZLLL();
                    } else {
                        strLIZLLL = null;
                    }
                    if (StringUtilKt.isNotNullOrEmpty(strLIZLLL) && strLIZLLL != null) {
                        jSONObject.put("shop_id", strLIZLLL);
                    }
                    String uid = user.getUid();
                    if (uid != null) {
                        jSONObject.put("author_id", uid);
                    }
                }
            }
        }
        return jSONObject;
    }

    @Override // X.InterfaceC1034840cvX
    public final Map<String, String> LJII(Object data) {
        User user;
        List<CardEntry> list;
        C2329411G0a c2329411G0a;
        Intrinsics.checkNotNullParameter(data, "data");
        String strLIZLLL = null;
        if ((data instanceof User) && (list = (user = (User) data).cardEntries) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((CardEntry) obj).type == 1) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                if (it.hasNext()) {
                    CardEntry cardEntry = (CardEntry) it.next();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    String str = cardEntry.cardData;
                    if (str != null && (c2329411G0a = (C2329411G0a) GsonProtectorUtils.fromJson(new Gson(), str, C2329411G0a.class)) != null) {
                        strLIZLLL = c2329411G0a.LIZLLL();
                    }
                    if (StringUtilKt.isNotNullOrEmpty(strLIZLLL) && strLIZLLL != null) {
                        linkedHashMap.put("shop_id", strLIZLLL);
                    }
                    String uid = user.getUid();
                    if (uid != null) {
                        linkedHashMap.put("author_id", uid);
                    }
                    linkedHashMap.put("share_content", this.LIZ);
                    return linkedHashMap;
                }
            }
        }
        return null;
    }

    @Override // X.InterfaceC1034840cvX
    public final Map<String, String> LIZ(String str, String itemType) {
        Intrinsics.checkNotNullParameter(itemType, "itemType");
        return null;
    }

    @Override // X.InterfaceC1034840cvX
    public final JSONObject LIZLLL(Uri uri, JSONObject ecParams) throws JSONException {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(ecParams, "ecParams");
        ecParams.put("share_content", this.LIZ);
        String queryParameter = uri.getQueryParameter("object_id");
        if (StringUtilKt.isNotNullOrEmpty(queryParameter) && queryParameter != null) {
            ecParams.put("author_id", queryParameter);
        }
        return ecParams;
    }

    @Override // X.InterfaceC1034840cvX
    public final Map<String, String> LJIIIIZZ(Uri uri, Schema schema) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("share_content", this.LIZ));
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment != null) {
            mapMutableMapOf.put("author_id", lastPathSegment);
        }
        return mapMutableMapOf;
    }
}
