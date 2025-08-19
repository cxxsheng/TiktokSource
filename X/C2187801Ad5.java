package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.1Ad5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public class C2187801Ad5 extends BaseAdapter<C2187821Ad7> {
    public Integer A;
    public InterfaceC2187781Ad3 x;
    public RecyclerView y;
    public C2187861AdB z;

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        return ((C2187821Ad7) this.mItems.get(i)).LIZ;
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.y = recyclerView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        this.y = null;
    }

    public final void LLLLZIL(C2187861AdB wrapper) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        Collection collection = this.mItems;
        if (collection != null) {
            int i = 0;
            for (Object obj : collection) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C2187821Ad7 c2187821Ad7 = (C2187821Ad7) obj;
                Integer num = 1;
                if (num.equals(Integer.valueOf(c2187821Ad7.LIZ))) {
                    Object obj2 = c2187821Ad7.LIZIZ;
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.dsp.playlist.addsong.MusicPlaylistAddSongWrapper");
                    C2194521Anv c2194521Anv = ((C2187861AdB) obj2).LIZIZ;
                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = null;
                    if (c2194521Anv != null) {
                        str = c2194521Anv.LJFF;
                    } else {
                        str = null;
                    }
                    C2194521Anv c2194521Anv2 = wrapper.LIZIZ;
                    if (c2194521Anv2 != null) {
                        str2 = c2194521Anv2.LJFF;
                    } else {
                        str2 = null;
                    }
                    if (StringsKt__StringsJVMKt.equals$default(str, str2, false, 2, null)) {
                        RecyclerView recyclerView = this.y;
                        if (recyclerView != null) {
                            viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i);
                        }
                        if (viewHolderFindViewHolderForAdapterPosition instanceof C2187851AdA) {
                            C2187851AdA c2187851AdA = (C2187851AdA) viewHolderFindViewHolderForAdapterPosition;
                            c2187851AdA.i2(wrapper, this.x);
                            c2187851AdA.j2(wrapper);
                            return;
                        }
                        return;
                    }
                }
                i = i2;
            }
        }
    }

    public final void LLLLZLLIL(C2187861AdB wrapper) {
        String str;
        String str2;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        String str3;
        String str4;
        Integer num;
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        Collection collection = this.mItems;
        if (collection != null) {
            boolean z = false;
            int i = 0;
            for (Object obj : collection) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C2187821Ad7 c2187821Ad7 = (C2187821Ad7) obj;
                Integer num2 = 1;
                if (num2.equals(Integer.valueOf(c2187821Ad7.LIZ))) {
                    Object obj2 = c2187821Ad7.LIZIZ;
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.dsp.playlist.addsong.MusicPlaylistAddSongWrapper");
                    C2194521Anv c2194521Anv = ((C2187861AdB) obj2).LIZIZ;
                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition2 = null;
                    if (c2194521Anv != null) {
                        str = c2194521Anv.LJFF;
                    } else {
                        str = null;
                    }
                    C2194521Anv c2194521Anv2 = wrapper.LIZIZ;
                    if (c2194521Anv2 != null) {
                        str2 = c2194521Anv2.LJFF;
                    } else {
                        str2 = null;
                    }
                    if (StringsKt__StringsJVMKt.equals$default(str, str2, false, 2, null)) {
                        RecyclerView recyclerView = this.y;
                        if (recyclerView != null) {
                            viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i);
                        } else {
                            viewHolderFindViewHolderForAdapterPosition = null;
                        }
                        if (viewHolderFindViewHolderForAdapterPosition instanceof C2187851AdA) {
                            if (wrapper.LIZJ) {
                                C2187861AdB c2187861AdB = this.z;
                                if (c2187861AdB != null) {
                                    C2194521Anv c2194521Anv3 = c2187861AdB.LIZIZ;
                                    if (c2194521Anv3 != null) {
                                        str3 = c2194521Anv3.LJFF;
                                    } else {
                                        str3 = null;
                                    }
                                    C2194521Anv c2194521Anv4 = wrapper.LIZIZ;
                                    if (c2194521Anv4 != null) {
                                        str4 = c2194521Anv4.LJFF;
                                    } else {
                                        str4 = null;
                                    }
                                    if (!TextUtils.equals(str3, str4) && (num = this.A) != null) {
                                        int iIntValue = num.intValue();
                                        RecyclerView recyclerView2 = this.y;
                                        if (recyclerView2 != null) {
                                            viewHolderFindViewHolderForAdapterPosition2 = recyclerView2.findViewHolderForAdapterPosition(iIntValue);
                                        }
                                        if (viewHolderFindViewHolderForAdapterPosition2 instanceof C2187851AdA) {
                                            c2187861AdB.LIZJ = false;
                                            ((C2187851AdA) viewHolderFindViewHolderForAdapterPosition2).h2(false);
                                        }
                                    }
                                }
                                this.z = wrapper;
                                this.A = Integer.valueOf(i);
                            }
                            C2187851AdA c2187851AdA = (C2187851AdA) viewHolderFindViewHolderForAdapterPosition;
                            if (wrapper.LIZJ && !wrapper.LIZ) {
                                z = true;
                            }
                            c2187851AdA.h2(z);
                            return;
                        }
                        return;
                    }
                }
                i = i2;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        Context context = null;
        if (i == 1) {
            if (viewGroup != null) {
                context = viewGroup.getContext();
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d241f, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            return new C2187851AdA(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        if (viewGroup != null) {
            context = viewGroup.getContext();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2420, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
        return new C2181741AKb(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
    }

    public final void LLLLZLL(List<String> mediaIdList, boolean z) {
        C2187861AdB c2187861AdB;
        C2194521Anv c2194521Anv;
        String str;
        Intrinsics.checkNotNullParameter(mediaIdList, "mediaIdList");
        if (((ArrayList) mediaIdList).isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(mediaIdList);
        Collection<C2187821Ad7> collection = this.mItems;
        if (collection != null) {
            for (C2187821Ad7 c2187821Ad7 : collection) {
                if (1 == c2187821Ad7.LIZ) {
                    Object obj = c2187821Ad7.LIZIZ;
                    if ((obj instanceof C2187861AdB) && (c2187861AdB = (C2187861AdB) obj) != null && (c2194521Anv = c2187861AdB.LIZIZ) != null && (str = c2194521Anv.LJFF) != null && arrayList.contains(str)) {
                        c2187861AdB.LIZ = z;
                        if (z) {
                            c2187861AdB.LIZJ = false;
                        }
                        arrayList.remove(str);
                        if (arrayList.isEmpty()) {
                            setData(this.mItems);
                            return;
                        }
                    }
                }
            }
        }
        setData(this.mItems);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        if (viewHolder instanceof C2187851AdA) {
            Object obj = this.mItems.get(i);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            ((C2187851AdA) viewHolder).k2((C2187821Ad7) obj, this.x);
            return;
        }
        if (!(viewHolder instanceof C2181741AKb)) {
            return;
        }
        C2181741AKb c2181741AKb = (C2181741AKb) viewHolder;
        Object obj2 = this.mItems.get(i);
        Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
        C2187821Ad7 addSongItem = (C2187821Ad7) obj2;
        c2181741AKb.getClass();
        Intrinsics.checkNotNullParameter(addSongItem, "addSongItem");
        int i2 = addSongItem.LIZ;
        if (i2 != 2) {
            if (i2 == 3) {
                ViewGroup viewGroup = c2181741AKb.b;
                if (viewGroup != null && (layoutParams2 = viewGroup.getLayoutParams()) != null) {
                    layoutParams2.height = (int) UIUtils.dip2Px(40.0f);
                }
                c2181741AKb.a.setTextSize(12.0f);
                DmtTextView dmtTextView = c2181741AKb.a;
                if (dmtTextView != null) {
                    dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c2181741AKb.itemView.getContext(), R.color.__res_0x7f060198));
                }
                c2181741AKb.a.setGravity(17);
            }
        } else {
            ViewGroup viewGroup2 = c2181741AKb.b;
            if (viewGroup2 != null && (layoutParams = viewGroup2.getLayoutParams()) != null) {
                layoutParams.height = (int) UIUtils.dip2Px(50.0f);
            }
            c2181741AKb.a.setTextSize(15.0f);
            DmtTextView dmtTextView2 = c2181741AKb.a;
            if (dmtTextView2 != null) {
                dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(c2181741AKb.itemView.getContext().getResources(), R.color.TextPrimary));
            }
            c2181741AKb.a.setGravity(16);
        }
        DmtTextView dmtTextView3 = c2181741AKb.a;
        if (dmtTextView3 == null) {
            return;
        }
        Object obj3 = addSongItem.LIZIZ;
        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
        dmtTextView3.setText((String) obj3);
    }
}
