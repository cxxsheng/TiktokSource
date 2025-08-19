package X;

import X.C0XNL;
import X.C0ZGV;
import X.InterfaceC538980KyD;
import Y.ACListenerS58S0100000_21;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.music.aimusic.ICollectMusicManager;
import com.ss.android.ugc.aweme.music.dependencies.IMusicExternalService;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.service.ISearchMusicDependService;
import com.ss.android.ugc.aweme.music.ui.CheckableImageView;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.music.SearchChooseMusicExtraInfo;
import com.ss.android.ugc.aweme.search.music.choose.SearchChooseMusicSeekAnim;
import com.ss.android.ugc.aweme.search.music.choose.mob.SearchChooseCancelFavouriteEvent;
import com.ss.android.ugc.aweme.search.music.choose.mob.SearchChooseFavoriteMusicEvent;
import com.ss.android.ugc.aweme.search.music.choose.mob.SearchChooseMusicResultClickEvent;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZGV, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZGV extends AbsSearchViewHolder implements InterfaceC885650Yi0 {
    public static final /* synthetic */ int I = 0;
    public final ViewGroup A;
    public final DmtTextView B;
    public final DmtTextView C;
    public MusicModel D;
    public boolean E;
    public boolean F;
    public SearchChooseMusicExtraInfo G;
    public final C0ZGW H;
    public final IMusicExternalService h;
    public final ICollectMusicManager i;
    public final ISearchMusicDependService j;
    public final C0ZGG k;
    public final SmartImageView l;

    /* renamed from: m, reason: collision with root package name */
    public final TextView f2654m;
    public final ImageView n;
    public final TextView o;
    public final TextView p;
    public final TextView q;
    public final ImageView r;
    public final ImageView s;

    /* renamed from: t, reason: collision with root package name */
    public final DmtTextView f2655t;
    public final DmtTextView u;
    public final ImageView v;
    public final View w;
    public final ViewGroup x;
    public final CheckableImageView y;
    public final RecyclerView z;

    public final void x2() {
        int i;
        CheckableImageView checkableImageView = this.y;
        if (this.E) {
            i = R.drawable.__res_0x7f0828cc;
        } else {
            SearchChooseMusicExtraInfo searchChooseMusicExtraInfo = this.G;
            if (searchChooseMusicExtraInfo != null && searchChooseMusicExtraInfo.o) {
                i = R.drawable.__res_0x7f083336;
            } else {
                i = R.drawable.__res_0x7f08264d;
            }
        }
        checkableImageView.setActualImageResource(i);
    }

    public final void t2() {
        String string;
        CheckableImageView checkableImageView = this.y;
        if (this.E) {
            string = checkableImageView.getContext().getString(R.string.__res_0x7f112358);
        } else {
            string = checkableImageView.getContext().getString(R.string.__res_0x7f11235e);
        }
        checkableImageView.setContentDescription(string);
    }

    public final void v2() {
        final Music music;
        MusicModel musicModel = this.D;
        if (musicModel != null && (music = musicModel.getMusic()) != null) {
            if (music.isCollected()) {
                ItemMobParam itemMobParamLJJJIL = LJJJIL();
                SearchChooseMusicResultClickEvent searchChooseMusicResultClickEventLIZ = C0YQV.LIZ(itemMobParamLJJJIL);
                searchChooseMusicResultClickEventLIZ.LL("click_cancel_favourite", music);
                searchChooseMusicResultClickEventLIZ.post();
                SearchChooseCancelFavouriteEvent searchChooseCancelFavouriteEvent = new SearchChooseCancelFavouriteEvent(itemMobParamLJJJIL);
                searchChooseCancelFavouriteEvent.LJJIJIIJI(itemMobParamLJJJIL.LJII);
                searchChooseCancelFavouriteEvent.LJJLIIIJ(itemMobParamLJJJIL.LJIILJJIL);
                searchChooseCancelFavouriteEvent.LJJLIIIJL(itemMobParamLJJJIL.LJIILLIIL);
                searchChooseCancelFavouriteEvent.LJJLL(itemMobParamLJJJIL.LJIIL);
                searchChooseCancelFavouriteEvent.LJJLIIIJLJLI(Integer.valueOf(itemMobParamLJJJIL.LJIIZILJ));
                searchChooseCancelFavouriteEvent.LJJI("creation_id", itemMobParamLJJJIL.LJJJI);
                searchChooseCancelFavouriteEvent.LJJIL(music.getMid());
                searchChooseCancelFavouriteEvent.post();
            } else {
                ItemMobParam itemMobParamLJJJIL2 = LJJJIL();
                SearchChooseMusicResultClickEvent searchChooseMusicResultClickEventLIZ2 = C0YQV.LIZ(itemMobParamLJJJIL2);
                searchChooseMusicResultClickEventLIZ2.LL("click_favourite_music", music);
                searchChooseMusicResultClickEventLIZ2.post();
                SearchChooseFavoriteMusicEvent searchChooseFavoriteMusicEvent = new SearchChooseFavoriteMusicEvent(itemMobParamLJJJIL2);
                searchChooseFavoriteMusicEvent.LJJIJIIJI(itemMobParamLJJJIL2.LJII);
                searchChooseFavoriteMusicEvent.LJJLIIIJ(itemMobParamLJJJIL2.LJIILJJIL);
                searchChooseFavoriteMusicEvent.LJJLIIIJL(itemMobParamLJJJIL2.LJIILLIIL);
                searchChooseFavoriteMusicEvent.LJJLL(itemMobParamLJJJIL2.LJIIL);
                searchChooseFavoriteMusicEvent.LJJLIIIJLJLI(Integer.valueOf(itemMobParamLJJJIL2.LJIIZILJ));
                searchChooseFavoriteMusicEvent.LJJI("creation_id", itemMobParamLJJJIL2.LJJJI);
                searchChooseFavoriteMusicEvent.LJJIL(music.getMid());
                searchChooseFavoriteMusicEvent.post();
            }
            boolean z = !music.isCollected();
            if (this.E != z) {
                this.E = z;
                this.y.LJI();
                t2();
            }
            ICollectMusicManager iCollectMusicManager = this.i;
            if (iCollectMusicManager != null) {
                String mid = music.getMid();
                if (mid == null) {
                    mid = "";
                }
                iCollectMusicManager.LJIILIIL(mid, z ? 1 : 0, new InterfaceC538910Ky6() { // from class: X.1DPd
                    @Override // X.InterfaceC538910Ky6
                    public final void onSuccess(boolean z2) throws Resources.NotFoundException {
                        music.setCollectStatus(z2 ? 1 : 0);
                        C2259481DPb.LJ(this.getContext(), z2);
                    }

                    @Override // X.InterfaceC538910Ky6
                    public final void LIZ(Throwable throwable, boolean z2) {
                        Intrinsics.checkNotNullParameter(throwable, "throwable");
                        C2259481DPb.LIZLLL(this.getContext(), z2, throwable);
                    }
                });
            }
        }
    }

    @Override // X.InterfaceC885650Yi0
    public final void LLLLLZL(SearchChooseMusicExtraInfo extraInfo) {
        Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
        this.G = extraInfo;
        this.H.LJII = extraInfo.n;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void s2(java.lang.String r12) {
        /*
            java.lang.String r0 = "mid"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r0 = X.C0ZGM.LIZ
            boolean r0 = r12.equals(r0)
            r2 = 1
            r11 = 0
            if (r0 != r2) goto Lc6
            r0 = 1
        L10:
            r10 = 0
            if (r0 == 0) goto Lc3
            com.ss.android.ugc.aweme.search.mob.ItemMobParam r4 = X.C0ZGM.LJ
        L15:
            java.lang.String r0 = X.C0ZGM.LIZ
            boolean r0 = r12.equals(r0)
            if (r0 != r2) goto Lc0
            boolean r9 = X.C0ZGM.LIZLLL
        L1f:
            java.lang.String r0 = X.C0ZGM.LIZ
            boolean r0 = r12.equals(r0)
            if (r0 != r2) goto Lbd
            r0 = 1
        L28:
            r7 = 0
            if (r0 == 0) goto Lb9
            long r5 = java.lang.System.currentTimeMillis()
            long r0 = X.C0ZGM.LIZIZ
            long r5 = r5 - r0
        L33:
            java.lang.String r0 = X.C0ZGM.LIZ
            boolean r0 = r12.equals(r0)
            if (r0 != r2) goto Lb6
            com.ss.android.ugc.aweme.music.model.Music r3 = X.C0ZGM.LIZJ
            if (r3 == 0) goto Lb7
            int r0 = X.C0ZGJ.LIZ(r3)
        L43:
            long r1 = (long) r0
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r0 >= 0) goto L4b
            if (r9 != 0) goto L4b
            r5 = r1
        L4b:
            if (r3 == 0) goto Lb2
            com.ss.android.ugc.aweme.search.music.choose.mob.SearchChooseMusicPlayTimeEvent r2 = new com.ss.android.ugc.aweme.search.music.choose.mob.SearchChooseMusicPlayTimeEvent
            r2.<init>(r4)
            if (r4 == 0) goto L78
            java.lang.String r0 = r4.LJII
            r2.LJJIJIIJI(r0)
            java.lang.String r0 = r4.LJIILJJIL
            r2.LJJLIIIJ(r0)
            java.lang.String r0 = r4.LJIILLIIL
            r2.LJJLIIIJL(r0)
            int r0 = r4.LJIIZILJ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.LJJLIIIJLJLI(r0)
            java.lang.String r0 = r4.LJFF
            r2.LJJZ(r0)
            java.lang.String r1 = r4.LJJJI
            java.lang.String r0 = "creation_id"
            r2.LJJI(r0, r1)
        L78:
            java.lang.String r0 = r3.getMid()
            r2.LJJIL(r0)
            int r0 = r3.getDuration()
            int r0 = r0 * 1000
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "time"
            r2.LJJI(r0, r1)
            java.lang.String r0 = "duration"
            r2.LJJI(r0, r1)
            java.lang.String r1 = java.lang.String.valueOf(r5)
            java.lang.String r0 = "stay_time"
            r2.LJJI(r0, r1)
            if (r9 == 0) goto Lb3
            java.lang.String r1 = "1"
        La0:
            java.lang.String r0 = "if_process_bar"
            r2.LJJI(r0, r1)
            r2.post()
            X.C0ZGM.LIZJ = r10
            X.C0ZGM.LIZIZ = r7
            X.C0ZGM.LIZ = r10
            X.C0ZGM.LIZLLL = r11
            X.C0ZGM.LJ = r10
        Lb2:
            return
        Lb3:
            java.lang.String r1 = "0"
            goto La0
        Lb6:
            r3 = r10
        Lb7:
            r0 = 0
            goto L43
        Lb9:
            r5 = 0
            goto L33
        Lbd:
            r0 = 0
            goto L28
        Lc0:
            r9 = 0
            goto L1f
        Lc3:
            r4 = r10
            goto L15
        Lc6:
            r0 = 0
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0ZGV.s2(java.lang.String):void");
    }

    public final void u2(int i, boolean z) {
        int i2;
        if (i == 1) {
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.itemView.getContext(), R.anim.rotate_anim);
            animationLoadAnimation.setInterpolator(new LinearInterpolator());
            this.r.setImageResource(R.drawable.__res_0x7f084977);
            this.r.startAnimation(animationLoadAnimation);
            return;
        }
        this.r.clearAnimation();
        this.r.clearAnimation();
        this.r.setVisibility(0);
        ImageView imageView = this.r;
        if (i == 2) {
            i2 = R.drawable.__res_0x7f0829d4;
        } else {
            i2 = R.drawable.__res_0x7f082948;
        }
        imageView.setImageResource(i2);
        w2(i, z);
    }

    public final void w2(int i, boolean z) {
        boolean z2;
        View view;
        View view2;
        View view3;
        View view4;
        View view5;
        View view6;
        if (i == 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            C0ZGW c0zgw = this.H;
            View view7 = c0zgw.LIZ.get();
            if (view7 != null && (view4 = c0zgw.LIZIZ.get()) != null && (view5 = c0zgw.LIZJ.get()) != null && (view6 = c0zgw.LIZLLL.get()) != null) {
                if (z) {
                    view7.setClickable(false);
                    ViewGroup.LayoutParams layoutParams = view4.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                    c0zgw.LJ = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                    c0zgw.LJFF = view5.getAlpha();
                    Object value = c0zgw.LJIIIIZZ.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    ((ValueAnimator) value).cancel();
                    Object value2 = c0zgw.LJIIIZ.getValue();
                    Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                    ((ValueAnimator) value2).cancel();
                    if (c0zgw.LJII) {
                        view6.setVisibility(0);
                    }
                    Object value3 = c0zgw.LJIIIIZZ.getValue();
                    Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
                    ((ValueAnimator) value3).start();
                    return;
                }
                ViewGroup.LayoutParams layoutParams2 = view4.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                if (((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin != ((Number) c0zgw.LJI.getValue()).intValue()) {
                    ViewGroup.LayoutParams layoutParams3 = view4.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                    ((ViewGroup.MarginLayoutParams) layoutParams3).rightMargin = ((Number) c0zgw.LJI.getValue()).intValue();
                    view4.requestLayout();
                }
                if (c0zgw.LJII) {
                    view6.setVisibility(0);
                }
                view5.setAlpha(1.0f);
                return;
            }
            return;
        }
        C0ZGW c0zgw2 = this.H;
        View view8 = c0zgw2.LIZ.get();
        if (view8 == null || (view = c0zgw2.LIZIZ.get()) == null || (view2 = c0zgw2.LIZJ.get()) == null || (view3 = c0zgw2.LIZLLL.get()) == null) {
            return;
        }
        if (z) {
            view8.setClickable(false);
            ViewGroup.LayoutParams layoutParams4 = view.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams4, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            c0zgw2.LJ = ((ViewGroup.MarginLayoutParams) layoutParams4).rightMargin;
            c0zgw2.LJFF = view2.getAlpha();
            Object value4 = c0zgw2.LJIIIIZZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
            ((ValueAnimator) value4).cancel();
            Object value5 = c0zgw2.LJIIIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value5, "getValue(...)");
            ((ValueAnimator) value5).cancel();
            if (c0zgw2.LJII) {
                view3.setVisibility(8);
            }
            Object value6 = c0zgw2.LJIIIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value6, "getValue(...)");
            ((ValueAnimator) value6).start();
            return;
        }
        ViewGroup.LayoutParams layoutParams5 = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams5, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        if (((ViewGroup.MarginLayoutParams) layoutParams5).rightMargin != 0) {
            ViewGroup.LayoutParams layoutParams6 = view.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams6, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams6).rightMargin = 0;
            view.requestLayout();
        }
        if (c0zgw2.LJII) {
            view3.setVisibility(8);
        }
        view2.setAlpha(0.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0447  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0471  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0487  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x04a8  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x04dd  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0173 A[PHI: r8
      0x0173: PHI (r8v3 com.bytedance.lighten.core.LightenImageRequestBuilder) = 
      (r8v11 com.bytedance.lighten.core.LightenImageRequestBuilder)
      (r8v13 com.bytedance.lighten.core.LightenImageRequestBuilder)
     binds: [B:65:0x0171, B:45:0x0131] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x023f  */
    @Override // X.InterfaceC885650Yi0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void z1(com.ss.android.ugc.aweme.shortvideo.model.MusicModel r12, com.ss.android.ugc.aweme.search.mob.ItemMobParam r13) {
        /*
            Method dump skipped, instructions count: 1300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0ZGV.z1(com.ss.android.ugc.aweme.shortvideo.model.MusicModel, com.ss.android.ugc.aweme.search.mob.ItemMobParam):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0ZGV(View itemView, IMusicExternalService iMusicExternalService, ICollectMusicManager iCollectMusicManager, ISearchMusicDependService iSearchMusicDependService, C0ZGG c0zgg) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.h = iMusicExternalService;
        this.i = iCollectMusicManager;
        this.j = iSearchMusicDependService;
        this.k = c0zgg;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.b3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.l = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tv_name);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.f2654m = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.m_5_res_0x7f0a597e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.n = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2___res_0x7f0abe15);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.o = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2v8_res_0x7f0abb89);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.p = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2p__res_0x7f0aba9d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.q = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nlg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.r = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.m_q);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        this.s = imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2ng_res_0x7f0aba2b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.f2655t = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2s0_res_0x7f0abb08);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.u = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.m_y);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        this.v = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._47s_res_0x7f0ac9ff);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
        this.w = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3im_res_0x7f0abfb3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, "findViewById(...)");
        DmtTextView dmtTextView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.pmi);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14;
        this.x = viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.m_m);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15, "findViewById(...)");
        CheckableImageView checkableImageView = (CheckableImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15;
        this.y = checkableImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.rut);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16, "findViewById(...)");
        this.z = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.rt__res_0x7f0a75ca);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.rt__res_0x7f0a75c9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18, "findViewById(...)");
        ViewGroup viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18;
        this.A = viewGroup2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2qd_res_0x7f0abaa1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19, "findViewById(...)");
        this.B = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3g5_res_0x7f0abf75);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20, "findViewById(...)");
        this.C = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20;
        this.H = new C0ZGW(viewGroup, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, dmtTextView, imageView);
        new SearchChooseMusicSeekAnim(viewGroup2);
        checkableImageView.setOnStateChangeListener(new InterfaceC1334110kiE() { // from class: X.0ZGa
            @Override // X.InterfaceC1334110kiE
            public final void onAnimationEnd() {
            }

            @Override // X.InterfaceC1334110kiE
            public final void onStateChange(int i) {
                if (i == 1) {
                    this.LIZ.x2();
                }
            }
        });
        C901060ZGj.LIZ(checkableImageView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(checkableImageView, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.search.music.choose.SearchChooseMusicViewHolder$setCollectionListener$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, SearchChooseMusicViewHolder$setCollectionListener$2.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(SearchChooseMusicViewHolder$setCollectionListener$2 searchChooseMusicViewHolder$setCollectionListener$2, View view) {
                String simpleName;
                C0ZGV c0zgv = searchChooseMusicViewHolder$setCollectionListener$2.a;
                IMusicExternalService iMusicExternalService2 = c0zgv.h;
                if (iMusicExternalService2 != null) {
                    if (iMusicExternalService2.LJI().isLogin()) {
                        c0zgv.v2();
                    } else {
                        Bundle bundle = new Bundle();
                        bundle.putString("enter_from", c0zgv.LJJJIL().LJII);
                        bundle.putString("enter_method", c0zgv.LJJJIL().LJIIIIZZ);
                        InterfaceC538980KyD interfaceC538980KyDLJI = c0zgv.h.LJI();
                        Context context = c0zgv.y.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        interfaceC538980KyDLJI.LIZIZ(context, bundle, new ALambdaS905S0100000_21(c0zgv, 203));
                    }
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(searchChooseMusicViewHolder$setCollectionListener$2.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.mu.cho1.SearchChooseMusicViewHolder$setCollectionListener$2", "com_ss_android_ugc_aweme_search_music_choose_SearchChooseMusicViewHolder$setCollectionListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS58S0100000_21(this, 74));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS58S0100000_21(this, 75));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS58S0100000_21(this, 73));
        ((SeekBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17).setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: X.0ZGL
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStartTrackingTouch(SeekBar seekBar) {
                this.a.F = true;
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStopTrackingTouch(SeekBar seekBar) {
                Music music;
                int progress;
                MusicModel musicModel;
                Music music2;
                C0ZGV c0zgv = this.a;
                c0zgv.F = false;
                MusicModel musicModel2 = c0zgv.D;
                if (musicModel2 != null && (music = musicModel2.getMusic()) != null) {
                    C0ZGV c0zgv2 = this.a;
                    String mid = music.getMid();
                    if (mid != null && mid.equals(C0ZGM.LIZ)) {
                        C0ZGM.LIZLLL = true;
                    }
                    if (seekBar != null) {
                        progress = seekBar.getProgress();
                    } else {
                        progress = 0;
                    }
                    boolean zLIZ = C0ZGN.LIZ(music, false, Long.valueOf((long) (((C0ZGJ.LIZ(music) * 1.0f) / 10000) * progress)), null);
                    SearchChooseMusicResultClickEvent searchChooseMusicResultClickEventLIZ = C0YQV.LIZ(c0zgv2.LJJJIL());
                    searchChooseMusicResultClickEventLIZ.LL("click_process_bar", music);
                    searchChooseMusicResultClickEventLIZ.post();
                    if (zLIZ && (musicModel = c0zgv2.D) != null && (music2 = musicModel.getMusic()) != null) {
                        C0ZGM.LIZJ = null;
                        C0ZGM.LIZIZ = 0L;
                        C0ZGM.LIZ = null;
                        C0ZGM.LIZLLL = false;
                        C0ZGM.LJ = null;
                        String mid2 = music2.getMid();
                        ItemMobParam itemMobParam = c0zgv2.LJJJIL();
                        Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
                        C0ZGM.LIZIZ = System.currentTimeMillis();
                        C0ZGM.LIZ = mid2;
                        C0ZGM.LJ = itemMobParam;
                        C0ZGM.LIZJ = music2;
                        C0YS5.LIZIZ(music2, c0zgv2.LJJJIL());
                    }
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                Music music;
                MusicModel musicModel = this.a.D;
                if (musicModel != null && (music = musicModel.getMusic()) != null) {
                    C0ZGV c0zgv = this.a;
                    if (c0zgv.F) {
                        c0zgv.B.setText(C534840KrX.LIZ(Float.valueOf(((C0ZGJ.LIZ(music) * 1.0f) / 10000) * i).intValue()));
                    }
                }
            }
        });
    }
}
