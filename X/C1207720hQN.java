package X;

import android.content.res.Resources;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.BaseMarkdownStyleConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hQN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1207720hQN extends C2300151Etu {
    public static final C1207720hQN LJ = new C1207720hQN();

    public C1207720hQN() {
        super(new C1IMM(new BaseMarkdownStyleConfig() { // from class: X.0hQO
            @Override // com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.BaseMarkdownStyleConfig
            public final boolean LJIILJJIL() {
                return C867790XuI.LIZ();
            }

            @Override // com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.BaseMarkdownStyleConfig
            public final int LJII(Resources resources) {
                Intrinsics.checkNotNullParameter(resources, "resources");
                return resources.getDimensionPixelSize(R.dimen.__res_0x7f0709e7) * 2;
            }
        }));
    }
}
