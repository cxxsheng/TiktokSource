package com.bytedance.android.livesdk.gift.platform.business.normal.view.v2;

import X.AbstractC1638090scW;
import X.C0XNL;
import X.C1486800ogV;
import X.C15979067i;
import X.C1605830rmU;
import X.C1606980roL;
import X.C1614300s09;
import X.C1621630sBy;
import X.C1635240sXv;
import X.C1635270sXy;
import X.C1635330sY4;
import X.C1637570sbg;
import X.C1637980scL;
import X.C1638160scd;
import X.C1638530sdE;
import X.C1638650sdQ;
import X.C1638740sdZ;
import X.C1638780sdd;
import X.C1643510slG;
import X.C1646420spx;
import X.C21223317um;
import X.C658270Pl8;
import X.C945080aal;
import X.InterfaceC15980067j;
import X.InterfaceC1637730sbw;
import X.InterfaceC1637740sbx;
import X.InterfaceC1637790sc2;
import X.InterfaceC1637940scH;
import X.InterfaceC1639050se4;
import X.InterfaceC1642330sjM;
import X.InterfaceC674670QRq;
import Y.AConsumerS119S0100000_32;
import android.animation.Animator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.os.Build;
import android.text.Html;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.gift.model.GiftTrayInfo;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage;
import com.bytedance.android.livesdk.gift.platform.business.normal.utils.GiftImageFormat;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt;
import com.bytedance.android.livesdk.gift.util.GiftImageLoader;
import com.bytedance.android.livesdk.message.model.IGiftMessage;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.view.DraweeView;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes27.dex */
public final class GamePlatformGiftCombView extends AbstractC1638090scW {
    public Map<Integer, View> a;
    public long b;
    public Animator c;
    public boolean d;
    public NormalGiftMessage e;
    public Disposable f;
    public boolean g;
    public boolean h;
    public boolean i;
    public final InterfaceC1637790sc2 j;
    public final InterfaceC1637730sbw k;
    public InterfaceC1637740sbx l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC1637940scH f6521m;
    public int n;
    public final boolean o;
    public final GamePlatformGiftCombView$normalGiftAnimationCallback$1 p;
    public Disposable q;

    @Override // X.AbstractC1638090scW
    public final void LIZLLL(ViewGroup viewGroup) {
    }

    @Override // X.AbstractC1638090scW
    public void setClickListener(InterfaceC674670QRq interfaceC674670QRq) {
    }

    @Override // X.AbstractC1638090scW
    public void setRoomOrientation(int i) {
    }

    public final Disposable getDispose() {
        return this.q;
    }

    @Override // X.AbstractC1638090scW
    public final void LJFF() {
        this.p.LJFF();
        InterfaceC1637740sbx interfaceC1637740sbx = this.l;
        if (interfaceC1637740sbx != null) {
            interfaceC1637740sbx.onExit();
        }
    }

    public final boolean getAutoExit() {
        if (!this.o && (this.e instanceof C1638530sdE)) {
            return false;
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Disposable disposable = this.q;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // X.AbstractC1638090scW
    public final void LJ() {
        Animator animator;
        Animator animator2;
        if (this.h && (animator = this.c) != null && animator.isRunning() && (animator2 = this.c) != null) {
            animator2.cancel();
        }
    }

    @Override // X.AbstractC1638090scW
    public final void LJI() {
        Animator animator = this.c;
        if (animator != null && animator.isRunning()) {
            Animator animator2 = this.c;
            if (animator2 != null) {
                animator2.pause();
            }
            ALogger.d("PauseAnim", "GamePlatformGiftCombView pauseAnimation success");
        }
    }

    private final boolean getShowDynamicGiftIcon() {
        boolean z;
        IGiftMessage iGiftMessageLJIILLIIL;
        GiftTrayInfo trayInfo;
        IImageModel trayDynamicImg;
        List<String> urls;
        NormalGiftMessage normalGiftMessage = this.e;
        if (normalGiftMessage != null && (iGiftMessageLJIILLIIL = normalGiftMessage.LJIILLIIL()) != null && (trayInfo = iGiftMessageLJIILLIIL.getTrayInfo()) != null && (trayDynamicImg = trayInfo.getTrayDynamicImg()) != null && (urls = trayDynamicImg.getUrls()) != null && !urls.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    @Override // X.AbstractC1638090scW
    public final void LJIIIZ() {
        LJIILLIIL();
        this.l = null;
        this.f6521m = null;
        Disposable disposable = this.f;
        if (disposable != null) {
            disposable.dispose();
        }
        this.f = null;
        this.g = true;
        GiftIconMaskView giftIconMaskView = (GiftIconMaskView) LJIILJJIL(R.id.j0h);
        if (giftIconMaskView != null) {
            giftIconMaskView.LIZJ();
        }
    }

    @Override // X.AbstractC1638090scW
    public final void LJIIJ() {
        LJIILLIIL();
        ((TextView) LJIILJJIL(R.id.d83)).setText(ProfileManager.VERSION);
        LJIILJJIL(R.id.d8y).setVisibility(8);
        setAlpha(1.0f);
        GiftIconMaskView giftIconMaskView = (GiftIconMaskView) LJIILJJIL(R.id.j0h);
        if (giftIconMaskView != null) {
            giftIconMaskView.LIZJ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0030  */
    @Override // X.AbstractC1638090scW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI() {
        /*
            r3 = this;
            android.animation.Animator r0 = r3.c
            r2 = 0
            if (r0 == 0) goto L30
            boolean r1 = r0.isPaused()
            r0 = 1
            if (r1 != r0) goto L30
        Lc:
            java.lang.String r1 = "PauseAnim"
            if (r0 == 0) goto L1c
            android.animation.Animator r0 = r3.c
            if (r0 == 0) goto L17
            r0.resume()
        L17:
            java.lang.String r0 = "GamePlatformGiftCombView resumeAnimation success"
            com.bytedance.android.live.core.log.ALogger.d(r1, r0)
        L1c:
            boolean r0 = r3.i
            if (r0 == 0) goto L2f
            java.lang.String r0 = "GamePlatformGiftCombView getGiftExitAnim when scroll idle"
            com.bytedance.android.live.core.log.ALogger.d(r1, r0)
            X.0sbv r0 = new X.0sbv
            r0.<init>(r3)
            t.TimonTransmit.android_view_View_post(r3, r0)
            r3.i = r2
        L2f:
            return
        L30:
            r0 = 0
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.normal.view.v2.GamePlatformGiftCombView.LJIIJJI():void");
    }

    public final void LJIILLIIL() {
        if (this.g) {
            return;
        }
        Animator animator = this.c;
        boolean z = false;
        if (animator != null && animator.isRunning()) {
            z = true;
        }
        if (z) {
            Animator animator2 = this.c;
            if (animator2 != null) {
                animator2.removeAllListeners();
            }
            Animator animator3 = this.c;
            if (animator3 != null) {
                animator3.cancel();
            }
            this.c = null;
        }
        this.l = null;
        GiftIconMaskView giftIconMaskView = (GiftIconMaskView) LJIILJJIL(R.id.j0h);
        if (giftIconMaskView != null) {
            giftIconMaskView.LIZJ();
        }
    }

    @Override // X.AbstractC1638090scW
    public final void LJIIIIZZ() {
        Object objValueOf;
        int trayLevel;
        GiftTrayInfo trayInfo;
        IGiftMessage iGiftMessageLJIILLIIL;
        GiftTrayInfo trayInfo2;
        IGiftMessage iGiftMessageLJIILLIIL2;
        IGiftMessage iGiftMessageLJIILLIIL3;
        GiftTrayInfo trayInfo3;
        IGiftMessage iGiftMessageLJIILLIIL4;
        GiftTrayInfo trayInfo4;
        if (this.g) {
            return;
        }
        Disposable disposable = this.f;
        if (disposable != null) {
            disposable.dispose();
        }
        TextView textView = (TextView) LJIILJJIL(R.id.d83);
        NormalGiftMessage normalGiftMessage = this.e;
        if (normalGiftMessage != null) {
            objValueOf = Long.valueOf(normalGiftMessage.f6519m);
        } else {
            objValueOf = 1;
        }
        textView.setText(objValueOf.toString());
        NormalGiftMessage normalGiftMessage2 = this.e;
        int trayLevel2 = 0;
        if (normalGiftMessage2 == null || (iGiftMessageLJIILLIIL4 = normalGiftMessage2.LJIILLIIL()) == null || (trayInfo4 = iGiftMessageLJIILLIIL4.getTrayInfo()) == null || ((int) trayInfo4.getTrayLevel()) != this.n) {
            NormalGiftMessage normalGiftMessage3 = this.e;
            if (normalGiftMessage3 != null && (iGiftMessageLJIILLIIL3 = normalGiftMessage3.LJIILLIIL()) != null && (trayInfo3 = iGiftMessageLJIILLIIL3.getTrayInfo()) != null) {
                trayLevel = (int) trayInfo3.getTrayLevel();
            } else {
                trayLevel = 1;
            }
            if (this.o) {
                Lazy lazy = GiftImageFormat.LIZ;
                if (normalGiftMessage3 != null && (iGiftMessageLJIILLIIL2 = normalGiftMessage3.LJIILLIIL()) != null) {
                    trayInfo = iGiftMessageLJIILLIIL2.getTrayInfo();
                } else {
                    trayInfo = null;
                }
                IImageModel iImageModelLIZ = GiftImageFormat.LIZ(trayInfo);
                if (iImageModelLIZ != null) {
                    if (normalGiftMessage3 != null && (iGiftMessageLJIILLIIL = normalGiftMessage3.LJIILLIIL()) != null && (trayInfo2 = iGiftMessageLJIILLIIL.getTrayInfo()) != null) {
                        trayLevel2 = (int) trayInfo2.getTrayLevel();
                    }
                    this.n = trayLevel2;
                    ImageLoader.LJFF((HSImageView) LJIILJJIL(R.id.r_p_res_0x7f0a78e3), iImageModelLIZ);
                    if (LJIILJJIL(R.id.r_p_res_0x7f0a78e3).getVisibility() == 0) {
                        LJIIZILJ((HSImageView) LJIILJJIL(R.id.r_p_res_0x7f0a78e3), (HSImageView) LJIILJJIL(R.id.r_q_res_0x7f0a78e4), iImageModelLIZ, trayLevel);
                    } else {
                        LJIIZILJ((HSImageView) LJIILJJIL(R.id.r_q_res_0x7f0a78e4), (HSImageView) LJIILJJIL(R.id.r_p_res_0x7f0a78e3), iImageModelLIZ, trayLevel);
                    }
                }
            }
        }
        Animator animatorLIZ = this.k.LIZ(LJIILJJIL(R.id.d8y), this.p);
        this.c = animatorLIZ;
        this.h = true;
        if (animatorLIZ != null) {
            animatorLIZ.start();
        }
    }

    public final void setDispose(Disposable disposable) {
        this.q = disposable;
    }

    @Override // X.AbstractC1638090scW
    public void setGiftControllerCallback(InterfaceC1637940scH interfaceC1637940scH) {
        this.f6521m = interfaceC1637940scH;
    }

    @Override // X.AbstractC1638090scW
    public void setShowCombo(boolean z) {
        this.d = z;
    }

    public final View LJIILJJIL(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.AbstractC1638090scW, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.nor.v.v2.gam64", "com_bytedance_android_livesdk_gift_platform_business_normal_view_v2_GamePlatformGiftCombView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void setGiftMessageAndDuration(NormalGiftMessage normalGiftMessage) {
        long jLIZJ;
        if (((Number) C1638650sdQ.LJFF.getValue(null, C1638650sdQ.LIZ[4])).intValue() == 1) {
            jLIZJ = (long) (2000 / C1637980scL.LJIIIIZZ(normalGiftMessage));
        } else if (!(normalGiftMessage instanceof C1638530sdE)) {
            jLIZJ = this.j.LJFF(C1637980scL.LJIIIIZZ(normalGiftMessage), normalGiftMessage.getTotalMoney());
        } else {
            jLIZJ = this.j.LIZJ(C1637980scL.LJIIIIZZ(normalGiftMessage), normalGiftMessage.LJIJ(false));
        }
        this.b = jLIZJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GamePlatformGiftCombView(Context context) {
        InterfaceC1637730sbw c1635240sXv;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        this.d = true;
        this.j = C1638780sdd.LIZ();
        if (C1646420spx.LIZ()) {
            c1635240sXv = new C1635330sY4();
        } else if (C1643510slG.LIZ() > 0) {
            c1635240sXv = new C1635270sXy();
        } else {
            c1635240sXv = new C1635240sXv();
        }
        this.k = c1635240sXv;
        this.o = true;
        this.p = new GamePlatformGiftCombView$normalGiftAnimationCallback$1(this);
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d423e, this);
        try {
            Typeface typefaceCreateFromAsset = Typeface.createFromAsset(context.getAssets(), "font/ttlive_base_gift_combo_font.ttf");
            TextView textView = (TextView) LJIILJJIL(R.id.d9a);
            if (textView != null) {
                textView.setTypeface(typefaceCreateFromAsset);
            }
            TextView textView2 = (TextView) LJIILJJIL(R.id.d83);
            if (textView2 != null) {
                textView2.setTypeface(typefaceCreateFromAsset);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.nor.v.v2.gam64", "<i", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("load font asset exception: ");
            sb.append(e.getMessage());
            C21223317um.LIZJ(4, "GamePlatformGiftCombView", StringBuilderCache.release(sb), null);
        }
        if (PadConfigUtils.LIZJ()) {
            C1638160scd.LIZIZ(LJIILJJIL(R.id.r_p_res_0x7f0a78e3), C1621630sBy.LIZJ(20.0f));
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r_q_res_0x7f0a78e4);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                C1638160scd.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, C1621630sBy.LIZJ(20.0f));
            }
        }
    }

    @Override // X.AbstractC1638090scW
    public final void LJIIL(NormalGiftMessage normalGiftMessage) {
        GiftTrayInfo trayInfo;
        String idString;
        String idString2;
        String nickName;
        String name;
        Spanned spannedFromHtml;
        IRoom room;
        IBaseUser owner;
        boolean z;
        GiftTrayInfo trayInfo2;
        IImageModel trayDynamicImg;
        List<String> urls;
        DraweeView draweeView;
        TextView textView;
        List<String> urls2;
        if (normalGiftMessage == null) {
            return;
        }
        this.e = normalGiftMessage;
        setGiftMessageAndDuration(normalGiftMessage);
        int iLJI = this.j.LJI(normalGiftMessage.getTotalMoney());
        IGiftMessage iGiftMessageLJIILLIIL = normalGiftMessage.LJIILLIIL();
        if (iGiftMessageLJIILLIIL != null) {
            trayInfo = iGiftMessageLJIILLIIL.getTrayInfo();
        } else {
            trayInfo = null;
        }
        IImageModel iImageModelLIZ = GiftImageFormat.LIZ(trayInfo);
        if (this.o && iImageModelLIZ != null && (urls2 = iImageModelLIZ.getUrls()) != null && urls2.size() > 0) {
            if (trayInfo != null) {
                this.n = (int) trayInfo.getTrayLevel();
            }
            if (LJIILJJIL(R.id.r_p_res_0x7f0a78e3).getVisibility() == 0) {
                LJIIZILJ((HSImageView) LJIILJJIL(R.id.r_p_res_0x7f0a78e3), (HSImageView) LJIILJJIL(R.id.r_q_res_0x7f0a78e4), iImageModelLIZ, this.n);
            } else {
                LJIIZILJ((HSImageView) LJIILJJIL(R.id.r_q_res_0x7f0a78e4), (HSImageView) LJIILJJIL(R.id.r_p_res_0x7f0a78e3), iImageModelLIZ, this.n);
            }
        } else {
            View viewLJIILJJIL = LJIILJJIL(R.id.r_p_res_0x7f0a78e3);
            if (viewLJIILJJIL != null) {
                viewLJIILJJIL.setBackgroundResource(iLJI);
            }
        }
        TextView textView2 = (TextView) LJIILJJIL(R.id._32p_res_0x7f0ac2e2);
        if (textView2 != null) {
            textView2.setText("");
        }
        IBaseUser iBaseUser = normalGiftMessage.e;
        if (iBaseUser != null && (textView = (TextView) LJIILJJIL(R.id._32p_res_0x7f0ac2e2)) != null) {
            textView.setText(C1605830rmU.LIZ(iBaseUser, normalGiftMessage.M));
        }
        if (normalGiftMessage.getTrayDisplayText() != null) {
            TextView textView3 = (TextView) LJIILJJIL(R.id.jzb);
            if (textView3 != null) {
                InterfaceC1639050se4 interfaceC1639050se4 = (InterfaceC1639050se4) C658270Pl8.LIZ(InterfaceC1639050se4.class);
                IText trayDisplayText = normalGiftMessage.getTrayDisplayText();
                String str = normalGiftMessage.c;
                if (str == null) {
                    str = "";
                }
                textView3.setText(interfaceC1639050se4.JW(trayDisplayText, str));
            }
        } else {
            String str2 = normalGiftMessage.c;
            if (str2 == null) {
                str2 = "";
            }
            TextView textView4 = (TextView) LJIILJJIL(R.id.jzb);
            if (textView4 != null) {
                textView4.setText(str2);
            }
            InterfaceC15980067j.LJJLIL.getClass();
            InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
            if (interfaceC1642330sjM != null && (room = interfaceC1642330sjM.getRoom()) != null && (owner = room.getOwner()) != null) {
                idString = owner.getIdString();
            } else {
                idString = null;
            }
            IBaseUser iBaseUser2 = normalGiftMessage.f;
            if (iBaseUser2 != null) {
                idString2 = iBaseUser2.getIdString();
            } else {
                idString2 = null;
            }
            if (!Intrinsics.areEqual(idString, idString2)) {
                IBaseUser iBaseUser3 = normalGiftMessage.f;
                if (iBaseUser3 == null || (nickName = iBaseUser3.getNickName()) == null) {
                    nickName = "";
                }
                int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str2, nickName, 0, false, 6, (Object) null);
                if (iIndexOf$default != -1) {
                    String strSubstring = str2.substring(0, iIndexOf$default);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    String strSubstring2 = str2.substring(iIndexOf$default);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(" <font color = '#FACE15'>");
                    sb.append(strSubstring2);
                    sb.append("</font> ");
                    String strRelease = StringBuilderCache.release(sb);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strSubstring);
                    sb2.append(strRelease);
                    IGift iGiftLJIIIIZZ = GiftManagerKt.LJIIIIZZ(normalGiftMessage.b, null);
                    if (iGiftLJIIIIZZ != null) {
                        name = iGiftLJIIIIZZ.getName();
                    } else {
                        name = null;
                    }
                    sb2.append(name);
                    String strRelease2 = StringBuilderCache.release(sb2);
                    if (Build.VERSION.SDK_INT >= 24) {
                        spannedFromHtml = Html.fromHtml(strRelease2, 0);
                    } else {
                        spannedFromHtml = Html.fromHtml(strRelease2);
                    }
                    ((TextView) LJIILJJIL(R.id.jzb)).setText(spannedFromHtml);
                }
            }
        }
        View viewLJIILJJIL2 = LJIILJJIL(R.id.r_p_res_0x7f0a78e3);
        ALambdaS863S0100000_32 aLambdaS863S0100000_32 = new ALambdaS863S0100000_32(this, 161);
        if (viewLJIILJJIL2 != null) {
            C1606980roL c1606980roL = new C1606980roL(viewLJIILJJIL2);
            c1606980roL.c = aLambdaS863S0100000_32;
            c1606980roL.d = "";
            ViewCompat.setAccessibilityDelegate(viewLJIILJJIL2, c1606980roL);
        }
        View viewLJIILJJIL3 = LJIILJJIL(R.id.r_q_res_0x7f0a78e4);
        ALambdaS863S0100000_32 aLambdaS863S0100000_322 = new ALambdaS863S0100000_32(this, 162);
        if (viewLJIILJJIL3 != null) {
            C1606980roL c1606980roL2 = new C1606980roL(viewLJIILJJIL3);
            c1606980roL2.c = aLambdaS863S0100000_322;
            c1606980roL2.d = "";
            ViewCompat.setAccessibilityDelegate(viewLJIILJJIL3, c1606980roL2);
        }
        boolean z2 = normalGiftMessage instanceof C1638530sdE;
        if (z2) {
            View viewLJIILJJIL4 = LJIILJJIL(R.id.d8y);
            if (viewLJIILJJIL4 != null) {
                viewLJIILJJIL4.setVisibility(8);
            }
            View viewLJIILJJIL5 = LJIILJJIL(R.id.j_k_res_0x7f0a458c);
            if (viewLJIILJJIL5 != null) {
                viewLJIILJJIL5.setVisibility(8);
            }
        } else {
            if (this.d) {
                View viewLJIILJJIL6 = LJIILJJIL(R.id.d8y);
                if (viewLJIILJJIL6 != null) {
                    viewLJIILJJIL6.setVisibility(0);
                }
                TextView textView5 = (TextView) LJIILJJIL(R.id.d83);
                if (textView5 != null) {
                    textView5.setText(normalGiftMessage.LJIILL());
                }
            }
            long j = normalGiftMessage.k;
            if (j > 1) {
                View viewLJIILJJIL7 = LJIILJJIL(R.id.j_k_res_0x7f0a458c);
                if (viewLJIILJJIL7 != null) {
                    viewLJIILJJIL7.setVisibility(0);
                }
                TextView textView6 = (TextView) LJIILJJIL(R.id.j_k_res_0x7f0a458c);
                if (textView6 != null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append('x');
                    sb3.append(j);
                    textView6.setText(StringBuilderCache.release(sb3));
                }
            } else {
                View viewLJIILJJIL8 = LJIILJJIL(R.id.j_k_res_0x7f0a458c);
                if (viewLJIILJJIL8 != null) {
                    viewLJIILJJIL8.setVisibility(8);
                }
            }
        }
        if (z2 && !((C1638530sdE) normalGiftMessage).P) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            if (getShowDynamicGiftIcon()) {
                View viewLJIILJJIL9 = LJIILJJIL(R.id.j0h);
                if (viewLJIILJJIL9 != null) {
                    viewLJIILJJIL9.setVisibility(8);
                }
                ImageView imageView = (ImageView) LJIILJJIL(R.id.gqq);
                if (imageView != null) {
                    imageView.setVisibility(0);
                }
            } else {
                View viewLJIILJJIL10 = LJIILJJIL(R.id.j0h);
                if (viewLJIILJJIL10 != null) {
                    viewLJIILJJIL10.setVisibility(0);
                }
            }
            if (!getShowDynamicGiftIcon()) {
                IImageModel iImageModel = normalGiftMessage.o;
                GiftImageLoader.LIZ.getClass();
                Single singleCreate = Single.create(new C1614300s09(iImageModel, null, "live_gift_tray_gift"));
                Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                singleCreate.compose(new C945080aal()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 387), 211), new AConsumerS119S0100000_32((Function1) AFLambdaS383S0000000_25.get$arr$(131), 211));
                return;
            }
            IGiftMessage iGiftMessageLJIILLIIL2 = normalGiftMessage.LJIILLIIL();
            if (iGiftMessageLJIILLIIL2 == null || (trayInfo2 = iGiftMessageLJIILLIIL2.getTrayInfo()) == null || (trayDynamicImg = trayInfo2.getTrayDynamicImg()) == null || (urls = trayDynamicImg.getUrls()) == null || urls.isEmpty() || (draweeView = (DraweeView) LJIILJJIL(R.id.gqq)) == null) {
                return;
            }
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            List<String> urls3 = trayDynamicImg.getUrls();
            Intrinsics.checkNotNullExpressionValue(urls3, "<get-urls>(...)");
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri((String) CollectionsKt___CollectionsKt.first((List) urls3));
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
            draweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
            return;
        }
        View viewLJIILJJIL11 = LJIILJJIL(R.id.j0h);
        if (viewLJIILJJIL11 != null) {
            viewLJIILJJIL11.setVisibility(8);
        }
        ImageView imageView2 = (ImageView) LJIILJJIL(R.id.gqq);
        if (imageView2 == null) {
            return;
        }
        imageView2.setVisibility(8);
    }

    @Override // X.AbstractC1638090scW
    public final void LJIILIIL(int i, int i2) {
        this.k.LIZLLL(i, i2, this);
    }

    @Override // X.AbstractC1638090scW
    public final void LJII(C1638740sdZ c1638740sdZ, boolean z) {
        this.l = c1638740sdZ;
        Animator animatorLIZIZ = this.k.LIZIZ(this, this.p);
        this.c = animatorLIZIZ;
        if (animatorLIZIZ != null) {
            animatorLIZIZ.start();
        }
    }

    public final Bitmap LJIILL(int i, int i2, Bitmap bitmap) {
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = null;
        if (bitmap != null) {
            try {
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                Matrix matrix = new Matrix();
                matrix.postScale(i / width, i2 / height);
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, 0, width, height, matrix, true);
                return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.gi.pla.bu.nor.v.v2.gam64", "gnebit", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    public final void LJIIZILJ(final HSImageView hSImageView, HSImageView hSImageView2, IImageModel iImageModel, int i) {
        hSImageView2.setController(null);
        hSImageView2.setVisibility(0);
        BaseControllerListener<ImageInfo> baseControllerListener = new BaseControllerListener<ImageInfo>() { // from class: X.08iW
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                hSImageView.setVisibility(4);
            }
        };
        if (i <= 4) {
            this.q = LiveImageUtils.LJIIJ(iImageModel).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS477S0200000_4(hSImageView, hSImageView2, 4), 211), new AConsumerS119S0100000_32((Function1) AFLambdaS383S0000000_25.get$arr$(132), 211));
            return;
        }
        List<String> urls = iImageModel.getUrls();
        if (urls == null || urls.size() < 1) {
            return;
        }
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(baseControllerListener);
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder = pipelineDraweeControllerBuilderNewDraweeControllerBuilder;
        pipelineDraweeControllerBuilder.setUri(iImageModel.getUrls().get(0));
        pipelineDraweeControllerBuilder.setAutoPlayAnimations(true);
        hSImageView2.setController(pipelineDraweeControllerBuilder.build());
    }
}
