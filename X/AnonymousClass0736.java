package X;

import android.content.Context;
import com.bytedance.android.livesdk.chatroom.vs_base.player.ReplayPlayerScene;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.videoshop.entity.PlayEntity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0736, reason: invalid class name */
/* loaded from: classes34.dex */
public final class AnonymousClass0736 extends AnonymousClass0737 {
    public final ReplayPlayerScene LJIIIZ;
    public PlayEntity LJIIJ;
    public boolean LJIIJJI;

    @Override // X.InterfaceC18388071z
    public final boolean LJIIIIZZ() {
        return this.LJIIJJI;
    }

    @Override // X.InterfaceC18388071z
    public final PlayEntity getPlayEntity() {
        return this.LJIIJ;
    }

    @Override // X.InterfaceC18388071z
    public final ReplayPlayerScene getScene() {
        return this.LJIIIZ;
    }

    @Override // X.InterfaceC18388071z
    public final void release() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("release, episode_id = ");
        sb.append(this.LIZIZ.id());
        sb.append(" ,scene = ");
        sb.append(this.LJIIIZ.getDesc());
        sb.append(" hashCode = ");
        sb.append(hashCode());
        sb.append('}');
        C072C.LIZ(StringBuilderCache.release(sb));
        this.LIZJ.unregisterVideoPlayListener(this.LJFF);
        this.LIZLLL.clear();
        this.LIZJ.release();
        new PlayEntity();
        this.LJIIIIZZ = true;
        C18372071j.LIZIZ.remove(Long.valueOf(this.LIZIZ.id()));
        this.LJI = false;
        this.LJII = false;
        this.LJIIJ = new PlayEntity();
        this.LJIIJJI = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x013c A[EDGE_INSN: B:92:0x013c->B:74:0x013c BREAK  A[LOOP:1: B:68:0x0124->B:89:0x01dd]] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0151 A[EDGE_INSN: B:96:0x0151->B:79:0x0151 BREAK  A[LOOP:2: B:75:0x0142->B:88:0x01d9], SYNTHETIC] */
    @Override // X.InterfaceC18388071z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ() {
        /*
            Method dump skipped, instructions count: 481
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AnonymousClass0736.LJIIJ():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnonymousClass0736(Context context, AnonymousClass0726 playParams) {
        super(context, playParams);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(playParams, "playParams");
        this.LJIIIZ = ReplayPlayerScene.NORMAL;
        this.LJIIJ = new PlayEntity();
    }
}
