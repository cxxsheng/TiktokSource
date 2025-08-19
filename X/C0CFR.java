package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.liveinteract.voicechat.stage.AudioChatStageWidget$initDataContext$pair$1;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.Pair;

/* renamed from: X.0CFR, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CFR extends MiddlewareRoomWidget implements Observer<KVData> {
    public final CompositeDisposable a = new CompositeDisposable();
    public C0C3T b;

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        this.dataCenter.removeObserver(this);
        this.a.clear();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
        super.onCreate();
        Pair pairLIZ = C183P.LIZ(AudioChatStageWidget$initDataContext$pair$1.INSTANCE);
        C0C3T c0c3t = (C0C3T) pairLIZ.getFirst();
        ((InterfaceC1702506eq) c0c3t.b.LIZ(c0c3t, C0C3T.e[0])).LIZLLL(this);
        C183Q.LIZ(InterfaceC311660C3l.class, c0c3t);
        this.b = c0c3t;
        this.a.add((Disposable) pairLIZ.getSecond());
        this.dataCenter.observe("data_audio_chat_stage_is_insert", this);
        this.dataCenter.observe("data_enlarge_stage_bottom_pos", this);
        DataCenter dataCenter = this.dataCenter;
        Boolean bool = Boolean.TRUE;
        dataCenter.lambda$put$1("cmd_audio_chat_stage_widget_init", bool);
        DataCenter dataCenter2 = this.dataCenter;
        Boolean bool2 = Boolean.FALSE;
        if (((Boolean) dataCenter2.get("data_feed_audio_chat_stage_showing", (String) bool2)).booleanValue()) {
            C0C3T c0c3t2 = this.b;
            if (c0c3t2 != null && (interfaceC1162204ZtZk1 = c0c3t2.Zk1()) != null) {
                interfaceC1162204ZtZk1.setValue(bool);
            }
            this.dataCenter.lambda$put$1("data_feed_audio_chat_stage_showing", bool2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0093 A[PHI: r0
      0x0093: PHI (r0v37 X.0CAV) = (r0v9 X.0CAV), (r0v38 X.0CAV) binds: [B:31:0x0091, B:27:0x0080] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0145 A[PHI: r2 r6
      0x0145: PHI (r2v2 int) = (r2v1 int), (r2v13 int), (r2v13 int) binds: [B:71:0x0141, B:43:0x00ab, B:45:0x00b3] A[DONT_GENERATE, DONT_INLINE]
      0x0145: PHI (r6v2 X.0PzJ) = (r6v1 X.0PzJ), (r6v4 X.0PzJ), (r6v4 X.0PzJ) binds: [B:71:0x0141, B:43:0x00ab, B:45:0x00b3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x014a A[PHI: r1 r2
      0x014a: PHI (r1v4 int) = (r1v3 int), (r1v10 int), (r1v10 int) binds: [B:74:0x0146, B:48:0x00b9, B:50:0x00c1] A[DONT_GENERATE, DONT_INLINE]
      0x014a: PHI (r2v3 int) = (r2v2 int), (r2v12 int), (r2v12 int) binds: [B:74:0x0146, B:48:0x00b9, B:50:0x00c1] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.lifecycle.Observer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onChanged(java.lang.Object r8) {
        /*
            Method dump skipped, instructions count: 336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0CFR.onChanged(java.lang.Object):void");
    }
}
