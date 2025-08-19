package com.bytedance.android.live.ui;

import android.graphics.Rect;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IThemeShowArea;

/* loaded from: classes8.dex */
public interface IVideoThemeView {
    void LJIIIZ();

    int getShowDirection();

    int getShowHeight();

    int getShowWidth();

    void hide();

    boolean isPlaying();

    boolean isVisible();

    void setDisplayWindowRect(Rect rect);

    void setShowArea(IThemeShowArea iThemeShowArea);

    void setThemeViewAlpha(float f);

    void show();

    void startPlay(String str, String str2, IVideoThemeLoadListener iVideoThemeLoadListener);

    void tryResumePlay();

    void tryStopPlay();

    public static final class DefaultImpls {
        public static /* synthetic */ void startPlay$default(IVideoThemeView iVideoThemeView, String str, String str2, IVideoThemeLoadListener iVideoThemeLoadListener, int i, Object obj) {
            if (obj == null) {
                if ((i & 4) != 0) {
                    iVideoThemeLoadListener = null;
                }
                iVideoThemeView.startPlay(str, str2, iVideoThemeLoadListener);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startPlay");
        }
    }
}
