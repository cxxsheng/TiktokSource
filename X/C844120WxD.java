package X;

import com.bytedance.ies.ugc.aweme.classroom.course.video.note.NotePageType;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0WxD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C844120WxD {
    public static final /* synthetic */ int LIZ = 0;

    public static void LJIIZILJ(HashMap params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C843850Wwm.LIZIZ("classroom_page_monitor", new JSONObject(params));
    }

    public static void LJIILIIL(Map commonParams) {
        Intrinsics.checkNotNullParameter(commonParams, "commonParams");
        C842870WvC c842870WvC = new C842870WvC();
        c842870WvC.LJ(commonParams);
        InterfaceC842860WvB.LIZ.getClass();
        c842870WvC.LIZLLL("event_type", "click", C842850WvA.LIZIZ);
        C843850Wwm.LIZ("ep_teacher_profile", c842870WvC.LIZ);
    }

    public static void LIZ(Map commonParams, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(commonParams, "commonParams");
        C842870WvC c842870WvC = new C842870WvC();
        c842870WvC.LJ(commonParams);
        if (z) {
            str = "next_lesson";
        } else {
            str = "last_lesson";
        }
        InterfaceC842860WvB.LIZ.getClass();
        c842870WvC.LIZLLL("event_type", str, C842850WvA.LIZIZ);
        C843850Wwm.LIZ("ep_backstage_lesson_switch", c842870WvC.LIZ);
    }

    public static void LIZIZ(Map commonParams, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(commonParams, "commonParams");
        C842870WvC c842870WvC = new C842870WvC();
        c842870WvC.LJ(commonParams);
        if (z) {
            str = "click";
        } else {
            str = "show";
        }
        InterfaceC842860WvB.LIZ.getClass();
        c842870WvC.LIZLLL("event_type", str, C842850WvA.LIZIZ);
        C843850Wwm.LIZ("ep_video_from_beginning", c842870WvC.LIZ);
    }

    public static void LJ(String type, Map commonParams) {
        Intrinsics.checkNotNullParameter(commonParams, "commonParams");
        Intrinsics.checkNotNullParameter(type, "type");
        C842870WvC c842870WvC = new C842870WvC();
        c842870WvC.LJ(commonParams);
        InterfaceC842860WvB.LIZ.getClass();
        c842870WvC.LIZLLL("event_type", type, C842850WvA.LIZIZ);
        C843850Wwm.LIZ("ep_enter_aweme_class", c842870WvC.LIZ);
    }

    public static void LJFF(NotePageType notePageType, Map commonParams) {
        Intrinsics.checkNotNullParameter(notePageType, "notePageType");
        Intrinsics.checkNotNullParameter(commonParams, "commonParams");
        C842870WvC c842870WvC = new C842870WvC();
        c842870WvC.LJ(commonParams);
        String strLIZJ = C843850Wwm.LIZJ(notePageType);
        InterfaceC842860WvB.LIZ.getClass();
        c842870WvC.LIZLLL("note_page", strLIZJ, C842850WvA.LIZIZ);
        C843850Wwm.LIZ("ep_enter_note_page", c842870WvC.LIZ);
    }

    public static void LJI(String eventType, Map commonParams) {
        Intrinsics.checkNotNullParameter(commonParams, "commonParams");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        C842870WvC c842870WvC = new C842870WvC();
        c842870WvC.LJ(commonParams);
        InterfaceC842860WvB.LIZ.getClass();
        c842870WvC.LIZLLL("event_type", eventType, C842850WvA.LIZIZ);
        C843850Wwm.LIZ("ep_entrance_pop_half", c842870WvC.LIZ);
    }

    public static void LJIIJJI(String type, Map commonParams) {
        Intrinsics.checkNotNullParameter(commonParams, "commonParams");
        Intrinsics.checkNotNullParameter(type, "type");
        C842870WvC c842870WvC = new C842870WvC();
        c842870WvC.LJ(commonParams);
        InterfaceC842860WvB.LIZ.getClass();
        c842870WvC.LIZLLL("action_type", type, C842850WvA.LIZIZ);
        C843850Wwm.LIZ("ep_note_picture_zoom_in_draw", c842870WvC.LIZ);
    }

    public static void LJIIL(String type, Map commonParams) {
        Intrinsics.checkNotNullParameter(commonParams, "commonParams");
        Intrinsics.checkNotNullParameter(type, "type");
        C842870WvC c842870WvC = new C842870WvC();
        c842870WvC.LJ(commonParams);
        InterfaceC842860WvB.LIZ.getClass();
        c842870WvC.LIZLLL("event_type", type, C842850WvA.LIZIZ);
        C843850Wwm.LIZ("ep_add_note", c842870WvC.LIZ);
    }

    public static void LIZLLL(String type, Map commonParams, boolean z) {
        Intrinsics.checkNotNullParameter(commonParams, "commonParams");
        Intrinsics.checkNotNullParameter(type, "type");
        C842870WvC c842870WvC = new C842870WvC();
        c842870WvC.LJ(commonParams);
        c842870WvC.LIZ(z ? 1 : 0, "red_status");
        InterfaceC842860WvB.LIZ.getClass();
        c842870WvC.LIZLLL("event_type", type, C842850WvA.LIZIZ);
        C843850Wwm.LIZ("ep_customer_service", c842870WvC.LIZ);
    }

    public static void LJII(String eventType, String str, Map commonParams) {
        Intrinsics.checkNotNullParameter(commonParams, "commonParams");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        C842870WvC c842870WvC = new C842870WvC();
        c842870WvC.LJ(commonParams);
        InterfaceC842860WvB.LIZ.getClass();
        c842870WvC.LIZLLL("event_type", eventType, C842850WvA.LIZIZ);
        InterfaceC842860WvB.LIZ.getClass();
        c842870WvC.LIZLLL("button_type", str, C842850WvA.LIZIZ);
        C843850Wwm.LIZ("ep_account_abnormal_popup", c842870WvC.LIZ);
    }

    public static void LJIIIZ(Map commonParams, boolean z, boolean z2) {
        String str;
        Intrinsics.checkNotNullParameter(commonParams, "commonParams");
        C842870WvC c842870WvC = new C842870WvC();
        c842870WvC.LJ(commonParams);
        if (z) {
            str = "click_go";
        } else if (z2) {
            str = "cancel";
        } else {
            str = "show";
        }
        InterfaceC842860WvB.LIZ.getClass();
        c842870WvC.LIZLLL("event_type", str, C842850WvA.LIZIZ);
        C843850Wwm.LIZ("ep_guide_ep_popup", c842870WvC.LIZ);
    }

    public static void LJIIJ(Long l, Map commonParams, String finishType) {
        Intrinsics.checkNotNullParameter(finishType, "finishType");
        Intrinsics.checkNotNullParameter(commonParams, "commonParams");
        C842870WvC c842870WvC = new C842870WvC();
        c842870WvC.LJ(commonParams);
        c842870WvC.LIZJ(l, "video_timestamp");
        InterfaceC842860WvB.LIZ.getClass();
        c842870WvC.LIZLLL("finish_type", finishType, C842850WvA.LIZIZ);
        C843850Wwm.LIZ("ep_video_finish_lesson", c842870WvC.LIZ);
    }

    public static void LJIILL(Long l, Map map, String str) {
        C842870WvC c842870WvC = new C842870WvC();
        c842870WvC.LJ(map);
        c842870WvC.LIZJ(l, "video_timestamp");
        InterfaceC842860WvB.LIZ.getClass();
        c842870WvC.LIZLLL("click_type", str, C842850WvA.LIZIZ);
        C843850Wwm.LIZ("ep_video_pause", c842870WvC.LIZ);
    }

    public static void LJIILLIIL(Long l, Map map, String str) {
        C842870WvC c842870WvC = new C842870WvC();
        c842870WvC.LJ(map);
        c842870WvC.LIZJ(l, "video_timestamp");
        InterfaceC842860WvB.LIZ.getClass();
        c842870WvC.LIZLLL("click_type", str, C842850WvA.LIZIZ);
        C843850Wwm.LIZ("ep_video_play", c842870WvC.LIZ);
    }

    public static void LJIIIIZZ(String cardType, String eventType, Map commonParams) {
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(commonParams, "commonParams");
        C842870WvC c842870WvC = new C842870WvC();
        InterfaceC842860WvB.LIZ.getClass();
        c842870WvC.LIZLLL("page_name", "course_play_detail_page", C842850WvA.LIZIZ);
        InterfaceC842860WvB.LIZ.getClass();
        c842870WvC.LIZLLL("type", cardType, C842850WvA.LIZIZ);
        InterfaceC842860WvB.LIZ.getClass();
        c842870WvC.LIZLLL("event_type", eventType, C842850WvA.LIZIZ);
        c842870WvC.LJ(commonParams);
        C843850Wwm.LIZ("ep_play_page_guide_card", c842870WvC.LIZ);
    }

    public static void LJIILJJIL(Map commonParams, Long l, Long l2) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(commonParams, "commonParams");
        C842870WvC c842870WvC = new C842870WvC();
        c842870WvC.LJ(commonParams);
        c842870WvC.LIZJ(l, "video_timestamp_begin");
        c842870WvC.LIZJ(l2, "video_timestamp_end");
        long jLongValue2 = 0;
        if (l2 != null) {
            jLongValue = l2.longValue();
        } else {
            jLongValue = 0;
        }
        if (l != null) {
            jLongValue2 = l.longValue();
        }
        if (jLongValue > jLongValue2) {
            InterfaceC842860WvB.LIZ.getClass();
            c842870WvC.LIZLLL("action_direction", "right", C842850WvA.LIZIZ);
        } else {
            InterfaceC842860WvB.LIZ.getClass();
            c842870WvC.LIZLLL("action_direction", "left", C842850WvA.LIZIZ);
        }
        C843850Wwm.LIZ("ep_video_drag_progress", c842870WvC.LIZ);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(java.lang.String r6, com.bytedance.ies.ugc.aweme.classroom.bean.ServiceEntrance r7, java.util.Map r8) {
        /*
            java.lang.String r0 = "eventType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "serviceEntrance"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "commonParams"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            X.0WvC r2 = new X.0WvC
            r2.<init>()
            r2.LJ(r8)
            java.lang.String r5 = r7.getServiceType()
            java.lang.String r3 = "im"
            if (r5 == 0) goto L3e
            int r1 = r5.hashCode()
            r0 = 3364(0xd24, float:4.714E-42)
            if (r1 == r0) goto Lc9
            r0 = 3387378(0x33aff2, float:4.746728E-39)
            if (r1 == r0) goto Lbf
            r0 = 106434956(0x658118c, float:4.0637976E-35)
            if (r1 == r0) goto Lb4
            r0 = 299066663(0x11d36527, float:3.335227E-28)
            if (r1 != r0) goto L3e
            java.lang.String r4 = "material"
            boolean r0 = r5.equals(r4)
            if (r0 != 0) goto L40
        L3e:
            java.lang.String r4 = ""
        L40:
            java.lang.String r1 = "service_type"
            X.0WvA r0 = X.InterfaceC842860WvB.LIZ
            r0.getClass()
            X.0Wv9 r0 = X.C842850WvA.LIZIZ
            r2.LIZLLL(r1, r4, r0)
            java.lang.String r1 = "click"
            java.lang.String r4 = "event_type"
            X.0WvA r0 = X.InterfaceC842860WvB.LIZ
            r0.getClass()
            X.0Wv9 r0 = X.C842850WvA.LIZIZ
            r2.LIZLLL(r4, r1, r0)
            java.lang.String r0 = r7.getServiceType()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 == 0) goto L7e
            int r1 = r7.getSchemaType()
            com.bytedance.ies.ugc.aweme.classroom.bean.SchemaType r0 = com.bytedance.ies.ugc.aweme.classroom.bean.SchemaType.AWEME
            int r0 = r0.getType()
            if (r1 == r0) goto La1
            java.lang.String r3 = "enter_ep_group_chat"
        L72:
            java.lang.String r1 = "group_chat_status"
            X.0WvA r0 = X.InterfaceC842860WvB.LIZ
            r0.getClass()
            X.0Wv9 r0 = X.C842850WvA.LIZIZ
            r2.LIZLLL(r1, r3, r0)
        L7e:
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            java.util.Map r0 = r7.getLogExtra()
            if (r0 == 0) goto L8c
            r1.putAll(r0)
        L8c:
            r2.LJ(r1)
            X.0WvA r0 = X.InterfaceC842860WvB.LIZ
            r0.getClass()
            X.0Wv9 r0 = X.C842850WvA.LIZIZ
            r2.LIZLLL(r4, r6, r0)
            java.util.HashMap<java.lang.String, java.lang.String> r1 = r2.LIZ
            java.lang.String r0 = "ep_course_service"
            X.C843850Wwm.LIZ(r0, r1)
            return
        La1:
            com.bytedance.ies.ugc.aweme.classroom.bean.ServiceEntranceExtra r0 = r7.getExtra()
            if (r0 == 0) goto Lb1
            boolean r1 = r0.getHasJoinedGroup()
            r0 = 1
            if (r1 != r0) goto Lb1
            java.lang.String r3 = "enter_aweme_group_chat"
            goto L72
        Lb1:
            java.lang.String r3 = "add_aweme_group_chat"
            goto L72
        Lb4:
            java.lang.String r0 = "paper"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L3e
            java.lang.String r4 = "homework"
            goto L40
        Lbf:
            java.lang.String r4 = "note"
            boolean r0 = r5.equals(r4)
            if (r0 != 0) goto L40
            goto L3e
        Lc9:
            boolean r0 = r5.equals(r3)
            if (r0 == 0) goto L3e
            java.lang.String r4 = "group_chat"
            goto L40
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C844120WxD.LIZJ(java.lang.String, com.bytedance.ies.ugc.aweme.classroom.bean.ServiceEntrance, java.util.Map):void");
    }
}
