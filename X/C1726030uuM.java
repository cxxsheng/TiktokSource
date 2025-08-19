package X;

import com.coremedia.iso.boxes.UserBox;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.Map;

/* renamed from: X.0uuM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1726030uuM extends C398670FdO {
    public static final C1726030uuM LIZIZ = new C1726030uuM();

    public final void LIZIZ(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Long l, Integer num, Integer num2, String str9, String str10, String str11, String str12, Map<String, String> map) {
        String str13 = str10;
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_from", str);
        c1849320y7D.LJJIFFI("enter_method", str2);
        c1849320y7D.LJJIFFI("call_from", str3);
        c1849320y7D.LJJIFFI("group_create_type", str4);
        c1849320y7D.LJJIFFI("group_create_source", str5);
        c1849320y7D.LJJIFFI("conversation_id", str6);
        c1849320y7D.LJJIFFI("owner_id", str7);
        c1849320y7D.LJJIFFI("is_success", str8);
        c1849320y7D.LJI(num, "error_code");
        c1849320y7D.LJJIFFI("status_message", str9);
        c1849320y7D.LJI(num2, "status_code");
        c1849320y7D.LJI(l, "duration");
        if (str13 == null || str13.length() == 0) {
            str13 = LiveAudienceAvatarConfig.DEFAULT;
        }
        c1849320y7D.LJJIFFI("group_type", str13);
        c1849320y7D.LJJIFFI("qos_type", str11);
        c1849320y7D.LJJIFFI(UserBox.TYPE, str12);
        Map<String, String> mapLJIILLIIL = c1849320y7D.LJIILLIIL();
        if (map != null) {
            for (String str14 : map.keySet()) {
                String str15 = map.get(str14);
                if (str15 != null && str15.length() != 0 && !mapLJIILLIIL.containsKey(str14)) {
                    mapLJIILLIIL.put(str14, map.get(str14));
                }
            }
        }
        LIZ("im_group_monitor_create", str6, mapLJIILLIIL);
    }
}
