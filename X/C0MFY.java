package X;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MFY, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MFY extends AbstractC1081900e9R {
    @Override // X.AbstractC1081900e9R
    public final Pair<View, List<View>> i2() {
        return new Pair<>(null, CollectionsKt__CollectionsJVMKt.listOf(null));
    }

    @Override // X.AbstractC1081900e9R
    public final void h2(IMContact contact) {
        Context contextLIZJ;
        Intrinsics.checkNotNullParameter(contact, "contact");
        super.h2(contact);
        Activity activityLJ = C1740710vI2.LJ();
        if (activityLJ == null || (contextLIZJ = activityLJ.getBaseContext()) == null) {
            contextLIZJ = C1740710vI2.LIZJ();
        }
        Drawable drawable = ContextCompat.getDrawable(contextLIZJ, R.drawable.im_ic_create_group_share_favorite);
        if (drawable != null) {
            drawable.setAutoMirrored(true);
        }
        throw null;
    }
}
