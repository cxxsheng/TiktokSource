package com.bytedance.android.ad.sheo.behavior.video;

import android.view.View;
import com.bytedance.android.ad.sheo.behavior.SHBehavior;
import com.bytedance.android.ad.sheo.model.SHVideoDisplayMode;
import com.bytedance.android.ad.sheo.model.SHVideoParams;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public interface SHVideoBehavior<T extends View> extends SHBehavior<T> {
    void pause();

    void play();

    void registerVideoStatusListeners(ISHVideoStatusListener iSHVideoStatusListener);

    void setAutoPlay(boolean z);

    void setAutoPrepare(boolean z);

    void setCacheSize(int i);

    void setDisplayMode(SHVideoDisplayMode sHVideoDisplayMode);

    void setInitTime(float f);

    void setLoop(boolean z);

    void setMuted(boolean z);

    void setPreloadKey(String str);

    void setSubTag(String str);

    void setTag(String str);

    void setVideoParams(SHVideoParams sHVideoParams);

    void stop();

    public static final class DefaultImpls {
        public static <T extends View> void setAutoPrepare(SHVideoBehavior<T> sHVideoBehavior, boolean z) {
        }

        public static <T extends View> void setCacheSize(SHVideoBehavior<T> sHVideoBehavior, int i) {
        }

        public static <T extends View> void setInitTime(SHVideoBehavior<T> sHVideoBehavior, float f) {
        }

        public static <T extends View> void setPreloadKey(SHVideoBehavior<T> sHVideoBehavior, String preloadKey) {
            Intrinsics.checkNotNullParameter(preloadKey, "preloadKey");
        }

        public static <T extends View> void setSubTag(SHVideoBehavior<T> sHVideoBehavior, String subTag) {
            Intrinsics.checkNotNullParameter(subTag, "subTag");
        }

        public static <T extends View> void setTag(SHVideoBehavior<T> sHVideoBehavior, String tag) {
            Intrinsics.checkNotNullParameter(tag, "tag");
        }

        public static <T extends View> void onViewCreated(SHVideoBehavior<T> sHVideoBehavior, T view) {
            Intrinsics.checkNotNullParameter(view, "view");
            SHBehavior.DefaultImpls.onViewCreated(sHVideoBehavior, view);
        }
    }
}
