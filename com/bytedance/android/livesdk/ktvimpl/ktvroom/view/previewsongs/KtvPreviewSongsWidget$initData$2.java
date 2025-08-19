package com.bytedance.android.livesdk.ktvimpl.ktvroom.view.previewsongs;

import X.C0PRG;
import X.C1621630sBy;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.TranslateAnimation;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final /* synthetic */ class KtvPreviewSongsWidget$initData$2 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public KtvPreviewSongsWidget$initData$2(Object obj) {
        super(1, obj, KtvPreviewSongsWidget.class, "onKtvPreviewSongsShown", "onKtvPreviewSongsShown(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        Widget widget = (Widget) this.receiver;
        widget.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onKtvPreviewSongsShown: ");
        sb.append(z);
        ALogger.d("KtvPreviewSongsViewModel", StringBuilderCache.release(sb));
        if (z) {
            if (widget.contentView.getVisibility() != 0) {
                C0PRG.LIZIZ.getClass();
                C0PRG.LJJIIZI(LinkMonitorData.BusinessShowColdPreview, new JSONObject());
                widget.contentView.setVisibility(0);
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                alphaAnimation.setDuration(271L);
                alphaAnimation.setStartOffset(250L);
                TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, C1621630sBy.LIZJ(140.0f), 0.0f);
                translateAnimation.setDuration(521L);
                AnimationSet animationSet = new AnimationSet(false);
                animationSet.addAnimation(alphaAnimation);
                animationSet.addAnimation(translateAnimation);
                widget.contentView.startAnimation(animationSet);
                return;
            }
            return;
        }
        widget.contentView.setVisibility(8);
    }
}
