package com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.carnival.ui;

import X.C06SV;
import X.C0XNL;
import X.C1621630sBy;
import X.C18D6;
import X.InterfaceC1162204Zt;
import X.InterfaceC1599400rc7;
import X.InterfaceC1604770rkm;
import X.InterfaceC915640ZpH;
import X.InterfaceC915670ZpK;
import Y.ACListenerS59S0100000_22;
import Y.AConsumerS109S0100000_22;
import Y.AOSubscribeS770S0100000_22;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.utils.OfflineImageUtils;
import com.bytedance.android.livesdk.interactivity.api.barrage.data.GeneralCarnivalMessage;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS495S0200000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes16.dex */
public final class ChatCarnivalView extends FrameLayout {
    public InterfaceC915640ZpH a;
    public int b;
    public boolean c;
    public InterfaceC1599400rc7 d;
    public final CompositeDisposable e;
    public final ImageView f;
    public final ImageView g;
    public final HSImageView h;
    public final ImageView i;
    public final TextView j;
    public final TextView k;
    public final HSImageView l;

    /* renamed from: m, reason: collision with root package name */
    public final ImageView f6654m;
    public AbstractDraweeController n;
    public AbstractDraweeController o;
    public final SimpleDateFormat p;
    public final String q;
    public final String r;

    public final ImageView getCarnivalBtn() {
        return this.f6654m;
    }

    public final ImageView getChatCarnivalBg() {
        return this.f;
    }

    public final ImageView getChatCarnivalBgBlack() {
        return this.g;
    }

    public final TextView getChatCarnivalContent() {
        return this.j;
    }

    public final ImageView getChatCarnivalImgTitle() {
        return this.i;
    }

    public final int getCurrentBgColor() {
        return this.b;
    }

    public final InterfaceC915640ZpH getCurrentMsg() {
        return this.a;
    }

    private final long getTimeLeft() {
        long jLJIILJJIL;
        InterfaceC915640ZpH interfaceC915640ZpH = this.a;
        if (interfaceC915640ZpH != null) {
            jLJIILJJIL = interfaceC915640ZpH.LJIILJJIL();
        } else {
            jLJIILJJIL = 0;
        }
        return ((jLJIILJJIL / 1000) + 1) * 1000;
    }

    public final void LIZ() {
        int i;
        InterfaceC915640ZpH interfaceC915640ZpH = this.a;
        if (interfaceC915640ZpH != null) {
            UtilityKotlinExtentionsKt.LJIJI(this.l);
            UtilityKotlinExtentionsKt.LJIL(this.f6654m);
            UtilityKotlinExtentionsKt.LJIL(this.i);
            HSImageView hSImageView = this.h;
            CompositeDisposable compositeDisposable = this.e;
            Observable observableCreate = Observable.create(new AOSubscribeS770S0100000_22(this, 2));
            Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
            compositeDisposable.add(observableCreate.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS495S0200000_22(this, hSImageView, 50), 106)));
            if (interfaceC915640ZpH.LIZIZ() == 1) {
                i = 0;
            } else {
                i = 8;
            }
            hSImageView.setVisibility(i);
            String strLJII = interfaceC915640ZpH.LJII();
            if (strLJII != null) {
                TextView textView = this.j;
                textView.setText(strLJII);
                textView.setPadding(0, 0, 0, 0);
            }
            IImageModel iImageModelLJIIJJI = interfaceC915640ZpH.LJIIJJI();
            if (iImageModelLJIIJJI != null) {
                ImageUtil.LJ(this.i, iImageModelLJIIJJI, 0);
            }
        }
    }

    public final void setCurrentMsg(InterfaceC915640ZpH interfaceC915640ZpH) {
        this.a = interfaceC915640ZpH;
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.top4.car35.ui.ChatCarnivalView", "com_bytedance_android_livesdk_interactivity_publicscreen_topcontainer_carnival_ui_ChatCarnivalView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatCarnivalView(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF308A");
        this.c = true;
        this.e = new CompositeDisposable();
        this.p = new SimpleDateFormat("mm:ss", Locale.CHINA);
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d4217, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.de3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.f = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.de4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.g = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.de__res_0x7f0a1aa6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.h = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.de8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.i = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.de__res_0x7f0a1aa4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.j = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.c6l);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.k = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.de9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.l = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.de7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.f6654m = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        OfflineImageUtils offlineImageUtils = OfflineImageUtils.INSTANCE;
        this.q = offlineImageUtils.getRealKey("/comment/ttlive_red_ball_chat_carnival.webp");
        this.r = offlineImageUtils.getRealKey("/comment/ttlive_loading_chat_carnival.webp");
    }

    public final void LIZIZ(boolean z) {
        GeneralCarnivalMessage generalCarnivalMessage;
        int i;
        InterfaceC915640ZpH interfaceC915640ZpH = this.a;
        if ((interfaceC915640ZpH instanceof GeneralCarnivalMessage) && (generalCarnivalMessage = (GeneralCarnivalMessage) interfaceC915640ZpH) != null) {
            UtilityKotlinExtentionsKt.LJIJI(this.l);
            UtilityKotlinExtentionsKt.LJIJI(this.f6654m);
            UtilityKotlinExtentionsKt.LJIL(this.i);
            UtilityKotlinExtentionsKt.LJIL(this.k);
            if (z) {
                HSImageView hSImageView = this.h;
                CompositeDisposable compositeDisposable = this.e;
                Observable observableCreate = Observable.create(new AOSubscribeS770S0100000_22(this, 2));
                Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
                compositeDisposable.add(observableCreate.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS495S0200000_22(this, hSImageView, 51), 106)));
                if (generalCarnivalMessage.k == 1) {
                    i = 0;
                } else {
                    i = 8;
                }
                hSImageView.setVisibility(i);
                IImageModel iImageModel = generalCarnivalMessage.j;
                if (iImageModel != null) {
                    ImageUtil.LJ(this.i, iImageModel, 0);
                }
            }
            String str = generalCarnivalMessage.o;
            if (str != null) {
                TextView textView = this.j;
                textView.setText(str);
                textView.setPadding(0, 0, 0, 0);
            }
            Ref.LongRef longRef = new Ref.LongRef();
            longRef.element = getTimeLeft();
            this.e.add(Observable.interval(0L, 1L, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS495S0200000_22(longRef, this, 52), 106)));
        }
    }

    public final void LIZJ(InterfaceC1599400rc7 interfaceC1599400rc7) {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        Drawable drawableLJIIJJI;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtXH;
        this.d = interfaceC1599400rc7;
        InterfaceC915640ZpH interfaceC915640ZpH = this.a;
        if (interfaceC915640ZpH != null) {
            String strLJIIL = interfaceC915640ZpH.LJIIL();
            if (strLJIIL != null) {
                TextView textView = this.j;
                textView.setText(strLJIIL);
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(interfaceC915640ZpH.LJI()));
                int iLIZ = (int) C06SV.LIZ(textView.getContext(), 8.0f);
                if (interfaceC915640ZpH.LJ() == 1) {
                    textView.setPadding(iLIZ, 0, 0, 0);
                } else if (interfaceC915640ZpH.LJ() == 2) {
                    textView.setPadding(iLIZ, 0, iLIZ, 0);
                }
            }
            HSImageView hSImageView = this.l;
            if (interfaceC915640ZpH.LJ() == 1) {
                CompositeDisposable compositeDisposable = this.e;
                Observable observableCreate = Observable.create(new AOSubscribeS770S0100000_22(this, 1));
                Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
                compositeDisposable.add(observableCreate.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS495S0200000_22(this, hSImageView, 53), 106)));
                hSImageView.setVisibility(0);
            } else {
                hSImageView.setController(null);
                hSImageView.setVisibility(8);
            }
            if (interfaceC915640ZpH.LJIIIZ() != null) {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = C18D6.LIZJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF308A"), interfaceC915640ZpH.LJIIIZ());
            } else {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF308A");
            }
            this.b = iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
            Drawable background = this.g.getBackground();
            Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
            boolean zBooleanValue = true;
            ((GradientDrawable) background).setColors(new int[]{Color.argb(8, 0, 0, 0), Color.argb(38, 0, 0, 0)});
            Drawable background2 = this.f.getBackground();
            Intrinsics.checkNotNull(background2, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
            ((GradientDrawable) background2).setColors(new int[]{Color.argb(72, Color.red(this.b), Color.green(this.b), Color.blue(this.b)), Color.argb(22, Color.red(this.b), Color.green(this.b), Color.blue(this.b))});
            UtilityKotlinExtentionsKt.LJIJI(this.f6654m);
            UtilityKotlinExtentionsKt.LJIJI(this.i);
            UtilityKotlinExtentionsKt.LJIJI(this.h);
            UtilityKotlinExtentionsKt.LJIJI(this.k);
            this.e.clear();
            IImageModel iImageModelLJIIJJI = interfaceC915640ZpH.LJIIJJI();
            if (iImageModelLJIIJJI != null) {
                ((InterfaceC1604770rkm) ServiceManager.LJIIJ(InterfaceC1604770rkm.class)).LJJLIIIJL(iImageModelLJIIJJI, new InterfaceC915670ZpK() { // from class: X.0Zmd
                    @Override // X.InterfaceC915670ZpK
                    public final void LIZ(Bitmap bitmap) {
                        Bitmap bitmapCopy;
                        if (bitmap != null && !bitmap.isRecycled() && (bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, false)) != null && !bitmapCopy.isRecycled()) {
                            this.LIZ.i.setImageBitmap(bitmapCopy);
                            try {
                                if (bitmapCopy.getHeight() / 26 != 0) {
                                    int iLIZJ = C1621630sBy.LIZJ(bitmapCopy.getWidth() / r1);
                                    ViewGroup.LayoutParams layoutParams = this.LIZ.i.getLayoutParams();
                                    layoutParams.width = iLIZJ;
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LIZ.i, layoutParams);
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.top4.car35.ui.ChatCarnivalView$updateUIWarmUp$1$3$1", "oneresimp", "java/lang/Exception", ProfileManager.VERSION);
                                ALogger.e("ChatCarnivalView", "calculate image size error");
                            }
                            ALogger.i("ChatCarnivalView", "load title image success when warmup");
                        }
                    }
                });
            }
            if (interfaceC915640ZpH.LIZ()) {
                this.f6654m.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08663f));
                return;
            }
            InterfaceC1599400rc7 interfaceC1599400rc72 = this.d;
            if (interfaceC1599400rc72 != null && (interfaceC1162204ZtXH = interfaceC1599400rc72.xH()) != null) {
                zBooleanValue = interfaceC1162204ZtXH.getValue().booleanValue();
            }
            this.c = zBooleanValue;
            ImageView imageView = this.f6654m;
            if (zBooleanValue) {
                drawableLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086792);
            } else {
                drawableLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086791);
            }
            imageView.setBackground(drawableLJIIJJI);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f6654m, new ACListenerS59S0100000_22(this, 21));
        }
    }
}
