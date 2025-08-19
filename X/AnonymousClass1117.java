package X;

import Y.ACListenerS50S0200000_38;
import Y.AObjectS175S0100000_38;
import Y.AObjectS327S0100000_38;
import android.content.Context;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BulletSpan;
import android.text.style.TypefaceSpan;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.font.DuxFontHelper;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.following.experiment.ActiveFansPageConfigExp;
import com.ss.android.ugc.aweme.following.ui.FollowerCardViewHolder_ViewBinding;
import com.ss.android.ugc.aweme.following.ui.FollowingFollowerPageParam;
import com.ss.android.ugc.aweme.profile.model.User;
import java.text.DecimalFormat;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1117, reason: invalid class name */
/* loaded from: classes33.dex */
public final class AnonymousClass1117 extends RecyclerView.ViewHolder {
    public final Context a;
    public final FollowingFollowerPageParam b;
    public User c;
    public TextView d;
    public final View e;
    public final TextView f;
    public final View g;
    public final TextView h;
    public final TextView i;
    public final BulletContainerView j;
    public boolean k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public C111J f3971m;
    public C964380b5t n;
    public boolean o;

    public final void i2() {
        C111J c111j;
        BulletSpan bulletSpan;
        BulletSpan bulletSpan2;
        boolean z = C217300ls.LIZ;
        if (!C217300ls.LIZ) {
            return;
        }
        if (!this.b.getShowNewFansPagePage() && (c111j = this.f3971m) != null && c111j.LIZLLL() > 0) {
            this.e.setVisibility(0);
            this.g.setVisibility(0);
            this.h.setText(k2(C1HGI.LIZIZ(Math.max(Math.max(this.f3971m.LIZ() + this.f3971m.LIZIZ(), 0), 0))));
            this.i.setText(k2(C1HGI.LIZIZ(Math.max(this.f3971m.LIZLLL(), 0))));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            int i = Build.VERSION.SDK_INT;
            if (i >= 28) {
                bulletSpan = new BulletSpan((int) UIUtils.dip2Px(this.a, 4.0f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor1(this.a, R.color.TextReverse2), (int) UIUtils.dip2Px(this.a, 2.0f));
            } else {
                bulletSpan = new BulletSpan((int) UIUtils.dip2Px(this.a, 4.0f));
            }
            spannableStringBuilder.append("抖音粉丝：你在抖音、火山的粉丝群体", bulletSpan, 33);
            spannableStringBuilder.append((CharSequence) "\n");
            if (i >= 28) {
                bulletSpan2 = new BulletSpan((int) UIUtils.dip2Px(this.a, 4.0f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor1(this.a, R.color.TextReverse2), (int) UIUtils.dip2Px(this.a, 2.0f));
            } else {
                bulletSpan2 = new BulletSpan((int) UIUtils.dip2Px(this.a, 4.0f));
            }
            spannableStringBuilder.append("同步粉丝：你在今日头条、西瓜、懂车帝等APP同步的粉丝", bulletSpan2, 33);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.e, new ACListenerS50S0200000_38(this, spannableStringBuilder, 14));
        } else {
            this.e.setVisibility(8);
            this.g.setVisibility(8);
        }
        C964380b5t c964380b5t = this.n;
        if (c964380b5t != null && !TextUtils.isEmpty(c964380b5t.LIZ())) {
            this.f.setVisibility(0);
            this.f.setText(c964380b5t.LIZ());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f, new ACListenerS50S0200000_38(this, c964380b5t, 15));
            return;
        }
        this.f.setVisibility(8);
    }

    public final void j2(int i) {
        if (this.c == null) {
            return;
        }
        if (i < 0) {
            i = 0;
        }
        if (C3193015o.LIZ() && i > 0) {
            this.d.setVisibility(0);
            AhaUtil.Companion.getClass();
            DecimalFormat decimalFormat = C831170WcK.LIZ.get();
            Objects.requireNonNull(decimalFormat);
            this.d.setText(this.a.getString(R.string.__res_0x7f11611d, decimalFormat.format(i)));
            this.k = true;
            return;
        }
        this.d.setVisibility(0);
        this.d.setText(this.a.getString(R.string.__res_0x7f112f29, new DecimalFormat("#,####").format(Math.max(i, 0))));
        if (i < 10000) {
            return;
        }
        this.k = true;
    }

    public final CharSequence k2(String str) {
        Typeface fontSync;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        int length = str.length() - 1;
        int length2 = str.length() - 1;
        while (true) {
            if (length2 >= 0) {
                if (str.charAt(length2) >= '0' && str.charAt(length2) <= '9') {
                    length = length2;
                    break;
                }
                length2--;
            } else {
                break;
            }
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        if (Build.VERSION.SDK_INT >= 28 && (fontSync = DuxFontHelper.INSTANCE.getFontSync(this.a, "DouyinSansBold.otf", "dux_typeface")) != null) {
            spannableStringBuilder.setSpan(new TypefaceSpan(fontSync), 0, length + 1, 18);
        }
        if (length < str.length() - 1) {
            int i = length + 1;
            spannableStringBuilder.insert(i, (CharSequence) " ");
            spannableStringBuilder.setSpan(new AbsoluteSizeSpan((int) UIUtils.sp2px(this.a, 12.0f)), i, spannableStringBuilder.length(), 18);
        }
        return spannableStringBuilder;
    }

    public final void l2(String actionType) {
        int iLIZ;
        int iLIZLLL;
        if (C217300ls.LIZ) {
            C111J c111j = this.f3971m;
            int iLIZIZ = 0;
            if (c111j != null) {
                iLIZ = c111j.LIZ() + this.f3971m.LIZIZ();
            } else {
                iLIZ = 0;
            }
            C111J c111j2 = this.f3971m;
            if (c111j2 != null) {
                iLIZLLL = c111j2.LIZLLL();
            } else {
                iLIZLLL = 0;
            }
            C964380b5t c964380b5t = this.n;
            if (c964380b5t != null) {
                iLIZIZ = c964380b5t.LIZIZ();
            }
            int i = this.l;
            Intrinsics.checkNotNullParameter(actionType, "actionType");
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("action_type", actionType);
            eventMapBuilderNewBuilder.appendParam("is_fans_change_entrance", iLIZIZ);
            eventMapBuilderNewBuilder.appendParam("total_fans_num", i);
            eventMapBuilderNewBuilder.appendParam("aweme_fans_num", iLIZ);
            eventMapBuilderNewBuilder.appendParam("others_fans_num", iLIZLLL);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("fans_panel", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.utils.FansAnalysisMobHelper", "com.ss.android.ugc.aweme.following.utils.FansAnalysisMobHelper", "mobEvent", "(Ljava/lang/String;IIII)V", "0");
        }
    }

    public AnonymousClass1117(View view, FollowingFollowerPageParam followingFollowerPageParam) {
        C08CQ c08cqLIZ;
        super(view);
        this.l = -1;
        new FollowerCardViewHolder_ViewBinding(this, view);
        if (C217300ls.LIZ) {
            this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1_t_res_0x7f0ab7b1);
            this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1_i_res_0x7f0ab7a6);
            this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.h_u_res_0x7f0a3982);
            this.h = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._16i_res_0x7f0ab6dd);
            this.i = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2ue_res_0x7f0abb43);
        }
        if (followingFollowerPageParam.getShowNewFansPagePage()) {
            BulletContainerView bulletContainerView = (BulletContainerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.h_0_res_0x7f0a3988);
            bulletContainerView.setVisibility(0);
            this.j = bulletContainerView;
        }
        Context context = view.getContext();
        this.a = context;
        this.b = followingFollowerPageParam;
        this.c = followingFollowerPageParam.getUser();
        followingFollowerPageParam.isMine();
        if ((context instanceof LifecycleOwner) && (c08cqLIZ = C08CP.LIZ(new AObjectS327S0100000_38(this, 7))) != null) {
            C556160Lkp.LIZ.LJIIZILJ(c08cqLIZ, new AObjectS175S0100000_38(this, 77));
        }
    }

    public final void h2(User user, C111J c111j, C964380b5t c964380b5t) {
        int followerCount;
        String secUid;
        if (user == null) {
            return;
        }
        this.c = user;
        if (AccountProxyService.userService().getCurUserId().equals(this.b.getUid())) {
            if (C192241102q.LIZJ(user)) {
                followerCount = user.getFansCount();
            } else {
                followerCount = user.getFollowerCount();
            }
            this.l = followerCount;
            this.f3971m = c111j;
            this.n = c964380b5t;
            j2(followerCount);
            i2();
            if (this.j != null) {
                User user2 = this.c;
                if (user2 != null) {
                    secUid = user2.getSecUid();
                } else {
                    ALog.e("FollowerCardViewHolder", "user is null");
                    secUid = "";
                }
                this.j.loadUri(ActiveFansPageConfigExp.LIZ(ActiveFansPageConfigExp.LIZIZ(), secUid, this.b.getFansCountStr()), null, new IBulletLifeCycle.Base() { // from class: X.0hll
                    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                    public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
                        super.onLoadUriSuccess(uri, iKitViewService);
                        this.a.j.removeLifeCycleListener(this);
                    }

                    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                    public final void onLoadFail(Uri uri, Throwable th) {
                        super.onLoadFail(uri, th);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onLoadFail, e:");
                        sb.append(Log.getStackTraceString(th));
                        ALog.e("FollowerCardViewHolder", StringBuilderCache.release(sb));
                        this.a.j.setVisibility(8);
                        this.a.j.removeLifeCycleListener(this);
                    }
                });
            }
        }
    }
}
