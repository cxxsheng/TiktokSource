package com.bytedance.android.live.soloktv.controller;

import X.C1621630sBy;
import X.C652290PbU;
import X.C652510Pbq;
import X.C653560PdX;
import X.C653580PdZ;
import Y.ACListenerS52S0100000_15;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.live.soloktv.record.SoloKtvRecordManager;
import com.bytedance.android.live.soloktv.view.MusicControlItem;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class ToggleOriginActionHandler extends AbsSingActionHandler<C652290PbU> {
    public final float ALPHA_INIT;
    public final float ALPHA_READY;
    public MusicControlItem controlButton;
    public final Lazy curMusic$delegate;
    public boolean isOrigin;

    public final float getALPHA_INIT() {
        return this.ALPHA_INIT;
    }

    public final float getALPHA_READY() {
        return this.ALPHA_READY;
    }

    private final MusicPanel getCurMusic() {
        return (MusicPanel) this.curMusic$delegate.getValue();
    }

    private final void updateIcon() throws Resources.NotFoundException {
        if (this.isOrigin) {
            MusicControlItem musicControlItem = this.controlButton;
            if (musicControlItem != null) {
                Drawable drawable = getContext().getResources().getDrawable(R.drawable.__res_0x7f086e01);
                Intrinsics.checkNotNullExpressionValue(drawable, "getDrawable(...)");
                musicControlItem.setIconDrawable(drawable);
                return;
            }
            return;
        }
        MusicControlItem musicControlItem2 = this.controlButton;
        if (musicControlItem2 == null) {
            return;
        }
        Drawable drawable2 = getContext().getResources().getDrawable(R.drawable.__res_0x7f086e00);
        Intrinsics.checkNotNullExpressionValue(drawable2, "getDrawable(...)");
        musicControlItem2.setIconDrawable(drawable2);
    }

    @Override // com.bytedance.android.live.soloktv.controller.AbsSingActionHandler
    public void initFuntionView() throws Resources.NotFoundException {
        View iconView;
        float f;
        MusicControlItem musicControlItem = (MusicControlItem) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContainer(), R.id.qml);
        this.controlButton = musicControlItem;
        if (musicControlItem != null) {
            Drawable drawable = getContext().getResources().getDrawable(R.drawable.__res_0x7f086e01);
            Intrinsics.checkNotNullExpressionValue(drawable, "getDrawable(...)");
            musicControlItem.LIZ(drawable, "原唱");
        }
        MusicControlItem musicControlItem2 = this.controlButton;
        if (musicControlItem2 != null && (iconView = musicControlItem2.getIconView()) != null) {
            MusicPanel curMusic = getCurMusic();
            if (curMusic != null && KtvUtilsKt.LJJIIZI(curMusic)) {
                f = this.ALPHA_READY;
            } else {
                f = this.ALPHA_INIT;
            }
            iconView.setAlpha(f);
        }
        C653560PdX c653560PdX = C653560PdX.LIZ;
        MusicPanel curMusic2 = getCurMusic();
        c653560PdX.getClass();
        this.isOrigin = C653560PdX.LIZIZ(curMusic2, false);
        updateIcon();
        MusicControlItem musicControlItem3 = this.controlButton;
        if (musicControlItem3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(musicControlItem3, new ACListenerS52S0100000_15(this, 12));
        }
    }

    @Override // com.bytedance.android.live.soloktv.controller.AbsSingActionHandler
    public void handle(C652290PbU action) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(action, "action");
        C653560PdX.LIZ.getClass();
        if (C653560PdX.LJIIIIZZ()) {
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f114fb5));
            return;
        }
        MusicPanel curMusic = getCurMusic();
        if (curMusic != null && KtvUtilsKt.LJJIIZI(curMusic)) {
            this.isOrigin = action.LIZ;
            C653580PdZ.G.getClass();
            SoloKtvRecordManager soloKtvRecordManager = C652510Pbq.LIZ().n;
            if (soloKtvRecordManager != null) {
                soloKtvRecordManager.LJIIJ(this.isOrigin);
            }
            updateIcon();
            return;
        }
        MusicPanel curMusic2 = getCurMusic();
        if (curMusic2 != null && KtvUtilsKt.LJIILL(curMusic2)) {
            ToastUtil.centerToast(R.string.__res_0x7f119e80);
            return;
        }
        MusicPanel curMusic3 = getCurMusic();
        if (curMusic3 == null || !KtvUtilsKt.LJIILJJIL(curMusic3)) {
            return;
        }
        ToastUtil.centerToast(R.string.__res_0x7f119e82);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ToggleOriginActionHandler(LifecycleOwner owner, ViewGroup container) {
        super(owner, container);
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(container, "container");
        this.ALPHA_INIT = 0.5f;
        this.ALPHA_READY = 1.0f;
        this.curMusic$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(100));
    }
}
