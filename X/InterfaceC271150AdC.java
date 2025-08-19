package X;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0AdC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public interface InterfaceC271150AdC {
    void Ad(MusicPanel musicPanel, Function1<Object, Unit> function1, Function1<? super Throwable, Unit> function12);

    C269660Aan Fd();

    void Id(MusicPanel musicPanel, Function1<? super C12M5<Object>, Unit> function1, Function1<? super Throwable, Unit> function12);

    int LJJJJI();

    void pb(C04YE<Boolean> c04ye);

    C269580Aaf qb();

    List<C269570Aae> rb();

    void sb(IBaseUser iBaseUser, C04YE c04ye);

    void tb(LifecycleOwner lifecycleOwner, Observer<List<C269570Aae>> observer);

    void ub();

    void vb(LifecycleOwner lifecycleOwner, Observer<C269660Aan> observer);
}
