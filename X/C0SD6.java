package X;

import com.bytedance.ies.nleimage.jni.ResourceHandler;
import com.ss.android.ugc.aweme.editor.nle.NLEImageEditor;

/* renamed from: X.0SD6, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SD6 extends C0SD2 {
    public C0SD6() {
        C1G2S.LIZ.LIZ();
    }

    public final C0SD9 LIZ() {
        ResourceHandler resourceHandler = this.LJIIIZ;
        if (resourceHandler == null) {
            resourceHandler = new ResourceHandler();
        }
        return new NLEImageEditor(new C1IGL(resourceHandler), this.LJI, this.LJII);
    }
}
