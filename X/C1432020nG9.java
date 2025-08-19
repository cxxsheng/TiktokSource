package X;

import Y.AOSubscribeS197S0300000_30;
import Y.AOSubscribeS371S0200000_30;
import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.api.LiveEffectScene;
import com.bytedance.android.live.effect.base.setting.LiveEffectSettings;
import com.bytedance.android.live.effect.sticker.MultiAnchorEffectHelper;
import com.bytedance.android.live.effect.sticker.presenter.LiveEffectAigcTaskManager;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IIsTagNeedUpdatedListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* renamed from: X.0nG9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1432020nG9 extends RecyclerView.Adapter<C1432040nGB> implements InterfaceC1435540nLp {
    public static final /* synthetic */ int w = 0;
    public final LiveEffectContextFactoryDelegate$Type a;
    public final InterfaceC1432340nGf b;
    public final LiveEffectScene c;
    public final String d;
    public final int e;
    public final String f;
    public long g;
    public final List<Sticker> h;
    public final List<Long> i;
    public InterfaceC1360980lPZ j;
    public Sticker k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public int f3319m;
    public boolean n;
    public boolean o;
    public final Map<Long, Long> p;
    public boolean q;
    public int r;
    public C1431610nFU s;

    /* renamed from: t, reason: collision with root package name */
    public Function1<? super Integer, Unit> f3320t;
    public final Lazy u;
    public final List<Sticker> v;

    public final LiveEffectAigcTaskManager LLLLLIL() {
        Object value = this.u.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (LiveEffectAigcTaskManager) value;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.h).size();
    }

    @Override // X.InterfaceC1435540nLp
    public final void LLJJI(Sticker sticker) {
        if (sticker == null) {
            return;
        }
        int iIndexOf = ((ArrayList) this.i).indexOf(Long.valueOf(sticker.getId()));
        if (iIndexOf >= 0) {
            notifyItemChanged(iIndexOf, "payload");
        }
    }

    public final void LLLLIL(List<? extends Effect> effects) {
        Intrinsics.checkNotNullParameter(effects, "effects");
        if (this.q) {
            return;
        }
        this.q = true;
        ((ArrayList) this.h).clear();
        ((ArrayList) this.i).clear();
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = -1;
        Observable.create(new AOSubscribeS197S0300000_30(effects, this, intRef, 0)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<Boolean>() { // from class: X.0liZ
            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.Observer
            public final void onComplete() {
                Function1<? super Integer, Unit> function1;
                this.a.notifyDataSetChanged();
                int i = intRef.element;
                if (i >= 0 && (function1 = this.a.f3320t) != null) {
                    function1.invoke(Integer.valueOf(i));
                }
                this.a.q = false;
            }

            @Override // io.reactivex.Observer
            public final /* bridge */ /* synthetic */ void onNext(Boolean bool) {
                bool.booleanValue();
            }
        });
    }

    public final void LLLLL(List<? extends Effect> insertStickerList) {
        String str;
        Intrinsics.checkNotNullParameter(insertStickerList, "insertStickerList");
        ((ArrayList) this.v).clear();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(insertStickerList, 10));
        Iterator<? extends Effect> it = insertStickerList.iterator();
        while (it.hasNext()) {
            Sticker stickerLIZIZ = C1434660nKP.LIZIZ(it.next());
            if (C270180Abd.LIZ(MultiAnchorEffectHelper.LJIIJ, 4)) {
                str = "对方在用";
            } else {
                str = "主播在用";
            }
            stickerLIZIZ.setTopTips(str);
            arrayList.add(stickerLIZIZ);
        }
        ((ArrayList) this.v).addAll(arrayList);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder.getAdapterPosition() >= 0 && holder.getAdapterPosition() < ((ArrayList) this.h).size()) {
            Sticker sticker = (Sticker) ((ArrayList) this.h).get(holder.getAdapterPosition());
            C1436560nNT c1436560nNTLJFF = C1428190n9y.LJFF(this.c);
            LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type = LiveEffectContextFactoryDelegate$Type.DEFAULT;
            HashMap map = (HashMap) ((SparseArray) c1436560nNTLJFF.LIZ(liveEffectContextFactoryDelegate$Type)).get(this.e);
            if (map != null) {
                map.remove(String.valueOf(sticker.getId()));
            }
            int i = this.e;
            Integer num = (Integer) C1428190n9y.LIZIZ(this.c).LIZ(liveEffectContextFactoryDelegate$Type);
            if (num != null && i == num.intValue()) {
                ((HashMap) C1428190n9y.LIZJ(this.c).LIZ(liveEffectContextFactoryDelegate$Type)).remove(String.valueOf(sticker.getId()));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0082  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewAttachedToWindow(androidx.recyclerview.widget.RecyclerView.ViewHolder r20) {
        /*
            Method dump skipped, instructions count: 494
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1432020nG9.onViewAttachedToWindow(androidx.recyclerview.widget.RecyclerView$ViewHolder):void");
    }

    public final void LLLLLLL(C10859046k c10859046k, boolean z) {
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
        return new C1432040nGB(new C04F6(context));
    }

    public static void LLLLLLLLLL(C1432040nGB c1432040nGB, Sticker sticker) {
        String topTips = sticker.getTopTips();
        if (topTips != null && topTips.length() != 0) {
            TextView textView = c1432040nGB.h;
            if (textView != null) {
                textView.setVisibility(0);
                c1432040nGB.h.setText(sticker.getTopTips());
                return;
            }
            return;
        }
        TextView textView2 = c1432040nGB.h;
        if (textView2 == null) {
            return;
        }
        textView2.setVisibility(8);
    }

    @Override // X.InterfaceC1435540nLp
    public final void LJZI(final Sticker sticker, final String str) {
        if (sticker == null) {
            return;
        }
        if (sticker.isAigcSticker()) {
            if (!LLLLLIL().LJIIJ) {
                LLLLLIL().LJIIJJI(new InterfaceC1418710mug() { // from class: X.0nFl
                    @Override // X.InterfaceC1418710mug
                    public final void onFail() {
                        this.LJJLIIIJILLIZJL(str, sticker, null);
                    }

                    @Override // X.InterfaceC1418710mug
                    public final void onSuccess() {
                        C1432020nG9.LLLLLJIL(sticker, str, this);
                    }
                });
                return;
            } else {
                LLLLLJIL(sticker, str, this);
                return;
            }
        }
        LLLLLJIL(sticker, str, this);
    }

    public final void LLLLLJLJLL(Sticker sticker, IIsTagNeedUpdatedListener iIsTagNeedUpdatedListener) {
        List<String> tags;
        List<String> tags2 = sticker.getTags();
        if (tags2 != null && !tags2.isEmpty() && (tags = sticker.getTags()) != null && tags.contains("new")) {
            this.b.y4(sticker.getRealId(), sticker.getTagsUpdatedAt(), iIsTagNeedUpdatedListener);
        } else {
            iIsTagNeedUpdatedListener.onTagNeedNotUpdate();
        }
    }

    public final void LLLLLL(long j, Function1<? super Integer, Unit> function1) {
        if (function1 != null) {
            this.f3320t = function1;
        }
        int iIndexOf = ((ArrayList) this.i).indexOf(Long.valueOf(j));
        this.f3319m = iIndexOf;
        if (iIndexOf >= 0 && iIndexOf < ((ArrayList) this.i).size()) {
            notifyItemChanged(this.f3319m, "payload");
            Function1<? super Integer, Unit> function12 = this.f3320t;
            if (function12 != null) {
                function12.invoke(Integer.valueOf(this.f3319m));
            }
        }
        this.l = j;
    }

    public final void LLLLJI(List<? extends Effect> effects, final InterfaceC1372780lib interfaceC1372780lib) {
        Intrinsics.checkNotNullParameter(effects, "effects");
        if (this.q) {
            return;
        }
        this.q = true;
        ((ArrayList) this.h).clear();
        ((ArrayList) this.i).clear();
        if (true ^ this.v.isEmpty()) {
            for (Sticker sticker : this.v) {
                ((ArrayList) this.h).add(sticker);
                ((ArrayList) this.i).add(Long.valueOf(sticker.getId()));
            }
        }
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = -1;
        Observable.create(new AOSubscribeS197S0300000_30(effects, this, intRef, 1)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<Boolean>() { // from class: X.0lia
            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.Observer
            public final void onComplete() {
                Function1<? super Integer, Unit> function1;
                this.a.notifyDataSetChanged();
                C1432020nG9 c1432020nG9 = this.a;
                c1432020nG9.q = false;
                int i = intRef.element;
                if (i >= 0 && (function1 = c1432020nG9.f3320t) != null) {
                    function1.invoke(Integer.valueOf(i));
                }
                InterfaceC1372780lib interfaceC1372780lib2 = interfaceC1372780lib;
                if (interfaceC1372780lib2 != null) {
                    interfaceC1372780lib2.LIZ();
                }
            }

            @Override // io.reactivex.Observer
            public final /* bridge */ /* synthetic */ void onNext(Boolean bool) {
                bool.booleanValue();
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: LLLLLILLIL, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(final C1432040nGB holder, final int i) {
        IImageModel iImageModelLJ;
        int i2;
        boolean z;
        Intrinsics.checkNotNullParameter(holder, "holder");
        final Sticker sticker = (Sticker) ((ArrayList) this.h).get(i);
        if (!sticker.isDownloaded()) {
            Observable.create(new AOSubscribeS371S0200000_30(sticker, this, 5)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<Boolean>() { // from class: X.0nGF
                @Override // io.reactivex.Observer
                public final void onComplete() {
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                }

                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                }

                @Override // io.reactivex.Observer
                public final void onNext(Boolean bool) {
                    if (bool.booleanValue()) {
                        sticker.setDownloading(false);
                        sticker.setDownloaded(true);
                        View view = holder.e;
                        if (view != null) {
                            view.setVisibility(8);
                        }
                        View view2 = holder.d;
                        if (view2 != null) {
                            view2.setVisibility(8);
                        }
                    }
                }
            });
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
        boolean zIsAigcSticker = sticker.isAigcSticker();
        booleanRef.element = zIsAigcSticker;
        boolean z2 = false;
        if (zIsAigcSticker) {
            if ((!LLLLLIL().LJIIJ(sticker.getId()).isEmpty()) && LLLLLIL().LJIIIIZZ(sticker.getId())) {
                z = true;
            } else {
                z = false;
            }
            booleanRef2.element = z;
            if (!LLLLLIL().LJIIJ) {
                sticker.setDownloaded(false);
            }
            if (C1420890myC.LIZ[this.c.ordinal()] == 1) {
                if (!booleanRef2.element) {
                    View view = holder.a;
                    if (view != null) {
                        view.setVisibility(0);
                    }
                    C10859046k c10859046k = holder.g;
                    if (c10859046k != null) {
                        c10859046k.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061efb));
                    }
                } else {
                    View view2 = holder.a;
                    if (view2 != null) {
                        view2.setVisibility(4);
                    }
                    C10859046k c10859046k2 = holder.g;
                    if (c10859046k2 != null) {
                        c10859046k2.setTextColor(-1);
                    }
                }
            }
        } else {
            View view3 = holder.a;
            if (view3 != null) {
                view3.setVisibility(4);
            }
            C10859046k c10859046k3 = holder.g;
            if (c10859046k3 != null) {
                c10859046k3.setTextColor(-1);
            }
        }
        ImageView imageView = holder.b;
        C1484910odS icon = sticker.getIcon();
        if (icon != null) {
            iImageModelLJ = icon.LJ();
        } else {
            iImageModelLJ = null;
        }
        ImageUtil.LJ(imageView, iImageModelLJ, 0);
        View view4 = holder.e;
        int i3 = 8;
        if (view4 != null) {
            if (sticker.isDownloading()) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            view4.setVisibility(i2);
        }
        View view5 = holder.d;
        if (view5 != null) {
            if (!sticker.isDownloaded()) {
                i3 = 0;
            }
            view5.setVisibility(i3);
        }
        if (this.g == sticker.getId()) {
            z2 = true;
        }
        C10859046k c10859046k4 = holder.g;
        if (c10859046k4 != null) {
            c10859046k4.setText(sticker.getName());
        }
        LLLLLLLLL(holder, sticker, z2);
        LLLLLLLLLL(holder, sticker);
        LLLLLJLJLL(sticker, new IIsTagNeedUpdatedListener() { // from class: X.0nFe
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IIsTagNeedUpdatedListener
            public final void onTagNeedNotUpdate() {
                View view6 = holder.f;
                if (view6 != null) {
                    view6.setVisibility(8);
                }
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IIsTagNeedUpdatedListener
            public final void onTagNeedUpdate() {
                View view6 = holder.f;
                if (view6 != null) {
                    view6.setVisibility(0);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new View.OnClickListener() { // from class: X.0nFX
            @Override // android.view.View.OnClickListener
            public final void onClick(View view6) {
                ViewEventTracker.onViewClick(view6);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view6);
                } else {
                    OperateMonitor.onClick(view6, ViewOnClickListenerC1431640nFX.class.getName());
                    LIZ(this, view6);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:11:0x0095  */
            /* JADX WARN: Removed duplicated region for block: B:47:0x01c8  */
            /* JADX WARN: Removed duplicated region for block: B:50:0x01de  */
            /* JADX WARN: Removed duplicated region for block: B:53:0x01f7  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public static void LIZ(X.ViewOnClickListenerC1431640nFX r11, android.view.View r12) {
                /*
                    Method dump skipped, instructions count: 604
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC1431640nFX.LIZ(X.0nFX, android.view.View):void");
            }
        });
        SettingKey<Boolean> settingKey = LiveEffectSettings.LIVE_ANCHOR_PREVIEW_ENABLE_CAMPAIGN_EFFECT_INSERT;
        if (settingKey.getValue().booleanValue()) {
            long j = this.l;
            if (j > 0 && !this.n) {
                this.n = true;
                this.f3319m = ((ArrayList) this.i).indexOf(Long.valueOf(j));
                this.l = 0L;
            }
        }
        int i4 = this.f3319m;
        if (i4 >= 0 && i == i4) {
            if (!this.o || settingKey.getValue().booleanValue()) {
                if (((ArrayList) this.i).indexOf(Long.valueOf(this.g)) != this.f3319m) {
                    this.f3319m = -1;
                    TimonTransmit.android_view_View_post(holder.itemView, new Runnable() { // from class: X.0nGH
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.o = true;
                            holder.itemView.performClick();
                        }
                    });
                }
            }
        }
    }

    @Override // X.InterfaceC1435540nLp
    public final void LJJLIIIJILLIZJL(String str, Sticker sticker, ExceptionResult exceptionResult) {
        String str2;
        if (sticker == null) {
            return;
        }
        ToastUtil.centerToast(R.string.__res_0x7f119609);
        int iIndexOf = ((ArrayList) this.i).indexOf(Long.valueOf(sticker.getId()));
        if (iIndexOf >= 0) {
            sticker.setDownloaded(false);
            sticker.setDownloading(false);
            if (iIndexOf < ((ArrayList) this.h).size()) {
                ((ArrayList) this.h).set(iIndexOf, sticker);
            }
            notifyItemChanged(iIndexOf, "payload");
        }
        C1431610nFU c1431610nFU = this.s;
        if (c1431610nFU != null) {
            List<String> list = LiveEffectContext.LJII;
            InterfaceC1431570nFQ interfaceC1431570nFQ = (InterfaceC1431570nFQ) C1435400nLb.LIZ(this.a).LJI.getValue();
            if (this.r == 0) {
                str2 = "live_take_page";
            } else {
                str2 = "live_take_detail";
            }
            interfaceC1431570nFQ.LIZ(c1431610nFU, str2);
        }
    }

    public final void LLLLLLJ(long j, Sticker sticker, boolean z) {
        int iIntValue;
        long j2 = this.g;
        this.g = j;
        int iIndexOf = ((ArrayList) this.i).indexOf(Long.valueOf(j));
        if (sticker != null && iIndexOf >= 0 && iIndexOf < ((ArrayList) this.h).size()) {
            ((ArrayList) this.h).set(iIndexOf, sticker);
        }
        if (((ArrayList) this.i).contains(Long.valueOf(j2)) && j2 != this.g) {
            notifyItemChanged(((ArrayList) this.i).indexOf(Long.valueOf(j2)), "payload");
        }
        if (((ArrayList) this.i).contains(Long.valueOf(this.g))) {
            Integer num = (Integer) C1428190n9y.LIZIZ(this.c).LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT);
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            if (iIntValue != this.e || z) {
                notifyItemChanged(iIndexOf, "payload");
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLLLLLLL(X.C1432040nGB r5, com.bytedance.android.livesdkapi.depend.model.Sticker r6, boolean r7) {
        /*
            r4 = this;
            r1 = 4
            r3 = 0
            r2 = 1
            if (r7 == 0) goto L62
            android.view.View r0 = r5.c
            if (r0 == 0) goto Lc
            r0.setVisibility(r3)
        Lc:
            r6.setDownloaded(r2)
            android.view.View r0 = r5.d
            if (r0 == 0) goto L16
            r0.setVisibility(r1)
        L16:
            java.lang.String r0 = r6.getName()
            if (r0 == 0) goto L5c
            java.lang.String r0 = r6.getName()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r1 = r0.length()
            r0 = 5
            if (r1 <= r0) goto L5c
            X.046k r0 = r5.g
            r4.LLLLLLL(r0, r2)
        L2f:
            android.view.View r0 = r5.itemView
            r0.setFocusable(r2)
            android.view.View r0 = r5.itemView
            r0.setImportantForAccessibility(r2)
            android.view.View r2 = r5.itemView
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = r6.getName()
            if (r0 != 0) goto L47
            java.lang.String r0 = ""
        L47:
            r1.append(r0)
            if (r7 == 0) goto L59
            java.lang.String r0 = " 已选中"
        L4e:
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.setContentDescription(r0)
            return
        L59:
            java.lang.String r0 = " 未选中"
            goto L4e
        L5c:
            X.046k r0 = r5.g
            r4.LLLLLLL(r0, r3)
            goto L2f
        L62:
            android.view.View r0 = r5.c
            if (r0 == 0) goto L69
            r0.setVisibility(r1)
        L69:
            X.046k r0 = r5.g
            r4.LLLLLLL(r0, r3)
            goto L2f
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1432020nG9.LLLLLLLLL(X.0nGB, com.bytedance.android.livesdkapi.depend.model.Sticker, boolean):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List payloads) {
        int i2;
        C1432040nGB holder = (C1432040nGB) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            onBindViewHolder(holder, i);
            return;
        }
        Sticker sticker = (Sticker) ((ArrayList) this.h).get(i);
        View view = holder.e;
        int i3 = 8;
        boolean z = false;
        if (view != null) {
            if (sticker.isDownloading()) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            view.setVisibility(i2);
        }
        View view2 = holder.d;
        if (view2 != null) {
            if (!sticker.isDownloaded()) {
                i3 = 0;
            }
            view2.setVisibility(i3);
        }
        if (this.g == sticker.getId()) {
            z = true;
        }
        LLLLLLLLL(holder, sticker, z);
        if (!MultiAnchorEffectHelper.Companion.LJ().booleanValue()) {
            return;
        }
        LLLLLLLLLL(holder, sticker);
    }

    public static final void LLLLLJIL(Sticker sticker, String str, C1432020nG9 c1432020nG9) {
        boolean z = true;
        sticker.setDownloaded(true);
        sticker.setStickerPanel(str);
        if (c1432020nG9.p.containsKey(Long.valueOf(sticker.getId()))) {
            Long l = (Long) ((LinkedHashMap) c1432020nG9.p).get(Long.valueOf(sticker.getId()));
            if (l != null) {
                long jLongValue = l.longValue();
                int i = c1432020nG9.r;
                long id = sticker.getId();
                LiveEffectContextFactoryDelegate$Type type = c1432020nG9.a;
                Intrinsics.checkNotNullParameter(type, "type");
                HashMap<String, String> map = new HashMap<>();
                map.put("is_live", String.valueOf(i));
                map.put(Scene.SCENE_SERVICE, "sticker_download");
                map.put("live_type", "video_live");
                map.put("effect_id", String.valueOf(id));
                map.put("duration", String.valueOf(System.currentTimeMillis() - jLongValue));
                List<String> list = LiveEffectContext.LJII;
                C1435400nLb.LIZ(type).LJII().sendLog("livesdk_performance_anchor_bhv_monitor", map);
            }
        }
        Sticker sticker2 = c1432020nG9.k;
        if (sticker2 == null || sticker2.getId() != sticker.getId()) {
            z = false;
        }
        if (z) {
            long j = c1432020nG9.g;
            long id2 = sticker.getId();
            c1432020nG9.g = id2;
            int iIndexOf = ((ArrayList) c1432020nG9.i).indexOf(Long.valueOf(id2));
            if (iIndexOf >= 0 && iIndexOf < ((ArrayList) c1432020nG9.h).size()) {
                ((ArrayList) c1432020nG9.h).set(iIndexOf, sticker);
            }
            if (((ArrayList) c1432020nG9.i).contains(Long.valueOf(j))) {
                int iIndexOf2 = ((ArrayList) c1432020nG9.i).indexOf(Long.valueOf(j));
                if (iIndexOf2 >= 0) {
                    c1432020nG9.notifyItemChanged(iIndexOf2, "payload");
                }
            }
            C1431610nFU c1431610nFU = c1432020nG9.s;
            if (c1431610nFU != null) {
                c1431610nFU.LJI = System.currentTimeMillis();
                c1431610nFU.LJ = false;
                c1431610nFU.LIZIZ = sticker;
                if (str == null) {
                    str = "";
                }
                c1431610nFU.LIZJ = str;
            }
            InterfaceC1360980lPZ interfaceC1360980lPZ = c1432020nG9.j;
            if (interfaceC1360980lPZ != null) {
                interfaceC1360980lPZ.LIZ(sticker, c1432020nG9.s);
            }
        }
        int iIndexOf3 = ((ArrayList) c1432020nG9.i).indexOf(Long.valueOf(sticker.getId()));
        if (iIndexOf3 >= 0) {
            c1432020nG9.notifyItemChanged(iIndexOf3, "payload");
        }
    }

    public C1432020nG9(LiveEffectContextFactoryDelegate$Type type, InterfaceC1432340nGf presenter, LiveEffectScene scene, String pageName, int i) {
        String panel = C1431860nFt.LIZJ;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(panel, "panel");
        this.a = type;
        this.b = presenter;
        this.c = scene;
        this.d = pageName;
        this.e = i;
        this.f = panel;
        this.h = new ArrayList();
        this.i = new ArrayList();
        this.f3319m = -1;
        this.p = new LinkedHashMap();
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 516));
        this.v = new ArrayList();
    }
}
