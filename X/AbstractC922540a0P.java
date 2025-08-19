package X;

import Y.ACListenerS35S0200000_22;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewExposeData;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewExtendArea;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.util.AwemeUtilsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.live.IAdSupportService;
import com.ss.android.ugc.aweme.live.LiveAdSupportService;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import defpackage.v2;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0a0P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public abstract class AbstractC922540a0P extends AbstractC923030a1C {
    public final VHPreviewContext g;
    public View h;
    public SmartImageView i;

    public final View getMExtendContainer() {
        return this.h;
    }

    public final SmartImageView getMPreIcon() {
        return this.i;
    }

    public final VHPreviewContext getPreviewContext() {
        return this.g;
    }

    @Override // X.AbstractC923030a1C
    public void LJFF() {
        Room room;
        if (this.f) {
            Room mRoom = getMRoom();
            Room room2 = null;
            if (mRoom != null) {
                room = AwemeUtilsKt.toRoom(mRoom);
            } else {
                room = null;
            }
            LJIIJ(room);
            Room mRoom2 = getMRoom();
            if (mRoom2 != null) {
                room2 = AwemeUtilsKt.toRoom(mRoom2);
            }
            LJIIIZ(room2);
            setNotShow(false);
        }
    }

    public final void setMExtendContainer(View view) {
        this.h = view;
    }

    public final void setMPreIcon(SmartImageView smartImageView) {
        this.i = smartImageView;
    }

    @Override // X.AbstractC923030a1C, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.ext8.v.AbsPreviewExtendAreaView", "com_ss_android_ugc_aweme_feed_widget_extendarea_view_AbsPreviewExtendAreaView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void LJIIIZ(Room room) throws JSONException {
        String ownerUserIdString;
        Long lValueOf;
        long j;
        Aweme mAweme = getMAweme();
        if (mAweme != null && mAweme.isAd()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            JSONObject jSONObject = new JSONObject();
            AwemeRawAd awemeRawAdLIZIZ = null;
            if (room != null) {
                ownerUserIdString = room.getOwnerUserIdString();
            } else {
                ownerUserIdString = null;
            }
            jSONObject.put("anchor_id", ownerUserIdString);
            if (room != null) {
                lValueOf = Long.valueOf(room.getId());
            } else {
                lValueOf = null;
            }
            jSONObject.put("room_id", lValueOf);
            jSONObject.put("change_type", 1);
            long jCurrentTimeMillis = System.currentTimeMillis();
            VHPreviewContext vHPreviewContext = this.g;
            if (vHPreviewContext != null) {
                j = vHPreviewContext.T;
            } else {
                j = 0;
            }
            jSONObject.put("card_show_duration", jCurrentTimeMillis - j);
            linkedHashMap.put("ad_extra_data", jSONObject);
            linkedHashMap.put("refer", "card");
            IAdSupportService iAdSupportServiceLJIJ = LiveAdSupportService.LJIJ();
            Aweme mAweme2 = getMAweme();
            if (mAweme2 != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(mAweme2);
            }
            iAdSupportServiceLJIJ.onAdEvent("draw_ad", "othershow", awemeRawAdLIZIZ, linkedHashMap);
        }
    }

    @Override // X.AbstractC923030a1C
    public void setClick(PreviewExtendArea previewExtendArea) {
        Aweme mAweme;
        if (previewExtendArea != null) {
            Integer enableClickableArea = previewExtendArea.getEnableClickableArea();
            if (enableClickableArea == null || enableClickableArea.intValue() != 0 || ((mAweme = getMAweme()) != null && mAweme.isAd())) {
                ACListenerS35S0200000_22 aCListenerS35S0200000_22 = new ACListenerS35S0200000_22(previewExtendArea, this, 32);
                Integer enableClickableArea2 = previewExtendArea.getEnableClickableArea();
                if (enableClickableArea2 != null && enableClickableArea2.intValue() == 2) {
                    SmartImageView smartImageView = this.i;
                    if (smartImageView != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView, aCListenerS35S0200000_22);
                        return;
                    }
                    return;
                }
                View view = this.h;
                if (view != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, aCListenerS35S0200000_22);
                }
                SmartImageView smartImageView2 = this.i;
                if (smartImageView2 == null) {
                    return;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView2, aCListenerS35S0200000_22);
            }
        }
    }

    public void LJIIJ(Room room) {
        Integer numValueOf;
        PreviewExtendArea previewExtend;
        JsonObject asJsonObject;
        Set<Map.Entry<String, JsonElement>> setEntrySet;
        String asString;
        PreviewExtendArea previewExtend2;
        boolean z;
        String extra;
        JsonElement jsonElement;
        String asString2;
        JsonObject jsonObject;
        Set<Map.Entry<String, JsonElement>> setEntrySet2;
        String asString3;
        PreviewExtendArea previewExtend3;
        if (room != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from_merge", getMEnterFromMerge());
            eventMapBuilderNewBuilder.appendParam("enter_method", "live_cell");
            eventMapBuilderNewBuilder.appendParam("action_type", "click");
            eventMapBuilderNewBuilder.appendParam("anchor_id", room.getOwnerUserIdString());
            eventMapBuilderNewBuilder.appendParam("room_id", room.getId());
            PreviewExposeData previewExposeData = room.exposeData;
            if (previewExposeData != null && (previewExtend3 = previewExposeData.getPreviewExtend()) != null) {
                numValueOf = Integer.valueOf(previewExtend3.getExtendType());
            } else {
                numValueOf = null;
            }
            eventMapBuilderNewBuilder.appendParam("expand_type", numValueOf);
            eventMapBuilderNewBuilder.appendParam("is_paidlive", Boolean.valueOf(room.isPaidRoom()));
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            PreviewExposeData previewExposeData2 = room.exposeData;
            if (previewExposeData2 != null) {
                previewExtend = previewExposeData2.getPreviewExtend();
            } else {
                previewExtend = null;
            }
            if (!C604102Hc.LIZ()) {
                C1484260ocP.LIZLLL("ExtendAreaUtils", "LivePreviewShoppingOptSetting disable", false);
            } else if (previewExtend != null) {
                String extraBusiness = previewExtend.getExtraBusiness();
                int extendType = previewExtend.getExtendType();
                if (extraBusiness != null && extraBusiness.length() != 0 && extendType == 1) {
                    try {
                        JsonObject jsonObject2 = (JsonObject) GsonUtil.fromJson(extraBusiness, JsonObject.class);
                        if (jsonObject2 != null && (asJsonObject = jsonObject2.getAsJsonObject("event_param")) != null && (setEntrySet = asJsonObject.entrySet()) != null) {
                            Iterator<T> it = setEntrySet.iterator();
                            while (it.hasNext()) {
                                Map.Entry entry = (Map.Entry) it.next();
                                Intrinsics.checkNotNull(entry);
                                String str = (String) entry.getKey();
                                JsonElement jsonElement2 = (JsonElement) entry.getValue();
                                if (jsonElement2 != null) {
                                    asString = jsonElement2.getAsString();
                                } else {
                                    asString = null;
                                }
                                eventMapBuilderNewBuilder.appendParam(str, asString);
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ext4.ext16", "appro11par", "java/lang/Exception", ProfileManager.VERSION);
                        C1484260ocP.LIZJ("ExtendAreaUtils", e, false);
                    }
                }
            }
            PreviewExposeData previewExposeData3 = room.exposeData;
            if (previewExposeData3 != null) {
                previewExtend2 = previewExposeData3.getPreviewExtend();
            } else {
                previewExtend2 = null;
            }
            try {
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.set1.LivePreviewLocalLifeSetting", "ena", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (ABManager.getInstance().getBooleanValue(true, "live_local_life_expand_tracker", 31744, true)) {
                if (previewExtend2 != null && (previewExtend2.getExtendType() == 5 || previewExtend2.getExtendType() == 6)) {
                    String extra2 = previewExtend2.getExtra();
                    if (extra2 != null && extra2.length() > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z && (extra = previewExtend2.getExtra()) != null && StringsKt__StringsKt.contains$default((CharSequence) extra, (CharSequence) "life_tracker_info", false, 2, (Object) null)) {
                        try {
                            JsonObject jsonObject3 = (JsonObject) GsonUtil.fromJson(previewExtend2.getExtra(), JsonObject.class);
                            if (jsonObject3 != null && (jsonElement = jsonObject3.get("life_tracker_info")) != null && (asString2 = jsonElement.getAsString()) != null && asString2.length() > 0 && (jsonObject = (JsonObject) GsonUtil.fromJson(asString2, JsonObject.class)) != null && (setEntrySet2 = jsonObject.entrySet()) != null) {
                                Iterator<T> it2 = setEntrySet2.iterator();
                                while (it2.hasNext()) {
                                    Map.Entry entry2 = (Map.Entry) it2.next();
                                    Intrinsics.checkNotNull(entry2);
                                    String str2 = (String) entry2.getKey();
                                    JsonElement jsonElement3 = (JsonElement) entry2.getValue();
                                    if (jsonElement3 != null) {
                                        asString3 = jsonElement3.getAsString();
                                    } else {
                                        asString3 = null;
                                    }
                                    eventMapBuilderNewBuilder.appendParam(str2, asString3);
                                }
                            }
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.ext4.ext16", "appendLocalLifeParam", "java/lang/Exception", ProfileManager.VERSION);
                            C1484260ocP.LIZJ("ExtendAreaUtils", e2, false);
                        }
                    }
                }
            } else {
                C1484260ocP.LIZLLL("ExtendAreaUtils", "LivePreviewLocalLifeSetting disable", false);
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_expand_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.widget.extendarea.view.AbsPreviewExtendAreaView", "com.ss.android.ugc.aweme.feed.widget.extendarea.view.AbsPreviewExtendAreaView", "logShow", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;)V", "0");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC922540a0P(int i, Context context, VHPreviewContext vHPreviewContext) {
        super(context, i, 12);
        Intrinsics.checkNotNullParameter(context, "context");
        this.g = vHPreviewContext;
    }
}
