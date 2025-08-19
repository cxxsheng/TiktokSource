package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.livesdk.ktvapi.config.ScrollLyricConfigV2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pib, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC656700Pib extends RecyclerView.ViewHolder {
    public final ScrollLyricConfigV2 a;

    public abstract void h2(C652880PcR c652880PcR, int i);

    public abstract void i2();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC656700Pib(View itemView, ScrollLyricConfigV2 config) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = config;
    }
}
