package X;

/* renamed from: X.0uef, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1716300uef extends C398670FdO {
    public static final C1716300uef LIZIZ = new C1716300uef();

    public static void LIZIZ(String str, String str2, String str3, String str4) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("client_thread_id", str);
        c1849320y7D.LJJIFFI("server_thread_id", str2);
        c1849320y7D.LJJIFFI("parent_conversation_id", str3);
        c1849320y7D.LJJIFFI("to_status", str4);
        C1866710yZG.LJFF("set_group_thread_notification_status", c1849320y7D.builder());
    }
}
