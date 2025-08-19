package X;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.services.publish.AnchorTransData;
import com.ss.android.ugc.aweme.services.publish.ExtensionMisc;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16ZU, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16ZU extends AbstractC20837916Zi {
    public final AnchorTransData LIZ;
    public final UrlModel LIZIZ;
    public final ExtensionMisc LIZJ;
    public final Function1<AnchorTransData, Unit> LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    public C16ZU(AnchorTransData anchorTransData, UrlModel urlModel, ExtensionMisc extensionMisc, Function1<? super AnchorTransData, Unit> onClicked) {
        Intrinsics.checkNotNullParameter(anchorTransData, "anchorTransData");
        Intrinsics.checkNotNullParameter(onClicked, "onClicked");
        this.LIZ = anchorTransData;
        this.LIZIZ = urlModel;
        this.LIZJ = extensionMisc;
        this.LIZLLL = onClicked;
    }
}
