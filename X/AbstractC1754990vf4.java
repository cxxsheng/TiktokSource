package X;

import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.proto.SpeakPermissionMode;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ThreadProfileLogical$handleClick$1$1$onItemClick$1;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0vf4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public abstract class AbstractC1754990vf4 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final long LIZLLL(String str) {
        return C1754620veT.LJ(str);
    }

    public abstract Conversation LIZIZ();

    public abstract String LIZJ();

    public abstract void LJ(boolean z, IRequestListener<Conversation> iRequestListener);

    public abstract void LJFF(InterfaceC1710110uUg interfaceC1710110uUg);

    public abstract void LJI(String str);

    public abstract void LJII(SpeakPermissionMode speakPermissionMode, C399360FeV c399360FeV);

    public abstract void LJIIIIZZ(String str, String str2, IRequestListener iRequestListener);

    public abstract void LJIIIZ(List list, C399330FeS c399330FeS);

    public abstract void LJIIJ(List list, AbstractC1834280xix abstractC1834280xix);

    public abstract void LJIIJJI(boolean z, AbstractC1834280xix abstractC1834280xix);

    public abstract void LJIIL();

    public abstract void LJIILIIL(Conversation conversation);

    public abstract void LJIILJJIL(Map<String, String> map, IRequestListener<Conversation> iRequestListener);

    public abstract void LJIILL(String str, AbstractC1834280xix abstractC1834280xix);

    public abstract void LJIILLIIL(Map<String, String> map, IRequestListener<Conversation> iRequestListener);

    public abstract void LJIIZILJ(boolean z, ThreadProfileLogical$handleClick$1$1$onItemClick$1 threadProfileLogical$handleClick$1$1$onItemClick$1);
}
