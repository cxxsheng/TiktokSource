package X;

import android.content.Context;
import android.content.res.Resources;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.android.editor.components.album.data.model.LocalMediaCategory;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ASs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public class C2183991ASs {
    public final List<AbstractC2184041ASx> LIZ;

    public List<AbstractC2184041ASx> LIZ() {
        return this.LIZ;
    }

    public C2183991ASs(Context context) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        String name = context.getResources().getString(R.string.__res_0x7f115430);
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new LocalMediaCategory[]{new LocalMediaCategory(LocalMediaCategory.Type.ALL, name), C2183981ASr.LIZIZ(context), C2183981ASr.LIZ(context)});
    }
}
