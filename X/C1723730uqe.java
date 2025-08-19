package X;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.im.abtest.IMWeakNetWorkOptExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.sdk.chat.menu.api.DynamicApi;
import com.ss.android.ugc.aweme.im.sdk.chat.menu.api.DynamicComponentInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.menu.api.DynamicComponentReq;
import com.ss.android.ugc.aweme.im.sdk.chat.menu.api.DynamicComponentResponse;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.pluspanel.ConfType;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.pluspanel.PlusPanelStruct;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.ServiceComponentConf;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.ServiceComponentSingleConf;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uqe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1723730uqe implements DefaultLifecycleObserver, ByteXGenericLifecycleObserver {
    public final InputPanelParams a;
    public final IMUser b;
    public final LifecycleOwner c;
    public Disposable d;

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onPause(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onResume(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onStop(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    public final C1730100v0v LIZJ() {
        return new C1730100v0v(C1723450uqC.LIZ().LJII(this.a.LIZ.getConversationId()), null, null, null, null, "MultiTypeInputNetConfig", null, null, null, null, this.a.LIZ, null, null, null, false, 63422);
    }

    public final void LJ(ServiceComponentConf serviceComponentConf) {
        if (serviceComponentConf != null) {
            serviceComponentConf.LJII(Long.valueOf(System.currentTimeMillis()));
        }
        C1729860v0X.LJII(serviceComponentConf, this.a.LIZ.getConversationId(), ConfType.PANEL_NEW.getType());
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onDestroy(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        if (this.d != null) {
            IMLog2.LJIIJ(IMModuleTag.CHAT_MENU, "onDestroy  dispose call ", null);
            Disposable disposable = this.d;
            if (disposable != null) {
                disposable.dispose();
            }
        }
    }

    public final DynamicComponentResponse LIZIZ(ServiceComponentConf serviceComponentConf, List<DynamicComponentReq> list) {
        int i;
        String conversationId;
        String singleChatFromSecUserId;
        if (this.a.LIZ.isSingleChat()) {
            singleChatFromSecUserId = this.a.LIZ.getSingleChatFromSecUserId();
            if (singleChatFromSecUserId == null) {
                singleChatFromSecUserId = "";
            }
            i = 1;
            conversationId = "";
        } else {
            i = 2;
            conversationId = this.a.LIZ.getConversationId();
            singleChatFromSecUserId = "";
        }
        if (this.a.LIZ.isSingleChat() && Intrinsics.areEqual(singleChatFromSecUserId, "")) {
            return null;
        }
        DynamicApi.LIZ.getClass();
        ListenableFuture<DynamicComponentResponse> dynamicInfo = DynamicApi.Companion.LIZ().getDynamicInfo(serviceComponentConf.LJFF(), GsonUtil.toJson(list), null, i, conversationId, singleChatFromSecUserId);
        if (dynamicInfo == null) {
            return null;
        }
        return dynamicInfo.get();
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Failed to find switch 'out' block (already processed)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.calcSwitchOut(SwitchRegionMaker.java:200)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:61)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:112)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:101)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:124)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [X.0uoH] */
    /* JADX WARN: Type inference failed for: r1v11, types: [X.0unp] */
    /* JADX WARN: Type inference failed for: r1v12, types: [X.0MiX] */
    /* JADX WARN: Type inference failed for: r1v13, types: [X.0MiW] */
    /* JADX WARN: Type inference failed for: r1v14, types: [X.0ui7, X.0unw] */
    /* JADX WARN: Type inference failed for: r1v15, types: [X.0unq] */
    /* JADX WARN: Type inference failed for: r1v17, types: [X.16aK] */
    /* JADX WARN: Type inference failed for: r1v19, types: [com.ss.android.ugc.aweme.im.sdk.chat.input.panel.channel.IMFeedLiveChannel] */
    /* JADX WARN: Type inference failed for: r1v20, types: [com.ss.android.ugc.aweme.im.sdk.chat.input.panel.channel.EnterpriseMarketingToolsChannel] */
    /* JADX WARN: Type inference failed for: r1v21, types: [X.0uqk] */
    /* JADX WARN: Type inference failed for: r1v23, types: [com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.channel.ChatCallSelectBottomChannel] */
    /* JADX WARN: Type inference failed for: r1v25, types: [X.0uol] */
    /* JADX WARN: Type inference failed for: r1v27, types: [X.0uoh] */
    /* JADX WARN: Type inference failed for: r1v29, types: [X.0uoc] */
    /* JADX WARN: Type inference failed for: r1v30, types: [X.0unZ] */
    /* JADX WARN: Type inference failed for: r1v31, types: [X.0uoF] */
    /* JADX WARN: Type inference failed for: r1v32, types: [X.0uoD] */
    /* JADX WARN: Type inference failed for: r1v33, types: [X.0uoK] */
    /* JADX WARN: Type inference failed for: r1v34, types: [X.0uqy] */
    /* JADX WARN: Type inference failed for: r1v35, types: [X.0uqj] */
    /* JADX WARN: Type inference failed for: r1v36, types: [X.0uqi] */
    /* JADX WARN: Type inference failed for: r1v37, types: [X.0v5P] */
    /* JADX WARN: Type inference failed for: r1v38, types: [X.0ui7, X.0uoY] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [X.0uoB] */
    /* JADX WARN: Type inference failed for: r1v6, types: [X.0upL] */
    /* JADX WARN: Type inference failed for: r1v7, types: [X.0uqf] */
    /* JADX WARN: Type inference failed for: r1v8, types: [com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.channel.SendFileChannel] */
    /* JADX WARN: Type inference failed for: r1v9, types: [X.0uqr] */
    public final java.util.List<X.AbstractC1722200uoB> LIZ(com.ss.android.ugc.aweme.im.sdk.chat.strategy.ServiceComponentConf r14, com.ss.android.ugc.aweme.im.service.model.IMUser r15) {
        /*
            Method dump skipped, instructions count: 1454
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1723730uqe.LIZ(com.ss.android.ugc.aweme.im.sdk.chat.strategy.ServiceComponentConf, com.ss.android.ugc.aweme.im.service.model.IMUser):java.util.List");
    }

    public C1723730uqe(InputPanelParams params, IMUser iMUser, LifecycleOwner lifecycleOwner) {
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(params, "params");
        this.a = params;
        this.b = iMUser;
        this.c = lifecycleOwner;
        if (IMWeakNetWorkOptExp.LIZ(1) && lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
    }

    public final void LIZLLL(ServiceComponentConf serviceComponentConf, List<ServiceComponentSingleConf> list, List<ServiceComponentSingleConf> list2) {
        PlusPanelStruct panelItem;
        if (list != null && !list.isEmpty()) {
            try {
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                for (ServiceComponentSingleConf serviceComponentSingleConf : list) {
                    DynamicComponentReq dynamicComponentReq = new DynamicComponentReq();
                    dynamicComponentReq.setComponentId(serviceComponentSingleConf.LIZLLL());
                    dynamicComponentReq.setComponentGroup(serviceComponentSingleConf.LIZJ());
                    arrayList.add(dynamicComponentReq);
                }
                DynamicComponentResponse dynamicComponentResponseLIZIZ = LIZIZ(serviceComponentConf, CollectionsKt___CollectionsKt.toList(arrayList));
                if (dynamicComponentResponseLIZIZ != null) {
                    Map<String, DynamicComponentInfo> mapLJJLIIIJLJLI = dynamicComponentResponseLIZIZ.LJJLIIIJLJLI();
                    if (dynamicComponentResponseLIZIZ.status_code == 0 && mapLJJLIIIJLJLI != null && !mapLJJLIIIJLJLI.isEmpty()) {
                        for (ServiceComponentSingleConf serviceComponentSingleConf2 : list) {
                            if (mapLJJLIIIJLJLI.containsKey(serviceComponentSingleConf2.LIZLLL())) {
                                DynamicComponentInfo dynamicComponentInfo = mapLJJLIIIJLJLI.get(serviceComponentSingleConf2.LIZLLL());
                                if (dynamicComponentInfo != null) {
                                    panelItem = dynamicComponentInfo.getPanelItem();
                                } else {
                                    panelItem = null;
                                }
                                serviceComponentSingleConf2.LJIIJJI(panelItem);
                                if (list2 != null) {
                                    list2.add(serviceComponentSingleConf2);
                                }
                            }
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.inp.pa.MultiTypeInputNetConfig", "replaceDynamicConfig", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJI(e, false, false, 14);
            }
        }
    }
}
