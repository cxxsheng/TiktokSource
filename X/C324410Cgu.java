package X;

import android.view.View;
import com.bytedance.android.ecom.arch.slice.ISlice;
import com.bytedance.android.ecom.arch.slice.SlcContext;
import com.bytedance.android.ecom.arch.slice.slices.SlcBaseViewHolder;

/* renamed from: X.0Cgu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C324410Cgu extends SlcBaseViewHolder<C324720ChP> {
    public final SlcContext b;
    public final View c;

    @Override // com.bytedance.android.ecom.arch.slice.slices.SlcBaseViewHolder
    public final SlcContext getSlcContext() {
        return this.b;
    }

    @Override // com.bytedance.android.ecom.arch.slice.slices.ISlcViewHolder
    public final View getSlcView() {
        return this.c;
    }

    @Override // com.bytedance.android.ecom.arch.slice.slices.SlcBaseViewHolder
    public final void onBindSlice(ISlice iSlice) {
        this.c.setVisibility(8);
    }

    public C324410Cgu(SlcContext slcContext) {
        View view = new View(slcContext.getContext());
        super(view);
        this.b = slcContext;
        this.c = view;
    }
}
