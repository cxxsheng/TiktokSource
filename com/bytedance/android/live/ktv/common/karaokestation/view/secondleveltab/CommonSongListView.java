package com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab;

import X.C0XF0;
import X.C0XNL;
import X.C270860Acj;
import X.C655670Pgw;
import X.C849740XEz;
import Y.AConsumerS102S0100000_15;
import Y.ASListenerS8S0100000_15;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.ktv.common.model.api.WantSingSongListItem;
import com.bytedance.android.live.ktv.common.model.bean.KtvSongWaitingUser;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.liveinteract.banner.LabelBannerUrl;
import com.bytedance.android.livesdk.chatroom.ui.FastScrollRecyclerView;
import com.bytedance.android.livesdk.chatroom.ui.SSLinearLayoutManager;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS488S0200000_15;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class CommonSongListView extends FastScrollRecyclerView {
    public C0XF0<MusicPanel, RecyclerView.ViewHolder> a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public Function1<? super C849740XEz, Unit> e;
    public Function1<? super C655670Pgw, Unit> f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;

    private final SSLinearLayoutManager getCommonSongListLayoutManager() {
        return (SSLinearLayoutManager) this.h.getValue();
    }

    private final ASListenerS8S0100000_15 getCommonSongListScrollListener() {
        return (ASListenerS8S0100000_15) this.i.getValue();
    }

    private final C655670Pgw getLoadMoreState() {
        return (C655670Pgw) this.b.getValue();
    }

    private final List<MusicPanel> getMusicList() {
        return (List) this.c.getValue();
    }

    public final C849740XEz getCommonSongListAdapter() {
        return (C849740XEz) this.g.getValue();
    }

    public final List<Object> getData() {
        return (List) this.d.getValue();
    }

    public final void LJIJJLI() {
        C0XF0<MusicPanel, RecyclerView.ViewHolder> c0xf0 = this.a;
        if (c0xf0 != null) {
            getCommonSongListAdapter().LLLLJI(MusicPanel.class, c0xf0);
        }
        Function1<? super C849740XEz, Unit> function1 = this.e;
        if (function1 != null) {
            function1.invoke(getCommonSongListAdapter());
        }
        setAdapter(getCommonSongListAdapter());
        setLayoutManager(getCommonSongListLayoutManager());
        addOnScrollListener(getCommonSongListScrollListener());
    }

    public final void setCommonSongListItemViewBinder(C0XF0<MusicPanel, RecyclerView.ViewHolder> c0xf0) {
        this.a = c0xf0;
    }

    public final void setCustomItemViewBinderAction(Function1<? super C849740XEz, Unit> function1) {
        this.e = function1;
    }

    public final void setHandleLoadMoreAction(Function1<? super C655670Pgw, Unit> handleLoadMoreAction) {
        Intrinsics.checkNotNullParameter(handleLoadMoreAction, "handleLoadMoreAction");
        this.f = handleLoadMoreAction;
    }

    public final void LJJ(RecyclerView recyclerView) {
        if (!recyclerView.canScrollVertically(1) && !getLoadMoreState().LIZ && (recyclerView.getLayoutManager() instanceof LinearLayoutManager)) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            if (linearLayoutManager.findLastVisibleItemPosition() >= linearLayoutManager.getItemCount() - 1) {
                getLoadMoreState().LIZ = true;
                Function1<? super C655670Pgw, Unit> function1 = this.f;
                if (function1 != null) {
                    function1.invoke(getLoadMoreState());
                }
            }
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.FastScrollRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.kt.com.ka.v.secondleveltab.CommonSongListView", "com_bytedance_android_live_ktv_common_karaokestation_view_secondleveltab_CommonSongListView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CommonSongListView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LJJI(C270860Acj songListData, Function3<? super List<MusicPanel>, ? super List<Object>, ? super C270860Acj, Unit> fillAdapterData) {
        Intrinsics.checkNotNullParameter(songListData, "songListData");
        Intrinsics.checkNotNullParameter(fillAdapterData, "fillAdapterData");
        getMusicList().clear();
        List<MusicPanel> list = songListData.LJFF;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(MusicPanel.LIZ((MusicPanel) it.next()));
        }
        getMusicList().addAll(arrayList);
        if (((Boolean) KtvSettingHelper.LJJLJLI.getValue()).booleanValue()) {
            final ArrayList arrayList2 = new ArrayList();
            fillAdapterData.invoke(getMusicList(), arrayList2, songListData);
            Intrinsics.checkNotNull(Single.create(new SingleOnSubscribe() { // from class: X.0Pgx
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter<DiffUtil.DiffResult> emitter) {
                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                    emitter.onSuccess(DiffUtil.calculateDiff(new DiffUtil.Callback(this.LIZ.getData(), arrayList2) { // from class: X.0AdL
                        public final List<Object> a;
                        public final List<Object> b;

                        @Override // androidx.recyclerview.widget.DiffUtil.Callback
                        public final int getNewListSize() {
                            return this.b.size();
                        }

                        @Override // androidx.recyclerview.widget.DiffUtil.Callback
                        public final int getOldListSize() {
                            return this.a.size();
                        }

                        {
                            Intrinsics.checkNotNullParameter(oldList, "oldList");
                            Intrinsics.checkNotNullParameter(newList, "newList");
                            this.a = oldList;
                            this.b = newList;
                        }

                        @Override // androidx.recyclerview.widget.DiffUtil.Callback
                        public final boolean areItemsTheSame(int i, int i2) {
                            if (i != i2) {
                                return false;
                            }
                            if (Intrinsics.areEqual(this.a.get(i).getClass(), this.b.get(i2).getClass())) {
                                return true;
                            }
                            return false;
                        }

                        @Override // androidx.recyclerview.widget.DiffUtil.Callback
                        public final boolean areContentsTheSame(int i, int i2) {
                            if (i != i2) {
                                return false;
                            }
                            Object obj = this.a.get(i);
                            Object obj2 = this.b.get(i2);
                            if (!Intrinsics.areEqual(obj.getClass(), obj2.getClass())) {
                                return false;
                            }
                            if ((obj instanceof MusicPanel) && (obj2 instanceof MusicPanel)) {
                                MusicPanel musicPanel = (MusicPanel) obj;
                                MusicPanel musicPanel2 = (MusicPanel) obj2;
                                if (musicPanel.getMusic().LJJIJIIJI(musicPanel2.getMusic()) && musicPanel.getState() == musicPanel2.getState() && musicPanel.LJIIJ == musicPanel2.LJIIJ) {
                                    return true;
                                }
                                return false;
                            }
                            if ((obj instanceof LabelBannerUrl) && (obj2 instanceof LabelBannerUrl)) {
                                return Intrinsics.areEqual(obj, obj2);
                            }
                            if ((obj instanceof WantSingSongListItem) && (obj2 instanceof WantSingSongListItem)) {
                                WantSingSongListItem wantSingSongListItem = (WantSingSongListItem) obj;
                                KtvMusic song = wantSingSongListItem.getSong();
                                if (song != null && song.LJJIJIIJIL(((WantSingSongListItem) obj2).getSong()) && Intrinsics.areEqual(wantSingSongListItem.getMultiChorusSongItem(), ((WantSingSongListItem) obj2).getMultiChorusSongItem())) {
                                    return true;
                                }
                                return false;
                            }
                            if ((obj instanceof KtvSongWaitingUser) && (obj2 instanceof KtvSongWaitingUser)) {
                                return Intrinsics.areEqual(obj, obj2);
                            }
                            return Intrinsics.areEqual(obj.getClass(), obj2.getClass());
                        }
                    }));
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS488S0200000_15(this, (CommonSongListView) arrayList2, (List<Object>) 20), 53), new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(39), 53)));
        } else {
            getData().clear();
            fillAdapterData.invoke(getMusicList(), getData(), songListData);
            getCommonSongListAdapter().setItems(getData());
            getCommonSongListAdapter().notifyDataSetChanged();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonSongListView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(55));
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(56));
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(28));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 73));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(context, 74));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 75));
    }
}
