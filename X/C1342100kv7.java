package X;

import Y.ACListenerS16S0200000_2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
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
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty1;

/* renamed from: X.0kv7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1342100kv7 implements InterfaceC1342270kvO<C1342220kvJ>, BaseJediView {
    public final FragmentActivity a;
    public final Lifecycle b;
    public ViewGroup c;
    public RemoteImageView d;
    public AvatarImageWithVerify e;
    public DmtTextView f;
    public DmtTextView g;
    public ViewGroup h;
    public TextView i;
    public ImageView j;
    public ViewGroup k;
    public AvatarImageWithVerify l;

    /* renamed from: m, reason: collision with root package name */
    public DmtTextView f3231m;
    public ViewStub n;
    public View o;
    public C1342220kvJ p;

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.b;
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

    @Override // X.InterfaceC1342270kvO
    public final boolean LIZIZ(NewFaceStickerBean newFaceStickerBean) {
        return C1342040kv1.LIZIZ(newFaceStickerBean);
    }

    public final void LIZLLL(User user) {
        C2249061Cth.LIZLLL();
        C2249061Cth c2249061Cth = C2249061Cth.LJFF;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme://user/profile/");
        sb.append(user.getUid());
        C1B0H c1b0h = new C1B0H(StringBuilderCache.release(sb));
        c1b0h.LIZIZ("sec_user_id", user.getSecUid());
        c1b0h.LIZIZ("enter_from", "prop_page");
        c2249061Cth.LJIIIZ(c1b0h.LIZJ());
    }

    @Override // X.InterfaceC1342490kvk
    public final void LIZ(ViewGroup container) throws Throwable {
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(container.getContext()), R.layout.__res_0x7f0d3731, container, true);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.lgr);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.jr__res_0x7f0a42ab);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.m6q);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.e = (AvatarImageWithVerify) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.lh__res_0x7f0a4e1b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.f = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.lht);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.g = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.lf5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.h = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.lf4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.i = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.lf2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.j = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.lg9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.n = (ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.lig);
        this.o = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._1p_res_0x7f0a04a8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._1i_res_0x7f0a04a1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._1j_res_0x7f0a04a2);
    }

    @Override // X.InterfaceC1342270kvO
    public final void render(C1342220kvJ c1342220kvJ) {
        C770890U5s c770890U5sLIZJ;
        C1343780kxp c1343780kxpLIZ;
        boolean zBooleanValue;
        String strLJI;
        long jLongValue;
        C1342220kvJ data = c1342220kvJ;
        Intrinsics.checkNotNullParameter(data, "data");
        this.p = data;
        TextView textView = null;
        C0U5H c0u5hLIZJ = data.LIZJ();
        if (c0u5hLIZJ != null) {
            C1342140kvB c1342140kvBLIZIZ = c0u5hLIZJ.LIZIZ();
            if (c1342140kvBLIZIZ != null) {
                strLJI = c1342140kvBLIZIZ.LJI();
                if (strLJI == null && (strLJI = c1342140kvBLIZIZ.LJ()) == null && (strLJI = c1342140kvBLIZIZ.LIZLLL()) == null && (strLJI = c1342140kvBLIZIZ.LIZJ()) == null && (strLJI = c1342140kvBLIZIZ.LJFF()) == null && (strLJI = c1342140kvBLIZIZ.LIZIZ()) == null) {
                    strLJI = c1342140kvBLIZIZ.LIZ();
                }
            } else {
                strLJI = null;
            }
            DmtTextView dmtTextView = this.f;
            if (dmtTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleTv");
                dmtTextView = null;
            }
            dmtTextView.setText(c0u5hLIZJ.LIZLLL());
            DmtTextView dmtTextView2 = this.g;
            if (dmtTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("subTitle");
                dmtTextView2 = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            Long lLIZ = c0u5hLIZJ.LIZ();
            if (lLIZ != null) {
                jLongValue = lLIZ.longValue();
            } else {
                jLongValue = 0;
            }
            sb.append(C1HGI.LIZIZ(jLongValue));
            sb.append(' ');
            sb.append(this.a.getString(R.string.__res_0x7f1166a4));
            dmtTextView2.setText(StringBuilderCache.release(sb));
            RemoteImageView remoteImageView = this.d;
            if (remoteImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("coverLayout");
                remoteImageView = null;
            }
            FrescoHelper.bindImage(remoteImageView, strLJI);
        }
        C1342220kvJ c1342220kvJ2 = this.p;
        if (c1342220kvJ2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageTempDetailModel");
            c1342220kvJ2 = null;
        }
        C0U5H c0u5hLIZJ2 = c1342220kvJ2.LIZJ();
        if (c0u5hLIZJ2 != null && (c770890U5sLIZJ = c0u5hLIZJ2.LIZJ()) != null && (c1343780kxpLIZ = c770890U5sLIZJ.LIZ()) != null) {
            Boolean boolLIZIZ = c1343780kxpLIZ.LIZIZ();
            if (boolLIZIZ != null) {
                zBooleanValue = boolLIZIZ.booleanValue();
            } else {
                zBooleanValue = false;
            }
            if (zBooleanValue) {
                ViewGroup viewGroup = this.h;
                if (viewGroup == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAuthorProfileView");
                    viewGroup = null;
                }
                viewGroup.setVisibility(0);
                ImageView imageView = this.j;
                if (imageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAuthorArrow");
                    imageView = null;
                }
                imageView.setVisibility(8);
                AvatarImageWithVerify avatarImageWithVerify = this.e;
                if (avatarImageWithVerify == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("authorAvatar");
                    avatarImageWithVerify = null;
                }
                avatarImageWithVerify.setVisibility(8);
                TextView textView2 = this.i;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAuthorNickname");
                } else {
                    textView = textView2;
                }
                textView.setText(this.a.getString(R.string.__res_0x7f112157));
                return;
            }
            User userLIZ = c1343780kxpLIZ.LIZ();
            if (userLIZ == null) {
                return;
            }
            ViewGroup viewGroup2 = this.h;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAuthorProfileView");
                viewGroup2 = null;
            }
            viewGroup2.setVisibility(0);
            ImageView imageView2 = this.j;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAuthorArrow");
                imageView2 = null;
            }
            imageView2.setVisibility(0);
            AvatarImageWithVerify avatarImageWithVerify2 = this.e;
            if (avatarImageWithVerify2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("authorAvatar");
                avatarImageWithVerify2 = null;
            }
            avatarImageWithVerify2.setVisibility(0);
            AvatarImageWithVerify avatarImageWithVerify3 = this.e;
            if (avatarImageWithVerify3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("authorAvatar");
                avatarImageWithVerify3 = null;
            }
            RoundingParams roundingParams = avatarImageWithVerify3.getAvatarImageView().getHierarchy().getRoundingParams();
            if (roundingParams != null) {
                roundingParams.setBorderColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, R.color.__res_0x7f0600f2));
            }
            AvatarImageWithVerify avatarImageWithVerify4 = this.e;
            if (avatarImageWithVerify4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("authorAvatar");
                avatarImageWithVerify4 = null;
            }
            RoundingParams roundingParams2 = avatarImageWithVerify4.getAvatarImageView().getHierarchy().getRoundingParams();
            if (roundingParams2 != null) {
                roundingParams2.setBorderWidth(UIUtils.dip2Px(this.a, 0.5f));
            }
            AvatarImageWithVerify avatarImageWithVerify5 = this.e;
            if (avatarImageWithVerify5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("authorAvatar");
                avatarImageWithVerify5 = null;
            }
            avatarImageWithVerify5.LJFF(userLIZ.getAvatarMedium());
            AvatarImageWithVerify avatarImageWithVerify6 = this.e;
            if (avatarImageWithVerify6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("authorAvatar");
                avatarImageWithVerify6 = null;
            }
            avatarImageWithVerify6.LIZJ();
            TextView textView3 = this.i;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAuthorNickname");
                textView3 = null;
            }
            textView3.setText(userLIZ.getNickname());
            ViewGroup viewGroup3 = this.h;
            if (viewGroup3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAuthorProfileView");
                viewGroup3 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup3, new ACListenerS16S0200000_2(this, userLIZ, 728));
            if (this.k == null) {
                ViewStub viewStub = this.n;
                if (viewStub == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("plateAuthorViewStub");
                    viewStub = null;
                }
                viewStub.setLayoutResource(R.layout.__res_0x7f0d3730);
                ViewStub viewStub2 = this.n;
                if (viewStub2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("plateAuthorViewStub");
                    viewStub2 = null;
                }
                View viewInflate = viewStub2.inflate();
                Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
                ViewGroup viewGroup4 = (ViewGroup) viewInflate;
                this.k = viewGroup4;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id.m6t);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                AvatarImageWithVerify avatarImageWithVerify7 = (AvatarImageWithVerify) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                this.l = avatarImageWithVerify7;
                if (avatarImageWithVerify7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPlateAuthorAvatar");
                    avatarImageWithVerify7 = null;
                }
                avatarImageWithVerify7.setVerifyIconSize(C08SH.LIZ(16));
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id._2gl_res_0x7f0ab912);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                this.f3231m = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id._2gs_res_0x7f0ab919)).setText(R.string.__res_0x7f112157);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup4, new ACListenerS16S0200000_2(this, userLIZ, 727));
            }
            AvatarImageWithVerify avatarImageWithVerify8 = this.l;
            if (avatarImageWithVerify8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPlateAuthorAvatar");
                avatarImageWithVerify8 = null;
            }
            avatarImageWithVerify8.LJFF(userLIZ.getAvatarMedium());
            AvatarImageWithVerify avatarImageWithVerify9 = this.l;
            if (avatarImageWithVerify9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPlateAuthorAvatar");
                avatarImageWithVerify9 = null;
            }
            avatarImageWithVerify9.LIZJ();
            AvatarImageWithVerify avatarImageWithVerify10 = this.l;
            if (avatarImageWithVerify10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPlateAuthorAvatar");
                avatarImageWithVerify10 = null;
            }
            RoundingParams roundingParams3 = avatarImageWithVerify10.getAvatarImageView().getHierarchy().getRoundingParams();
            if (roundingParams3 != null) {
                roundingParams3.setBorderColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, R.color.__res_0x7f0600f2));
            }
            AvatarImageWithVerify avatarImageWithVerify11 = this.l;
            if (avatarImageWithVerify11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPlateAuthorAvatar");
                avatarImageWithVerify11 = null;
            }
            RoundingParams roundingParams4 = avatarImageWithVerify11.getAvatarImageView().getHierarchy().getRoundingParams();
            if (roundingParams4 != null) {
                roundingParams4.setBorderWidth(UIUtils.dip2Px(this.a, 0.5f));
            }
            DmtTextView dmtTextView3 = this.f3231m;
            if (dmtTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPlateAuthorName");
            } else {
                textView = dmtTextView3;
            }
            textView.setText(userLIZ.getNickname());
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

    public C1342100kv7(FragmentActivity context, Lifecycle _lifecycle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(_lifecycle, "_lifecycle");
        this.a = context;
        this.b = _lifecycle;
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

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, SubscriptionConfig<Tuple4<A, B, C, D>> subscriptionConfig, Function5<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, Unit> function5) {
        return BaseJediView.DefaultImpls.LJII(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, subscriptionConfig, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D, E> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, KProperty1<S, ? extends E> kProperty15, SubscriptionConfig<Tuple5<A, B, C, D, E>> subscriptionConfig, Function6<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, ? super E, Unit> function6) {
        return BaseJediView.DefaultImpls.LJIIIIZZ(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, kProperty15, subscriptionConfig, function6);
    }
}
