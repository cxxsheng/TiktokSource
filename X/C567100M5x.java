package X;

import Y.AComparatorS64S0000000_10;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.PopupWindow;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.im.abtest.IMMediaAlbumLargeFontExpKt;
import com.ss.android.ugc.aweme.im.abtest.ImAlbumRefactorExp;
import com.ss.android.ugc.aweme.im.abtest.QueryMediaType;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.helper.MediaChooseHelper;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.loader.tools.ExtentionsKt;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.menu.MediaAlbumMenu2$initView$1;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.model.MediaAlbum2;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewmodel.MediaChooseViewModel2;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0M5x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C567100M5x extends PopupWindow {
    public final FragmentActivity LIZ;
    public final MediaChooseViewModel2 LIZIZ;
    public RecyclerView LIZJ;
    public RecyclerView.Adapter<? extends RecyclerView.ViewHolder> LIZLLL;
    public Animator LJ;

    public final void LIZJ() {
        C0M6T c0m6t;
        List<MediaAlbum2> listEmptyList;
        C567090M5w c567090M5w;
        if (ImAlbumRefactorExp.LIZ()) {
            C567150M6c value = this.LIZIZ.k.getValue();
            if (value != null) {
                QueryMediaType queryType = ExtentionsKt.LJ(this.LIZIZ.f);
                Intrinsics.checkNotNullParameter(queryType, "queryType");
                Set<MediaAlbum2> setKeySet = value.LIZ.keySet();
                Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                listEmptyList = CollectionsKt___CollectionsKt.toMutableList((Collection) setKeySet);
                if (listEmptyList.isEmpty()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getAllAlbumList queryType ");
                    sb.append(queryType);
                    sb.append(" mediaAlbums.isEmpty()");
                    C566920M5f.LIZ(StringBuilderCache.release(sb));
                    listEmptyList = new ArrayList();
                } else {
                    if (queryType != QueryMediaType.All) {
                        ArrayList arrayList = new ArrayList();
                        for (MediaAlbum2 mediaAlbum2 : listEmptyList) {
                            List arrayList2 = (CopyOnWriteArrayList) value.LIZ.get(mediaAlbum2);
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                            }
                            List listLIZLLL = C567150M6c.LIZLLL(queryType, arrayList2);
                            if (C1748690vUu.LIZIZ(listLIZLLL)) {
                                MediaAlbum2 mediaAlbum22 = new MediaAlbum2();
                                ExtentionsKt.LIZIZ(mediaAlbum22, listLIZLLL);
                                mediaAlbum22.e = mediaAlbum2.e;
                                mediaAlbum22.b = mediaAlbum2.b;
                                arrayList.add(mediaAlbum22);
                            }
                        }
                        listEmptyList = arrayList;
                    }
                    if (listEmptyList.size() > 1) {
                        CollectionsKt__MutableCollectionsJVMKt.sortWith(listEmptyList, new AComparatorS64S0000000_10(16));
                    }
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj : listEmptyList) {
                        if (((MediaAlbum2) obj).LIZIZ()) {
                            arrayList3.add(obj);
                        }
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("getAllAlbumList queryType ");
                    sb2.append(queryType);
                    sb2.append(" size ");
                    sb2.append(arrayList3.size());
                    sb2.append(' ');
                    sb2.append(CollectionsKt___CollectionsKt.firstOrNull((List) arrayList3));
                    C566920M5f.LIZ(StringBuilderCache.release(sb2));
                    if ((arrayList3.isEmpty() || arrayList3.size() > 1) && !C683590Qks.LIZIZ(C1740710vI2.LIZJ())) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("getAllAlbumList error, invalid allAlbum data ");
                        sb3.append(arrayList3.size());
                        String strRelease = StringBuilderCache.release(sb3);
                        EnsureManager.ensureNotReachHere(strRelease);
                        C0M7U.LIZJ("getAllAlbumList", queryType, arrayList3.size(), -1, arrayList3.size(), 1, strRelease);
                    }
                    Object objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) arrayList3);
                    if (objFirstOrNull != null) {
                        listEmptyList.remove(objFirstOrNull);
                        listEmptyList.add(0, objFirstOrNull);
                    }
                }
            } else {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listEmptyList);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("setAlbumDataList start folder size ");
            sb4.append(mutableList.size());
            C566920M5f.LIZ(StringBuilderCache.release(sb4));
            RecyclerView.Adapter<? extends RecyclerView.ViewHolder> adapter = this.LIZLLL;
            if (adapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                adapter = null;
            }
            if ((adapter instanceof C567090M5w) && (c567090M5w = (C567090M5w) adapter) != null) {
                ((ArrayList) c567090M5w.b).clear();
                ((ArrayList) c567090M5w.b).addAll(mutableList);
                c567090M5w.notifyDataSetChanged();
                return;
            }
            return;
        }
        Cursor value2 = this.LIZIZ.g.getValue();
        if (value2 != null && value2.getCount() > 0) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("showBelow swapCursor albumList = ");
            sb5.append(value2);
            MediaChooseHelper.LIZIZ(StringBuilderCache.release(sb5));
            RecyclerView.Adapter<? extends RecyclerView.ViewHolder> adapter2 = this.LIZLLL;
            if (adapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                adapter2 = null;
            }
            if (!(adapter2 instanceof C567080M5v) || (c0m6t = (C0M6T) adapter2) == null) {
                return;
            }
            c0m6t.LLLLLJIL(value2);
            return;
        }
        C1745020vOz.LIZIZ(this.LIZ, R.string.__res_0x7f113b1f, 0, 12);
    }

    public static void LIZIZ(C567100M5x c567100M5x) {
        c567100M5x.LIZ(false, null);
    }

    public final boolean LIZLLL(int i, View anchorView) {
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        if (this.LIZ.isFinishing() || isShowing()) {
            return false;
        }
        LIZJ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(this, anchorView, 8388659, 0, i);
        LIZ(true, null);
        return true;
    }

    public final void LIZ(final boolean z, final MediaAlbum2 mediaAlbum2) {
        float f;
        Animator animator;
        Animator animator2 = this.LJ;
        if (animator2 != null && animator2.isRunning() && (animator = this.LJ) != null) {
            animator.cancel();
        }
        float f2 = 0.0f;
        if (z) {
            f = -getHeight();
        } else {
            f = 0.0f;
            f2 = -getHeight();
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(getContentView(), "translationY", f, f2);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0M5y
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                MediaChooseViewModel2 mediaChooseViewModel2;
                NextLiveData<MediaAlbum2> nextLiveDataTl1;
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (mediaAlbum2 != null && (mediaChooseViewModel2 = this.LIZIZ) != null && (nextLiveDataTl1 = mediaChooseViewModel2.tl1()) != null) {
                    nextLiveDataTl1.setValue(mediaAlbum2);
                }
                View contentView = this.getContentView();
                if ((!z) && contentView != null) {
                    final C567100M5x c567100M5x = this;
                    TimonTransmit.android_view_View_postDelayed(contentView, new Runnable() { // from class: X.0M5z
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c567100M5x);
                        }
                    }, 10L);
                }
            }
        });
        objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        objectAnimatorOfFloat.setDuration(200L);
        objectAnimatorOfFloat.start();
        this.LJ = objectAnimatorOfFloat;
    }

    public C567100M5x(FragmentActivity activity, MediaChooseViewModel2 viewModel, int i) {
        RecyclerView.Adapter<? extends RecyclerView.ViewHolder> c567090M5w;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.LIZ = activity;
        this.LIZIZ = viewModel;
        LayoutInflater layoutInflaterLIZJ = IMMediaAlbumLargeFontExpKt.LIZJ(activity);
        if (layoutInflaterLIZJ == null) {
            layoutInflaterLIZJ = activity.getLayoutInflater();
            Intrinsics.checkNotNullExpressionValue(layoutInflaterLIZJ, "getLayoutInflater(...)");
        }
        RecyclerView.Adapter<? extends RecyclerView.ViewHolder> adapter = null;
        setContentView(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterLIZJ, R.layout.__res_0x7f0d1b10, null, false));
        setWidth(-1);
        setHeight(i);
        final MediaAlbumMenu2$initView$1 mediaAlbumMenu2$initView$1 = new MediaAlbumMenu2$initView$1(this);
        if (ImAlbumRefactorExp.LIZ()) {
            c567090M5w = new C567090M5w(mediaAlbumMenu2$initView$1);
        } else {
            c567090M5w = new C0M6T<C567070M5u>(mediaAlbumMenu2$initView$1) { // from class: X.0M5v
                public final Function1<MediaAlbum2, Unit> d;

                @Override // X.C0M6T
                public final int LLLLJI(Cursor cursor) {
                    return 0;
                }

                /* JADX WARN: Multi-variable type inference failed */
                {
                    Intrinsics.checkNotNullParameter(mediaAlbumMenu2$initView$1, "openAlbum");
                    this.d = mediaAlbumMenu2$initView$1;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i2) throws Throwable {
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d18e4, parent, false);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                    return new C567070M5u(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.d);
                }

                @Override // X.C0M6T
                public final void LLLLLILLIL(RecyclerView.ViewHolder viewHolder, Cursor cursor, int i2) {
                    C567070M5u holder = (C567070M5u) viewHolder;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    if (cursor != null) {
                        String str = MediaAlbum2.h;
                        holder.l2(C439630H5q.LIZLLL(cursor));
                    }
                }
            };
        }
        this.LIZLLL = c567090M5w;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.cj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LIZJ = recyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(activity, 1, false));
        RecyclerView recyclerView2 = this.LIZJ;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView2 = null;
        }
        RecyclerView.Adapter<? extends RecyclerView.ViewHolder> adapter2 = this.LIZLLL;
        if (adapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            adapter = adapter2;
        }
        recyclerView2.setAdapter(adapter);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MediaAlbumMenu2 maxHeight ");
        sb.append(i);
        C566920M5f.LIZ(StringBuilderCache.release(sb));
    }
}
