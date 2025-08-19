package X;

import android.content.Context;
import android.content.res.Resources;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.android.editor.components.album.data.model.LocalMediaCategory;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ASr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2183981ASr {
    public static LocalMediaCategory LIZ(Context context) throws Resources.NotFoundException {
        String name = context.getResources().getString(R.string.__res_0x7f115431);
        Intrinsics.checkNotNullParameter(name, "name");
        return new LocalMediaCategory(LocalMediaCategory.Type.IMAGE, name);
    }

    public static LocalMediaCategory LIZIZ(Context context) throws Resources.NotFoundException {
        String name = context.getResources().getString(R.string.__res_0x7f115432);
        Intrinsics.checkNotNullParameter(name, "name");
        return new LocalMediaCategory(LocalMediaCategory.Type.VIDEO, name);
    }
}
