package X;

import android.content.Context;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.livesdkapi.util.IMultiScenePreviewStatistics;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.component.lyric.model.LyricsDisplayConfig;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PcK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC652810PcK extends View implements C0PYO {
    public IMultiScenePreviewStatistics a;
    public LyricsDisplayConfig b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractC652810PcK(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.C0PYO
    public abstract /* synthetic */ int getCurrentIndex();

    @Override // X.C0PYO
    public abstract /* synthetic */ ArrayList<C652880PcR> getCurrentLyrics();

    @Override // X.C0PYO
    public abstract /* synthetic */ Paint.Align getTextAlign();

    @Override // X.C0PYO
    public final void resetCurrMusicProcess() {
    }

    public void setHideFirstLineLyric(boolean z) {
    }

    @Override // X.C0PYO
    public void setLyricOneLineMaxWidth(float f) {
    }

    @Override // X.C0PYO
    public void setLyricVisible(int i) {
    }

    @Override // X.C0PYO
    public final void updateCurrentState(C0PVZ c0pvz) {
    }

    public final LyricsDisplayConfig getConfig() {
        return this.b;
    }

    @Override // X.C0PYO
    public LyricsDisplayConfig getDisplayConfig() {
        return this.b;
    }

    public final IMultiScenePreviewStatistics getMultiScenePreviewStatistics() {
        return this.a;
    }

    public final void setMultiScenePreviewStatistics(IMultiScenePreviewStatistics iMultiScenePreviewStatistics) {
        this.a = iMultiScenePreviewStatistics;
    }

    public final void setConfig(LyricsDisplayConfig lyricsDisplayConfig) {
        Intrinsics.checkNotNullParameter(lyricsDisplayConfig, "<set-?>");
        this.b = lyricsDisplayConfig;
    }

    public void setLyricAlignStyle(Paint.Align align) {
        Intrinsics.checkNotNullParameter(align, "align");
    }

    public final float LIZ(Paint.FontMetrics fontMetrics) {
        Intrinsics.checkNotNullParameter(fontMetrics, "fontMetrics");
        float f = fontMetrics.descent;
        return ((f - fontMetrics.ascent) / 2) - f;
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ba.lyr1.BaseLyricView", "com_bytedance_android_livesdk_ktvimpl_base_lyrics_BaseLyricView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC652810PcK(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = new LyricsDisplayConfig();
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        LyricsDisplayConfig lyricsDisplayConfig = this.b;
        if (lyricsDisplayConfig.LIZLLL == 0.0f) {
            lyricsDisplayConfig.LJFF(i - lyricsDisplayConfig.LJIIJ.measureText("   "));
        }
        LyricsDisplayConfig lyricsDisplayConfig2 = this.b;
        if (lyricsDisplayConfig2.LIZLLL <= 0.0f) {
            float f = LyricsDisplayConfig.LJIIZILJ;
            lyricsDisplayConfig2.LJFF(LyricsDisplayConfig.LJIIZILJ);
        }
    }
}
