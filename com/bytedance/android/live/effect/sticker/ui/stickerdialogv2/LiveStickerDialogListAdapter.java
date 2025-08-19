package com.bytedance.android.live.effect.sticker.ui.stickerdialogv2;

import X.C04F6;
import X.C10859046k;
import X.C1431410nFA;
import X.C1432060nGD;
import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.api.LiveEffectScene;
import com.bytedance.android.live.effect.sticker.ui.LiveStickerDialog;
import com.bytedance.android.live.effect.sticker.ui.stickerdialogv2.LiveStickerDialogListAdapter;
import com.bytedance.android.live.effect.sticker.viewmodel.StickerDataViewModel;
import com.bytedance.android.live.effect.sticker.viewmodel.StickerDialogUIViewModel;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes25.dex */
public final class LiveStickerDialogListAdapter extends RecyclerView.Adapter<C1432060nGD> {
    public final LiveEffectContextFactoryDelegate$Type a;
    public final LiveEffectScene b;
    public final String c;
    public final String d;
    public final WeakReference<RecyclerView> e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final List<Sticker> i;
    public final List<Long> j;
    public long k;

    public final StickerDialogUIViewModel LLLLJI() {
        return (StickerDialogUIViewModel) C1431410nFA.LIZ(this.b, StickerDialogUIViewModel.class);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.i).size();
    }

    public final void LLLLLILLIL() {
        Sticker value;
        long id;
        long j;
        int iIndexOf;
        MutableLiveData<Sticker> mutableLiveData;
        StickerDialogUIViewModel stickerDialogUIViewModelLLLLJI = LLLLJI();
        if (stickerDialogUIViewModelLLLLJI != null && (mutableLiveData = stickerDialogUIViewModelLLLLJI.n) != null) {
            value = mutableLiveData.getValue();
            if (value != null) {
                id = value.getId();
            }
            j = this.k;
            this.k = id;
            iIndexOf = ((ArrayList) this.j).indexOf(Long.valueOf(id));
            if (value != null && iIndexOf >= 0 && iIndexOf < ((ArrayList) this.i).size()) {
                ((ArrayList) this.i).set(iIndexOf, value);
            }
            if (((ArrayList) this.j).contains(Long.valueOf(j)) && j != this.k) {
                notifyItemChanged(((ArrayList) this.j).indexOf(Long.valueOf(j)), "payload");
            }
            if (!((ArrayList) this.j).contains(Long.valueOf(this.k)) && j != this.k) {
                notifyItemChanged(iIndexOf, "payload");
                return;
            }
        }
        value = null;
        id = 0;
        j = this.k;
        this.k = id;
        iIndexOf = ((ArrayList) this.j).indexOf(Long.valueOf(id));
        if (value != null) {
            ((ArrayList) this.i).set(iIndexOf, value);
        }
        if (((ArrayList) this.j).contains(Long.valueOf(j))) {
            notifyItemChanged(((ArrayList) this.j).indexOf(Long.valueOf(j)), "payload");
        }
        if (!((ArrayList) this.j).contains(Long.valueOf(this.k))) {
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        final C1432060nGD holder = (C1432060nGD) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        TimonTransmit.android_view_View_post(holder.itemView, new Runnable() { // from class: X.0nG3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RecyclerView.LayoutManager layoutManager;
                LinearLayoutManager linearLayoutManager;
                Sticker sticker;
                EffectCategoryModel effectCategoryModelDl1;
                EffectCategoryModel effectCategoryModelCl1;
                String key;
                String name;
                String name2;
                String key2;
                RecyclerView recyclerView = this.a.e.get();
                String key3 = null;
                if (recyclerView != null) {
                    layoutManager = recyclerView.getLayoutManager();
                } else {
                    layoutManager = null;
                }
                if (layoutManager instanceof GridLayoutManager) {
                    linearLayoutManager = (LinearLayoutManager) layoutManager;
                } else {
                    linearLayoutManager = null;
                }
                int adapterPosition = holder.getAdapterPosition();
                if (linearLayoutManager != null && adapterPosition != -1) {
                    int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                    int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
                    if (iFindFirstVisibleItemPosition <= adapterPosition && adapterPosition <= iFindLastVisibleItemPosition && (sticker = (Sticker) CollectionsKt___CollectionsKt.getOrNull(this.a.i, holder.getAdapterPosition())) != null) {
                        LiveStickerDialogListAdapter liveStickerDialogListAdapter = this.a;
                        C1432060nGD c1432060nGD = holder;
                        StickerDialogUIViewModel stickerDialogUIViewModelLLLLJI = liveStickerDialogListAdapter.LLLLJI();
                        if (stickerDialogUIViewModelLLLLJI != null) {
                            String tabKey = liveStickerDialogListAdapter.c;
                            int adapterPosition2 = c1432060nGD.getAdapterPosition();
                            Intrinsics.checkNotNullParameter(tabKey, "tabKey");
                            if (((LinkedHashMap) stickerDialogUIViewModelLLLLJI.r).get(tabKey) == null) {
                                stickerDialogUIViewModelLLLLJI.r.put(tabKey, new HashMap<>());
                            }
                            HashMap map = (HashMap) ((LinkedHashMap) stickerDialogUIViewModelLLLLJI.r).get(tabKey);
                            if (map != null && map.containsKey(String.valueOf(sticker.getId()))) {
                                return;
                            }
                            HashMap map2 = (HashMap) ((LinkedHashMap) stickerDialogUIViewModelLLLLJI.r).get(tabKey);
                            if (map2 != null) {
                                map2.put(String.valueOf(sticker.getId()), new C1431880nFv(sticker.getId(), adapterPosition2, sticker.getStickerType()));
                            }
                            StickerDataViewModel stickerDataViewModelBl1 = stickerDialogUIViewModelLLLLJI.bl1();
                            if (stickerDataViewModelBl1 != null) {
                                effectCategoryModelDl1 = stickerDataViewModelBl1.dl1();
                            } else {
                                effectCategoryModelDl1 = null;
                            }
                            StickerDataViewModel stickerDataViewModelBl12 = stickerDialogUIViewModelLLLLJI.bl1();
                            if (stickerDataViewModelBl12 != null) {
                                effectCategoryModelCl1 = stickerDataViewModelBl12.cl1();
                            } else {
                                effectCategoryModelCl1 = null;
                            }
                            if (effectCategoryModelDl1 != null) {
                                key = effectCategoryModelDl1.getKey();
                            } else {
                                key = null;
                            }
                            if (!Intrinsics.areEqual(key, tabKey)) {
                                if (effectCategoryModelCl1 != null) {
                                    key2 = effectCategoryModelCl1.getKey();
                                } else {
                                    key2 = null;
                                }
                                if (!Intrinsics.areEqual(key2, tabKey)) {
                                    if (effectCategoryModelDl1 != null) {
                                        key3 = effectCategoryModelDl1.getKey();
                                    }
                                    if (!Intrinsics.areEqual(key3, LiveStickerDialog.Companion.SpecialTabType.SEARCH.getTabKey()) || !Intrinsics.areEqual(tabKey, "search_0") || !stickerDialogUIViewModelLLLLJI.al1().getValue().booleanValue()) {
                                        return;
                                    }
                                }
                            }
                            C1431880nFv c1431880nFv = new C1431880nFv(sticker.getId(), adapterPosition2, sticker.getStickerType());
                            String str = "";
                            if (effectCategoryModelDl1 == null || (name = effectCategoryModelDl1.getName()) == null) {
                                name = "";
                            }
                            if (effectCategoryModelCl1 != null && (name2 = effectCategoryModelCl1.getName()) != null) {
                                str = name2;
                            }
                            stickerDialogUIViewModelLLLLJI.el1(c1431880nFv, name, str);
                        }
                    }
                }
            }
        });
    }

    public final void LLLLLIL(Sticker sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        int iIndexOf = ((ArrayList) this.j).indexOf(Long.valueOf(sticker.getId()));
        if (iIndexOf >= 0) {
            ((ArrayList) this.i).set(iIndexOf, sticker);
            notifyItemChanged(iIndexOf, "payload");
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        StickerDialogUIViewModel stickerDialogUIViewModelLLLLJI;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        Sticker sticker = (Sticker) CollectionsKt___CollectionsKt.getOrNull(this.i, holder.getAdapterPosition());
        if (sticker != null && (stickerDialogUIViewModelLLLLJI = LLLLJI()) != null) {
            String tabKey = this.c;
            Intrinsics.checkNotNullParameter(tabKey, "tabKey");
            HashMap map = (HashMap) ((LinkedHashMap) stickerDialogUIViewModelLLLLJI.r).get(tabKey);
            if (map != null) {
                map.remove(String.valueOf(sticker.getId()));
            }
        }
    }

    public final void LLLLIL(List<Sticker> data) {
        long id;
        MutableLiveData<Sticker> mutableLiveData;
        Sticker value;
        Intrinsics.checkNotNullParameter(data, "data");
        StickerDialogUIViewModel stickerDialogUIViewModelLLLLJI = LLLLJI();
        if (stickerDialogUIViewModelLLLLJI != null && (mutableLiveData = stickerDialogUIViewModelLLLLJI.n) != null && (value = mutableLiveData.getValue()) != null) {
            id = value.getId();
        } else {
            id = 0;
        }
        this.k = id;
        ((ArrayList) this.i).clear();
        ((ArrayList) this.i).addAll(data);
        ((ArrayList) this.j).clear();
        List<Long> list = this.j;
        List<Sticker> list2 = this.i;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator it = ((ArrayList) list2).iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((Sticker) it.next()).getId()));
        }
        ((ArrayList) list).addAll(arrayList);
        notifyDataSetChanged();
    }

    public final void LLLLLJLJLL(C10859046k c10859046k, boolean z) {
        TextUtils.TruncateAt truncateAt;
        int i;
        if (c10859046k != null) {
            c10859046k.setMarqueeEnable(z);
            c10859046k.setSelected(z);
            if (z) {
                truncateAt = TextUtils.TruncateAt.MARQUEE;
            } else {
                truncateAt = null;
            }
            c10859046k.setEllipsize(truncateAt);
            if (z) {
                i = 8388611;
            } else {
                i = 17;
            }
            c10859046k.setGravity(i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new C1432060nGD(new C04F6(context));
    }

    public static void LLLLLJIL(Sticker sticker, C1432060nGD c1432060nGD) {
        int i;
        View view = c1432060nGD.e;
        int i2 = 0;
        if (view != null) {
            if (sticker.isDownloading()) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
        }
        View view2 = c1432060nGD.d;
        if (view2 != null) {
            if (sticker.isDownloaded()) {
                i2 = 8;
            }
            view2.setVisibility(i2);
        }
    }

    public static void LLLLLLJ(Sticker sticker, C1432060nGD c1432060nGD) {
        if (sticker.getTopTips().length() > 0) {
            TextView textView = c1432060nGD.h;
            if (textView != null) {
                textView.setVisibility(0);
                c1432060nGD.h.setText(sticker.getTopTips());
                return;
            }
            return;
        }
        TextView textView2 = c1432060nGD.h;
        if (textView2 == null) {
            return;
        }
        textView2.setVisibility(8);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLLLL(com.bytedance.android.livesdkapi.depend.model.Sticker r7, X.C1432060nGD r8) {
        /*
            r6 = this;
            long r3 = r6.k
            long r1 = r7.getId()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            r4 = 0
            r2 = 1
            if (r0 != 0) goto L7b
            r5 = 1
        Ld:
            java.lang.String r3 = ""
            r1 = 4
            if (r5 == 0) goto L6e
            android.view.View r0 = r8.c
            if (r0 == 0) goto L19
            r0.setVisibility(r4)
        L19:
            r7.setDownloaded(r2)
            android.view.View r0 = r8.d
            if (r0 == 0) goto L23
            r0.setVisibility(r1)
        L23:
            java.lang.String r0 = r7.getName()
            if (r0 == 0) goto L68
            java.lang.String r0 = r7.getName()
            if (r0 != 0) goto L30
            r0 = r3
        L30:
            int r1 = r0.length()
            r0 = 5
            if (r1 <= r0) goto L68
            X.046k r0 = r8.g
            r6.LLLLLJLJLL(r0, r2)
        L3c:
            android.view.View r0 = r8.itemView
            r0.setFocusable(r2)
            android.view.View r0 = r8.itemView
            r0.setImportantForAccessibility(r2)
            android.view.View r2 = r8.itemView
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = r7.getName()
            if (r0 == 0) goto L53
            r3 = r0
        L53:
            r1.append(r3)
            if (r5 == 0) goto L65
            java.lang.String r0 = " 已选中"
        L5a:
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.setContentDescription(r0)
            return
        L65:
            java.lang.String r0 = " 未选中"
            goto L5a
        L68:
            X.046k r0 = r8.g
            r6.LLLLLJLJLL(r0, r4)
            goto L3c
        L6e:
            android.view.View r0 = r8.c
            if (r0 == 0) goto L75
            r0.setVisibility(r1)
        L75:
            X.046k r0 = r8.g
            r6.LLLLLJLJLL(r0, r4)
            goto L3c
        L7b:
            r5 = 0
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.effect.sticker.ui.stickerdialogv2.LiveStickerDialogListAdapter.LLLLLL(com.bytedance.android.livesdkapi.depend.model.Sticker, X.0nGD):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00cd  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: LLLLL, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(final X.C1432060nGD r10, int r11) {
        /*
            r9 = this;
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.util.List<com.bytedance.android.livesdkapi.depend.model.Sticker> r0 = r9.i
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.lang.Object r3 = r0.get(r11)
            com.bytedance.android.livesdkapi.depend.model.Sticker r3 = (com.bytedance.android.livesdkapi.depend.model.Sticker) r3
            X.0odS r0 = r3.getIcon()
            r6 = 0
            if (r0 == 0) goto L1f
            com.bytedance.android.live.api.IImageModel r1 = r0.LJ()
            android.widget.ImageView r0 = r10.b
            com.bytedance.android.live.core.utils.ImageUtil.LJ(r0, r1, r6)
        L1f:
            X.046k r1 = r10.g
            if (r1 == 0) goto L2a
            java.lang.String r0 = r3.getName()
            r1.setText(r0)
        L2a:
            boolean r0 = r3.isAigcSticker()
            r2 = 1
            r4 = -1
            r5 = 4
            if (r0 == 0) goto Lcf
            kotlin.Lazy r0 = r9.g
            java.lang.Object r0 = r0.getValue()
            java.lang.String r8 = "getValue(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r8)
            com.bytedance.android.live.effect.sticker.presenter.LiveEffectAigcTaskManager r0 = (com.bytedance.android.live.effect.sticker.presenter.LiveEffectAigcTaskManager) r0
            boolean r0 = r0.LJIIJ
            if (r0 != 0) goto L47
            r3.setDownloaded(r6)
        L47:
            kotlin.Lazy r0 = r9.g
            java.lang.Object r7 = r0.getValue()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r8)
            com.bytedance.android.live.effect.sticker.presenter.LiveEffectAigcTaskManager r7 = (com.bytedance.android.live.effect.sticker.presenter.LiveEffectAigcTaskManager) r7
            long r0 = r3.getId()
            java.util.List r0 = r7.LJIIJ(r0)
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto Lcd
            kotlin.Lazy r0 = r9.g
            java.lang.Object r7 = r0.getValue()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r8)
            com.bytedance.android.live.effect.sticker.presenter.LiveEffectAigcTaskManager r7 = (com.bytedance.android.live.effect.sticker.presenter.LiveEffectAigcTaskManager) r7
            long r0 = r3.getId()
            boolean r0 = r7.LJIIIIZZ(r0)
            if (r0 == 0) goto Lcd
            r7 = 1
        L78:
            com.bytedance.android.live.effect.api.LiveEffectScene r0 = r9.b
            int[] r1 = X.C1420900myD.LIZ
            int r0 = r0.ordinal()
            r0 = r1[r0]
            if (r0 != r2) goto L9b
            if (r7 != 0) goto Lbe
            android.view.View r0 = r10.a
            if (r0 == 0) goto L8d
            r0.setVisibility(r6)
        L8d:
            X.046k r1 = r10.g
            if (r1 == 0) goto L9b
            r0 = 2131107579(0x7f061efb, float:1.7827741E38)
            int r0 = X.C1621630sBy.LJ(r0)
            r1.setTextColor(r0)
        L9b:
            kotlin.Lazy r0 = r9.f
            java.lang.Object r1 = r0.getValue()
            X.0nGU r1 = (X.InterfaceC1432230nGU) r1
            X.0nGI r0 = new X.0nGI
            r0.<init>()
            r1.LJIIIIZZ(r3, r2, r0)
            r9.LLLLLL(r3, r10)
            LLLLLLJ(r3, r10)
            android.view.View r2 = r10.itemView
            Y.ACListenerS16S0200000_2 r1 = new Y.ACListenerS16S0200000_2
            r0 = 78
            r1.<init>(r9, r3, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
            return
        Lbe:
            android.view.View r0 = r10.a
            if (r0 == 0) goto Lc5
            r0.setVisibility(r5)
        Lc5:
            X.046k r0 = r10.g
            if (r0 == 0) goto L9b
            r0.setTextColor(r4)
            goto L9b
        Lcd:
            r7 = 0
            goto L78
        Lcf:
            android.view.View r0 = r10.a
            if (r0 == 0) goto Ld6
            r0.setVisibility(r5)
        Ld6:
            X.046k r0 = r10.g
            if (r0 == 0) goto L9b
            r0.setTextColor(r4)
            goto L9b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.effect.sticker.ui.stickerdialogv2.LiveStickerDialogListAdapter.onBindViewHolder(X.0nGD, int):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List payloads) {
        C1432060nGD holder = (C1432060nGD) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            onBindViewHolder(holder, i);
            return;
        }
        Sticker sticker = (Sticker) ((ArrayList) this.i).get(i);
        LLLLLJIL(sticker, holder);
        LLLLLL(sticker, holder);
        LLLLLLJ(sticker, holder);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS16S0200000_2(this, sticker, 78));
    }

    public LiveStickerDialogListAdapter(LiveEffectContextFactoryDelegate$Type type, LiveEffectScene scene, String tabKey, String parentTabKey, WeakReference<RecyclerView> recyclerViewWeakReference) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(tabKey, "tabKey");
        Intrinsics.checkNotNullParameter(parentTabKey, "parentTabKey");
        Intrinsics.checkNotNullParameter(recyclerViewWeakReference, "recyclerViewWeakReference");
        this.a = type;
        this.b = scene;
        this.c = tabKey;
        this.d = parentTabKey;
        this.e = recyclerViewWeakReference;
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 532));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 531));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 533));
        this.i = new ArrayList();
        this.j = new ArrayList();
    }
}
