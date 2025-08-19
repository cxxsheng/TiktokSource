package X;

import com.bytedance.ies.nle.editor_jni.INLEMediaSession;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.mediapublic.nlesession.NLEMediaSessionPublic;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RqH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C712420RqH {
    public final NLEEditor LIZ;
    public final INLEMediaSession LIZIZ;
    public final LinkedList<AbstractC712450RqK> LIZJ;
    public boolean LIZLLL;

    public final synchronized void LIZ() {
        if (this.LIZLLL) {
            return;
        }
        this.LIZLLL = true;
        this.LIZJ.clear();
    }

    public final synchronized void LIZIZ() {
        if (!this.LIZLLL) {
            return;
        }
        System.currentTimeMillis();
        this.LIZ.LIZJ();
        System.currentTimeMillis();
        Iterator<AbstractC712450RqK> it = this.LIZJ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            AbstractC712450RqK next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            next.LIZ(this.LIZIZ);
        }
        System.currentTimeMillis();
        this.LIZJ.clear();
        this.LIZLLL = false;
    }

    public C712420RqH(NLEMediaSessionPublic nleSession, C712520RqR editor) {
        Intrinsics.checkNotNullParameter(editor, "editor");
        Intrinsics.checkNotNullParameter(nleSession, "nleSession");
        this.LIZ = editor;
        this.LIZIZ = nleSession;
        this.LIZJ = new LinkedList<>();
    }
}
