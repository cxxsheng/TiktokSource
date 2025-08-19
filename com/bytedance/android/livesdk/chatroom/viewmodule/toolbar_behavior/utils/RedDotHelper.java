package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.utils;

import X.C078V;
import X.C078W;
import X.C1673706aC;
import X.C669060Q6b;
import com.bytedance.android.livesdk.chatroom.ui.AudienceResolutionPickerDialog;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.reddot.RedDotDelegate;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS528S0200000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class RedDotHelper {
    @JvmStatic
    public static final void LIZIZ(List<? extends ExtendedToolbarButton> list, C078V c078v, TreeSet<RedDotDelegate> dotSet) {
        Intrinsics.checkNotNullParameter(dotSet, "dotSet");
        if (c078v != null && list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                LIZ(c078v, (ExtendedToolbarButton) it.next(), dotSet);
            }
        }
    }

    public static void LIZ(C078V c078v, ExtendedToolbarButton extendedToolbarButton, TreeSet dotSet) {
        C078W c078wLJIIL = c078v.LJIIL(extendedToolbarButton);
        WeakReference weakReference = new WeakReference(c078wLJIIL);
        if (c078wLJIIL != null && c078wLJIIL.q() != null) {
            if (C669060Q6b.LIZIZ.getValue().booleanValue()) {
                RedDot redDotQ = c078wLJIIL.q();
                Intrinsics.checkNotNullExpressionValue(redDotQ, "configRedDot(...)");
                ALambdaS834S0100000_3 aLambdaS834S0100000_3 = new ALambdaS834S0100000_3(weakReference, (WeakReference<AudienceResolutionPickerDialog>) 301);
                Intrinsics.checkNotNullParameter(dotSet, "dotSet");
                RedDotDelegate redDotDelegate = new RedDotDelegate(redDotQ);
                redDotDelegate.g = aLambdaS834S0100000_3;
                dotSet.add(redDotDelegate);
                redDotDelegate.b = dotSet;
                extendedToolbarButton.e = redDotDelegate;
                return;
            }
            RedDot redDotQ2 = c078wLJIIL.q();
            Intrinsics.checkNotNullExpressionValue(redDotQ2, "configRedDot(...)");
            ALambdaS528S0200000_3 aLambdaS528S0200000_3 = new ALambdaS528S0200000_3(extendedToolbarButton, c078v, 26);
            Intrinsics.checkNotNullParameter(dotSet, "dotSet");
            RedDotDelegate redDotDelegate2 = new RedDotDelegate(redDotQ2);
            redDotDelegate2.g = aLambdaS528S0200000_3;
            dotSet.add(redDotDelegate2);
            redDotDelegate2.b = dotSet;
            extendedToolbarButton.e = redDotDelegate2;
        }
    }

    @JvmStatic
    public static final void LIZJ(List<? extends ToolbarButton> list, C078V c078v, TreeSet<RedDotDelegate> dotSet, Function1<? super ToolbarButton, Boolean> function1) {
        Intrinsics.checkNotNullParameter(dotSet, "dotSet");
        if (c078v != null && list != null) {
            for (ToolbarButton toolbarButton : list) {
                if (function1 == null || !function1.invoke(toolbarButton).booleanValue()) {
                    ExtendedToolbarButton.g.getClass();
                    LIZ(c078v, C1673706aC.LIZ(toolbarButton), dotSet);
                }
            }
        }
    }
}
