package X;

import Y.ATListenerS455S0200000_36;
import Y.ATListenerS642S0100000_36;
import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABImStrangerBlockOptimize;
import com.ss.android.ugc.aweme.im.sdk.module.session.SessionRedDotViewStub;
import com.ss.android.ugc.aweme.im.sdk.utils.TimeUtils;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.setting.SkinResourceManager;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0yMY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1858830yMY extends RecyclerView.ViewHolder {
    public AbstractC1859050yMu a;
    public int b;
    public final View c;
    public final SessionRedDotViewStub d;
    public final AvatarImageView e;
    public final AppCompatTextView f;
    public final C1859060yMv g;
    public final FrameLayout h;
    public final AppCompatTextView i;
    public final DmtTextView j;
    public final ViewStub k;
    public ImageView l;

    /* renamed from: m, reason: collision with root package name */
    public final View f3826m;
    public C1707380uQH n;

    public void detachView() {
    }

    public void k2(C1858880yMd c1858880yMd) {
    }

    public final void l2() {
        SessionRedDotViewStub sessionRedDotViewStub = this.d;
        SkinResourceManager skinResourceManager = SkinResourceManager.INSTANCE;
        skinResourceManager.getDotBackground(this.itemView.getContext(), R.drawable.im_bubble_bg);
        sessionRedDotViewStub.getClass();
        SessionRedDotViewStub sessionRedDotViewStub2 = this.d;
        Drawable dotBackground = skinResourceManager.getDotBackground(this.itemView.getContext(), R.drawable.im_bottom_tab_dot);
        ImageView imageView = sessionRedDotViewStub2.a;
        if (imageView != null) {
            imageView.setImageDrawable(dotBackground);
        }
        SessionRedDotViewStub sessionRedDotViewStub3 = this.d;
        int badgeTextColor = skinResourceManager.getBadgeTextColor(this.itemView.getContext(), R.color.BGPrimary);
        DuxBadgeView duxBadgeView = sessionRedDotViewStub3.b;
        if (duxBadgeView != null) {
            duxBadgeView.setTextColor(badgeTextColor);
        }
    }

    public void j2() {
        String createTimeDescriptionForSessionList = TimeUtils.getCreateTimeDescriptionForSessionList(C1740710vI2.LIZJ(), this.a.LJIL());
        if (!TextUtils.isEmpty(createTimeDescriptionForSessionList)) {
            if (!TextUtils.isEmpty(this.a.LJFF())) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" · ");
                sb.append((Object) createTimeDescriptionForSessionList);
                createTimeDescriptionForSessionList = StringBuilderCache.release(sb);
            }
            this.j.setText(createTimeDescriptionForSessionList);
            this.j.setVisibility(0);
        } else {
            this.j.setVisibility(8);
        }
        this.f.setMaxWidth(UnitUtils.dp2px(230.0d));
    }

    public void h2(LifecycleOwner lifecycleOwner) {
        C1858880yMd c1858880yMd = new C1858870yMc().LIZ;
        c1858880yMd.LIZ = "attachView";
        c1858880yMd.LIZIZ = lifecycleOwner;
        k2(c1858880yMd);
    }

    public void i2(AbstractC1859050yMu abstractC1859050yMu, int i) {
        this.a = abstractC1859050yMu;
        this.b = i;
        j2();
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.ldj);
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        if (abstractC1859050yMu.LJIILL() > 0) {
            if (C1720520ulT.LIZJ) {
                C1511405p7.LIZ(R.drawable.im_bg_high_priority_cell_ripple_new_v1, this.c);
                return;
            } else {
                C1511405p7.LIZ(R.drawable.im_bg_high_priority_cell_ripple, this.c);
                return;
            }
        }
        C1511405p7.LIZIZ(this.c);
    }

    public AbstractC1858830yMY(View view, final C0B7U c0b7u) {
        super(view);
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xvw);
        AvatarImageView avatarImageView = (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bed);
        this.e = avatarImageView;
        this.f = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.user_name);
        this.g = new C1859060yMv((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.weo), (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.k_9_res_0x7f0a4c62), (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lbt));
        this.i = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n_i_res_0x7f0a5f35);
        SessionRedDotViewStub sessionRedDotViewStub = new SessionRedDotViewStub((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n_6));
        this.d = sessionRedDotViewStub;
        sessionRedDotViewStub.tryInflate();
        this.j = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0j8_res_0x7f0aad00);
        this.k = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.k___res_0x7f0a4c65);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.divider);
        this.f3826m = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.__res_0x7f0600fd);
        this.h = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.beh);
        avatarImageView.getHierarchy().setPlaceholderImage(R.drawable.im_header_loading);
        C1749930vWu.LIZ(avatarImageView, false);
        avatarImageView.getHierarchy().getRoundingParams().setBorderWidth(0.5f);
        avatarImageView.getHierarchy().getRoundingParams().setBorderColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(avatarImageView.getContext(), R.color.__res_0x7f0600f2));
        avatarImageView.getHierarchy().setFailureImage(R.drawable.im_ic_img_signin_defaultavatar);
        this.n = new C1707380uQH((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.k___res_0x7f0a4c64));
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, new ATListenerS455S0200000_36(this, atomicBoolean, 4));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new DebounceOnClickListener() { // from class: X.0yMZ
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view2) {
                if (this.c.a != null && c0b7u != null) {
                    try {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("click v.getContext():");
                        sb.append(view2.getContext());
                        IMLog.i("ViewPreloadBugFix", StringBuilderCache.release(sb));
                        Activity topActivity = ActivityStack.getTopActivity();
                        if (atomicBoolean.get()) {
                            C0B7U c0b7u2 = c0b7u;
                            AbstractC1858830yMY abstractC1858830yMY = this.c;
                            c0b7u2.LLILII(abstractC1858830yMY.b, 2, topActivity, abstractC1858830yMY.a);
                        } else {
                            C0B7U c0b7u3 = c0b7u;
                            AbstractC1858830yMY abstractC1858830yMY2 = this.c;
                            c0b7u3.LLILII(abstractC1858830yMY2.b, 1, topActivity, abstractC1858830yMY2.a);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.mod.ses.vie.AbstractSimpleViewHolder$1", "docl", "java/lang/Exception", ProfileManager.VERSION);
                        CrashlyticsWrapper.catchException(e);
                    }
                }
            }
        });
        ABImStrangerBlockOptimize.LIZ.getClass();
        if (ABImStrangerBlockOptimize.LIZ()) {
            C1866560yZ1.LIZ.getClass();
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, new ATListenerS642S0100000_36(view, 8));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(view, new View.OnLongClickListener() { // from class: X.0yMa
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view2) {
                AbstractC1858830yMY abstractC1858830yMY = this.a;
                C0B7U c0b7u2 = c0b7u;
                int i = abstractC1858830yMY.b;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("long_click for pos:");
                sb.append(i);
                C1858930yMi.LIZIZ(StringBuilderCache.release(sb));
                if (abstractC1858830yMY.a != null && c0b7u2 != null) {
                    try {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("longClick v.getContext():");
                        sb2.append(view2.getContext());
                        IMLog.i("ViewPreloadBugFix", StringBuilderCache.release(sb2));
                        c0b7u2.LLILII(i, 0, ActivityStack.getTopActivity(), abstractC1858830yMY.a);
                        return true;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.mod.ses.vie.abs66", "lam3lis4", "java/lang/Exception", ProfileManager.VERSION);
                        CrashlyticsWrapper.catchException(e);
                        return true;
                    }
                }
                return true;
            }
        });
        if (C1858890yMe.LIZ && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
    }
}
