package com.bytedance.android.livesdk.interactivity.comment.frequentchat.presenter;

import X.AbstractC1581920r9v;
import X.AbstractC1582200rAN;
import X.C05FZ;
import X.C06GX;
import X.C1363105Fa;
import X.C1363205Fb;
import X.C1363505Fe;
import X.C1363705Fg;
import X.C1576230r0k;
import X.C1577630r30;
import X.C1584370rDs;
import X.C1584410rDw;
import X.C1637570sbg;
import X.C941030aUE;
import X.C945080aal;
import X.InterfaceC1584400rDv;
import X.InterfaceC1584420rDx;
import X.InterfaceC1584460rE1;
import Y.AConsumerS119S0100000_32;
import android.content.Context;
import android.widget.EditText;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.interactivity.api.input.InputDialogFragmentSwitchType;
import com.bytedance.android.livesdk.interactivity.comment.frequentchat.api.FrequentChatApi;
import com.bytedance.android.livesdk.interactivity.comment.frequentchat.model.FrequentChatListResponseData;
import com.bytedance.android.livesdk.interactivity.comment.frequentchat.model.FrequentChatShowMode;
import com.bytedance.android.livesdk.interactivity.comment.frequentchat.model.FrequentChatSubPanelSource;
import com.bytedance.android.livesdk.interactivity.comment.frequentchat.view.FrequentChatSecondaryFragment;
import com.bytedance.android.livesdk.interactivity.comment.frequentchat.view.RemoveChatConfirmDialog;
import com.bytedance.android.livesdk.interactivity.comment.newinput.LivePortraitInputDialogV3;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.ALambdaS157S1100000_32;
import kotlin.jvm.internal.ALambdaS557S0200000_32;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class FrequentChatPresenter extends C06GX<InterfaceC1584420rDx> implements C05FZ, InterfaceC1584400rDv, InterfaceC1584460rE1 {
    public final CompositeDisposable b = new CompositeDisposable();
    public final List<C1363505Fe> c;
    public final C1363105Fa d;
    public final ItemTouchHelper e;
    public final C1363505Fe f;
    public FrequentChatShowMode g;
    public AbstractC1582200rAN h;
    public String i;
    public long j;
    public boolean k;

    @Override // X.C05FZ
    public final FrequentChatShowMode LJIILIIL() {
        return this.g;
    }

    @Override // X.C05FZ
    public final long LJIJJLI() {
        return this.j;
    }

    @Override // X.InterfaceC1584400rDv
    public final boolean LJJJJI() {
        return this.k;
    }

    @Override // X.C06GX
    public final void detachView() {
        super.detachView();
        this.h = null;
    }

    @Override // X.C05FZ
    public final boolean LJI() {
        if (LJJJJLI() >= this.j) {
            return true;
        }
        return false;
    }

    public FrequentChatPresenter() {
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.d = new C1363105Fa(arrayList, this);
        this.e = new ItemTouchHelper(new ItemTouchHelper.Callback(this) { // from class: X.0rE2
            public final InterfaceC1584460rE1 LIZJ;

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final float getMoveThreshold(RecyclerView.ViewHolder viewHolder) {
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                return 1.0f;
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final boolean isItemViewSwipeEnabled() {
                return false;
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final boolean isLongPressDragEnabled() {
                return false;
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final void onSwiped(RecyclerView.ViewHolder viewHolder, int i) {
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            }

            {
                Intrinsics.checkNotNullParameter(this, "listener");
                this.LIZJ = this;
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final void clearView(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
                C1363205Fb c1363205Fb;
                CardView cardView;
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                super.clearView(recyclerView, viewHolder);
                if ((viewHolder instanceof C1363205Fb) && (c1363205Fb = (C1363205Fb) viewHolder) != null && (cardView = c1363205Fb.b) != null) {
                    cardView.setCardElevation(0.0f);
                }
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final int getMovementFlags(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                return ItemTouchHelper.Callback.makeMovementFlags(3, 0);
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final void onSelectedChanged(RecyclerView.ViewHolder viewHolder, int i) {
                C1363205Fb c1363205Fb;
                CardView cardView;
                if (i == 2) {
                    if ((viewHolder instanceof C1363205Fb) && (c1363205Fb = (C1363205Fb) viewHolder) != null && (cardView = c1363205Fb.b) != null) {
                        cardView.setCardElevation(10.0f);
                    } else {
                        return;
                    }
                }
                super.onSelectedChanged(viewHolder, i);
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final boolean onMove(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder target) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                Intrinsics.checkNotNullParameter(target, "target");
                this.LIZJ.LJJIJLIJ(viewHolder.getAdapterPosition(), target.getAdapterPosition());
                return true;
            }
        });
        this.f = new C1363505Fe("", -1L, 2);
        this.g = FrequentChatShowMode.READ;
        this.i = "";
    }

    @Override // X.C05FZ
    public final void LJIILLIIL() {
        AbstractC1582200rAN abstractC1582200rAN = this.h;
        if (abstractC1582200rAN == null) {
            return;
        }
        abstractC1582200rAN.LJJLIIIIJ(InputDialogFragmentSwitchType.NONE, new FrequentChatSecondaryFragment(abstractC1582200rAN, this, FrequentChatSubPanelSource.ADD, -1L, ""));
        C1577630r30.LIZ("livesdk_common_comment_add", Boolean.valueOf(abstractC1582200rAN.LJJJLZIJ()), null);
    }

    public final int LJJJJLI() {
        int i = C1363705Fg.LIZ[this.g.ordinal()];
        if (i != 1 && i != 2) {
            if (i == 3) {
                return ((ArrayList) this.c).size() - 1;
            }
            throw new NoWhenBranchMatchedException();
        }
        return ((ArrayList) this.c).size();
    }

    public final void LJJJJLL() {
        long jLJJJJIZL;
        Disposable disposableSubscribe;
        this.k = false;
        FrequentChatApi.LIZ.getClass();
        FrequentChatApi frequentChatApiLIZ = C1584410rDw.LIZ();
        if (frequentChatApiLIZ != null) {
            AbstractC1582200rAN abstractC1582200rAN = this.h;
            if (abstractC1582200rAN != null) {
                jLJJJJIZL = abstractC1582200rAN.LJJJJIZL();
            } else {
                jLJJJJIZL = 0;
            }
            Observable<C941030aUE<FrequentChatListResponseData>> observableQueryFrequentChatList = frequentChatApiLIZ.queryFrequentChatList(jLJJJJIZL);
            if (observableQueryFrequentChatList != null) {
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                Observable<R> observableCompose = observableQueryFrequentChatList.compose(new C945080aal());
                if (observableCompose != 0 && (disposableSubscribe = observableCompose.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 673), 302), new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 674), 302))) != null) {
                    RxUtilKt.LIZIZ(disposableSubscribe, this.b);
                }
            }
        }
    }

    public final void LJJJJZI() {
        long jLJJJJIZL;
        Disposable disposableSubscribe;
        int i = C1363705Fg.LIZ[this.g.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                return;
            }
            if (!this.k) {
                String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(this.c, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS354S0000000_2.get$arr$(66), 30, null);
                FrequentChatApi.LIZ.getClass();
                FrequentChatApi frequentChatApiLIZ = C1584410rDw.LIZ();
                if (frequentChatApiLIZ != null) {
                    AbstractC1582200rAN abstractC1582200rAN = this.h;
                    if (abstractC1582200rAN != null) {
                        jLJJJJIZL = abstractC1582200rAN.LJJJJIZL();
                    } else {
                        jLJJJJIZL = 0;
                    }
                    Observable<C941030aUE<Object>> observableSortFrequentChatList = frequentChatApiLIZ.sortFrequentChatList(jLJJJJIZL, strJoinToString$default);
                    if (observableSortFrequentChatList != null) {
                        C1637570sbg c1637570sbg = RxUtil.LIZ;
                        Observable<R> observableCompose = observableSortFrequentChatList.compose(new C945080aal());
                        if (observableCompose != 0 && (disposableSubscribe = observableCompose.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS157S1100000_32(this, strJoinToString$default, 9), 302), new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 676), 302))) != null) {
                            RxUtilKt.LIZIZ(disposableSubscribe, this.b);
                            this.k = true;
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        InterfaceC1584420rDx viewInterface = getViewInterface();
        if (viewInterface != null) {
            viewInterface.I7();
        }
    }

    @Override // X.InterfaceC1584400rDv
    public final void LJIL(boolean z) {
        this.k = z;
    }

    @Override // X.C05FZ
    public final void LJJJJ(C1363205Fb holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.e.startDrag(holder);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C06GX
    /* renamed from: LJJJJL, reason: merged with bridge method [inline-methods] */
    public final void attachView(InterfaceC1584420rDx interfaceC1584420rDx) {
        AbstractC1581920r9v abstractC1581920r9v;
        if ((interfaceC1584420rDx instanceof AbstractC1581920r9v) && (abstractC1581920r9v = (AbstractC1581920r9v) interfaceC1584420rDx) != null) {
            super.attachView(interfaceC1584420rDx);
            this.h = abstractC1581920r9v.b;
        }
    }

    @Override // X.C05FZ
    public final void LJJIII(C1363505Fe item) {
        Context contextLJJIJL;
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(item, "item");
        AbstractC1582200rAN abstractC1582200rAN = this.h;
        if (abstractC1582200rAN == null || (contextLJJIJL = abstractC1582200rAN.LJJIJL()) == null || this.k) {
            return;
        }
        AbstractC1582200rAN abstractC1582200rAN2 = this.h;
        if (abstractC1582200rAN2 != null) {
            boolValueOf = Boolean.valueOf(abstractC1582200rAN2.LJJJLZIJ());
        } else {
            boolValueOf = null;
        }
        C1577630r30.LIZ("livesdk_common_comment_delete_button_click", boolValueOf, null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new RemoveChatConfirmDialog(contextLJJIJL, new ALambdaS863S0100000_32(this, 241), new ALambdaS557S0200000_32(this, item, 39)));
    }

    @Override // X.InterfaceC1584400rDv
    public final boolean LJJIJIL(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        Iterator it = ((ArrayList) this.c).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            C1363505Fe c1363505Fe = (C1363505Fe) next;
            if (c1363505Fe.LIZJ == 1 && Intrinsics.areEqual(c1363505Fe.LIZ, content)) {
                if (next == null) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    @Override // X.C05FZ
    public final void LJJJ(C1363505Fe chatItem) {
        Intrinsics.checkNotNullParameter(chatItem, "chatItem");
        AbstractC1582200rAN abstractC1582200rAN = this.h;
        if (abstractC1582200rAN == null) {
            return;
        }
        abstractC1582200rAN.LJJLIIIIJ(InputDialogFragmentSwitchType.NONE, new FrequentChatSecondaryFragment(abstractC1582200rAN, this, FrequentChatSubPanelSource.EDIT, chatItem.LIZIZ, chatItem.LIZ));
        C1577630r30.LIZ("livesdk_common_comment_edit_button_click", Boolean.valueOf(abstractC1582200rAN.LJJJLZIJ()), null);
    }

    public final void LJJJJZ(FrequentChatShowMode newMode) {
        String str;
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(newMode, "newMode");
        if (this.g != newMode) {
            this.g = newMode;
            if (newMode == FrequentChatShowMode.READ) {
                C1363505Fe c1363505Fe = (C1363505Fe) CollectionsKt___CollectionsKt.lastOrNull((List) this.c);
                if (c1363505Fe == null || c1363505Fe.LIZJ != 2) {
                    ((ArrayList) this.c).add(this.f);
                }
            } else {
                C1363505Fe c1363505Fe2 = (C1363505Fe) CollectionsKt___CollectionsKt.lastOrNull((List) this.c);
                if (c1363505Fe2 != null && c1363505Fe2.LIZJ == 2) {
                    ArrayList arrayList = (ArrayList) this.c;
                    arrayList.remove(arrayList.size() - 1);
                }
            }
            if (newMode == FrequentChatShowMode.SORT) {
                this.i = CollectionsKt___CollectionsKt.joinToString$default(this.c, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS354S0000000_2.get$arr$(65), 30, null);
            }
            this.d.notifyDataSetChanged();
            int i = C1363705Fg.LIZ[newMode.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    return;
                }
                str = "livesdk_common_comment_rank_status_enter";
            } else {
                str = "livesdk_common_comment_edit_status_enter";
            }
            AbstractC1582200rAN abstractC1582200rAN = this.h;
            if (abstractC1582200rAN != null) {
                boolValueOf = Boolean.valueOf(abstractC1582200rAN.LJJJLZIJ());
            } else {
                boolValueOf = null;
            }
            C1577630r30.LIZ(str, boolValueOf, null);
        }
    }

    @Override // X.InterfaceC1584460rE1
    public final void LJJIJLIJ(int i, int i2) {
        Collections.swap(this.c, i, i2);
        this.d.notifyItemMoved(i, i2);
    }

    @Override // X.InterfaceC1584400rDv
    public final void LJIJI(long j, String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        int iLJJJJLI = LJJJJLI();
        ((ArrayList) this.c).add(iLJJJJLI, new C1363505Fe(content, j, 1));
        this.d.notifyItemInserted(iLJJJJLI);
        this.d.notifyItemChanged(((ArrayList) this.c).size() - 1);
        InterfaceC1584420rDx viewInterface = getViewInterface();
        if (viewInterface != null) {
            viewInterface.I7();
        }
    }

    @Override // X.InterfaceC1584400rDv
    public final void LJIIJ(long j, String newContent) {
        Intrinsics.checkNotNullParameter(newContent, "newContent");
        Iterator it = ((ArrayList) this.c).iterator();
        int i = 0;
        while (it.hasNext()) {
            if (((C1363505Fe) it.next()).LIZIZ == j) {
                if (i >= 0 && i < ((ArrayList) this.c).size()) {
                    ((ArrayList) this.c).set(i, new C1363505Fe(newContent, ((C1363505Fe) ((ArrayList) this.c).get(i)).LIZIZ, 1));
                    this.d.notifyItemChanged(i);
                    return;
                }
                return;
            }
            i++;
        }
    }

    @Override // X.C05FZ
    public final void LJIIJJI(CharSequence content, C1363505Fe item) {
        EditText editText;
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(item, "item");
        AbstractC1582200rAN abstractC1582200rAN = this.h;
        if (abstractC1582200rAN == null || (editText = abstractC1582200rAN.LJIIIZ) == null) {
            return;
        }
        int selectionStart = editText.getSelectionStart();
        try {
            abstractC1582200rAN.LJIIL = 11;
            int i = C1584370rDs.LIZ;
            LivePortraitInputDialogV3.Companion.getClass();
            C1584370rDs.LIZ(editText, content, C1576230r0k.LIZ(), false);
            AbstractC1582200rAN abstractC1582200rAN2 = this.h;
            if (abstractC1582200rAN2 != null) {
                boolValueOf = Boolean.valueOf(abstractC1582200rAN2.LJJJLZIJ());
            } else {
                boolValueOf = null;
            }
            C1577630r30.LIZ("livesdk_common_comment_click", boolValueOf, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("common_comment_id", item.toString())));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.com4.fre16.pre.fre31", "oclcha3con2", "java/lang/Exception", ProfileManager.VERSION);
            abstractC1582200rAN.LJIIL = 0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("input frequent comment failed,startpos:");
            sb.append(selectionStart);
            sb.append("，content:");
            sb.append((Object) content);
            SafetyGuard.ensureNotReachHere(e, StringBuilderCache.release(sb));
        }
    }
}
