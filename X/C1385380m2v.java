package X;

import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.IBulletPerfClient;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.hunter.ability.IHunterAbility;
import com.bytedance.ies.hunter.base.HunterContainerView;
import com.bytedance.ies.hunter.base.HunterContext;
import com.bytedance.ies.hunter.base.IHunterUri;
import com.bytedance.ies.hunter.data.HunterDynamicData;
import com.bytedance.ies.hunter.model.HunterBindParams;
import com.bytedance.ies.hunter.model.HunterCreateViewParams;
import com.bytedance.ies.hunter.model.HunterLoadParams;
import com.bytedance.ies.hunter.model.HunterProcessParams;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.BaseJediView;
import com.bytedance.jedi.arch.IReceiver;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.jedi.arch.JediView;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.LifecycleOwnerHolder;
import com.bytedance.jedi.arch.Middleware;
import com.bytedance.jedi.arch.ReceiverHolder;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.bytedance.jedi.arch.Tuple1;
import com.bytedance.jedi.arch.Tuple2;
import com.bytedance.jedi.arch.Tuple3;
import com.bytedance.jedi.arch.Tuple4;
import com.bytedance.jedi.arch.Tuple5;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.OpenResultCallback;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.redpacket.RedPacketSettings;
import com.ss.android.ugc.aweme.shortvideo.tc21.RedPacketInfo;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.gamora.editor.redpacket.EditRedPacketViewModel;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS303S0300000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty;
import kotlin.reflect.KProperty1;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0m2v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1385380m2v extends Scene implements BaseJediView, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final ObjectContainer a;
    public final Function1<ContextProviderFactory, Unit> b;
    public final Lazy c;
    public HunterContainerView d;
    public final C680150QfK e;
    public final Lazy f;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.LifecycleOwnerHolder
    public final LifecycleOwner getLifecycleOwner() {
        JediView.DefaultImpls.getLifecycleOwner(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final LifecycleOwnerHolder getLifecycleOwnerHolder() {
        JediView.DefaultImpls.getLifecycleOwnerHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final ReceiverHolder<IdentitySubscriber> getReceiverHolder() {
        JediView.DefaultImpls.getReceiverHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final boolean getUniqueOnlyGlobal() {
        return JediView.DefaultImpls.getUniqueOnlyGlobal(this);
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        HunterContainerView hunterContainerView = this.d;
        if (hunterContainerView != null) {
            hunterContainerView.destroy();
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1385380m2v.class, "editModel", "getEditModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C1385380m2v.class, "editStickerApiV2", "getEditStickerApiV2()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerApiV2;", 0);
        Reflection.property1(propertyReference1Impl2);
        g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public C1385380m2v(Function1 registerProvider, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(registerProvider, "registerProvider");
        this.a = diContainer;
        this.b = registerProvider;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(EditRedPacketViewModel.class);
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS303S0300000_29(this, orCreateKotlinClass, orCreateKotlinClass, 38));
        this.e = C680170QfM.LIZ(diContainer, VideoPublishEditModel.class);
        C680170QfM.LIZIZ(diContainer, InterfaceC730710Seg.class);
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(754));
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJIJ(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJJ(this, middleware, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v8 */
    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) throws JSONException {
        ?? r4;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.b.invoke(this.f.getValue());
        this.d = (HunterContainerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kwb);
        EditRedPacketViewModel editRedPacketViewModel = (EditRedPacketViewModel) this.c.getValue();
        if (editRedPacketViewModel.d == null) {
            RedPacketInfo redPacketInfo = new RedPacketInfo(false, null, null, null, null, null, null, null, null, false, null, false, null);
            redPacketInfo.setRpType(2);
            editRedPacketViewModel.d = redPacketInfo;
        }
        RedPacketInfo redPacketInfo2 = editRedPacketViewModel.d;
        Intrinsics.checkNotNull(redPacketInfo2);
        String str = ((EditRedPacketViewModel) this.c.getValue()).a;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creationId");
            str = null;
        }
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("&creationId=");
        sb2.append(str);
        sb.append(StringBuilderCache.release(sb2));
        String redPacketOrderId = redPacketInfo2.getRedPacketOrderId();
        if (redPacketOrderId != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("&outOrderId=");
            sb3.append(redPacketOrderId);
            sb.append(StringBuilderCache.release(sb3));
        }
        String couponId = redPacketInfo2.getCouponId();
        if (couponId != null) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("&couponId=");
            sb4.append(couponId);
            sb.append(StringBuilderCache.release(sb4));
        }
        String redPacketId = redPacketInfo2.getRedPacketId();
        if (redPacketId != null) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("&redPacketId=");
            sb5.append(redPacketId);
            sb.append(StringBuilderCache.release(sb5));
        }
        Integer redPacketNum = redPacketInfo2.getRedPacketNum();
        if (redPacketNum != null) {
            int iIntValue = redPacketNum.intValue();
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("&redPacketNum=");
            sb6.append(iIntValue);
            sb.append(StringBuilderCache.release(sb6));
        }
        C680150QfK c680150QfK = this.e;
        KProperty<?>[] kPropertyArr = g;
        if (Intrinsics.areEqual(((BaseShortVideoContext) c680150QfK.getValue(this, kPropertyArr[0])).getEditReportModel().getShootWay(), "prop_card")) {
            JSONObject jSONObjectPut = new JSONObject().put("is_click_red_packets", ProfileManager.VERSION);
            Intrinsics.checkNotNull(sb);
            r4 = 0;
            StringsKt.append(sb, "&extra=", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectPut));
        } else {
            r4 = 0;
        }
        String activityMobJson = ((BaseShortVideoContext) this.e.getValue(this, kPropertyArr[r4])).getEditReportModel().getActivityMobJson();
        if (activityMobJson != null) {
            try {
                JSONObject jSONObject = new JSONObject(activityMobJson);
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("&mp_id=");
                sb7.append(jSONObject.optString("mp_id", ""));
                sb.append(StringBuilderCache.release(sb7));
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append("&mp_name=");
                sb8.append(jSONObject.optString("mp_name", ""));
                sb.append(StringBuilderCache.release(sb8));
                sb.append("&_param_for_special=micro_game");
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append("&launch_from=");
                sb9.append(jSONObject.optString("launch_from", ""));
                sb.append(StringBuilderCache.release(sb9));
                StringBuilder sb10 = StringBuilderCache.get();
                sb10.append("&location=");
                sb10.append(jSONObject.optString("location", ""));
                sb.append(StringBuilderCache.release(sb10));
                StringBuilder sb11 = StringBuilderCache.get();
                sb11.append("&scene=");
                sb11.append(jSONObject.optString(Scene.SCENE_SERVICE, ""));
                sb.append(StringBuilderCache.release(sb11));
                String strOptString = jSONObject.optString("bdp_log", "");
                if (strOptString.length() > 1000) {
                    JSONObject jSONObject2 = new JSONObject(strOptString);
                    JSONObject jSONObject3 = new JSONObject();
                    String strOptString2 = jSONObject2.optString("enter_from", "");
                    Intrinsics.checkNotNull(strOptString2);
                    if (strOptString2.length() <= 0) {
                        strOptString2 = null;
                    }
                    jSONObject3.put("enter_from", strOptString2);
                    String strOptString3 = jSONObject2.optString("position", "");
                    Intrinsics.checkNotNull(strOptString3);
                    if (strOptString3.length() <= 0) {
                        strOptString3 = null;
                    }
                    jSONObject3.put("position", strOptString3);
                    String strOptString4 = jSONObject2.optString("is_outer", "");
                    Intrinsics.checkNotNull(strOptString4);
                    if (strOptString4.length() <= 0) {
                        strOptString4 = null;
                    }
                    jSONObject3.put("is_outer", strOptString4);
                    String strOptString5 = jSONObject2.optString("author_id", "");
                    Intrinsics.checkNotNull(strOptString5);
                    if (strOptString5.length() <= 0) {
                        strOptString5 = null;
                    }
                    jSONObject3.put("author_id", strOptString5);
                    String strOptString6 = jSONObject2.optString("group_id", "");
                    Intrinsics.checkNotNull(strOptString6);
                    if (strOptString6.length() <= 0) {
                        strOptString6 = null;
                    }
                    jSONObject3.put("group_id", strOptString6);
                    String strOptString7 = jSONObject2.optString("impr_id", "");
                    Intrinsics.checkNotNull(strOptString7);
                    if (strOptString7.length() <= 0) {
                        strOptString7 = null;
                    }
                    jSONObject3.put("impr_id", strOptString7);
                    String strOptString8 = jSONObject2.optString("room_id", "");
                    Intrinsics.checkNotNull(strOptString8);
                    if (strOptString8.length() <= 0) {
                        strOptString8 = null;
                    }
                    jSONObject3.put("room_id", strOptString8);
                    String strOptString9 = jSONObject2.optString("anchor_id", "");
                    Intrinsics.checkNotNull(strOptString9);
                    if (strOptString9.length() <= 0) {
                        strOptString9 = null;
                    }
                    jSONObject3.put("anchor_id", strOptString9);
                    String strOptString10 = jSONObject2.optString("request_id", "");
                    Intrinsics.checkNotNull(strOptString10);
                    if (strOptString10.length() <= 0) {
                        strOptString10 = null;
                    }
                    jSONObject3.put("request_id", strOptString10);
                    String strOptString11 = jSONObject2.optString("live_enter_from_merge", "");
                    Intrinsics.checkNotNull(strOptString11);
                    if (strOptString11.length() <= 0) {
                        strOptString11 = null;
                    }
                    jSONObject3.put("live_enter_from_merge", strOptString11);
                    String strOptString12 = jSONObject2.optString("live_enter_method", "");
                    Intrinsics.checkNotNull(strOptString12);
                    if (strOptString12.length() <= 0) {
                        strOptString12 = null;
                    }
                    jSONObject3.put("live_enter_method", strOptString12);
                    String strOptString13 = jSONObject2.optString("live_action_type", "");
                    Intrinsics.checkNotNull(strOptString13);
                    if (strOptString13.length() <= 0) {
                        strOptString13 = null;
                    }
                    jSONObject3.put("live_action_type", strOptString13);
                    StringBuilder sb12 = StringBuilderCache.get();
                    sb12.append("&bdp_log=");
                    sb12.append(jSONObject3);
                    sb.append(StringBuilderCache.release(sb12));
                } else {
                    StringBuilder sb13 = StringBuilderCache.get();
                    sb13.append("&bdp_log=");
                    sb13.append(strOptString);
                    sb.append(StringBuilderCache.release(sb13));
                }
                Result.m1866constructorimpl(sb);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.ga.ed.red.edi53", "ovcr", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        StringBuilder sb14 = StringBuilderCache.get();
        sb14.append(RedPacketSettings.LIZ().getRedPacketWebUrl());
        sb14.append(string);
        final String strRelease = StringBuilderCache.release(sb14);
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb15 = StringBuilderCache.get();
        sb15.append("open lynx url=");
        sb15.append(strRelease);
        C1G59.LJIILJJIL(c1776250wDM, "redpacket", StringBuilderCache.release(sb15));
        if (StringsKt__StringsKt.contains$default(strRelease, "polaris", (boolean) r4, 2, (Object) null)) {
            HunterContainerView hunterContainerView = this.d;
            if (hunterContainerView != null) {
                hunterContainerView.destroy();
            }
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(view.getContext(), strRelease);
            smartRouteBuildRoute.withCallback(new OpenResultCallback() { // from class: X.0m2w
                @Override // com.bytedance.router.OpenResultCallback
                public final void onActionResult(Object obj) {
                }

                @Override // com.bytedance.router.OpenResultCallback
                public final void onIntercept(String str2) {
                }

                @Override // com.bytedance.router.OpenResultCallback
                public final void onMatched(String str2) {
                }

                @Override // com.bytedance.router.OpenResultCallback
                public final void onMissed(String str2) {
                }

                @Override // com.bytedance.router.OpenResultCallback
                public final void onSuccess() {
                    C1776250wDM c1776250wDM2 = C1776250wDM.LIZIZ;
                    StringBuilder sb16 = StringBuilderCache.get();
                    sb16.append("open lynx with smartRouter success, url=");
                    sb16.append(strRelease);
                    C1G59.LJIILJJIL(c1776250wDM2, "redpacket", StringBuilderCache.release(sb16));
                    ((EditRedPacketViewModel) this.c.getValue()).ze();
                }

                @Override // com.bytedance.router.OpenResultCallback
                public final void onFail(String str2, String str3) {
                    C1776250wDM c1776250wDM2 = C1776250wDM.LIZIZ;
                    StringBuilder sb16 = StringBuilderCache.get();
                    sb16.append("open lynx with smartRouter failed, e=");
                    sb16.append(str3);
                    C1G59.LJII(c1776250wDM2, "redpacket", StringBuilderCache.release(sb16));
                    ((EditRedPacketViewModel) this.c.getValue()).ze();
                    CreativeStyleToastFactory.LIZJ(C2268221DjV.LIZIZ(), "网络异常，请稍后重试");
                }
            });
            smartRouteBuildRoute.open();
            return;
        }
        HunterContainerView hunterContainerView2 = this.d;
        if (hunterContainerView2 == null) {
            return;
        }
        Uri uri = Uri.parse(strRelease);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        HunterContainerView.bind$default(hunterContainerView2, uri, new HunterDynamicData(null, null, null, null, null, null, null, this.f.getValue(), 767), null, new IHunterAbility() { // from class: X.1Fou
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

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onLoadSuccess(String str2) {
                IHunterAbility.DefaultImpls.onLoadSuccess(this, str2);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterAbility
            public final void processRawSchema(IHunterUri iHunterUri) {
                IHunterAbility.DefaultImpls.processRawSchema(this, iHunterUri);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            @Deprecated(message = "废弃，不建议使用")
            public final void LLIZ(Bundle bundle2) {
                Intrinsics.checkNotNullParameter(bundle2, "bundle");
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterAbility
            public final boolean matchRules(HunterContext hunterContext) {
                return IHunterAbility.DefaultImpls.matchRules(this, hunterContext);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onLoadFail(Throwable th2) {
                String message;
                C1776250wDM c1776250wDM2 = C1776250wDM.LIZIZ;
                StringBuilder sb16 = StringBuilderCache.get();
                sb16.append("open lynx with hunterView failed, e=");
                if (th2 != null) {
                    message = th2.getMessage();
                } else {
                    message = null;
                }
                sb16.append(message);
                C1G59.LJII(c1776250wDM2, "redpacket", StringBuilderCache.release(sb16));
                ((EditRedPacketViewModel) this.a.c.getValue()).ze();
                CreativeStyleToastFactory.LIZJ(C2268221DjV.LIZIZ(), "网络异常，请稍后重试");
            }
        }, 4, null);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return BaseJediView.DefaultImpls.LJIIIZ(this, jediViewModel, subscriptionConfig, function2);
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d02e2, container, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(VM1 vm1, VM2 vm2, Function2<? super S1, ? super S2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIIZILJ(this, vm1, vm2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIL(this, middleware, middleware2, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void selectNonNullSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LIZJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C693630R2o<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C693630R2o<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeMultiEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C0R1K<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C0R1K<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIL(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super A, Unit> function2) {
        return BaseJediView.DefaultImpls.LJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, Function3<? super S1, ? super S2, ? super S3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIILLIIL(this, vm1, vm2, vm3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Function3<? super PROP1, ? super PROP2, ? super PROP3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIJJLI(this, middleware, middleware2, middleware3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, SubscriptionConfig<Tuple2<A, B>> subscriptionConfig, Function3<? super IdentitySubscriber, ? super A, ? super B, Unit> function3) {
        return BaseJediView.DefaultImpls.LJFF(this, jediViewModel, kProperty1, kProperty12, subscriptionConfig, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, Function4<? super S1, ? super S2, ? super S3, ? super S4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIILL(this, vm1, vm2, vm3, vm4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Function4<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIJJ(this, middleware, middleware2, middleware3, middleware4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, T> Disposable asyncSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends Async<? extends T>> kProperty1, SubscriptionConfig<Tuple1<Async<T>>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super Throwable, Unit> function2, Function1<? super IdentitySubscriber, Unit> function1, Function2<? super IdentitySubscriber, ? super T, Unit> function22) {
        return BaseJediView.DefaultImpls.LIZ(this, jediViewModel, kProperty1, subscriptionConfig, function2, function1, function22);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, SubscriptionConfig<Tuple3<A, B, C>> subscriptionConfig, Function4<? super IdentitySubscriber, ? super A, ? super B, ? super C, Unit> function4) {
        return BaseJediView.DefaultImpls.LJI(this, jediViewModel, kProperty1, kProperty12, kProperty13, subscriptionConfig, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, VM5 extends JediViewModel<S5>, S5 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, VM5 vm5, Function5<? super S1, ? super S2, ? super S3, ? super S4, ? super S5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIILJJIL(this, vm1, vm2, vm3, vm4, vm5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, M5 extends Middleware<S5, PROP5>, PROP5 extends State, S5 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Middleware<S5, PROP5> middleware5, Function5<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? super PROP5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIJI(this, middleware, middleware2, middleware3, middleware4, middleware5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, SubscriptionConfig<Tuple4<A, B, C, D>> subscriptionConfig, Function5<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, Unit> function5) {
        return BaseJediView.DefaultImpls.LJII(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, subscriptionConfig, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D, E> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, KProperty1<S, ? extends E> kProperty15, SubscriptionConfig<Tuple5<A, B, C, D, E>> subscriptionConfig, Function6<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, ? super E, Unit> function6) {
        return BaseJediView.DefaultImpls.LJIIIIZZ(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, kProperty15, subscriptionConfig, function6);
    }
}
