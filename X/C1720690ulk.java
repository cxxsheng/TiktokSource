package X;

/* renamed from: X.0ulk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1720690ulk extends C398670FdO {
    public static final C1720690ulk LIZIZ = new C1720690ulk();

    public final void LIZIZ(String str, String str2, String str3, String str4, String str5, Long l, Integer num, Integer num2) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_from", "");
        c1849320y7D.LJJIFFI("group_create_type", str);
        c1849320y7D.LJJIFFI("group_create_source", str2);
        c1849320y7D.LJJIFFI("conversation_id", str3);
        c1849320y7D.LJJIFFI("owner_id", str4);
        c1849320y7D.LJJIFFI("is_success", str5);
        c1849320y7D.LJI(num, "error_code");
        c1849320y7D.LJI(num2, "status_code");
        c1849320y7D.LJI(l, "duration");
        LIZ("im_group_monitor_dissolve", str3, c1849320y7D.builder());
    }

    public final void LIZJ(Integer num, String str, Long l, Integer num2, String str2, String str3, String str4, String str5, String str6, String str7) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_from", "");
        c1849320y7D.LJJIFFI("group_create_type", str);
        c1849320y7D.LJJIFFI("group_create_source", str2);
        c1849320y7D.LJJIFFI("conversation_id", str3);
        c1849320y7D.LJJIFFI("owner_id", str4);
        c1849320y7D.LJJIFFI("is_success", str5);
        c1849320y7D.LJI(num, "error_code");
        c1849320y7D.LJI(num2, "status_code");
        c1849320y7D.LJI(l, "duration");
        c1849320y7D.LJJIFFI("remove_uids", str6);
        c1849320y7D.LJJIFFI("status_message", str7);
        LIZ("im_group_monitor_remove", str3, c1849320y7D.builder());
    }
}
