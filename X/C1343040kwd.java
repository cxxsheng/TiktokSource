package X;

import Y.ACListenerS11S0400000_16;
import Y.AObjectS165S0100000_28;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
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
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.music.ui.CheckableImageView;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ability.IAVCameraService;
import com.ss.android.ugc.aweme.services.outside.IAvOutsideAbService;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.aweme.sticker.prop.presenter.StickerPropDetailState;
import com.ss.android.ugc.aweme.sticker.prop.presenter.StickerPropDetailViewModel;
import com.ss.android.ugc.aweme.sticker.prop.view.StickerHeaderLoraUgcDescriptionLayout;
import com.ss.android.ugc.aweme.sticker.prop.view.StickerHeaderLoraUgcRefImageDescriptionLayout;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.disposables.Disposable;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.ALambdaS965S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty1;

/* renamed from: X.0kwd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1343040kwd implements InterfaceC1342270kvO<NewFaceStickerBean>, BaseJediView {
    public final ViewStub A;
    public InterfaceC1329120kaB B;
    public View C;
    public RemoteImageView D;
    public DuxTextView E;
    public View F;
    public DuxTextView G;
    public View H;
    public NewFaceStickerBean I;

    /* renamed from: J, reason: collision with root package name */
    public NewFaceStickerBean f3235J;
    public InterfaceC19319110bK K;
    public int L;
    public final Map<String, Integer> M;
    public final Lazy N;

    /* renamed from: O, reason: collision with root package name */
    public final Lazy f3236O;
    public final Lazy P;
    public final Lazy Q;
    public final SimpleDateFormat R;
    public C1343110kwk S;
    public String T;
    public final FragmentActivity a;
    public final StickerPropDetailViewModel b;
    public final Lifecycle c;
    public final Bundle d;
    public final InterfaceC1343290kx2 e;
    public final View f;
    public RemoteImageView g;
    public FrameLayout h;
    public TextView i;
    public TextView j;
    public ImageView k;
    public CheckableImageView l;

    /* renamed from: m, reason: collision with root package name */
    public DuxTextView f3237m;
    public DuxTextView n;
    public ImageView o;
    public StickerHeaderLoraUgcDescriptionLayout p;
    public StickerHeaderLoraUgcRefImageDescriptionLayout q;
    public ViewStub r;
    public ViewGroup s;

    /* renamed from: t, reason: collision with root package name */
    public ViewStub f3238t;
    public ViewGroup u;
    public View v;
    public View w;
    public ViewGroup x;
    public ViewStub y;
    public InterfaceC1337410knY z;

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

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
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

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    public final void LJIIJ() {
        NewFaceStickerBean newFaceStickerBean = this.I;
        if (newFaceStickerBean != null && IMExtensionsKt.isNonNullOrEmpty(newFaceStickerBean.ownerId) && IMExtensionsKt.isNonNullOrEmpty(newFaceStickerBean.ownerName)) {
            C1339010kq8.LJFF(newFaceStickerBean.ownerId, Integer.valueOf(newFaceStickerBean.ownerFollowStatus), newFaceStickerBean.id, this.b.a);
            C2249061Cth.LIZLLL();
            C2249061Cth c2249061Cth = C2249061Cth.LJFF;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("aweme://user/profile/");
            sb.append(newFaceStickerBean.ownerId);
            C1B0H c1b0h = new C1B0H(StringBuilderCache.release(sb));
            c1b0h.LIZIZ("sec_user_id", newFaceStickerBean.mSecUid);
            c1b0h.LIZIZ("enter_from", "prop_page");
            c1b0h.LIZ(1, "is_prop_creator");
            c2249061Cth.LJIIIZ(c1b0h.LIZJ());
        }
    }

    @Override // X.InterfaceC1342270kvO
    public final boolean LIZIZ(NewFaceStickerBean newFaceStickerBean) {
        return C1342040kv1.LIZIZ(newFaceStickerBean);
    }

    public final boolean LJIIIZ(NewFaceStickerBean newFaceStickerBean) {
        String str;
        if (newFaceStickerBean != null) {
            str = newFaceStickerBean.ownerId;
        } else {
            str = null;
        }
        boolean zEquals = TextUtils.equals(str, "96972139640");
        if (newFaceStickerBean == null || !this.S.LIZIZ || zEquals || TextUtils.isEmpty(newFaceStickerBean.ownerId) || TextUtils.isEmpty(newFaceStickerBean.ownerName)) {
            return false;
        }
        ViewGroup viewGroup = this.u;
        if (viewGroup != null && viewGroup.getVisibility() == 0) {
            return false;
        }
        return true;
    }

    public final void LJFF(int i) {
        String str;
        View view = this.w;
        if (view != null) {
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jel);
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jci);
            this.L = i;
            if (i != 0) {
                if (i == 1) {
                    view.setBackgroundResource(R.drawable.__res_0x7f080a85);
                    if (textView != null) {
                        textView.setText(this.a.getString(R.string.__res_0x7f1185fa));
                        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.a.getResources(), R.color.TextPrimary));
                    }
                    if (imageView != null) {
                        imageView.setVisibility(8);
                    }
                }
            } else {
                view.setBackgroundResource(R.drawable.__res_0x7f084b17);
                if (textView != null) {
                    textView.setText(this.a.getString(R.string.__res_0x7f113855));
                    textView.setTextColor(-1);
                }
            }
            NewFaceStickerBean newFaceStickerBean = this.I;
            if (newFaceStickerBean != null && (str = newFaceStickerBean.ownerId) != null) {
                this.M.put(str, Integer.valueOf(i));
            }
        }
    }

    public final void LJII(boolean z) {
        int iLIZ;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        if (!this.S.LJIIIZ) {
            return;
        }
        DuxTextView duxTextView = this.G;
        if (duxTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("aigcWarningView");
            duxTextView = null;
        }
        if (z) {
            if (TiktokSkinHelper.isNightMode()) {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0DFFFFFF");
            } else {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#08000000");
            }
            duxTextView.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
            iLIZ = C08SH.LIZ(16);
        } else {
            iLIZ = C08SH.LIZ(0);
        }
        View view = this.H;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dividerViewBelow");
            view = null;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.bottomMargin = iLIZ;
        }
        duxTextView.setVisibility(0);
    }

    public final void LJIIIIZZ(boolean z) {
        NewFaceStickerBean newFaceStickerBean;
        String str;
        if (this.S.LJIIIIZZ) {
            View view = this.v;
            if (view != null) {
                view.setVisibility(8);
            }
            View view2 = this.w;
            if (view2 != null) {
                view2.setVisibility(8);
                return;
            }
            return;
        }
        if (z && (newFaceStickerBean = this.I) != null && (str = newFaceStickerBean.mSecUid) != null && StringExtKt.isNotNullOrEmpty(str)) {
            View view3 = this.v;
            if (view3 != null) {
                view3.setVisibility(8);
            }
            View view4 = this.w;
            if (view4 != null) {
                view4.setVisibility(0);
                return;
            }
            return;
        }
        View view5 = this.v;
        if (view5 != null) {
            view5.setVisibility(0);
        }
        View view6 = this.w;
        if (view6 == null) {
            return;
        }
        view6.setVisibility(8);
    }

    public final void LJ(NewFaceStickerBean newFaceStickerBean) {
        if (IMExtensionsKt.isNonNullOrEmpty(newFaceStickerBean.ownerId) && IMExtensionsKt.isNonNullOrEmpty(newFaceStickerBean.mSecUid)) {
            if (this.L == 1) {
                C1339010kq8.LJIIIZ(newFaceStickerBean, false);
                LJIIJ();
                return;
            }
            InterfaceC19319110bK interfaceC19319110bK = this.K;
            if (interfaceC19319110bK != null) {
                C19358810hj c19358810hj = new C19358810hj();
                c19358810hj.LIZJ(newFaceStickerBean.ownerId);
                c19358810hj.LIZIZ(newFaceStickerBean.mSecUid);
                C19358710hi c19358710hi = c19358810hj.LIZ;
                c19358710hi.LIZJ = 1;
                c19358710hi.LJI = "sticker_detail_follow";
                c19358710hi.LIZLLL = 78;
                c19358710hi.LJ = -1;
                interfaceC19319110bK.LJIIZILJ(c19358810hj.LIZ());
            }
            String str = this.T;
            if (str == null) {
                str = "";
            }
            C1339010kq8.LJII(0, str, newFaceStickerBean.effectId, this.b.a);
            if (((IAVCameraService) this.N.getValue()).canAddCameraWidgetPop(this.a, "prop_page", "effect", "follow")) {
                ((IAVCameraService) this.N.getValue()).openAddCameraWidgetPop(this.a, "prop_page", "effect", "follow");
                return;
            }
            return;
        }
        DuxToast.showText(this.a, "数据错误，请重试");
    }

    public final void LJI(C433060Grl c433060Grl) {
        String str;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        List<String> urlListImpl;
        ViewGroup.LayoutParams layoutParams;
        IExternalService.Companion companion = IExternalService.Companion;
        String str2 = null;
        if (IExternalService.Companion.getOrDefault$default(companion, null, 1, null).abTestService().aiPortraitDisplayAdjust()) {
            return;
        }
        AiProfileModelResponse aiProfileModelResponse = c433060Grl.LIZ;
        if (aiProfileModelResponse != null && ((aiProfileModelResponse.getModel() != null || IExternalService.Companion.getOrDefault$default(companion, null, 1, null).abTestService().isSupportLoraManagerEntranceOpt()) && c433060Grl.LIZIZ)) {
            ViewGroup viewGroup = this.s;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
            AiPortraitModelStruct model = aiProfileModelResponse.getModel();
            if (this.u == null) {
                ViewStub viewStub = this.f3238t;
                if (viewStub == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mProfilePortraitEntrance");
                    viewStub = null;
                }
                View viewInflate = viewStub.inflate();
                Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
                this.u = (ViewGroup) viewInflate;
            }
            ViewGroup viewGroup2 = this.u;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(0);
                SimpleDraweeView simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.y4__res_0x7f0aa3b7);
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.y4__res_0x7f0aa3b8);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.z2n);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.y2v);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setPadding(0, 0, 0, 0);
                }
                TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.y5a);
                if (textView2 != null) {
                    textView2.setMinHeight(0);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.y4_);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null && (layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getLayoutParams()) != null) {
                    layoutParams.height = C08SH.LIZ(16);
                    layoutParams.width = C08SH.LIZ(16);
                }
                List<String> loraMultiPortraitEffectBlockList = IExternalService.Companion.getOrDefault$default(companion, null, 1, null).abTestService().getLoraMultiPortraitEffectBlockList();
                NewFaceStickerBean newFaceStickerBean = this.I;
                if (newFaceStickerBean != null) {
                    str2 = newFaceStickerBean.effectId;
                }
                if (!CollectionsKt___CollectionsKt.contains(loraMultiPortraitEffectBlockList, str2)) {
                    C1343060kwf c1343060kwf = C1343060kwf.LIZ;
                    FragmentActivity fragmentActivity = this.a;
                    Intrinsics.checkNotNull(simpleDraweeView);
                    AiPortraitModelStruct model2 = aiProfileModelResponse.getModel();
                    c1343060kwf.getClass();
                    C1343060kwf.LIZ(fragmentActivity, simpleDraweeView, model2);
                    textView.setVisibility(8);
                } else if (model != null) {
                    UrlStruct coverImpl = model.getCoverImpl();
                    if (coverImpl == null || (urlListImpl = coverImpl.getUrlListImpl()) == null || (str = urlListImpl.get(0)) == null) {
                        str = "";
                    }
                    FrescoHelper.bindImage(simpleDraweeView, str);
                    long jLongValue = Long.valueOf(model.getCreateTimeImpl()).longValue();
                    textView.setVisibility(0);
                    FragmentActivity fragmentActivity2 = this.a;
                    SimpleDateFormat simpleDateFormat = this.R;
                    Date date = new Date();
                    date.setTime(jLongValue * 1000);
                    textView.setText(fragmentActivity2.getString(R.string.__res_0x7f1123b2, simpleDateFormat.format(date)));
                    ViewGroup.LayoutParams layoutParams2 = textView.getLayoutParams();
                    if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                        marginLayoutParams.topMargin = C08SH.LIZ(0);
                    }
                    textView.setMinHeight(0);
                }
                LJII(true);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup2, new ACListenerS11S0400000_16(viewGroup2, model, this, aiProfileModelResponse, 4));
            }
            C1339010kq8.LIZ();
            return;
        }
        ViewGroup viewGroup3 = this.u;
        if (viewGroup3 != null) {
            viewGroup3.setVisibility(8);
        }
    }

    @Override // X.InterfaceC1342490kvk
    public final void LIZ(ViewGroup container) throws Throwable {
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(container.getContext()), R.layout.__res_0x7f0d372d, container, true);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.y4__res_0x7f0aa3b5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.g = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.i7u);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.h = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.y5b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.i = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._3zh_res_0x7f0ac261);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.j = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.khc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.k = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.y45);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.l = (CheckableImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.gl7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.f3237m = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.rn__res_0x7f0a74dc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.n = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.y4c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.p = (StickerHeaderLoraUgcDescriptionLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.y4d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.q = (StickerHeaderLoraUgcRefImageDescriptionLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._46f_res_0x7f0ac9c8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        this.r = (ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._e_res_0x7f0a067f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
        this.f3238t = (ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.pqg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, "findViewById(...)");
        this.x = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.y43);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14, "findViewById(...)");
        this.o = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.c_s_res_0x7f0a19ce);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15, "findViewById(...)");
        this.y = (ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.afi);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16, "findViewById(...)");
        this.G = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.f_h_res_0x7f0a2cec);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17, "findViewById(...)");
        this.H = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17;
        String string = this.d.getString("previous_page", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.T = string;
        selectNonNullSubscribe(this.b, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.sticker.prop.widget.half.HalfStickerHeaderInfoWidget$registerObserver$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((StickerPropDetailState) obj).getFavoriteStateChangedEvent();
            }
        }, new SubscriptionConfig(), new ALambdaS965S0100000_28(this, 45));
        ISubscriber.DefaultImpls.selectSubscribe$default(this, this.b, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.sticker.prop.widget.half.HalfStickerHeaderInfoWidget$registerObserver$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((StickerPropDetailState) obj).getCurrentProfilePortraitData();
            }
        }, null, new ALambdaS965S0100000_28(this, 46), 2, null);
        InterfaceC19319110bK interfaceC19319110bKLIZJ = C19471010zp.LIZIZ.LIZJ();
        interfaceC19319110bKLIZJ.LJIIIZ(new InterfaceC19359610hr() { // from class: X.0kwm
            @Override // X.InterfaceC19359610hr
            public final void onFollowFail(Exception exc) {
                DuxToast.showText(this.a.a, "操作失败，请重试");
            }

            @Override // X.InterfaceC19359610hr
            public final void onFollowSuccess(FollowStatus followStatus) {
                this.a.LJFF(followStatus.getFollowStatus());
            }
        });
        C556160Lkp.LIZ.LJJJ(C08CP.LIZ(new ALambdaS912S0100000_28(this, 383)), new AObjectS165S0100000_28(this, 103));
        this.K = interfaceC19319110bKLIZJ;
        CheckableImageView checkableImageView = this.l;
        FrameLayout frameLayout = null;
        if (checkableImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivCollect");
            checkableImageView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(checkableImageView, new DebounceOnClickListener() { // from class: X.0kwo
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view) {
                C1343040kwd c1343040kwd = this.a;
                StickerPropDetailViewModel stickerPropDetailViewModel = c1343040kwd.b;
                CheckableImageView checkableImageView2 = c1343040kwd.l;
                CheckableImageView checkableImageView3 = null;
                if (checkableImageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivCollect");
                    checkableImageView2 = null;
                }
                stickerPropDetailViewModel.al1(checkableImageView2);
                CheckableImageView checkableImageView4 = this.a.l;
                if (checkableImageView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivCollect");
                } else {
                    checkableImageView3 = checkableImageView4;
                }
                checkableImageView3.LJI();
            }
        });
        CheckableImageView checkableImageView2 = this.l;
        if (checkableImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivCollect");
            checkableImageView2 = null;
        }
        checkableImageView2.setOnStateChangeListener(new InterfaceC1334110kiE() { // from class: X.0kwu
            @Override // X.InterfaceC1334110kiE
            public final void onAnimationEnd() {
            }

            @Override // X.InterfaceC1334110kiE
            public final void onStateChange(int i) {
                if (i == 1) {
                    C1343040kwd c1343040kwd = this.LIZ;
                    c1343040kwd.b.bl1(c1343040kwd.I);
                }
            }
        });
        ImageView imageView = this.k;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shareBtn");
            imageView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new DebounceOnClickListener() { // from class: X.0kwp
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view) {
                ImageView imageView2 = this.a.k;
                if (imageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("shareBtn");
                    imageView2 = null;
                }
                if (imageView2.getAlpha() < 1.0E-6f) {
                    return;
                }
                this.a.b.el1();
            }
        });
        DebounceOnClickListener debounceOnClickListener = new DebounceOnClickListener() { // from class: X.0kwx
            {
                super(1200L);
            }

            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view) {
                this.a.e.LIZ();
            }
        };
        if (((IAvOutsideAbService) this.Q.getValue()).abAICreationLoraUgcRefImageEnabled()) {
            StickerHeaderLoraUgcRefImageDescriptionLayout stickerHeaderLoraUgcRefImageDescriptionLayout = this.q;
            if (stickerHeaderLoraUgcRefImageDescriptionLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ugcLoraRefImgDesc");
                stickerHeaderLoraUgcRefImageDescriptionLayout = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(stickerHeaderLoraUgcRefImageDescriptionLayout, debounceOnClickListener);
        } else {
            StickerHeaderLoraUgcDescriptionLayout stickerHeaderLoraUgcDescriptionLayout = this.p;
            if (stickerHeaderLoraUgcDescriptionLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ugcLoraDesc");
                stickerHeaderLoraUgcDescriptionLayout = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(stickerHeaderLoraUgcDescriptionLayout, debounceOnClickListener);
        }
        IExternalService.Companion companion = IExternalService.Companion;
        if (IExternalService.Companion.getOrDefault$default(companion, null, 1, null).abTestService().enableFontScaleModeOutCamera()) {
            ViewGroup viewGroup = this.x;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickerInfoContainer");
                viewGroup = null;
            }
            IExternalService.Companion.getOrDefault$default(companion, null, 1, null).abTestService().zoomViewGroup(viewGroup, true, false);
            FrameLayout frameLayout2 = this.h;
            if (frameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("coverImageViewContainer");
            } else {
                frameLayout = frameLayout2;
            }
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = C08SH.LIZ(83);
                layoutParams.width = C08SH.LIZ(83);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0071  */
    /* JADX WARN: Type inference failed for: r10v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r10v11, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r10v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r10v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v5, types: [com.ss.android.ugc.aweme.sticker.prop.view.StickerHeaderLoraUgcRefImageDescriptionLayout] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v3, types: [android.view.View, com.ss.android.ugc.aweme.sticker.prop.view.StickerHeaderLoraUgcDescriptionLayout] */
    /* JADX WARN: Type inference failed for: r9v4 */
    @Override // X.InterfaceC1342270kvO
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void render(com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean r20) {
        /*
            Method dump skipped, instructions count: 1583
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1343040kwd.render(java.lang.Object):void");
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

    public static final boolean LIZLLL(NewFaceStickerBean newFaceStickerBean, final C1343040kwd c1343040kwd, String str, final String str2, String str3, final boolean z) {
        DuxTextView duxTextView;
        if (str2.length() == 0) {
            return false;
        }
        if (StringExtKt.isNotNullOrEmpty(newFaceStickerBean.effectId) || StringExtKt.isNotNullOrEmpty(newFaceStickerBean.activityTitle)) {
            Uri.Builder builderBuildUpon = Uri.parse(str2).buildUpon();
            if (!TextUtils.isEmpty(newFaceStickerBean.effectId)) {
                builderBuildUpon.appendQueryParameter("prop_id", newFaceStickerBean.effectId);
            }
            if (!TextUtils.isEmpty(newFaceStickerBean.activityTitle)) {
                builderBuildUpon.appendQueryParameter(MiPushMessage.KEY_TITLE, newFaceStickerBean.activityTitle);
            }
            str2 = builderBuildUpon.toString();
        }
        Intrinsics.checkNotNull(str2);
        if (!Fresco.hasBeenInitialized()) {
            ToolsLogUtil.d(C1DWT.LIZIZ, "loadIconUrl init fresco");
            Fresco.initialize(c1343040kwd.a, null, null);
        }
        if (str.length() > 0) {
            FrescoHelper.bindImage(c1343040kwd.D, str);
        }
        if (str3.length() > 0 && (duxTextView = c1343040kwd.E) != null) {
            duxTextView.setText(str3);
        }
        View view = c1343040kwd.C;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new DebounceOnClickListener() { // from class: X.0kwv
                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View view2) {
                    this.a.b.Zk1(str2, z);
                }
            });
        }
        return true;
    }

    public C1343040kwd(FragmentActivity context, StickerPropDetailViewModel viewModel, Lifecycle _lifecycle, Bundle bundle, C1341950kus actionConfig, View rootView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(_lifecycle, "_lifecycle");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(actionConfig, "actionConfig");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.a = context;
        this.b = viewModel;
        this.c = _lifecycle;
        this.d = bundle;
        this.e = actionConfig;
        this.f = rootView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.fws);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.A = (ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.M = new LinkedHashMap();
        this.N = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(476));
        this.f3236O = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(531));
        this.P = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(479));
        this.Q = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(478));
        this.R = new SimpleDateFormat("yyyy-MM-dd", Locale.CHINA);
        this.S = new C1343110kwk();
        this.T = "";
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
