package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewmodel.MediaChooseViewModel2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Oq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1388105Oq extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int b = 0;
    public final MediaChooseViewModel2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1388105Oq(View itemView, MediaChooseViewModel2 viewModel) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.a = viewModel;
    }
}
