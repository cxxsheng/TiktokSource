package com.bytedance.android.ecom.arch.slice.render.util.touch_delegate;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import com.bytedance.android.ecom.arch.slice.render.api.SlcLogBuilder;
import com.bytedance.android.ecom.arch.slice.utils.SlcLogUtil;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS921S0100000_37;

/* loaded from: classes32.dex */
public final class SlcTouchDelegateComposite extends TouchDelegate {
    public static final Rect LIZIZ = new Rect();
    public final ArrayList<SlcHackTouchDelegate> LIZ;

    public SlcTouchDelegateComposite(View view) {
        super(LIZIZ, view);
        this.LIZ = new ArrayList<>();
    }

    public final void LIZ(SlcHackTouchDelegate slcHackTouchDelegate) {
        Iterator<SlcHackTouchDelegate> it = this.LIZ.iterator();
        while (it.hasNext()) {
            if (it.next().LJ == slcHackTouchDelegate.LJ) {
                SlcLogUtil.INSTANCE.d(new ALambdaS921S0100000_37(slcHackTouchDelegate, 7));
                it.remove();
            }
        }
        SlcLogUtil.INSTANCE.d(new ALambdaS921S0100000_37(slcHackTouchDelegate, 8));
        this.LIZ.add(slcHackTouchDelegate);
    }

    @Override // android.view.TouchDelegate
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (!(!this.LIZ.isEmpty())) {
            return false;
        }
        boolean z = false;
        for (int size = this.LIZ.size() - 1; size >= 0; size--) {
            final SlcHackTouchDelegate slcHackTouchDelegate = (SlcHackTouchDelegate) CollectionsKt___CollectionsKt.getOrNull(this.LIZ, size);
            if (slcHackTouchDelegate != null) {
                motionEvent.setLocation(x, y);
                final boolean zOnTouchEvent = slcHackTouchDelegate.onTouchEvent(motionEvent);
                SlcLogUtil.INSTANCE.d(new Function1<SlcLogBuilder, Unit>() { // from class: com.bytedance.android.ecom.arch.slice.render.util.touch_delegate.SlcTouchDelegateComposite.onTouchEvent.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(SlcLogBuilder slcLogBuilder) {
                        SlcLogBuilder slcLogBuilder2 = slcLogBuilder;
                        slcLogBuilder2.setTag("SlcTouchDelegateComposite");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("view:");
                        sb.append(slcHackTouchDelegate.LJ.hashCode());
                        sb.append("  onTouchEvent  是否能够响应:");
                        sb.append(zOnTouchEvent);
                        slcLogBuilder2.setMsg(StringBuilderCache.release(sb));
                        return Unit.INSTANCE;
                    }
                });
                if (!zOnTouchEvent) {
                    z = false;
                } else {
                    return true;
                }
            }
        }
        return z;
    }
}
