package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xX3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1826900xX3 extends RecyclerView.ViewHolder {
    public final EffectResourceStickerView a;
    public final /* synthetic */ C1826890xX2 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1826900xX3(C1826890xX2 c1826890xX2, View itemView, EffectResourceStickerView imageView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        this.b = c1826890xX2;
        this.a = imageView;
    }
}
