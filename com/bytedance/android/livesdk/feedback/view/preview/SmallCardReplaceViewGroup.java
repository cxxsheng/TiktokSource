package com.bytedance.android.livesdk.feedback.view.preview;

import X.C0B8I;
import X.C0C7G;
import X.C0XNL;
import X.C2359291HGy;
import X.C915170ZoW;
import X.InterfaceC915360Zop;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.feedback.FeedbackCard;
import com.bytedance.android.live.base.model.feedback.RoomCardStruct;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.ALambdaS141S0400000_22;
import kotlin.jvm.internal.ALambdaS547S0200000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class SmallCardReplaceViewGroup extends FrameLayout {
    public final FrameLayout a;
    public InterfaceC915360Zop b;
    public InterfaceC915360Zop c;
    public InterfaceC915360Zop d;
    public List<RoomCardStruct> e;
    public boolean f;
    public List<RoomCardStruct> g;
    public C0B8I h;
    public C915170ZoW i;

    public final void LIZ() {
        List<RoomCardStruct> list;
        InterfaceC915360Zop interfaceC915360Zop;
        InterfaceC915360Zop interfaceC915360Zop2;
        if (!this.f || (list = this.e) == null || (interfaceC915360Zop = this.c) == null || (interfaceC915360Zop2 = this.b) == null) {
            return;
        }
        InterfaceC915360Zop interfaceC915360Zop3 = this.d;
        this.f = false;
        if (!list.isEmpty()) {
            List<RoomCardStruct> list2 = this.g;
            if (list2 != null) {
                list.removeAll(list2);
            }
            this.g = LIZIZ(0, 4, list);
        }
        interfaceC915360Zop2.LIZ(new ALambdaS547S0200000_22(this, interfaceC915360Zop2, 96));
        interfaceC915360Zop.LIZIZ(new ALambdaS141S0400000_22(this, (SmallCardReplaceViewGroup) interfaceC915360Zop, (InterfaceC915360Zop) list, (List<RoomCardStruct>) interfaceC915360Zop3, (InterfaceC915360Zop) 29));
    }

    public final void setLikeClickListener(C0B8I listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.h = listener;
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.fee2.v.pre2.SmallCardReplaceViewGroup", "com_bytedance_android_livesdk_feedback_view_preview_SmallCardReplaceViewGroup_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setMFontSmallCardPreview(InterfaceC915360Zop interfaceC915360Zop) {
        List<RoomCardStruct> roomInfo;
        String str;
        String str2;
        Long lValueOf;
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
        User owner;
        this.b = interfaceC915360Zop;
        if (interfaceC915360Zop != null && (roomInfo = interfaceC915360Zop.getRoomInfo()) != null) {
            for (RoomCardStruct roomCardStruct : roomInfo) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                C915170ZoW c915170ZoW = this.i;
                String str4 = "";
                if (c915170ZoW == null || (str = c915170ZoW.c) == null) {
                    str = "";
                }
                linkedHashMap.put("enter_from_merge", str);
                C915170ZoW c915170ZoW2 = this.i;
                if (c915170ZoW2 == null || (str2 = c915170ZoW2.d) == null) {
                    str2 = "";
                }
                linkedHashMap.put("enter_method", str2);
                Room room = roomCardStruct.room;
                LiveMode streamType = null;
                if (room != null) {
                    lValueOf = Long.valueOf(room.getId());
                } else {
                    lValueOf = null;
                }
                linkedHashMap.put("room_id", String.valueOf(lValueOf));
                Room room2 = roomCardStruct.room;
                if (room2 == null || (owner = room2.getOwner()) == null || (idString = owner.getIdString()) == null) {
                    idString = "";
                }
                linkedHashMap.put("anchor_id", idString);
                C915170ZoW c915170ZoW3 = this.i;
                if (c915170ZoW3 == null || (str3 = c915170ZoW3.b) == null) {
                    str3 = "";
                }
                linkedHashMap.put("request_id", str3);
                C915170ZoW c915170ZoW4 = this.i;
                if (c915170ZoW4 == null || (feedbackCard3 = c915170ZoW4.e) == null || (l = feedbackCard3.feedbackId) == null || (string = l.toString()) == null) {
                    string = "";
                }
                linkedHashMap.put("feedback_id", string);
                C915170ZoW c915170ZoW5 = this.i;
                if (c915170ZoW5 == null || (feedbackCard2 = c915170ZoW5.e) == null || (index = feedbackCard2.getIndex()) == null || (string2 = index.toString()) == null) {
                    string2 = "";
                }
                linkedHashMap.put("draw_order", string2);
                linkedHashMap.put("flow_type", "internal_flow");
                C915170ZoW c915170ZoW6 = this.i;
                if (c915170ZoW6 != null && (feedbackCard = c915170ZoW6.e) != null && (logInfo = feedbackCard.getLogInfo()) != null) {
                    str4 = logInfo;
                }
                linkedHashMap.put("question_text", str4);
                linkedHashMap.put("card_type", "small_card");
                linkedHashMap.put("question_type", "multiple");
                Room room3 = roomCardStruct.room;
                if (room3 != null) {
                    streamType = room3.getStreamType();
                }
                linkedHashMap.put("live_type", C0C7G.LIZ(streamType));
                C2359291HGy.LIZLLL().sendLog("livesdk_live_feedback_card_live_room_show", linkedHashMap, new Object[0]);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmallCardReplaceViewGroup(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = true;
        FrameLayout.inflate(context, R.layout.__res_0x7f0d4235, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vz__res_0x7f0a8fee);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public static List LIZIZ(int i, int i2, List list) {
        List listSubList;
        int size = list.size();
        if (i >= size) {
            return new ArrayList();
        }
        if (i2 >= size) {
            listSubList = list.subList(i, size);
        } else {
            listSubList = list.subList(i, i2);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(listSubList);
        return arrayList;
    }
}
