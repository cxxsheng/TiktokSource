package X;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lab.model.DouLabType;
import com.ss.android.ugc.aweme.lab.model.data.Idea;
import com.ss.android.ugc.aweme.lab.ui.DouLabDetailActivity;
import com.ss.android.ugc.aweme.poi.widget.RatingBar;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Arrays;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xaF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class ViewOnClickListenerC1828880xaF extends RecyclerView.ViewHolder implements View.OnClickListener {
    public Idea a;
    public final FrameLayout b;
    public final RemoteImageView c;
    public final ImageView d;
    public final DmtTextView e;
    public final DmtTextView f;
    public final DmtTextView g;
    public final RatingBar h;
    public final ImageView i;
    public final DmtTextView j;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            h2(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC1828880xaF.class.getName());
            h2(this, view);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewOnClickListenerC1828880xaF(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n54);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.b = frameLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kyx);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ky6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n5__res_0x7f0a5e88);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.e = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n5_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.f = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n51);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.g = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yxo);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.h = (RatingBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n55);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.i = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n57);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.j = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, this);
    }

    public static void h2(ViewOnClickListenerC1828880xaF viewOnClickListenerC1828880xaF, View view) {
        viewOnClickListenerC1828880xaF.getClass();
        Context context = viewOnClickListenerC1828880xaF.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Idea idea = viewOnClickListenerC1828880xaF.a;
        String simpleName = null;
        if (idea == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
            idea = null;
        }
        Intrinsics.checkNotNullParameter(idea, "idea");
        Intent intent = new Intent(context, (Class<?>) DouLabDetailActivity.class);
        intent.putExtra("idea", idea);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(viewOnClickListenerC1828880xaF.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lab4.ui.DouLabListHolder", "com_ss_android_ugc_aweme_lab_ui_DouLabListHolder_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void i2(Idea idea, DouLabType type, int i) {
        Intrinsics.checkNotNullParameter(idea, "idea");
        Intrinsics.checkNotNullParameter(type, "type");
        this.a = idea;
        this.e.setText(idea.getTitle());
        this.f.setText(idea.getUserCount());
        this.g.setText(idea.getAbstract());
        FrescoHelper.LJIIJJI(idea.getIcon(), this.c);
        C1830590xd0 c1830590xd0 = C1830590xd0.LIZLLL;
        C1830590xd0 c1830590xd02 = C1830590xd0.LIZLLL;
        String ideaId = idea.getIdeaId();
        Intrinsics.checkNotNull(ideaId);
        if (c1830590xd02.LIZLLL(ideaId)) {
            this.i.setImageResource(R.drawable.__res_0x7f0857bc);
            this.j.setText(R.string.__res_0x7f117d0c);
        } else {
            this.i.setImageResource(R.drawable.__res_0x7f0857bb);
            this.j.setText(R.string.__res_0x7f117d0d);
        }
        int i2 = C1828900xaH.LIZ[type.ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                this.d.setVisibility(8);
                this.f.setVisibility(8);
                this.h.setVisibility(8);
                ViewGroup.LayoutParams layoutParams = this.b.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = C1102804Cx.LIZ(this.itemView.getContext(), 12.0f);
                this.b.setBackgroundResource(R.drawable.__res_0x7f085758);
                this.b.setPadding(C1102804Cx.LIZ(this.itemView.getContext(), 12.0f), C1102804Cx.LIZ(this.itemView.getContext(), 13.0f), C1102804Cx.LIZ(this.itemView.getContext(), 16.0f), C1102804Cx.LIZ(this.itemView.getContext(), 13.0f));
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        this.f.setVisibility(0);
        DmtTextView dmtTextView = this.f;
        String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f117db9);
        Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
        String str = String.format(strLJFF, Arrays.copyOf(new Object[]{idea.getUserCount()}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        dmtTextView.setText(str);
        this.h.setVisibility(0);
        if (idea.getRating() != null) {
            RatingBar ratingBar = this.h;
            Double rating = idea.getRating();
            Intrinsics.checkNotNull(rating);
            ratingBar.setStar((float) rating.doubleValue());
        }
        Integer tag = idea.getTag();
        if (tag != null) {
            if (tag.intValue() == 0) {
                this.d.setVisibility(8);
            } else if (tag.intValue() == 1) {
                this.d.setImageResource(R.drawable.__res_0x7f085757);
                this.d.setVisibility(0);
            } else if (tag.intValue() == 2) {
                this.d.setImageResource(R.drawable.__res_0x7f085756);
                this.d.setVisibility(0);
            }
        }
        ViewGroup.LayoutParams layoutParams2 = this.b.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = C1102804Cx.LIZ(this.itemView.getContext(), 0.0f);
        int iLIZ = C1102804Cx.LIZ(this.itemView.getContext(), 12.0f);
        int iLIZ2 = C1102804Cx.LIZ(this.itemView.getContext(), 16.0f);
        int iLIZ3 = C1102804Cx.LIZ(this.itemView.getContext(), 8.0f);
        int iLIZ4 = C1102804Cx.LIZ(this.itemView.getContext(), 16.0f);
        if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        return;
                    }
                    this.b.setBackgroundResource(R.drawable.__res_0x7f085758);
                    this.b.setPadding(iLIZ, iLIZ4, iLIZ2, iLIZ4);
                    return;
                }
                this.b.setBackgroundResource(R.drawable.__res_0x7f085754);
                this.b.setPadding(iLIZ, iLIZ3, iLIZ2, iLIZ4);
                return;
            }
            this.b.setBackgroundResource(R.drawable.__res_0x7f085755);
            this.b.setPadding(iLIZ, iLIZ4, iLIZ2, iLIZ3);
            return;
        }
        this.b.setBackgroundResource(R.drawable.__res_0x7f085753);
        this.b.setPadding(iLIZ, iLIZ3, iLIZ2, iLIZ3);
    }
}
