package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.InfiniAdvanceEditorComponentV2;
import com.ss.ugc.android.editor.core.NLEEditorContext;

/* renamed from: X.0SM4, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SM4 implements C0SMF {
    public long LIZ;
    public final /* synthetic */ InfiniAdvanceEditorComponentV2 LIZIZ;

    @Override // X.C0SMF
    public final void LIZIZ() {
        InterfaceC723030SHq player;
        NLEEditorContext nLEEditorContextE0 = this.LIZIZ.E0();
        if (nLEEditorContextE0 != null && (player = nLEEditorContextE0.getPlayer()) != null) {
            player.LJIIIZ(C724850SOq.LIZJ(this.LIZ));
        }
    }

    @Override // X.C0SMF
    public final String LJLL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniAdvanceEditorComponentV2.LegacyAdvActionListener");
        sb.append('(');
        sb.append(hashCode());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.C0SMF
    public final void LIZ() {
        long jLJ;
        InterfaceC723030SHq player;
        NLEEditorContext nLEEditorContextE0 = this.LIZIZ.E0();
        if (nLEEditorContextE0 != null && (player = nLEEditorContextE0.getPlayer()) != null) {
            if (player.isPlaying()) {
                player.pause();
            }
            jLJ = player.LJ();
        } else {
            jLJ = 0;
        }
        this.LIZ = jLJ;
    }

    public C0SM4(InfiniAdvanceEditorComponentV2 infiniAdvanceEditorComponentV2) {
        this.LIZIZ = infiniAdvanceEditorComponentV2;
    }
}
