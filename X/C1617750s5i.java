package X;

import android.graphics.Bitmap;
import android.view.View;
import com.bytedance.android.live.base.model.ImageModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s5i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1617750s5i {
    public final ImageModel LIZ;
    public final Function2<View, Bitmap, Unit> LIZIZ;
    public Bitmap LIZJ;

    public C1617750s5i() {
        throw null;
    }

    public C1617750s5i(ImageModel imageModel, Function2 loadedAction) {
        Intrinsics.checkNotNullParameter(imageModel, "imageModel");
        Intrinsics.checkNotNullParameter(loadedAction, "loadedAction");
        this.LIZ = imageModel;
        this.LIZIZ = loadedAction;
        this.LIZJ = null;
    }
}
