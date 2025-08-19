package X;

import Y.ACListenerS87S0100000_51;
import Y.AConsumerS138S0100000_51;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILivePreviewBusinessBridge;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.live.anchor.LifeAnchorDynamicIconManager;
import com.bytedance.locallife.live.dsl.card.LiveLocalLifeCardDSLEngine;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gdm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2341111Gdm implements InterfaceC1618650s7A {
    public final Context LIZ;
    public final Bundle LIZIZ;
    public final String LIZJ;
    public final ILivePreviewBusinessBridge LIZLLL;
    public final C952480amh LJ;
    public InterfaceC2341091Gdk LJFF;
    public final List<View.OnClickListener> LJI;
    public Disposable LJII;

    @Override // X.InterfaceC1618650s7A
    public final View getView() {
        return this.LJ;
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x01eb A[PHI: r4
      0x01eb: PHI (r4v1 boolean) = (r4v0 boolean), (r4v0 boolean), (r4v3 boolean) binds: [B:69:0x01d6, B:71:0x01dc, B:76:0x01e9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0203 A[LOOP:0: B:82:0x01fd->B:84:0x0203, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ() {
        /*
            Method dump skipped, instructions count: 604
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2341111Gdm.LIZIZ():void");
    }

    @Override // X.InterfaceC1618650s7A
    public final void LIZ(View.OnClickListener onClickListener) {
        ((ArrayList) this.LJI).add(onClickListener);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v6, types: [X.1Gdg] */
    public C2341111Gdm(Context context, Bundle params, String uniqueKey, ILivePreviewBusinessBridge iLivePreviewBusinessBridge) {
        List listListOf;
        C2211441Ba7 c2211441Ba7LJIJ;
        C2211421Ba5 c2211421Ba5LIZ;
        String strLIZ;
        C2211441Ba7 c2211441Ba7LJIJ2;
        C2211421Ba5 c2211421Ba5LIZ2;
        String strLIZ2;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ;
        C2211421Ba5 c2211421Ba5LIZ3;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        this.LIZ = context;
        this.LIZIZ = params;
        this.LIZJ = uniqueKey;
        this.LIZLLL = iLivePreviewBusinessBridge;
        C952480amh c952480amh = new C952480amh(context);
        this.LJ = c952480amh;
        this.LJI = new ArrayList();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c952480amh, new ViewGroup.LayoutParams(-2, -2));
        C2343681Ghv c2343681GhvLJFF = C2342301Gfh.LJFF();
        C2211441Ba7 c2211441Ba7LJIJ3 = c2343681GhvLJFF != null ? c2343681GhvLJFF.LJIJ() : null;
        String str = "";
        String strLIZIZ = (c2211441Ba7LJIJ3 == null || (c2211421Ba5LIZ3 = c2211441Ba7LJIJ3.LIZ()) == null || (strLIZIZ = c2211421Ba5LIZ3.LIZIZ()) == null) ? "" : strLIZIZ;
        c952480amh.c.setImageRequest(ImageRequestBuilder.newBuilderWithResourceId(R.drawable.__res_0x7f083349).build());
        if (strLIZIZ.length() != 0) {
            SmartImageView smartImageView = c952480amh.c;
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(strLIZIZ);
            smartImageView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c952480amh, new ACListenerS87S0100000_51(this, 4));
        if (HostServiceUtilsKt.LJJIIZ().getEnterDebugEnable() && (liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(uniqueKey)) != null && !liveLocalLifeViewModelLIZ.l) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(c952480amh, new View.OnLongClickListener() { // from class: X.0QSl
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view);
                    }
                    OperateMonitor.onLongClick(view, ViewOnLongClickListenerC674880QSl.class.getName());
                    return LIZ(this, view);
                }

                public static boolean LIZ(ViewOnLongClickListenerC674880QSl viewOnLongClickListenerC674880QSl, View view) {
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ3 = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",3,");
                            sb.append(viewOnLongClickListenerC674880QSl.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ3);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.lo.l.an.LiveLocalLifeAnchorViewWebpDelegate$2", "com_bytedance_locallife_live_anchor_LiveLocalLifeAnchorViewWebpDelegate$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    viewOnLongClickListenerC674880QSl.getClass();
                    C16VP c16vpLJJIIZ = HostServiceUtilsKt.LJJIIZ();
                    C2341111Gdm c2341111Gdm = viewOnLongClickListenerC674880QSl.a;
                    c16vpLJJIIZ.showLiveLifeDebugDialogFragment(c2341111Gdm.LIZ, c2341111Gdm.LIZJ);
                    if (Boolean.TRUE != null) {
                        return true;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
        }
        c952480amh.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.1Gdn
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                ViewGroup viewGroup;
                Observable<Unit> observableObserveVHSelect;
                Observable observableLJ;
                Intrinsics.checkNotNullParameter(v, "v");
                ViewParent parent = v.getParent();
                Disposable disposableSubscribe = null;
                if (parent instanceof ViewGroup) {
                    viewGroup = (ViewGroup) parent;
                } else {
                    viewGroup = null;
                }
                if (viewGroup != null) {
                    viewGroup.setClipChildren(false);
                }
                LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C1511300pK1.LIZ(this.a.LIZJ);
                if (liveLocalLifeViewModelLIZ2 != null && liveLocalLifeViewModelLIZ2.l) {
                    Disposable disposable = this.a.LJII;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    C2341111Gdm c2341111Gdm = this.a;
                    ILivePreviewBusinessBridge iLivePreviewBusinessBridge2 = c2341111Gdm.LIZLLL;
                    if (iLivePreviewBusinessBridge2 != null && (observableObserveVHSelect = iLivePreviewBusinessBridge2.observeVHSelect()) != null && (observableLJ = RxUtilKt.LJ(observableObserveVHSelect)) != null) {
                        disposableSubscribe = observableLJ.subscribe(new AConsumerS138S0100000_51(this.a, 29));
                    }
                    c2341111Gdm.LJII = disposableSubscribe;
                    return;
                }
                this.a.LIZIZ();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                C2339791Gbe c2339791Gbe;
                LiveLocalLifeCardDSLEngine liveLocalLifeCardDSLEngine;
                Intrinsics.checkNotNullParameter(v, "v");
                InterfaceC2341091Gdk interfaceC2341091Gdk = this.a.LJFF;
                if (interfaceC2341091Gdk != null) {
                    interfaceC2341091Gdk.stop();
                }
                LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C1511300pK1.LIZ(this.a.LIZJ);
                if (liveLocalLifeViewModelLIZ2 != null) {
                    liveLocalLifeViewModelLIZ2.y = null;
                }
                LiveLocalLifeViewModel liveLocalLifeViewModelLIZ3 = C1511300pK1.LIZ(this.a.LIZJ);
                if (liveLocalLifeViewModelLIZ3 != null && (liveLocalLifeCardDSLEngine = liveLocalLifeViewModelLIZ3.f) != null) {
                    liveLocalLifeCardDSLEngine.LIZJ();
                }
                LiveLocalLifeViewModel liveLocalLifeViewModelLIZ4 = C1511300pK1.LIZ(this.a.LIZJ);
                if (liveLocalLifeViewModelLIZ4 != null && (c2339791Gbe = liveLocalLifeViewModelLIZ4.g) != null) {
                    c2339791Gbe.LIZJ();
                }
                Disposable disposable = this.a.LJII;
                if (disposable != null) {
                    disposable.dispose();
                }
                this.a.LJII = null;
            }
        });
        C2341171Gds c2341171Gds = new C2341171Gds(c952480amh);
        c2341171Gds.LIZ.setController(c2341171Gds);
        this.LJFF = c952480amh.getController();
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C1511300pK1.LIZ(uniqueKey);
        if (liveLocalLifeViewModelLIZ2 != null) {
            liveLocalLifeViewModelLIZ2.y = this.LJFF;
        }
        InterfaceC2341091Gdk interfaceC2341091Gdk = this.LJFF;
        if (interfaceC2341091Gdk != 0) {
            C2343681Ghv c2343681GhvLJFF2 = C2342301Gfh.LJFF();
            if (!TextUtils.isEmpty((c2343681GhvLJFF2 == null || (c2211441Ba7LJIJ2 = c2343681GhvLJFF2.LJIJ()) == null || (c2211421Ba5LIZ2 = c2211441Ba7LJIJ2.LIZ()) == null || (strLIZ2 = c2211421Ba5LIZ2.LIZ()) == null) ? "" : strLIZ2)) {
                C2343681Ghv c2343681GhvLJFF3 = C2342301Gfh.LJFF();
                if (c2343681GhvLJFF3 != null && (c2211441Ba7LJIJ = c2343681GhvLJFF3.LJIJ()) != null && (c2211421Ba5LIZ = c2211441Ba7LJIJ.LIZ()) != null && (strLIZ = c2211421Ba5LIZ.LIZ()) != null) {
                    str = strLIZ;
                }
                listListOf = CollectionsKt__CollectionsJVMKt.listOf(str);
            } else {
                listListOf = CollectionsKt__CollectionsJVMKt.listOf("https://p26-life-live.byteimg.com/tos-cn-i-vbpty2kpcb/live_icon_v1.webp~tplv-vbpty2kpcb-image.image");
            }
            interfaceC2341091Gdk.LIZIZ(new C541890L6y(listListOf, uniqueKey) { // from class: X.1Gdg
                public final String LIZIZ;

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.AbstractC541900L6z
                public final <T> T LIZ() {
                    List<String> list;
                    T t2;
                    LifeAnchorDynamicIconManager lifeAnchorDynamicIconManager;
                    C2343681Ghv c2343681GhvLJFF4;
                    List<String> listLIZIZ;
                    Map<String, C2341071Gdi> map;
                    String str2;
                    C2341071Gdi c2341071Gdi;
                    LiveLocalLifeViewModel liveLocalLifeViewModelLIZ3 = C1511300pK1.LIZ(this.LIZIZ);
                    if (liveLocalLifeViewModelLIZ3 != null && (lifeAnchorDynamicIconManager = (LifeAnchorDynamicIconManager) liveLocalLifeViewModelLIZ3.F.getValue()) != null && (c2343681GhvLJFF4 = C2342301Gfh.LJFF()) != null && c2343681GhvLJFF4.LIZLLL() != 1) {
                        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                        InterfaceC1912620zlJ interfaceC1912620zlJLJ = LiveLifeSaaSUtil.LJ();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("getDynamicIcon => ");
                        sb.append(jCurrentTimeMillis);
                        sb.append(", currRoomReqDynamicIconCount => ");
                        sb.append(lifeAnchorDynamicIconManager.LIZLLL);
                        interfaceC1912620zlJLJ.d("LifeAnchorDynamicIconManager", StringBuilderCache.release(sb));
                        if (lifeAnchorDynamicIconManager.LIZLLL == 0) {
                            lifeAnchorDynamicIconManager.LIZLLL = 1;
                        } else {
                            C406050FpI c406050FpI = lifeAnchorDynamicIconManager.LIZIZ;
                            Iterator it = ((ArrayList) lifeAnchorDynamicIconManager.LIZ).iterator();
                            C1484910odS c1484910odSLIZIZ = null;
                            while (it.hasNext()) {
                                C2341131Gdo c2341131Gdo = (C2341131Gdo) it.next();
                                String strLIZ3 = c2341131Gdo.LIZ();
                                C2341151Gdq c2341151GdqLIZJ = c2341131Gdo.LIZJ();
                                if (strLIZ3 != null && c2341151GdqLIZJ != null && c406050FpI != null && (map = c406050FpI.LIZ) != null) {
                                    C2341071Gdi c2341071Gdi2 = map.get(strLIZ3);
                                    if (c2341071Gdi2 == null) {
                                        str2 = strLIZ3;
                                        c2341071Gdi2 = new C2341071Gdi(strLIZ3, 0L, 0L, 0, 0);
                                        c2341071Gdi2.LJFF(lifeAnchorDynamicIconManager.LIZ(c2341151GdqLIZJ));
                                        map.put(str2, c2341071Gdi2);
                                    } else {
                                        str2 = strLIZ3;
                                    }
                                    C2341071Gdi c2341071Gdi3 = c2341071Gdi2;
                                    if (c2341071Gdi3 == null) {
                                        continue;
                                    } else {
                                        if (c2341071Gdi3.LIZIZ() < jCurrentTimeMillis) {
                                            c2341071Gdi3.LJFF(lifeAnchorDynamicIconManager.LIZ(c2341151GdqLIZJ));
                                            c2341071Gdi3.LJII(0);
                                            c2341071Gdi3.LJI(0);
                                            c2341071Gdi3.LJ(0L);
                                        }
                                        if (c2341071Gdi3.LIZLLL() < c2341151GdqLIZJ.LIZJ() && c2341071Gdi3.LIZ() < jCurrentTimeMillis) {
                                            InterfaceC1912620zlJ interfaceC1912620zlJLJ2 = LiveLifeSaaSUtil.LJ();
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("maybe atmosphereKey => ");
                                            sb2.append(str2);
                                            sb2.append(", {");
                                            sb2.append(lifeAnchorDynamicIconManager.LIZJ);
                                            sb2.append(", ");
                                            sb2.append(str2);
                                            sb2.append('}');
                                            interfaceC1912620zlJLJ2.d("LifeAnchorDynamicIconManager", StringBuilderCache.release(sb2));
                                            if (!TextUtils.equals(lifeAnchorDynamicIconManager.LIZJ, str2)) {
                                                String str3 = lifeAnchorDynamicIconManager.LIZJ;
                                                if (str3 != null && str3.length() != 0 && (c2341071Gdi = c406050FpI.LIZ.get(lifeAnchorDynamicIconManager.LIZJ)) != null && c2341071Gdi.LIZJ() > c2341071Gdi.LIZLLL()) {
                                                    c2341071Gdi.LJII(c2341071Gdi.LIZJ());
                                                }
                                                lifeAnchorDynamicIconManager.LIZJ = str2;
                                                c2341071Gdi3.LJI(c2341071Gdi3.LIZLLL() + 1);
                                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                                String strLIZ4 = c2341131Gdo.LIZ();
                                                if (strLIZ4 == null) {
                                                    strLIZ4 = "";
                                                }
                                                linkedHashMap.put("coupon_notice_type", strLIZ4);
                                                Map<String, String> mapLIZLLL = c2341131Gdo.LIZLLL();
                                                if (mapLIZLLL != null) {
                                                    linkedHashMap.putAll(mapLIZLLL);
                                                }
                                                C2340411Gce.LIZ("live_life_icon_notice_show", linkedHashMap, false);
                                                InterfaceC1912620zlJ interfaceC1912620zlJLJ3 = LiveLifeSaaSUtil.LJ();
                                                StringBuilder sb3 = StringBuilderCache.get();
                                                sb3.append("currAtmosphereType => ");
                                                sb3.append(lifeAnchorDynamicIconManager.LIZJ);
                                                sb3.append(", totalPlayedTimes => ");
                                                sb3.append(c2341071Gdi3.LIZLLL());
                                                interfaceC1912620zlJLJ3.d("LifeAnchorDynamicIconManager", StringBuilderCache.release(sb3));
                                            }
                                            c1484910odSLIZIZ = c2341131Gdo.LIZIZ();
                                            if (c1484910odSLIZIZ != null) {
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                            lifeAnchorDynamicIconManager.LIZIZ = c406050FpI;
                            LifeAnchorDynamicIconManager.LIZIZ(c406050FpI);
                            if (c1484910odSLIZIZ != null && (listLIZIZ = c1484910odSLIZIZ.LIZIZ()) != null && !listLIZIZ.isEmpty()) {
                                T t3 = (T) C541890L6y.LIZIZ(listLIZIZ);
                                if (t3 != null) {
                                    return t3;
                                }
                            }
                        }
                        list = this.LIZ;
                        if (list == null) {
                        }
                    } else {
                        list = this.LIZ;
                        if (list == null && (t2 = (T) C541890L6y.LIZIZ(list)) != null) {
                            return t2;
                        }
                    }
                    return null;
                }

                {
                    Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
                    this.LIZIZ = uniqueKey;
                }
            });
        }
    }
}
