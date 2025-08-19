package X;

import android.view.View;
import android.widget.AdapterView;
import com.bytedance.android.bst.api.BstSDK;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WCy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C823730WCy extends C822130W6u<AdapterView.OnItemClickListener> implements AdapterView.OnItemClickListener {
    public C823730WCy(AdapterView.OnItemClickListener onItemClickListener) {
        super(onItemClickListener);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        AdapterView.OnItemClickListener onItemClickListener = (AdapterView.OnItemClickListener) this.a;
        if (onItemClickListener != null) {
            onItemClickListener.onItemClick(adapterView, view, i, j);
            InterfaceC823740WCz clickCatchGlue = BstSDK.LIZIZ().getClickCatchGlue();
            if (adapterView == null) {
                Intrinsics.throwNpe();
            }
            if (view == null) {
                Intrinsics.throwNpe();
            }
            clickCatchGlue.onItemClick();
        }
    }
}
