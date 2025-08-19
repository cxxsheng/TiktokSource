package com.bytedance.android.accessibilityLib_Core.base.largertoucharea;

import android.graphics.Rect;
import android.os.Build;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import com.bytedance.android.accessibilityLib_Core.tool.AccessibilityCommonToolExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class TouchDelegateComposite extends TouchDelegate {
    public final ConcurrentHashMap<WeakReference<View>, TouchDelegate> LIZ;

    @Override // android.view.TouchDelegate
    public final boolean onTouchExplorationHoverEvent(final MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return LIZ(event, new Function1<TouchDelegate, Boolean>() { // from class: com.bytedance.android.accessibilityLib_Core.base.largertoucharea.TouchDelegateComposite.onTouchExplorationHoverEvent.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(TouchDelegate touchDelegate) {
                boolean zOnTouchExplorationHoverEvent;
                TouchDelegate it = touchDelegate;
                Intrinsics.checkNotNullParameter(it, "it");
                if (Build.VERSION.SDK_INT >= 29) {
                    zOnTouchExplorationHoverEvent = it.onTouchExplorationHoverEvent(event);
                } else {
                    zOnTouchExplorationHoverEvent = false;
                }
                return Boolean.valueOf(zOnTouchExplorationHoverEvent);
            }
        });
    }

    @Override // android.view.TouchDelegate
    public final boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return LIZ(event, new ALambdaS897S0100000_13(event, 17));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TouchDelegateComposite(View parentView, Rect emptyRect) {
        super(emptyRect, parentView);
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        Intrinsics.checkNotNullParameter(emptyRect, "emptyRect");
        this.LIZ = new ConcurrentHashMap<>();
    }

    public final boolean LIZ(MotionEvent motionEvent, Function1<? super TouchDelegate, Boolean> function1) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        boolean z = false;
        for (Map.Entry<WeakReference<View>, TouchDelegate> entry : this.LIZ.entrySet()) {
            motionEvent.setLocation(x, y);
            View view = entry.getKey().get();
            if (view != null && view.getVisibility() == 0) {
                if (!function1.invoke(entry.getValue()).booleanValue() && !z) {
                    z = false;
                } else {
                    z = true;
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("callEvent result = ");
            sb.append(z);
            sb.append(",x = ");
            sb.append(x);
            sb.append(",y = ");
            sb.append(y);
            AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb));
        }
        return z;
    }
}
