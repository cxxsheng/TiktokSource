package X;

import X.C0ALH;
import X.InterfaceC918970Zue;
import Y.ACListenerS16S0200000_2;
import Y.AConsumerS109S0100000_22;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.ISubscribe;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.chatroom.utils.OfflineImageUtils;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.message.model.IRankListAwardMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.BaseAnimationListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0aRd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C939420aRd extends LiveRecyclableWidget implements Observer<KVData> {
    public HSImageView a;
    public HSImageView b;
    public RelativeLayout c;
    public TextView d;
    public LottieAnimationView e;
    public View f;
    public HSImageView g;
    public HSImageView h;
    public boolean i;
    public ArrayList<Animator> k;

    /* renamed from: m, reason: collision with root package name */
    public AnimatedDrawable2 f2736m;
    public AnimatedDrawable2 n;
    public boolean j = true;
    public String l = "";

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3f8b;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a156";
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final void Ig() {
        AnimatedDrawable2 animatedDrawable2 = this.f2736m;
        if (animatedDrawable2 != null) {
            animatedDrawable2.stop();
        }
        AnimatedDrawable2 animatedDrawable22 = this.n;
        if (animatedDrawable22 != null) {
            animatedDrawable22.stop();
        }
        RelativeLayout relativeLayout = null;
        this.f2736m = null;
        this.n = null;
        this.l = "";
        TextView textView = this.d;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAwardTextView");
            textView = null;
        }
        textView.setText(this.l);
        RelativeLayout relativeLayout2 = this.c;
        if (relativeLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRankListAwardAnimationContainer");
        } else {
            relativeLayout = relativeLayout2;
        }
        UIUtils.setViewVisibility(relativeLayout, 8);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
        if (!this.i) {
            HSImageView hSImageView = this.g;
            HSImageView hSImageView2 = null;
            if (hSImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPkAnim");
                hSImageView = null;
            }
            hSImageView.setController(null);
            View view = this.f;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPkAnimContainer");
                view = null;
            }
            UIUtils.setViewVisibility(view, 4);
            HSImageView hSImageView3 = this.g;
            if (hSImageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPkAnim");
                hSImageView3 = null;
            }
            hSImageView3.clearAnimation();
            HSImageView hSImageView4 = this.h;
            if (hSImageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPKLevel");
            } else {
                hSImageView2 = hSImageView4;
            }
            hSImageView2.clearAnimation();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        ArrayList<Animator> arrayList = this.k;
        if (arrayList != null) {
            Iterator<Animator> it = arrayList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                Animator next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                Animator animator = next;
                animator.cancel();
                animator.removeAllListeners();
            }
            arrayList.clear();
        }
        Ig();
        LottieAnimationView lottieAnimationView = this.e;
        LottieAnimationView lottieAnimationView2 = null;
        if (lottieAnimationView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFansRankListLottie");
            lottieAnimationView = null;
        }
        lottieAnimationView.cancelAnimation();
        LottieAnimationView lottieAnimationView3 = this.e;
        if (lottieAnimationView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFansRankListLottie");
        } else {
            lottieAnimationView2 = lottieAnimationView3;
        }
        UIUtils.setViewVisibility(lottieAnimationView2, 8);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        this.i = DataCenterExtensionsKt.common(dataCenter).isAnchor();
        DataCenter dataCenter2 = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
        this.j = DataCenterExtensionsKt.common(dataCenter2).isPortrait();
        DataCenter dataCenter3 = this.dataCenter;
        dataCenter3.observe("fans_rank_list_award_anim", this);
        dataCenter3.observe("fans_rank_list_lottie", this);
        dataCenter3.observe("pk_activity_award_anim", this);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        InterfaceC1162204Zt<Room> room;
        Room value;
        User owner;
        ISubscribe iSubscribe;
        RelativeLayout.LayoutParams layoutParams;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.vdj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = (RelativeLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.vdk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.a = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.vdl);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.b = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.vdm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.d = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.h_3_res_0x7f0a398b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.e = (LottieAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.te__res_0x7f0a7fec);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id.na1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.g = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.m8h);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.h = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        LottieAnimationView lottieAnimationView = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null && (owner = value.getOwner()) != null && (iSubscribe = owner.subscribe) != null && iSubscribe.getOpen() == 1) {
            LottieAnimationView lottieAnimationView2 = this.e;
            if (lottieAnimationView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFansRankListLottie");
                lottieAnimationView2 = null;
            }
            ViewGroup.LayoutParams layoutParams2 = lottieAnimationView2.getLayoutParams();
            if ((layoutParams2 instanceof RelativeLayout.LayoutParams) && (layoutParams = (RelativeLayout.LayoutParams) layoutParams2) != null) {
                layoutParams.leftMargin = C1621630sBy.LIZJ(-20.0f);
                LottieAnimationView lottieAnimationView3 = this.e;
                if (lottieAnimationView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mFansRankListLottie");
                } else {
                    lottieAnimationView = lottieAnimationView3;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(lottieAnimationView, layoutParams);
            }
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        String key2;
        String key3;
        IImageModel iImageModel;
        KVData kVData = (KVData) obj;
        if (this.context != null && this.isViewValid) {
            HSImageView hSImageView = null;
            HSImageView hSImageView2 = null;
            LottieAnimationView lottieAnimationView = null;
            LottieAnimationView lottieAnimationView2 = null;
            HSImageView hSImageView3 = null;
            if (kVData != null) {
                key = kVData.getKey();
            } else {
                key = null;
            }
            if (Intrinsics.areEqual(key, "fans_rank_list_award_anim")) {
                Object obj2 = this.dataCenter.get("fans_rank_list_award_anim", (String) C21248617yr.LIZLLL(IRankListAwardMessage.class));
                Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                IRankListAwardMessage iRankListAwardMessage = (IRankListAwardMessage) obj2;
                if (this.j) {
                    int rank = iRankListAwardMessage.getRank();
                    if (rank == 1) {
                        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a12e);
                        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                        this.l = strLJJIII;
                    } else {
                        String strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f11a12d, Integer.valueOf(rank));
                        Intrinsics.checkNotNullExpressionValue(strLJJIIJ, "getString(...)");
                        this.l = strLJJIIJ;
                    }
                    RelativeLayout relativeLayout = this.c;
                    if (relativeLayout == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mRankListAwardAnimationContainer");
                        relativeLayout = null;
                    }
                    UIUtils.setViewVisibility(relativeLayout, 0);
                    TextView textView = this.d;
                    if (textView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mAwardTextView");
                        textView = null;
                    }
                    UIUtils.setViewVisibility(textView, 4);
                    RelativeLayout relativeLayout2 = this.c;
                    if (relativeLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mRankListAwardAnimationContainer");
                        relativeLayout2 = null;
                    }
                    relativeLayout2.setAlpha(1.0f);
                    BaseControllerListener<ImageInfo> baseControllerListener = new BaseControllerListener<ImageInfo>() { // from class: X.0aRa
                        @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                        public final void onFailure(String str, Throwable th) {
                            this.LIZ.Ig();
                        }

                        @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                        public final void onFinalImageSet(String str, Object obj3, Animatable animatable) {
                            if (animatable != null && (animatable instanceof AnimatedDrawable2)) {
                                final C939420aRd c939420aRd = this.LIZ;
                                c939420aRd.f2736m = (AnimatedDrawable2) animatable;
                                BaseControllerListener<ImageInfo> baseControllerListener2 = new BaseControllerListener<ImageInfo>() { // from class: X.0aRZ
                                    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                                    public final void onFailure(String str2, Throwable th) {
                                        c939420aRd.Ig();
                                    }

                                    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                                    public final void onFinalImageSet(String str2, Object obj4, Animatable animatable2) {
                                        AnimatedDrawable2 animatedDrawable2;
                                        if (animatable2 != null && (animatable2 instanceof AnimatedDrawable2)) {
                                            final C939420aRd c939420aRd2 = c939420aRd;
                                            AnimatedDrawable2 animatedDrawable22 = (AnimatedDrawable2) animatable2;
                                            c939420aRd2.n = animatedDrawable22;
                                            animatedDrawable22.setAnimationListener(new BaseAnimationListener() { // from class: X.0aRY
                                                @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                                                public final void onAnimationStart(AnimatedDrawable2 animatedDrawable23) {
                                                    long j;
                                                    C939420aRd c939420aRd3 = c939420aRd2;
                                                    TextView textView2 = c939420aRd3.d;
                                                    RelativeLayout relativeLayout3 = null;
                                                    if (textView2 == null) {
                                                        Intrinsics.throwUninitializedPropertyAccessException("mAwardTextView");
                                                        textView2 = null;
                                                    }
                                                    UIUtils.setViewVisibility(textView2, 0);
                                                    c939420aRd3.k = new ArrayList<>();
                                                    TextView textView3 = c939420aRd3.d;
                                                    if (textView3 == null) {
                                                        Intrinsics.throwUninitializedPropertyAccessException("mAwardTextView");
                                                        textView3 = null;
                                                    }
                                                    textView3.setText(c939420aRd3.l);
                                                    TextView textView4 = c939420aRd3.d;
                                                    if (textView4 == null) {
                                                        Intrinsics.throwUninitializedPropertyAccessException("mAwardTextView");
                                                        textView4 = null;
                                                    }
                                                    textView4.setAlpha(0.0f);
                                                    TextView textView5 = c939420aRd3.d;
                                                    if (textView5 == null) {
                                                        Intrinsics.throwUninitializedPropertyAccessException("mAwardTextView");
                                                        textView5 = null;
                                                    }
                                                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView5, "alpha", 0.0f, 1.0f);
                                                    if (objectAnimatorOfFloat != null) {
                                                        if (LiveFlavorUtils.isDouyin) {
                                                            j = 1300;
                                                        } else {
                                                            j = 1000;
                                                        }
                                                        objectAnimatorOfFloat.setStartDelay(j);
                                                        objectAnimatorOfFloat.setDuration(200L);
                                                    }
                                                    TextView textView6 = c939420aRd3.d;
                                                    if (textView6 == null) {
                                                        Intrinsics.throwUninitializedPropertyAccessException("mAwardTextView");
                                                        textView6 = null;
                                                    }
                                                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(textView6, "alpha", 1.0f, 0.0f);
                                                    if (objectAnimatorOfFloat2 != null) {
                                                        objectAnimatorOfFloat2.setStartDelay(3300L);
                                                        objectAnimatorOfFloat2.setDuration(700L);
                                                    }
                                                    RelativeLayout relativeLayout4 = c939420aRd3.c;
                                                    if (relativeLayout4 == null) {
                                                        Intrinsics.throwUninitializedPropertyAccessException("mRankListAwardAnimationContainer");
                                                    } else {
                                                        relativeLayout3 = relativeLayout4;
                                                    }
                                                    ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(relativeLayout3, "alpha", 1.0f, 0.0f);
                                                    if (objectAnimatorOfFloat3 != null) {
                                                        objectAnimatorOfFloat3.setStartDelay(3300L);
                                                        objectAnimatorOfFloat3.setDuration(700L);
                                                    }
                                                    AnimatorSet animatorSet = new AnimatorSet();
                                                    animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
                                                    animatorSet.start();
                                                    ArrayList<Animator> arrayList = c939420aRd3.k;
                                                    if (arrayList != null) {
                                                        arrayList.add(animatorSet);
                                                    }
                                                    C2359291HGy.LIZLLL().sendLog("livesdk_fansranklist_endanimation_show");
                                                }
                                            });
                                        }
                                        final C939420aRd c939420aRd3 = c939420aRd;
                                        if (c939420aRd3.n != null && (animatedDrawable2 = c939420aRd3.f2736m) != null) {
                                            animatedDrawable2.start();
                                            AnimatedDrawable2 animatedDrawable23 = c939420aRd3.n;
                                            if (animatedDrawable23 != null) {
                                                animatedDrawable23.start();
                                            }
                                            TimonTransmit.android_view_View_postDelayed(c939420aRd3.contentView, new Runnable() { // from class: X.0aRc
                                                public CallbackRunnable _d_p;

                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    c939420aRd3.Ig();
                                                }
                                            }, 4000L);
                                            return;
                                        }
                                        c939420aRd3.Ig();
                                    }
                                };
                                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(baseControllerListener2);
                                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder = pipelineDraweeControllerBuilderNewDraweeControllerBuilder;
                                pipelineDraweeControllerBuilder.setUri(Uri.parse(new SSettingKey<String>() { // from class: X.0aRb
                                    {
                                        String str2;
                                        if (LiveFlavorUtils.isDouyin) {
                                            str2 = "https://p3.douyinpic.com/aweme-client-static-resource/ranklist_fans_club_guang.webp~tplv-obj.image";
                                        } else {
                                            str2 = "";
                                        }
                                    }
                                }.getValue()));
                                pipelineDraweeControllerBuilder.setAutoPlayAnimations(false);
                                AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilder.build();
                                HSImageView hSImageView4 = c939420aRd.b;
                                if (hSImageView4 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("mRankListAwardAnimationLight");
                                    hSImageView4 = null;
                                }
                                hSImageView4.setController(abstractDraweeControllerBuild);
                            }
                        }
                    };
                    PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(baseControllerListener);
                    PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder = pipelineDraweeControllerBuilderNewDraweeControllerBuilder;
                    pipelineDraweeControllerBuilder.setUri(Uri.parse(new SSettingKey<String>() { // from class: X.0aRe
                        {
                            String str;
                            if (LiveFlavorUtils.isDouyin) {
                                str = "https://p3.douyinpic.com/aweme-client-static-resource/ranklist_fans_club_di.webp~tplv-obj.image";
                            } else {
                                str = "";
                            }
                        }
                    }.getValue()));
                    pipelineDraweeControllerBuilder.setAutoPlayAnimations(false);
                    AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilder.build();
                    HSImageView hSImageView4 = this.a;
                    if (hSImageView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mRankListAwardAnimationDi");
                    } else {
                        hSImageView2 = hSImageView4;
                    }
                    hSImageView2.setController(abstractDraweeControllerBuild);
                    return;
                }
                return;
            }
            if (kVData != null) {
                key2 = kVData.getKey();
            } else {
                key2 = null;
            }
            if (Intrinsics.areEqual(key2, "fans_rank_list_lottie")) {
                if (((Boolean) this.dataCenter.get("fans_rank_list_lottie", (String) Boolean.FALSE)).booleanValue()) {
                    LottieAnimationView lottieAnimationView3 = this.e;
                    if (lottieAnimationView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mFansRankListLottie");
                    } else {
                        lottieAnimationView = lottieAnimationView3;
                    }
                    lottieAnimationView.setVisibility(0);
                    lottieAnimationView.setRepeatCount(-1);
                    OfflineImageUtils.INSTANCE.loadLottieZipAndPlay(lottieAnimationView, "/revenue/entrance/ttlive_fans_rank_tip_lottie.zip");
                    return;
                }
                LottieAnimationView lottieAnimationView4 = this.e;
                if (lottieAnimationView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mFansRankListLottie");
                    lottieAnimationView4 = null;
                }
                lottieAnimationView4.cancelAnimation();
                LottieAnimationView lottieAnimationView5 = this.e;
                if (lottieAnimationView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mFansRankListLottie");
                } else {
                    lottieAnimationView2 = lottieAnimationView5;
                }
                UIUtils.setViewVisibility(lottieAnimationView2, 8);
                return;
            }
            if (kVData != null) {
                key3 = kVData.getKey();
            } else {
                key3 = null;
            }
            if (!Intrinsics.areEqual(key3, "pk_activity_award_anim")) {
                return;
            }
            Object obj3 = this.dataCenter.get("pk_activity_award_anim", (String) C21248617yr.LIZLLL(IRankListAwardMessage.class));
            Intrinsics.checkNotNullExpressionValue(obj3, "get(...)");
            final IRankListAwardMessage message = (IRankListAwardMessage) obj3;
            if (!this.j) {
                return;
            }
            Intrinsics.checkNotNullParameter(message, "message");
            View view = this.f;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPkAnimContainer");
                view = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS16S0200000_2(message, this, 133));
            RelativeLayout relativeLayout3 = this.c;
            if (relativeLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRankListAwardAnimationContainer");
                relativeLayout3 = null;
            }
            UIUtils.setViewVisibility(relativeLayout3, 4);
            View view2 = this.f;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPkAnimContainer");
                view2 = null;
            }
            UIUtils.setViewVisibility(view2, 4);
            if (LiveImageUtils.LJIIIZ(message.getAssetImage())) {
                HSImageView hSImageView5 = this.h;
                if (hSImageView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPKLevel");
                    hSImageView5 = null;
                }
                UIUtils.setViewVisibility(hSImageView5, 4);
                ImageRequest[] imageRequestArrLJIIZILJ = ImageLoader.LJIIZILJ(message.getAssetImage(), null, null, false);
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder2 = Fresco.newDraweeControllerBuilder();
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setControllerListener(new BaseControllerListener<Object>() { // from class: com.bytedance.android.livesdk.chatroom.widget.FansRankListAnimationWidget$loadPKAnim$controller$1
                    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                    public final void onFinalImageSet(String str, Object obj4, Animatable animatable) {
                        super.onFinalImageSet(str, obj4, animatable);
                        View view3 = this.LIZ.f;
                        if (view3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mPkAnimContainer");
                            view3 = null;
                        }
                        UIUtils.setViewVisibility(view3, 0);
                        ((InterfaceC918970Zue) Observable.timer(4000L, TimeUnit.MILLISECONDS).as(this.LIZ.autoDisposeWithTransformer())).LIZ(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this.LIZ, 184), 70));
                    }
                });
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setFirstAvailableImageRequests(imageRequestArrLJIIZILJ);
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setAutoPlayAnimations(true);
                AbstractDraweeController abstractDraweeControllerBuild2 = pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.build();
                Intrinsics.checkNotNullExpressionValue(abstractDraweeControllerBuild2, "build(...)");
                HSImageView hSImageView6 = this.g;
                if (hSImageView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPkAnim");
                } else {
                    hSImageView3 = hSImageView6;
                }
                hSImageView3.setController(abstractDraweeControllerBuild2);
                return;
            }
            HSImageView hSImageView7 = this.h;
            if (hSImageView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPKLevel");
                hSImageView7 = null;
            }
            UIUtils.setViewVisibility(hSImageView7, 0);
            C0ALH gradeMedal = message.getGradeMedal();
            if (gradeMedal != null) {
                iImageModel = gradeMedal.LIZ;
            } else {
                iImageModel = null;
            }
            ImageRequest[] imageRequestArrLJIIZILJ2 = ImageLoader.LJIIZILJ(iImageModel, null, null, false);
            if (imageRequestArrLJIIZILJ2 == null || imageRequestArrLJIIZILJ2.length == 0) {
                return;
            }
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder3 = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder3.setControllerListener(new BaseControllerListener<Object>() { // from class: com.bytedance.android.livesdk.chatroom.widget.FansRankListAnimationWidget$loadPKAnim$controller$2
                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFinalImageSet(String str, Object obj4, Animatable animatable) {
                    C0ALH gradeMedal2;
                    super.onFinalImageSet(str, obj4, animatable);
                    View view3 = this.LIZ.f;
                    IImageModel iImageModel2 = null;
                    if (view3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mPkAnimContainer");
                        view3 = null;
                    }
                    UIUtils.setViewVisibility(view3, 0);
                    HSImageView hSImageView8 = this.LIZ.h;
                    if (hSImageView8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mPKLevel");
                        hSImageView8 = null;
                    }
                    IRankListAwardMessage iRankListAwardMessage2 = message;
                    if (iRankListAwardMessage2 != null && (gradeMedal2 = iRankListAwardMessage2.getGradeMedal()) != null) {
                        iImageModel2 = gradeMedal2.LIZIZ;
                    }
                    ImageLoader.LJFF(hSImageView8, iImageModel2);
                    ((InterfaceC918970Zue) Observable.timer(4000L, TimeUnit.MILLISECONDS).as(this.LIZ.autoDisposeWithTransformer())).LIZ(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this.LIZ, 185), 70));
                }
            });
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder3.setFirstAvailableImageRequests(imageRequestArrLJIIZILJ2);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder3.setAutoPlayAnimations(true);
            AbstractDraweeController abstractDraweeControllerBuild3 = pipelineDraweeControllerBuilderNewDraweeControllerBuilder3.build();
            Intrinsics.checkNotNullExpressionValue(abstractDraweeControllerBuild3, "build(...)");
            HSImageView hSImageView8 = this.g;
            if (hSImageView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPkAnim");
            } else {
                hSImageView = hSImageView8;
            }
            hSImageView.setController(abstractDraweeControllerBuild3);
        }
    }
}
