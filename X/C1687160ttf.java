package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2DisplayListener;
import com.ss.android.ugc.aweme.o.oplayer.modules.container.DVideoContainerModule;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ttf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1687160ttf extends C2ItemViewHolder {
    public final Fragment h;
    public final C0M4N i;
    public int j;
    public InterfaceC1700550uFG k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1687160ttf(View itemView, Fragment fragment, C0M4N c0m4n, IC2DisplayListener mDisplayListener) {
        super(itemView, mDisplayListener);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(mDisplayListener, "mDisplayListener");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.h = fragment;
        this.i = c0m4n;
        QUIManager qUIManager = new QUIManager();
        DVideoContainerModule dVideoContainerModuleLIZ = C1684950tq6.LIZ(c0m4n, itemView);
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        qUIManager.init(dVideoContainerModuleLIZ, context, fragment);
    }
}
