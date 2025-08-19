package com.bytedance.android.livesdk.comp.base;

import X.InterfaceC1445080nbD;
import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes25.dex */
public abstract class AbsFragmentScene implements InterfaceC1445080nbD {
    public View a;
    public Map<Integer, View> b = new LinkedHashMap();

    public final View getMRootView() {
        return this.a;
    }

    @Override // X.InterfaceC1445080nbD
    public Context getContext() {
        View view = this.a;
        if (view != null) {
            return view.getContext();
        }
        return null;
    }

    public final void setMRootView(View view) {
        this.a = view;
    }

    @Override // X.InterfaceC1445080nbD
    public final <T extends View> T findViewById(int i) {
        if (this.b == null) {
            this.b = new LinkedHashMap();
        }
        T t2 = (T) ((LinkedHashMap) this.b).get(Integer.valueOf(i));
        if (t2 == null) {
            View view = this.a;
            if (view != null && (t2 = (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.b.put(Integer.valueOf(i), t2);
            } else {
                t2 = null;
            }
        }
        if (t2 instanceof View) {
            return t2;
        }
        return null;
    }
}
