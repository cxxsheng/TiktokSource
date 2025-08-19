package com.bytedance.android.annie.container.fragment.flavor.fail;

import X.AbstractC1438710nQw;
import X.C1539540q3Z;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.container.fragment.flavor.fail.FailSubFragmentProxy;
import com.bytedance.android.annie.util.ThreadUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public abstract class FailSubFragmentProxy extends AbstractC1438710nQw {
    public View LIZLLL;
    public Function0<Unit> LJ;
    public Function0<Unit> LJFF;
    public final Map<String, String> LJI;

    public abstract void LJFF(View view, Function0<Unit> function0);

    @Override // X.AbstractC1438710nQw
    public final void LIZLLL() {
        ThreadUtils.LIZJ(new Runnable() { // from class: X.0q32
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FailSubFragmentProxy failSubFragmentProxy = this.a;
                if (failSubFragmentProxy.LIZLLL == null) {
                    failSubFragmentProxy.LIZ();
                }
                super/*X.0nQw*/.LIZLLL();
            }
        });
    }

    @Override // X.AbstractC1438710nQw
    public final View LIZ() {
        View viewLIZ = super.LIZ();
        this.LIZLLL = viewLIZ;
        Intrinsics.checkNotNull(viewLIZ);
        LJFF(viewLIZ, new ALambdaS862S0100000_31(this, 22));
        return viewLIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FailSubFragmentProxy(Context context, ViewGroup parent) {
        super(context, parent);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.LJI = new HashMap();
    }

    public final void LJI(int i, View view) {
        Boolean boolValueOf;
        boolean z;
        ImageView imageView;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(view, "view");
        String str = (String) ((HashMap) this.LJI).get("is_popup");
        Boolean boolValueOf2 = null;
        if (str != null) {
            boolValueOf = Boolean.valueOf(Boolean.parseBoolean(str));
        } else {
            boolValueOf = null;
        }
        String str2 = (String) ((HashMap) this.LJI).get("is_bottom_popup");
        if (str2 != null) {
            boolValueOf2 = Boolean.valueOf(Boolean.parseBoolean(str2));
        }
        String str3 = (String) ((HashMap) this.LJI).get("popup_width");
        if (str3 != null && (numValueOf = Integer.valueOf(Integer.parseInt(str3))) != null && numValueOf.intValue() > 0 && numValueOf.intValue() < C1539540q3Z.LIZ(310.0f)) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(boolValueOf, bool) && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.h6e)) != null) {
            if (Intrinsics.areEqual(boolValueOf2, Boolean.FALSE) && z) {
                if (i > 0) {
                    imageView.setImageDrawable(C1539540q3Z.LIZJ(i, this.LIZ));
                }
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                layoutParams.height = C1539540q3Z.LIZ(60.0f);
                layoutParams.width = C1539540q3Z.LIZ(60.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
            } else if (Intrinsics.areEqual(boolValueOf2, bool)) {
                ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
                layoutParams2.height = C1539540q3Z.LIZ(128.0f);
                layoutParams2.width = C1539540q3Z.LIZ(172.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams2);
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.h6f);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 37));
        }
    }
}
