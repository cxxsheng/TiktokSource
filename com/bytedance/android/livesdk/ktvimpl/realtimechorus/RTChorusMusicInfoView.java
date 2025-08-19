package com.bytedance.android.livesdk.ktvimpl.realtimechorus;

import X.C0PUY;
import X.C0QBB;
import X.C0XNL;
import X.C1621630sBy;
import X.C661580PqT;
import X.InterfaceC649360PSh;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.animator.AnimationListener$Start;
import com.bytedance.android.live.liveinteract.animator.AnimatorBuilder;
import com.bytedance.android.live.liveinteract.animator.LiveAnimator;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.RTChorusMusicInfoView;
import com.bytedance.android.livesdkapi.depend.message.BackgroundMaterial;
import com.bytedance.android.livesdkapi.depend.message.MidiSkinDressInfo;
import com.bytedance.android.livesdkapi.depend.message.MidiSkinMaterial;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.text.SimpleDateFormat;
import java.util.Locale;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class RTChorusMusicInfoView extends ConstraintLayout {
    public MidiSkinDressInfo a;
    public HSImageView b;
    public ConstraintLayout c;
    public TextView d;
    public TextView e;
    public ConstraintLayout f;
    public TextView g;
    public TextView h;
    public ConstraintLayout i;
    public TextView j;
    public long k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public Disposable f6781m;
    public final CompositeDisposable n;
    public InterfaceC649360PSh o;
    public final NextLiveData<Pair<Boolean, C0PUY>> p;

    public final int getCurShowMode() {
        return this.l;
    }

    public final void D1() {
        Disposable disposable = this.f6781m;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
    }

    private final IImageModel getMusicInfoBgModel() {
        String dressId;
        String dressId2;
        MidiSkinMaterial material;
        BackgroundMaterial bg;
        MidiSkinDressInfo midiSkinDressInfo = this.a;
        if (midiSkinDressInfo != null) {
            dressId = midiSkinDressInfo.getDressId();
        } else {
            dressId = null;
        }
        if (!TextUtils.isEmpty(dressId)) {
            MidiSkinDressInfo midiSkinDressInfo2 = this.a;
            if (midiSkinDressInfo2 != null) {
                dressId2 = midiSkinDressInfo2.getDressId();
            } else {
                dressId2 = null;
            }
            if (!Intrinsics.areEqual(dressId2, "0")) {
                MidiSkinDressInfo midiSkinDressInfo3 = this.a;
                if (midiSkinDressInfo3 == null || (material = midiSkinDressInfo3.getMaterial()) == null || (bg = material.getBg()) == null) {
                    return null;
                }
                return bg.getSongTitleBgImage();
            }
        }
        String str = C661580PqT.LIZ;
        return IImageModel.CC.genBy(C661580PqT.LIZLLL);
    }

    public final void LJLLI(MidiSkinDressInfo midiSkinDressInfo) {
        this.a = midiSkinDressInfo;
        LiveImageUtils.LJIILL(this.b, getMusicInfoBgModel(), ImageView.ScaleType.FIT_XY);
    }

    public final void H1(String musicTitle) {
        Intrinsics.checkNotNullParameter(musicTitle, "musicTitle");
        TextView textView = this.g;
        if (textView != null) {
            textView.setText(musicTitle);
        }
        TextView textView2 = this.d;
        if (textView2 != null) {
            textView2.setText(musicTitle);
        }
    }

    public final void I1(long j) {
        if (j >= 1000) {
            long j2 = this.k - j;
            if (-999 <= j2 && j2 < 1000) {
                return;
            }
            this.k = j;
            String str = new SimpleDateFormat("mm:ss", Locale.US).format(Long.valueOf(j));
            TextView textView = this.e;
            if (textView != null) {
                textView.setText(str);
            }
            TextView textView2 = this.h;
            if (textView2 == null) {
                return;
            }
            textView2.setText(str);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.rea5.RTChorusMusicInfoView", "com_bytedance_android_livesdk_ktvimpl_realtimechorus_RTChorusMusicInfoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void E1(int i) {
        if (this.l == i) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switchMode ");
        sb.append(i);
        ALogger.i("RTChorusMusicInfoView", StringBuilderCache.release(sb));
        this.l = i;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        ConstraintLayout constraintLayout = this.i;
                        ConstraintLayout constraintLayout2 = this.c;
                        ConstraintLayout constraintLayout3 = this.f;
                        if (constraintLayout != null && constraintLayout2 != null && constraintLayout3 != null) {
                            constraintLayout.clearAnimation();
                            constraintLayout2.clearAnimation();
                            constraintLayout3.clearAnimation();
                            if (getVisibility() != 4) {
                                UtilityKotlinExtentionsKt.LJIJJ(this);
                            }
                        }
                        D1();
                        return;
                    }
                    return;
                }
                final ConstraintLayout constraintLayout4 = this.i;
                final ConstraintLayout constraintLayout5 = this.c;
                final ConstraintLayout constraintLayout6 = this.f;
                if (constraintLayout4 == null || constraintLayout5 == null || constraintLayout6 == null) {
                    return;
                }
                AnimatorBuilder animatorBuilderLIZ = LiveAnimator.LIZ(constraintLayout5);
                animatorBuilderLIZ.LIZ();
                animatorBuilderLIZ.LIZ.LIZIZ = 200L;
                animatorBuilderLIZ.onStart(new AnimationListener$Start() { // from class: X.0PUk
                    @Override // com.bytedance.android.live.liveinteract.animator.AnimationListener$Start
                    public final void onStart() {
                        UtilityKotlinExtentionsKt.LJIL(constraintLayout5);
                        constraintLayout5.setAlpha(0.0f);
                    }
                });
                animatorBuilderLIZ.LIZ.LJIIIIZZ = new C0QBB() { // from class: X.0PUl
                    @Override // X.C0QBB
                    public final void onStop() {
                        UtilityKotlinExtentionsKt.LJIL(constraintLayout5);
                        RTChorusMusicInfoView rTChorusMusicInfoView = this;
                        if (rTChorusMusicInfoView.getVisibility() != 0) {
                            UtilityKotlinExtentionsKt.LJIL(rTChorusMusicInfoView);
                        }
                    }
                };
                animatorBuilderLIZ.LJ();
                AnimatorBuilder animatorBuilderLIZ2 = LiveAnimator.LIZ(constraintLayout4, constraintLayout6);
                animatorBuilderLIZ2.LIZIZ();
                LiveAnimator liveAnimator = animatorBuilderLIZ2.LIZ;
                liveAnimator.LIZIZ = 200L;
                liveAnimator.LJIIIIZZ = new C0QBB() { // from class: X.0PUo
                    @Override // X.C0QBB
                    public final void onStop() {
                        UtilityKotlinExtentionsKt.LJIJI(constraintLayout4);
                        UtilityKotlinExtentionsKt.LJIJI(constraintLayout6);
                    }
                };
                animatorBuilderLIZ2.LJ();
                return;
            }
            final ConstraintLayout constraintLayout7 = this.i;
            final ConstraintLayout constraintLayout8 = this.c;
            final ConstraintLayout constraintLayout9 = this.f;
            if (constraintLayout7 != null && constraintLayout8 != null && constraintLayout9 != null) {
                AnimatorBuilder animatorBuilderLIZ3 = LiveAnimator.LIZ(constraintLayout9);
                animatorBuilderLIZ3.LIZ();
                animatorBuilderLIZ3.LIZ.LIZIZ = 200L;
                animatorBuilderLIZ3.onStart(new AnimationListener$Start() { // from class: X.0PUi
                    @Override // com.bytedance.android.live.liveinteract.animator.AnimationListener$Start
                    public final void onStart() {
                        UtilityKotlinExtentionsKt.LJIL(constraintLayout9);
                        constraintLayout9.setAlpha(0.0f);
                    }
                });
                animatorBuilderLIZ3.LIZ.LJIIIIZZ = new C0QBB() { // from class: X.0PUj
                    @Override // X.C0QBB
                    public final void onStop() {
                        UtilityKotlinExtentionsKt.LJIL(constraintLayout9);
                        RTChorusMusicInfoView rTChorusMusicInfoView = this;
                        if (rTChorusMusicInfoView.getVisibility() != 0) {
                            UtilityKotlinExtentionsKt.LJIL(rTChorusMusicInfoView);
                        }
                    }
                };
                animatorBuilderLIZ3.LJ();
                AnimatorBuilder animatorBuilderLIZ4 = LiveAnimator.LIZ(constraintLayout7, constraintLayout8);
                animatorBuilderLIZ4.LIZIZ();
                LiveAnimator liveAnimator2 = animatorBuilderLIZ4.LIZ;
                liveAnimator2.LIZIZ = 200L;
                liveAnimator2.LJIIIIZZ = new C0QBB() { // from class: X.0PUn
                    @Override // X.C0QBB
                    public final void onStop() {
                        UtilityKotlinExtentionsKt.LJIJI(constraintLayout7);
                        UtilityKotlinExtentionsKt.LJIJI(constraintLayout8);
                    }
                };
                animatorBuilderLIZ4.LJ();
            }
            D1();
            return;
        }
        final ConstraintLayout constraintLayout10 = this.i;
        final ConstraintLayout constraintLayout11 = this.c;
        final ConstraintLayout constraintLayout12 = this.f;
        if (constraintLayout10 == null || constraintLayout11 == null || constraintLayout12 == null) {
            return;
        }
        AnimatorBuilder animatorBuilderLIZ5 = LiveAnimator.LIZ(constraintLayout10);
        animatorBuilderLIZ5.LIZ();
        animatorBuilderLIZ5.LIZ.LIZIZ = 200L;
        animatorBuilderLIZ5.onStart(new AnimationListener$Start() { // from class: X.0PUg
            @Override // com.bytedance.android.live.liveinteract.animator.AnimationListener$Start
            public final void onStart() {
                UtilityKotlinExtentionsKt.LJIL(constraintLayout10);
                constraintLayout10.setAlpha(0.0f);
            }
        });
        animatorBuilderLIZ5.LIZ.LJIIIIZZ = new C0QBB() { // from class: X.0PUh
            @Override // X.C0QBB
            public final void onStop() {
                UtilityKotlinExtentionsKt.LJIL(constraintLayout10);
                RTChorusMusicInfoView rTChorusMusicInfoView = this;
                if (rTChorusMusicInfoView.getVisibility() != 0) {
                    UtilityKotlinExtentionsKt.LJIL(rTChorusMusicInfoView);
                }
            }
        };
        animatorBuilderLIZ5.LJ();
        AnimatorBuilder animatorBuilderLIZ6 = LiveAnimator.LIZ(constraintLayout11, constraintLayout12);
        animatorBuilderLIZ6.LIZIZ();
        LiveAnimator liveAnimator3 = animatorBuilderLIZ6.LIZ;
        liveAnimator3.LIZIZ = 200L;
        liveAnimator3.LJIIIIZZ = new C0QBB() { // from class: X.0PUm
            @Override // X.C0QBB
            public final void onStop() {
                UtilityKotlinExtentionsKt.LJIJI(constraintLayout11);
                UtilityKotlinExtentionsKt.LJIJI(constraintLayout12);
            }
        };
        animatorBuilderLIZ6.LJ();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RTChorusMusicInfoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RTChorusMusicInfoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.k = Long.MAX_VALUE;
        this.l = -1;
        this.n = new CompositeDisposable();
        this.p = new NextLiveData<>();
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d412b, this);
        this.c = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ka2);
        HSImageView hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.rs0);
        this.b = hSImageView;
        LiveImageUtils.LJIILL(hSImageView, getMusicInfoBgModel(), ImageView.ScaleType.FIT_XY);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kbe);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ka3);
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ka4);
        this.f = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.a6x);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.a65);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.a6y);
        this.g = textView;
        if (textView != null) {
            textView.setMaxWidth(C1621630sBy.LJIJ() - C1621630sBy.LIZJ(170.0f));
        }
        this.h = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.a6z);
        this.i = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r_y_res_0x7f0a78c4);
        this.j = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r_1_res_0x7f0a78c7);
        E1(0);
    }
}
