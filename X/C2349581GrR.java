package X;

import com.bytedance.ies.xelement.audiott.bean.XAudioSrc;
import com.bytedance.ies.xelement.audiott.transform.ITransformer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.1GrR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public class C2349581GrR implements ITransformer<XAudioSrc, C2349571GrQ> {
    @Override // com.bytedance.ies.xelement.audiott.transform.ITransformer
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public void LIZ(XAudioSrc xAudioSrc, Function1<? super C2349571GrQ, Unit> function1) {
        C2349571GrQ c2349571GrQ;
        if (xAudioSrc == null) {
            c2349571GrQ = null;
        } else {
            c2349571GrQ = new C2349571GrQ(xAudioSrc.getPlayUrl(), null, null, null, xAudioSrc.getPlayModel(), 14);
        }
        if (function1 != null) {
            function1.invoke(c2349571GrQ);
        }
    }
}
