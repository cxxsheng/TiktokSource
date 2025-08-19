package X;

import Y.AConsumerS119S0100000_32;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.interactivity.service.messagelist.IMessageListManager;
import com.bytedance.android.livesdk.interactivity.service.messagelist.MessageListScrollManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r8x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1581320r8x {
    public static final int LJI = C1621630sBy.LIZJ(8.0f);
    public final RecyclerView LIZ;
    public final C849740XEz LIZIZ;
    public final MessageListScrollManager LIZJ;
    public final C1472090oIm LIZLLL;
    public final CompositeDisposable LJ;
    public Disposable LJFF;

    public final void LIZJ() {
        MessageListScrollManager messageListScrollManager = this.LIZJ;
        Disposable disposable = messageListScrollManager.LJIIJ;
        if (disposable != null) {
            disposable.dispose();
        }
        messageListScrollManager.LJIIJ = null;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(messageListScrollManager.LIZIZ, null);
        messageListScrollManager.LJIILIIL = true;
        messageListScrollManager.LJFF = false;
        messageListScrollManager.LIZ.setOnFlingListener(null);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(messageListScrollManager.LIZ, null);
        messageListScrollManager.LIZ.removeOnScrollListener(messageListScrollManager.LJII);
        this.LJ.dispose();
        this.LIZIZ.a = new ArrayList();
        this.LIZ.removeItemDecoration(this.LIZLLL);
    }

    public final void LIZ(final IMessageListManager manager) {
        int lastIndex;
        C1580340r7N c1580340r7N;
        int top;
        InterfaceC1579480r5z config;
        C1579620r6D c1579620r6DLIZJ;
        InterfaceC1579480r5z config2;
        C1579620r6D c1579620r6DLIZJ2;
        Intrinsics.checkNotNullParameter(manager, "manager");
        Disposable disposable = this.LJFF;
        if (disposable != null) {
            this.LJ.remove(disposable);
        }
        MessageListScrollManager messageListScrollManager = this.LIZJ;
        int i = 0;
        if (messageListScrollManager.LJIIJJI != null) {
            int iFindFirstVisibleItemPosition = messageListScrollManager.LJI.findFirstVisibleItemPosition();
            View viewFindViewByPosition = messageListScrollManager.LJI.findViewByPosition(iFindFirstVisibleItemPosition);
            if (viewFindViewByPosition != null) {
                top = viewFindViewByPosition.getTop();
            } else {
                top = 0;
            }
            IMessageListManager iMessageListManager = messageListScrollManager.LJIIJJI;
            if (iMessageListManager != null && (config2 = iMessageListManager.getConfig()) != null && (c1579620r6DLIZJ2 = config2.LIZJ()) != null) {
                c1579620r6DLIZJ2.LJI = true;
            }
            C1580340r7N c1580340r7N2 = new C1580340r7N(0);
            c1580340r7N2.LIZ = iFindFirstVisibleItemPosition;
            c1580340r7N2.LIZIZ = top;
            c1580340r7N2.LIZJ = messageListScrollManager.LJ;
            c1580340r7N2.LIZLLL = messageListScrollManager.LJFF;
            IMessageListManager iMessageListManager2 = messageListScrollManager.LJIIJJI;
            if (iMessageListManager2 != null && (config = iMessageListManager2.getConfig()) != null && (c1579620r6DLIZJ = config.LIZJ()) != null) {
                c1579620r6DLIZJ.LJ = c1580340r7N2;
            }
        }
        this.LIZIZ.a = manager.getMessageList();
        this.LIZIZ.notifyDataSetChanged();
        final MessageListScrollManager messageListScrollManager2 = this.LIZJ;
        messageListScrollManager2.getClass();
        messageListScrollManager2.LJIIJJI = manager;
        messageListScrollManager2.LJ(MessageListScrollManager.ScrollState.Focus);
        Disposable disposable2 = messageListScrollManager2.LJIIJ;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        C1579620r6D c1579620r6DLIZJ3 = manager.getConfig().LIZJ();
        if (c1579620r6DLIZJ3 != null && (c1580340r7N = c1579620r6DLIZJ3.LJ) != null) {
            messageListScrollManager2.LJI.scrollToPositionWithOffset(c1580340r7N.LIZ, c1580340r7N.LIZIZ);
            messageListScrollManager2.LIZJ(c1580340r7N.LIZJ);
            messageListScrollManager2.LJFF = c1580340r7N.LIZLLL;
        } else {
            AFLambdaS390S0000000_32 condition = AFLambdaS390S0000000_32.get$arr$(298);
            List<InterfaceC1579640r6F> list = manager.getMessageList();
            Intrinsics.checkNotNullParameter(list, "list");
            Intrinsics.checkNotNullParameter(condition, "condition");
            int size = list.size();
            while (true) {
                lastIndex = -1;
                if (i < size) {
                    if (((Boolean) condition.invoke(list.get(i))).booleanValue()) {
                        lastIndex = i - 1;
                        break;
                    }
                    i++;
                } else if (!list.isEmpty()) {
                    lastIndex = CollectionsKt__CollectionsKt.getLastIndex(list);
                }
            }
            messageListScrollManager2.LIZJ(lastIndex);
            MainThreadPostUtils.LIZIZ(new Runnable() { // from class: X.0r8z
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    MessageListScrollManager messageListScrollManager3 = messageListScrollManager2;
                    messageListScrollManager3.LJI.scrollToPosition(messageListScrollManager3.LJ);
                }
            });
        }
        MainThreadPostUtils.LIZIZ(new Runnable() { // from class: com.bytedance.android.livesdk.interactivity.service.messagelist.MessageListScrollManager$bind$3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Disposable disposableSubscribe;
                PublishSubject publishSubjectLIZ;
                messageListScrollManager2.LIZLLL(manager.LIZJ());
                MessageListScrollManager messageListScrollManager3 = messageListScrollManager2;
                IMessageListManager iMessageListManager3 = messageListScrollManager3.LJIIJJI;
                if (iMessageListManager3 != null && (publishSubjectLIZ = iMessageListManager3.LIZ()) != null) {
                    disposableSubscribe = publishSubjectLIZ.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(messageListScrollManager2, 904), 403));
                } else {
                    disposableSubscribe = null;
                }
                messageListScrollManager3.LJIIJ = disposableSubscribe;
            }
        });
        Disposable disposableSubscribe = manager.LIZIZ().subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 905), 404));
        RxUtilKt.LIZIZ(disposableSubscribe, this.LJ);
        this.LJFF = disposableSubscribe;
    }

    public final <T> void LIZIZ(Class<? extends T> clazz, C0XF0<T, ?> binder) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(binder, "binder");
        this.LIZIZ.LLLLJI(clazz, binder);
    }

    public C1581320r8x(RecyclerView recyclerView, View hintLayout, TextView hintTextView, int i, float f) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(hintLayout, "hintLayout");
        Intrinsics.checkNotNullParameter(hintTextView, "hintTextView");
        this.LIZ = recyclerView;
        this.LJ = new CompositeDisposable();
        C849740XEz c849740XEz = new C849740XEz();
        this.LIZIZ = c849740XEz;
        C1472090oIm c1472090oIm = new C1472090oIm(1, i, true);
        this.LIZLLL = c1472090oIm;
        this.LIZJ = new MessageListScrollManager(recyclerView, hintLayout, hintTextView, f);
        recyclerView.setItemViewCacheSize(4);
        recyclerView.addItemDecoration(c1472090oIm);
        recyclerView.setAdapter(c849740XEz);
    }
}
