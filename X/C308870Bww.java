package X;

import android.os.Bundle;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Bww, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C308870Bww extends AbstractC1816306xC<C308880Bwx> {
    @Override // X.AbstractC1816306xC, com.bytedance.android.livesdk.log.filter.ILiveLogFilter
    public final void filter(Map<String, String> map) {
        if (map == null) {
            return;
        }
        Map<String, String> map2 = this.LIZ;
        Intrinsics.checkNotNull(map2);
        for (Map.Entry<String, String> entry : map2.entrySet()) {
            String value = entry.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
            if (value.length() > 0) {
                map.put(entry.getKey(), entry.getValue());
            }
        }
    }

    public final void LJFF(Bundle bundle) {
        String string;
        JSONObject jSONObjectOptJSONObject;
        try {
            this.LIZ.remove("game_ranklist_id");
            if (bundle == null) {
                string = null;
            } else {
                string = bundle.getString("live.intent.extra.LIVE_JUMP_EXTRA");
            }
            if (IsNotNullOrEmptyKt.isNotNullOrEmpty(string) && (jSONObjectOptJSONObject = new JSONObject(string).optJSONObject("gamecp_context")) != null) {
                Map<String, String> map = this.LIZ;
                Intrinsics.checkNotNullExpressionValue(map, "getMap(...)");
                map.put("game_ranklist_id", JSONObjectProtectorUtils.getString(jSONObjectOptJSONObject, "game_ranklist_id"));
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.log.fi.GamePromoteLogFilter", "updateFragmentArguments", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // X.AbstractC1816306xC, com.bytedance.android.livesdk.log.filter.ILiveLogFilter
    public final void setData(Object obj) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        C308880Bwx c308880Bwx = (C308880Bwx) obj;
        Map<String, String> map = this.LIZ;
        Intrinsics.checkNotNullExpressionValue(map, "getMap(...)");
        String str7 = "";
        if (c308880Bwx == null || (str = c308880Bwx.LIZ) == null) {
            str = "";
        }
        map.put("enter_from", str);
        Map<String, String> map2 = this.LIZ;
        Intrinsics.checkNotNullExpressionValue(map2, "getMap(...)");
        if (c308880Bwx == null || (str2 = c308880Bwx.LIZIZ) == null) {
            str2 = "";
        }
        map2.put("promote_game_id", str2);
        Map<String, String> map3 = this.LIZ;
        Intrinsics.checkNotNullExpressionValue(map3, "getMap(...)");
        if (c308880Bwx == null || (str3 = c308880Bwx.LIZJ) == null) {
            str3 = "";
        }
        map3.put("promote_game_name", str3);
        Map<String, String> map4 = this.LIZ;
        Intrinsics.checkNotNullExpressionValue(map4, "getMap(...)");
        if (c308880Bwx == null || (str4 = c308880Bwx.LIZLLL) == null) {
            str4 = "";
        }
        map4.put("promote_scene", str4);
        Map<String, String> map5 = this.LIZ;
        Intrinsics.checkNotNullExpressionValue(map5, "getMap(...)");
        if (c308880Bwx == null || (str5 = c308880Bwx.LJ) == null) {
            str5 = "";
        }
        map5.put("order", str5);
        Map<String, String> map6 = this.LIZ;
        Intrinsics.checkNotNullExpressionValue(map6, "getMap(...)");
        if (c308880Bwx != null && (str6 = c308880Bwx.LJFF) != null) {
            str7 = str6;
        }
        map6.put("label", str7);
    }

    @Override // X.AbstractC1816306xC, com.bytedance.android.livesdk.log.filter.ILiveLogFilter
    public final void filter(Map map, Object obj) {
        if (map != null) {
            Map<String, String> map2 = this.LIZ;
            Intrinsics.checkNotNull(map2);
            for (Map.Entry<String, String> entry : map2.entrySet()) {
                String value = entry.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                if (value.length() > 0) {
                    map.put(entry.getKey(), entry.getValue());
                }
            }
        }
    }
}
