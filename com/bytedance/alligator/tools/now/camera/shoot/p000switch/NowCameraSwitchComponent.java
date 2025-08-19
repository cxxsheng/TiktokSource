package com.bytedance.alligator.tools.now.camera.shoot.p000switch;

import X.C1772870w7u;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.alligator.tools.now.camera.shoot.BaseFeatureComponent;
import com.bytedance.alligator.tools.now.camera.shoot.NowShootViewModel;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes30.dex */
public final class NowCameraSwitchComponent extends BaseFeatureComponent {
    public final NowShootViewModel LIZJ;
    public final CoroutineScope LIZLLL;
    public ImageView LJ;
    public View LJFF;

    public final void LIZIZ() {
        ImageView imageView = this.LJ;
        if (imageView == null) {
            return;
        }
        C1772870w7u.LJI(imageView, new ALambdaS919S0100000_35(this, 78));
        BuildersKt__Builders_commonKt.launch$default(this.LIZLLL, null, null, new NowCameraSwitchComponent$init$2(this, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(this.LIZLLL, null, null, new NowCameraSwitchComponent$init$3(this, null), 3, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NowCameraSwitchComponent(Context context, NowShootViewModel shootViewModel, CoroutineScope coroutineScope) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shootViewModel, "shootViewModel");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.LIZJ = shootViewModel;
        this.LIZLLL = coroutineScope;
    }
}
