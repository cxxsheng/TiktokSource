package com.bytedance.android.livesdk.feedback;

import X.C04OW;
import X.C0C7G;
import X.C1634230sWI;
import X.C1637570sbg;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C277160Amt;
import X.C289910BHu;
import X.C915170ZoW;
import X.C915180ZoX;
import X.C941030aUE;
import X.C945080aal;
import X.InterfaceC915160ZoV;
import X.InterfaceC918970Zue;
import Y.AConsumerS109S0100000_22;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.feedback.FeedbackCard;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.feedback.api.IFeedbackApi;
import com.bytedance.android.livesdk.feedback.view.feedback.LynxFeedbackView;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feedback.ILiveFeedbackService;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class FeedBackFragment extends C04OW {
    public static final /* synthetic */ int p = 0;
    public FeedItem e;
    public Long f;
    public FeedbackCard g;
    public InterfaceC915160ZoV h;
    public long j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final Function0<Unit> f6444m = new ALambdaS853S0100000_22(this, 371);
    public final Function0<Unit> n = new ALambdaS837S0100000_6(this, CameraPositionSearchWaitTime.DEFAULT);
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 370));

    @Override // X.InterfaceC275220Ajl
    public final void forceSmoothExit() {
    }

    @Override // X.C04OW, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/livesdk/feedback/FeedBackFragment";
    }

    @Override // X.C04OW, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "FeedBackFragment";
    }

    @Override // X.InterfaceC275220Ajl
    public final LiveMode getStreamType() {
        return null;
    }

    @Override // X.InterfaceC1130204Nl
    public final ILivePlatformPlayer roomPlayerContext() {
        return null;
    }

    @Override // X.InterfaceC275220Ajl
    public final void onSlide() {
        InterfaceC915160ZoV interfaceC915160ZoV = this.h;
        if (interfaceC915160ZoV != null) {
            interfaceC915160ZoV.onSlide();
        }
    }

    @Override // X.C04OW, X.InterfaceC275220Ajl
    public final void stopRoomWithoutReleasePlayer() {
        InterfaceC915160ZoV interfaceC915160ZoV = this.h;
        if (interfaceC915160ZoV != null) {
            interfaceC915160ZoV.n1();
        }
        xV();
    }

    public final C915170ZoW vV() {
        return (C915170ZoW) this.o.getValue();
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        InterfaceC915160ZoV interfaceC915160ZoV = this.h;
        if (interfaceC915160ZoV != null) {
            interfaceC915160ZoV.n1();
        }
        InterfaceC915160ZoV interfaceC915160ZoV2 = this.h;
        if (interfaceC915160ZoV2 != null) {
            interfaceC915160ZoV2.onDestroy();
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onPause() {
        InterfaceC915160ZoV interfaceC915160ZoV;
        super.onPause();
        this.k = true;
        if (this.l && (interfaceC915160ZoV = this.h) != null) {
            interfaceC915160ZoV.n1();
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (this.k && this.l) {
            InterfaceC915160ZoV interfaceC915160ZoV = this.h;
            if (interfaceC915160ZoV != null) {
                interfaceC915160ZoV.startRoom();
            }
            this.k = false;
        }
    }

    public final String uV() {
        Integer num;
        FeedbackCard feedbackCard = this.g;
        if (feedbackCard != null && (num = feedbackCard.feedbackType) != null) {
            if (num.intValue() == 4) {
                return "big_card";
            }
            if (num.intValue() == 3) {
                return "small_card";
            }
            if (num.intValue() == 2 || num.intValue() == 1) {
                return "questionnaire";
            }
            return "";
        }
        return "";
    }

    public final String wV() {
        Integer num;
        FeedbackCard feedbackCard = this.g;
        if (feedbackCard != null && (num = feedbackCard.feedbackType) != null) {
            if (num.intValue() == 1) {
                return "single";
            }
            if (num.intValue() == 2) {
                return "whole";
            }
            if (num.intValue() == 4 || num.intValue() == 3) {
                return "multiple";
            }
            return "";
        }
        return "";
    }

    public final void xV() {
        String str;
        String str2;
        String string;
        String idString;
        String str3;
        String string2;
        String string3;
        String logInfo;
        Map<String, String> map;
        String str4;
        FeedbackCard feedbackCard;
        FeedbackCard feedbackCard2;
        Integer index;
        FeedbackCard feedbackCard3;
        Long l;
        FeedbackCard feedbackCard4;
        Room room;
        User owner;
        FeedbackCard feedbackCard5;
        Room room2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.j;
        if (jCurrentTimeMillis > j && j != 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C915170ZoW c915170ZoWLIZ = C915180ZoX.LIZ(hashCode());
            String str5 = "";
            if (c915170ZoWLIZ == null || (str = c915170ZoWLIZ.c) == null) {
                str = "";
            }
            linkedHashMap.put("enter_from_merge", str);
            C915170ZoW c915170ZoWLIZ2 = C915180ZoX.LIZ(hashCode());
            if (c915170ZoWLIZ2 == null || (str2 = c915170ZoWLIZ2.d) == null) {
                str2 = "";
            }
            linkedHashMap.put("enter_method", str2);
            FeedItem feedItem = this.e;
            if (feedItem == null || (feedbackCard5 = feedItem.feedbackCard) == null || (room2 = feedbackCard5.room) == null || (string = Long.valueOf(room2.getId()).toString()) == null) {
                string = "";
            }
            linkedHashMap.put("room_id", string);
            FeedItem feedItem2 = this.e;
            if (feedItem2 == null || (feedbackCard4 = feedItem2.feedbackCard) == null || (room = feedbackCard4.room) == null || (owner = room.getOwner()) == null || (idString = owner.getIdString()) == null) {
                idString = "";
            }
            linkedHashMap.put("anchor_id", idString);
            C915170ZoW c915170ZoWLIZ3 = C915180ZoX.LIZ(hashCode());
            if (c915170ZoWLIZ3 == null || (str3 = c915170ZoWLIZ3.b) == null) {
                str3 = "";
            }
            linkedHashMap.put("request_id", str3);
            FeedItem feedItem3 = this.e;
            if (feedItem3 == null || (feedbackCard3 = feedItem3.feedbackCard) == null || (l = feedbackCard3.feedbackId) == null || (string2 = l.toString()) == null) {
                string2 = "";
            }
            linkedHashMap.put("feedback_id", string2);
            linkedHashMap.put("duration", String.valueOf(jCurrentTimeMillis - this.j));
            FeedItem feedItem4 = this.e;
            if (feedItem4 == null || (feedbackCard2 = feedItem4.feedbackCard) == null || (index = feedbackCard2.getIndex()) == null || (string3 = index.toString()) == null) {
                string3 = "";
            }
            linkedHashMap.put("draw_order", string3);
            linkedHashMap.put("flow_type", "internal_flow");
            FeedItem feedItem5 = this.e;
            if (feedItem5 == null || (feedbackCard = feedItem5.feedbackCard) == null || (logInfo = feedbackCard.getLogInfo()) == null) {
                logInfo = "";
            }
            linkedHashMap.put("question_text", logInfo);
            linkedHashMap.put("card_type", uV());
            linkedHashMap.put("question_type", wV());
            ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
            if (filter != null && (map = filter.getMap()) != null && (str4 = map.get("action_type")) != null) {
                str5 = str4;
            }
            linkedHashMap.put("action_type", str5);
            C2359291HGy.LIZLLL().sendLog("livesdk_live_feedback_card_duration", linkedHashMap, new Object[0]);
            this.j = 0L;
        }
    }

    @Override // X.C04OW, X.InterfaceC275220Ajl
    public final void startRoom() {
        long jLongValue;
        long jLongValue2;
        int iIntValue;
        LiveMode streamType;
        int iIntValue2;
        Long lValueOf;
        Long l;
        LiveFeedbackService liveFeedbackService;
        Map<Long, Long> roomFeedbackCache;
        Room room;
        String str;
        String str2;
        String string;
        String idString;
        String str3;
        String string2;
        String string3;
        String logInfo;
        LiveMode streamType2;
        FeedbackCard feedbackCard;
        Room room2;
        Map<String, String> map;
        String str4;
        FeedbackCard feedbackCard2;
        FeedbackCard feedbackCard3;
        Integer index;
        FeedbackCard feedbackCard4;
        Long l2;
        FeedbackCard feedbackCard5;
        Room room3;
        User owner;
        FeedbackCard feedbackCard6;
        Room room4;
        Room room5;
        Integer index2;
        FeedbackCard feedbackCard7;
        Room room6;
        Integer num;
        Long l3;
        Long l4;
        FeedItem feedItem;
        FeedbackCard feedbackCard8;
        Long l5;
        super.startRoom();
        this.l = true;
        FeedbackManager feedbackManagerLIZ = C277160Amt.LIZ();
        Long l6 = null;
        if (feedbackManagerLIZ != null && (feedItem = this.e) != null && (feedbackCard8 = feedItem.feedbackCard) != null && (l5 = feedbackCard8.feedbackId) != null) {
            if (((ArrayList) feedbackManagerLIZ.c).contains(Long.valueOf(l5.longValue()))) {
                ((ArrayList) feedbackManagerLIZ.c).remove(Long.valueOf(l5.longValue()));
            }
        }
        InterfaceC915160ZoV interfaceC915160ZoV = this.h;
        if (interfaceC915160ZoV != null) {
            interfaceC915160ZoV.startRoom();
        }
        this.j = System.currentTimeMillis();
        IFeedbackApi iFeedbackApi = (IFeedbackApi) LiveClient.get().getService(IFeedbackApi.class);
        FeedbackCard feedbackCard9 = this.g;
        long id = 0;
        if (feedbackCard9 != null && (l4 = feedbackCard9.feedbackId) != null) {
            jLongValue = l4.longValue();
        } else {
            jLongValue = 0;
        }
        FeedbackCard feedbackCard10 = this.g;
        if (feedbackCard10 != null && (l3 = feedbackCard10.roomId) != null) {
            jLongValue2 = l3.longValue();
        } else {
            jLongValue2 = 0;
        }
        FeedbackCard feedbackCard11 = this.g;
        int scene = -1;
        if (feedbackCard11 != null && (num = feedbackCard11.feedbackType) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        FeedItem feedItem2 = this.e;
        if (feedItem2 != null && (feedbackCard7 = feedItem2.feedbackCard) != null && (room6 = feedbackCard7.room) != null) {
            streamType = room6.getStreamType();
        } else {
            streamType = null;
        }
        String strLIZ = C0C7G.LIZ(streamType);
        FeedbackCard feedbackCard12 = this.g;
        if (feedbackCard12 != null && (index2 = feedbackCard12.getIndex()) != null) {
            iIntValue2 = index2.intValue();
        } else {
            iIntValue2 = -1;
        }
        FeedbackCard feedbackCard13 = this.g;
        if (feedbackCard13 != null && (room5 = feedbackCard13.room) != null) {
            lValueOf = Long.valueOf(room5.getId());
        } else {
            lValueOf = null;
        }
        C915170ZoW c915170ZoWLIZ = C915180ZoX.LIZ(hashCode());
        if (c915170ZoWLIZ != null) {
            l = c915170ZoWLIZ.f;
        } else {
            l = null;
        }
        boolean z = !Intrinsics.areEqual(lValueOf, l);
        FeedbackCard feedbackCard14 = this.g;
        if (feedbackCard14 != null) {
            scene = feedbackCard14.getScene();
        }
        Observable<C941030aUE<Object>> observableFeedbackCardShow = iFeedbackApi.feedbackCardShow(jLongValue, jLongValue2, 0, iIntValue, strLIZ, iIntValue2, z, scene);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        ((InterfaceC918970Zue) observableFeedbackCardShow.compose(new C945080aal()).as(C1634230sWI.LIZLLL(this))).LIZJ(new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(91), 76), new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(92), 76));
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_IS_FEEDBACK_CARD_CAN_SHOW_PREVIEW;
        Boolean bool = Boolean.FALSE;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, bool);
        PluginProperty<Long> pluginProperty2 = LivePluginProperties.LIVE_FEEDBACK_CARD_SHOW_TIME;
        Long lValueOf2 = Long.valueOf(System.currentTimeMillis());
        pluginProperty2.getClass();
        C289910BHu.LJ(pluginProperty2, lValueOf2);
        if (!(this.h instanceof LynxFeedbackView)) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C915170ZoW c915170ZoWLIZ2 = C915180ZoX.LIZ(hashCode());
            String str5 = "";
            if (c915170ZoWLIZ2 == null || (str = c915170ZoWLIZ2.c) == null) {
                str = "";
            }
            linkedHashMap.put("enter_from_merge", str);
            C915170ZoW c915170ZoWLIZ3 = C915180ZoX.LIZ(hashCode());
            if (c915170ZoWLIZ3 == null || (str2 = c915170ZoWLIZ3.d) == null) {
                str2 = "";
            }
            linkedHashMap.put("enter_method", str2);
            FeedItem feedItem3 = this.e;
            if (feedItem3 == null || (feedbackCard6 = feedItem3.feedbackCard) == null || (room4 = feedbackCard6.room) == null || (string = Long.valueOf(room4.getId()).toString()) == null) {
                string = "";
            }
            linkedHashMap.put("room_id", string);
            FeedItem feedItem4 = this.e;
            if (feedItem4 == null || (feedbackCard5 = feedItem4.feedbackCard) == null || (room3 = feedbackCard5.room) == null || (owner = room3.getOwner()) == null || (idString = owner.getIdString()) == null) {
                idString = "";
            }
            linkedHashMap.put("anchor_id", idString);
            C915170ZoW c915170ZoWLIZ4 = C915180ZoX.LIZ(hashCode());
            if (c915170ZoWLIZ4 == null || (str3 = c915170ZoWLIZ4.b) == null) {
                str3 = "";
            }
            linkedHashMap.put("request_id", str3);
            FeedItem feedItem5 = this.e;
            if (feedItem5 == null || (feedbackCard4 = feedItem5.feedbackCard) == null || (l2 = feedbackCard4.feedbackId) == null || (string2 = l2.toString()) == null) {
                string2 = "";
            }
            linkedHashMap.put("feedback_id", string2);
            FeedItem feedItem6 = this.e;
            if (feedItem6 == null || (feedbackCard3 = feedItem6.feedbackCard) == null || (index = feedbackCard3.getIndex()) == null || (string3 = index.toString()) == null) {
                string3 = "";
            }
            linkedHashMap.put("draw_order", string3);
            linkedHashMap.put("flow_type", "internal_flow");
            FeedItem feedItem7 = this.e;
            if (feedItem7 == null || (feedbackCard2 = feedItem7.feedbackCard) == null || (logInfo = feedbackCard2.getLogInfo()) == null) {
                logInfo = "";
            }
            linkedHashMap.put("question_text", logInfo);
            linkedHashMap.put("card_type", uV());
            linkedHashMap.put("question_type", wV());
            ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
            if (filter != null && (map = filter.getMap()) != null && (str4 = map.get("action_type")) != null) {
                str5 = str4;
            }
            linkedHashMap.put("action_type", str5);
            FeedItem feedItem8 = this.e;
            if (feedItem8 != null && (feedbackCard = feedItem8.feedbackCard) != null && (room2 = feedbackCard.room) != null) {
                streamType2 = room2.getStreamType();
            } else {
                streamType2 = null;
            }
            linkedHashMap.put("live_type", C0C7G.LIZ(streamType2));
            C2359291HGy.LIZLLL().sendLog("livesdk_live_feedback_card_show", linkedHashMap, new Object[0]);
        }
        FeedbackCard feedbackCard15 = this.g;
        if (feedbackCard15 != null && feedbackCard15.getFromPreview()) {
            IService service = ServiceManager.getService(ILiveFeedbackService.class);
            if ((service instanceof LiveFeedbackService) && (liveFeedbackService = (LiveFeedbackService) service) != null && (roomFeedbackCache = liveFeedbackService.getRoomFeedbackCache()) != null) {
                FeedbackCard feedbackCard16 = this.g;
                if (feedbackCard16 != null && (room = feedbackCard16.room) != null) {
                    id = room.getId();
                }
                Long lValueOf3 = Long.valueOf(id);
                FeedbackCard feedbackCard17 = this.g;
                if (feedbackCard17 != null) {
                    l6 = feedbackCard17.feedbackId;
                }
                roomFeedbackCache.put(lValueOf3, l6);
            }
        }
    }

    @Override // X.C04OW, X.InterfaceC275220Ajl
    public final void stopRoom(String str) {
        super.stopRoom(str);
        this.l = false;
        InterfaceC915160ZoV interfaceC915160ZoV = this.h;
        if (interfaceC915160ZoV != null) {
            interfaceC915160ZoV.n1();
        }
        xV();
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        View view;
        ViewTreeObserver viewTreeObserver;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (newConfig.orientation == 1 && (view = getView()) != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0ZoU
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    InterfaceC915160ZoV interfaceC915160ZoV;
                    ViewTreeObserver viewTreeObserver2;
                    View view2 = this.a.getView();
                    if (view2 != null && (viewTreeObserver2 = view2.getViewTreeObserver()) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver2, this);
                    }
                    View view3 = this.a.getView();
                    if (view3 != null && (interfaceC915160ZoV = this.a.h) != null) {
                        view3.getWidth();
                        view3.getHeight();
                        interfaceC915160ZoV.LIZ();
                    }
                }
            });
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        InterfaceC915160ZoV interfaceC915160ZoV = this.h;
        if (interfaceC915160ZoV != null) {
            interfaceC915160ZoV.onViewCreated(view);
        }
        InterfaceC915160ZoV interfaceC915160ZoV2 = this.h;
        if (interfaceC915160ZoV2 != null) {
            interfaceC915160ZoV2.rg(this.g);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:47:? A[RETURN, SYNTHETIC] */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View onCreateView(android.view.LayoutInflater r6, android.view.ViewGroup r7, android.os.Bundle r8) {
        /*
            Method dump skipped, instructions count: 261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.feedback.FeedBackFragment.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }
}
