package X;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.ScaleAnimation;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdkapi.depend.model.live.episode.AlbumItem;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodePaidInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.livesdk.profile.viewmodel.VSProgramViewModel;
import com.bytedance.livesdk.view.LiveImageView;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0aDV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C930660aDV extends AbstractViewOnAttachStateChangeListenerC930770aDg {
    public final VSProgramViewModel a;
    public final AppCompatTextView b;
    public final View c;
    public final View d;
    public final View e;
    public final LiveImageView f;
    public final AppCompatTextView g;
    public final AppCompatTextView h;
    public final AppCompatTextView i;
    public final ImageView j;
    public final AppCompatTextView k;
    public final View l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC930720aDb f2727m;
    public ObjectAnimator n;
    public final ScaleAnimation o;
    public AlbumItem p;
    public final C930670aDW q;

    @Override // X.AbstractViewOnAttachStateChangeListenerC930770aDg
    public final void j2() {
        AbstractC930990aE2 abstractC930990aE2;
        if (l2() && (abstractC930990aE2 = this.a.u) != null) {
            abstractC930990aE2.LIZLLL();
        }
    }

    public final boolean l2() {
        AlbumItem albumItem;
        Episode episode;
        VSProgramViewModel vSProgramViewModel = this.a;
        if (!vSProgramViewModel.s || (albumItem = this.p) == null || (episode = albumItem.episode) == null || vSProgramViewModel.q != episode.getId()) {
            return false;
        }
        return true;
    }

    public final void o2() {
        this.d.setBackgroundResource(R.color.transparent);
        ObjectAnimator objectAnimator = this.n;
        if (objectAnimator != null) {
            Intrinsics.checkNotNull(objectAnimator);
            if (objectAnimator.isRunning()) {
                ObjectAnimator objectAnimator2 = this.n;
                Intrinsics.checkNotNull(objectAnimator2);
                objectAnimator2.cancel();
            }
        }
    }

    public final void m2() {
        boolean z;
        o2();
        View view = this.l;
        if (view != null) {
            view.clearAnimation();
        }
        AbstractC930990aE2 abstractC930990aE2 = this.a.u;
        if (abstractC930990aE2 != null && abstractC930990aE2.LIZ()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.d, "alpha", 0.0f, 0.95f, 0.95f, 0.95f, 0.0f);
            this.n = objectAnimatorOfFloat;
            if (objectAnimatorOfFloat != null) {
                objectAnimatorOfFloat.setDuration(4000L);
            }
            ObjectAnimator objectAnimator = this.n;
            if (objectAnimator != null) {
                TimonTransmit.android_animation_Animator_addListener(objectAnimator, new AnimatorListenerAdapter() { // from class: X.0aDZ
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        this.a.d.setBackgroundResource(R.color.transparent);
                    }
                });
            }
            ScaleAnimation scaleAnimation = this.o;
            if (scaleAnimation != null) {
                scaleAnimation.setDuration(250L);
            }
            ScaleAnimation scaleAnimation2 = this.o;
            if (scaleAnimation2 != null) {
                scaleAnimation2.setFillAfter(true);
            }
            ScaleAnimation scaleAnimation3 = this.o;
            if (scaleAnimation3 != null) {
                scaleAnimation3.setRepeatMode(2);
            }
            ScaleAnimation scaleAnimation4 = this.o;
            if (scaleAnimation4 != null) {
                scaleAnimation4.setRepeatCount(3);
            }
            this.d.setBackgroundResource(com.ss.android.ugc.aweme.R.color.__res_0x7f0611ea);
            View view2 = this.l;
            if (view2 != null) {
                view2.startAnimation(this.o);
            }
            ObjectAnimator objectAnimator2 = this.n;
            if (objectAnimator2 != null) {
                objectAnimator2.start();
                return;
            }
            return;
        }
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.d, "alpha", 0.0f, 0.95f, 0.0f, 0.95f, 0.0f, 0.95f, 0.0f);
        this.n = objectAnimatorOfFloat2;
        Intrinsics.checkNotNull(objectAnimatorOfFloat2);
        objectAnimatorOfFloat2.setDuration(900L);
        ObjectAnimator objectAnimator3 = this.n;
        Intrinsics.checkNotNull(objectAnimator3);
        TimonTransmit.android_animation_Animator_addListener(objectAnimator3, new AnimatorListenerAdapter() { // from class: X.0aDa
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.d.setBackgroundResource(R.color.transparent);
            }
        });
        this.d.setBackgroundResource(com.ss.android.ugc.aweme.R.color.__res_0x7f0611ea);
        ObjectAnimator objectAnimator4 = this.n;
        if (objectAnimator4 == null) {
            return;
        }
        objectAnimator4.start();
    }

    @Override // X.AbstractViewOnAttachStateChangeListenerC930770aDg
    public final void k2(InterfaceC930720aDb interfaceC930720aDb) {
        this.f2727m = interfaceC930720aDb;
    }

    @Override // X.AbstractViewOnAttachStateChangeListenerC930770aDg, android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        o2();
        View view = this.l;
        if (view != null) {
            view.clearAnimation();
        }
    }

    public final void p2(boolean z) {
        AbstractC930990aE2 abstractC930990aE2;
        ImageView imageView = this.j;
        int i = 0;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        AppCompatTextView appCompatTextView = this.k;
        if (appCompatTextView != null) {
            appCompatTextView.setCompoundDrawables(null, null, null, null);
        }
        AppCompatTextView appCompatTextView2 = this.k;
        if (appCompatTextView2 != null) {
            appCompatTextView2.setText("短视频对应全片");
        }
        if (!z || ((abstractC930990aE2 = this.a.u) != null && abstractC930990aE2.LIZJ)) {
            i = 8;
        }
        this.e.setVisibility(i);
        AppCompatTextView appCompatTextView3 = this.k;
        if (appCompatTextView3 != null) {
            appCompatTextView3.setVisibility(i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00fb  */
    @Override // X.AbstractViewOnAttachStateChangeListenerC930770aDg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h2(com.bytedance.android.livesdkapi.depend.model.live.episode.AlbumItem r15) {
        /*
            Method dump skipped, instructions count: 382
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C930660aDV.h2(com.bytedance.android.livesdkapi.depend.model.live.episode.AlbumItem):void");
    }

    @Override // X.AbstractViewOnAttachStateChangeListenerC930770aDg
    public final void i2(boolean z) {
        AlbumItem albumItem;
        Episode episode;
        boolean z2;
        String idString;
        Object obj;
        Object obj2;
        String paidStatus;
        Integer numValueOf;
        String devicePlatform;
        InterfaceC925580a5J interfaceC925580a5J;
        Episode episode2;
        if (z && (albumItem = this.p) != null && albumItem.episode != null) {
            if (albumItem != null) {
                episode = albumItem.episode;
            } else {
                episode = null;
            }
            Intrinsics.checkNotNull(episode);
            VSProgramViewModel vSProgramViewModel = this.a;
            String str = vSProgramViewModel.n;
            AlbumItem albumItem2 = this.p;
            if (albumItem2 != null && (episode2 = albumItem2.episode) != null && episode2.style == 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            String str2 = vSProgramViewModel.p;
            String str3 = vSProgramViewModel.r;
            int iBl1 = vSProgramViewModel.bl1(albumItem2);
            VSProgramViewModel vSProgramViewModel2 = this.a;
            int i = vSProgramViewModel2.f7915m;
            C930680aDX c930680aDX = vSProgramViewModel2.C;
            Intrinsics.checkNotNullParameter(episode, "episode");
            HashMap map = new HashMap();
            map.put("enter_from_merge", "others_homepage");
            map.put("enter_method", "live_cover");
            map.put("room_id", String.valueOf(episode.roomId));
            IBaseUser owner = episode.getOwner();
            if (owner == null || (idString = owner.getIdString()) == null) {
                idString = "0";
            }
            map.put("author_id", idString);
            String str4 = ProfileManager.VERSION;
            map.put("is_vs", ProfileManager.VERSION);
            String str5 = "";
            if (str == null) {
                str = "";
            }
            map.put("vs_from_others_homepage_uid", str);
            if (!z2) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            map.put("vs_is_portraid_content", obj);
            map.put("vs_window_type", "cover_preview_card");
            if (str2 == null) {
                str2 = "";
            }
            map.put("previous_page", str2);
            map.put("vs_play_status", "");
            if (str3 == null) {
                str3 = "";
            }
            map.put("video_id", str3);
            map.put("vs_is_watched_video", String.valueOf(iBl1));
            if (i != 1) {
                obj2 = "0";
            } else {
                obj2 = ProfileManager.VERSION;
            }
            map.put("is_official_account", obj2);
            HashMap map2 = new HashMap();
            String string = Long.valueOf(episode.getId()).toString();
            if (string == null) {
                string = "";
            }
            map2.put("vs_episode_id", string);
            String str6 = episode.seasonId;
            if (str6 == null) {
                str6 = "";
            }
            map2.put("vs_season_id", str6);
            map2.put("vs_episode_stage", C930410aD6.LIZIZ(episode));
            map2.put("vs_episode_type", C930410aD6.LIZLLL(episode));
            map2.put("vs_episode_sub_type", C930410aD6.LIZJ(episode));
            String str7 = episode.itemId;
            if (str7 == null) {
                str7 = "";
            }
            map2.put("vs_ep_group_id", str7);
            map2.put("action_type", "click");
            EpisodePaidInfo episodePaidInfo = episode.paidInfo;
            if (episodePaidInfo == null || (paidStatus = episodePaidInfo.getPaidStatus()) == null) {
                paidStatus = "";
            }
            map2.put("vs_pay_result_status", paidStatus);
            EpisodePaidInfo episodePaidInfo2 = episode.paidInfo;
            if (episodePaidInfo2 != null) {
                numValueOf = Integer.valueOf(episodePaidInfo2.paidType);
            } else {
                numValueOf = null;
            }
            map2.put("is_paidepisode", String.valueOf(numValueOf));
            Lazy lazy = ServiceCache.LIZ;
            IHostContext iHostContext = (IHostContext) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(IHostContext.class);
            if (iHostContext != null) {
                devicePlatform = iHostContext.getDevicePlatform();
            } else {
                devicePlatform = null;
            }
            if (!Intrinsics.areEqual("Android_Pad", devicePlatform)) {
                str4 = "0";
            }
            map2.put("is_from_pad", str4);
            map.putAll(map2);
            C925570a5I.LIZJ("vs_video_show", map);
            if (c930680aDX != null && c930680aDX.LIZ() != null && (interfaceC925580a5J = (InterfaceC925580a5J) ServiceCache.LIZIZ(InterfaceC925580a5J.class)) != null) {
                String strLIZ = c930680aDX.LIZ();
                if (strLIZ != null) {
                    str5 = strLIZ;
                }
                String strLIZIZ = c930680aDX.LIZIZ();
                HashMap map3 = new HashMap();
                map3.put("room_id", String.valueOf(episode.roomId));
                map3.put("vs_episode_id", String.valueOf(episode.getId()));
                map3.put("author_id", C1708306fm.LIZ((IMainEpisode) episode.castTo(IMainEpisode.class)));
                map3.put("enter_from_merge", "others_homepage");
                map3.put("enter_from_method", "live_cover");
                HashMap map4 = new HashMap();
                map4.put("refer", "card");
                interfaceC925580a5J.sendAdEvent("homepage_ad", "othershow", str5, strLIZIZ, null, map3, map4);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v32, types: [X.0aDW] */
    public C930660aDV(View itemView, VSProgramViewModel vm) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(vm, "vm");
        this.a = vm;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, com.ss.android.ugc.aweme.R.id._28__res_0x7f0abd9d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (AppCompatTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, com.ss.android.ugc.aweme.R.id.xjd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, com.ss.android.ugc.aweme.R.id.container);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, com.ss.android.ugc.aweme.R.id.i9e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, com.ss.android.ugc.aweme.R.id.fb__res_0x7f0a270e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.f = (LiveImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, com.ss.android.ugc.aweme.R.id._3xq_res_0x7f0ac21a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.g = (AppCompatTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, com.ss.android.ugc.aweme.R.id.title);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.h = (AppCompatTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        this.i = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, com.ss.android.ugc.aweme.R.id.k2x);
        this.j = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, com.ss.android.ugc.aweme.R.id._1g__res_0x7f0ab2e5);
        this.k = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, com.ss.android.ugc.aweme.R.id._1g__res_0x7f0ab2e4);
        this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, com.ss.android.ugc.aweme.R.id.e5__res_0x7f0a257a);
        this.o = new ScaleAnimation(1.0f, 1.1f, 1.0f, 1.1f, 1, 0.5f, 1, 0.5f);
        this.q = new InterfaceC931120aEF() { // from class: X.0aDW
            @Override // X.InterfaceC931120aEF
            public final void LIZIZ() {
                View view = this.LIZ.l;
                if (view != null) {
                    view.clearAnimation();
                }
                this.LIZ.p2(false);
            }

            @Override // X.InterfaceC931120aEF
            public final void LIZ() {
                if (this.LIZ.l2()) {
                    this.LIZ.m2();
                    this.LIZ.a.f7916t = true;
                }
            }
        };
    }
}
