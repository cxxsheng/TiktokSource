package com.bytedance.android.live.broadcast.preview.v2.corepath;

import com.bytedance.android.live.broadcast.preview.v2.scene.StartLiveScene;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes8.dex */
public final /* synthetic */ class PreviewPageCorePathWayManager$runInitTask$1 extends FunctionReferenceImpl implements Function0<LiveMode> {
    public PreviewPageCorePathWayManager$runInitTask$1(Object obj) {
        super(0, obj, StartLiveScene.class, "getCurLiveMode", "getCurLiveMode()Lcom/bytedance/android/livesdkapi/depend/model/live/LiveMode;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final LiveMode invoke() {
        return ((StartLiveScene) this.receiver).LIZLLL();
    }
}
