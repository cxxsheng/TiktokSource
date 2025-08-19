package com.bytedance.android.ec.host.api.player;

import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.shopping.api.video.ECPlayerOptions;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes53.dex */
public interface IPlayAbility {

    public static final class DefaultImpls {
        public static void bindVideoData(IPlayAbility iPlayAbility, Object obj, ECPlayerOptions eCPlayerOptions) {
        }

        public static void resume(IPlayAbility iPlayAbility) {
        }
    }

    int abilityVersion();

    void addListener(PlayListener playListener);

    void attachParent();

    void attachParentAndPlay();

    void bindVideoData(Object obj, ECPlayerOptions eCPlayerOptions);

    void detachParent();

    ViewGroup getCurrentParent();

    int getCurrentPosition();

    int getDuration();

    void getFrame(Function1<? super Bitmap, Unit> function1);

    Set<PlayListener> getListeners();

    Object getPlayer();

    boolean isMute();

    boolean isPlaying();

    void pause();

    void play();

    void release();

    void removeListener(PlayListener playListener);

    void resume();

    void seek(float f);

    void setTextureCropStrategy(int i, Double d, Double d2, Double d3, Double d4);

    void setVideoSize(int i, int i2);

    void swapParent(ViewGroup viewGroup, boolean z);

    void swapParentAndPlay(ViewGroup viewGroup);

    void toggleAudio(boolean z);

    View view();
}
