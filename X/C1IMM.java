package X;

import com.larus.business.markdown.api.depend.IMarkdownSettings;
import com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.AiMarkdownSettings;
import com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.BaseMarkdownStyleConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IMM, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IMM implements C1IMN {
    public final InterfaceC2299881EtT LIZ;
    public final AiMarkdownSettings LIZIZ;
    public final C2327351Fwg LIZJ;

    @Override // X.C1IMN
    public final InterfaceC2299881EtT LIZ() {
        return this.LIZ;
    }

    @Override // com.larus.business.markdown.api.depend.IMarkdownConfig
    public final IMarkdownSettings getMarkdownSettings() {
        return this.LIZIZ;
    }

    public C1IMM(BaseMarkdownStyleConfig markdownStyleConfig) {
        Intrinsics.checkNotNullParameter(markdownStyleConfig, "markdownStyleConfig");
        this.LIZ = markdownStyleConfig;
        this.LIZIZ = new AiMarkdownSettings();
        this.LIZJ = new C2327351Fwg();
    }
}
