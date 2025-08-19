package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.text.viewmodel.AiTextRenderState;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.text.viewmodel.AiTextTypeWriterState;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.stream.AiStreamTypingStateValue;
import java.util.List;

/* renamed from: X.0hRG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1208270hRG extends C1208770hS4 {
    public final C1184790gpO<List<C1205890hNQ>> a = new C1184790gpO<>();
    public final C1184790gpO<AiTextRenderState> b;
    public final C1184790gpO<AiStreamTypingStateValue> c;
    public final C1184790gpO<AiTextTypeWriterState> d;
    public final C1184790gpO<C1209730hTc> e;
    public final C1184790gpO<C1209580hTN> f;
    public final C1184790gpO<C1208570hRk> g;

    public C1208270hRG() {
        C1184790gpO<AiTextRenderState> c1184790gpO = new C1184790gpO<>();
        this.b = c1184790gpO;
        this.c = new C1184790gpO<>();
        this.d = new C1184790gpO<>();
        this.e = new C1184790gpO<>();
        this.f = new C1184790gpO<>();
        this.g = new C1184790gpO<>();
        c1184790gpO.setValue(AiTextRenderState.INIT);
    }

    public final void Yk1() {
        AiTextRenderState value = this.b.getValue();
        AiTextRenderState aiTextRenderState = AiTextRenderState.TYPING;
        if (value == aiTextRenderState) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AiTextComponentVM renderState ");
        sb.append(this.b.getValue());
        sb.append(" -> TYPING");
        C1200500hEj.LJII("AiTextCard", StringBuilderCache.release(sb));
        this.b.setValue(aiTextRenderState);
    }
}
