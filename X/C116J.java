package X;

import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* renamed from: X.116J, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C116J extends AbstractC1506330pC0 {
    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return "followUser";
    }

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C116J(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
    }

    /* JADX WARN: Type inference failed for: r11v2, types: [T, X.10bK] */
    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, final InterfaceC537170KvI iReturn) {
        boolean z;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        final String strOptString = params.optString("uid");
        String strOptString2 = params.optString("sec_user_id");
        int iOptInt = params.optInt("action");
        String strOptString3 = params.optString("cid");
        int iOptInt2 = params.optInt("fromPageType");
        int iOptInt3 = params.optInt("prePageType");
        Aweme awemeLJIIJJI = AwemeService.LJIJI().LJIIJJI(strOptString3);
        int iOptInt4 = params.optInt("fromAction", -1);
        int iOptInt5 = params.optInt("channelId");
        if ((TextUtils.isEmpty(strOptString) && TextUtils.isEmpty(strOptString2)) || (iOptInt != 1 && iOptInt != 0)) {
            iReturn.onFailed(0, "fail");
            return;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = C19471010zp.LIZIZ.LIZJ();
        if (iOptInt == 1) {
            C1567870qnG c1567870qnG = (C1567870qnG) getContextProviderFactory().provideInstance(C1567870qnG.class);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("from_pre", String.valueOf(iOptInt3));
            eventMapBuilderNewBuilder.appendParam("from_label", String.valueOf(iOptInt2));
            eventMapBuilderNewBuilder.appendParam("from_action", String.valueOf(iOptInt4));
            if (c1567870qnG != null && c1567870qnG.LIZ()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                eventMapBuilderNewBuilder.appendParam("business", "loki");
            } else {
                eventMapBuilderNewBuilder.appendParam("business", "queqiao");
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("follow_jsb_call", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.bullet.bridge.ad.FollowUserMethod", "com.ss.android.ugc.aweme.bullet.bridge.ad.FollowUserMethod", "handle", "(Lorg/json/JSONObject;Lcom/ss/android/ugc/aweme/bullet/bridge/BaseBridgeMethod$IReturn;)V", "0");
        }
        if (C217100lq.LIZ) {
            InterfaceC19319110bK interfaceC19319110bK = (InterfaceC19319110bK) objectRef.element;
            if (interfaceC19319110bK != null) {
                interfaceC19319110bK.LJJJJIZL(params, new AnonymousClass1105() { // from class: X.116L
                    @Override // X.AnonymousClass1105
                    public final void onFailed() {
                        InterfaceC19319110bK interfaceC19319110bK2 = objectRef.element;
                        if (interfaceC19319110bK2 != null) {
                            interfaceC19319110bK2.unBindView();
                        }
                        iReturn.onFailed(0, "fail");
                        objectRef.element = null;
                    }

                    @Override // X.AnonymousClass1105
                    public final void LIZ(FollowStatus followStatus) {
                        InterfaceC19319110bK interfaceC19319110bK2 = objectRef.element;
                        if (interfaceC19319110bK2 != null) {
                            interfaceC19319110bK2.unBindView();
                        }
                        iReturn.onSuccess("success");
                        int followStatus2 = followStatus.getFollowStatus();
                        String str = strOptString;
                        Integer numValueOf = Integer.valueOf(followStatus2);
                        ConcurrentHashMap<String, Integer> concurrentHashMap = C0KTE.a;
                        Intrinsics.checkNotNull(str);
                        concurrentHashMap.put(C501110JeE.LIZ(str), numValueOf);
                        objectRef.element = null;
                    }
                });
                return;
            }
            return;
        }
        InterfaceC19319110bK interfaceC19319110bK2 = (InterfaceC19319110bK) objectRef.element;
        if (interfaceC19319110bK2 != null) {
            interfaceC19319110bK2.LJIIIZ(new InterfaceC19359610hr() { // from class: X.116M
                @Override // X.InterfaceC19359610hr
                public final void onFollowFail(Exception exc) {
                    InterfaceC19319110bK interfaceC19319110bK3 = objectRef.element;
                    if (interfaceC19319110bK3 != null) {
                        interfaceC19319110bK3.unBindView();
                    }
                    iReturn.onFailed(0, "fail");
                    objectRef.element = null;
                }

                @Override // X.InterfaceC19359610hr
                public final void onFollowSuccess(FollowStatus followStatus) {
                    InterfaceC19319110bK interfaceC19319110bK3 = objectRef.element;
                    if (interfaceC19319110bK3 != null) {
                        interfaceC19319110bK3.unBindView();
                    }
                    iReturn.onSuccess("success");
                    int followStatus2 = followStatus.getFollowStatus();
                    String str = strOptString;
                    Integer numValueOf = Integer.valueOf(followStatus2);
                    ConcurrentHashMap<String, Integer> concurrentHashMap = C0KTE.a;
                    Intrinsics.checkNotNull(str);
                    concurrentHashMap.put(C501110JeE.LIZ(str), numValueOf);
                    objectRef.element = null;
                }
            });
        }
        InterfaceC19319110bK interfaceC19319110bK3 = (InterfaceC19319110bK) objectRef.element;
        if (interfaceC19319110bK3 == null) {
            return;
        }
        C19358810hj c19358810hj = new C19358810hj();
        c19358810hj.LIZJ(strOptString);
        c19358810hj.LIZIZ(strOptString2);
        C19358710hi c19358710hi = c19358810hj.LIZ;
        c19358710hi.LIZJ = iOptInt;
        c19358710hi.LJI = "landpage_ad";
        c19358710hi.LJIIIIZZ = awemeLJIIJJI;
        c19358710hi.LJIIIZ = "landpage_ad";
        if (iOptInt2 != 0) {
            c19358710hi.LIZLLL = iOptInt2;
        }
        if (iOptInt3 != 0) {
            c19358710hi.LJ = iOptInt3;
        }
        if (iOptInt4 != -1) {
            c19358710hi.LJFF = iOptInt4;
        }
        if (iOptInt5 > 0) {
            c19358710hi.LJIJ = iOptInt5;
        }
        interfaceC19319110bK3.LJIIZILJ(c19358810hj.LIZ());
    }
}
