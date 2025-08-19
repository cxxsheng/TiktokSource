package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.c2page.common.C2Scene;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.C2FeedArguments;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.context.C2StateContextImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KClass;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Job;

/* renamed from: X.0ME3, reason: invalid class name */
/* loaded from: classes6.dex */
public interface C0ME3 extends IDispatcher, InterfaceC551800Ldn, LifecycleOwner {
    LifecycleCoroutineScope LLJIJIL();

    <Component extends C1B8J> Component N20(KClass<Component> kClass);

    <I extends InterfaceC534800KrT> Job WE0(KClass<I> kClass, LifecycleOwner lifecycleOwner, CoroutineDispatcher coroutineDispatcher, Function1<? super I, Unit> function1);

    <Component extends C1B8J> Component aU0(KClass<Component> kClass);

    C2FeedArguments getArguments();

    Context getContext();

    InterfaceC2203121B4h getDataContext();

    Fragment getFragment();

    C2Scene getScene();

    C552020Le9 getViewContext();

    C1B4T vl0();

    C2StateContextImpl y31();
}
