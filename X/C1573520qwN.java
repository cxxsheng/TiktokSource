package X;

import Y.AObjectS168S0100000_31;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.android.loki_api.component.IComponentView;
import com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle;
import com.bytedance.ies.android.loki_api.event.ILokiBus;
import com.bytedance.ies.android.loki_api.model.LokiComponentData;
import com.bytedance.ies.android.loki_api.model.LokiLayoutParams;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.commercialize.feed.loki.LokiDataServiceImpl;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qwN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1573520qwN extends BaseProfilePageDelegate {
    public C191Z LIZJ;
    public boolean LIZLLL;
    public final Aweme LJ;
    public final String LJFF;
    public FrameLayout LJI;
    public boolean LJII;
    public final AObjectS168S0100000_31 LJIIIIZZ;
    public final C1573540qwP LJIIIZ;
    public final C1573530qwO LJIIJ;

    @Override // com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate
    public final void LJIILIIL() {
        C556160Lkp.LIZ.LJJIII(this.LJIIIIZZ);
    }

    @Override // com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate
    public final void LIZLLL() {
        C191Z c191z = this.LIZJ;
        if (c191z != null) {
            c191z.release();
        }
        this.LIZJ = null;
        C556160Lkp.LIZ.LIZIZ(this.LJIIIIZZ);
    }

    @Override // com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate
    public final void LJ() {
        C191Z c191z = this.LIZJ;
        if (c191z != null) {
            c191z.release();
        }
        this.LIZJ = null;
        C556160Lkp.LIZ.LIZIZ(this.LJIIIIZZ);
    }

    @Override // com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate
    public final void LJIIIZ() {
        this.LJII = true;
        if (!this.LIZLLL) {
            this.LIZLLL = C1565870qk2.LIZ();
        }
        LJIILLIIL();
        AdLogService.LJI().onAdEventWithRefer("landing_ad", "debug_othershow_try", AwemeRawAdExtensions.LIZIZ(this.LJ), "poster").LJIIIZ();
        C191Z c191z = this.LIZJ;
        if (c191z != null) {
            c191z.render();
        }
    }

    public final void LJIILLIIL() {
        if (this.LIZJ != null) {
            return;
        }
        LokiComponentData lokiComponentData = new LokiComponentData();
        lokiComponentData.setTemplateUrl(this.LJFF);
        lokiComponentData.setLayout(new LokiLayoutParams("", null, null, Boolean.TRUE, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, "", null, null));
        lokiComponentData.setBusinessData(null);
        C1574930qye c1574930qye = new C1574930qye(CollectionsKt__CollectionsKt.mutableListOf(GsonProtectorUtils.toJson(GsonProvider.CC.get().getGson(), lokiComponentData)), new C1565490qjQ(C1565550qjW.LIZ(), 2));
        C1567810qnA c1567810qnALIZ = LokiDataServiceImpl.LIZIZ().LIZ();
        c1567810qnALIZ.LJII(this.LIZ.LIZ);
        c1567810qnALIZ.LJI(this.LJ);
        Map<String, Class<? extends InterfaceC1519340pWz>> mapU1 = LokiDataServiceImpl.LIZIZ().u1();
        C1574840qyV c1574840qyV = new C1574840qyV(this.LIZ.LIZ, c1574930qye, new C1574470qxu((Map) null, 3), null);
        c1574840qyV.LIZIZ = new C1525440pgp(mapU1, c1567810qnALIZ, null, 4);
        c1574840qyV.LIZLLL = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("loki_scene", "landing_page"));
        c1574840qyV.LJ = this.LJIIJ;
        C191Z c191zLIZJ = C1565470qjO.LIZJ(c1574840qyV);
        this.LIZJ = c191zLIZJ;
        c1567810qnALIZ.LJIIIZ(c191zLIZJ.LIZ());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.0qwO] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0qwP] */
    public C1573520qwN(final C1569680qqB delegateModel) {
        String qponLandLabelUrlV2;
        super(delegateModel);
        Intrinsics.checkNotNullParameter(delegateModel, "delegateModel");
        this.LJII = true;
        this.LJIIIIZZ = new AObjectS168S0100000_31(this, 9);
        this.LJIIIZ = new C04GD() { // from class: X.0qwP
            @Override // X.C04GD
            public final void onScroll(int i) throws JSONException {
                ILokiBus iLokiBusLIZ;
                ILokiBus iLokiBusLIZ2;
                if (i != 1) {
                    if (i == 2) {
                        C1573520qwN c1573520qwN = this.LIZ;
                        if (c1573520qwN.LJII) {
                            C191Z c191z = c1573520qwN.LIZJ;
                            if (c191z != null && (iLokiBusLIZ2 = c191z.LIZ()) != null) {
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("expand", false);
                                iLokiBusLIZ2.LJ("qponLandingCardStatus", jSONObject);
                            }
                            this.LIZ.LJII = false;
                            return;
                        }
                        return;
                    }
                    return;
                }
                C1573520qwN c1573520qwN2 = this.LIZ;
                if (c1573520qwN2.LJII) {
                    return;
                }
                C191Z c191z2 = c1573520qwN2.LIZJ;
                if (c191z2 != null && (iLokiBusLIZ = c191z2.LIZ()) != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("expand", true);
                    iLokiBusLIZ.LJ("qponLandingCardStatus", jSONObject2);
                }
                this.LIZ.LJII = true;
            }
        };
        Aweme awemeLJIIJJI = AwemeService.LJIJI().LJIIJJI(String.valueOf(delegateModel.LIZIZ.getLong("ad_id")));
        this.LJ = awemeLJIIJJI;
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJIIJJI);
        if (awemeRawAdLIZIZ != null) {
            qponLandLabelUrlV2 = awemeRawAdLIZIZ.getQponLandLabelUrlV2();
        } else {
            qponLandLabelUrlV2 = null;
        }
        this.LJFF = qponLandLabelUrlV2;
        this.LJIIJ = new ILokiComponentLifeCycle() { // from class: X.0qwO
            @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
            public final void LIZIZ(InterfaceC21510018zv lokiComponent) {
                Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
            }

            @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
            public final void LIZJ(InterfaceC21510018zv lokiComponent) {
                Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
            }

            @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
            public final void LIZLLL(InterfaceC21510018zv lokiComponent) {
                Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
            }

            @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
            public final void LJ(InterfaceC21510018zv lokiComponent) {
                Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
            }

            @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
            public final void onLoadTemplateFinish(InterfaceC21510018zv lokiComponent) {
                Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
            }

            @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
            public final void onPageStart(InterfaceC21510018zv lokiComponent) {
                Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
            }

            @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
            public final void onStartLoadTemplate(InterfaceC21510018zv lokiComponent) {
                Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
            }

            @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
            public final void LIZ(InterfaceC21510018zv lokiComponent) {
                Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                delegateModel.LJFF.run();
            }

            @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
            public final void LJFF(InterfaceC21510018zv lokiComponent) {
                Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                delegateModel.LJFF.run();
            }

            @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
            public final void onRenderSuccess(InterfaceC21510018zv lokiComponent) throws JSONException {
                ViewParent parent;
                ILokiBus iLokiBusLIZ;
                Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                IComponentView iComponentViewLJIIJ = lokiComponent.LJIIJ();
                if (iComponentViewLJIIJ == null) {
                    return;
                }
                View viewRealView = iComponentViewLJIIJ.realView();
                if (delegateModel.LJI) {
                    FrameLayout frameLayout = this.LIZ.LJI;
                    if (frameLayout != null) {
                        frameLayout.addView(viewRealView);
                    }
                } else {
                    FrameLayout frameLayout2 = this.LIZ.LJI;
                    if (frameLayout2 != null) {
                        parent = frameLayout2.getParent();
                    } else {
                        parent = null;
                    }
                    if (parent instanceof ViewGroup) {
                        ((ViewGroup) parent).addView(viewRealView);
                    }
                }
                C191Z c191z = this.LIZ.LIZJ;
                if (c191z != null && (iLokiBusLIZ = c191z.LIZ()) != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("expand", true);
                    iLokiBusLIZ.LJ("qponLandingCardStatus", jSONObject);
                }
            }

            @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
            public final void onStartLoad(InterfaceC21510018zv lokiComponent) {
                String webTitle;
                Map<String, Object> qponLandingExtra;
                String openUrl;
                String schemaName;
                Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                FrameLayout frameLayout = this.LIZ.LJI;
                if (frameLayout != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
                }
                C1569680qqB c1569680qqB = delegateModel;
                if (c1569680qqB == null) {
                    return;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (CommonAdDataBaseUtils.LJJLIIIJ(this.LIZ.LJ)) {
                    linkedHashMap.put("is_real_user", 1);
                }
                AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(this.LIZ.LJ);
                if (awemeRawAdLIZIZ2 == null || (webTitle = awemeRawAdLIZIZ2.getWebTitle()) == null) {
                    webTitle = "";
                }
                linkedHashMap.put(MiPushMessage.KEY_TITLE, webTitle);
                AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(this.LIZ.LJ);
                if (awemeRawAdLIZIZ3 != null && (openUrl = awemeRawAdLIZIZ3.getOpenUrl()) != null) {
                    C1573520qwN c1573520qwN = this.LIZ;
                    linkedHashMap.put("open_url", openUrl);
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.setData(Uri.parse(openUrl));
                    linkedHashMap.put("is_installed", Integer.valueOf(ToolUtils.isInstalledApp(c1569680qqB.LIZ, intent) ? 1 : 0));
                    AwemeRawAd awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(c1573520qwN.LJ);
                    if (awemeRawAdLIZIZ4 != null && (schemaName = awemeRawAdLIZIZ4.getSchemaName()) != null) {
                        linkedHashMap.put("app_name", schemaName);
                    }
                }
                AwemeRawAd awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(this.LIZ.LJ);
                if (awemeRawAdLIZIZ5 != null && (qponLandingExtra = awemeRawAdLIZIZ5.getQponLandingExtra()) != null) {
                    linkedHashMap.put("qpon_landing_extra", qponLandingExtra);
                }
                lokiComponent.setGlobalProps(linkedHashMap);
            }

            @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
            public final void LJII(InterfaceC21510018zv lokiComponent, JSONObject extra) {
                Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                Intrinsics.checkNotNullParameter(extra, "extra");
            }

            @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
            public final void LJI(InterfaceC21510018zv lokiComponent, C1673790tY6 error) {
                Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                Intrinsics.checkNotNullParameter(error, "error");
                AdLogService.LJI().onAdEventWithRefer("landing_ad", "debug_othershow_fail", AwemeRawAdExtensions.LIZIZ(this.LIZ.LJ), "poster").LJIIIZ();
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00dc  */
    @Override // com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL(android.view.View r9) {
        /*
            r8 = this;
            X.0qqB r1 = r8.LIZ
            android.app.Activity r3 = r1.LIZ
            boolean r0 = r1.LJI
            r2 = 0
            r4 = 0
            if (r0 == 0) goto L97
            kotlin.jvm.functions.Function0<android.view.ViewGroup> r0 = r1.LIZJ
            java.lang.Object r7 = r0.invoke()
            android.view.ViewGroup r7 = (android.view.ViewGroup) r7
        L12:
            X.0qqB r0 = r8.LIZ
            kotlin.jvm.functions.Function0<android.view.ViewGroup> r0 = r0.LIZJ
            java.lang.Object r4 = r0.invoke()
            android.view.ViewGroup r4 = (android.view.ViewGroup) r4
            X.0qqB r1 = r8.LIZ
            boolean r0 = r1.LJI
            if (r0 == 0) goto L52
            boolean r0 = r4 instanceof com.ss.android.ugc.aweme.ad.container.api.view.QponAdvancedFrameLayout
            if (r0 == 0) goto L2d
            com.ss.android.ugc.aweme.ad.container.api.view.QponAdvancedFrameLayout r4 = (com.ss.android.ugc.aweme.ad.container.api.view.QponAdvancedFrameLayout) r4
            X.0qwP r0 = r8.LJIIIZ
            r4.setOnScrollListener(r0)
        L2d:
            if (r7 == 0) goto L4e
            android.widget.FrameLayout r0 = r8.LJI
            if (r0 == 0) goto L44
            android.view.ViewParent r1 = r0.getParent()
            boolean r0 = r1 instanceof android.view.ViewGroup
            if (r0 == 0) goto L44
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            if (r1 == 0) goto L44
            android.widget.FrameLayout r0 = r8.LJI
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(r1, r0)
        L44:
            android.widget.FrameLayout r0 = new android.widget.FrameLayout
            r0.<init>(r3)
            r8.LJI = r0
            r7.addView(r0)
        L4e:
            r8.LJIILLIIL()
            return
        L52:
            if (r4 == 0) goto L2d
            X.0qPS r1 = r1.LJIIIZ
            r0 = 2131399026(0x7f0a9172, float:1.8418866E38)
            if (r1 == 0) goto L61
            android.view.ViewGroup r6 = r1.LIZJ()
            if (r6 != 0) goto L65
        L61:
            android.view.View r6 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r4, r0)
        L65:
            r6.setId(r0)
            java.lang.String r0 = "com.ss.android.ugc.aweme.ad.container.profile.delegate.QponAdvancedProfilePageDelegate.handleScrollListener()"
            com.bytedance.timon.scenecontext.util.SceneContextHookUtil.setViewInvokePoint(r6, r0)
            android.view.ViewParent r5 = r6.getParent()
            boolean r0 = r5 instanceof android.view.ViewGroup
            if (r0 == 0) goto L2d
            android.view.ViewGroup r5 = (android.view.ViewGroup) r5
            if (r5 == 0) goto L2d
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(r5, r6)
            com.ss.android.ugc.aweme.ad.container.api.view.QponAdvancedFrameLayout r4 = new com.ss.android.ugc.aweme.ad.container.api.view.QponAdvancedFrameLayout
            X.0qqB r0 = r8.LIZ
            android.app.Activity r0 = r0.LIZ
            r4.<init>(r0)
            X.0qwP r0 = r8.LJIIIZ
            r4.setOnScrollListener(r0)
            android.view.ViewGroup$LayoutParams r1 = new android.view.ViewGroup$LayoutParams
            r0 = -1
            r1.<init>(r0, r0)
            r5.addView(r4, r2, r1)
            r4.addView(r6)
            goto L2d
        L97:
            X.0qpv r0 = r1.LIZLLL
            if (r0 == 0) goto Lc2
            int r0 = r0.LIZLLL
            if (r0 <= 0) goto Lc2
            X.0qqB r0 = r8.LIZ
            X.0qPS r0 = r0.LJIIIZ
            if (r0 == 0) goto Lab
            android.view.ViewGroup r7 = r0.getBulletContainer()
            if (r7 != 0) goto L12
        Lab:
            X.0qqB r0 = r8.LIZ
            kotlin.jvm.functions.Function0<android.view.ViewGroup> r0 = r0.LIZJ
            java.lang.Object r1 = r0.invoke()
            android.view.View r1 = (android.view.View) r1
            if (r1 == 0) goto Ldc
            r0 = 2131399018(0x7f0a916a, float:1.841885E38)
            android.view.View r7 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            android.view.ViewGroup r7 = (android.view.ViewGroup) r7
            goto L12
        Lc2:
            X.0qqB r0 = r8.LIZ
            kotlin.jvm.functions.Function0<android.view.ViewGroup> r0 = r0.LIZJ
            java.lang.Object r0 = r0.invoke()
            android.view.View r0 = (android.view.View) r0
            if (r0 == 0) goto Lda
            android.view.ViewParent r7 = r0.getParent()
        Ld2:
            boolean r0 = r7 instanceof android.view.ViewGroup
            if (r0 == 0) goto Ldc
            android.view.ViewGroup r7 = (android.view.ViewGroup) r7
            goto L12
        Lda:
            r7 = r4
            goto Ld2
        Ldc:
            r7 = r4
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1573520qwN.LJIILL(android.view.View):void");
    }
}
