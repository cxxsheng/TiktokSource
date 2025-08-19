package X;

import Y.ACListenerS50S0100000_13;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.creativex.mediaimport.repository.api.IFolderItem;
import com.bytedance.creativex.mediaimport.view.internal.main.MaterialSelectView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ecommerce.util.ECommerceMobHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MBd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C568460MBd extends MaterialSelectView {
    public final LifecycleOwner LJJI;
    public final InterfaceC568100M9t<InterfaceC568000M9j, IFolderItem> LJJIFFI;
    public final C0MB5 LJJII;

    @Override // com.bytedance.creativex.mediaimport.view.internal.main.MaterialSelectView
    public final ViewGroup LJII(ViewGroup root) throws Throwable {
        Intrinsics.checkNotNullParameter(root, "root");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(root.getContext()), R.layout.__res_0x7f0d0f30, root, true);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.bytedance.creativex.mediaimport.view.internal.main.MaterialSelectView
    public final void LJ(Function0<Unit> onViewReady) throws Throwable {
        InterfaceC568420MAz<InterfaceC568000M9j> interfaceC568420MAzLIZ;
        InterfaceC568440MBb<C0M99> interfaceC568440MBbLJ;
        MutableLiveData mutableLiveDataLIZIZ;
        InterfaceC568420MAz<InterfaceC568000M9j> interfaceC568420MAzLIZ2;
        MutableLiveData mutableLiveDataUb;
        MutableLiveData mutableLiveDataQ71;
        Intrinsics.checkNotNullParameter(onViewReady, "onViewReady");
        super.LJ(onViewReady);
        C418110GKw c418110GKw = C418110GKw.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECommerceMaterialSelectView: enableShowUploadGuidance:true,isFromCommentScene:");
        sb.append(this.LJJII.LIZ);
        C1G59.LJIILJJIL(c418110GKw, "ecommerce", StringBuilderCache.release(sb));
        ViewGroup root = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LIZJ(), R.id._3yh_res_0x7f0ac239);
        Intrinsics.checkNotNull(root);
        Intrinsics.checkNotNullParameter(root, "root");
        InterfaceC568100M9t<InterfaceC568000M9j, IFolderItem> interfaceC568100M9t = this.LJJIFFI;
        ViewGroup viewGroup = null;
        if (interfaceC568100M9t != null) {
            interfaceC568420MAzLIZ = interfaceC568100M9t.LIZ();
        } else {
            interfaceC568420MAzLIZ = null;
        }
        C568470MBe c568470MBe = new C568470MBe(root, interfaceC568420MAzLIZ, this.LJJI, new ALambdaS897S0100000_13(this, 135));
        ViewGroup viewGroup2 = c568470MBe.LIZ;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup2.getContext()), R.layout.__res_0x7f0d0f41, viewGroup2, true);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup3 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        c568470MBe.LJ = viewGroup3;
        if (c568470MBe.LIZLLL.LIZ) {
            if (viewGroup3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentView");
                viewGroup3 = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id._3x9_res_0x7f0ac22d);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            ConstraintLayout constraintLayout = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            c568470MBe.LJFF = constraintLayout;
            if (constraintLayout != null) {
                constraintLayout.setVisibility(0);
            }
            ECommerceMobHelper.LIZJ(c568470MBe.LIZLLL.LIZIZ);
            ViewGroup viewGroup4 = c568470MBe.LJ;
            if (viewGroup4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentView");
            } else {
                viewGroup = viewGroup4;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._3x8_res_0x7f0ac22c);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS50S0100000_13(c568470MBe, 85));
            InterfaceC568420MAz<InterfaceC568000M9j> interfaceC568420MAz = c568470MBe.LIZIZ;
            if (interfaceC568420MAz != null && (mutableLiveDataQ71 = interfaceC568420MAz.Q71()) != null) {
                mutableLiveDataQ71.observe(c568470MBe.LIZJ, new C1170304bC(new ALambdaS897S0100000_13(c568470MBe, 132)));
            }
        }
        if (this.LJJII.LIZ) {
            InterfaceC568100M9t<InterfaceC568000M9j, IFolderItem> interfaceC568100M9t2 = this.LJJIFFI;
            if (interfaceC568100M9t2 != null && (interfaceC568420MAzLIZ2 = interfaceC568100M9t2.LIZ()) != null && (mutableLiveDataUb = interfaceC568420MAzLIZ2.ub()) != null) {
                mutableLiveDataUb.observe(this.LJJI, new C509200JrH(new ALambdaS897S0100000_13(this, 133)));
            }
            InterfaceC568100M9t<InterfaceC568000M9j, IFolderItem> interfaceC568100M9t3 = this.LJJIFFI;
            if (interfaceC568100M9t3 != null && (interfaceC568440MBbLJ = interfaceC568100M9t3.LJ()) != null && (mutableLiveDataLIZIZ = interfaceC568440MBbLJ.LIZIZ()) != null) {
                mutableLiveDataLIZIZ.observe(this.LJJI, new C509200JrH(new ALambdaS897S0100000_13(this, 134)));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C568460MBd(ViewGroup root, LifecycleOwner lifecycleOwner, C568050M9o c568050M9o, Function1 function1, Function1 function12) {
        super(root, lifecycleOwner, c568050M9o, function1);
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.LJJI = lifecycleOwner;
        this.LJJIFFI = c568050M9o;
        C0MB5 c0mb5 = new C0MB5(0);
        this.LJJII = c0mb5;
        function12.invoke(c0mb5);
    }
}
