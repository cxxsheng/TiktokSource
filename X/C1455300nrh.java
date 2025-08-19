package X;

import android.content.Context;
import com.bytedance.android.live.broadcast.BroadcastEffectService;
import com.bytedance.android.live.broadcast.effect.EffectHostLiveService;
import com.bytedance.android.live.broadcast.stream.capture.effect.StickerEffectHandler;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nrh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1455300nrh implements C07VH, C0QCN {
    public final /* synthetic */ BroadcastEffectService a;
    public final InterfaceC638660Oub b;

    @Override // X.C0QCN
    public final void LLIILII() {
        this.a.LLIILII();
    }

    @Override // X.C0QCN
    public final void LLIILZL(long j) {
        this.a.LLIILZL(j);
    }

    @Override // X.C0QCN
    public final C672820QKn LLIL(InterfaceC672830QKo stickerEffect) {
        Intrinsics.checkNotNullParameter(stickerEffect, "stickerEffect");
        return this.a.LLIL(stickerEffect);
    }

    @Override // X.C0QCN
    public final void LLILII(InterfaceC1439660nST capture) {
        Intrinsics.checkNotNullParameter(capture, "capture");
        this.a.LLILII(capture);
    }

    @Override // X.C0QCN
    public final InterfaceC15845062e LLILL(Context context) {
        return this.a.LLILL(context);
    }

    @Override // X.C0QCN
    public final void LLILLJJLI(String eventPage) {
        Intrinsics.checkNotNullParameter(eventPage, "eventPage");
        this.a.LLILLJJLI(eventPage);
    }

    @Override // X.C0QCN
    public final EffectHostLiveService LLILLL() {
        return this.a.LLILLL();
    }

    @Override // X.C0QCN
    public final boolean isRequirementsDownloaded(List<String> list) {
        return this.a.isRequirementsDownloaded(list);
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.C0QCN
    public final C645200PCh getLiveEffectAbHelper() {
        this.a.getClass();
        return C645200PCh.LIZ;
    }

    @Override // X.C0QCN
    public final StickerEffectHandler LLIIZ() {
        this.a.getClass();
        return new StickerEffectHandler();
    }

    @Override // X.C07VH
    public final void onStart() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GlobalBroadcastEffectService onStart ");
        sb.append(hashCode());
        ALogger.i("BroadcastGlobalScope", StringBuilderCache.release(sb));
    }

    public C1455300nrh(InterfaceC638660Oub commerceEffectService) {
        Intrinsics.checkNotNullParameter(commerceEffectService, "commerceEffectService");
        this.a = new BroadcastEffectService();
        this.b = commerceEffectService;
    }
}
