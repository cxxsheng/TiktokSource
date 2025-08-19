package X;

import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.IBulletPerfClient;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.redirect.api.IAnnieXRedirectProcessor;
import com.bytedance.ies.hunter.ability.IHunterAbility;
import com.bytedance.ies.hunter.base.HunterContainerView;
import com.bytedance.ies.hunter.base.HunterContext;
import com.bytedance.ies.hunter.base.IHunterUri;
import com.bytedance.ies.hunter.data.HunterConfig;
import com.bytedance.ies.hunter.data.HunterDynamicData;
import com.bytedance.ies.hunter.model.HunterBindParams;
import com.bytedance.ies.hunter.model.HunterCreateViewParams;
import com.bytedance.ies.hunter.model.HunterLoadParams;
import com.bytedance.ies.hunter.model.HunterProcessParams;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.ugc.aweme.LynxCardStruct;
import java.util.HashMap;
import java.util.List;
import kotlin.Deprecated;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0tbE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1675730tbE extends C818380Vwn {

    /* renamed from: m, reason: collision with root package name */
    public FrameLayout f3631m;
    public HunterContainerView n;
    public long p;
    public final String o = "forward_lynx_load";
    public final C1675700tbB q = new C1328490kZA() { // from class: X.0tbB
        public final HashMap<String, Object> LJJJJLL(Aweme aweme, String str) {
            String aid;
            int i;
            Aweme aweme2;
            Aweme aweme3;
            String aid2 = aweme.getAid();
            VideoItemParams videoItemParams = this.LIZ.videoItemParams;
            if (videoItemParams != null && (aweme3 = videoItemParams.getAweme()) != null) {
                aid = aweme3.getAid();
            } else {
                aid = null;
            }
            if (!Intrinsics.areEqual(aid2, aid) || !C1093580eSH.LIZIZ.LIZIZ().LJIIIIZZ(aweme, str)) {
                return null;
            }
            VideoItemParams videoItemParams2 = this.LIZ.videoItemParams;
            if (videoItemParams2 != null && (aweme2 = videoItemParams2.getAweme()) != null) {
                i = aweme2.isNewShare;
            } else {
                i = 0;
            }
            return MapsKt__MapsKt.hashMapOf(TuplesKt.to("is_share_use_lynx", ProfileManager.VERSION), TuplesKt.to("is_new_share", String.valueOf(i)));
        }

        @Override // X.C1328490kZA
        public final HashMap LJJJJL(Aweme aweme, String key, String str) {
            Intrinsics.checkNotNullParameter(key, "key");
            return LJJJJLL(aweme, str);
        }

        @Override // X.C1328490kZA
        public final HashMap LJJJJLI(Aweme aweme, String key, String str) {
            Intrinsics.checkNotNullParameter(key, "key");
            return LJJJJLL(aweme, str);
        }
    };

    @Override // X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        Fragment fragment;
        super.onUnBind();
        HunterContainerView hunterContainerView = this.n;
        if (hunterContainerView != null) {
            hunterContainerView.destroy();
        }
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null && (fragment = videoItemParams.fragment) != null) {
            C1328480kZ9.LIZ(fragment).LIZLLL(C1328490kZA.class, this.q);
        }
    }

    public final EventMapBuilder V(Boolean bool) {
        String aid;
        String string;
        Aweme aweme;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, "bg");
        eventMapBuilderNewBuilder.appendParam("duration", System.currentTimeMillis() - this.p);
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams == null || (aweme = videoItemParams.getAweme()) == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("aid", aid);
        if (bool != null) {
            string = bool.toString();
        } else {
            string = null;
        }
        eventMapBuilderNewBuilder.appendParamIfNotNull("success", string);
        return eventMapBuilderNewBuilder;
    }

    @Override // X.C818380Vwn
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        C1677660teL.LIZ("lynxbg", "initView");
        this.f3631m = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.jh8);
        if (!C233100oQ.LIZ()) {
            HunterContainerView hunterContainerView = (HunterContainerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.jh9);
            this.n = hunterContainerView;
            if (hunterContainerView != null) {
                hunterContainerView.setVisibility(0);
            }
        }
    }

    @Override // X.C818380Vwn
    public final void bind(VideoItemParams videoItemParams) {
        final Aweme aweme;
        String eventType;
        String aid;
        Fragment fragment;
        Application application;
        Context applicationContext = null;
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
            eventType = videoItemParams.getEventType();
        } else {
            aweme = null;
            eventType = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bind aid=");
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        C1677660teL.LIZ("lynxbg", StringBuilderCache.release(sb));
        C1677660teL.LIZ("lynxbg", "resetLynxBg");
        FrameLayout frameLayout = this.f3631m;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        HunterContainerView hunterContainerView = this.n;
        if (hunterContainerView != null) {
            hunterContainerView.setVisibility(8);
        }
        C1675690tbA c1675690tbA = C1675690tbA.LIZ;
        if (!c1675690tbA.LIZLLL(aweme, eventType)) {
            return;
        }
        String str = this.o;
        EventMapBuilder eventMapBuilderV = V(Boolean.TRUE);
        eventMapBuilderV.appendParam("sub_scene", "bind_data");
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderV.builder(), "com.ss.android.ugc.aweme.forward.feed.lynxbg.LynxBgPresenter", "com.ss.android.ugc.aweme.forward.feed.lynxbg.LynxBgPresenter", "mobBindData", "()V", "0");
        if (!C233100oQ.LIZ()) {
            C1677660teL.LIZ("lynxbg", "tryShowLynxBg");
            this.p = System.currentTimeMillis();
            FrameLayout frameLayout2 = this.f3631m;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(0);
            }
            HunterContainerView hunterContainerView2 = this.n;
            if (hunterContainerView2 != null) {
                hunterContainerView2.setVisibility(0);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("aweme://annie_redirect?entry=lynx_share_container&scene=feed_bg&default_schema=");
            C1093580eSH c1093580eSH = C1093580eSH.LIZIZ;
            String strLIZJ = c1093580eSH.LIZIZ().LIZJ();
            if (c1093580eSH.getCommonService().LIZIZ(aweme)) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(strLIZJ);
                sb3.append("&show_loading=false");
                strLIZJ = StringBuilderCache.release(sb3);
            }
            sb2.append(strLIZJ);
            String strRelease = StringBuilderCache.release(sb2);
            final long jCurrentTimeMillis = System.currentTimeMillis();
            Context context = this.a;
            if (context != null) {
                applicationContext = context.getApplicationContext();
            }
            if ((applicationContext instanceof Application) && (application = (Application) applicationContext) != null) {
                AnnieX.INSTANCE.getClass();
                AnnieX.LJFF(application).redirect(strRelease, new IAnnieXRedirectProcessor.RedirectCallback() { // from class: X.0tbG
                    @Override // com.bytedance.ies.bullet.redirect.api.IAnnieXRedirectProcessor.RedirectCallback
                    public final void onSuccess(String finalSchema) throws JSONException {
                        String aid2;
                        Integer numValueOf;
                        JSONObject jSONObject;
                        String str2;
                        LynxCardStruct lynxCardStruct;
                        Intrinsics.checkNotNullParameter(finalSchema, "finalSchema");
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("onSuccess aid=");
                        Aweme aweme2 = aweme;
                        if (aweme2 != null) {
                            aid2 = aweme2.getAid();
                        } else {
                            aid2 = null;
                        }
                        sb4.append(aid2);
                        sb4.append(" finalSchema=");
                        sb4.append(finalSchema);
                        sb4.append(" hash=");
                        HunterContainerView hunterContainerView3 = this.n;
                        if (hunterContainerView3 != null) {
                            numValueOf = Integer.valueOf(hunterContainerView3.hashCode());
                        } else {
                            numValueOf = null;
                        }
                        sb4.append(numValueOf);
                        C1677660teL.LIZ("lynxbg", StringBuilderCache.release(sb4));
                        this.X(null, true);
                        HunterContainerView hunterContainerView4 = this.n;
                        if (hunterContainerView4 != null) {
                            Uri uri = Uri.parse(finalSchema);
                            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                            C1675730tbE c1675730tbE = this;
                            Aweme aweme3 = aweme;
                            c1675730tbE.getClass();
                            try {
                                if (aweme3 == null || (lynxCardStruct = aweme3.lynxCardStruct) == null || (str2 = lynxCardStruct.lynxParams) == null) {
                                    str2 = "{}";
                                }
                                jSONObject = new JSONObject(str2);
                                if (C1093580eSH.LIZIZ.getCommonService().LIZIZ(aweme3)) {
                                    JSONObject jSONObject2 = new JSONObject();
                                    jSONObject2.put("start", "#212121");
                                    jSONObject2.put("end", "#212121");
                                    jSONObject.put("bg_color", jSONObject2);
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.for1.f.lyn75.lyn76", "grep10bgcol", "java/lang/Exception", ProfileManager.VERSION);
                                jSONObject = new JSONObject();
                            }
                            HunterDynamicData hunterDynamicData = new HunterDynamicData(null, jSONObject, null, null, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("final_schema", finalSchema)), null, null, null, 1005);
                            HunterConfig hunterConfig = new HunterConfig(null, null, null, null, false, null, null, NitaOptAB.OPEN_ALL);
                            final Aweme aweme4 = aweme;
                            final C1675730tbE c1675730tbE2 = this;
                            final long j = jCurrentTimeMillis;
                            hunterContainerView4.LIZ(uri, hunterDynamicData, hunterConfig, new IHunterAbility() { // from class: X.1FpL
                                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                                public final IAnnieXLifeCycle getAnnieXLifecycle() {
                                    return null;
                                }

                                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                                public final void onDestroy() {
                                    IHunterAbility.DefaultImpls.onDestroy(this);
                                }

                                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                                public final void onJSRuntimeReady() {
                                    IHunterAbility.DefaultImpls.onJSRuntimeReady(this);
                                }

                                @Override // com.bytedance.ies.hunter.ability.IHunterAbility
                                public final String getAbilityId() {
                                    return IHunterAbility.DefaultImpls.getAbilityId(this);
                                }

                                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                                public final IBulletLifeCycle getBulletLifecycle() {
                                    return IHunterAbility.DefaultImpls.getBulletLifecycle(this);
                                }

                                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                                public final IBulletPerfClient getBulletPerfClient() {
                                    return IHunterAbility.DefaultImpls.getBulletPerfClient(this);
                                }

                                @Override // com.bytedance.ies.hunter.ability.IHunterAbility
                                public final List<View> getChildViews() {
                                    return IHunterAbility.DefaultImpls.getChildViews(this);
                                }

                                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                                public final void onHunterBind(HunterContext hunterContext) {
                                    IHunterAbility.DefaultImpls.onHunterBind(this, hunterContext);
                                }

                                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                                public final void onHunterBindEnd(HunterBindParams hunterBindParams) {
                                    IHunterAbility.DefaultImpls.onHunterBindEnd(this, hunterBindParams);
                                }

                                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                                public final void onHunterBindStart(HunterBindParams hunterBindParams) {
                                    IHunterAbility.DefaultImpls.onHunterBindStart(this, hunterBindParams);
                                }

                                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                                public final void onHunterCreateViewEnd(HunterCreateViewParams hunterCreateViewParams) {
                                    IHunterAbility.DefaultImpls.onHunterCreateViewEnd(this, hunterCreateViewParams);
                                }

                                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                                public final void onHunterCreateViewStart(HunterCreateViewParams hunterCreateViewParams) {
                                    IHunterAbility.DefaultImpls.onHunterCreateViewStart(this, hunterCreateViewParams);
                                }

                                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                                public final void onHunterLoadEnd(HunterLoadParams hunterLoadParams) {
                                    IHunterAbility.DefaultImpls.onHunterLoadEnd(this, hunterLoadParams);
                                }

                                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                                public final void onHunterLoadStart(HunterLoadParams hunterLoadParams) {
                                    IHunterAbility.DefaultImpls.onHunterLoadStart(this, hunterLoadParams);
                                }

                                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                                @Deprecated(message = "废弃，不建议使用")
                                public final void onHunterProcessContextProviderFactory(ContextProviderFactory contextProviderFactory) {
                                    IHunterAbility.DefaultImpls.onHunterProcessContextProviderFactory(this, contextProviderFactory);
                                }

                                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                                public final void onHunterProcessEnd(HunterProcessParams hunterProcessParams) {
                                    IHunterAbility.DefaultImpls.onHunterProcessEnd(this, hunterProcessParams);
                                }

                                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                                public final void onHunterProcessStart(HunterProcessParams hunterProcessParams) {
                                    IHunterAbility.DefaultImpls.onHunterProcessStart(this, hunterProcessParams);
                                }

                                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                                public final void onHunterProcessTemplateData(LynxInitDataWrapper lynxInitDataWrapper) {
                                    IHunterAbility.DefaultImpls.onHunterProcessTemplateData(this, lynxInitDataWrapper);
                                }

                                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                                public final void onHunterProcessUri(IHunterUri iHunterUri) {
                                    IHunterAbility.DefaultImpls.onHunterProcessUri(this, iHunterUri);
                                }

                                @Override // com.bytedance.ies.hunter.ability.IHunterAbility
                                public final void processRawSchema(IHunterUri iHunterUri) {
                                    IHunterAbility.DefaultImpls.processRawSchema(this, iHunterUri);
                                }

                                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                                @Deprecated(message = "废弃，不建议使用")
                                public final void LLIZ(Bundle bundle) {
                                    Intrinsics.checkNotNullParameter(bundle, "bundle");
                                }

                                @Override // com.bytedance.ies.hunter.ability.IHunterAbility
                                public final boolean matchRules(HunterContext hunterContext) {
                                    return IHunterAbility.DefaultImpls.matchRules(this, hunterContext);
                                }

                                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                                public final void onLoadFail(Throwable th) {
                                    String aid3;
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append("onLoadFail aid=");
                                    Aweme aweme5 = aweme4;
                                    String message = null;
                                    if (aweme5 != null) {
                                        aid3 = aweme5.getAid();
                                    } else {
                                        aid3 = null;
                                    }
                                    sb5.append(aid3);
                                    sb5.append(" msg=");
                                    if (th != null) {
                                        message = th.getMessage();
                                    }
                                    sb5.append(message);
                                    C1677660teL.LIZ("lynxbg", StringBuilderCache.release(sb5));
                                    c1675730tbE2.W(j, false);
                                }

                                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                                public final void onLoadSuccess(String str3) {
                                    String aid3;
                                    IHunterAbility.DefaultImpls.onLoadSuccess(this, str3);
                                    c1675730tbE2.W(j, true);
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append("onLoadSuccess aid=");
                                    Aweme aweme5 = aweme4;
                                    if (aweme5 != null) {
                                        aid3 = aweme5.getAid();
                                    } else {
                                        aid3 = null;
                                    }
                                    sb5.append(aid3);
                                    sb5.append(" type=");
                                    sb5.append(str3);
                                    C1677660teL.LIZ("lynxbg", StringBuilderCache.release(sb5));
                                }
                            });
                        }
                    }

                    @Override // com.bytedance.ies.bullet.redirect.api.IAnnieXRedirectProcessor.RedirectCallback
                    public final void onFail(int i, String msg) {
                        String aid2;
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        this.X(Integer.valueOf(i), false);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("onFail aid=");
                        Aweme aweme2 = aweme;
                        if (aweme2 != null) {
                            aid2 = aweme2.getAid();
                        } else {
                            aid2 = null;
                        }
                        sb4.append(aid2);
                        sb4.append(" code=");
                        sb4.append(i);
                        sb4.append(" msg=");
                        sb4.append(msg);
                        C1677660teL.LIZ("lynxbg", StringBuilderCache.release(sb4));
                    }
                });
            }
        } else {
            FrameLayout frameLayout3 = this.f3631m;
            if (frameLayout3 != null) {
                Context context2 = frameLayout3.getContext();
                if (context2 == null) {
                    return;
                } else {
                    frameLayout3.addView(c1675690tbA.LJIIIZ(context2, aweme), new FrameLayout.LayoutParams(-1, -1));
                }
            }
        }
        VideoItemParams videoItemParams2 = this.videoItemParams;
        if (videoItemParams2 != null && (fragment = videoItemParams2.fragment) != null) {
            C1328480kZ9.LIZ(fragment).LIZIZ(C1328490kZA.class, this.q);
        }
    }

    public final void W(long j, boolean z) {
        String str = this.o;
        EventMapBuilder eventMapBuilderV = V(Boolean.valueOf(z));
        eventMapBuilderV.appendParam("sub_scene", TrackLoadSettingsAtom.TYPE);
        eventMapBuilderV.appendParam("tag", j);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderV.builder(), "com.ss.android.ugc.aweme.forward.feed.lynxbg.LynxBgPresenter", "com.ss.android.ugc.aweme.forward.feed.lynxbg.LynxBgPresenter", "mobLoadEnd", "(ZJ)V", "0");
    }

    public final void X(Integer num, boolean z) {
        String string;
        String str = this.o;
        EventMapBuilder eventMapBuilderV = V(Boolean.valueOf(z));
        eventMapBuilderV.appendParam("sub_scene", "redirect");
        if (num != null) {
            string = num.toString();
        } else {
            string = null;
        }
        eventMapBuilderV.appendParamIfNotNull("code", string);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderV.builder(), "com.ss.android.ugc.aweme.forward.feed.lynxbg.LynxBgPresenter", "com.ss.android.ugc.aweme.forward.feed.lynxbg.LynxBgPresenter", "mobRedirectEnd", "(ZLjava/lang/Integer;)V", "0");
    }
}
