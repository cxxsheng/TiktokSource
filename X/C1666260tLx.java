package X;

import android.content.Context;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.sticker.InteractStickerParams;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.MentionStruct;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0tLx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1666260tLx extends AbstractC946720adP {
    @Override // X.AbstractC946720adP
    public final boolean LIZLLL() {
        return false;
    }

    @Override // X.AbstractC946720adP
    public final InterfaceC1665500tKj LIZIZ(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AbstractC1666920tN1 abstractC1666920tN1 = new AbstractC1666920tN1(context) { // from class: X.0tMD
            @Override // X.AbstractC1666920tN1
            public final void LIZIZ() {
                LIZJ();
                TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.0tME
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        MentionStruct mentionInfo;
                        InteractStickerStruct data = getData();
                        if (data != null && (mentionInfo = data.getMentionInfo()) != null) {
                            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(getContext(), "//user/profile");
                            smartRouteBuildRoute.withParam("uid", mentionInfo.getUserId());
                            String secUid = mentionInfo.getSecUid();
                            if (secUid == null) {
                                secUid = "";
                            }
                            smartRouteBuildRoute.withParam("sec_user_id", secUid);
                            smartRouteBuildRoute.open();
                        }
                    }
                }, 300L);
            }

            @Override // X.AbstractC1666920tN1
            public String getBubbleTitle() {
                String string = getContext().getString(R.string.__res_0x7f113917);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }

            @Override // X.AbstractC1666920tN1
            public final void LIZJ() {
                String str;
                String str2;
                String str3;
                String str4;
                MentionStruct mentionInfo;
                C1665280tKN c1665280tKN;
                C1665280tKN c1665280tKN2;
                C1665280tKN c1665280tKN3;
                C1665280tKN c1665280tKN4;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_method", "at_prop");
                InteractStickerParams interactStickerParams = getInteractStickerParams();
                String userId = null;
                if (interactStickerParams != null && (c1665280tKN4 = interactStickerParams.LJIJI) != null) {
                    str = c1665280tKN4.LIZ;
                } else {
                    str = null;
                }
                eventMapBuilderNewBuilder.appendParam("enter_from", str);
                InteractStickerParams interactStickerParams2 = getInteractStickerParams();
                if (interactStickerParams2 != null && (c1665280tKN3 = interactStickerParams2.LJIJI) != null) {
                    str2 = c1665280tKN3.LIZIZ;
                } else {
                    str2 = null;
                }
                eventMapBuilderNewBuilder.appendParam("author_id", str2);
                InteractStickerParams interactStickerParams3 = getInteractStickerParams();
                if (interactStickerParams3 != null && (c1665280tKN2 = interactStickerParams3.LJIJI) != null) {
                    str3 = c1665280tKN2.LIZJ;
                } else {
                    str3 = null;
                }
                eventMapBuilderNewBuilder.appendParam("group_id", str3);
                InteractStickerParams interactStickerParams4 = getInteractStickerParams();
                if (interactStickerParams4 != null && (c1665280tKN = interactStickerParams4.LJIJI) != null) {
                    str4 = c1665280tKN.LIZLLL;
                } else {
                    str4 = null;
                }
                eventMapBuilderNewBuilder.appendParam("log_pb", str4);
                InteractStickerStruct data = getData();
                if (data != null && (mentionInfo = data.getMentionInfo()) != null) {
                    userId = mentionInfo.getUserId();
                }
                eventMapBuilderNewBuilder.appendParam("to_user_id", userId);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_personal_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sticker.common.mention.MentionInteractStickerView", "com.ss.android.ugc.aweme.sticker.common.mention.MentionInteractStickerView", "mobBubbleClick", "()V", "0");
            }

            @Override // X.AbstractC1666920tN1
            public final void LJ() {
                String str;
                String str2;
                String str3;
                String str4;
                String userId;
                String str5;
                String str6;
                String str7;
                C1665280tKN c1665280tKN;
                C1665280tKN c1665280tKN2;
                C1665280tKN c1665280tKN3;
                C1665280tKN c1665280tKN4;
                MentionStruct mentionInfo;
                C1665280tKN c1665280tKN5;
                C1665280tKN c1665280tKN6;
                C1665280tKN c1665280tKN7;
                C1665280tKN c1665280tKN8;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_method", "at_prop");
                InteractStickerParams interactStickerParams = getInteractStickerParams();
                String str8 = null;
                if (interactStickerParams != null && (c1665280tKN8 = interactStickerParams.LJIJI) != null) {
                    str = c1665280tKN8.LIZ;
                } else {
                    str = null;
                }
                eventMapBuilderNewBuilder.appendParam("enter_from", str);
                InteractStickerParams interactStickerParams2 = getInteractStickerParams();
                if (interactStickerParams2 != null && (c1665280tKN7 = interactStickerParams2.LJIJI) != null) {
                    str2 = c1665280tKN7.LIZIZ;
                } else {
                    str2 = null;
                }
                eventMapBuilderNewBuilder.appendParam("author_id", str2);
                InteractStickerParams interactStickerParams3 = getInteractStickerParams();
                if (interactStickerParams3 != null && (c1665280tKN6 = interactStickerParams3.LJIJI) != null) {
                    str3 = c1665280tKN6.LIZJ;
                } else {
                    str3 = null;
                }
                eventMapBuilderNewBuilder.appendParam("group_id", str3);
                InteractStickerParams interactStickerParams4 = getInteractStickerParams();
                if (interactStickerParams4 != null && (c1665280tKN5 = interactStickerParams4.LJIJI) != null) {
                    str4 = c1665280tKN5.LIZLLL;
                } else {
                    str4 = null;
                }
                eventMapBuilderNewBuilder.appendParam("log_pb", str4);
                InteractStickerStruct data = getData();
                if (data != null && (mentionInfo = data.getMentionInfo()) != null) {
                    userId = mentionInfo.getUserId();
                } else {
                    userId = null;
                }
                eventMapBuilderNewBuilder.appendParam("to_user_id", userId);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("at_prop_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sticker.common.mention.MentionInteractStickerView", "com.ss.android.ugc.aweme.sticker.common.mention.MentionInteractStickerView", "mobClickSticker", "()V", "0");
                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder2.appendParam("enter_method", "at_prop");
                InteractStickerParams interactStickerParams5 = getInteractStickerParams();
                if (interactStickerParams5 != null && (c1665280tKN4 = interactStickerParams5.LJIJI) != null) {
                    str5 = c1665280tKN4.LIZ;
                } else {
                    str5 = null;
                }
                eventMapBuilderNewBuilder2.appendParam("enter_from", str5);
                InteractStickerParams interactStickerParams6 = getInteractStickerParams();
                if (interactStickerParams6 != null && (c1665280tKN3 = interactStickerParams6.LJIJI) != null) {
                    str6 = c1665280tKN3.LIZIZ;
                } else {
                    str6 = null;
                }
                eventMapBuilderNewBuilder2.appendParam("author_id", str6);
                InteractStickerParams interactStickerParams7 = getInteractStickerParams();
                if (interactStickerParams7 != null && (c1665280tKN2 = interactStickerParams7.LJIJI) != null) {
                    str7 = c1665280tKN2.LIZJ;
                } else {
                    str7 = null;
                }
                eventMapBuilderNewBuilder2.appendParam("group_id", str7);
                InteractStickerParams interactStickerParams8 = getInteractStickerParams();
                if (interactStickerParams8 != null && (c1665280tKN = interactStickerParams8.LJIJI) != null) {
                    str8 = c1665280tKN.LIZLLL;
                }
                eventMapBuilderNewBuilder2.appendParam("log_pb", str8);
                eventMapBuilderNewBuilder2.appendParam("at_cnt", 1);
                eventMapBuilderNewBuilder2.appendParam("tag_cnt", 0);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("hashtag_at_sticker_click", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.sticker.common.mention.MentionInteractStickerView", "com.ss.android.ugc.aweme.sticker.common.mention.MentionInteractStickerView", "mobClickSticker", "()V", "0");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context);
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // X.AbstractC1666920tN1, android.view.View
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.com.men2.MentionInteractStickerView", "com_ss_android_ugc_aweme_sticker_common_mention_MentionInteractStickerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
        this.LIZJ = abstractC1666920tN1;
        return abstractC1666920tN1;
    }
}
