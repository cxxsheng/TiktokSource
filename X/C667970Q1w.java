package X;

import X.C668790Q5a;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.effect.api.IMiddlewareLiveComposerManager;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.interactivesong.impl.InteractiveSongContext;
import com.bytedance.android.live.liveinteract.plantform.dynamicframe.model.AnimUpdateType;
import com.bytedance.android.live.liveinteract.plantform.dynamicframe.model.AudioChatStageUpdateType;
import com.bytedance.android.live.liveinteract.plantform.dynamicframe.model.DynamicEffectType;
import com.bytedance.android.live.liveinteract.plantform.dynamicframe.model.PlayModeUpdateType;
import com.bytedance.android.live.liveinteract.plantform.dynamicframe.model.StageItemId;
import com.bytedance.android.live.liveinteract.plantform.dynamicframe.model.SubtitleUpdateType;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.utils.MultiSceneEnterRoomStatisticsUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.model.interact.IAudioSubtitleContent;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Q1w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C667970Q1w implements C0Q1M {
    public final Context LIZ;
    public final ViewGroup LIZIZ;
    public final String LIZJ;
    public final IRoom LIZLLL;
    public final boolean LJ;
    public final String LJFF;
    public final DataCenter LJI;
    public final JsonObject LJII;
    public final Map<String, C0Q3E> LJIIIIZZ;
    public C0Q1I LJIIIZ;

    @Override // X.C0Q1M
    public final boolean LIZ() {
        JsonElement jsonElement = this.LJII.get("is_biz_showing");
        if (jsonElement == null || !jsonElement.getAsBoolean()) {
            return false;
        }
        return true;
    }

    public final JsonObject LIZLLL() {
        JsonObject asJsonObject;
        JsonElement jsonElement = this.LJII.get("state");
        if (jsonElement != null) {
            asJsonObject = jsonElement.getAsJsonObject();
        } else {
            asJsonObject = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getBizState key: ");
        sb.append("state");
        sb.append(", result=");
        sb.append(asJsonObject);
        ALogger.i("MultiLinkDynamicWidget", StringBuilderCache.release(sb));
        return asJsonObject;
    }

    public final void LJIIIIZZ() {
        Integer num;
        Object value;
        MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtils;
        InterfaceC1162704Zy<Object> interfaceC1162704ZyLJIIJ;
        MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtils2;
        InterfaceC1162704Zy<Object> interfaceC1162704ZyLJIIJ2;
        C0Q37.LIZIZ(this.LIZJ);
        if (!this.LJ) {
            if (Intrinsics.areEqual(this.LJFF, "fetch") || Intrinsics.areEqual(this.LJFF, "enter_room")) {
                String str = this.LIZJ;
                Object value2 = null;
                if (Intrinsics.areEqual(str, "team_fight")) {
                    num = 7;
                } else if (Intrinsics.areEqual(str, "room_battle")) {
                    num = 16;
                } else {
                    num = null;
                }
                boolean zAreEqual = Intrinsics.areEqual(this.LJFF, "enter_room");
                if (num != null) {
                    int iIntValue = num.intValue();
                    C0C62 c0c62LJFF = C309360Bxj.LJFF();
                    if (c0c62LJFF != null && (interfaceC1162704ZyLJIIJ2 = c0c62LJFF.LJIIJ()) != null) {
                        value = interfaceC1162704ZyLJIIJ2.getValue();
                    } else {
                        value = null;
                    }
                    if ((value instanceof MultiSceneEnterRoomStatisticsUtils) && (multiSceneEnterRoomStatisticsUtils2 = (MultiSceneEnterRoomStatisticsUtils) value) != null) {
                        multiSceneEnterRoomStatisticsUtils2.LJIILIIL(iIntValue, zAreEqual);
                    }
                    C0C62 c0c62LJFF2 = C309360Bxj.LJFF();
                    if (c0c62LJFF2 != null && (interfaceC1162704ZyLJIIJ = c0c62LJFF2.LJIIJ()) != null) {
                        value2 = interfaceC1162704ZyLJIIJ.getValue();
                    }
                    if ((value2 instanceof MultiSceneEnterRoomStatisticsUtils) && (multiSceneEnterRoomStatisticsUtils = (MultiSceneEnterRoomStatisticsUtils) value2) != null) {
                        multiSceneEnterRoomStatisticsUtils.LJIILJJIL(iIntValue, zAreEqual);
                    }
                }
            }
        }
    }

    public final void LIZJ(C668030Q2c updateStatus) {
        Intrinsics.checkNotNullParameter(updateStatus, "updateStatus");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bizid: ");
        sb.append(this.LIZJ);
        sb.append(", cacheBizData=");
        sb.append(updateStatus.LIZLLL);
        ALogger.i("MultiLinkDynamicWidget", StringBuilderCache.release(sb));
        JsonObject jsonObject = updateStatus.LIZLLL;
        if (jsonObject != null) {
            this.LJII.add(jsonObject.get("key").getAsString(), jsonObject.get("data"));
        }
    }

    public final JsonObject LJ(C668090Q2i getStatusData) {
        Intrinsics.checkNotNullParameter(getStatusData, "getStatusData");
        if (C0Q25.LIZIZ[getStatusData.LIZ.ordinal()] == 1) {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("isShowing", Boolean.valueOf(LIZ()));
            return jsonObject;
        }
        return null;
    }

    public final void LJIIJ(String str) {
        View viewGQ;
        ViewGroup viewGroupLJIILLIIL;
        View viewGQ2;
        InterfaceC314510CEk interfaceC314510CEkDynamicService;
        C0Q3E c0q3eRemove = this.LJIIIIZZ.remove(str);
        if (c0q3eRemove != null) {
            IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService != null && (interfaceC314510CEkDynamicService = iInteractService.dynamicService()) != null) {
                interfaceC314510CEkDynamicService.Na(c0q3eRemove.LJII);
            }
            c0q3eRemove.LIZIZ();
            InterfaceC668390Q3m interfaceC668390Q3m = c0q3eRemove.LJII;
            if (interfaceC668390Q3m != null && (viewGQ = interfaceC668390Q3m.GQ()) != null && (viewGroupLJIILLIIL = UtilityKotlinExtentionsKt.LJIILLIIL(viewGQ)) != null) {
                InterfaceC668390Q3m interfaceC668390Q3m2 = c0q3eRemove.LJII;
                if (interfaceC668390Q3m2 != null) {
                    viewGQ2 = interfaceC668390Q3m2.GQ();
                } else {
                    viewGQ2 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroupLJIILLIIL, viewGQ2);
            }
        }
    }

    public final void LJII(C668030Q2c updateStatus) {
        int iOrdinal;
        String asString;
        JsonElement jsonElement;
        JsonElement jsonElement2;
        Intrinsics.checkNotNullParameter(updateStatus, "updateStatus");
        JsonObject jsonObject = updateStatus.LIZLLL;
        if (jsonObject != null && (jsonElement2 = jsonObject.get("type")) != null) {
            iOrdinal = jsonElement2.getAsInt();
        } else {
            iOrdinal = SubtitleUpdateType.UNKNOWN.ordinal();
        }
        if (iOrdinal != SubtitleUpdateType.OPEN_SUBTITLE_SETTING_PANEL.ordinal() || !C309430Bxq.LJIIL()) {
            return;
        }
        JsonObject jsonObject2 = updateStatus.LIZLLL;
        if (jsonObject2 == null || (jsonElement = jsonObject2.get("request_page")) == null || (asString = jsonElement.getAsString()) == null) {
            asString = "";
        }
        IAudioSubtitleContent iAudioSubtitleContentLIZ = LiveInfraPluginProperties.LINKMIC_SUBTITLE_ANCHOR_SETTING_NEW.LIZ();
        if (iAudioSubtitleContentLIZ != null) {
            ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).openLinkmicSubtitleSettingDialog(this.LIZ, asString, iAudioSubtitleContentLIZ);
        }
    }

    public final void LJIIIZ(String source) {
        View viewGQ;
        ViewGroup viewGroupLJIILLIIL;
        View viewGQ2;
        Intrinsics.checkNotNullParameter(source, "source");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDestroy, mBizId: ");
        sb.append(this.LIZJ);
        ALogger.i("MultiLinkDynamicWidget", StringBuilderCache.release(sb));
        C0Q1I c0q1i = this.LJIIIZ;
        if (c0q1i != null) {
            for (Map.Entry entry : ((LinkedHashMap) c0q1i.LIZIZ).entrySet()) {
                entry.getKey();
                C0Q1G c0q1g = (C0Q1G) entry.getValue();
                c0q1g.LJ = "";
                c0q1g.LIZLLL("");
                ((LinkedHashMap) c0q1g.LIZLLL).clear();
                IMiddlewareLiveComposerManager iMiddlewareLiveComposerManagerLIZ = C314870CFu.LIZ(c0q1g.LIZ);
                if (iMiddlewareLiveComposerManagerLIZ != null) {
                    iMiddlewareLiveComposerManagerLIZ.removeCurrentStickerChangeListener(c0q1g.LJFF);
                }
                ALogger.i("CommonLokiEffectManager", "[unregistEffectListener]");
            }
        }
        for (Map.Entry entry2 : ((LinkedHashMap) this.LJIIIIZZ).entrySet()) {
            InterfaceC668390Q3m interfaceC668390Q3m = ((C0Q3E) entry2.getValue()).LJII;
            if (interfaceC668390Q3m != null && (viewGQ = interfaceC668390Q3m.GQ()) != null && (viewGroupLJIILLIIL = UtilityKotlinExtentionsKt.LJIILLIIL(viewGQ)) != null) {
                InterfaceC668390Q3m interfaceC668390Q3m2 = ((C0Q3E) entry2.getValue()).LJII;
                if (interfaceC668390Q3m2 != null) {
                    viewGQ2 = interfaceC668390Q3m2.GQ();
                } else {
                    viewGQ2 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroupLJIILLIIL, viewGQ2);
            }
            ((C0Q3E) entry2.getValue()).LIZIZ();
        }
        ((LinkedHashMap) this.LJIIIIZZ).clear();
        String bizId = this.LIZJ;
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        if (Intrinsics.areEqual(bizId, "adventure")) {
            ALogger.i("DynamicBizExtController", "adventure unload");
            C644470P9m c644470P9m = C644470P9m.LIZ;
            C644470P9m.LIZLLL("adventure unload");
        }
        C0Q37.LIZJ(this.LIZJ, source);
    }

    public final void LJIIL(JsonObject updateExtraInfo) {
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(updateExtraInfo, "updateExtraInfo");
        if (this.LJIIIZ == null) {
            this.LJIIIZ = new C0Q1I(this.LJ, this);
        }
        C0Q1I c0q1i = this.LJIIIZ;
        if (c0q1i != null) {
            DynamicEffectType dynamicEffectType = DynamicEffectType.values()[updateExtraInfo.get("type").getAsInt()];
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateEffect effectType: ");
            sb.append(dynamicEffectType);
            ALogger.i("MultiLinkDynamicWidget", StringBuilderCache.release(sb));
            JsonElement jsonElement = updateExtraInfo.get("panel_id");
            String str = "";
            if (jsonElement == null || (string = jsonElement.toString()) == null) {
                string = "";
            }
            if (string.length() == 0) {
                ALogger.e("MultiLinkDynamicWidget", "updateEffect but panelId is empty");
            }
            int i = C0Q2R.LIZ[dynamicEffectType.ordinal()];
            if (i != 2) {
                if (i == 3) {
                    C0Q1G c0q1gLIZ = c0q1i.LIZ(string);
                    c0q1gLIZ.LJ = "";
                    c0q1gLIZ.LIZLLL("");
                    ((LinkedHashMap) c0q1gLIZ.LIZLLL).clear();
                    IMiddlewareLiveComposerManager iMiddlewareLiveComposerManagerLIZ = C314870CFu.LIZ(c0q1gLIZ.LIZ);
                    if (iMiddlewareLiveComposerManagerLIZ != null) {
                        iMiddlewareLiveComposerManagerLIZ.removeCurrentStickerChangeListener(c0q1gLIZ.LJFF);
                    }
                    ALogger.i("CommonLokiEffectManager", "[unregistEffectListener]");
                    return;
                }
                return;
            }
            C0Q1G c0q1gLIZ2 = c0q1i.LIZ(string);
            JsonElement jsonElement2 = updateExtraInfo.get("effect_name");
            if (jsonElement2 != null && (string2 = jsonElement2.toString()) != null) {
                str = string2;
            }
            c0q1gLIZ2.LIZIZ(str);
        }
    }

    public final void LJFF(C668030Q2c updateStatus) {
        IRoom iRoomMiddlewareRoom;
        int iOrdinal;
        boolean asBoolean;
        Integer numLJI;
        JsonElement jsonElement;
        JsonElement jsonElement2;
        JsonObject asJsonObject;
        JsonElement jsonElement3;
        JsonElement jsonElement4;
        String asString;
        C0C3I audioTalkService;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtFl1;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtFl12;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtFl13;
        JsonElement jsonElement5;
        JsonElement jsonElement6;
        Intrinsics.checkNotNullParameter(updateStatus, "updateStatus");
        DataCenter dataCenter = this.LJI;
        if (dataCenter != null && (iRoomMiddlewareRoom = DataCenterMiddlewareExKt.middlewareRoom(dataCenter)) != null && iRoomMiddlewareRoom.isLiveTypeAudio()) {
            JsonObject jsonObject = updateStatus.LIZLLL;
            if (jsonObject != null && (jsonElement6 = jsonObject.get("type")) != null) {
                iOrdinal = jsonElement6.getAsInt();
            } else {
                iOrdinal = AudioChatStageUpdateType.UNKNOWN.ordinal();
            }
            String asString2 = null;
            value = null;
            Boolean value = null;
            asString2 = null;
            if (iOrdinal == AudioChatStageUpdateType.AUDIO_STAGE_UPDATE_SEAT_LOCATION.ordinal()) {
                List<C0Q36> listLIZJ = C667940Q1t.LIZJ(updateStatus.LIZLLL);
                boolean zLIZ = C667940Q1t.LIZ(updateStatus.LIZLLL);
                JsonObject jsonObject2 = updateStatus.LIZLLL;
                if (jsonObject2 != null && (jsonElement5 = jsonObject2.get("item_id")) != null) {
                    asString = jsonElement5.getAsString();
                } else {
                    asString = null;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("itemId=");
                sb.append(asString);
                sb.append(", seatLocationList.size=");
                sb.append(listLIZJ.size());
                sb.append(", oldShowOrderSingStage=");
                InteractiveSongContext.x.getClass();
                InteractiveSongContext interactiveSongContextLIZIZ = C0CID.LIZIZ();
                if (interactiveSongContextLIZIZ != null && (interfaceC1162204ZtFl13 = interactiveSongContextLIZIZ.fl1()) != null) {
                    value = interfaceC1162204ZtFl13.getValue();
                }
                sb.append(value);
                sb.append(", newShowOrderSingStage=");
                sb.append(zLIZ);
                C0Q35.LJI("audio_stage_update_seat_location_event", StringBuilderCache.release(sb));
                if (Intrinsics.areEqual(asString, StageItemId.ORDER_SING_STAGE.getValue())) {
                    InteractiveSongContext interactiveSongContextLIZIZ2 = C0CID.LIZIZ();
                    if (interactiveSongContextLIZIZ2 != null && (interfaceC1162204ZtFl12 = interactiveSongContextLIZIZ2.fl1()) != null && interfaceC1162204ZtFl12.getValue().booleanValue() == zLIZ) {
                        return;
                    }
                    InteractiveSongContext interactiveSongContextLIZIZ3 = C0CID.LIZIZ();
                    if (interactiveSongContextLIZIZ3 != null && (interfaceC1162204ZtFl1 = interactiveSongContextLIZIZ3.fl1()) != null) {
                        interfaceC1162204ZtFl1.setValue(Boolean.valueOf(zLIZ));
                    }
                    IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
                    if (iInteractService == null || (audioTalkService = iInteractService.getAudioTalkService()) == null) {
                        return;
                    }
                    audioTalkService.audioStageUpdateSeatLocation(listLIZJ);
                    return;
                }
                return;
            }
            if (iOrdinal != AudioChatStageUpdateType.STAGE_IS_INSERT.ordinal()) {
                return;
            }
            JsonObject jsonObject3 = updateStatus.LIZLLL;
            if (jsonObject3 != null && (jsonElement4 = jsonObject3.get("stage_is_insert")) != null) {
                asBoolean = jsonElement4.getAsBoolean();
            } else {
                asBoolean = false;
            }
            JsonObject jsonObject4 = updateStatus.LIZLLL;
            if (jsonObject4 != null && (jsonElement3 = jsonObject4.get("item_id")) != null) {
                asString2 = jsonElement3.getAsString();
            }
            this.LJI.lambda$put$1("data_audio_chat_stage_is_insert", Boolean.valueOf(asBoolean));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("itemId=");
            sb2.append(asString2);
            sb2.append(", stageIsInsert=");
            sb2.append(asBoolean);
            sb2.append(", currentUiLayout=");
            sb2.append(C309430Bxq.LJI());
            ALogger.i("MultiLinkDynamicWidget", StringBuilderCache.release(sb2));
            if (!Intrinsics.areEqual(asString2, StageItemId.Enlarge_STAGE.getValue()) || (numLJI = C309430Bxq.LJI()) == null || numLJI.intValue() != 30) {
                return;
            }
            if (asBoolean) {
                JsonObject jsonObject5 = updateStatus.LIZLLL;
                if (jsonObject5 == null || (jsonElement = jsonObject5.get(MiPushMessage.KEY_EXTRA)) == null || (jsonElement2 = jsonElement.getAsJsonObject().get("frame")) == null || (asJsonObject = jsonElement2.getAsJsonObject()) == null) {
                    return;
                }
                this.LJI.lambda$put$1("data_enlarge_stage_bottom_pos", Integer.valueOf(C1621630sBy.LIZJ(asJsonObject.get("y").getAsInt()) + C1621630sBy.LIZJ(asJsonObject.get("h").getAsInt())));
                return;
            }
            this.LJI.lambda$put$1("data_enlarge_stage_bottom_pos", 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJIILIIL(JsonObject updateExtraInfo) {
        long asLong;
        long asLong2;
        long asLong3;
        InterfaceC1162304Zu interfaceC1162304Zu;
        Object value;
        C310440BzT value2;
        C310440BzT value3;
        long asLong4;
        long asLong5;
        long asLong6;
        InterfaceC1162304Zu interfaceC1162304Zu2;
        InterfaceC1162304Zu interfaceC1162304Zu3;
        Object value4;
        Intrinsics.checkNotNullParameter(updateExtraInfo, "updateExtraInfo");
        PlayModeUpdateType playModeUpdateType = PlayModeUpdateType.values()[updateExtraInfo.get("type").getAsInt()];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updatePlayMode playmodeType: ");
        sb.append(playModeUpdateType);
        ALogger.i("MultiLinkDynamicWidget", StringBuilderCache.release(sb));
        JsonObject asJsonObject = updateExtraInfo.get("data").getAsJsonObject();
        if (asJsonObject == null) {
            ALogger.e("MultiLinkDynamicWidget", "updatePlayMode but extraData is empty");
            return;
        }
        int i = C0Q25.LJFF[playModeUpdateType.ordinal()];
        String str = "";
        if (i != 1) {
            if (i == 2) {
                int asInt = asJsonObject.get("play_mode").getAsInt();
                if (Intrinsics.areEqual(C313670CBe.LJ().isAnchor(), Boolean.TRUE) && asInt == 42) {
                    JsonElement jsonElement = asJsonObject.get(MiPushMessage.KEY_EXTRA).getAsJsonObject().get("interactperform_background_id");
                    if (jsonElement != null) {
                        asLong4 = jsonElement.getAsLong();
                    } else {
                        asLong4 = 0;
                    }
                    JsonElement jsonElement2 = asJsonObject.get(MiPushMessage.KEY_EXTRA).getAsJsonObject().get("interactperform_gift_id");
                    if (jsonElement2 != null) {
                        asLong5 = jsonElement2.getAsLong();
                    } else {
                        asLong5 = 0;
                    }
                    JsonElement jsonElement3 = asJsonObject.get(MiPushMessage.KEY_EXTRA).getAsJsonObject().get("interactperform_theme_head_image_id");
                    if (jsonElement3 != null) {
                        asLong6 = jsonElement3.getAsLong();
                    } else {
                        asLong6 = 0;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    TalkRoomLogUtils.LJLJLLL(TalkRoomLogUtils.LJIILL(), linkedHashMap);
                    TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, linkedHashMap);
                    linkedHashMap.put("play_mode", C297540Bef.LIZIZ());
                    C293080BTz.e.getClass();
                    C293080BTz c293080BTzLIZ = C293060BTx.LIZ();
                    if (c293080BTzLIZ != null && (interfaceC1162304Zu3 = (InterfaceC1162304Zu) c293080BTzLIZ.c.LIZ(c293080BTzLIZ, C293080BTz.f[1])) != null && (value4 = interfaceC1162304Zu3.getValue()) != 0) {
                        str = value4;
                    }
                    linkedHashMap.put("source", str);
                    linkedHashMap.put("interactperform_background_id", String.valueOf(asLong4));
                    linkedHashMap.put("interactperform_gift_id", String.valueOf(asLong5));
                    linkedHashMap.put("interactperform_theme_head_image_id", String.valueOf(asLong6));
                    C293080BTz c293080BTzLIZ2 = C293060BTx.LIZ();
                    if (c293080BTzLIZ2 != null && (interfaceC1162304Zu2 = (InterfaceC1162304Zu) c293080BTzLIZ2.d.LIZ(c293080BTzLIZ2, C293080BTz.f[2])) != null) {
                        long jLongValue = ((Number) interfaceC1162304Zu2.getValue()).longValue();
                        if (jLongValue != 0) {
                            linkedHashMap.put("duration", String.valueOf((System.currentTimeMillis() - jLongValue) / 1000));
                        }
                    }
                    MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_playmode_over", linkedHashMap, IRoom.class);
                }
                InterfaceC1702406ep<C310440BzT> interfaceC1702406epLJIJ = C309360Bxj.LJFF().LJIJ();
                if (interfaceC1702406epLJIJ != null && (value3 = interfaceC1702406epLJIJ.getValue()) != null) {
                    value3.cl1(asInt);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("removePlayMode, ");
                sb2.append(asInt);
                ALogger.i("DynamicBizExtController", StringBuilderCache.release(sb2));
                C306980Btt c306980Btt = C307000Btv.LIZ;
                if (c306980Btt != null && !C307660Buz.LIZLLL()) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("removePlayMode, ");
                    sb3.append(asInt);
                    ALogger.i("DynamicBizLogHelper", StringBuilderCache.release(sb3));
                    if (c306980Btt.LIZ.containsKey(Integer.valueOf(asInt))) {
                        c306980Btt.LIZ(Integer.valueOf(asInt));
                        if (C0C7H.LJIIJ().LJIIL()) {
                            c306980Btt.LIZJ(Integer.valueOf(asInt));
                        }
                        c306980Btt.LIZ.remove(Integer.valueOf(asInt));
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        int asInt2 = asJsonObject.get("play_mode").getAsInt();
        InterfaceC1702406ep<C310440BzT> interfaceC1702406epLJIJ2 = C309360Bxj.LJFF().LJIJ();
        if (interfaceC1702406epLJIJ2 != null && (value2 = interfaceC1702406epLJIJ2.getValue()) != null) {
            value2.Zk1(asInt2);
        }
        if (Intrinsics.areEqual(C313670CBe.LJ().isAnchor(), Boolean.TRUE) && asInt2 == 42) {
            JsonElement jsonElement4 = asJsonObject.get(MiPushMessage.KEY_EXTRA).getAsJsonObject().get("interactperform_background_id");
            if (jsonElement4 != null) {
                asLong = jsonElement4.getAsLong();
            } else {
                asLong = 0;
            }
            JsonElement jsonElement5 = asJsonObject.get(MiPushMessage.KEY_EXTRA).getAsJsonObject().get("interactperform_gift_id");
            if (jsonElement5 != null) {
                asLong2 = jsonElement5.getAsLong();
            } else {
                asLong2 = 0;
            }
            JsonElement jsonElement6 = asJsonObject.get(MiPushMessage.KEY_EXTRA).getAsJsonObject().get("interactperform_theme_head_image_id");
            if (jsonElement6 != null) {
                asLong3 = jsonElement6.getAsLong();
            } else {
                asLong3 = 0;
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            TalkRoomLogUtils.LJLJLLL(TalkRoomLogUtils.LJIILL(), linkedHashMap2);
            TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, linkedHashMap2);
            linkedHashMap2.put("play_mode", C297540Bef.LIZIZ());
            C293080BTz.e.getClass();
            C293080BTz c293080BTzLIZ3 = C293060BTx.LIZ();
            if (c293080BTzLIZ3 != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c293080BTzLIZ3.c.LIZ(c293080BTzLIZ3, C293080BTz.f[1])) != null && (value = interfaceC1162304Zu.getValue()) != 0) {
                str = value;
            }
            linkedHashMap2.put("source", str);
            linkedHashMap2.put("interactperform_background_id", String.valueOf(asLong));
            linkedHashMap2.put("interactperform_gift_id", String.valueOf(asLong2));
            linkedHashMap2.put("interactperform_theme_head_image_id", String.valueOf(asLong3));
            MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_playmode_open_success", linkedHashMap2, IRoom.class);
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("addPlayMode, ");
        sb4.append(asInt2);
        ALogger.i("DynamicBizExtController", StringBuilderCache.release(sb4));
        C306980Btt c306980Btt2 = C307000Btv.LIZ;
        if (c306980Btt2 == null || C307660Buz.LIZLLL()) {
            return;
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("addPlayMode, ");
        sb5.append(asInt2);
        ALogger.i("DynamicBizLogHelper", StringBuilderCache.release(sb5));
        if (c306980Btt2.LIZ.containsKey(Integer.valueOf(asInt2))) {
            return;
        }
        c306980Btt2.LIZ.put(Integer.valueOf(asInt2), Long.valueOf(System.currentTimeMillis()));
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("logAudiencePlaymodeRoomWatch, playModes: ");
        sb6.append(((LinkedHashMap) c306980Btt2.LIZ).keySet());
        ALogger.i("DynamicBizLogHelper", StringBuilderCache.release(sb6));
        HashMap map = new HashMap();
        map.put("play_mode", C297540Bef.LJIIIZ(asInt2));
        TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
        TalkRoomLogUtils.LLIFFJFJJ(map);
        C308540BwP.LIZIZ(map, false);
        MiddlewareLiveLogger.inst().sendLog("livesdk_audience_playmode_room_watch", map, IRoom.class, C274780Aj3.class);
        if (!C0C7H.LJIIJ().LJIIL()) {
            return;
        }
        c306980Btt2.LIZIZ(Integer.valueOf(asInt2));
    }

    public final void LJIIJJI(C668030Q2c updateStatusData) {
        C0Q2T c0q2t;
        ViewGroup viewGroup;
        IInteractService iInteractService;
        InterfaceC314510CEk interfaceC314510CEkDynamicService;
        Object value;
        MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtils;
        InterfaceC1162704Zy<Object> interfaceC1162704ZyLJIIJ;
        Object value2;
        MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtils2;
        InterfaceC1162704Zy<Object> interfaceC1162704ZyLJIIJ2;
        InterfaceC668390Q3m interfaceC668390Q3m;
        C0Q2T c0q2t2;
        ViewGroup.LayoutParams layoutParams;
        FrameLayout.LayoutParams layoutParams2;
        JsonObject jsonObject;
        C0Q23 c0q23;
        String str;
        C307980BvV c307980BvV;
        C0Q2S c0q2s;
        String asString;
        JsonObject asJsonObject;
        Intrinsics.checkNotNullParameter(updateStatusData, "updateStatusData");
        int i = C0Q25.LIZ[updateStatusData.LIZIZ.ordinal()];
        if (i != 1) {
            if (i == 2 && (jsonObject = updateStatusData.LIZLLL) != null) {
                try {
                    String asString2 = jsonObject.get("type").getAsString();
                    Intrinsics.checkNotNullExpressionValue(asString2, "getAsString(...)");
                    Locale ROOT = Locale.ROOT;
                    Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                    String upperCase = asString2.toUpperCase(ROOT);
                    Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                    AnimUpdateType animUpdateTypeValueOf = AnimUpdateType.valueOf(upperCase);
                    String asString3 = jsonObject.get("item_id").getAsString();
                    JsonElement jsonElement = jsonObject.get(MiPushMessage.KEY_EXTRA);
                    if (jsonElement != null) {
                        JsonObject asJsonObject2 = jsonElement.getAsJsonObject();
                        String asString4 = asJsonObject2.get("url").getAsString();
                        JsonElement jsonElement2 = asJsonObject2.get("frame");
                        if (jsonElement2 != null && (asJsonObject = jsonElement2.getAsJsonObject()) != null) {
                            c0q2s = new C0Q2S(asJsonObject.get("x").getAsInt(), asJsonObject.get("y").getAsInt(), asJsonObject.get("w").getAsInt(), asJsonObject.get("h").getAsInt());
                        } else {
                            c0q2s = null;
                        }
                        JsonElement jsonElement3 = asJsonObject2.get("uid");
                        if (jsonElement3 != null) {
                            asString = jsonElement3.getAsString();
                        } else {
                            asString = null;
                        }
                        Intrinsics.checkNotNull(asString3);
                        Intrinsics.checkNotNull(asString4);
                        c0q23 = new C0Q23(animUpdateTypeValueOf, asString3, asString4, c0q2s, asString);
                    } else {
                        Intrinsics.checkNotNull(asString3);
                        c0q23 = new C0Q23(animUpdateTypeValueOf, asString3, "", null, null);
                    }
                    ALogger.i("MultiLinkDynamicWidget-Time", "start updateAnim");
                    String str2 = c0q23.LIZJ;
                    if (str2 != null && str2.length() != 0) {
                        int i2 = C0Q25.LJ[c0q23.LIZ.ordinal()];
                        if (i2 != 1) {
                            if (i2 == 2) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("START_Seat_ANIM :");
                                sb.append(c0q23);
                                ALogger.i("MultiLinkDynamicWidget", StringBuilderCache.release(sb));
                                String str3 = c0q23.LJ;
                                if (str3 != null && str3.length() > 0 && (str = c0q23.LIZJ) != null && str.length() > 0 && (c307980BvV = C311230C1u.LIZ) != null) {
                                    c307980BvV.LJLLL(C0PO6.LIZIZ, new C665210PwK(c0q23.LIZIZ, c0q23.LIZJ, c0q23.LJ));
                                    return;
                                }
                                return;
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                        ALogger.i("MultiLinkDynamicWidget", "showBattleStatusEffect playWithNative");
                        final HSImageView hSImageView = new HSImageView(this.LIZ);
                        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(c0q23.LIZJ);
                        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
                        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<Object>() { // from class: com.bytedance.android.live.liveinteract.plantform.dynamicframe.MultiLinkBizHybridCardController$updateAnim$playWithNative$controller$1
                            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                            public final void onFailure(String str4, Throwable th) {
                                HSImageView hSImageView2 = hSImageView;
                                if (hSImageView2 != null) {
                                    hSImageView2.setVisibility(8);
                                }
                                ViewParent parent = hSImageView.getParent();
                                if (parent != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, hSImageView);
                                }
                            }

                            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                            public final void onFinalImageSet(String id, Object obj, Animatable animatable) {
                                Intrinsics.checkNotNullParameter(id, "id");
                                if (animatable instanceof AnimatedDrawable2) {
                                    C668790Q5a.LIZ((AnimatedDrawable2) animatable, new ALambdaS833S0100000_2(hSImageView, 63));
                                }
                            }
                        });
                        hSImageView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
                        hSImageView.setVisibility(0);
                        if (c0q23.LIZLLL != null) {
                            int iLIZJ = C1621630sBy.LIZJ(r2.LIZ);
                            int iLIZJ2 = C1621630sBy.LIZJ(r2.LIZIZ);
                            int iLIZJ3 = C1621630sBy.LIZJ(r2.LIZJ);
                            int iLIZJ4 = C1621630sBy.LIZJ(r2.LIZLLL);
                            ViewGroup viewGroup2 = this.LIZIZ;
                            if (viewGroup2 instanceof ConstraintLayout) {
                                ConstraintLayout.LayoutParams layoutParams3 = new ConstraintLayout.LayoutParams(iLIZJ3, iLIZJ4);
                                ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin = iLIZJ2;
                                layoutParams3.topToTop = R.id.z09;
                                ((ViewGroup.MarginLayoutParams) layoutParams3).leftMargin = iLIZJ;
                                layoutParams3.leftToLeft = R.id.z09;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView, layoutParams3);
                            } else if (viewGroup2 instanceof FrameLayout) {
                                FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(iLIZJ3, iLIZJ4);
                                layoutParams4.topMargin = iLIZJ2;
                                layoutParams4.leftMargin = iLIZJ;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView, layoutParams4);
                            }
                        }
                        this.LIZIZ.addView(hSImageView);
                        return;
                    }
                    ALogger.i("MultiLinkDynamicWidget-Time", "start updateAnim webpUrl is null");
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.pla4.dyn.ut.dyn4", "patani1exob", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("parseToAnimExtraObject: ");
                    sb2.append(jsonObject);
                    ALogger.e("MultiLinkDynamicWidget", StringBuilderCache.release(sb2), e);
                    return;
                }
            }
            return;
        }
        final C0Q22 c0q22LIZLLL = C667940Q1t.LIZLLL(updateStatusData.LIZLLL);
        if (c0q22LIZLLL != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("start load stage card loadTime=");
            sb3.append(c0q22LIZLLL.LJI);
            ALogger.i("MultiLinkDynamicWidget-Time", StringBuilderCache.release(sb3));
            final String str4 = c0q22LIZLLL.LIZIZ;
            int i3 = C0Q25.LIZLLL[c0q22LIZLLL.LIZ.ordinal()];
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 == 3) {
                        LJIIJ(str4);
                        return;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                C0Q3E c0q3e = (C0Q3E) ((LinkedHashMap) this.LJIIIIZZ).get(str4);
                if (c0q3e != null && (interfaceC668390Q3m = c0q3e.LJII) != null && (c0q2t2 = c0q22LIZLLL.LJFF) != null) {
                    View viewGQ = interfaceC668390Q3m.GQ();
                    if (viewGQ != null) {
                        layoutParams = viewGQ.getLayoutParams();
                    } else {
                        layoutParams = null;
                    }
                    if ((layoutParams instanceof FrameLayout.LayoutParams) && (layoutParams2 = (FrameLayout.LayoutParams) layoutParams) != null) {
                        layoutParams2.topMargin = C1621630sBy.LIZJ(c0q2t2.LIZIZ);
                        layoutParams2.leftMargin = C1621630sBy.LIZJ(c0q2t2.LIZ);
                        View viewGQ2 = interfaceC668390Q3m.GQ();
                        if (viewGQ2 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGQ2, layoutParams2);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            C0Q3E c0q3e2 = (C0Q3E) ((LinkedHashMap) this.LJIIIIZZ).get(str4);
            if (c0q3e2 != null) {
                if (!Intrinsics.areEqual(c0q3e2.LIZJ, c0q22LIZLLL.LIZLLL)) {
                    c0q3e2.LIZIZ();
                    this.LJIIIIZZ.remove(str4);
                } else {
                    return;
                }
            }
            C0Q3E c0q3e3 = new C0Q3E(this.LIZ, c0q22LIZLLL.LIZJ, c0q22LIZLLL.LIZLLL, c0q22LIZLLL.LJII, this.LIZJ, new C0Q3I() { // from class: X.0Q2j
                @Override // X.C0Q3I
                public final void LIZ(String errorMessage) {
                    Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                }

                @Override // X.C0Q3I
                public final void onRelease() {
                }

                @Override // X.C0Q3I
                public final void onFail() {
                    this.LIZ.LJIIJ(str4);
                    this.LIZ.LJI(c0q22LIZLLL, 0);
                }

                @Override // X.C0Q3I
                public final void onSuccess() {
                    this.LIZ.LJI(c0q22LIZLLL, 1);
                }
            });
            this.LJIIIIZZ.put(str4, c0q3e3);
            InterfaceC668390Q3m interfaceC668390Q3mLIZ = c0q3e3.LIZ(this.LJI);
            if (interfaceC668390Q3mLIZ != null && (c0q2t = c0q22LIZLLL.LJFF) != null) {
                int i4 = C0Q25.LIZJ[c0q22LIZLLL.LJ.ordinal()];
                if (i4 != 1) {
                    if (i4 != 2) {
                        if (i4 == 3) {
                            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZIZ, R.id.gqv);
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZIZ, R.id.rn8);
                    }
                } else {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZIZ, R.id.z09);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.gqu);
                    } else {
                        viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZIZ, R.id.gqu);
                    }
                }
                if (viewGroup != null) {
                    UtilityKotlinExtentionsKt.LJIL(viewGroup);
                    FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(C1621630sBy.LIZJ(c0q2t.LIZJ), C1621630sBy.LIZJ(c0q2t.LIZLLL));
                    layoutParams5.topMargin = C1621630sBy.LIZJ(c0q2t.LIZIZ);
                    layoutParams5.leftMargin = C1621630sBy.LIZJ(c0q2t.LIZ);
                    View viewGQ3 = interfaceC668390Q3mLIZ.GQ();
                    if (viewGQ3 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGQ3, layoutParams5);
                    }
                    viewGroup.addView(interfaceC668390Q3mLIZ.GQ());
                    if (!C309430Bxq.LJIIL() && Intrinsics.areEqual(this.LIZJ, "team_fight") && Intrinsics.areEqual(c0q22LIZLLL.LIZIZ, "teamfight_foreground")) {
                        C0C62 c0c62LJFF = C309360Bxj.LJFF();
                        if (c0c62LJFF != null && (interfaceC1162704ZyLJIIJ2 = c0c62LJFF.LJIIJ()) != null) {
                            value2 = interfaceC1162704ZyLJIIJ2.getValue();
                        } else {
                            value2 = null;
                        }
                        if ((value2 instanceof MultiSceneEnterRoomStatisticsUtils) && (multiSceneEnterRoomStatisticsUtils2 = (MultiSceneEnterRoomStatisticsUtils) value2) != null) {
                            multiSceneEnterRoomStatisticsUtils2.LJIIJJI(null);
                        }
                    }
                    if (!C309430Bxq.LJIIL() && Intrinsics.areEqual(this.LIZJ, "room_battle") && Intrinsics.areEqual(c0q22LIZLLL.LIZIZ, "teamfight_foreground")) {
                        C0C62 c0c62LJFF2 = C309360Bxj.LJFF();
                        if (c0c62LJFF2 != null && (interfaceC1162704ZyLJIIJ = c0c62LJFF2.LJIIJ()) != null) {
                            value = interfaceC1162704ZyLJIIJ.getValue();
                        } else {
                            value = null;
                        }
                        if ((value instanceof MultiSceneEnterRoomStatisticsUtils) && (multiSceneEnterRoomStatisticsUtils = (MultiSceneEnterRoomStatisticsUtils) value) != null) {
                            multiSceneEnterRoomStatisticsUtils.LJIIJJI(null);
                        }
                    }
                }
                if (c0q22LIZLLL.LJIIIIZZ && (iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class)) != null && (interfaceC314510CEkDynamicService = iInteractService.dynamicService()) != null) {
                    interfaceC314510CEkDynamicService.h4(interfaceC668390Q3mLIZ);
                }
            }
        }
    }

    public final void LJI(C0Q22 c0q22, int i) {
        Object value;
        MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtils;
        InterfaceC1162704Zy<Object> interfaceC1162704ZyLJIIJ;
        Object value2;
        MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtils2;
        InterfaceC1162704Zy<Object> interfaceC1162704ZyLJIIJ2;
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("item_id", c0q22.LIZIZ);
        jsonObject.addProperty("status", Integer.valueOf(i));
        InterfaceC314510CEk interfaceC314510CEkDynamicService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicService();
        if (interfaceC314510CEkDynamicService != null) {
            interfaceC314510CEkDynamicService.X3(this.LIZJ, jsonObject, "layer_element_result", false);
        }
        if (!C309430Bxq.LJIIL() && Intrinsics.areEqual(this.LIZJ, "team_fight") && Intrinsics.areEqual(c0q22.LIZIZ, "teamfight_foreground") && i == 1) {
            C0C62 c0c62LJFF = C309360Bxj.LJFF();
            if (c0c62LJFF != null && (interfaceC1162704ZyLJIIJ2 = c0c62LJFF.LJIIJ()) != null) {
                value2 = interfaceC1162704ZyLJIIJ2.getValue();
            } else {
                value2 = null;
            }
            if ((value2 instanceof MultiSceneEnterRoomStatisticsUtils) && (multiSceneEnterRoomStatisticsUtils2 = (MultiSceneEnterRoomStatisticsUtils) value2) != null) {
                multiSceneEnterRoomStatisticsUtils2.LJIIJ(null);
            }
        }
        if (!C309430Bxq.LJIIL() && Intrinsics.areEqual(this.LIZJ, "room_battle") && Intrinsics.areEqual(c0q22.LIZIZ, "teamfight_foreground") && i == 1) {
            C0C62 c0c62LJFF2 = C309360Bxj.LJFF();
            if (c0c62LJFF2 != null && (interfaceC1162704ZyLJIIJ = c0c62LJFF2.LJIIJ()) != null) {
                value = interfaceC1162704ZyLJIIJ.getValue();
            } else {
                value = null;
            }
            if ((value instanceof MultiSceneEnterRoomStatisticsUtils) && (multiSceneEnterRoomStatisticsUtils = (MultiSceneEnterRoomStatisticsUtils) value) != null) {
                multiSceneEnterRoomStatisticsUtils.LJIIJ(null);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x014f A[PHI: r2
      0x014f: PHI (r2v5 java.lang.String) = (r2v4 java.lang.String), (r2v8 java.lang.String) binds: [B:46:0x014b, B:32:0x00c0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(com.bytedance.android.live.liveinteract.plantform.dynamic.DynamicUpdateType r9, X.C668030Q2c r10, com.bytedance.ies.sdk.widgets.DataCenter r11) {
        /*
            Method dump skipped, instructions count: 389
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C667970Q1w.LIZIZ(com.bytedance.android.live.liveinteract.plantform.dynamic.DynamicUpdateType, X.0Q2c, com.bytedance.ies.sdk.widgets.DataCenter):void");
    }

    public C667970Q1w(Context mContext, ViewGroup mLinkRootView, String mBizId, IRoom mRoom, boolean z, String str, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mLinkRootView, "mLinkRootView");
        Intrinsics.checkNotNullParameter(mBizId, "mBizId");
        Intrinsics.checkNotNullParameter(mRoom, "mRoom");
        this.LIZ = mContext;
        this.LIZIZ = mLinkRootView;
        this.LIZJ = mBizId;
        this.LIZLLL = mRoom;
        this.LJ = z;
        this.LJFF = str;
        this.LJI = dataCenter;
        this.LJII = new JsonObject();
        this.LJIIIIZZ = new LinkedHashMap();
    }
}
