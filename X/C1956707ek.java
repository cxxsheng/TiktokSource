package X;

import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.07ek, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1956707ek {
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ae A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(java.lang.String r5, java.lang.String r6) {
        /*
            java.lang.String r1 = "guest_link"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r1)
            if (r0 == 0) goto L9
            return r1
        L9:
            java.lang.String r0 = "anchor_profile"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            java.lang.String r4 = "data_card_anchor"
            if (r0 == 0) goto L14
            return r4
        L14:
            java.lang.String r1 = "data_card_pk_anchor"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r1)
            if (r0 == 0) goto L1d
            return r1
        L1d:
            java.lang.String r1 = "data_card_linked_anchor"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r1)
            if (r0 == 0) goto L26
            return r1
        L26:
            java.lang.String r0 = "live_barrage"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 == 0) goto L31
            java.lang.String r0 = "data_card_barrage"
            return r0
        L31:
            java.lang.String r0 = "personal_profile"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 == 0) goto L3c
            java.lang.String r0 = "data_card_audience"
            return r0
        L3c:
            java.lang.String r1 = "data_card_hourly_rank"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r1)
            if (r0 == 0) goto L45
            return r1
        L45:
            java.lang.String r1 = "data_card_linked_audience_mutiaudience"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r1)
            if (r0 == 0) goto L4e
            return r1
        L4e:
            java.lang.String r1 = "data_card_linked_audience"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r1)
            if (r0 == 0) goto L57
            return r1
        L57:
            java.lang.String r0 = "user_gift"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            java.lang.String r3 = "data_card_sendgiftinfo"
            if (r0 == 0) goto L62
            return r3
        L62:
            java.lang.String r0 = "top_single_room_rank"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 == 0) goto L6d
            java.lang.String r0 = "data_card_contribution_list"
            return r0
        L6d:
            java.lang.String r0 = "single_room_rank"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 == 0) goto L78
            java.lang.String r0 = "data_card_audience_list"
            return r0
        L78:
            java.lang.String r1 = "data_card_vip_list"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r1)
            if (r0 == 0) goto L81
            return r1
        L81:
            java.lang.String r2 = "data_card_incomeinfo"
            if (r6 == 0) goto L9e
            int r1 = r6.hashCode()
            r0 = -635311904(0xffffffffda21e8e0, float:-1.139338E16)
            if (r1 == r0) goto La8
            r0 = 3392903(0x33c587, float:4.75447E-39)
            if (r1 == r0) goto L9f
            r0 = 1359940561(0x510f0bd1, float:3.8398661E10)
            if (r1 != r0) goto Lae
            boolean r0 = r6.equals(r2)
            if (r0 == 0) goto Lae
        L9e:
            return r2
        L9f:
            java.lang.String r0 = "null"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto L9e
            return r4
        La8:
            boolean r0 = r6.equals(r3)
            if (r0 != 0) goto L9e
        Lae:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1956707ek.LIZ(java.lang.String, java.lang.String):java.lang.String");
    }

    public static String LIZIZ(String str, String str2, boolean z) {
        if (z) {
            return "report_message";
        }
        if (str != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "anchor", false, 2, (Object) null)) {
            return "report_anchor";
        }
        if (str2 != null && StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) "anchor", false, 2, (Object) null)) {
            return "report_anchor";
        }
        return "report_user";
    }
}
