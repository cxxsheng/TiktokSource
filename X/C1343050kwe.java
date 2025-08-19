package X;

import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.widget.DmtButton;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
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
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.music.ui.CheckableImageView;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ability.IAVCameraService;
import com.ss.android.ugc.aweme.services.outside.IAvOutsideAbService;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.sticker.ab.StickerHeaderOptAndQingyanExp;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.aweme.sticker.prop.presenter.StickerPropDetailState;
import com.ss.android.ugc.aweme.sticker.prop.presenter.StickerPropDetailViewModel;
import com.ss.android.ugc.aweme.sticker.prop.view.CollapsingTextView;
import com.ss.android.ugc.aweme.sticker.prop.view.StickerHeaderLoraUgcDescriptionLayout;
import com.ss.android.ugc.aweme.sticker.prop.view.StickerHeaderLoraUgcRefImageDescriptionLayout;
import com.ss.android.ugc.aweme.tools_detail.common.view.WelfareActivityView;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.text.SimpleDateFormat;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS965S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty1;

/* renamed from: X.0kwe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1343050kwe implements InterfaceC1342270kvO<NewFaceStickerBean>, BaseJediView {
    public ViewStub A;
    public View B;
    public CheckableImageView C;
    public DmtTextView D;
    public DuxTextView E;
    public StickerHeaderLoraUgcDescriptionLayout F;
    public StickerHeaderLoraUgcRefImageDescriptionLayout G;
    public Space H;
    public DmtButton H0;
    public DuxTextView I;

    /* renamed from: J, reason: collision with root package name */
    public View f3239J;
    public View K;
    public final SimpleDateFormat L;
    public int L0;
    public WelfareActivityView M;
    public NewFaceStickerBean N;

    /* renamed from: O, reason: collision with root package name */
    public ViewGroup f3240O;
    public ViewGroup P;
    public InterfaceC19319110bK P0;
    public InterfaceC1329120kaB Q;
    public final Lazy R;
    public final Lazy S;
    public View T;
    public FrameLayout U;
    public LinearLayout V;
    public final Map<String, Integer> V0;
    public View W;

    /* renamed from: X, reason: collision with root package name */
    public View f3241X;

    /* renamed from: Y, reason: collision with root package name */
    public DmtTextView f3242Y;
    public ImageView Z;
    public final FragmentActivity a;
    public final StickerPropDetailViewModel b;
    public final Lazy b1;
    public final Lifecycle c;
    public final Bundle d;
    public final String e;
    public final String f;
    public final View g;
    public final Lazy g1;
    public final boolean h;
    public boolean i;
    public RemoteImageView j;
    public ViewGroup k;
    public CollapsingTextView l;

    /* renamed from: m, reason: collision with root package name */
    public LinearLayout f3243m;
    public View n;
    public TextView o;
    public DmtTextView p;
    public final Lazy p1;
    public TextView q;
    public ViewGroup r;
    public ImageView s;

    /* renamed from: t, reason: collision with root package name */
    public TextView f3244t;
    public TextView u;
    public InterfaceC1337410knY u1;
    public TextView v;
    public TextView w;
    public TextView x;
    public ViewStub y;
    public ViewStub z;

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:276:0x04ab  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x052d  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0550  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x05b1  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0614  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x0632  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0636  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x0641  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x0647  */
    /* JADX WARN: Removed duplicated region for block: B:543:0x099b  */
    /* JADX WARN: Type inference failed for: r2v176, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v177 */
    /* JADX WARN: Type inference failed for: r2v178 */
    /* JADX WARN: Type inference failed for: r2v213, types: [com.bytedance.ies.dmt.ui.widget.DmtTextView] */
    /* JADX WARN: Type inference failed for: r2v335 */
    /* JADX WARN: Type inference failed for: r2v336 */
    /* JADX WARN: Type inference failed for: r2v46, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v49 */
    /* JADX WARN: Type inference failed for: r2v50, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v59 */
    /* JADX WARN: Type inference failed for: r6v136 */
    /* JADX WARN: Type inference failed for: r6v137 */
    /* JADX WARN: Type inference failed for: r6v138 */
    /* JADX WARN: Type inference failed for: r6v139 */
    /* JADX WARN: Type inference failed for: r6v53 */
    /* JADX WARN: Type inference failed for: r6v55, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r6v56 */
    /* JADX WARN: Type inference failed for: r6v7, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r6v70, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r6v71, types: [android.view.View[]] */
    /* JADX WARN: Type inference failed for: r6v72 */
    /* JADX WARN: Type inference failed for: r6v88, types: [com.ss.android.ugc.aweme.sticker.prop.view.StickerHeaderLoraUgcDescriptionLayout] */
    /* JADX WARN: Type inference failed for: r6v92 */
    /* JADX WARN: Type inference failed for: r7v30, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v31, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v32, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v35, types: [com.ss.android.ugc.aweme.sticker.prop.view.StickerHeaderLoraUgcRefImageDescriptionLayout] */
    /* JADX WARN: Type inference failed for: r7v36 */
    /* JADX WARN: Type inference failed for: r7v68 */
    /* JADX WARN: Type inference failed for: r8v1, types: [com.ss.android.ugc.aweme.familiar.feed.api.PropReplaceService] */
    /* JADX WARN: Type inference failed for: r8v10, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v11, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.util.List] */
    @Override // X.InterfaceC1342270kvO
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void render(com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean r26) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 2487
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1343050kwe.render(java.lang.Object):void");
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

    public final void LJIIIZ() {
        NewFaceStickerBean newFaceStickerBean = this.N;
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

    public final void LJFF(View.OnClickListener l) {
        Intrinsics.checkNotNullParameter(l, "l");
        StickerHeaderLoraUgcDescriptionLayout stickerHeaderLoraUgcDescriptionLayout = null;
        StickerHeaderLoraUgcRefImageDescriptionLayout stickerHeaderLoraUgcRefImageDescriptionLayout = null;
        if (((IAvOutsideAbService) this.p1.getValue()).abAICreationLoraUgcRefImageEnabled()) {
            StickerHeaderLoraUgcRefImageDescriptionLayout stickerHeaderLoraUgcRefImageDescriptionLayout2 = this.G;
            if (stickerHeaderLoraUgcRefImageDescriptionLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ugcLoraRefImgDesc");
            } else {
                stickerHeaderLoraUgcRefImageDescriptionLayout = stickerHeaderLoraUgcRefImageDescriptionLayout2;
            }
            stickerHeaderLoraUgcRefImageDescriptionLayout.setClickListenerForEditBtn(l);
            return;
        }
        StickerHeaderLoraUgcDescriptionLayout stickerHeaderLoraUgcDescriptionLayout2 = this.F;
        if (stickerHeaderLoraUgcDescriptionLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ugcLoraDesc");
        } else {
            stickerHeaderLoraUgcDescriptionLayout = stickerHeaderLoraUgcDescriptionLayout2;
        }
        stickerHeaderLoraUgcDescriptionLayout.setClickListenerForEditBtn(l);
    }

    public final void LJIIIIZZ(boolean z) {
        if (z) {
            View view = this.T;
            if (view != null) {
                view.setVisibility(8);
            }
            DmtButton dmtButton = this.H0;
            if (dmtButton != null) {
                dmtButton.setVisibility(0);
                return;
            }
            return;
        }
        View view2 = this.T;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        DmtButton dmtButton2 = this.H0;
        if (dmtButton2 == null) {
            return;
        }
        dmtButton2.setVisibility(8);
    }

    public final void LJ(int i) {
        String str;
        DmtButton dmtButton = this.H0;
        if (dmtButton != null) {
            this.L0 = i;
            if (i != 0) {
                if (i == 1) {
                    dmtButton.setBackgroundResource(R.drawable.__res_0x7f080a85);
                    dmtButton.setText(R.string.__res_0x7f1185fa);
                    dmtButton.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.a.getResources(), R.color.TextPrimary));
                }
            } else {
                dmtButton.setBackgroundResource(R.drawable.__res_0x7f084b17);
                dmtButton.setText(R.string.__res_0x7f11861f);
                dmtButton.setTextColor(-1);
            }
            NewFaceStickerBean newFaceStickerBean = this.N;
            if (newFaceStickerBean != null && (str = newFaceStickerBean.ownerId) != null) {
                this.V0.put(str, Integer.valueOf(i));
            }
        }
    }

    public final void LIZLLL(NewFaceStickerBean newFaceStickerBean) {
        if (IMExtensionsKt.isNonNullOrEmpty(newFaceStickerBean.ownerId) && IMExtensionsKt.isNonNullOrEmpty(newFaceStickerBean.mSecUid)) {
            if (this.L0 == 1) {
                C1339010kq8.LJIIIZ(newFaceStickerBean, false);
                LJIIIZ();
                return;
            }
            InterfaceC19319110bK interfaceC19319110bK = this.P0;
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
            String str = this.f;
            if (str == null) {
                str = "";
            }
            C1339010kq8.LJII(0, str, newFaceStickerBean.effectId, this.b.a);
            if (((IAVCameraService) this.b1.getValue()).canAddCameraWidgetPop(this.a, "prop_page", "effect", "follow")) {
                ((IAVCameraService) this.b1.getValue()).openAddCameraWidgetPop(this.a, "prop_page", "effect", "follow");
                return;
            }
            return;
        }
        DuxToast.showText(this.a, "数据错误，请重试");
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0132  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(X.C433060Grl r17) {
        /*
            Method dump skipped, instructions count: 390
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1343050kwe.LJI(X.0Grl):void");
    }

    @Override // X.InterfaceC1342490kvk
    public final void LIZ(ViewGroup container) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        LinearLayout linearLayout;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(container.getContext()), R.layout.__res_0x7f0d3745, container, true);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.U = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.i7u);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.y4__res_0x7f0aa3b5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.j = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.oi5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.k = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.d5h);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.l = (CollapsingTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.odw);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.f3243m = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._1p_res_0x7f0a04a8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.n = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.y5b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        this.o = textView;
        ViewGroup.LayoutParams layoutParams2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleTextView");
            textView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new View.OnClickListener() { // from class: X.04iC
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1213704iC.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1213704iC viewOnClickListenerC1213704iC, View view) {
                String simpleName;
                viewOnClickListenerC1213704iC.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1213704iC.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.pro10.w.StickerHeaderInfoWidget$install$1$1", "com_ss_android_ugc_aweme_sticker_prop_widget_StickerHeaderInfoWidget$install$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._14y_res_0x7f0ab69d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.p = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.w0m);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.q = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.oh__res_0x7f0a6117);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.r = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.a3_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        this.s = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._3zh_res_0x7f0ac261);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
        TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
        this.f3244t = textView2;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("usedCountTextView");
            textView2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new View.OnClickListener() { // from class: X.04iD
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1213804iD.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1213804iD viewOnClickListenerC1213804iD, View view) {
                String simpleName;
                viewOnClickListenerC1213804iD.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1213804iD.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.pro10.w.StickerHeaderInfoWidget$install$1$2", "com_ss_android_ugc_aweme_sticker_prop_widget_StickerHeaderInfoWidget$install$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.rn__res_0x7f0a74dc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, "findViewById(...)");
        this.u = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._0b__res_0x7f0aabbf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14, "findViewById(...)");
        this.v = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._1j_res_0x7f0a04a2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15, "findViewById(...)");
        this.w = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._1i_res_0x7f0a04a1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16, "findViewById(...)");
        this.x = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._46f_res_0x7f0ac9c8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17, "findViewById(...)");
        this.y = (ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._e_res_0x7f0a067f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18, "findViewById(...)");
        this.z = (ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.c_s_res_0x7f0a19ce);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19, "findViewById(...)");
        this.A = (ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.y44);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20, "findViewById(...)");
        this.B = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById21 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.y45);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById21, "findViewById(...)");
        CheckableImageView checkableImageView = (CheckableImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById21;
        Intrinsics.checkNotNullParameter(checkableImageView, "<set-?>");
        this.C = checkableImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._3a2_res_0x7f0abe82);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById22, "findViewById(...)");
        this.D = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById22;
        this.M = (WelfareActivityView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4_h_res_0x7f0aca96);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById23 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.gl7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById23, "findViewById(...)");
        this.E = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById23;
        this.V = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.pqg);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById24 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.y4c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById24, "findViewById(...)");
        this.F = (StickerHeaderLoraUgcDescriptionLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById24;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById25 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.y4d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById25, "findViewById(...)");
        this.G = (StickerHeaderLoraUgcRefImageDescriptionLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById25;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById26 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.pqh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById26, "findViewById(...)");
        this.H = (Space) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById26;
        if (this.h && (linearLayout = this.V) != null && (layoutParams = linearLayout.getLayoutParams()) != null) {
            layoutParams.width = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070e89);
        }
        this.W = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.y4y);
        this.f3241X = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._3qy_res_0x7f0ac108);
        this.f3242Y = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._3qv_res_0x7f0ac105);
        this.Z = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._3qr_res_0x7f0ac101);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById27 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.afi);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById27, "findViewById(...)");
        this.I = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById27;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById28 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.f_h_res_0x7f0a2cec);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById28, "findViewById(...)");
        this.f3239J = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById28;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById29 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.yqr);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById29, "findViewById(...)");
        this.K = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById29;
        IExternalService.Companion companion = IExternalService.Companion;
        if (IExternalService.Companion.getOrDefault$default(companion, null, 1, null).abTestService().enableFontScaleModeOutCamera() && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.pqg)) != null) {
            IExternalService.Companion.getOrDefault$default(companion, null, 1, null).abTestService().zoomView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, true);
        }
        selectNonNullSubscribe(this.b, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.sticker.prop.widget.StickerHeaderInfoWidget$registerObserver$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((StickerPropDetailState) obj).getFavoriteStateChangedEvent();
            }
        }, new SubscriptionConfig(), new ALambdaS965S0100000_28(this, 41));
        ISubscriber.DefaultImpls.selectSubscribe$default(this, this.b, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.sticker.prop.widget.StickerHeaderInfoWidget$registerObserver$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((StickerPropDetailState) obj).getCurrentProfilePortraitData();
            }
        }, null, new ALambdaS965S0100000_28(this, 42), 2, null);
        ViewGroup viewGroup = this.r;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStickerOwnerProfileView");
            viewGroup = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new DebounceOnClickListener() { // from class: X.0kwy
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view) {
                this.a.LJIIIZ();
            }
        });
        View view = this.f3241X;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new DebounceOnClickListener() { // from class: X.0kwz
                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View view2) {
                    this.a.LJIIIZ();
                }
            });
        }
        View view2 = this.B;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCollectView");
            view2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new DebounceOnClickListener() { // from class: X.0kwn
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view3) {
                C1343050kwe c1343050kwe = this.a;
                StickerPropDetailViewModel stickerPropDetailViewModel = c1343050kwe.b;
                CheckableImageView checkableImageView2 = c1343050kwe.C;
                CheckableImageView checkableImageView3 = null;
                if (checkableImageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivCollect");
                    checkableImageView2 = null;
                }
                stickerPropDetailViewModel.al1(checkableImageView2);
                CheckableImageView checkableImageView4 = this.a.C;
                if (checkableImageView4 != null) {
                    checkableImageView3 = checkableImageView4;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("ivCollect");
                }
                checkableImageView3.LJI();
            }
        });
        CheckableImageView checkableImageView2 = this.C;
        if (checkableImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivCollect");
            checkableImageView2 = null;
        }
        checkableImageView2.setOnStateChangeListener(new InterfaceC1334110kiE() { // from class: X.0kwt
            @Override // X.InterfaceC1334110kiE
            public final void onAnimationEnd() {
            }

            @Override // X.InterfaceC1334110kiE
            public final void onStateChange(int i) {
                if (i == 1) {
                    C1343050kwe c1343050kwe = this.LIZ;
                    c1343050kwe.b.bl1(c1343050kwe.N);
                }
            }
        });
        if (StickerHeaderOptAndQingyanExp.LIZ()) {
            TextView textView3 = this.f3244t;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("usedCountTextView");
                textView3 = null;
            }
            textView3.setTextSize(13.0f);
            RemoteImageView remoteImageView = this.j;
            if (remoteImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("coverImgView");
                remoteImageView = null;
            }
            ViewGroup.LayoutParams layoutParams3 = remoteImageView.getLayoutParams();
            int iDip2Px = (int) UIUtils.dip2Px(this.a, 102.0f);
            layoutParams3.height = iDip2Px;
            layoutParams3.width = iDip2Px;
            RemoteImageView remoteImageView2 = this.j;
            if (remoteImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("coverImgView");
                remoteImageView2 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(remoteImageView2, layoutParams3);
            FrameLayout frameLayout = this.U;
            if (frameLayout != null && (layoutParams2 = frameLayout.getLayoutParams()) != null) {
                layoutParams2.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 102, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                layoutParams2.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 102, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            FrameLayout frameLayout2 = this.U;
            if (frameLayout2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, layoutParams2);
            }
            FrameLayout frameLayout3 = this.U;
            if (frameLayout3 != null) {
                frameLayout3.setBackgroundResource(0);
            }
            LinearLayout linearLayout2 = this.V;
            if (linearLayout2 != null) {
                linearLayout2.setMinimumHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 90, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            LinearLayout linearLayout3 = this.V;
            if (linearLayout3 != null) {
                C1340540ksb.LIZIZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), linearLayout3);
            }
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

    public final void LJII(NewFaceStickerBean newFaceStickerBean, boolean z) {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        if (newFaceStickerBean == null || !C0GY4.LIZ(newFaceStickerBean)) {
            return;
        }
        DuxTextView duxTextView = this.I;
        View view = null;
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
            View view2 = this.f3239J;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dividerViewBelow");
                view2 = null;
            }
            view2.setVisibility(8);
        } else {
            View view3 = this.f3239J;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dividerViewBelow");
                view3 = null;
            }
            view3.setVisibility(0);
        }
        duxTextView.setVisibility(0);
        View view4 = this.K;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("spaceBelow");
        } else {
            view = view4;
        }
        view.setVisibility(8);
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

    public C1343050kwe(FragmentActivity context, StickerPropDetailViewModel viewModel, Lifecycle _lifecycle, Bundle bundle, String str, String str2, View rootView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(_lifecycle, "_lifecycle");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.a = context;
        this.b = viewModel;
        this.c = _lifecycle;
        this.d = bundle;
        this.e = str;
        this.f = str2;
        this.g = rootView;
        this.h = false;
        this.L = new SimpleDateFormat("yyyy-MM-dd", Locale.CHINA);
        this.R = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 653));
        this.S = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(530));
        this.V0 = new LinkedHashMap();
        this.b1 = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(474));
        this.g1 = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(475));
        this.p1 = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(476));
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D, E> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, KProperty1<S, ? extends E> kProperty15, SubscriptionConfig<Tuple5<A, B, C, D, E>> subscriptionConfig, Function6<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, ? super E, Unit> function6) {
        return BaseJediView.DefaultImpls.LJIIIIZZ(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, kProperty15, subscriptionConfig, function6);
    }
}
