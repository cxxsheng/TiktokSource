package X;

import android.content.Context;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.InteractSceneType;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.sticker.InteractStickerParams;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.GrootInfoStruct;
import com.ss.ugc.aweme.GrootInteractionStickerStruct;
import defpackage.v2;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0tLv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1666240tLv extends AbstractC946720adP {
    @Override // X.AbstractC946720adP
    public final boolean LIZLLL() {
        return false;
    }

    @Override // X.AbstractC946720adP
    public final InterfaceC1665500tKj LIZIZ(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AbstractC1666920tN1 abstractC1666920tN1 = new AbstractC1666920tN1(context) { // from class: X.0tMF
            public String n;

            @Override // X.AbstractC1666920tN1
            public String getBubbleTitle() {
                return this.n;
            }

            @Override // X.AbstractC1666920tN1
            public final void LIZIZ() {
                LIZJ();
                TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.0tMG
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        GrootInteractionStickerStruct grootInteractionStickerStruct;
                        String str;
                        String str2;
                        C1665280tKN c1665280tKN;
                        InteractStickerStruct data = getData();
                        if (data != null && (grootInteractionStickerStruct = data.grootInteraction) != null && (str = grootInteractionStickerStruct.grootH5) != null) {
                            C1666440tMF c1666440tMF = this.a;
                            Context context2 = c1666440tMF.getContext();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(str);
                            sb.append("&enter_from=");
                            InteractStickerParams interactStickerParams = c1666440tMF.getInteractStickerParams();
                            if (interactStickerParams != null && (c1665280tKN = interactStickerParams.LJIJI) != null) {
                                str2 = c1665280tKN.LIZ;
                            } else {
                                str2 = null;
                            }
                            sb.append(str2);
                            sb.append("&enter_method=groot_prop_click");
                            SmartRouter.buildRoute(context2, StringBuilderCache.release(sb)).open(0);
                        }
                    }
                }, 300L);
            }

            @Override // X.AbstractC1666920tN1
            public final void LIZJ() {
                String str;
                String str2;
                String str3;
                Long lValueOf;
                GrootInteractionStickerStruct grootInteractionStickerStruct;
                GrootInfoStruct grootInfoStruct;
                GrootInteractionStickerStruct grootInteractionStickerStruct2;
                GrootInfoStruct grootInfoStruct2;
                C1665280tKN c1665280tKN;
                C1665280tKN c1665280tKN2;
                C1665280tKN c1665280tKN3;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                InteractStickerParams interactStickerParams = getInteractStickerParams();
                String str4 = null;
                if (interactStickerParams != null && (c1665280tKN3 = interactStickerParams.LJIJI) != null) {
                    str = c1665280tKN3.LIZ;
                } else {
                    str = null;
                }
                eventMapBuilderNewBuilder.appendParam("enter_from", str);
                InteractStickerParams interactStickerParams2 = getInteractStickerParams();
                if (interactStickerParams2 != null && (c1665280tKN2 = interactStickerParams2.LJIJI) != null) {
                    str2 = c1665280tKN2.LIZJ;
                } else {
                    str2 = null;
                }
                eventMapBuilderNewBuilder.appendParam("group_id", str2);
                InteractStickerParams interactStickerParams3 = getInteractStickerParams();
                if (interactStickerParams3 != null && (c1665280tKN = interactStickerParams3.LJIJI) != null) {
                    str3 = c1665280tKN.LIZIZ;
                } else {
                    str3 = null;
                }
                eventMapBuilderNewBuilder.appendParam("author_id", str3);
                InteractStickerStruct data = getData();
                if (data != null && (grootInteractionStickerStruct2 = data.grootInteraction) != null && (grootInfoStruct2 = grootInteractionStickerStruct2.userGrootInfo) != null) {
                    lValueOf = Long.valueOf(grootInfoStruct2.baikeId);
                } else {
                    lValueOf = null;
                }
                eventMapBuilderNewBuilder.appendParam("baike_id", lValueOf);
                InteractStickerStruct data2 = getData();
                if (data2 != null && (grootInteractionStickerStruct = data2.grootInteraction) != null && (grootInfoStruct = grootInteractionStickerStruct.userGrootInfo) != null) {
                    str4 = grootInfoStruct.speciesName;
                }
                eventMapBuilderNewBuilder.appendParam("species_name", str4);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("groot_prop_detail_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sticker.common.groot.GrootInteractStickerView", "com.ss.android.ugc.aweme.sticker.common.groot.GrootInteractStickerView", "mobBubbleClick", "()V", "0");
            }

            @Override // X.AbstractC1666920tN1
            public final void LJ() {
                String str;
                String str2;
                String str3;
                Long lValueOf;
                GrootInteractionStickerStruct grootInteractionStickerStruct;
                GrootInfoStruct grootInfoStruct;
                GrootInteractionStickerStruct grootInteractionStickerStruct2;
                GrootInfoStruct grootInfoStruct2;
                C1665280tKN c1665280tKN;
                C1665280tKN c1665280tKN2;
                C1665280tKN c1665280tKN3;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                InteractStickerParams interactStickerParams = getInteractStickerParams();
                String str4 = null;
                if (interactStickerParams != null && (c1665280tKN3 = interactStickerParams.LJIJI) != null) {
                    str = c1665280tKN3.LIZ;
                } else {
                    str = null;
                }
                eventMapBuilderNewBuilder.appendParam("enter_from", str);
                InteractStickerParams interactStickerParams2 = getInteractStickerParams();
                if (interactStickerParams2 != null && (c1665280tKN2 = interactStickerParams2.LJIJI) != null) {
                    str2 = c1665280tKN2.LIZJ;
                } else {
                    str2 = null;
                }
                eventMapBuilderNewBuilder.appendParam("group_id", str2);
                InteractStickerParams interactStickerParams3 = getInteractStickerParams();
                if (interactStickerParams3 != null && (c1665280tKN = interactStickerParams3.LJIJI) != null) {
                    str3 = c1665280tKN.LIZIZ;
                } else {
                    str3 = null;
                }
                eventMapBuilderNewBuilder.appendParam("author_id", str3);
                InteractStickerStruct data = getData();
                if (data != null && (grootInteractionStickerStruct2 = data.grootInteraction) != null && (grootInfoStruct2 = grootInteractionStickerStruct2.userGrootInfo) != null) {
                    lValueOf = Long.valueOf(grootInfoStruct2.baikeId);
                } else {
                    lValueOf = null;
                }
                eventMapBuilderNewBuilder.appendParam("baike_id", lValueOf);
                InteractStickerStruct data2 = getData();
                if (data2 != null && (grootInteractionStickerStruct = data2.grootInteraction) != null && (grootInfoStruct = grootInteractionStickerStruct.userGrootInfo) != null) {
                    str4 = grootInfoStruct.speciesName;
                }
                eventMapBuilderNewBuilder.appendParam("species_name", str4);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("groot_prop_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sticker.common.groot.GrootInteractStickerView", "com.ss.android.ugc.aweme.sticker.common.groot.GrootInteractStickerView", "mobClickSticker", "()V", "0");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context);
                Intrinsics.checkNotNullParameter(context, "context");
                this.n = "";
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.com.gro1.GrootInteractStickerView", "com_ss_android_ugc_aweme_sticker_common_groot_GrootInteractStickerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            @Override // X.AbstractC1666920tN1, X.InterfaceC1665500tKj
            public final void W9(InteractStickerStruct data, InteractStickerParams interactStickerParams, InteractSceneType interactSceneType, Aweme aweme, InterfaceC1666970tN6 callback) {
                String str;
                GrootInfoStruct grootInfoStruct;
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(interactSceneType, "interactSceneType");
                Intrinsics.checkNotNullParameter(callback, "callback");
                super.W9(data, interactStickerParams, interactSceneType, aweme, callback);
                String string = getContext().getString(R.string.__res_0x7f11390e);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                Object[] objArr = new Object[1];
                GrootInteractionStickerStruct grootInteractionStickerStruct = data.grootInteraction;
                if (grootInteractionStickerStruct != null && (grootInfoStruct = grootInteractionStickerStruct.userGrootInfo) != null) {
                    str = grootInfoStruct.speciesName;
                } else {
                    str = null;
                }
                objArr[0] = str;
                String str2 = String.format(string, Arrays.copyOf(objArr, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                this.n = str2;
            }
        };
        this.LIZJ = abstractC1666920tN1;
        return abstractC1666920tN1;
    }
}
