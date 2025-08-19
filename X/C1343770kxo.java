package X;

import android.content.Context;
import android.widget.ImageView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.util.IAnchorCreationGuideManagerService;
import com.ss.android.ugc.aweme.util.IAnchorCreationGuideManagerServiceKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kxo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1343770kxo implements IAnchorCreationGuideManagerService {
    public static final C1343770kxo LIZIZ = new C1343770kxo();
    public final /* synthetic */ IAnchorCreationGuideManagerService LIZ = (IAnchorCreationGuideManagerService) IAnchorCreationGuideManagerServiceKt.LIZ.getValue();

    @Override // com.ss.android.ugc.aweme.util.IAnchorCreationGuideManagerService
    public final void LIZ(String str, Aweme aweme, int i) {
        this.LIZ.LIZ(str, aweme, i);
    }

    @Override // com.ss.android.ugc.aweme.util.IAnchorCreationGuideManagerService
    public final boolean LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.util.IAnchorCreationGuideManagerService
    public final void LIZJ(Aweme aweme, String str) {
        this.LIZ.LIZJ(aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.util.IAnchorCreationGuideManagerService
    public final String LIZLLL(long j, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZ.LIZLLL(j, context);
    }

    @Override // com.ss.android.ugc.aweme.util.IAnchorCreationGuideManagerService
    public final String LJ(long j, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZ.LJ(j, context);
    }

    @Override // com.ss.android.ugc.aweme.util.IAnchorCreationGuideManagerService
    public final boolean LJFF() {
        return this.LIZ.LJFF();
    }

    @Override // com.ss.android.ugc.aweme.util.IAnchorCreationGuideManagerService
    public final void LJI(Aweme aweme, String str, InterfaceC818030VwE anchor) {
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        this.LIZ.LJI(aweme, str, anchor);
    }

    @Override // com.ss.android.ugc.aweme.util.IAnchorCreationGuideManagerService
    public final void LJII(String str) {
        this.LIZ.LJII(str);
    }

    @Override // com.ss.android.ugc.aweme.util.IAnchorCreationGuideManagerService
    public final void LJIIIIZZ(String str) {
        this.LIZ.LJIIIIZZ(str);
    }

    @Override // com.ss.android.ugc.aweme.util.IAnchorCreationGuideManagerService
    public final boolean LJIIIZ() {
        return this.LIZ.LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.util.IAnchorCreationGuideManagerService
    public final void LJIIJ(DmtTextView mTitleText, ImageView mDivider, DmtTextView mTagText, RemoteImageView mIconImage, String newText, UrlModel urlModel) {
        Intrinsics.checkNotNullParameter(mTitleText, "mTitleText");
        Intrinsics.checkNotNullParameter(mDivider, "mDivider");
        Intrinsics.checkNotNullParameter(mTagText, "mTagText");
        Intrinsics.checkNotNullParameter(mIconImage, "mIconImage");
        Intrinsics.checkNotNullParameter(newText, "newText");
        this.LIZ.LJIIJ(mTitleText, mDivider, mTagText, mIconImage, newText, urlModel);
    }

    @Override // com.ss.android.ugc.aweme.util.IAnchorCreationGuideManagerService
    public final boolean LJIIJJI() {
        return this.LIZ.LJIIJJI();
    }

    @Override // com.ss.android.ugc.aweme.util.IAnchorCreationGuideManagerService
    public final boolean LJIIL(String str) {
        return this.LIZ.LJIIL(str);
    }

    @Override // com.ss.android.ugc.aweme.util.IAnchorCreationGuideManagerService
    public final void LJIILIIL(InterfaceC818030VwE anchor) {
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        this.LIZ.LJIILIIL(anchor);
    }

    @Override // com.ss.android.ugc.aweme.util.IAnchorCreationGuideManagerService
    public final void LJIILJJIL(InterfaceC818030VwE anchor) {
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        this.LIZ.LJIILJJIL(anchor);
    }
}
