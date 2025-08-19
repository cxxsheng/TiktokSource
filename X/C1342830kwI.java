package X;

import Y.ACListenerS17S0300000_16;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.BaseJediView;
import com.bytedance.jedi.arch.IReceiver;
import com.bytedance.jedi.arch.ISubscriber;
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
import com.facebook.drawee.backends.pipeline.Fresco;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.EffectDetailPageShowCustomEntrance;
import com.ss.android.ugc.aweme.music.ui.CheckableImageView;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.model.CommerceSticker;
import com.ss.android.ugc.aweme.sticker.model.CustomBtnConfig;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.aweme.sticker.prop.presenter.StickerPropDetailState;
import com.ss.android.ugc.aweme.sticker.prop.presenter.StickerPropDetailViewModel;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.ALambdaS553S0200000_28;
import kotlin.jvm.internal.ALambdaS965S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty1;

/* renamed from: X.0kwI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1342830kwI implements InterfaceC1342270kvO<NewFaceStickerBean>, BaseJediView, ByteXGenericLifecycleObserver {
    public final FragmentActivity a;
    public final StickerPropDetailViewModel b;
    public final Lifecycle c;
    public final Bundle d;
    public final boolean e;
    public View f;
    public RemoteImageView g;
    public DuxTextView h;
    public ViewGroup i;
    public ViewGroup j;
    public View k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public CheckableImageView f3233m;
    public CheckableImageView n;
    public DuxTextView o;
    public DuxTextView p;
    public ViewGroup q;
    public View r;
    public CheckableImageView s;

    /* renamed from: t, reason: collision with root package name */
    public DuxTextView f3234t;
    public NewFaceStickerBean u;
    public C1342890kwO v;
    public ViewGroup w;
    public boolean x;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.c;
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

    public final void LIZLLL() {
        String str;
        String strLIZIZ;
        CustomBtnConfig customBtnConfig;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        NewFaceStickerBean newFaceStickerBean = this.u;
        String customBtnText = null;
        if (newFaceStickerBean != null) {
            str = newFaceStickerBean.effectId;
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("prop_id", str);
        NewFaceStickerBean newFaceStickerBean2 = this.u;
        if (newFaceStickerBean2 != null) {
            strLIZIZ = C0GY1.LIZIZ(newFaceStickerBean2);
        } else {
            strLIZIZ = null;
        }
        eventMapBuilderNewBuilder.appendParam("aigc_type", strLIZIZ);
        NewFaceStickerBean newFaceStickerBean3 = this.u;
        if (newFaceStickerBean3 != null && (customBtnConfig = newFaceStickerBean3.customBtnConfig) != null) {
            customBtnText = customBtnConfig.getCustomBtnText();
        }
        eventMapBuilderNewBuilder.appendParam("btn_name", customBtnText);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("prop_detail_lefttop_btn_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sticker.prop.widget.StickerUnderHeaderInteractiveWidget", "com.ss.android.ugc.aweme.sticker.prop.widget.StickerUnderHeaderInteractiveWidget", "mobCustomBtnShow", "()V", "0");
    }

    public final void LJ() {
        final String customBtnOpenSchema;
        String customBtnText;
        CustomBtnConfig customBtnConfig;
        CustomBtnConfig customBtnConfig2;
        UrlModel customBtnIcon;
        List<String> urlList;
        String str;
        CustomBtnConfig customBtnConfig3;
        if (this.x) {
            return;
        }
        this.x = true;
        NewFaceStickerBean newFaceStickerBean = this.u;
        String str2 = "";
        if (newFaceStickerBean == null || (customBtnConfig3 = newFaceStickerBean.customBtnConfig) == null || (customBtnOpenSchema = customBtnConfig3.getCustomBtnOpenSchema()) == null) {
            customBtnOpenSchema = "";
        }
        NewFaceStickerBean newFaceStickerBean2 = this.u;
        if (newFaceStickerBean2 != null && (customBtnConfig2 = newFaceStickerBean2.customBtnConfig) != null && (customBtnIcon = customBtnConfig2.getCustomBtnIcon()) != null && (urlList = customBtnIcon.getUrlList()) != null && (str = urlList.get(0)) != null) {
            str2 = str;
        }
        NewFaceStickerBean newFaceStickerBean3 = this.u;
        if (newFaceStickerBean3 != null && (customBtnConfig = newFaceStickerBean3.customBtnConfig) != null) {
            customBtnText = customBtnConfig.getCustomBtnText();
        } else {
            customBtnText = null;
        }
        RemoteImageView remoteImageView = this.g;
        if (remoteImageView != null) {
            if (!Fresco.hasBeenInitialized()) {
                ToolsLogUtil.d(C1DWT.LIZIZ, "loadIconUrl init fresco");
                Fresco.initialize(remoteImageView.getContext(), null, null);
            }
            FrescoHelper.bindImage(remoteImageView, str2);
        }
        DuxTextView duxTextView = this.h;
        if (duxTextView != null) {
            duxTextView.setText(customBtnText);
        }
        View view = this.f;
        if (view != null) {
            view.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new DebounceOnClickListener() { // from class: X.0kwJ
                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View view2) {
                    C1342830kwI c1342830kwI = this.a;
                    NewFaceStickerBean newFaceStickerBean4 = c1342830kwI.u;
                    if (newFaceStickerBean4 != null) {
                        String str3 = customBtnOpenSchema;
                        StickerPropDetailViewModel stickerPropDetailViewModel = c1342830kwI.b;
                        String string = Uri.parse(str3).buildUpon().toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        stickerPropDetailViewModel.Yk1(string, newFaceStickerBean4);
                    }
                }
            });
        }
    }

    public final void LJII() {
        ViewGroup viewGroup;
        ViewGroup viewGroupLIZ;
        NewFaceStickerBean newFaceStickerBean;
        CommerceSticker commerceSticker;
        ViewGroup viewGroup2 = this.w;
        ViewGroup viewGroupLIZ2 = null;
        if (viewGroup2 != null) {
            viewGroupLIZ2 = C2146908Mm.LIZ(viewGroup2);
        }
        if ((viewGroupLIZ2 instanceof LinearLayout) && (viewGroup = this.w) != null && (viewGroupLIZ = C2146908Mm.LIZ(viewGroup)) != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupLIZ, R.id.f_g_res_0x7f0a2ceb);
            int i = 8;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupLIZ, R.id.f_h_res_0x7f0a2cec);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                NewFaceStickerBean newFaceStickerBean2 = this.u;
                if ((newFaceStickerBean2 == null || (commerceSticker = newFaceStickerBean2.commerceSticker) == null || commerceSticker.getTaskDetailLiteStruct() == null) && ((newFaceStickerBean = this.u) == null || newFaceStickerBean.challengeGuide == null)) {
                    i = 0;
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(i);
            }
        }
    }

    public final void LJFF() {
        C433060Grl c433060GrlPeekContent;
        RemoteImageView remoteImageView = this.g;
        if (remoteImageView != null) {
            ViewGroup.LayoutParams layoutParams = remoteImageView.getLayoutParams();
            if (layoutParams != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                float f = 22;
                marginLayoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                marginLayoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(remoteImageView, marginLayoutParams);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
        }
        DuxTextView duxTextView = this.h;
        if (duxTextView != null) {
            ViewGroup.LayoutParams layoutParams2 = duxTextView.getLayoutParams();
            if (layoutParams2 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                marginLayoutParams2.setMarginStart(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, marginLayoutParams2);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
        }
        DuxTextView duxTextView2 = this.h;
        if (duxTextView2 != null) {
            duxTextView2.setText(ContextCompat.getString(this.a, R.string.__res_0x7f1185f7));
        }
        C693630R2o<C433060Grl> currentProfilePortraitData = ((StickerPropDetailState) BaseJediView.DefaultImpls.LIZIZ(this, this.b)).getCurrentProfilePortraitData();
        if (currentProfilePortraitData != null && (c433060GrlPeekContent = currentProfilePortraitData.peekContent()) != null) {
            LJI(c433060GrlPeekContent);
        }
    }

    @Override // X.InterfaceC1342270kvO
    public final boolean LIZIZ(NewFaceStickerBean newFaceStickerBean) {
        return C1342040kv1.LIZIZ(newFaceStickerBean);
    }

    public final void LJI(C433060Grl c433060Grl) {
        AiProfileModelResponse aiProfileModelResponse;
        RemoteImageView remoteImageView;
        String str;
        UrlStruct coverImpl;
        List<String> urlListImpl;
        if (this.v.LIZJ && (aiProfileModelResponse = c433060Grl.LIZ) != null && c433060Grl.LIZIZ && (remoteImageView = this.g) != null) {
            String str2 = null;
            List<String> loraMultiPortraitEffectBlockList = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().getLoraMultiPortraitEffectBlockList();
            NewFaceStickerBean newFaceStickerBean = this.u;
            if (newFaceStickerBean != null) {
                str2 = newFaceStickerBean.effectId;
            }
            if (!CollectionsKt___CollectionsKt.contains(loraMultiPortraitEffectBlockList, str2)) {
                C1343060kwf c1343060kwf = C1343060kwf.LIZ;
                FragmentActivity fragmentActivity = this.a;
                AiPortraitModelStruct model = aiProfileModelResponse.getModel();
                c1343060kwf.getClass();
                C1343060kwf.LIZ(fragmentActivity, remoteImageView, model);
            } else {
                AiPortraitModelStruct model2 = aiProfileModelResponse.getModel();
                if (model2 == null || (coverImpl = model2.getCoverImpl()) == null || (urlListImpl = coverImpl.getUrlListImpl()) == null || (str = urlListImpl.get(0)) == null) {
                    str = "";
                }
                FrescoHelper.bindImage(remoteImageView, str);
            }
            View view = this.f;
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS17S0300000_16(aiProfileModelResponse, this, view, 17));
            }
            View view2 = this.f;
            if (view2 != null) {
                view2.setVisibility(0);
            }
        }
    }

    @Override // X.InterfaceC1342490kvk
    public final void LIZ(ViewGroup container) throws Throwable {
        int i;
        Intrinsics.checkNotNullParameter(container, "container");
        this.w = container;
        if (this.e) {
            i = R.layout.__res_0x7f0d372e;
        } else {
            i = R.layout.__res_0x7f0d3744;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(container.getContext()), i, container, true);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.fhr);
        this.g = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.fhp);
        this.h = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.fhq);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.pkj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.j = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.pkk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.i = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.y49);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.k = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.y47);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.f3233m = (CheckableImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._3a4_res_0x7f0abe84);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.o = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.u4n);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.q = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.y48);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.l = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.y46);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.n = (CheckableImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._3a3_res_0x7f0abe83);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.p = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        IExternalService.Companion companion = IExternalService.Companion;
        if (IExternalService.Companion.getOrDefault$default(companion, null, 1, null).abTestService().aiPortraitDisplayAdjust()) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, R.color.__res_0x7f060126));
            View view = this.f;
            if (view != null) {
                view.setBackground(gradientDrawable);
            }
            View view2 = this.k;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("collectBtnWithCustomBtn");
                view2 = null;
            }
            view2.setBackground(gradientDrawable);
            View view3 = this.l;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("collectBtnWithoutCustomBtn");
                view3 = null;
            }
            view3.setBackground(gradientDrawable);
        }
        selectNonNullSubscribe(this.b, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.sticker.prop.widget.StickerUnderHeaderInteractiveWidget$registerObserver$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((StickerPropDetailState) obj).getFavoriteStateChangedEvent();
            }
        }, new SubscriptionConfig(), new ALambdaS965S0100000_28(this, 43));
        ISubscriber.DefaultImpls.selectSubscribe$default(this, this.b, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.sticker.prop.widget.StickerUnderHeaderInteractiveWidget$registerObserver$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((StickerPropDetailState) obj).getCurrentProfilePortraitData();
            }
        }, null, new ALambdaS965S0100000_28(this, 44), 2, null);
        View view4 = this.k;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("collectBtnWithCustomBtn");
            view4 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, new DebounceOnClickListener() { // from class: X.0kwK
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view5) {
                C1342830kwI c1342830kwI = this.a;
                StickerPropDetailViewModel stickerPropDetailViewModel = c1342830kwI.b;
                CheckableImageView checkableImageView = c1342830kwI.f3233m;
                CheckableImageView checkableImageView2 = null;
                if (checkableImageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("collectIconWithCustomBtn");
                    checkableImageView = null;
                }
                stickerPropDetailViewModel.al1(checkableImageView);
                CheckableImageView checkableImageView3 = this.a.f3233m;
                if (checkableImageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("collectIconWithCustomBtn");
                } else {
                    checkableImageView2 = checkableImageView3;
                }
                checkableImageView2.LJI();
            }
        });
        CheckableImageView checkableImageView = this.f3233m;
        if (checkableImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("collectIconWithCustomBtn");
            checkableImageView = null;
        }
        checkableImageView.setOnStateChangeListener(new InterfaceC1334110kiE() { // from class: X.0kwM
            @Override // X.InterfaceC1334110kiE
            public final void onAnimationEnd() {
            }

            @Override // X.InterfaceC1334110kiE
            public final void onStateChange(int i2) {
                if (i2 == 1) {
                    C1342830kwI c1342830kwI = this.LIZ;
                    c1342830kwI.b.bl1(c1342830kwI.u);
                }
            }
        });
        View view5 = this.l;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("collectBtnWithoutCustomBtn");
            view5 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view5, new DebounceOnClickListener() { // from class: X.0kwL
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view6) {
                C1342830kwI c1342830kwI = this.a;
                StickerPropDetailViewModel stickerPropDetailViewModel = c1342830kwI.b;
                CheckableImageView checkableImageView2 = c1342830kwI.n;
                CheckableImageView checkableImageView3 = null;
                if (checkableImageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("collectIconWithoutCustomBtn");
                    checkableImageView2 = null;
                }
                stickerPropDetailViewModel.al1(checkableImageView2);
                CheckableImageView checkableImageView4 = this.a.n;
                if (checkableImageView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("collectIconWithoutCustomBtn");
                } else {
                    checkableImageView3 = checkableImageView4;
                }
                checkableImageView3.LJI();
            }
        });
        CheckableImageView checkableImageView2 = this.n;
        if (checkableImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("collectIconWithoutCustomBtn");
            checkableImageView2 = null;
        }
        checkableImageView2.setOnStateChangeListener(new InterfaceC1334110kiE() { // from class: X.0kwN
            @Override // X.InterfaceC1334110kiE
            public final void onAnimationEnd() {
            }

            @Override // X.InterfaceC1334110kiE
            public final void onStateChange(int i2) {
                if (i2 == 1) {
                    C1342830kwI c1342830kwI = this.LIZ;
                    c1342830kwI.b.bl1(c1342830kwI.u);
                }
            }
        });
        if (IExternalService.Companion.getOrDefault$default(companion, null, 1, null).abTestService().enableFontScaleModeOutCamera()) {
            ViewGroup viewGroup = this.j;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llInteractiveContainer1");
                viewGroup = null;
            }
            IExternalService.Companion.getOrDefault$default(companion, null, 1, null).abTestService().zoomViewGroup(viewGroup, true, false);
            ViewGroup viewGroup2 = this.i;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llInteractiveContainer2");
                viewGroup2 = null;
            }
            IExternalService.Companion.getOrDefault$default(companion, null, 1, null).abTestService().zoomViewGroup(viewGroup2, true, false);
        }
    }

    @Override // X.InterfaceC1342270kvO
    public final void render(NewFaceStickerBean newFaceStickerBean) {
        C1342890kwO c1342890kwO;
        boolean z;
        NewFaceStickerBean data = newFaceStickerBean;
        Intrinsics.checkNotNullParameter(data, "data");
        this.u = data;
        ALambdaS553S0200000_28 aLambdaS553S0200000_28 = new ALambdaS553S0200000_28(this, data, 73);
        ViewGroup viewGroup = null;
        boolean z2 = true;
        if (C0GY1.LJII(data)) {
            c1342890kwO = new C1342890kwO();
            IExternalService.Companion companion = IExternalService.Companion;
            c1342890kwO.LIZ = IExternalService.Companion.getOrDefault$default(companion, null, 1, null).abTestService().optCollectService();
            if (EffectDetailPageShowCustomEntrance.LIZ() && data.customBtnConfig != null) {
                z = true;
            } else {
                z = false;
            }
            c1342890kwO.LIZIZ = z;
            if ((!C0GY1.LJIIIZ(data) && !C0GY1.LJIIJ(data)) || !IExternalService.Companion.getOrDefault$default(companion, null, 1, null).abTestService().aiPortraitDisplayAdjust()) {
                z2 = false;
            }
            c1342890kwO.LIZJ = z2;
        } else if (((Boolean) aLambdaS553S0200000_28.invoke()).booleanValue()) {
            c1342890kwO = new C1342890kwO();
            c1342890kwO.LIZ = false;
            if (!EffectDetailPageShowCustomEntrance.LIZ() || data.customBtnConfig == null) {
                z2 = false;
            }
            c1342890kwO.LIZIZ = z2;
        } else if (data.effectSource == 6) {
            c1342890kwO = new C1342890kwO();
            c1342890kwO.LIZ = true;
            if (!EffectDetailPageShowCustomEntrance.LIZ() || data.customBtnConfig == null) {
                z2 = false;
            }
            c1342890kwO.LIZIZ = z2;
        } else {
            c1342890kwO = new C1342890kwO();
            c1342890kwO.LIZ = true;
            if (!EffectDetailPageShowCustomEntrance.LIZ() || data.customBtnConfig == null) {
                z2 = false;
            }
            c1342890kwO.LIZIZ = z2;
        }
        this.v = c1342890kwO;
        if (this.e) {
            if (c1342890kwO.LIZ) {
                if (!c1342890kwO.LIZIZ && !c1342890kwO.LIZJ) {
                    LJII();
                    CheckableImageView checkableImageView = this.n;
                    if (checkableImageView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("collectIconWithoutCustomBtn");
                        checkableImageView = null;
                    }
                    this.s = checkableImageView;
                    DuxTextView duxTextView = this.p;
                    if (duxTextView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvCollectWithoutCustomBtn");
                        duxTextView = null;
                    }
                    this.f3234t = duxTextView;
                    View view = this.l;
                    if (view == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("collectBtnWithoutCustomBtn");
                        view = null;
                    }
                    this.r = view;
                    ViewGroup viewGroup2 = this.j;
                    if (viewGroup2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("llInteractiveContainer1");
                        viewGroup2 = null;
                    }
                    viewGroup2.setVisibility(0);
                    ViewGroup viewGroup3 = this.i;
                    if (viewGroup3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("llInteractiveContainer2");
                    } else {
                        viewGroup = viewGroup3;
                    }
                    viewGroup.setVisibility(8);
                } else {
                    LJII();
                    CheckableImageView checkableImageView2 = this.f3233m;
                    if (checkableImageView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("collectIconWithCustomBtn");
                        checkableImageView2 = null;
                    }
                    this.s = checkableImageView2;
                    DuxTextView duxTextView2 = this.o;
                    if (duxTextView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvCollectWithCustomBtn");
                        duxTextView2 = null;
                    }
                    this.f3234t = duxTextView2;
                    View view2 = this.k;
                    if (view2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("collectBtnWithCustomBtn");
                        view2 = null;
                    }
                    this.r = view2;
                    ViewGroup viewGroup4 = this.j;
                    if (viewGroup4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("llInteractiveContainer1");
                        viewGroup4 = null;
                    }
                    viewGroup4.setVisibility(8);
                    ViewGroup viewGroup5 = this.i;
                    if (viewGroup5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("llInteractiveContainer2");
                    } else {
                        viewGroup = viewGroup5;
                    }
                    viewGroup.setVisibility(0);
                    if (this.v.LIZJ) {
                        LJFF();
                    } else {
                        LIZLLL();
                        LJ();
                    }
                }
            } else if (!c1342890kwO.LIZIZ && !c1342890kwO.LIZJ) {
                ViewGroup viewGroup6 = this.w;
                if (viewGroup6 != null) {
                    viewGroup6.setVisibility(8);
                }
                ViewGroup viewGroup7 = this.j;
                if (viewGroup7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("llInteractiveContainer1");
                    viewGroup7 = null;
                }
                viewGroup7.setVisibility(8);
                ViewGroup viewGroup8 = this.i;
                if (viewGroup8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("llInteractiveContainer2");
                } else {
                    viewGroup = viewGroup8;
                }
                viewGroup.setVisibility(8);
                View view3 = this.f;
                if (view3 != null) {
                    view3.setVisibility(8);
                }
            } else {
                ViewGroup viewGroup9 = this.j;
                if (viewGroup9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("llInteractiveContainer1");
                    viewGroup9 = null;
                }
                viewGroup9.setVisibility(8);
                ViewGroup viewGroup10 = this.q;
                if (viewGroup10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("collectBtnWithCustomBtnContainer");
                    viewGroup10 = null;
                }
                viewGroup10.setVisibility(8);
                ViewGroup viewGroup11 = this.i;
                if (viewGroup11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("llInteractiveContainer2");
                } else {
                    viewGroup = viewGroup11;
                }
                viewGroup.setVisibility(0);
                if (this.v.LIZJ) {
                    LJFF();
                } else {
                    LIZLLL();
                    LJ();
                }
            }
            this.b.bl1(data);
        }
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJIJ(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJJ(this, middleware, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return BaseJediView.DefaultImpls.LJIIIZ(this, jediViewModel, subscriptionConfig, function2);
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
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, Function3<? super S1, ? super S2, ? super S3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIILLIIL(this, vm1, vm2, vm3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Function3<? super PROP1, ? super PROP2, ? super PROP3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIJJLI(this, middleware, middleware2, middleware3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super A, Unit> function2) {
        return BaseJediView.DefaultImpls.LJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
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

    public C1342830kwI(FragmentActivity context, StickerPropDetailViewModel viewModel, Lifecycle _lifecycle, Bundle bundle, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(_lifecycle, "_lifecycle");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        this.a = context;
        this.b = viewModel;
        this.c = _lifecycle;
        this.d = bundle;
        this.e = z;
        this.v = new C1342890kwO();
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, T> Disposable asyncSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends Async<? extends T>> kProperty1, SubscriptionConfig<Tuple1<Async<T>>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super Throwable, Unit> function2, Function1<? super IdentitySubscriber, Unit> function1, Function2<? super IdentitySubscriber, ? super T, Unit> function22) {
        return BaseJediView.DefaultImpls.LIZ(this, jediViewModel, kProperty1, subscriptionConfig, function2, function1, function22);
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
    public final <S extends State, A, B, C> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, SubscriptionConfig<Tuple3<A, B, C>> subscriptionConfig, Function4<? super IdentitySubscriber, ? super A, ? super B, ? super C, Unit> function4) {
        return BaseJediView.DefaultImpls.LJI(this, jediViewModel, kProperty1, kProperty12, kProperty13, subscriptionConfig, function4);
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
