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
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.ugc.aweme.LynxCardStruct;
import java.util.HashMap;
import java.util.List;
import kotlin.Deprecated;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0tbF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1675740tbF extends AbstractC1078480e3v {
    public FrameLayout n;
    public HunterContainerView o;
    public long q;
    public final String p = "forward_lynx_load";
    public final C1675710tbC r = new C1328490kZA() { // from class: X.0tbC
        public final HashMap<String, Object> LJJJJLL(Aweme aweme, String str) {
            String aid;
            int i;
            String aid2 = aweme.getAid();
            Aweme aweme2 = this.LIZ.g.c;
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            if (!Intrinsics.areEqual(aid2, aid) || !C1093580eSH.LIZIZ.LIZIZ().LJIIIIZZ(aweme, str)) {
                return null;
            }
            Aweme aweme3 = this.LIZ.g.c;
            if (aweme3 != null) {
                i = aweme3.isNewShare;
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

    @Override // X.AbstractC1078480e3v
    public final void unBind() {
        HunterContainerView hunterContainerView = this.o;
        if (hunterContainerView != null) {
            hunterContainerView.destroy();
        }
        Fragment fragment = this.g.e;
        if (fragment != null) {
            C1328480kZ9.LIZ(fragment).LIZLLL(C1328490kZA.class, this.r);
        }
    }

    public final EventMapBuilder X(Boolean bool) {
        String aid;
        String string;
        Aweme aweme;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, "bg");
        eventMapBuilderNewBuilder.appendParam("duration", System.currentTimeMillis() - this.q);
        C1078470e3u c1078470e3u = this.g;
        if (c1078470e3u == null || (aweme = c1078470e3u.c) == null || (aid = aweme.getAid()) == null) {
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

    @Override // X.AbstractC1078480e3v
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        C1677660teL.LIZ("lynxbg", "initView");
        this.n = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.jh8);
        if (!C233100oQ.LIZ()) {
            HunterContainerView hunterContainerView = (HunterContainerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.jh9);
            this.o = hunterContainerView;
            if (hunterContainerView != null) {
                hunterContainerView.setVisibility(0);
            }
        }
    }

    @Override // X.AbstractC1078480e3v
    public final void T(C1078470e3u c1078470e3u) {
        final Aweme aweme;
        String str;
        String aid;
        Context context;
        Application application;
        Context context2;
        super.T(c1078470e3u);
        Context applicationContext = null;
        if (c1078470e3u != null) {
            aweme = c1078470e3u.c;
            str = c1078470e3u.f;
        } else {
            aweme = null;
            str = null;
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
        FrameLayout frameLayout = this.n;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        HunterContainerView hunterContainerView = this.o;
        if (hunterContainerView != null) {
            hunterContainerView.setVisibility(8);
        }
        C1093580eSH c1093580eSH = C1093580eSH.LIZIZ;
        if (!c1093580eSH.LIZIZ().LJIIIIZZ(aweme, str)) {
            return;
        }
        String str2 = this.p;
        EventMapBuilder eventMapBuilderX = X(Boolean.TRUE);
        eventMapBuilderX.appendParam("sub_scene", "bind_data");
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str2, eventMapBuilderX.builder(), "com.ss.android.ugc.aweme.familiar.friends_story.card.forward.Story2LynxBgPresenter", "com.ss.android.ugc.aweme.familiar.friends_story.card.forward.Story2LynxBgPresenter", "mobBindData", "()V", "0");
        if (!C233100oQ.LIZ()) {
            C1677660teL.LIZ("lynxbg", "tryShowLynxBg");
            this.q = System.currentTimeMillis();
            FrameLayout frameLayout2 = this.n;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(0);
            }
            HunterContainerView hunterContainerView2 = this.o;
            if (hunterContainerView2 != null) {
                hunterContainerView2.setVisibility(0);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("aweme://annie_redirect?entry=lynx_share_container&scene=feed_bg&default_schema=");
            sb2.append(c1093580eSH.LIZIZ().LIZJ());
            String strRelease = StringBuilderCache.release(sb2);
            final long jCurrentTimeMillis = System.currentTimeMillis();
            HunterContainerView hunterContainerView3 = this.o;
            if (hunterContainerView3 != null && (context2 = hunterContainerView3.getContext()) != null) {
                applicationContext = context2.getApplicationContext();
            }
            if ((applicationContext instanceof Application) && (application = (Application) applicationContext) != null) {
                AnnieX.INSTANCE.getClass();
                AnnieX.LJFF(application).redirect(strRelease, new IAnnieXRedirectProcessor.RedirectCallback() { // from class: X.0tbH
                    @Override // com.bytedance.ies.bullet.redirect.api.IAnnieXRedirectProcessor.RedirectCallback
                    public final void onSuccess(String finalSchema) {
                        String aid2;
                        Integer numValueOf;
                        JSONObject jSONObject;
                        String str3;
                        LynxCardStruct lynxCardStruct;
                        Intrinsics.checkNotNullParameter(finalSchema, "finalSchema");
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("onSuccess aid=");
                        Aweme aweme2 = aweme;
                        if (aweme2 != null) {
                            aid2 = aweme2.getAid();
                        } else {
                            aid2 = null;
                        }
                        sb3.append(aid2);
                        sb3.append(" finalSchema=");
                        sb3.append(finalSchema);
                        sb3.append(" hash=");
                        HunterContainerView hunterContainerView4 = this.o;
                        if (hunterContainerView4 != null) {
                            numValueOf = Integer.valueOf(hunterContainerView4.hashCode());
                        } else {
                            numValueOf = null;
                        }
                        sb3.append(numValueOf);
                        C1677660teL.LIZ("lynxbg", StringBuilderCache.release(sb3));
                        this.Z(null, true);
                        HunterContainerView hunterContainerView5 = this.o;
                        if (hunterContainerView5 != null) {
                            Uri uri = Uri.parse(finalSchema);
                            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                            C1675740tbF c1675740tbF = this;
                            Aweme aweme3 = aweme;
                            c1675740tbF.getClass();
                            try {
                                if (aweme3 == null || (lynxCardStruct = aweme3.lynxCardStruct) == null || (str3 = lynxCardStruct.lynxParams) == null) {
                                    str3 = "";
                                }
                                jSONObject = new JSONObject(str3);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.fri2.car.for1.sto35", "grep10bgcol", "java/lang/Exception", ProfileManager.VERSION);
                                jSONObject = new JSONObject();
                            }
                            HunterDynamicData hunterDynamicData = new HunterDynamicData(null, jSONObject, null, null, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("final_schema", finalSchema)), null, null, null, 1005);
                            HunterConfig hunterConfig = new HunterConfig(null, null, null, null, false, null, null, NitaOptAB.OPEN_ALL);
                            final Aweme aweme4 = aweme;
                            final C1675740tbF c1675740tbF2 = this;
                            final long j = jCurrentTimeMillis;
                            hunterContainerView5.LIZ(uri, hunterDynamicData, hunterConfig, new IHunterAbility() { // from class: X.1FpK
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
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("onLoadFail aid=");
                                    Aweme aweme5 = aweme4;
                                    String message = null;
                                    if (aweme5 != null) {
                                        aid3 = aweme5.getAid();
                                    } else {
                                        aid3 = null;
                                    }
                                    sb4.append(aid3);
                                    sb4.append(" msg=");
                                    if (th != null) {
                                        message = th.getMessage();
                                    }
                                    sb4.append(message);
                                    C1677660teL.LIZ("lynxbg", StringBuilderCache.release(sb4));
                                    c1675740tbF2.Y(j, false);
                                }

                                @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
                                public final void onLoadSuccess(String str4) {
                                    String aid3;
                                    IHunterAbility.DefaultImpls.onLoadSuccess(this, str4);
                                    c1675740tbF2.Y(j, true);
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("onLoadSuccess aid=");
                                    Aweme aweme5 = aweme4;
                                    if (aweme5 != null) {
                                        aid3 = aweme5.getAid();
                                    } else {
                                        aid3 = null;
                                    }
                                    sb4.append(aid3);
                                    sb4.append(" type=");
                                    sb4.append(str4);
                                    C1677660teL.LIZ("lynxbg", StringBuilderCache.release(sb4));
                                }
                            });
                        }
                    }

                    @Override // com.bytedance.ies.bullet.redirect.api.IAnnieXRedirectProcessor.RedirectCallback
                    public final void onFail(int i, String msg) {
                        String aid2;
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        this.Z(Integer.valueOf(i), false);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("onFail aid=");
                        Aweme aweme2 = aweme;
                        if (aweme2 != null) {
                            aid2 = aweme2.getAid();
                        } else {
                            aid2 = null;
                        }
                        sb3.append(aid2);
                        sb3.append(" code=");
                        sb3.append(i);
                        sb3.append(" msg=");
                        sb3.append(msg);
                        C1677660teL.LIZ("lynxbg", StringBuilderCache.release(sb3));
                    }
                });
            }
        } else {
            FrameLayout frameLayout3 = this.n;
            if (frameLayout3 != null) {
                InterfaceC1673860tYD interfaceC1673860tYDLIZIZ = c1093580eSH.LIZIZ();
                FrameLayout frameLayout4 = this.n;
                if (frameLayout4 != null && (context = frameLayout4.getContext()) != null) {
                    frameLayout3.addView(interfaceC1673860tYDLIZIZ.LJIIIZ(context, aweme), new FrameLayout.LayoutParams(-1, -1));
                } else {
                    return;
                }
            }
        }
        Fragment fragment = this.g.e;
        if (fragment != null) {
            C1328480kZ9.LIZ(fragment).LIZIZ(C1328490kZA.class, this.r);
        }
    }

    public final void Y(long j, boolean z) {
        String str = this.p;
        EventMapBuilder eventMapBuilderX = X(Boolean.valueOf(z));
        eventMapBuilderX.appendParam("sub_scene", TrackLoadSettingsAtom.TYPE);
        eventMapBuilderX.appendParam("tag", j);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderX.builder(), "com.ss.android.ugc.aweme.familiar.friends_story.card.forward.Story2LynxBgPresenter", "com.ss.android.ugc.aweme.familiar.friends_story.card.forward.Story2LynxBgPresenter", "mobLoadEnd", "(ZJ)V", "0");
    }

    public final void Z(Integer num, boolean z) {
        String string;
        String str = this.p;
        EventMapBuilder eventMapBuilderX = X(Boolean.valueOf(z));
        eventMapBuilderX.appendParam("sub_scene", "redirect");
        if (num != null) {
            string = num.toString();
        } else {
            string = null;
        }
        eventMapBuilderX.appendParamIfNotNull("code", string);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderX.builder(), "com.ss.android.ugc.aweme.familiar.friends_story.card.forward.Story2LynxBgPresenter", "com.ss.android.ugc.aweme.familiar.friends_story.card.forward.Story2LynxBgPresenter", "mobRedirectEnd", "(ZLjava/lang/Integer;)V", "0");
    }
}
