package X;

import com.google.android.material.appbar.AppBarLayout;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dsP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1071340dsP implements AppBarLayout.OnOffsetChangedListener {
    public final /* synthetic */ Function2 a;

    public C1071340dsP(Function2 function) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.a = function;
    }

    @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
    public final /* synthetic */ void onOffsetChanged(AppBarLayout appBarLayout, int i) {
        this.a.invoke(appBarLayout, Integer.valueOf(i));
    }
}
