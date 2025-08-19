package X;

import Y.ACListenerS13S1200000_30;
import Y.ACListenerS8S1200000_20;
import Y.ACallableS29S1200000_31;
import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.StyleSpan;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.vectordrawable.graphics.drawable.VectorDrawableCompat;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.android.anniex.base.depend.AnnieXRuntime;
import com.bytedance.android.anniex.base.monitor.MonitorCenter;
import com.bytedance.ies.bullet.core.device.UIUtils;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.sdk.param.UIColorParam;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0q8b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public class C1542660q8b extends C1534970pwC {
    public boolean LIZ = true;
    public FrameLayout LIZIZ;
    public AppCompatImageView LIZJ;
    public TextView LIZLLL;
    public LinearLayout LJ;

    @Override // X.C1534970pwC
    public final void LJI() {
        LinearLayout linearLayout = this.LJ;
        if (linearLayout != null) {
            linearLayout.setVisibility(4);
        }
    }

    @Override // X.C1534970pwC
    public final void LIZIZ(int i) {
        FrameLayout frameLayout = this.LIZIZ;
        if (frameLayout != null) {
            frameLayout.setBackgroundColor(i);
        }
    }

    @Override // X.C1534970pwC
    public final void LIZLLL(int i) {
        TextView textView = this.LIZLLL;
        if (textView != null) {
            textView.setTextColor(i);
        }
    }

    @Override // X.C1534970pwC
    public final void LJ(boolean z) {
        int i;
        FrameLayout frameLayout = this.LIZIZ;
        if (frameLayout != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            frameLayout.setVisibility(i);
        }
    }

    @Override // X.C1534970pwC
    public final void LJFF(boolean z) {
        int i;
        AppCompatImageView appCompatImageView = this.LIZJ;
        if (appCompatImageView != null) {
            if (z) {
                i = 0;
            } else {
                i = 4;
            }
            appCompatImageView.setVisibility(i);
        }
    }

    @Override // X.C1534970pwC
    public final void LIZJ(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        TextView textView = this.LIZLLL;
        if (textView != null) {
            SpannableString spannableString = new SpannableString(title);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(1), 0, spannableString.length(), 33);
            textView.setText(spannableString);
        }
    }

    public final int LJIIJJI(IContainer iContainer) {
        Integer value;
        if (this.LIZ) {
            return ((Number) AnnieXRuntime.LIZ().LIZJ.getValue()).intValue();
        }
        ISchemaData schemaData = iContainer.getSchemaData();
        if (schemaData != null && (value = new UIColorParam(schemaData, "title_color", null).getValue()) != null) {
            return value.intValue();
        }
        return ((Number) AnnieXRuntime.LIZ().LIZJ.getValue()).intValue();
    }

    public final AppCompatImageView LJII(IContainer container, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(container, "container");
        String containerId = container.getContainerId();
        AppCompatImageView appCompatImageViewLJIIIIZZ = LJIIIIZZ(LJIIJJI(container), R.drawable.__res_0x7f085ed8, context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appCompatImageViewLJIIIIZZ, new ACListenerS8S1200000_20(container, this, containerId, 0));
        return appCompatImageViewLJIIIIZZ;
    }

    public final AppCompatImageView LJIIIZ(IContainer container, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(container, "container");
        String containerId = container.getContainerId();
        AppCompatImageView appCompatImageViewLJIIIIZZ = LJIIIIZZ(LJIIJJI(container), R.drawable.__res_0x7f085ed9, context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appCompatImageViewLJIIIIZZ, new ACListenerS8S1200000_20(container, this, containerId, 1));
        return appCompatImageViewLJIIIIZZ;
    }

    public final AppCompatImageView LJIIJ(IContainer container, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(container, "container");
        String containerId = container.getContainerId();
        AppCompatImageView appCompatImageViewLJIIIIZZ = LJIIIIZZ(LJIIJJI(container), R.drawable.__res_0x7f085eda, context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appCompatImageViewLJIIIIZZ, new ACListenerS13S1200000_30(container, this, containerId, 0));
        return appCompatImageViewLJIIIIZZ;
    }

    @Override // X.C1534970pwC
    public View LIZ(IContainer container, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(container, "container");
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.addView(LJII(container, context));
        AppCompatImageView appCompatImageViewLJIIIZ = LJIIIZ(container, context);
        appCompatImageViewLJIIIZ.setVisibility(4);
        this.LIZJ = appCompatImageViewLJIIIZ;
        linearLayout.addView(appCompatImageViewLJIIIZ);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 8388611);
        TextView textView = new TextView(context);
        textView.setTextSize(2, 17.0f);
        textView.setMaxEms(9);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextColor(LJIIJJI(container));
        this.LIZLLL = textView;
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2, 17);
        LinearLayout linearLayout2 = new LinearLayout(context);
        if (this.LIZ) {
            String containerId = container.getContainerId();
            AppCompatImageView appCompatImageViewLJIIIIZZ = LJIIIIZZ(LJIIJJI(container), R.drawable.__res_0x7f085edb, context);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appCompatImageViewLJIIIIZZ, new ACListenerS13S1200000_30(container, this, containerId, 1));
            linearLayout2.addView(appCompatImageViewLJIIIIZZ);
            linearLayout2.addView(LJIIJ(container, context));
        }
        this.LJ = linearLayout2;
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2, 8388613);
        if (this.LIZ) {
            MonitorCenter monitorCenter = MonitorCenter.LIZJ;
            String containerId2 = container.getContainerId();
            List buttons = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"back", "close", "search_amplifier", "more"});
            monitorCenter.getClass();
            Intrinsics.checkNotNullParameter(buttons, "buttons");
            if (containerId2 != null) {
                Task.callInBackground(new ACallableS29S1200000_31(monitorCenter, containerId2, buttons, 0));
            }
        }
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(linearLayout, layoutParams);
        TextView textView2 = this.LIZLLL;
        if (textView2 != null) {
            frameLayout.addView(textView2, layoutParams2);
        }
        frameLayout.addView(this.LJ, layoutParams3);
        this.LIZIZ = frameLayout;
        return frameLayout;
    }

    public static AppCompatImageView LJIIIIZZ(int i, int i2, Context context) {
        int iLIZIZ = UIUtils.LIZIZ(8, context);
        AppCompatImageView appCompatImageView = new AppCompatImageView(context);
        appCompatImageView.setPadding(iLIZIZ, iLIZIZ, iLIZIZ, iLIZIZ);
        VectorDrawableCompat vectorDrawableCompatCreate = VectorDrawableCompat.create(context.getResources(), i2, context.getTheme());
        if (vectorDrawableCompatCreate != null) {
            vectorDrawableCompatCreate.setTint(i);
        }
        appCompatImageView.setImageDrawable(vectorDrawableCompatCreate);
        return appCompatImageView;
    }
}
