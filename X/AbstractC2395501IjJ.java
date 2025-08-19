package X;

import com.bytedance.ies.nle.editor_jni.INLEMediaSession;
import com.bytedance.ies.nle.editor_jni.INLEMediaSessionDataSourceAdapter;
import com.bytedance.ies.nle.editor_jni.INLEMultiEditorDataSourceAdapter;
import com.bytedance.ies.nle.editor_jni.INLEMultiEditorMediaSession;
import com.bytedance.ies.nle.editor_jni.INLEPlayer;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IjJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public abstract class AbstractC2395501IjJ extends INLEMultiEditorDataSourceAdapter {
    public final INLEMediaSessionDataSourceAdapter LIZIZ;
    public final INLEMultiEditorMediaSession LIZJ;

    public abstract NLEEditor LIZJ(int i);

    public abstract NLEModel LIZLLL(int i);

    @Override // com.bytedance.ies.nle.editor_jni.INLEMultiEditorDataSourceAdapter
    public final int LIZIZ() {
        return this.LIZIZ.LIZLLL();
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMultiEditorDataSourceAdapter
    public final INLEPlayer LIZ(int i) {
        INLEMediaSession iNLEMediaSessionLJIIIZ = this.LIZJ.LJIIIZ(i);
        if (iNLEMediaSessionLJIIIZ != null) {
            return iNLEMediaSessionLJIIIZ.LJIIIIZZ();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("invalid pos: ");
        sb.append(i);
        sb.append(", session runtimeapi is null!");
        throw new RuntimeException(StringBuilderCache.release(sb));
    }

    public AbstractC2395501IjJ(INLEMediaSessionDataSourceAdapter mediaSessionAdapter, INLEMultiEditorMediaSession session) {
        Intrinsics.checkNotNullParameter(mediaSessionAdapter, "mediaSessionAdapter");
        Intrinsics.checkNotNullParameter(session, "session");
        this.LIZIZ = mediaSessionAdapter;
        this.LIZJ = session;
    }
}
