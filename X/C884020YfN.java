package X;

import Y.AObjectS159S0100000_21;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.discover.model.global.BottomBarConfig;
import com.ss.android.ugc.aweme.discover.model.global.ChallengeInfo;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YfN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C884020YfN extends BaseModule {
    public final C2359701HIn d = new JsEventSubscriber() { // from class: X.1HIn
        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
            Integer numValueOf;
            FragmentActivity fragmentActivity;
            C884030YfO c884030YfO;
            BottomBarConfig bottomBarConfigYk1;
            ChallengeInfo challengeInfo;
            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
            if (Intrinsics.areEqual(jsEvent.getEventName(), "search_on_topic_favorite_change")) {
                XReadableMap params = jsEvent.getParams();
                String string = null;
                if (params != null) {
                    numValueOf = Integer.valueOf(params.getInt("new_state"));
                } else {
                    numValueOf = null;
                }
                XReadableMap params2 = jsEvent.getParams();
                if (params2 != null) {
                    string = params2.getString("challenge_id");
                }
                if (numValueOf != null) {
                    C884020YfN c884020YfN = this.a;
                    int iIntValue = numValueOf.intValue();
                    C0ZHL c0zhlB0 = c884020YfN.B0();
                    if (c0zhlB0 != null && (fragmentActivity = c0zhlB0.LIZJ) != null && (c884030YfO = (C884030YfO) ViewModelProviders.of(fragmentActivity).get(C884030YfO.class)) != null && (bottomBarConfigYk1 = c884030YfO.Yk1()) != null && string != null && Intrinsics.areEqual(bottomBarConfigYk1.getChallengeId(), string) && (challengeInfo = bottomBarConfigYk1.getChallengeInfo()) != null) {
                        BottomBarConfig bottomBarConfigCopy = bottomBarConfigYk1.copy(bottomBarConfigYk1.title, bottomBarConfigYk1.style, bottomBarConfigYk1.buttonText, bottomBarConfigYk1.isShow, bottomBarConfigYk1.challengeId, bottomBarConfigYk1.buttonInfo, bottomBarConfigYk1.hotspotSentence, bottomBarConfigYk1.challengeIdList, bottomBarConfigYk1.interactionStyle, challengeInfo.copy(challengeInfo.followNumber, iIntValue), bottomBarConfigYk1.scene, bottomBarConfigYk1.hideVoiceSearch, bottomBarConfigYk1.publishType, bottomBarConfigYk1.publishOptimize, bottomBarConfigYk1.publishPageEnable, bottomBarConfigYk1.hashtagAlbumCellCameraIcon, bottomBarConfigYk1.hashtagShootIconStyle, bottomBarConfigYk1.isFromInteractionStickers, bottomBarConfigYk1.recordTitle, bottomBarConfigYk1.fromUgcHashtagBank);
                        C884030YfO c884030YfO2 = (C884030YfO) ViewModelProviders.of(fragmentActivity).get(C884030YfO.class);
                        if (c884030YfO2 != null) {
                            c884030YfO2.Zk1(bottomBarConfigCopy);
                        }
                    }
                }
            }
        }
    };

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onDestroy() {
        boolean zPush = SceneContextTracker.push(this, "onDestroy", "business");
        super.onDestroy();
        SceneContextTracker.pop(zPush);
        EventCenter.unregisterJsEventSubscriber("search_on_topic_favorite_change", this.d);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void u(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
        EventCenter.registerJsEventSubscriber("search_on_topic_favorite_change", this.d);
    }

    public final void I0(BottomBarConfig bottomBarConfig) {
        FragmentActivity fragmentActivity;
        C884030YfO c884030YfO;
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (fragmentActivity = c0zhlB0.LIZJ) != null && (c884030YfO = (C884030YfO) ViewModelProviders.of(fragmentActivity).get(C884030YfO.class)) != null) {
            c884030YfO.Zk1(bottomBarConfig);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object obj;
        Object next;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof C0Z4H) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next instanceof C0Z4H) {
            obj = next;
        }
        C0Z4H c0z4h = (C0Z4H) obj;
        if (c0z4h != null) {
            c0z4h.LJJJJJ(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, 256));
        }
    }
}
