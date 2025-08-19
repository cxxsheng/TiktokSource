package com.bytedance.alligator.tools.now.camera.shoot.zoom;

import X.C1772870w7u;
import X.C2276208pB;
import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.alligator.tools.now.camera.shoot.BaseFeatureComponent;
import com.bytedance.alligator.tools.now.camera.shoot.NowCameraShootView;
import com.bytedance.alligator.tools.now.camera.shoot.NowShootViewModel;
import com.bytedance.alligator.tools.now.camera.viewmodel.NowCameraStageViewModel;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes30.dex */
public final class NowCameraZoomComponent extends BaseFeatureComponent {
    public final NowShootViewModel LIZJ;
    public final LifecycleOwner LIZLLL;
    public TextView LJ;
    public NowCameraStageViewModel LJFF;

    public final void LIZIZ() {
        TextView textView = this.LJ;
        if (textView == null) {
            return;
        }
        C1772870w7u.LIZ(textView);
        C1772870w7u.LJI(textView, new ALambdaS919S0100000_35(this, 82));
        ViewCompat.setAccessibilityDelegate(textView, new AccessibilityDelegateCompat() { // from class: X.0wNF
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                String strReplace$default;
                CharSequence text;
                String string;
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.setClassName(Button.class.getName());
                TextView textView2 = this.a.LJ;
                if (textView2 != null && (text = textView2.getText()) != null && (string = text.toString()) != null) {
                    strReplace$default = StringsKt__StringsJVMKt.replace$default(string, "×", "倍", false, 4, (Object) null);
                } else {
                    strReplace$default = null;
                }
                info.setText(strReplace$default);
            }
        });
        this.LIZJ.g.observe(this.LIZLLL, new C2276208pB(new ALambdaS919S0100000_35(this, 83)));
        this.LIZJ.f.observe(this.LIZLLL, new C2276208pB(new ALambdaS888S0100000_4(this, 6)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NowCameraZoomComponent(Context context, NowShootViewModel shootViewModel, NowCameraShootView lifecycleOwner) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shootViewModel, "shootViewModel");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.LIZJ = shootViewModel;
        this.LIZLLL = lifecycleOwner;
    }
}
