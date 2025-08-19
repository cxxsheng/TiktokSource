package com.bytedance.android.bst.impl.click;

import X.C1CYQ;
import X.C2016407oN;
import android.view.View;
import com.bytedance.android.bst.impl.ext.ExtKt;
import com.bytedance.android.bst.impl.utils.UtilsKt;
import com.bytedance.android.btm.api.BtmHostDependManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class ClickCatchTask implements Runnable {
    public CallbackRunnable _d_p;
    public View a;
    public String b;
    public final boolean c;
    public final View d;
    public final boolean e;
    public final C2016407oN f;

    public final C1CYQ LIZIZ() {
        String str;
        if (this.a != null && (str = this.b) != null && str.length() != 0) {
            return new C1CYQ(UtilsKt.LIZ(), System.currentTimeMillis(), this.f);
        }
        return null;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View viewLIZ = LIZ(this.d);
        this.a = viewLIZ;
        if (viewLIZ != null) {
            TransmitHandler transmitHandler = ExtKt.LIZ;
            this.b = (String) viewLIZ.getTag(R.id.cb2);
        }
        if (BtmHostDependManager.INSTANCE.getDebug()) {
            if (this.a == null) {
                com.bytedance.android.bst.api.ext.ExtKt.LIZJ("ClickCatchTask", new ALambdaS870S0100000_39(this, 4));
            }
            if (this.b == null) {
                com.bytedance.android.bst.api.ext.ExtKt.LIZJ("ClickCatchTask", new ALambdaS870S0100000_39(this, 5));
            }
        }
    }

    public final String toString() {
        String strLIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ClickCatchTask(OriginView:");
        sb.append(ExtKt.LIZIZ(this.d));
        sb.append(",boundBtmView:");
        View view = this.a;
        if (view != null) {
            strLIZIZ = ExtKt.LIZIZ(view);
        } else {
            strLIZIZ = null;
        }
        sb.append(strLIZIZ);
        sb.append(",boundBtm:");
        sb.append(this.b);
        sb.append(") ");
        return StringBuilderCache.release(sb);
    }

    public final View LIZ(View view) {
        if (this.c) {
            TransmitHandler transmitHandler = ExtKt.LIZ;
            if (Intrinsics.areEqual(view.getTag(R.id.cb1), Boolean.TRUE)) {
                return null;
            }
        }
        TransmitHandler transmitHandler2 = ExtKt.LIZ;
        if (view.getTag(R.id.cb2) != null) {
            return view;
        }
        Object parent = view.getParent();
        if (parent == null || !(parent instanceof View)) {
            return null;
        }
        return LIZ((View) parent);
    }

    public ClickCatchTask(View view, boolean z, C2016407oN c2016407oN) {
        boolean z2;
        this.d = view;
        this.e = z;
        this.f = c2016407oN;
        if (c2016407oN == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.c = z2;
    }
}
