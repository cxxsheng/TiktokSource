package X;

import X.InterfaceC1061360dcJ;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.arch.panel.BasePanel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dSu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1055530dSu<CONTEXT extends InterfaceC1061360dcJ> extends BasePanel<CONTEXT> {
    public abstract View onCreateView(Context context, LayoutInflater layoutInflater, ViewGroup viewGroup);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1055530dSu(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }
}
