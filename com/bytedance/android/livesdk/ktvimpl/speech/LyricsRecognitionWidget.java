package com.bytedance.android.livesdk.ktvimpl.speech;

import X.C0PR3;
import X.C1627510sLS;
import X.C183P;
import X.C183Q;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.ktv.common.speech.LyricsRecognizer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.Pair;

/* loaded from: classes8.dex */
public final class LyricsRecognitionWidget extends C0PR3 {
    public final CompositeDisposable d = new CompositeDisposable();

    @Override // X.C0PR3, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        ALogger.i("LyricsRecognitionWidget", "onCreate");
        Pair pairLIZ = C183P.LIZ(LyricsRecognitionWidget$onCreate$dataContext$1.INSTANCE);
        C183Q.LIZ(LyricsRecognitionContext.class, (C1627510sLS) pairLIZ.getFirst());
        this.d.add((Disposable) pairLIZ.getSecond());
    }

    @Override // X.C0PR3, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        LyricsRecognizer lyricsRecognizer;
        super.onDestroy();
        ALogger.i("LyricsRecognitionWidget", "onDestroy");
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(LyricsRecognitionContext.class);
        if (!(c1627510sLSLJFF instanceof LyricsRecognitionContext)) {
            c1627510sLSLJFF = null;
        }
        LyricsRecognitionContext lyricsRecognitionContext = (LyricsRecognitionContext) c1627510sLSLJFF;
        if (lyricsRecognitionContext != null && (lyricsRecognizer = (LyricsRecognizer) lyricsRecognitionContext.b.getValue()) != null) {
            lyricsRecognizer.destroyEngine();
        }
        this.d.clear();
    }
}
