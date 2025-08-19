package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.workbench.detail.conversation.WorkBenchConversationFragment$initViews$1;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yXQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1865570yXQ extends BaseAdapter<C1865580yXR> {
    public final InterfaceC287430B8g x;
    public Set<String> y = new LinkedHashSet();
    public final HashSet<String> z = new HashSet<>();

    public C1865570yXQ(WorkBenchConversationFragment$initViews$1 workBenchConversationFragment$initViews$1) {
        this.x = workBenchConversationFragment$initViews$1;
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        String str;
        Integer numValueOf;
        Map mapMapOf;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (holder instanceof C1865590yXS) {
            C1865590yXS c1865590yXS = (C1865590yXS) holder;
            C1865580yXR c1865580yXR = c1865590yXS.j;
            if (c1865580yXR == null || (str = c1865580yXR.a) == null) {
                str = "";
            }
            if (!this.z.contains(str)) {
                C1865580yXR c1865580yXR2 = c1865590yXS.j;
                if (c1865580yXR2 != null) {
                    String str2 = c1865580yXR2.a;
                    Integer numValueOf2 = Integer.valueOf(c1865580yXR2.i);
                    C1865580yXR c1865580yXR3 = c1865590yXS.j;
                    if (c1865580yXR3 != null) {
                        numValueOf = Integer.valueOf(c1865580yXR3.f);
                    } else {
                        numValueOf = null;
                    }
                    if (str2 != null && numValueOf2 != null && numValueOf != null) {
                        String str3 = C1848800y6N.LIZ;
                        int iIntValue = numValueOf2.intValue();
                        String str4 = c1865590yXS.l;
                        int iIntValue2 = numValueOf.intValue();
                        if (str4 != null) {
                            mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", "invite_cooperation"), TuplesKt.to("conversation_id", str2), TuplesKt.to("task_source", String.valueOf(iIntValue)), TuplesKt.to("notice_type", str4), TuplesKt.to("show_cnt", String.valueOf(iIntValue2)));
                        } else {
                            mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", "invite_cooperation"), TuplesKt.to("conversation_id", str2), TuplesKt.to("task_source", String.valueOf(iIntValue)), TuplesKt.to("show_cnt", String.valueOf(iIntValue2)));
                        }
                        C1866710yZG.LJFF("cooperation_cell_show", mapMapOf);
                    }
                }
                this.z.add(str);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1a63, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C1865590yXS(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.x);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (viewHolder instanceof C1865590yXS) {
            C1865590yXS c1865590yXS = (C1865590yXS) viewHolder;
            Object obj = this.mItems.get(i);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            C1865580yXR conversation = (C1865580yXR) obj;
            c1865590yXS.getClass();
            Intrinsics.checkNotNullParameter(conversation, "conversation");
            c1865590yXS.j = conversation;
            c1865590yXS.k = Integer.valueOf(i);
            c1865590yXS.c.setText(conversation.b);
            DmtTextView dmtTextView = c1865590yXS.e;
            Context context = c1865590yXS.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            dmtTextView.setText(C1389605Pf.LIZ(context, R.color.__res_0x7f06028c, conversation.d, conversation.j));
            c1865590yXS.f.setText(conversation.e);
            String str = conversation.g;
            if (conversation.n) {
                RoundingParams roundingParams = c1865590yXS.b.getHierarchy().getRoundingParams();
                if (roundingParams != null) {
                    roundingParams.setBorderWidth(0.5f);
                    roundingParams.setBorderColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c1865590yXS.itemView.getContext(), R.color.__res_0x7f0600f2));
                    roundingParams.setRoundAsCircle(true);
                }
            } else {
                RoundingParams roundingParams2 = c1865590yXS.b.getHierarchy().getRoundingParams();
                if (roundingParams2 != null) {
                    roundingParams2.setBorderWidth(0.0f);
                    roundingParams2.setRoundAsCircle(false);
                }
            }
            ImFrescoHelper.LIZIZ(c1865590yXS.b, str, "ImFrescoHelper.bindAvatar0");
            String str2 = conversation.c;
            if (!TextUtils.isEmpty(str2)) {
                c1865590yXS.d.setVisibility(0);
                c1865590yXS.d.setText(str2);
            } else {
                c1865590yXS.d.setVisibility(8);
                c1865590yXS.d.setText("");
            }
            if (conversation.f > 0) {
                if (Intrinsics.areEqual(C0KHD.LIZLLL(2), Boolean.TRUE)) {
                    c1865590yXS.g.setVisibility(4);
                    c1865590yXS.h.setVisibility(0);
                    c1865590yXS.l = "yellow_dot";
                } else if (conversation.k || conversation.f3843m) {
                    c1865590yXS.g.setVisibility(8);
                    c1865590yXS.h.setVisibility(0);
                    c1865590yXS.l = "yellow_dot";
                } else {
                    c1865590yXS.g.setBadgeCount(conversation.f);
                    c1865590yXS.h.setVisibility(8);
                    c1865590yXS.l = "number_dot";
                }
            } else {
                c1865590yXS.g.setVisibility(8);
                c1865590yXS.h.setVisibility(8);
            }
            if (conversation.k) {
                ImageView imageView = c1865590yXS.i;
                if (imageView != null) {
                    imageView.setVisibility(0);
                }
                ImageView imageView2 = c1865590yXS.i;
                if (imageView2 != null) {
                    imageView2.setAlpha(0.5f);
                    return;
                }
                return;
            }
            ImageView imageView3 = c1865590yXS.i;
            if (imageView3 == null) {
                return;
            }
            imageView3.setVisibility(8);
        }
    }
}
