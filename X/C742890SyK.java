package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.interact.view.StickerHelpBoxView;
import com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.BaseSocialStickerInputView;
import defpackage.v2;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "use MentionStickerEditComponent instead", replaceWith = @ReplaceWith(expression = "MentionStickerEditComponent", imports = {}))
/* renamed from: X.0SyK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public class C742890SyK<T> extends C742870SyI {
    public BaseSocialStickerInputView<T> I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f2265J;

    public final BaseSocialStickerInputView<T> getBaseView() {
        return this.I;
    }

    public final BaseSocialStickerInputView<T> getMBaseView() {
        return this.I;
    }

    public final boolean getMIsAutoAdd() {
        return this.f2265J;
    }

    public final float getNewLayoutHeight() {
        BaseSocialStickerInputView<T> baseSocialStickerInputView = this.I;
        if (baseSocialStickerInputView == null) {
            return 0.0f;
        }
        Intrinsics.checkNotNull(baseSocialStickerInputView);
        return ((0.0f - baseSocialStickerInputView.getHeight()) * this.b) / 2;
    }

    public final void setMBaseView(BaseSocialStickerInputView<T> baseSocialStickerInputView) {
        this.I = baseSocialStickerInputView;
    }

    public final void setMIsAutoAdd(boolean z) {
        this.f2265J = z;
    }

    public C742890SyK(Context context) {
        this(context, 0);
    }

    @Override // X.C742870SyI, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.inf3.int3.so.BaseSocialStickerView", "com_ss_android_ugc_aweme_shortvideo_edit_infosticker_interact_social_BaseSocialStickerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C742890SyK(Context context, int i) {
        super(context, null, 0);
        Context context2 = getContext();
        this.a = context2;
        LayoutInflater.from(context2).inflate(R.layout.__res_0x7f0d2113, this);
        this.f = (StickerHelpBoxView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.y4f);
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.content_layout);
        this.H = LIZJ();
    }
}
