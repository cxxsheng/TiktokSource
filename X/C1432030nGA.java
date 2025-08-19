package X;

import Y.ACListenerS18S0201000_30;
import Y.ACListenerS41S0200000_29;
import Y.AOSubscribeS370S0200000_29;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IIsTagNeedUpdatedListener;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nGA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1432030nGA extends RecyclerView.Adapter<C1432050nGC> implements InterfaceC1435540nLp {
    public final LiveEffectContextFactoryDelegate$Type a;
    public final InterfaceC1432340nGf b;
    public final String c;
    public long d;
    public final List<Sticker> e;
    public final List<Long> f;
    public InterfaceC1360980lPZ g;
    public InterfaceC1432120nGJ h;
    public Sticker i;
    public final List<Long> j;
    public final Map<Long, Long> k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final HashSet<Integer> f3321m;
    public boolean n;
    public C1431610nFU o;
    public final List<Sticker> p;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.e).size();
    }

    @Override // X.InterfaceC1435540nLp
    public final void LLJJI(Sticker sticker) {
        if (sticker == null) {
            return;
        }
        int iIndexOf = ((ArrayList) this.f).indexOf(Long.valueOf(sticker.getId()));
        if (iIndexOf >= 0) {
            notifyItemChanged(iIndexOf, 1);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        this.f3321m.remove(Integer.valueOf(holder.getAdapterPosition()));
    }

    public final void LLLLL(C10859046k c10859046k, boolean z) {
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
        return new C1432050nGC(new C04F6(context));
    }

    public final void LLLLJI(Sticker sticker, IIsTagNeedUpdatedListener iIsTagNeedUpdatedListener) {
        List<String> tags;
        List<String> tags2 = sticker.getTags();
        if (tags2 != null && !tags2.isEmpty() && (tags = sticker.getTags()) != null && tags.contains("new")) {
            this.b.y4(sticker.getRealId(), sticker.getTagsUpdatedAt(), iIsTagNeedUpdatedListener);
        } else {
            iIsTagNeedUpdatedListener.onTagNeedNotUpdate();
        }
    }

    @Override // X.InterfaceC1435540nLp
    public final void LJZI(Sticker sticker, String str) {
        if (sticker == null) {
            return;
        }
        sticker.setDownloaded(true);
        sticker.setStickerPanel(str);
        Sticker sticker2 = this.i;
        if (sticker2 != null && sticker2.getId() == sticker.getId()) {
            long j = this.d;
            long id = sticker.getId();
            this.d = id;
            List<Sticker> list = this.e;
            ArrayList arrayList = (ArrayList) list;
            arrayList.set(((ArrayList) this.f).indexOf(Long.valueOf(id)), sticker);
            if (((ArrayList) this.f).contains(Long.valueOf(j))) {
                int iIndexOf = ((ArrayList) this.f).indexOf(Long.valueOf(j));
                if (iIndexOf >= 0) {
                    notifyItemChanged(iIndexOf, 1);
                }
            }
            C1431610nFU c1431610nFU = this.o;
            if (c1431610nFU != null) {
                c1431610nFU.LJI = System.currentTimeMillis();
                c1431610nFU.LJ = false;
                c1431610nFU.LIZIZ = sticker;
                if (str == null) {
                    str = "";
                }
                c1431610nFU.LIZJ = str;
            }
            InterfaceC1360980lPZ interfaceC1360980lPZ = this.g;
            if (interfaceC1360980lPZ != null) {
                interfaceC1360980lPZ.LIZ(sticker, this.o);
            }
        }
        if (((ArrayList) this.j).contains(Long.valueOf(sticker.getId()))) {
            int iIndexOf2 = ((ArrayList) this.f).indexOf(Long.valueOf(sticker.getId()));
            if (iIndexOf2 >= 0 && iIndexOf2 < ((ArrayList) this.e).size()) {
                ((ArrayList) this.e).set(iIndexOf2, sticker);
            }
            ((ArrayList) this.j).remove(Long.valueOf(sticker.getId()));
        }
        int iIndexOf3 = ((ArrayList) this.f).indexOf(Long.valueOf(sticker.getId()));
        if (iIndexOf3 >= 0) {
            notifyItemChanged(iIndexOf3, 1);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: LLLLIL, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(final C1432050nGC holder, int i) {
        IImageModel iImageModelLJ;
        boolean z;
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(holder, "holder");
        int i4 = 0;
        if (i == 0) {
            C10859046k c10859046k = holder.f;
            if (c10859046k != null) {
                c10859046k.setText("无");
            }
            ImageView imageView = holder.a;
            if (imageView != null) {
                imageView.setImageResource(R.drawable.__res_0x7f08670c);
            }
            View view = holder.d;
            if (view != null) {
                view.setVisibility(4);
            }
            View view2 = holder.c;
            if (view2 != null) {
                view2.setVisibility(4);
            }
            View view3 = holder.e;
            if (view3 != null) {
                view3.setVisibility(4);
            }
            View view4 = holder.b;
            if (view4 != null) {
                if (this.d != 0) {
                    i4 = 4;
                }
                view4.setVisibility(i4);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS41S0200000_29(this, holder, 3));
            return;
        }
        final Sticker sticker = (Sticker) ((ArrayList) this.e).get(i);
        if (sticker == null) {
            return;
        }
        if (!sticker.isDownloaded()) {
            Observable.create(new AOSubscribeS370S0200000_29(this, sticker, 0)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<Boolean>() { // from class: X.0nGE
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
                        View view5 = holder.d;
                        if (view5 != null) {
                            view5.setVisibility(8);
                        }
                        View view6 = holder.c;
                        if (view6 != null) {
                            view6.setVisibility(8);
                        }
                    }
                }
            });
        }
        ImageView imageView2 = holder.a;
        C1484910odS icon = sticker.getIcon();
        if (icon != null) {
            iImageModelLJ = icon.LJ();
        } else {
            iImageModelLJ = null;
        }
        ImageUtil.LJ(imageView2, iImageModelLJ, 0);
        View view5 = holder.d;
        if (view5 != null) {
            if (sticker.isDownloading()) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            view5.setVisibility(i3);
        }
        View view6 = holder.c;
        if (view6 != null) {
            if (sticker.isDownloaded()) {
                i2 = 8;
            } else {
                i2 = 0;
            }
            view6.setVisibility(i2);
        }
        if (this.d == sticker.getId()) {
            z = true;
        } else {
            z = false;
        }
        C10859046k c10859046k2 = holder.f;
        if (c10859046k2 != null) {
            c10859046k2.setText(sticker.getName());
        }
        LLLLLIL(holder, sticker, z);
        String topTips = sticker.getTopTips();
        if (topTips != null && topTips.length() != 0) {
            TextView textView = holder.g;
            if (textView != null) {
                textView.setVisibility(0);
                holder.g.setText(sticker.getTopTips());
            }
        } else {
            TextView textView2 = holder.g;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
        }
        LLLLJI(sticker, new IIsTagNeedUpdatedListener() { // from class: X.0nFg
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IIsTagNeedUpdatedListener
            public final void onTagNeedNotUpdate() {
                View view7 = holder.e;
                if (view7 != null) {
                    view7.setVisibility(8);
                }
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IIsTagNeedUpdatedListener
            public final void onTagNeedUpdate() {
                View view7 = holder.e;
                if (view7 != null) {
                    view7.setVisibility(0);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS18S0201000_30(i, holder, this, 1));
    }

    public C1432030nGA(LiveEffectContextFactoryDelegate$Type type, InterfaceC1432340nGf presenter, String panel) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(panel, "panel");
        this.a = type;
        this.b = presenter;
        this.c = panel;
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.j = new ArrayList();
        this.k = new LinkedHashMap();
        this.f3321m = new HashSet<>();
        this.p = new ArrayList();
    }

    @Override // X.InterfaceC1435540nLp
    public final void LJJLIIIJILLIZJL(String str, Sticker sticker, ExceptionResult exceptionResult) {
        if (sticker == null) {
            return;
        }
        ToastUtil.centerToast(R.string.__res_0x7f119609);
        int iIndexOf = ((ArrayList) this.f).indexOf(Long.valueOf(sticker.getId()));
        Sticker sticker2 = (Sticker) CollectionsKt___CollectionsKt.getOrNull(this.e, iIndexOf);
        if (sticker2 != null) {
            sticker2.setDownloading(false);
        }
        if (iIndexOf >= 0) {
            notifyItemChanged(iIndexOf, 1);
        }
        C1431610nFU c1431610nFU = this.o;
        if (c1431610nFU != null) {
            List<String> list = LiveEffectContext.LJII;
            ((InterfaceC1431570nFQ) C1435400nLb.LIZ(this.a).LJI.getValue()).LIZ(c1431610nFU, "live_take_detail");
        }
    }

    public final void LLLLLIL(C1432050nGC c1432050nGC, Sticker sticker, boolean z) {
        if (z) {
            View view = c1432050nGC.b;
            if (view != null) {
                view.setVisibility(0);
            }
            sticker.setDownloaded(true);
            View view2 = c1432050nGC.c;
            if (view2 != null) {
                view2.setVisibility(4);
            }
            if (sticker.getName() != null) {
                String name = sticker.getName();
                Intrinsics.checkNotNull(name);
                if (name.length() > 5) {
                    LLLLL(c1432050nGC.f, true);
                    return;
                }
            }
            LLLLL(c1432050nGC.f, false);
            return;
        }
        View view3 = c1432050nGC.b;
        if (view3 != null) {
            view3.setVisibility(4);
        }
        LLLLL(c1432050nGC.f, false);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List payloads) {
        int i2;
        C1432050nGC holder = (C1432050nGC) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        boolean z = true;
        int i3 = 0;
        if (payloads.isEmpty()) {
            onBindViewHolder(holder, i);
            if (!this.f3321m.contains(Integer.valueOf(i))) {
                this.f3321m.add(Integer.valueOf(i));
                Sticker sticker = (Sticker) ((ArrayList) this.e).get(i);
                if (sticker != null) {
                    if (this.n) {
                        this.n = false;
                        return;
                    }
                    InterfaceC1432120nGJ interfaceC1432120nGJ = this.h;
                    if (interfaceC1432120nGJ == null) {
                        return;
                    }
                    interfaceC1432120nGJ.LIZ(i + 1, sticker);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 0) {
            View view = holder.b;
            if (view == null) {
                return;
            }
            if (this.d != 0) {
                i3 = 4;
            }
            view.setVisibility(i3);
            return;
        }
        Sticker sticker2 = (Sticker) ((ArrayList) this.e).get(i);
        if (sticker2 == null) {
            return;
        }
        View view2 = holder.d;
        int i4 = 8;
        if (view2 != null) {
            if (sticker2.isDownloading()) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            view2.setVisibility(i2);
        }
        View view3 = holder.c;
        if (view3 != null) {
            if (!sticker2.isDownloaded()) {
                i4 = 0;
            }
            view3.setVisibility(i4);
        }
        if (this.d != sticker2.getId()) {
            z = false;
        }
        LLLLLIL(holder, sticker2, z);
    }
}
