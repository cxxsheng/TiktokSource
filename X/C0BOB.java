package X;

import Y.ACListenerS19S0200000_6;
import Y.ACListenerS4S0201000_6;
import android.content.Context;
import android.content.res.ColorStateList;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.openplatform.cardmanagement.model.SelectSource;
import java.text.DecimalFormat;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BOB, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BOB extends BaseAdapter<C0BOG> {
    public final C290550BKg x;
    public C0B5U y;
    public final DecimalFormat z;

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        return 1;
    }

    public C0BOB(C290550BKg selectVideoModel) {
        Intrinsics.checkNotNullParameter(selectVideoModel, "selectVideoModel");
        this.x = selectVideoModel;
        InterfaceC290560BKh interfaceC290560BKh = new InterfaceC290560BKh() { // from class: X.0B5V
            @Override // X.C0BOO
            public final void LJ(SelectSource source) {
                Intrinsics.checkNotNullParameter(source, "source");
            }

            @Override // X.C0BOO
            public final void LIZJ(SelectSource source) {
                C0BOB c0bob;
                Collection<C0BOG> collection;
                Intrinsics.checkNotNullParameter(source, "source");
                if (source != SelectSource.OpenVideoSource && (collection = (c0bob = this.LIZ).mItems) != null) {
                    for (C0BOG c0bog : collection) {
                        if (c0bob.x.LIZIZ.contains(c0bog)) {
                            c0bob.notifyItemChanged(c0bog.LJIILIIL);
                        }
                    }
                }
            }

            @Override // X.InterfaceC290560BKh
            public final void LIZ(C0BOG openVideo, SelectSource source) {
                Intrinsics.checkNotNullParameter(openVideo, "openVideo");
                Intrinsics.checkNotNullParameter(source, "source");
                SelectSource selectSource = SelectSource.VideoMixedSource;
            }

            @Override // X.InterfaceC290560BKh
            public final void LIZLLL(C0BOG openVideo, SelectSource source) {
                Object next;
                Intrinsics.checkNotNullParameter(openVideo, "openVideo");
                Intrinsics.checkNotNullParameter(source, "source");
                if (source == SelectSource.OpenVideoSource) {
                    return;
                }
                Collection collection = this.LIZ.mItems;
                if (collection != null) {
                    Iterator it = collection.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (Intrinsics.areEqual(((C0BOG) next).LIZ(), openVideo.LIZ())) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    C0BOG c0bog = (C0BOG) next;
                    if (c0bog != null) {
                        C0BOB c0bob = this.LIZ;
                        c0bob.notifyItemChanged(c0bog.LJIILIIL);
                        if (c0bob.x.LIZIZ.size() == c0bob.x.LIZ - 1) {
                            c0bob.notifyDataSetChanged();
                        }
                    }
                }
                Iterator<C0BOG> it2 = this.LIZ.x.LIZIZ.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                while (it2.hasNext()) {
                    C0BOG next2 = it2.next();
                    Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                    this.LIZ.notifyItemChanged(next2.LJIILIIL);
                }
            }

            @Override // X.C0BOO
            public final void LIZIZ(int i, int i2, SelectSource source) {
                Intrinsics.checkNotNullParameter(source, "source");
            }
        };
        selectVideoModel.getClass();
        selectVideoModel.LIZJ.add(interfaceC290560BKh);
        this.z = new DecimalFormat(".0");
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        Context context;
        if (viewGroup != null) {
            context = viewGroup.getContext();
        } else {
            context = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2741, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C0BOC(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        String strRelease;
        boolean z;
        String str;
        if (viewHolder == null) {
            return;
        }
        C0BOC c0boc = (C0BOC) viewHolder;
        C0BOG c0bog = (C0BOG) this.mItems.get(i);
        c0bog.LJIILIIL = i;
        c0boc.d = c0bog;
        DmtTextView dmtTextView = c0boc.c;
        long jLIZLLL = c0bog.LIZLLL();
        String str2 = "";
        if (jLIZLLL >= 100000000) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.z.format(jLIZLLL / 1.0E8f));
            sb.append((char) 20159);
            strRelease = StringBuilderCache.release(sb);
        } else if (jLIZLLL >= ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.z.format(jLIZLLL / 10000.0f));
            sb2.append('w');
            strRelease = StringBuilderCache.release(sb2);
        } else if (jLIZLLL > 0) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(jLIZLLL);
            sb3.append("");
            strRelease = StringBuilderCache.release(sb3);
        } else {
            strRelease = "0";
        }
        dmtTextView.setText(strRelease);
        if (c0bog.LJIILL == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c0boc.f, new ACListenerS4S0201000_6(i, this, c0bog, 8));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c0boc.itemView, new ACListenerS19S0200000_6(this, c0bog, 113));
            C0BOG c0bog2 = c0boc.d;
            if (c0bog2 != null && c0bog2.LJIIL >= 0) {
                if (c0bog2 != null) {
                    Intrinsics.checkNotNull(c0bog2);
                    c0boc.b.setText(String.valueOf(c0bog2.LJIIL));
                    c0boc.b.setBackgroundResource(R.drawable.__res_0x7f084aec);
                    c0boc.e.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(c0boc.itemView.getContext().getResources(), R.color.__res_0x7f060261));
                    c0boc.e.setVisibility(0);
                    c0boc.b.setContentDescription("选中");
                }
            } else {
                c0boc.b.setText("");
                c0boc.b.setContentDescription("未选中");
                c0boc.b.setBackgroundResource(R.drawable.__res_0x7f084aed);
                if (c0boc.h.x.LIZIZ.size() == c0boc.h.x.LIZ) {
                    c0boc.e.setVisibility(0);
                    c0boc.e.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(c0boc.itemView.getContext().getResources(), R.color.__res_0x7f06013b));
                } else {
                    c0boc.e.setVisibility(8);
                }
            }
            Intrinsics.checkNotNull(c0bog);
            if (c0bog.LIZJ()) {
                c0boc.g.setText(UGFileUtilsKt.getContext().getString(R.string.__res_0x7f116516));
                c0boc.g.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E6FFFFFF"));
                c0boc.g.setBackgroundTintList(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0FFE2C55")));
                c0boc.g.setVisibility(0);
            } else if (c0bog.LJI()) {
                c0boc.g.setText(UGFileUtilsKt.getContext().getString(R.string.__res_0x7f116518));
                c0boc.g.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
                c0boc.g.setBackgroundTintList(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFACE15")));
                c0boc.g.setVisibility(0);
            } else if (c0bog.LJFF()) {
                c0boc.g.setText(UGFileUtilsKt.getContext().getString(R.string.__res_0x7f116517));
                c0boc.g.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E5FFFFFF"));
                c0boc.g.setBackgroundTintList(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0FFE2C55")));
                c0boc.g.setVisibility(0);
            } else {
                c0boc.g.setVisibility(8);
            }
        } else {
            c0boc.f.setVisibility(8);
            c0boc.e.setVisibility(0);
            c0boc.e.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(UGFileUtilsKt.getContext().getResources(), R.color.__res_0x7f06013b));
        }
        List<String> listLIZIZ = c0bog.LIZIZ();
        if (listLIZIZ != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZIZ)) != null) {
            str2 = str;
        }
        FrescoHelper.bindImage(c0boc.a, str2);
    }
}
