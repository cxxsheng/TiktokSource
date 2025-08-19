package com.bytedance.android.ec.core.bullet.views;

import X.C1548770qIS;
import X.C1552380qOH;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class BulletOpenPanelControl {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final Context context, final C1552380qOH config, final Function1 function1, final Function1 function12) {
        final FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            if (config.LIZJ == 1) {
                C1548770qIS c1548770qIS = BulletUIContainerDialogFragment.Companion;
                String str = config.LJIILIIL;
                c1548770qIS.getClass();
                BulletUIContainerDialogFragment bulletUIContainerDialogFragmentLIZ = C1548770qIS.LIZ(str);
                if (bulletUIContainerDialogFragmentLIZ != null) {
                    bulletUIContainerDialogFragmentLIZ.hideAndWaitResume(new Function0<Unit>() { // from class: com.bytedance.android.ec.core.bullet.views.BulletOpenPanelControl$showBulletPanel$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            BulletUIContainerDialogFragment bulletUIContainerDialogFragment = new BulletUIContainerDialogFragment();
                            bulletUIContainerDialogFragment.initBaseParams(fragmentActivity, config, function1, function12);
                            bulletUIContainerDialogFragment.show(((FragmentActivity) context).getSupportFragmentManager(), "BulletUIContainerDialogFragment");
                            return Unit.INSTANCE;
                        }
                    });
                    return;
                }
                return;
            }
            BulletUIContainerDialogFragment bulletUIContainerDialogFragment = new BulletUIContainerDialogFragment();
            bulletUIContainerDialogFragment.initBaseParams(fragmentActivity, config, function1, function12);
            bulletUIContainerDialogFragment.show(((FragmentActivity) context).getSupportFragmentManager(), "BulletUIContainerDialogFragment");
        }
    }
}
