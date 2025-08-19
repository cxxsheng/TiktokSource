package X;

import android.view.ViewGroup;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nhC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1448790nhC implements Comparable<C1448790nhC> {
    public final IPreviewWidget a;
    public final ViewGroup b;
    public final String c;
    public int d;

    @Override // java.lang.Comparable
    public final int compareTo(C1448790nhC c1448790nhC) {
        C1448790nhC other = c1448790nhC;
        Intrinsics.checkNotNullParameter(other, "other");
        C1441520nVT.LIZIZ();
        return this.d - other.d;
    }

    public C1448790nhC(IPreviewWidget iPreviewWidget, ViewGroup container, String key) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(key, "key");
        this.a = iPreviewWidget;
        this.b = container;
        this.c = key;
        this.d = 99;
    }
}
