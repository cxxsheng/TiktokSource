package X;

/* renamed from: X.0uIk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1702710uIk {
    public static void LIZ(long j, boolean z, boolean z2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJIJJLI(jCurrentTimeMillis - j, "click_all_cost");
        c1849320y7D.LJIL(z ? 1 : 0, "exist_invite_card_prefetch_data");
        c1849320y7D.LJIL(z2 ? 1 : 0, "card_operation_request_success");
        C1866710yZG.LJFF("pet_elf_accept_button_click_cost", c1849320y7D.builder());
    }
}
