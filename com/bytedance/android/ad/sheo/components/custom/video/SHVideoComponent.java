package com.bytedance.android.ad.sheo.components.custom.video;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.api.IAdImageDepend;
import com.bytedance.android.ad.sdk.api.image.IAdImageView;
import com.bytedance.android.ad.sdk.model.AdImageParams;
import com.bytedance.android.ad.sdk.spi.BDASdkServiceManager;
import com.bytedance.android.ad.sheo.SHComponent;
import com.bytedance.android.ad.sheo.SHEngine;
import com.bytedance.android.ad.sheo.api.ISHEngine;
import com.bytedance.android.ad.sheo.behavior.video.ISHVideoStatusListener;
import com.bytedance.android.ad.sheo.behavior.video.SHVideoBehaviorWrapper;
import com.bytedance.android.ad.sheo.model.FullscreenMode;
import com.bytedance.android.ad.sheo.model.SHVideoDisplayMode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class SHVideoComponent<T extends View> extends SHComponent<View> {
    public boolean isPlayingBeforeInvisible;
    public IAdImageView posterView;
    public final SHVideoBehaviorWrapper<T> shVideoBehaviorWrapper;
    public final SHVideoComponent<T>.SHVideoStatusListener shVideoStatusListener;
    public T videoView;

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SHVideoDisplayMode.values().length];
            try {
                iArr[SHVideoDisplayMode.AspectFit.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ad.sheo.com7.cus2.vi.SHVideoComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[SHVideoDisplayMode.AspectFill.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.ad.sheo.com7.cus2.vi.SHVideoComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[SHVideoDisplayMode.ScaleToFill.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.b.a.ad.sheo.com7.cus2.vi.SHVideoComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final class SHVideoStatusListener implements ISHVideoStatusListener {
        @Override // com.bytedance.android.ad.sheo.behavior.video.ISHVideoStatusListener
        public void onAppear() {
            ISHEngine.DefaultImpls.sendEvent$default(SHVideoComponent.this.getEngine(), "appear", null, 2, null);
        }

        @Override // com.bytedance.android.ad.sheo.behavior.video.ISHVideoStatusListener
        public void onDisappear() {
            ISHEngine.DefaultImpls.sendEvent$default(SHVideoComponent.this.getEngine(), "disappear", null, 2, null);
        }

        @Override // com.bytedance.android.ad.sheo.behavior.video.ISHVideoStatusListener
        public void onEnded() {
            ISHEngine.DefaultImpls.sendEvent$default(SHVideoComponent.this.getEngine(), "ended", null, 2, null);
        }

        @Override // com.bytedance.android.ad.sheo.behavior.video.ISHVideoStatusListener
        public void onPrepared() {
            ISHEngine.DefaultImpls.sendEvent$default(SHVideoComponent.this.getEngine(), "prepared", null, 2, null);
        }

        @Override // com.bytedance.android.ad.sheo.behavior.video.ISHVideoStatusListener
        public void onRedirected() {
            ISHEngine.DefaultImpls.sendEvent$default(SHVideoComponent.this.getEngine(), "redirected", null, 2, null);
        }

        @Override // com.bytedance.android.ad.sheo.behavior.video.ISHVideoStatusListener
        public void onSeek() {
            ISHEngine.DefaultImpls.sendEvent$default(SHVideoComponent.this.getEngine(), "seek", null, 2, null);
        }

        @Override // com.bytedance.android.ad.sheo.behavior.video.ISHVideoStatusListener
        public void onSrcChanged() {
            ISHEngine.DefaultImpls.sendEvent$default(SHVideoComponent.this.getEngine(), "srcChanged", null, 2, null);
        }

        @Override // com.bytedance.android.ad.sheo.behavior.video.ISHVideoStatusListener
        public void onPause() {
            SHVideoComponent.this.shVideoBehaviorWrapper.setPlaying$sheo_core_release(false);
            ISHEngine.DefaultImpls.sendEvent$default(SHVideoComponent.this.getEngine(), "pause", null, 2, null);
        }

        @Override // com.bytedance.android.ad.sheo.behavior.video.ISHVideoStatusListener
        public void onPlay() {
            SHVideoComponent.this.shVideoBehaviorWrapper.setPlaying$sheo_core_release(true);
            ISHEngine.DefaultImpls.sendEvent$default(SHVideoComponent.this.getEngine(), "play", null, 2, null);
        }

        @Override // com.bytedance.android.ad.sheo.behavior.video.ISHVideoStatusListener
        public void onStop() {
            SHVideoComponent.this.shVideoBehaviorWrapper.setPlaying$sheo_core_release(false);
            ISHEngine.DefaultImpls.sendEvent$default(SHVideoComponent.this.getEngine(), "stop", null, 2, null);
        }

        @Override // com.bytedance.android.ad.sheo.behavior.video.ISHVideoStatusListener
        public void onFirstFrame() {
            View view;
            ViewGroup viewGroup;
            ISHEngine.DefaultImpls.sendEvent$default(SHVideoComponent.this.getEngine(), "firstFrame", null, 2, null);
            IAdImageView iAdImageView = SHVideoComponent.this.posterView;
            if (iAdImageView != null && (view = iAdImageView.getView()) != null) {
                View mView = SHVideoComponent.this.getMView();
                if ((mView instanceof FrameLayout) && (viewGroup = (ViewGroup) mView) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
                }
            }
            SHVideoComponent.this.posterView = null;
        }

        public SHVideoStatusListener() {
        }

        @Override // com.bytedance.android.ad.sheo.behavior.video.ISHVideoStatusListener
        public void onError(int i, String errorMsg) throws JSONException {
            Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
            SHEngine engine = SHVideoComponent.this.getEngine();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("errorCode", i);
            jSONObject.put("errorMsg", errorMsg);
            engine.sendEvent("error", jSONObject);
        }

        @Override // com.bytedance.android.ad.sheo.behavior.video.ISHVideoStatusListener
        public void onTimeUpdate(int i, int i2) throws JSONException {
            SHEngine engine = SHVideoComponent.this.getEngine();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("current", i);
            jSONObject.put("total", i2);
            engine.sendEvent("timeUpdate", jSONObject);
        }
    }

    @Override // com.bytedance.android.ad.sheo.SHComponent
    public void onResume() {
        super.onResume();
        if (this.isPlayingBeforeInvisible) {
            this.shVideoBehaviorWrapper.play();
        }
    }

    @Override // com.bytedance.android.ad.sheo.SHComponent
    public void release() {
        super.release();
        this.shVideoBehaviorWrapper.release();
        this.videoView = null;
    }

    @Override // com.bytedance.android.ad.sheo.SHComponent
    public void onPause() {
        super.onPause();
        if (this.shVideoBehaviorWrapper.getPauseOnHide$sheo_core_release()) {
            this.isPlayingBeforeInvisible = this.shVideoBehaviorWrapper.isPlaying$sheo_core_release();
            this.shVideoBehaviorWrapper.pause();
        }
    }

    @Override // com.bytedance.android.ad.sheo.SHComponent
    public View createView() {
        IAdImageView iAdImageViewCreateAdImageView;
        FrameLayout frameLayout = new FrameLayout(getMContext());
        T t2 = (T) this.shVideoBehaviorWrapper.createView(getMContext());
        this.videoView = t2;
        frameLayout.addView(t2);
        IAdImageView iAdImageView = null;
        IAdImageDepend iAdImageDepend = (IAdImageDepend) BDASdkServiceManager.Companion.getService(IAdImageDepend.class, null);
        if (iAdImageDepend != null && (iAdImageViewCreateAdImageView = iAdImageDepend.createAdImageView(getMContext())) != null) {
            iAdImageViewCreateAdImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            frameLayout.addView(iAdImageViewCreateAdImageView.getView(), new FrameLayout.LayoutParams(-1, -1));
            iAdImageView = iAdImageViewCreateAdImageView;
        }
        this.posterView = iAdImageView;
        return frameLayout;
    }

    @Override // com.bytedance.android.ad.sheo.SHComponent
    public void renderSelf() {
        IAdImageView iAdImageView;
        super.renderSelf();
        this.shVideoBehaviorWrapper.registerVideoStatusListeners(this.shVideoStatusListener);
        setAutoPlay(this.shVideoBehaviorWrapper.getVideoParams$sheo_core_release().getAutoPlay());
        SHVideoBehaviorWrapper<T> sHVideoBehaviorWrapper = this.shVideoBehaviorWrapper;
        sHVideoBehaviorWrapper.setPoster(sHVideoBehaviorWrapper.getPoster$sheo_core_release());
        SHVideoBehaviorWrapper<T> sHVideoBehaviorWrapper2 = this.shVideoBehaviorWrapper;
        sHVideoBehaviorWrapper2.setMuted(sHVideoBehaviorWrapper2.getVideoParams$sheo_core_release().getMuted());
        SHVideoBehaviorWrapper<T> sHVideoBehaviorWrapper3 = this.shVideoBehaviorWrapper;
        sHVideoBehaviorWrapper3.setLoop(sHVideoBehaviorWrapper3.getVideoParams$sheo_core_release().getLoop());
        SHVideoBehaviorWrapper<T> sHVideoBehaviorWrapper4 = this.shVideoBehaviorWrapper;
        sHVideoBehaviorWrapper4.setPauseOnHide(sHVideoBehaviorWrapper4.getPauseOnHide$sheo_core_release());
        SHVideoBehaviorWrapper<T> sHVideoBehaviorWrapper5 = this.shVideoBehaviorWrapper;
        sHVideoBehaviorWrapper5.setDisplayMode(sHVideoBehaviorWrapper5.getVideoParams$sheo_core_release().getDisplayMode());
        SHVideoBehaviorWrapper<T> sHVideoBehaviorWrapper6 = this.shVideoBehaviorWrapper;
        sHVideoBehaviorWrapper6.setVideoParams(sHVideoBehaviorWrapper6.getVideoParams$sheo_core_release());
        IAdImageView iAdImageView2 = this.posterView;
        if (iAdImageView2 != null) {
            iAdImageView2.display(new AdImageParams(this.shVideoBehaviorWrapper.getPoster$sheo_core_release()), null);
        }
        int i = WhenMappings.$EnumSwitchMapping$0[this.shVideoBehaviorWrapper.getVideoParams$sheo_core_release().getDisplayMode().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3 && (iAdImageView = this.posterView) != null) {
                    iAdImageView.setScaleType(ImageView.ScaleType.FIT_XY);
                }
            } else {
                IAdImageView iAdImageView3 = this.posterView;
                if (iAdImageView3 != null) {
                    iAdImageView3.setScaleType(ImageView.ScaleType.CENTER_CROP);
                }
            }
        } else {
            IAdImageView iAdImageView4 = this.posterView;
            if (iAdImageView4 != null) {
                iAdImageView4.setScaleType(ImageView.ScaleType.FIT_CENTER);
            }
        }
        T t2 = this.videoView;
        if (t2 != null) {
            this.shVideoBehaviorWrapper.onViewCreated(t2);
        }
    }

    private final void setAutoPlay(boolean z) {
        this.shVideoBehaviorWrapper.setAutoPlay(z);
        if (z != this.shVideoBehaviorWrapper.isPlaying$sheo_core_release()) {
            this.shVideoBehaviorWrapper.play();
        } else {
            this.shVideoBehaviorWrapper.pause();
        }
    }

    @Override // com.bytedance.android.ad.sheo.SHComponent
    public void onViewCreated(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.shVideoBehaviorWrapper.setPoster$sheo_core_release(getStringProperties()[29]);
        this.shVideoBehaviorWrapper.getVideoParams$sheo_core_release().setAutoPlay(getBooleanProperties()[1]);
        this.shVideoBehaviorWrapper.getVideoParams$sheo_core_release().setMuted(getBooleanProperties()[3]);
        this.shVideoBehaviorWrapper.getVideoParams$sheo_core_release().setLoop(getBooleanProperties()[4]);
        this.shVideoBehaviorWrapper.setPauseOnHide$sheo_core_release(getBooleanProperties()[5]);
        this.shVideoBehaviorWrapper.getVideoParams$sheo_core_release().setDisplayMode(SHVideoDisplayMode.values()[getIntProperties()[7]]);
        this.shVideoBehaviorWrapper.setFullscreenMode$sheo_core_release(FullscreenMode.values()[getIntProperties()[6]]);
        this.shVideoBehaviorWrapper.getVideoParams$sheo_core_release().setAutoPrepare(getBooleanProperties()[7]);
        this.shVideoBehaviorWrapper.getVideoParams$sheo_core_release().setTag(getStringProperties()[31]);
        this.shVideoBehaviorWrapper.getVideoParams$sheo_core_release().setSubTag(getStringProperties()[32]);
        this.shVideoBehaviorWrapper.getVideoParams$sheo_core_release().setVideoId(getStringProperties()[25]);
        this.shVideoBehaviorWrapper.getVideoParams$sheo_core_release().setToken(getStringProperties()[27]);
        this.shVideoBehaviorWrapper.getVideoParams$sheo_core_release().setDomain(getStringProperties()[28]);
        this.shVideoBehaviorWrapper.getVideoParams$sheo_core_release().setPlayUrl(getStringProperties()[26]);
        this.shVideoBehaviorWrapper.getVideoParams$sheo_core_release().setInitTime(getFloatProperties()[38]);
        this.shVideoBehaviorWrapper.getVideoParams$sheo_core_release().setPreloadKey(getStringProperties()[30]);
        this.shVideoBehaviorWrapper.getVideoParams$sheo_core_release().setCacheSize(getIntProperties()[8]);
        this.shVideoBehaviorWrapper.getVideoParams$sheo_core_release().setVideoModel(getStringProperties()[24]);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SHVideoComponent(Context context, SHEngine engine, SHVideoBehaviorWrapper<T> shVideoBehaviorWrapper) {
        super(context, engine);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(engine, "engine");
        Intrinsics.checkNotNullParameter(shVideoBehaviorWrapper, "shVideoBehaviorWrapper");
        this.shVideoBehaviorWrapper = shVideoBehaviorWrapper;
        this.shVideoStatusListener = new SHVideoStatusListener();
    }
}
