package X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.aweme.im.platform.host.business.relation.wrapper.RPTypeStub;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0v4x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public interface InterfaceC1732600v4x extends C15EJ {
    boolean LJIIIZ(Aweme aweme);

    RPTypeStub LJIIL(Aweme aweme);

    Disposable LJIILL(Aweme aweme, Function1<? super C1732720v59, Unit> function1);

    C1732720v59 LJJII(Aweme aweme);

    Disposable LJJIIJ(Context context, LifecycleOwner lifecycleOwner, Aweme aweme, Boolean bool, String str);
}
