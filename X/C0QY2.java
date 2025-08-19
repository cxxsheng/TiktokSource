package X;

import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.preview.AsyncPreviewVideoScene;
import com.ss.android.ugc.aweme.tools.seekbar.ToolsCustomizedUISeekBar;
import com.ss.android.ugc.aweme.tools.seekbar.ToolsSeekBarState;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.utils.Error;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QY2, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QY2 extends C0QY3 {
    public final /* synthetic */ AsyncPreviewVideoScene d;

    public C0QY2(AsyncPreviewVideoScene asyncPreviewVideoScene) {
        this.d = asyncPreviewVideoScene;
    }

    @Override // X.C0QY3, X.AbstractC1795460wiL, com.ss.ttvideoengine.VideoEngineListener
    public final void onError(Error error) {
        if (this.d.c2()) {
            LIZ(false);
        }
        AsyncPreviewVideoScene asyncPreviewVideoScene = this.d;
        asyncPreviewVideoScene.i = true;
        asyncPreviewVideoScene.LLLIILIL(false);
    }

    @Override // X.AbstractC1795460wiL, com.ss.ttvideoengine.VideoEngineListener
    public void onRenderStart(TTVideoEngine tTVideoEngine) {
        super.onRenderStart(tTVideoEngine);
        this.d.LLL().setVisibility(8);
        this.d.LLLIILIL(true);
    }

    @Override // X.C0QY3, X.AbstractC1795460wiL, com.ss.ttvideoengine.VideoEngineListener
    public final void onPrepared(TTVideoEngine tTVideoEngine) {
        Integer numValueOf;
        Integer numValueOf2;
        AsyncPreviewVideoScene asyncPreviewVideoScene;
        TextView textView;
        Long lLLJJL;
        TTVideoEngine tTVideoEngine2 = null;
        if (this.d.c2()) {
            super.onPrepared(tTVideoEngine);
            AsyncPreviewVideoScene asyncPreviewVideoScene2 = this.d;
            ToolsCustomizedUISeekBar toolsCustomizedUISeekBar = asyncPreviewVideoScene2.q;
            if (toolsCustomizedUISeekBar != null) {
                TTVideoEngine tTVideoEngine3 = asyncPreviewVideoScene2.f;
                if (tTVideoEngine3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoEngine");
                    tTVideoEngine3 = null;
                }
                toolsCustomizedUISeekBar.setMax(tTVideoEngine3.getDuration());
            }
            if ((this.d.LLJJL() == null || ((lLLJJL = this.d.LLJJL()) != null && lLLJJL.longValue() == 0)) && (textView = (asyncPreviewVideoScene = this.d).r) != null) {
                TTVideoEngine tTVideoEngine4 = asyncPreviewVideoScene.f;
                if (tTVideoEngine4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoEngine");
                    tTVideoEngine4 = null;
                }
                textView.setText(C0QY6.LIZIZ(tTVideoEngine4.getDuration(), this.d.v));
            }
        }
        AsyncPreviewVideoScene asyncPreviewVideoScene3 = this.d;
        asyncPreviewVideoScene3.g = true;
        if (!asyncPreviewVideoScene3.getUserVisibleHint()) {
            TTVideoEngine tTVideoEngine5 = this.d.f;
            if (tTVideoEngine5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoEngine");
                tTVideoEngine5 = null;
            }
            tTVideoEngine5.pause();
        }
        C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateRenderSize videoWidth:");
        TTVideoEngine tTVideoEngine6 = this.d.f;
        if (tTVideoEngine6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoEngine");
            tTVideoEngine6 = null;
        }
        sb.append(tTVideoEngine6.getVideoWidth());
        sb.append(" videoHeight:");
        TTVideoEngine tTVideoEngine7 = this.d.f;
        if (tTVideoEngine7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoEngine");
            tTVideoEngine7 = null;
        }
        sb.append(tTVideoEngine7.getVideoHeight());
        StringBuilderCache.release(sb);
        c1868270ybm.LIZLLL("AsyncPreviewVideoScene");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("updateRenderSize mediaWidth:");
        MyMediaModel myMediaModel = this.d.d;
        if (myMediaModel != null) {
            numValueOf = Integer.valueOf(myMediaModel.getWidth());
        } else {
            numValueOf = null;
        }
        sb2.append(numValueOf);
        sb2.append(" mediaHeight:");
        MyMediaModel myMediaModel2 = this.d.d;
        if (myMediaModel2 != null) {
            numValueOf2 = Integer.valueOf(myMediaModel2.getHeight());
        } else {
            numValueOf2 = null;
        }
        sb2.append(numValueOf2);
        StringBuilderCache.release(sb2);
        c1868270ybm.LIZLLL("AsyncPreviewVideoScene");
        AsyncPreviewVideoScene asyncPreviewVideoScene4 = this.d;
        TTVideoEngine tTVideoEngine8 = asyncPreviewVideoScene4.f;
        if (tTVideoEngine8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoEngine");
            tTVideoEngine8 = null;
        }
        int videoWidth = tTVideoEngine8.getVideoWidth();
        TTVideoEngine tTVideoEngine9 = this.d.f;
        if (tTVideoEngine9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoEngine");
        } else {
            tTVideoEngine2 = tTVideoEngine9;
        }
        asyncPreviewVideoScene4.LLLILZJ(videoWidth, tTVideoEngine2.getVideoHeight(), asyncPreviewVideoScene4.LLJZIJLIL());
    }

    @Override // X.C0QY3, X.AbstractC1795460wiL, com.ss.ttvideoengine.VideoEngineListener
    public void onLoadStateChanged(TTVideoEngine tTVideoEngine, int i) {
        if (this.d.c2()) {
            super.onLoadStateChanged(tTVideoEngine, i);
        }
    }

    @Override // X.C0QY3, X.AbstractC1795460wiL, com.ss.ttvideoengine.VideoEngineListener
    public void onPlaybackStateChanged(TTVideoEngine tTVideoEngine, int i) {
        if (!this.d.c2()) {
            return;
        }
        super.onPlaybackStateChanged(tTVideoEngine, i);
        if (i != 1) {
            if (i == 2) {
                ToolsCustomizedUISeekBar toolsCustomizedUISeekBar = this.d.q;
                if (toolsCustomizedUISeekBar != null) {
                    toolsCustomizedUISeekBar.LIZLLL(ToolsSeekBarState.Action.PAUSE);
                }
                ImageView imageView = this.d.f8576t;
                if (imageView != null) {
                    imageView.setImageResource(R.drawable.__res_0x7f0803ff);
                }
                ImageView imageView2 = this.d.f8576t;
                if (imageView2 != null) {
                    imageView2.setContentDescription("播放");
                    return;
                }
                return;
            }
            return;
        }
        ToolsCustomizedUISeekBar toolsCustomizedUISeekBar2 = this.d.q;
        if (toolsCustomizedUISeekBar2 != null) {
            toolsCustomizedUISeekBar2.LIZLLL(ToolsSeekBarState.Action.RESUME);
        }
        ImageView imageView3 = this.d.f8576t;
        if (imageView3 != null) {
            imageView3.setImageResource(R.drawable.__res_0x7f0803fe);
        }
        ImageView imageView4 = this.d.f8576t;
        if (imageView4 == null) {
            return;
        }
        imageView4.setContentDescription("暂停");
    }
}
