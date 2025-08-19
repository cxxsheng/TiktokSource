package X;

import Y.ACListenerS40S0100000_2;
import Y.ACListenerS43S0100000_6;
import android.graphics.drawable.Animatable;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.RotateAnimation;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SayHelloContent;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bvk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C308130Bvk extends AbstractC1712810uZ2 {
    public View LJIIIZ;
    public View LJIIJ;
    public View LJIIJJI;
    public View LJIIL;
    public RemoteImageView LJIILIIL;
    public RemoteImageView LJIILJJIL;
    public RemoteImageView LJIILL;
    public Animation LJIILLIIL;
    public final C308060Bvd LJIIZILJ;
    public final String LJIJ;

    @Override // X.AbstractC1712810uZ2
    public final String LJFF() {
        return this.LJIJ;
    }

    @Override // X.AbstractC1712810uZ2
    public final List<Emoji> LJ() {
        List<Emoji> emojiList;
        SayHelloContent sayHelloContent = this.LIZLLL;
        if (sayHelloContent != null) {
            emojiList = sayHelloContent.getEmojiList(LJI());
        } else {
            emojiList = null;
        }
        return C0G0D.LIZ(emojiList);
    }

    @Override // X.AbstractC1712810uZ2
    public final String LJIIIIZZ() {
        boolean z;
        List<Emoji> listLJ;
        List<Emoji> listLJ2 = LJ();
        if (listLJ2 != null && !listLJ2.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        String strRelease = "";
        if (z) {
            return "";
        }
        if (LJ().size() > 3) {
            listLJ = LJ().subList(0, 3);
        } else {
            listLJ = LJ();
        }
        int size = listLJ.size();
        for (int i = 0; i < size; i++) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strRelease);
            sb.append(listLJ.get(i).getId());
            strRelease = StringBuilderCache.release(sb);
            if (i != listLJ.size() - 1) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append(',');
                strRelease = StringBuilderCache.release(sb2);
            }
        }
        return strRelease;
    }

    public final void LJIIJJI() {
        if (LJ().size() < 3) {
            return;
        }
        RemoteImageView remoteImageView = this.LJIILIIL;
        RemoteImageView remoteImageView2 = null;
        if (remoteImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("emojiIvFirst");
            remoteImageView = null;
        }
        C0MOY.LIZLLL(remoteImageView, LJ().get(0).getAnimateUrl(), this.LJIIZILJ);
        RemoteImageView remoteImageView3 = this.LJIILJJIL;
        if (remoteImageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("emojiIvSecond");
            remoteImageView3 = null;
        }
        C0MOY.LIZLLL(remoteImageView3, LJ().get(1).getAnimateUrl(), this.LJIIZILJ);
        RemoteImageView remoteImageView4 = this.LJIILL;
        if (remoteImageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("emojiIvThird");
        } else {
            remoteImageView2 = remoteImageView4;
        }
        C0MOY.LIZLLL(remoteImageView2, LJ().get(2).getAnimateUrl(), this.LJIIZILJ);
    }

    @Override // X.AbstractC1712810uZ2
    public final void LJIIIZ() {
        super.LJIIIZ();
        this.LJIIIZ = LIZLLL(R.id.oei);
        this.LJIIJJI = LIZLLL(R.id.pwr);
        this.LJIIJ = LIZLLL(R.id.md4);
        this.LJIIL = LIZLLL(R.id.md3);
        this.LJIILIIL = (RemoteImageView) LIZLLL(R.id.e2z);
        this.LJIILJJIL = (RemoteImageView) LIZLLL(R.id.e21);
        this.LJIILL = (RemoteImageView) LIZLLL(R.id.e23);
        RotateAnimation rotateAnimationLIZ = C308080Bvf.LIZ(400);
        Intrinsics.checkNotNullExpressionValue(rotateAnimationLIZ, "getRotateAnimation(...)");
        this.LJIILLIIL = rotateAnimationLIZ;
        View view = this.LJIIJJI;
        RemoteImageView remoteImageView = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingIv");
            view = null;
        }
        Animation animation = this.LJIILLIIL;
        if (animation == null) {
            Intrinsics.throwUninitializedPropertyAccessException("animation");
            animation = null;
        }
        view.startAnimation(animation);
        View view2 = this.LJIIJ;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reloadLayout");
            view2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS43S0100000_6(this, 497));
        RemoteImageView remoteImageView2 = this.LJIILIIL;
        if (remoteImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("emojiIvFirst");
            remoteImageView2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteImageView2, new ACListenerS40S0100000_2(this, 2448));
        RemoteImageView remoteImageView3 = this.LJIILJJIL;
        if (remoteImageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("emojiIvSecond");
            remoteImageView3 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteImageView3, new ACListenerS40S0100000_2(this, 2449));
        RemoteImageView remoteImageView4 = this.LJIILL;
        if (remoteImageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("emojiIvThird");
        } else {
            remoteImageView = remoteImageView4;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteImageView, new ACListenerS40S0100000_2(this, 2450));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0Bvd] */
    public C308130Bvk(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.LJIIZILJ = new BaseControllerListener<ImageInfo>() { // from class: X.0Bvd
            public int LIZ;
            public int LIZIZ;

            public final void LIZIZ() {
                if (this.LIZIZ == 3) {
                    View view = this.LIZJ.LJIIJJI;
                    View view2 = null;
                    if (view == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("loadingIv");
                        view = null;
                    }
                    view.setVisibility(8);
                    View view3 = this.LIZJ.LJIIJJI;
                    if (view3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("loadingIv");
                        view3 = null;
                    }
                    C308080Bvf.LIZJ(view3);
                    if (this.LIZ != this.LIZIZ) {
                        View view4 = this.LIZJ.LJIIL;
                        if (view4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("emojiLayout");
                            view4 = null;
                        }
                        view4.setVisibility(8);
                        View view5 = this.LIZJ.LJIIJ;
                        if (view5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("reloadLayout");
                        } else {
                            view2 = view5;
                        }
                        view2.setVisibility(0);
                    } else {
                        View view6 = this.LIZJ.LJIIL;
                        if (view6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("emojiLayout");
                            view6 = null;
                        }
                        view6.setVisibility(0);
                        View view7 = this.LIZJ.LJIIJ;
                        if (view7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("reloadLayout");
                        } else {
                            view2 = view7;
                        }
                        view2.setVisibility(8);
                    }
                    this.LIZIZ = 0;
                    this.LIZ = 0;
                }
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFailure(String str, Throwable th) {
                super.onFailure(str, th);
                this.LIZIZ++;
                LIZIZ();
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                super.onFinalImageSet(str, obj, animatable);
                this.LIZIZ++;
                this.LIZ++;
                LIZIZ();
            }
        };
        this.LJIJ = "old";
    }

    @Override // X.AbstractC1712810uZ2
    public final void LIZJ(boolean z) {
        int i;
        View view = this.LJIIIZ;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootLayout");
            view = null;
        }
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
    }

    @Override // X.AbstractC1712810uZ2
    public final void LIZ(Message msg, Message message, SayHelloContent content, int i) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(content, "content");
        super.LIZ(msg, message, content, i);
        LIZJ(true);
        LJIIJJI();
    }
}
