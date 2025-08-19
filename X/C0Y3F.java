package X;

import android.graphics.SurfaceTexture;
import android.view.View;
import org.json.JSONObject;

/* renamed from: X.0Y3F, reason: invalid class name */
/* loaded from: classes15.dex */
public interface C0Y3F extends C0Y3G, InterfaceC873680Y9b, View.OnAttachStateChangeListener, InterfaceC20176913qO {
    void LJIIIIZZ();

    void LJIIIZ();

    void LJJLI();

    void LJJLIIIJLJLI();

    void LJJLJLI(int i);

    boolean S3();

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    /* synthetic */ void onPlayerInternalEvent(String str, int i, JSONObject jSONObject);

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    void onPreparePlay(String str);

    void onSurfaceAvailable(int i, int i2);

    void onSurfaceDestroyed();

    void onSurfaceTextureSizeChanged(int i, int i2);

    void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture);

    void onViewAttachedToWindow(View view);

    void onViewDetachedFromWindow(View view);

    void releaseMedia();
}
