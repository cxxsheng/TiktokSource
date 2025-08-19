package com.bytedance.alligator.tools.now.camera.ui;

import X.C0WZM;
import X.C1772870w7u;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.GlobalProxyLancet;
import com.bytedance.dux.duxswitch.DuxSwitch;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class SwitchesSettingsItem extends C0WZM {
    public final int LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final Function2<CompoundButton, Boolean, Unit> LJ;

    @Override // X.C0WZM
    public final void LIZIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ((AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nij)).setImageResource(this.LIZ);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2v4_res_0x7f0abb85)).setText(this.LIZIZ);
        DuxSwitch duxSwitch = (DuxSwitch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b8a);
        duxSwitch.setChecked(this.LIZJ);
        duxSwitch.setClickable(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(duxSwitch, new CompoundButton.OnCheckedChangeListener() { // from class: X.0WZL
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                Function2<CompoundButton, Boolean, Unit> function2 = this.a.LJ;
                Intrinsics.checkNotNull(compoundButton);
                function2.invoke(compoundButton, Boolean.valueOf(z));
            }
        });
        C1772870w7u.LJI(view, new ALambdaS904S0100000_20(duxSwitch, 0));
        if (!this.LIZLLL) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.divider).setVisibility(8);
        }
    }

    @Override // X.C0WZM
    public final View LIZ(LayoutInflater layoutInflater, ViewGroup root) throws Throwable {
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        Intrinsics.checkNotNullParameter(root, "root");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d20e1, root, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SwitchesSettingsItem(int i, String title, boolean z, boolean z2, Function2<? super CompoundButton, ? super Boolean, Unit> onSwitch) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(onSwitch, "onSwitch");
        this.LIZ = i;
        this.LIZIZ = title;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = onSwitch;
    }
}
