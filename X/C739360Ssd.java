package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.flash.FlashMobInteractStickerViewNew;
import com.ss.android.ugc.aweme.sticker.ui.InteractStickerContentView;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.sticker.flash_mob.FlashMobStickerModel;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ssd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C739360Ssd extends InteractStickerContentView {
    public int g;
    public InterfaceC739380Ssf h;
    public final FlashMobInteractStickerViewNew i;
    public final TextView j;
    public String k;
    public boolean l;

    @Override // com.ss.android.ugc.aweme.sticker.ui.InteractStickerContentView
    public View getCoreView() {
        return this.i;
    }

    public final boolean getTipsShow() {
        return this.l;
    }

    public final String getTipsText() {
        return this.k;
    }

    public final void setOnFlashStickerLayoutChangeListener(InterfaceC739380Ssf interfaceC739380Ssf) {
        this.h = interfaceC739380Ssf;
    }

    public final void setTipsShow(boolean z) {
        this.l = z;
    }

    public final void setTipsText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.k = str;
    }

    private final void setupTipsView(TextView textView) {
        textView.setVisibility(8);
        textView.setGravity(17);
        textView.setTypeface(textView.getTypeface(), 1);
        textView.setTextColor(-1);
        textView.setTextSize(1, 15.0f);
        textView.setShadowLayer(8.0f, 0.0f, 1.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80000000"));
        textView.setElevation(UIUtils.dip2Px(6.0f));
    }

    @Override // com.ss.android.ugc.aweme.sticker.ui.InteractStickerContentView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.v2.st.int9.ru.st.fla2.FlashMobStickerWrapperView", "com_ss_android_ugc_gamora_editor_v2_sticker_interact2_runtime_sticker_flash_mob_FlashMobStickerWrapperView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C739360Ssd(Context context, FlashMobStickerModel model, C734710Sl8 coordinateTransformer) {
        super(context, null, 0, model.getUiConfig(), coordinateTransformer);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(coordinateTransformer, "coordinateTransformer");
        setClipChildren(false);
        setClipToPadding(false);
        FlashMobInteractStickerViewNew flashMobInteractStickerViewNew = new FlashMobInteractStickerViewNew(context, null);
        if (model.getBizModel().isJoinMode) {
            flashMobInteractStickerViewNew.E1(C2268221DjV.LIZ().getAccountService().getCurUser(), model.getBizModel());
        } else {
            flashMobInteractStickerViewNew.D1(model.getBizModel());
        }
        flashMobInteractStickerViewNew.setRightIconAlpha(0.34f);
        getStickerContentContainer().addView(flashMobInteractStickerViewNew, new ConstraintLayout.LayoutParams(-2, -2));
        setClipChildren(false);
        setClipToPadding(false);
        this.i = flashMobInteractStickerViewNew;
        TextView textView = new TextView(context);
        setupTipsView(textView);
        if (C743300Syz.LIZ().getFlashMobStickerConfig().getHasFlashTips()) {
            flashMobInteractStickerViewNew.addView(textView);
        }
        this.j = textView;
        this.k = "";
    }

    @Override // com.ss.android.ugc.aweme.sticker.ui.InteractStickerContentView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        float top = this.i.getTop() + this.i.getHeight() + UIUtils.dip2Px(12.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.j, new ConstraintLayout.LayoutParams(-2, -2));
        this.j.setX(this.i.getLeft() + ((this.i.getWidth() - this.j.getWidth()) / 2.0f));
        this.j.setY(top);
        this.j.setText(this.k);
        TextView textView = this.j;
        if (this.l) {
            i5 = 0;
        } else {
            i5 = 8;
        }
        textView.setVisibility(i5);
        int i6 = this.g;
        if (i6 == 0 || i6 != getCoreView().getWidth()) {
            C418520GMl c418520GMl = C418520GMl.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("FlashMobStickerWrapperView.kt, onLayout, flash position, lastWidth=");
            sb.append(this.g);
            sb.append(", width=");
            sb.append(getCoreView().getWidth());
            ToolsLogUtil.d(c418520GMl, StringBuilderCache.release(sb));
            LJIIIIZZ(getConfig().LIZ);
            LJIIIZ(getConfig().LIZIZ);
            this.g = getCoreView().getWidth();
            InterfaceC739380Ssf interfaceC739380Ssf = this.h;
            if (interfaceC739380Ssf != null) {
                interfaceC739380Ssf.LIZ();
            }
        }
    }
}
