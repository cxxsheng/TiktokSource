package X;

import Y.ASListenerS8S0100000_15;
import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.liveinteract.voicechat.subtitle.SubtitleRecyclerView;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0Q9F, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q9F {
    public static final int LJIIIIZZ = C0Q6X.LIZIZ().getSubtitleAnimDuration();
    public static final int LJIIIZ = C0Q6X.LIZIZ().getSubtitleAnimDuration();
    public static final int LJIIJ = UtilityKotlinExtentionsKt.LJIIJ(18);
    public final IRoom LIZ;
    public final SubtitleRecyclerView LIZIZ;
    public final TextView LIZJ;
    public LinearLayoutManager LIZLLL;
    public C0Q9H LJ;
    public final C0Q9R<Boolean> LJFF;
    public final C0Q9R<Boolean> LJI;
    public final C0Q9L LJII;

    public final void LIZ() {
        QmiHandler.removeCallbacksAndMessages2(this.LJII, null);
        C0Q9H c0q9h = this.LJ;
        if (c0q9h != null) {
            QmiHandler.removeCallbacksAndMessages2(c0q9h.c, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LIZIZ() {
        /*
            r8 = this;
            int r4 = X.C0Q9F.LJIIJ
            androidx.recyclerview.widget.LinearLayoutManager r1 = r8.LIZLLL
            com.bytedance.android.live.liveinteract.voicechat.subtitle.SubtitleRecyclerView r6 = r8.LIZIZ
            X.0Q9H r7 = r8.LJ
            java.lang.String r3 = "hjl-test"
            if (r1 == 0) goto L51
            if (r6 == 0) goto L51
            if (r7 == 0) goto L51
            int r0 = r1.getChildCount()
            if (r0 == 0) goto L7b
            int r0 = r1.getChildCount()
            int r0 = r0 + (-1)
            android.view.View r5 = r1.getChildAt(r0)
            if (r5 == 0) goto L51
            int r2 = r1.getPosition(r5)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "lastViewIndex="
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = ", adapterItemCount="
            r1.append(r0)
            int r0 = r7.getItemCount()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.live.core.log.ALogger.d(r3, r0)
            int r0 = r7.getItemCount()
            int r0 = r0 + (-1)
            if (r2 >= r0) goto L65
            int r4 = r5.getBottom()
        L51:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "getScrollY="
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.live.core.log.ALogger.d(r3, r0)
            return r4
        L65:
            int r0 = r7.getItemCount()
            int r0 = r0 + (-1)
            if (r2 != r0) goto L51
            int r1 = r5.getBottom()
            int r0 = r6.getHeight()
            int r1 = r1 - r0
            int r0 = X.C669870Q9e.LIZ
            if (r1 <= r0) goto L7b
            goto L51
        L7b:
            r4 = 0
            goto L51
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0Q9F.LIZIZ():int");
    }

    public final void LIZJ(List<C666310Py6> subtitles) {
        CopyOnWriteArrayList<C666310Py6> copyOnWriteArrayList;
        TextView textView;
        Pair pair;
        C0Q9H c0q9h;
        Intrinsics.checkNotNullParameter(subtitles, "subtitles");
        for (C666310Py6 c666310Py6 : subtitles) {
            if (c666310Py6.LIZJ.length() > 0) {
                C0Q9H c0q9h2 = this.LJ;
                String realNickName = null;
                if (c0q9h2 != null) {
                    int size = 10;
                    if (c0q9h2.b.size() > 10 || ((size = c0q9h2.b.size()) != 0 && 1 <= size)) {
                        int i = 1;
                        while (true) {
                            int size2 = c0q9h2.b.size() - i;
                            C666310Py6 c666310Py62 = c0q9h2.b.get(size2);
                            if (c666310Py62 != null) {
                                if (Intrinsics.areEqual(c666310Py62.LIZIZ, c666310Py6.LIZIZ) && !c666310Py62.LJ) {
                                    pair = new Pair(c666310Py62, Integer.valueOf(size2));
                                    break;
                                } else if (Intrinsics.areEqual(c666310Py62.LIZIZ, c666310Py6.LIZIZ) && Intrinsics.areEqual(c666310Py62.LIZJ, c666310Py6.LIZJ) && c666310Py62.LIZLLL == c666310Py6.LIZLLL && c666310Py62.LJ == c666310Py6.LJ) {
                                    pair = new Pair(c666310Py62, Integer.valueOf(size2));
                                    break;
                                }
                            }
                            if (i == size) {
                                break;
                            } else {
                                i++;
                            }
                        }
                        boolean zAreEqual = true ^ Intrinsics.areEqual(c666310Py6.LIZJ, ((C666310Py6) pair.getFirst()).LIZJ);
                        C666310Py6 c666310Py63 = (C666310Py6) pair.getFirst();
                        int iIntValue = ((Number) pair.getSecond()).intValue();
                        c666310Py63.LIZ = c666310Py6.LIZ;
                        String str = c666310Py6.LIZJ;
                        Intrinsics.checkNotNullParameter(str, "<set-?>");
                        c666310Py63.LIZJ = str;
                        c666310Py63.LJ = c666310Py6.LJ;
                        c666310Py63.LIZLLL = c666310Py6.LIZLLL;
                        if (zAreEqual && (c0q9h = this.LJ) != null) {
                            c0q9h.LLLLIL(this.LJI, this.LJFF, iIntValue);
                        }
                    }
                }
                C0Q9H c0q9h3 = this.LJ;
                if (c0q9h3 != null && (copyOnWriteArrayList = c0q9h3.b) != null && copyOnWriteArrayList.isEmpty() && (textView = this.LIZJ) != null) {
                    IBaseUser iBaseUser = c666310Py6.LIZ;
                    if (iBaseUser != null) {
                        realNickName = iBaseUser.getRealNickName();
                    }
                    textView.setText(realNickName);
                }
                C0Q9H c0q9h4 = this.LJ;
                if (c0q9h4 != null) {
                    c0q9h4.LLLLJI(this.LJI, this.LJFF, c666310Py6);
                }
            }
        }
    }

    public C0Q9F(Context context, IRoom iRoom, SubtitleRecyclerView subtitleRecyclerView, TextView textView) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = iRoom;
        this.LIZIZ = subtitleRecyclerView;
        this.LIZJ = textView;
        int i = LJIIIIZZ;
        int i2 = LJIIIZ;
        C0Q9R<Boolean> c0q9r = new C0Q9R<>((i + i2) * 2);
        this.LJFF = c0q9r;
        C0Q9R<Boolean> c0q9r2 = new C0Q9R<>(i2 * 2);
        this.LJI = c0q9r2;
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0Q9L
            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    final C0Q9F c0q9f = this.r;
                    SubtitleRecyclerView subtitleRecyclerView2 = c0q9f.LIZIZ;
                    if (subtitleRecyclerView2 != null) {
                        TimonTransmit.android_view_View_post(subtitleRecyclerView2, new Runnable() { // from class: X.0Q9G
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                View childAt;
                                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
                                CopyOnWriteArrayList<C666310Py6> copyOnWriteArrayList;
                                C666310Py6 c666310Py6;
                                TextView textView2;
                                View childAt2;
                                int position;
                                ViewGroup.LayoutParams layoutParams;
                                C0Q9F c0q9f2 = c0q9f;
                                LinearLayoutManager linearLayoutManager = c0q9f2.LIZLLL;
                                C0Q9H c0q9h = c0q9f2.LJ;
                                if (linearLayoutManager != null && c0q9h != null) {
                                    SubtitleRecyclerView recyclerView = c0q9f2.LIZIZ;
                                    Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                                    String realNickName = null;
                                    if (linearLayoutManager.getChildCount() != 0 && (childAt2 = linearLayoutManager.getChildAt(linearLayoutManager.getChildCount() - 1)) != null && (position = linearLayoutManager.getPosition(childAt2)) < c0q9h.getItemCount() - 1) {
                                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(childAt2, R.id.uwp);
                                        if (Intrinsics.areEqual(c0q9h.b.get(position).LIZIZ, c0q9h.b.get(position + 1).LIZIZ) && childAt2.getHeight() - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight() > C669870Q9e.LIZ) {
                                            if ((childAt2 instanceof ConstraintLayout) && (layoutParams = childAt2.getLayoutParams()) != null) {
                                                layoutParams.height = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight();
                                            }
                                            recyclerView.requestLayout();
                                            return;
                                        }
                                    }
                                    SubtitleRecyclerView recyclerView2 = c0q9f2.LIZIZ;
                                    Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                                    if (linearLayoutManager.getChildCount() == 0 || (childAt = linearLayoutManager.getChildAt(linearLayoutManager.getChildCount() - 1)) == null) {
                                        return;
                                    }
                                    int position2 = linearLayoutManager.getPosition(childAt);
                                    if (position2 >= c0q9h.getItemCount() - 1 && (position2 != c0q9h.getItemCount() - 1 || childAt.getBottom() - recyclerView2.getHeight() <= C669870Q9e.LIZ)) {
                                        return;
                                    }
                                    C0Q9R<Boolean> c0q9r3 = c0q9f2.LJFF;
                                    Boolean bool = Boolean.FALSE;
                                    if (!Intrinsics.areEqual(c0q9r3.LIZ(bool), bool)) {
                                        return;
                                    }
                                    c0q9f2.LJFF.LIZIZ(Boolean.TRUE);
                                    int childCount = linearLayoutManager.getChildCount();
                                    if (childCount == 0) {
                                        return;
                                    }
                                    for (int i3 = 0; i3 < childCount; i3++) {
                                        View childAt3 = linearLayoutManager.getChildAt(i3);
                                        if (childAt3 != null && childAt3.getBottom() > C669870Q9e.LIZ) {
                                            int position3 = linearLayoutManager.getPosition(childAt3);
                                            SubtitleRecyclerView subtitleRecyclerView3 = c0q9f2.LIZIZ;
                                            if (subtitleRecyclerView3 != null) {
                                                viewHolderFindViewHolderForAdapterPosition = subtitleRecyclerView3.findViewHolderForAdapterPosition(position3);
                                            } else {
                                                viewHolderFindViewHolderForAdapterPosition = null;
                                            }
                                            boolean z = viewHolderFindViewHolderForAdapterPosition instanceof C669950Q9m;
                                            SubtitleRecyclerView subtitleRecyclerView4 = c0q9f2.LIZIZ;
                                            if (subtitleRecyclerView4 != null) {
                                                subtitleRecyclerView4.smoothScrollBy(0, c0q9f2.LIZIZ(), null);
                                            }
                                            C0Q9H c0q9h2 = c0q9f2.LJ;
                                            if (c0q9h2 == null || (copyOnWriteArrayList = c0q9h2.b) == null || (c666310Py6 = (C666310Py6) CollectionsKt___CollectionsKt.last((List) copyOnWriteArrayList)) == null || (textView2 = c0q9f2.LIZJ) == null) {
                                                return;
                                            }
                                            IBaseUser iBaseUser = c666310Py6.LIZ;
                                            if (iBaseUser != null) {
                                                realNickName = iBaseUser.getRealNickName();
                                            }
                                            textView2.setText(realNickName);
                                            return;
                                        }
                                    }
                                }
                            }
                        });
                    }
                    QmiHandler.removeCallbacksAndMessages2(this, null);
                    sendEmptyMessageDelayed(1, C0Q9F.LJIIIIZZ + 100);
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "LinkmicSubtitleManager_<init>_handler");
        this.LJII = (C0Q9L) transmitHandler;
        this.LIZLLL = new LinearLayoutManager(context);
        this.LJ = new C0Q9H(iRoom);
        if (subtitleRecyclerView != null) {
            subtitleRecyclerView.setHasFixedSize(true);
            subtitleRecyclerView.setLayoutManager(this.LIZLLL);
            subtitleRecyclerView.setOverScrollMode(2);
            subtitleRecyclerView.setItemAnimator(null);
            subtitleRecyclerView.setAdapter(this.LJ);
            subtitleRecyclerView.addOnScrollListener(new ASListenerS8S0100000_15(this, 1));
        }
        Boolean bool = Boolean.FALSE;
        c0q9r.LIZIZ(bool);
        c0q9r2.LIZIZ(bool);
    }
}
