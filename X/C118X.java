package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.mate.obd.ui.MateObdFirstFragment;
import com.ss.android.ugc.aweme.mate.obd.utils.MateObdStateUtils;
import com.ss.android.ugc.aweme.mate.obd.vm.MateObdPagingVM;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.share.PublishSuccessPopViewTrigger;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.118X, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C118X extends AbstractC19823812aX<BottomSheetDialogFragment> {
    public boolean b;

    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
    public final Object LIZLLL(C112J context) {
        C118Y c118y;
        Intrinsics.checkNotNullParameter(context, "context");
        LifecycleOwner lifecycleOwner = C1025110cfq.LIZIZ;
        if (lifecycleOwner != null) {
            C788130Up6.LIZ.getClass();
            c118y = (C118Y) C788130Up6.LJFF(C118Y.class, lifecycleOwner);
        } else {
            c118y = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IFamiliarBaseAbility result = ");
        sb.append(c118y);
        StringBuilderCache.release(sb);
        if (c118y == null) {
            return null;
        }
        Fragment fragment = c118y.getFragment();
        ((MateObdPagingVM) ViewModelProviders.of(fragment).get(MateObdPagingVM.class)).al1().observe(fragment, new C03JM(new ALambdaS511S0200000_38(c118y, this, 90)));
        MateObdFirstFragment mateObdFirstFragment = new MateObdFirstFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("key_mate_obd_scene", 4);
        bundle.putString("enter_from", "homepage_familiar");
        mateObdFirstFragment.setArguments(bundle);
        mateObdFirstFragment.show(fragment.getChildFragmentManager(), "MateObdFirstFragment");
        return mateObdFirstFragment;
    }

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        PublishSuccessPopViewTrigger publishSuccessPopViewTrigger = PublishSuccessPopViewTrigger.LIZ;
        publishSuccessPopViewTrigger.getClass();
        C16EX c16ex = (C16EX) PopViewManager.LIZLLL(C0LNW.LIZ(publishSuccessPopViewTrigger));
        if (c16ex == null) {
            return false;
        }
        FragmentActivity fragmentActivityLIZJ = context.LIZJ();
        if (!FamiliarTabService.INSTANCE.baseService().LLIIL(fragmentActivityLIZJ) || IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).modelService().videoPublishEditModelService().isQuickShareToStory(c16ex.LIZLLL)) {
            return false;
        }
        if (fragmentActivityLIZJ instanceof LifecycleOwner) {
            C788130Up6.LIZ.getClass();
            C1BSN c1bsn = (C1BSN) C788130Up6.LJFF(C1BSN.class, fragmentActivityLIZJ);
            if (c1bsn == null || !c1bsn.isHasLandedToFamiliarAfterPublish()) {
                return false;
            }
        }
        C118W c118w = C118W.LIZIZ;
        if (c118w.isObdRunningInFamiliarTab() || c118w.LJI()) {
            return false;
        }
        return MateObdStateUtils.LIZLLL();
    }
}
