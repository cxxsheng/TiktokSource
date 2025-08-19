package com.bytedance.android.livesdk.feedback.view.preview;

import X.AbstractC915250Zoe;
import X.C0C7G;
import X.C0XNL;
import X.C2359291HGy;
import X.C915170ZoW;
import X.C915240Zod;
import X.InterfaceC915280Zoh;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.feedback.FeedbackCard;
import com.bytedance.android.live.base.model.feedback.RoomCardStruct;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.ALambdaS141S0400000_22;
import kotlin.jvm.internal.ALambdaS547S0200000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LargeCardReplaceViewGroup extends FrameLayout {
    public final FrameLayout a;
    public InterfaceC915280Zoh b;
    public InterfaceC915280Zoh c;
    public InterfaceC915280Zoh d;
    public List<RoomCardStruct> e;
    public C915170ZoW f;
    public boolean g;

    public final RoomCardStruct getCurRoom() {
        List<RoomCardStruct> list = this.e;
        if (list == null || !(!list.isEmpty())) {
            return null;
        }
        return list.get(0);
    }

    public final AbstractC915250Zoe LIZ() {
        if (!this.g) {
            return new AbstractC915250Zoe() { // from class: X.0Zof
            };
        }
        List<RoomCardStruct> list = this.e;
        if (list == null) {
            return C915240Zod.LIZ;
        }
        InterfaceC915280Zoh interfaceC915280Zoh = this.c;
        if (interfaceC915280Zoh == null) {
            return C915240Zod.LIZ;
        }
        InterfaceC915280Zoh interfaceC915280Zoh2 = this.b;
        if (interfaceC915280Zoh2 == null) {
            return C915240Zod.LIZ;
        }
        InterfaceC915280Zoh interfaceC915280Zoh3 = this.d;
        this.g = false;
        if (!list.isEmpty()) {
            list.remove(0);
        }
        interfaceC915280Zoh2.LIZ(new ALambdaS547S0200000_22(this, interfaceC915280Zoh2, 95));
        interfaceC915280Zoh.LIZIZ(new ALambdaS141S0400000_22(this, (LargeCardReplaceViewGroup) interfaceC915280Zoh, (InterfaceC915280Zoh) list, (List<RoomCardStruct>) interfaceC915280Zoh3, (InterfaceC915280Zoh) 28));
        return new AbstractC915250Zoe() { // from class: X.0Zog
        };
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.fee2.v.pre2.LargeCardReplaceViewGroup", "com_bytedance_android_livesdk_feedback_view_preview_LargeCardReplaceViewGroup_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setMFontPreviewView(InterfaceC915280Zoh interfaceC915280Zoh) {
        RoomCardStruct roomInfo;
        Room room;
        String str;
        String str2;
        String idString;
        String str3;
        String string;
        String string2;
        FeedbackCard feedbackCard;
        String logInfo;
        FeedbackCard feedbackCard2;
        Integer index;
        FeedbackCard feedbackCard3;
        Long l;
        this.b = interfaceC915280Zoh;
        if (interfaceC915280Zoh != null && (roomInfo = interfaceC915280Zoh.getRoomInfo()) != null && (room = roomInfo.room) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C915170ZoW c915170ZoW = this.f;
            String str4 = "";
            if (c915170ZoW == null || (str = c915170ZoW.c) == null) {
                str = "";
            }
            linkedHashMap.put("enter_from_merge", str);
            C915170ZoW c915170ZoW2 = this.f;
            if (c915170ZoW2 == null || (str2 = c915170ZoW2.d) == null) {
                str2 = "";
            }
            linkedHashMap.put("enter_method", str2);
            String strValueOf = String.valueOf(room.getId());
            if (strValueOf == null) {
                strValueOf = "";
            }
            linkedHashMap.put("room_id", strValueOf);
            User owner = room.getOwner();
            if (owner == null || (idString = owner.getIdString()) == null) {
                idString = "";
            }
            linkedHashMap.put("anchor_id", idString);
            C915170ZoW c915170ZoW3 = this.f;
            if (c915170ZoW3 == null || (str3 = c915170ZoW3.b) == null) {
                str3 = "";
            }
            linkedHashMap.put("request_id", str3);
            C915170ZoW c915170ZoW4 = this.f;
            if (c915170ZoW4 == null || (feedbackCard3 = c915170ZoW4.e) == null || (l = feedbackCard3.feedbackId) == null || (string = l.toString()) == null) {
                string = "";
            }
            linkedHashMap.put("feedback_id", string);
            C915170ZoW c915170ZoW5 = this.f;
            if (c915170ZoW5 == null || (feedbackCard2 = c915170ZoW5.e) == null || (index = feedbackCard2.getIndex()) == null || (string2 = index.toString()) == null) {
                string2 = "";
            }
            linkedHashMap.put("draw_order", string2);
            linkedHashMap.put("flow_type", "internal_flow");
            C915170ZoW c915170ZoW6 = this.f;
            if (c915170ZoW6 != null && (feedbackCard = c915170ZoW6.e) != null && (logInfo = feedbackCard.getLogInfo()) != null) {
                str4 = logInfo;
            }
            linkedHashMap.put("question_text", str4);
            linkedHashMap.put("card_type", "big_card");
            linkedHashMap.put("question_type", "multiple");
            linkedHashMap.put("live_type", C0C7G.LIZ(room.getStreamType()));
            C2359291HGy.LIZLLL().sendLog("livesdk_live_feedback_card_live_room_show", linkedHashMap, new Object[0]);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LargeCardReplaceViewGroup(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.g = true;
        FrameLayout.inflate(context, R.layout.__res_0x7f0d4233, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vz__res_0x7f0a8fee);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }
}
