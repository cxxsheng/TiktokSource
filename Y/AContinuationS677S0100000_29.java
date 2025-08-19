package Y;

import X.C1358820lM5;
import X.C1371880lh9;
import X.C1371890lhA;
import X.C1377430lq6;
import X.C1377570lqK;
import X.C1377680lqV;
import X.C1383800m0N;
import X.C1383820m0P;
import X.C1384470m1S;
import X.C1385020m2L;
import X.C1850270y8k;
import X.C1865790yXm;
import X.C2080007yd;
import X.C559490LqC;
import X.InterfaceC1406810mbU;
import X.InterfaceC1659530tB6;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.hardware.Hardware;
import com.im.infra.utils.ImFrescoUtils;
import com.ss.android.ugc.aweme.discover.model.SearchTextCopyResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.SearchTextCopyItem;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.im.sdk.chat.skylightinteractive.SkylightInteractiveFragment;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.music.new_model.AVMusicWaveBean;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.RecognitionStage;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;

/* loaded from: classes24.dex */
public class AContinuationS677S0100000_29 implements Continuation {
    public final int $t;
    public Object l0;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            case 2:
                return then$2(this, task);
            case 3:
                return then$3(this, task);
            case 4:
                return then$4(this, task);
            case 5:
                return then$5(this, task);
            case 6:
                return then$6(this, task);
            case 7:
                return then$7(this, task);
            case 8:
                return then$8(this, task);
            case 9:
                return then$9(this, task);
            default:
                return null;
        }
    }

    public AContinuationS677S0100000_29(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object then$1(AContinuationS677S0100000_29 aContinuationS677S0100000_29, Task task) {
        if (task.getResult() != null) {
            ((C1377430lq6) aContinuationS677S0100000_29.l0).g.setValue(task.getResult());
        }
        return Unit.INSTANCE;
    }

    public static final Object then$2(AContinuationS677S0100000_29 aContinuationS677S0100000_29, Task task) {
        ((C1377430lq6) aContinuationS677S0100000_29.l0).c.setValue(new Object());
        return Unit.INSTANCE;
    }

    public static final Object then$7(AContinuationS677S0100000_29 aContinuationS677S0100000_29, Task task) {
        InterfaceC1406810mbU interfaceC1406810mbU = (InterfaceC1406810mbU) aContinuationS677S0100000_29.l0;
        if (interfaceC1406810mbU != null) {
            if (task == null) {
                interfaceC1406810mbU.LIZ(null);
            } else {
                interfaceC1406810mbU.LIZ((AVMusicWaveBean) task.getResult());
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object then$8(AContinuationS677S0100000_29 aContinuationS677S0100000_29, Task task) {
        FeedPlayerContext feedPlayerContext;
        Aweme first;
        InterfaceC1659530tB6 interfaceC1659530tB6 = ((C1358820lM5) aContinuationS677S0100000_29.l0).b.mFeedContext;
        if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
            Pair<? extends Aweme, Integer> pair = ((C1358820lM5) aContinuationS677S0100000_29.l0).e;
            if (pair != null) {
                first = pair.getFirst();
            } else {
                first = null;
            }
            feedPlayerContext.LJJIJIL(first, false);
        }
        return Unit.INSTANCE;
    }

    public static final Object then$9(AContinuationS677S0100000_29 aContinuationS677S0100000_29, Task task) {
        FeedPlayerContext feedPlayerContext;
        Aweme first;
        InterfaceC1659530tB6 interfaceC1659530tB6 = ((C1358820lM5) aContinuationS677S0100000_29.l0).b.mFeedContext;
        if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
            Pair<? extends Aweme, Integer> pair = ((C1358820lM5) aContinuationS677S0100000_29.l0).e;
            if (pair != null) {
                first = pair.getFirst();
            } else {
                first = null;
            }
            feedPlayerContext.LJJIL(first);
        }
        return Unit.INSTANCE;
    }

    public static final Object then$0(AContinuationS677S0100000_29 aContinuationS677S0100000_29, Task task) {
        List<SearchTextCopyItem> listLIZ;
        if (task.isCompleted()) {
            SearchTextCopyResponse searchTextCopyResponse = (SearchTextCopyResponse) task.getResult();
            if (searchTextCopyResponse != null && (listLIZ = searchTextCopyResponse.LIZ()) != null && !listLIZ.isEmpty()) {
                C1384470m1S c1384470m1S = (C1384470m1S) aContinuationS677S0100000_29.l0;
                c1384470m1S.LJIILIIL = listLIZ;
                c1384470m1S.LJI();
            } else {
                ((C1384470m1S) aContinuationS677S0100000_29.l0).LJFF();
            }
        } else if (task.isFaulted()) {
            ((C1384470m1S) aContinuationS677S0100000_29.l0).LJFF();
        } else {
            ((C1384470m1S) aContinuationS677S0100000_29.l0).LJFF();
        }
        return Unit.INSTANCE;
    }

    public static final Object then$4(AContinuationS677S0100000_29 aContinuationS677S0100000_29, Task task) {
        int i = 1;
        if (!task.isCancelled() && !task.isFaulted()) {
            ((C1385020m2L) aContinuationS677S0100000_29.l0).i.a = (List) task.getResult();
            C1383820m0P c1383820m0P = ((C1385020m2L) aContinuationS677S0100000_29.l0).i;
            c1383820m0P.b = null;
            c1383820m0P.notifyDataSetChanged();
            C1385020m2L c1385020m2L = (C1385020m2L) aContinuationS677S0100000_29.l0;
            if (c1385020m2L.i.getItemCount() != 0) {
                i = -1;
            }
            c1385020m2L.LJFF(Integer.valueOf(i));
            return null;
        }
        ((C1385020m2L) aContinuationS677S0100000_29.l0).LIZLLL(1);
        return null;
    }

    public static final Object then$5(AContinuationS677S0100000_29 aContinuationS677S0100000_29, Task task) {
        int i = 1;
        if (!task.isCancelled() && !task.isFaulted() && !CreativeLoginDSLKt.LJIIIIZZ()) {
            if (TextUtils.isEmpty(((C1385020m2L) aContinuationS677S0100000_29.l0).i.c)) {
                C1383800m0N c1383800m0N = ((C1385020m2L) aContinuationS677S0100000_29.l0).h;
                C2080007yd c2080007yd = (C2080007yd) task.getResult();
                c1383800m0N.c = c2080007yd;
                if (c2080007yd != null) {
                    c1383800m0N.b = c2080007yd.LJFF;
                }
                ((C1385020m2L) aContinuationS677S0100000_29.l0).h.notifyDataSetChanged();
                ((C1385020m2L) aContinuationS677S0100000_29.l0).e.scrollToPosition(0);
                C1385020m2L c1385020m2L = (C1385020m2L) aContinuationS677S0100000_29.l0;
                if (c1385020m2L.h.getItemCount() != 0) {
                    i = -1;
                }
                c1385020m2L.LJ(i);
                return null;
            }
            return null;
        }
        ((C1385020m2L) aContinuationS677S0100000_29.l0).LIZLLL(1);
        return null;
    }

    public static final Object then$6(AContinuationS677S0100000_29 aContinuationS677S0100000_29, Task task) {
        if (task.isCancelled()) {
            CancellableContinuation cancellableContinuation = (CancellableContinuation) aContinuationS677S0100000_29.l0;
            C1371880lh9 c1371880lh9 = new C1371880lh9(RecognitionStage.SUBTITLE_RECOGNITION, new CancellationException("Task was cancelled"));
            Result.m1866constructorimpl(c1371880lh9);
            cancellableContinuation.resumeWith(c1371880lh9);
        } else if (task.isFaulted()) {
            CancellableContinuation cancellableContinuation2 = (CancellableContinuation) aContinuationS677S0100000_29.l0;
            Exception error = task.getError();
            if (error == null) {
                error = new Exception("Unknown error");
            }
            C1371880lh9 c1371880lh92 = new C1371880lh9(RecognitionStage.SUBTITLE_RECOGNITION, error);
            Result.m1866constructorimpl(c1371880lh92);
            cancellableContinuation2.resumeWith(c1371880lh92);
        } else {
            CancellableContinuation cancellableContinuation3 = (CancellableContinuation) aContinuationS677S0100000_29.l0;
            C1371890lhA c1371890lhA = new C1371890lhA(task.getResult());
            Result.m1866constructorimpl(c1371890lhA);
            cancellableContinuation3.resumeWith(c1371890lhA);
        }
        return Unit.INSTANCE;
    }

    public static final Object then$3(AContinuationS677S0100000_29 aContinuationS677S0100000_29, Task task) {
        String str;
        List<C1377570lqK> list = (List) task.getResult();
        if (list != null && !list.isEmpty()) {
            AhaUtil.Companion.getClass();
            Hardware.LIZ.vibrate().getClass();
            C559490LqC.LIZIZ(25L);
            ((C1850270y8k) aContinuationS677S0100000_29.l0).getClass();
            for (C1377570lqK c1377570lqK : list) {
                if (C1865790yXm.LJIILJJIL() && IMExtensionsKt.isNonNullOrEmpty(c1377570lqK.LIZIZ)) {
                    str = c1377570lqK.LIZIZ;
                } else {
                    str = c1377570lqK.LIZ;
                }
                ImFrescoUtils.INSTANCE.getClass();
                ImFrescoUtils.LJFF(str, "QuickInteractiveViewHolder");
            }
            C1377680lqV c1377680lqV = SkylightInteractiveFragment.Companion;
            Context context = ((C1850270y8k) aContinuationS677S0100000_29.l0).itemView.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            FragmentActivity activity = (FragmentActivity) context;
            C1850270y8k c1850270y8k = (C1850270y8k) aContinuationS677S0100000_29.l0;
            Map transparentMobExtra = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("is_online", String.valueOf(c1850270y8k.r2())));
            c1377680lqV.getClass();
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(transparentMobExtra, "transparentMobExtra");
            FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("quick_interactive");
            if (!(fragmentFindFragmentByTag instanceof SkylightInteractiveFragment) || fragmentFindFragmentByTag == null) {
                fragmentFindFragmentByTag = new SkylightInteractiveFragment(c1850270y8k, transparentMobExtra);
            }
            if (!fragmentFindFragmentByTag.isAdded()) {
                FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
                fragmentTransactionBeginTransaction.add(fragmentFindFragmentByTag, "quick_interactive");
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
        } else {
            C1850270y8k c1850270y8k2 = (C1850270y8k) aContinuationS677S0100000_29.l0;
            View itemView = c1850270y8k2.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            super/*com.ss.android.ugc.aweme.im.sdk.relations.viewholder.BaseUserViewHolder*/.z2(itemView);
        }
        return Unit.INSTANCE;
    }
}
