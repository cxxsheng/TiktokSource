package com.bytedance.android.livesdk.interactivity.service.messagelist;

import X.C05F3;
import X.C1579620r6D;
import X.C1579670r6I;
import X.C1579680r6J;
import X.C1581330r8y;
import X.InterfaceC1579480r5z;
import Y.ASListenerS21S0100000_32;
import Y.ATListenerS638S0100000_32;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.ui.SmoothLinearLayoutManager;
import com.bytedance.android.livesdk.interactivity.service.messagelist.MessageListScrollManager;
import io.reactivex.disposables.Disposable;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class MessageListScrollManager {
    public final RecyclerView LIZ;
    public final View LIZIZ;
    public final TextView LIZJ;
    public ScrollState LIZLLL;
    public int LJ;
    public boolean LJFF;
    public final SmoothLinearLayoutManager LJI;
    public final ASListenerS21S0100000_32 LJII;
    public final C1581330r8y LJIIIIZZ;
    public final ATListenerS638S0100000_32 LJIIIZ;
    public Disposable LJIIJ;
    public IMessageListManager LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ScrollState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ScrollState[] $VALUES;
        public static final ScrollState AutoScroll;
        public static final ScrollState Focus;

        public static EnumEntries<ScrollState> getEntries() {
            return $ENTRIES;
        }

        public static ScrollState[] values() {
            return (ScrollState[]) $VALUES.clone();
        }

        static {
            ScrollState scrollState = new ScrollState("AutoScroll", 0);
            AutoScroll = scrollState;
            ScrollState scrollState2 = new ScrollState("Focus", 1);
            Focus = scrollState2;
            ScrollState[] scrollStateArr = {scrollState, scrollState2};
            $VALUES = scrollStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(scrollStateArr);
        }

        public static ScrollState valueOf(String str) {
            return (ScrollState) Enum.valueOf(ScrollState.class, str);
        }

        public ScrollState(String str, int i) {
        }
    }

    public final void LIZ() {
        InterfaceC1579480r5z config;
        C1579620r6D c1579620r6DLIZJ;
        int iFindLastVisibleItemPosition = this.LJI.findLastVisibleItemPosition();
        if (iFindLastVisibleItemPosition > this.LJ) {
            IMessageListManager iMessageListManager = this.LJIIJJI;
            if (iMessageListManager != null && (config = iMessageListManager.getConfig()) != null && (c1579620r6DLIZJ = config.LIZJ()) != null) {
                c1579620r6DLIZJ.LIZ(Math.max(c1579620r6DLIZJ.LIZ - (iFindLastVisibleItemPosition - this.LJ), 0));
            }
            LIZJ(iFindLastVisibleItemPosition);
        }
    }

    public final void LIZJ(int i) {
        this.LJ = Math.max(i, 0);
    }

    public final void LIZIZ(boolean z) {
        if (!z) {
            LJ(ScrollState.Focus);
        } else {
            if (!this.LJIILIIL) {
                return;
            }
            this.LIZ.addOnScrollListener(this.LJII);
            this.LIZ.setOnFlingListener(this.LJIIIIZZ);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.LIZ, this.LJIIIZ);
            this.LJIILIIL = false;
        }
    }

    public final void onEvent(C1579670r6I event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int i = C1579680r6J.LIZIZ[event.LIZ.ordinal()];
        if (i != 1) {
            if (i == 2) {
                int i2 = this.LJ;
                int i3 = event.LIZLLL;
                if (i2 >= i3) {
                    LIZJ(i2 - (i3 - event.LIZJ));
                    return;
                }
                int i4 = event.LIZJ;
                if (i2 < i4) {
                    return;
                }
                LIZJ(i4);
                return;
            }
            return;
        }
        int i5 = event.LIZIZ;
        int i6 = this.LJ;
        if (i5 > i6) {
            return;
        }
        LIZJ(i6 + 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0041, code lost:
    
        if ((!r0) != false) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(int r7) {
        /*
            r6 = this;
            r0 = 300(0x12c, float:4.2E-43)
            if (r7 < r0) goto L9
            com.bytedance.android.livesdk.interactivity.service.messagelist.MessageListScrollManager$ScrollState r0 = com.bytedance.android.livesdk.interactivity.service.messagelist.MessageListScrollManager.ScrollState.AutoScroll
            r6.LJ(r0)
        L9:
            r4 = 1
            r5 = 0
            if (r7 <= 0) goto L43
            com.bytedance.android.livesdk.interactivity.service.messagelist.MessageListScrollManager$ScrollState r1 = r6.LIZLLL
            com.bytedance.android.livesdk.interactivity.service.messagelist.MessageListScrollManager$ScrollState r0 = com.bytedance.android.livesdk.interactivity.service.messagelist.MessageListScrollManager.ScrollState.AutoScroll
            if (r1 == r0) goto L43
            boolean r0 = r6.LJFF
            if (r0 != 0) goto L52
            com.bytedance.android.livesdk.chatroom.ui.SmoothLinearLayoutManager r0 = r6.LJI
            int r3 = r0.getItemCount()
            r2 = 0
            r1 = 0
        L1f:
            if (r2 >= r3) goto L34
            com.bytedance.android.livesdk.chatroom.ui.SmoothLinearLayoutManager r0 = r6.LJI
            android.view.View r0 = r0.findViewByPosition(r2)
            if (r0 == 0) goto L31
            int r0 = r0.getHeight()
            int r1 = r1 + r0
            int r0 = X.C1581320r8x.LJI
            int r1 = r1 + r0
        L31:
            int r2 = r2 + 1
            goto L1f
        L34:
            androidx.recyclerview.widget.RecyclerView r0 = r6.LIZ
            int r0 = r0.getHeight()
            if (r1 < r0) goto L7e
            r0 = 1
        L3d:
            r6.LJFF = r0
            r0 = r0 ^ 1
            if (r0 == 0) goto L52
        L43:
            android.view.View r1 = r6.LIZIZ
            r0 = 8
            r1.setVisibility(r0)
            android.widget.TextView r1 = r6.LIZJ
            java.lang.String r0 = ""
            r1.setText(r0)
        L51:
            return
        L52:
            android.widget.TextView r2 = r6.LIZJ
            java.lang.Object[] r1 = new java.lang.Object[r4]
            r0 = 99
            if (r7 > r0) goto L7b
            java.lang.String r0 = java.lang.String.valueOf(r7)
        L5e:
            r1[r5] = r0
            r0 = 2131857608(0x7f1190c8, float:1.934898E38)
            java.lang.String r0 = X.C1621630sBy.LJJIIJ(r0, r1)
            r2.setText(r0)
            android.view.View r0 = r6.LIZIZ
            int r0 = r0.getVisibility()
            if (r0 == 0) goto L51
            X.0r91 r0 = new X.0r91
            r0.<init>()
            com.bytedance.android.live.core.utils.MainThreadPostUtils.LIZIZ(r0)
            return
        L7b:
            java.lang.String r0 = "99+"
            goto L5e
        L7e:
            r0 = 0
            goto L3d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.service.messagelist.MessageListScrollManager.LIZLLL(int):void");
    }

    public final void LJ(ScrollState state) {
        InterfaceC1579480r5z config;
        C1579620r6D c1579620r6DLIZJ;
        InterfaceC1579480r5z config2;
        C1579620r6D c1579620r6DLIZJ2;
        Intrinsics.checkNotNullParameter(state, "state");
        int i = C1579680r6J.LIZ[state.ordinal()];
        if (i != 1) {
            if (i == 2) {
                this.LIZLLL = state;
                IMessageListManager iMessageListManager = this.LJIIJJI;
                if (iMessageListManager != null && (config2 = iMessageListManager.getConfig()) != null && (c1579620r6DLIZJ2 = config2.LIZJ()) != null) {
                    c1579620r6DLIZJ2.LJI = true;
                    return;
                }
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        this.LIZLLL = state;
        IMessageListManager iMessageListManager2 = this.LJIIJJI;
        if (iMessageListManager2 != null && (config = iMessageListManager2.getConfig()) != null && (c1579620r6DLIZJ = config.LIZJ()) != null) {
            c1579620r6DLIZJ.LJI = false;
            c1579620r6DLIZJ.LIZ(0);
        }
        RecyclerView.Adapter adapter = this.LIZ.getAdapter();
        if (adapter == null) {
            return;
        }
        int itemCount = adapter.getItemCount() - 1;
        this.LIZ.scrollToPosition(itemCount);
        LIZJ(itemCount);
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.0r8y] */
    public MessageListScrollManager(RecyclerView recyclerView, View hintLayout, TextView hintTextView, float f) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(hintLayout, "hintLayout");
        Intrinsics.checkNotNullParameter(hintTextView, "hintTextView");
        this.LIZ = recyclerView;
        this.LIZIZ = hintLayout;
        this.LIZJ = hintTextView;
        this.LIZLLL = ScrollState.Focus;
        this.LJIIL = true;
        this.LJIILIIL = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(hintLayout, C05F3.LIZ(500L, new ALambdaS916S0100000_32(this, 903)));
        SmoothLinearLayoutManager smoothLinearLayoutManager = new SmoothLinearLayoutManager(recyclerView.getContext(), 1);
        smoothLinearLayoutManager.LJIILLIIL(f);
        this.LJI = smoothLinearLayoutManager;
        this.LJII = new ASListenerS21S0100000_32(this, 6);
        this.LJIIIIZZ = new RecyclerView.OnFlingListener() { // from class: X.0r8y
            @Override // androidx.recyclerview.widget.RecyclerView.OnFlingListener
            public final boolean onFling(int i, int i2) {
                if (i2 == 0) {
                    if (!this.LIZ.LIZ.canScrollVertically(1)) {
                        this.LIZ.LJ(MessageListScrollManager.ScrollState.AutoScroll);
                        return false;
                    }
                    this.LIZ.LJ(MessageListScrollManager.ScrollState.Focus);
                    this.LIZ.LIZ();
                    return false;
                }
                return false;
            }
        };
        this.LJIIIZ = new ATListenerS638S0100000_32(this, 9);
        recyclerView.setItemAnimator(null);
        recyclerView.setLayoutManager(smoothLinearLayoutManager);
    }
}
