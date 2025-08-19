package com.bytedance.android.live.player.api;

import X.C0ZVY;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.bytedance.android.livesdkapi.player.ISetSurfaceInterceptor;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.ss.texturerender.VideoSurface;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes16.dex */
public interface ILivePlayerRender {
    public static final C0ZVY Companion = new Object() { // from class: X.0ZVY
    };

    void bindRenderView(IRenderView iRenderView);

    void clipRenderViewVertical(int i, int i2);

    boolean forceDrawOnceWhenSwitchSurface(boolean z);

    Bitmap getBitmap();

    void getBitmap(int i, int i2, Rect rect, Function1<? super Bitmap, Unit> function1);

    void getBitmap(Function1<? super Bitmap, Unit> function1);

    Pair<Bitmap, Integer> getBitmapV2();

    boolean isRenderViewRealVisible();

    void removeExtraSurface(Surface surface, int i);

    boolean roiSrUsed(boolean z);

    void saveByteBuffer(Bundle bundle, VideoSurface.SaveFrameCallback saveFrameCallback);

    void saveFrame(Function1<? super Bitmap, Unit> function1);

    void saveFrameV2(Function2<? super Map<String, ? extends Object>, ? super Bitmap, Unit> function2);

    void setDisplay(SurfaceHolder surfaceHolder);

    void setExtraSurface(Surface surface, int i);

    void setImageLayout(int i);

    void setSetSurfaceInterceptor(ISetSurfaceInterceptor iSetSurfaceInterceptor);

    void setSurfaceDisplay(Surface surface);

    int updateRoiSr(boolean z, RectF rectF, long j);
}
