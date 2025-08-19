package X;

import Y.ACListenerS16S0200000_2;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ewV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1112320ewV extends AbstractC1022410cbU {
    public final String LJJ;
    public final String LJJI;
    public final int LJJIFFI;
    public final int LJJII;
    public final View.OnClickListener LJJIII;
    public final boolean LJJIIJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1112320ewV(String tabId, String contentLeft, String contentRight, int i, int i2, ACListenerS16S0200000_2 aCListenerS16S0200000_2) {
        super(tabId, 0, null, null, 2097148);
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(contentLeft, "contentLeft");
        Intrinsics.checkNotNullParameter(contentRight, "contentRight");
        this.LJJ = contentLeft;
        this.LJJI = contentRight;
        this.LJJIFFI = i;
        this.LJJII = i2;
        this.LJJIII = aCListenerS16S0200000_2;
        this.LJJIIJ = true;
    }
}
