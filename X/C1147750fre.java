package X;

import android.net.Uri;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.0fre, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1147750fre {
    public static Uri LIZIZ(Uri uri, List<String> list) {
        if (uri.getQueryParameterNames() == null) {
            return uri;
        }
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        for (String str : queryParameterNames) {
            if (!((ArrayList) list).contains(str)) {
                builderClearQuery.appendQueryParameter(str, uri.getQueryParameter(str));
            }
        }
        return builderClearQuery.build();
    }

    public static String LIZ(String str, Map<String, String> map) {
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        HashMap map2 = new HashMap();
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null) {
            IRoom room = interfaceC1642330sjM.getRoom();
            map2.put("room_id", String.valueOf(room.getId()));
            if (room.getOwner() != null) {
                map2.put("anchor_id", String.valueOf(room.getOwner().getIdString()));
            }
            InterfaceC1486810ogW interfaceC1486810ogW = (InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class);
            if (interfaceC1486810ogW.isLogin()) {
                map2.put("user_id", interfaceC1486810ogW.getCurrentUserId());
            }
        }
        for (Map.Entry entry : map2.entrySet()) {
            builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        for (Map.Entry entry2 : ((HashMap) map).entrySet()) {
            builderBuildUpon.appendQueryParameter((String) entry2.getKey(), (String) entry2.getValue());
        }
        return builderBuildUpon.toString();
    }
}
