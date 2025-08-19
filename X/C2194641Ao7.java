package X;

import Y.ACListenerS6S0300000_4;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ao7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2194641Ao7 extends BaseAdapter<C2194981Aof> {
    public final MDBaseFragment x;
    public RecyclerView y;
    public String z;

    public final void LLLLZLL() {
        ArrayList arrayList = new ArrayList(4);
        int i = 0;
        do {
            arrayList.add(new C2194981Aof(1, null, null, null, null, null, null, 126));
            i++;
        } while (i < 4);
        setData(arrayList);
    }

    public C2194641Ao7(MDBaseFragment hostFragment) {
        Intrinsics.checkNotNullParameter(hostFragment, "hostFragment");
        this.x = hostFragment;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        return ((C2194981Aof) this.mItems.get(i)).LIZ;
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

    public final void LLLLZIL(int i, boolean z) {
        C2194681AoB c2194681AoB;
        ImageView imageView;
        int i2;
        RecyclerView recyclerView = this.y;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = null;
        if (recyclerView != null) {
            viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i);
        }
        if ((viewHolderFindViewHolderForAdapterPosition instanceof C2194681AoB) && (c2194681AoB = (C2194681AoB) viewHolderFindViewHolderForAdapterPosition) != null && (imageView = c2194681AoB.i) != null) {
            if (z) {
                i2 = R.drawable.__res_0x7f084573;
            } else {
                i2 = R.drawable.__res_0x7f084566;
            }
            imageView.setImageResource(i2);
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        Context context = null;
        if (i != 0) {
            if (i != 2) {
                if (viewGroup != null) {
                    context = viewGroup.getContext();
                }
                final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2423, viewGroup, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.0eVL
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                    }
                };
            }
            if (viewGroup != null) {
                context = viewGroup.getContext();
            }
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2424, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
            return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2) { // from class: X.0eVL
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                    Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "itemView");
                }
            };
        }
        if (viewGroup != null) {
            context = viewGroup.getContext();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2422, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "inflate(...)");
        return new C2194681AoB(this.x, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C2194681AoB c2194681AoB;
        boolean z;
        int i2;
        String strLIZLLL = null;
        if ((viewHolder instanceof C2194681AoB) && (c2194681AoB = (C2194681AoB) viewHolder) != null) {
            C2194981Aof item = (C2194981Aof) this.mItems.get(i);
            Intrinsics.checkNotNull(item);
            String str = this.z;
            int i3 = 0;
            if (str != null && Intrinsics.areEqual(str, item.LJFF)) {
                z = true;
            } else {
                z = false;
            }
            Intrinsics.checkNotNullParameter(item, "item");
            DuxTextView duxTextView = c2194681AoB.c;
            if (duxTextView != null) {
                duxTextView.setText(item.LIZIZ);
            }
            DuxTextView duxTextView2 = c2194681AoB.d;
            if (duxTextView2 != null) {
                duxTextView2.setText(item.LIZJ);
            }
            DuxTextView duxTextView3 = c2194681AoB.f;
            if (duxTextView3 != null) {
                Long l = item.LIZLLL;
                if (l != null) {
                    strLIZLLL = C1103804Dh.LIZLLL(l.longValue());
                }
                duxTextView3.setText(strLIZLLL);
            }
            FrescoHelper.bindImage(c2194681AoB.g, item.LJ);
            ImageView imageView = c2194681AoB.i;
            if (imageView != null) {
                if (z) {
                    i2 = R.drawable.__res_0x7f084573;
                } else {
                    i2 = R.drawable.__res_0x7f084566;
                }
                imageView.setImageResource(i2);
            }
            DuxTextView duxTextView4 = c2194681AoB.e;
            if (duxTextView4 != null) {
                if (!C2193281Alv.LIZ(item.LJI)) {
                    i3 = 8;
                }
                duxTextView4.setVisibility(i3);
            }
            View view = c2194681AoB.a;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS6S0300000_4(view, item, c2194681AoB, 26));
            DuxTextView duxTextView5 = c2194681AoB.h;
            if (duxTextView5 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView5, new ACListenerS6S0300000_4(duxTextView5, c2194681AoB, item, 27));
            }
        }
    }
}
