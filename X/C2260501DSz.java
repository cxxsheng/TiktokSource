package X;

import Y.ACListenerS40S0100000_2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.music.dependencies.IMusicExternalService;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.music.uipack.view.MusicUIPackImageTextView;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DSz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2260501DSz extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final int a;
    public final InterfaceC2260511DTa b;
    public final C08NG c;
    public final InterfaceC2259321DOl d;
    public final List<Object> e;
    public int f;
    public int g;
    public RecyclerView h;
    public boolean i;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.e).size();
    }

    public final void LLLLJI() {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        int i = this.g;
        if (i < 0) {
            return;
        }
        RecyclerView recyclerView = this.h;
        if (recyclerView != null) {
            viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i);
        } else {
            viewHolderFindViewHolderForAdapterPosition = null;
        }
        if (viewHolderFindViewHolderForAdapterPosition instanceof C1DTD) {
            MusicUIPackImageTextView musicUIPackImageTextView = ((C1DTD) viewHolderFindViewHolderForAdapterPosition).d;
            if (musicUIPackImageTextView != null) {
                musicUIPackImageTextView.LJI(false);
                return;
            }
            return;
        }
        notifyItemChanged(this.g);
    }

    public final MusicBuzModel LLLLL(int i) {
        Object orNull = CollectionsKt___CollectionsKt.getOrNull(this.e, i);
        if (orNull instanceof MusicBuzModel) {
            return (MusicBuzModel) orNull;
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.h = recyclerView;
    }

    public final void LLLLIL(C2260481DSx item) {
        Intrinsics.checkNotNullParameter(item, "item");
        ((ArrayList) this.e).add(item);
        notifyItemInserted(getItemCount() - 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (i < 0 || i >= ((ArrayList) this.e).size()) {
            return 0;
        }
        Object obj = ((ArrayList) this.e).get(i);
        if (obj instanceof C1DOE) {
            return 1;
        }
        if (obj instanceof MusicBuzModel) {
            return 2;
        }
        if (!(obj instanceof C2260481DSx)) {
            return 0;
        }
        return 3;
    }

    public static void LLLLLILLIL(C2260501DSz c2260501DSz, int i) {
        int i2 = c2260501DSz.f;
        c2260501DSz.f = i;
        if (i2 >= 0 && i2 < c2260501DSz.getItemCount()) {
            c2260501DSz.notifyItemChanged(i2);
        }
        int itemCount = c2260501DSz.getItemCount();
        int i3 = c2260501DSz.f;
        if (i3 >= 0 && i3 < itemCount) {
            c2260501DSz.notifyItemChanged(i3);
        }
    }

    public final void LLLLLIL(int i, boolean z) {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        MusicUIPackImageTextView musicUIPackImageTextView;
        LLLLJI();
        this.g = i;
        if (z && i >= 0) {
            RecyclerView recyclerView = this.h;
            if (recyclerView != null) {
                viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i);
            } else {
                viewHolderFindViewHolderForAdapterPosition = null;
            }
            if ((viewHolderFindViewHolderForAdapterPosition instanceof C1DTD) && (musicUIPackImageTextView = ((C1DTD) viewHolderFindViewHolderForAdapterPosition).d) != null) {
                musicUIPackImageTextView.LJI(true);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.1DT2] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.1DT3] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(final ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return new RecyclerView.ViewHolder(parent) { // from class: X.0eVO
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(parent);
                            Intrinsics.checkNotNullParameter(parent, "itemView");
                        }
                    };
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1e4d, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new C1DT0(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new InterfaceC13437057o() { // from class: X.1DT2
                    @Override // X.InterfaceC13437057o
                    public final void F2() {
                        InterfaceC2259321DOl interfaceC2259321DOl = this.LIZ.d;
                        if (interfaceC2259321DOl != null) {
                            interfaceC2259321DOl.F2();
                        }
                    }
                });
            }
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
            Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
            return new C1DTD(C1DT1.LIZ(layoutInflaterFrom, parent), this.b, this.c, true);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1e4c, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
        return new C1DT4(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, new C1DT6() { // from class: X.1DT3
            @Override // X.C1DT6
            public final void LIZ() {
                InterfaceC2259321DOl interfaceC2259321DOl = this.LIZ.d;
                if (interfaceC2259321DOl != null) {
                    interfaceC2259321DOl.UC();
                }
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        boolean z;
        boolean z2;
        AbstractC1390720mBX abstractC1390720mBX;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Object orNull = CollectionsKt___CollectionsKt.getOrNull(this.e, i);
        if (orNull == null) {
            return;
        }
        if (holder instanceof C1DT4) {
            holder.getClass();
        }
        if (holder instanceof C1DTD) {
            C1DTD c1dtd = (C1DTD) holder;
            MusicBuzModel musicBuzModel = (MusicBuzModel) orNull;
            int i2 = this.f;
            if (i2 == i) {
                z = true;
            } else {
                z = false;
            }
            int i3 = this.a;
            int i4 = this.g;
            if (i2 != i4 && i4 == i) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z3 = this.i;
            Object objLJ = this.b.LJ();
            if (objLJ instanceof AbstractC1390720mBX) {
                abstractC1390720mBX = (AbstractC1390720mBX) objLJ;
            } else {
                abstractC1390720mBX = null;
            }
            c1dtd.h2(musicBuzModel, z, i3, z2, z3, null, false, abstractC1390720mBX);
        }
        if (holder instanceof C1DT0) {
            C1DT0 c1dt0 = (C1DT0) holder;
            C2260481DSx item = (C2260481DSx) orNull;
            c1dt0.getClass();
            Intrinsics.checkNotNullParameter(item, "item");
            int i5 = C2260491DSy.LIZ[item.LIZIZ.ordinal()];
            if (i5 != 1 && i5 != 2) {
                if (i5 != 3) {
                    if (i5 != 4) {
                        if (i5 == 5) {
                            c1dt0.b.setVisibility(8);
                            c1dt0.c.setVisibility(8);
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        c1dt0.b.setVisibility(8);
                        c1dt0.c.setVisibility(0);
                    }
                } else {
                    c1dt0.b.setVisibility(0);
                    c1dt0.c.setVisibility(8);
                }
            } else {
                c1dt0.b.setVisibility(0);
                c1dt0.c.setVisibility(0);
            }
            int iDp2px = UnitUtils.dp2px(64.0d);
            ViewGroup.LayoutParams layoutParams = c1dt0.itemView.getLayoutParams();
            int i6 = item.LIZ;
            if (i6 > iDp2px) {
                iDp2px = i6;
            }
            layoutParams.height = iDp2px;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1dt0.b, new ACListenerS40S0100000_2(c1dt0, 3231));
            IMusicExternalService iMusicExternalService = (IMusicExternalService) ServiceManagerExt.getOrNull(IMusicExternalService.class);
            if (iMusicExternalService != null && iMusicExternalService.LJIIIIZZ().enableFontScaleModeInCamera()) {
                iMusicExternalService.LJIIIIZZ().zoomView(c1dt0.b, true);
                iMusicExternalService.LJIIIIZZ().zoomView(c1dt0.c, true);
            }
        }
    }

    public C2260501DSz(int i, int i2, InterfaceC2260511DTa musicPanelListConfig, C08NG itemClickListener, InterfaceC2259321DOl interfaceC2259321DOl) {
        Intrinsics.checkNotNullParameter(musicPanelListConfig, "musicPanelListConfig");
        Intrinsics.checkNotNullParameter(itemClickListener, "itemClickListener");
        this.a = i;
        this.b = musicPanelListConfig;
        this.c = itemClickListener;
        this.d = interfaceC2259321DOl;
        this.e = new ArrayList();
        this.f = -1;
        this.g = -1;
        this.i = true;
    }
}
