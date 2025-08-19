package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import com.ss.android.ugc.aweme.detail.ultra.DetailFeedScene;
import com.ss.android.ugc.aweme.detail.ultra.component.arch.context.PageStateContextComponent;
import com.ss.android.ugc.aweme.detail.ultra.component.arch.context.RepositoryComponent;
import com.ss.android.ugc.aweme.detail.ultra.component.arch.context.ViewContextComponent;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KClass;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Job;

/* renamed from: X.0LaC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public interface InterfaceC549570LaC extends IDispatcher, InterfaceC551800Ldn {
    RepositoryComponent Fu0();

    PageStateContextComponent Iw();

    FeedParam LJJIL();

    LifecycleCoroutineScope LLJIJIL();

    <T extends C0LOB> T LZ(KClass<T> kClass);

    C546190LNm R90();

    <T extends C0LOB> T XR0(KClass<T> kClass);

    FragmentActivity getActivity();

    List<C0LOB> getComponents();

    C551150Lck getConfig();

    Fragment getFragment();

    DetailFeedScene getScene();

    ViewContextComponent kV();

    <I extends InterfaceC534800KrT> Job y80(KClass<I> kClass, CoroutineDispatcher coroutineDispatcher, Function1<? super I, Unit> function1);
}
