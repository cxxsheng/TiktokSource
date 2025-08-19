package X;

import android.content.res.Resources;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.BaseMarkdownStyleConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hQK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1207690hQK extends C2300151Etu {
    public static final C1207690hQK LJ = new C1207690hQK();

    public C1207690hQK() {
        super(new C1IMM(new BaseMarkdownStyleConfig() { // from class: X.0hQL
            @Override // com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.BaseMarkdownStyleConfig
            public final int LJII(Resources resources) throws Resources.NotFoundException {
                int dimensionPixelSize;
                Intrinsics.checkNotNullParameter(resources, "resources");
                boolean z = C942103fU.LIZ;
                if (C942103fU.LIZ) {
                    dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.__res_0x7f0709e7);
                } else {
                    dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.__res_0x7f0709e6);
                }
                return dimensionPixelSize * 2;
            }
        }));
    }
}
