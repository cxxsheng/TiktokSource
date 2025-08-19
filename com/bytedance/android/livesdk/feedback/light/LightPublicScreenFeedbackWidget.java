package com.bytedance.android.livesdk.feedback.light;

import X.C04WE;
import X.C0ADX;
import X.C0ZS4;
import X.C0ZS5;
import X.C0ZW2;
import X.C0ZW6;
import X.C1616670s3y;
import X.C183P;
import X.C905050ZVs;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.feedback.FeedbackCard;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.feedback.condition.trigger.BottomRightCardShowTrigger;
import com.bytedance.android.livesdk.feedback.condition.trigger.base.TriggerId;
import com.bytedance.android.livesdk.feedback.light.context.LightFeedbackContext;
import com.bytedance.android.livesdk.feedback.service.FeedbackHideCode;
import com.bytedance.android.livesdk.feedback.utils.FeedbackMonitor;
import com.bytedance.android.livesdkapi.depend.model.live.PublicScreenBottomInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LightPublicScreenFeedbackWidget extends LiveLightFeedbackWidget {
    public Room f;
    public HybridCard g;
    public boolean h;
    public final Boolean i = new SSettingKey<Boolean>() { // from class: X.0On5
        {
            Boolean bool = Boolean.FALSE;
        }
    }.getValue();

    @Override // com.bytedance.android.livesdk.feedback.light.LiveLightFeedbackWidget, com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.livesdk.feedback.light.LiveLightFeedbackWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        super.onUnload();
        this.f = null;
        this.g = null;
        this.h = false;
    }

    public final FeedbackCard xh() {
        InterfaceC1162704Zy<? extends FeedItem> interfaceC1162704ZyWM0;
        FeedItem value;
        Room room;
        C0ZW2 c0zw2 = this.a;
        if (c0zw2 != null && (interfaceC1162704ZyWM0 = c0zw2.wM0()) != null && (value = interfaceC1162704ZyWM0.getValue()) != null && (room = value.getRoom()) != null) {
            return room.mFeedbackCard;
        }
        return null;
    }

    public final boolean zh() {
        Integer num;
        FeedbackCard feedbackCardXh = xh();
        if (feedbackCardXh == null || (num = feedbackCardXh.feedbackType) == null || num.intValue() != 10) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdk.feedback.light.LiveLightFeedbackWidget
    public final C0ZW2 Kg() {
        Fragment parentFragment = this.widgetCallback.getWidgetManager().parentFragment;
        Intrinsics.checkNotNullExpressionValue(parentFragment, "parentFragment");
        return (C0ZW2) C183P.LIZIZ(parentFragment, AFLambdaS380S0000000_22.get$arr$(97)).LIZ(C905050ZVs.class);
    }

    @Override // com.bytedance.android.livesdk.feedback.light.LiveLightFeedbackWidget, androidx.lifecycle.Observer
    public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
        onChanged((KVData) obj);
    }

    @Override // com.bytedance.android.livesdk.feedback.light.LiveLightFeedbackWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        this.d = this.containerView;
        super.onLoad(objArr);
        if (C0ZW6.LIZ.getValue().booleanValue()) {
            runWithRoomEntered(new ALambdaS906S0100000_22(this, 208));
        }
    }

    @Override // com.bytedance.android.livesdk.feedback.light.LiveLightFeedbackWidget
    public final void uh(HybridCard hybridCard) {
        List<C0ADX> list;
        Intrinsics.checkNotNullParameter(hybridCard, "hybridCard");
        if (C0ZW6.LIZ.getValue().booleanValue()) {
            this.g = hybridCard;
            Room room = this.f;
            if (room != null) {
                PublicScreenBottomInfo publicScreenBottomInfo = room.publicScreenBottomInfo;
                if (publicScreenBottomInfo != null && (list = publicScreenBottomInfo.b) != null && (!list.isEmpty())) {
                    ALogger.e("PSBottomWidget", "has card info,can't show feedback");
                    return;
                } else {
                    Ah(hybridCard);
                    return;
                }
            }
            this.h = true;
            return;
        }
        Ah(hybridCard);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0040  */
    @Override // com.bytedance.android.livesdk.feedback.light.LiveLightFeedbackWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Ig(java.util.Map<java.lang.String, java.lang.String> r4) {
        /*
            r3 = this;
            java.lang.String r0 = "map"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            com.bytedance.android.live.base.model.feedback.FeedbackCard r0 = r3.xh()
            r2 = 0
            if (r0 == 0) goto L43
            java.lang.Integer r0 = r0.feedbackType
            if (r0 == 0) goto L43
            int r1 = r0.intValue()
            r0 = 10
            if (r1 != r0) goto L43
            java.lang.String r1 = "face_live_banner_horizontal"
        L1a:
            java.lang.String r0 = "card_type"
            r4.put(r0, r1)
            java.lang.String r1 = "flow_type"
            java.lang.String r0 = "room"
            r4.put(r1, r0)
            boolean r0 = r3.zh()
            if (r0 == 0) goto L40
            X.0ZW2 r0 = r3.a
            if (r0 == 0) goto L34
            com.bytedance.android.livesdk.feedback.service.FeedbackHideCode r2 = r0.L11()
        L34:
            com.bytedance.android.livesdk.feedback.service.FeedbackHideCode r0 = com.bytedance.android.livesdk.feedback.service.FeedbackHideCode.RIGHT_BOTTOM_CARD_SHOW
            if (r2 != r0) goto L40
            java.lang.String r1 = "1"
        L3a:
            java.lang.String r0 = "is_show_priority_close"
            r4.put(r0, r1)
            return
        L40:
            java.lang.String r1 = "0"
            goto L3a
        L43:
            java.lang.String r1 = "live_banner_horizontal"
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.feedback.light.LightPublicScreenFeedbackWidget.Ig(java.util.Map):void");
    }

    @Override // com.bytedance.android.livesdk.feedback.light.LiveLightFeedbackWidget
    public final void Jg(Map<String, Object> map) {
        String str;
        Integer num;
        DataCenter dataCenter;
        Intrinsics.checkNotNullParameter(map, "map");
        if (this.i.booleanValue() && (dataCenter = this.dataCenter) != null && DataCenterExtensionsKt.isAnchor(dataCenter, false)) {
            ((HashMap) map).put("position", "preview_bottom_component");
        } else if (!zh()) {
            ((HashMap) map).put("position", "room_public_screen");
        }
        HashMap map2 = (HashMap) map;
        map2.put("flow_type", "room");
        FeedbackCard feedbackCardXh = xh();
        if (feedbackCardXh != null && (num = feedbackCardXh.feedbackType) != null && num.intValue() == 10) {
            str = "face_live_banner_horizontal";
        } else {
            str = "live_banner_horizontal";
        }
        map2.put("card_type", str);
    }

    @Override // com.bytedance.android.livesdk.feedback.light.LiveLightFeedbackWidget
    public final void onChanged(KVData kVData) {
        String key;
        C0ZW2 c0zw2;
        if (kVData != null && (key = kVData.getKey()) != null && key.hashCode() == -2068819755 && key.equals("DATA_IS_HIDE_INTERACTION") && (c0zw2 = this.a) != null && Intrinsics.areEqual(kVData.getData(Boolean.FALSE), Boolean.TRUE) && c0zw2.GR0().getValue().booleanValue()) {
            c0zw2.UJ(FeedbackHideCode.CLEAR_MODE);
        }
    }

    public final void Ah(HybridCard hybridCard) {
        LightFeedbackContext lightFeedbackContext;
        InterfaceC1162304Zu interfaceC1162304ZuZk1;
        ViewGroup viewGroup;
        C905050ZVs c905050ZVs;
        C0ZS4<Object> c0zs4FindTriggerById;
        BottomRightCardShowTrigger bottomRightCardShowTrigger;
        Room room;
        Object c1616670s3y = null;
        if (zh()) {
            C0ZW2 c0zw2 = this.a;
            if ((c0zw2 instanceof C905050ZVs) && (c905050ZVs = (C905050ZVs) c0zw2) != null) {
                List<C04WE> listLJ = c905050ZVs.z.getValue().LJ();
                if (!(listLJ instanceof Collection) || !listLJ.isEmpty()) {
                    Iterator<T> it = listLJ.iterator();
                    while (it.hasNext()) {
                        C0ZS5 c0zs5LJ = ((C04WE) it.next()).LJ();
                        if (c0zs5LJ != null) {
                            c0zs4FindTriggerById = c0zs5LJ.findTriggerById(TriggerId.BOTTOM_RIGHT_CARD_SHOW);
                        } else {
                            c0zs4FindTriggerById = null;
                        }
                        if ((c0zs4FindTriggerById instanceof BottomRightCardShowTrigger) && (bottomRightCardShowTrigger = (BottomRightCardShowTrigger) c0zs4FindTriggerById) != null && bottomRightCardShowTrigger.LJI()) {
                            FeedbackMonitor.Monitor monitor = new FeedbackMonitor.Monitor();
                            monitor.LIZ = "LightPublicScreenFeedbackWidget";
                            monitor.LIZJ("展示问卷失败，右下角有卡片正在展示");
                            Pair[] pairArr = new Pair[1];
                            DataCenter dataCenter = this.dataCenter;
                            if (dataCenter != null && (room = DataCenterExtensionsKt.room(dataCenter)) != null) {
                                c1616670s3y = room.getIdStr();
                            }
                            pairArr[0] = TuplesKt.to("roomId", c1616670s3y);
                            monitor.LIZIZ(pairArr);
                            monitor.LIZLLL();
                            return;
                        }
                    }
                }
            }
        }
        if (zh() && (viewGroup = this.containerView) != null) {
            viewGroup.setPadding(0, UtilityKotlinExtentionsKt.LJIIJ(3), 0, 0);
        }
        C0ZW2 c0zw22 = this.a;
        if (c0zw22 != null) {
            if ((c0zw22 instanceof C905050ZVs) && (lightFeedbackContext = (LightFeedbackContext) c0zw22) != null && (interfaceC1162304ZuZk1 = lightFeedbackContext.Zk1()) != null) {
                ViewGroup viewGroup2 = this.containerView;
                if (viewGroup2 != null) {
                    DataCenter dataCenter2 = this.dataCenter;
                    Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
                    c1616670s3y = new C1616670s3y(viewGroup2, hybridCard, dataCenter2);
                }
                interfaceC1162304ZuZk1.setValue(c1616670s3y);
            }
            c0zw22.OA0();
        }
    }
}
