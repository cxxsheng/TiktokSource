package X;

import Y.ATListenerS16S0310000_32;
import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.OverScrollRecyclerView;
import com.bytedance.android.livesdk.chatroom.msgboard.VSMsgBoardDress;
import com.bytedance.android.livesdk.chatroom.ui.LiveRoundImageView;
import com.bytedance.android.livesdk.chatroom.ui.VSInputPanelAttrs;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0rps, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1607930rps extends AbstractC1607950rpu<VSMsgBoardDress, C1607960rpv> {
    public final RecyclerView c;
    public final InterfaceC1607800rpf d;
    public final AbstractC1607590rpK e;
    public final InterfaceC1607890rpo f;
    public String g = "";
    public boolean h;

    @Override // X.C0XF0
    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
        DataCenter widgetDataCenter;
        VSInputPanelAttrs vSInputPanelAttrsLJIIZILJ;
        VSInputPanelAttrs vSInputPanelAttrsLJIIZILJ2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        AbstractC1607590rpK abstractC1607590rpK = this.e;
        Boolean boolValueOf = null;
        if (abstractC1607590rpK != null && (vSInputPanelAttrsLJIIZILJ2 = abstractC1607590rpK.LJIIZILJ()) != null) {
            widgetDataCenter = vSInputPanelAttrsLJIIZILJ2.getWidgetDataCenter();
        } else {
            widgetDataCenter = null;
        }
        AbstractC1607590rpK abstractC1607590rpK2 = this.e;
        if (abstractC1607590rpK2 != null && (vSInputPanelAttrsLJIIZILJ = abstractC1607590rpK2.LJIIZILJ()) != null) {
            boolValueOf = Boolean.valueOf(vSInputPanelAttrsLJIIZILJ.LJIILJJIL);
        }
        String strLJII = C1607570rpI.LJII(widgetDataCenter, boolValueOf);
        this.g = strLJII;
        if (C1020003s3.LIZIZ(strLJII)) {
            this.g = "0";
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d4154, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1607960rpv(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // X.AbstractC1607950rpu
    public final void LJIIIIZZ(View itemView, VSMsgBoardDress itemData) {
        DataCenter widgetDataCenter;
        boolean z;
        VSInputPanelAttrs vSInputPanelAttrsLJIIZILJ;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        String strValueOf = String.valueOf(itemData.dressId);
        AbstractC1607590rpK abstractC1607590rpK = this.e;
        Map<String, String> mapLJIIJJI = null;
        if (abstractC1607590rpK != null && (vSInputPanelAttrsLJIIZILJ = abstractC1607590rpK.LJIIZILJ()) != null) {
            widgetDataCenter = vSInputPanelAttrsLJIIZILJ.getWidgetDataCenter();
        } else {
            widgetDataCenter = null;
        }
        boolean zLIZ = C1607570rpI.LIZ(widgetDataCenter, strValueOf);
        if (itemData.paidType != 1) {
            z = true;
        } else {
            z = false;
        }
        AbstractC1607590rpK abstractC1607590rpK2 = this.e;
        if (abstractC1607590rpK2 != null) {
            mapLJIIJJI = abstractC1607590rpK2.LJIIJJI();
            mapLJIIJJI.put("vs_skin_id", String.valueOf(itemData.dressId));
        }
        C1607620rpN.LIZLLL(zLIZ, true, z, mapLJIIJJI);
    }

    @Override // X.C0XF0
    public final void LIZIZ(RecyclerView.ViewHolder viewHolder, Object obj) {
        IImageModel iImageModelLIZ;
        String str;
        boolean z;
        C1607960rpv holder = (C1607960rpv) viewHolder;
        VSMsgBoardDress itemData = (VSMsgBoardDress) obj;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        View itemView = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        TimonTransmit.android_view_View_post(itemView, new RunnableC1607940rpt(this, itemData, itemView));
        ImageView imageView = holder.a;
        Intrinsics.checkNotNullExpressionValue(imageView, "<get-paidTagView>(...)");
        UtilityKotlinExtentionsKt.LJJIFFI(imageView, !itemData.isFree());
        LiveImageUtils.LJIILL(holder.b, itemData.dressImage, ImageView.ScaleType.CENTER_CROP);
        LiveRoundImageView liveRoundImageView = holder.c;
        C18427073m c18427073mLIZ = C1696306dq.LIZ();
        if (c18427073mLIZ != null) {
            iImageModelLIZ = c18427073mLIZ.LIZ();
        } else {
            iImageModelLIZ = null;
        }
        LiveImageUtils.LJJIFFI(liveRoundImageView, iImageModelLIZ, R.drawable.__res_0x7f0872ce, C1607570rpI.LJIIJ(-1, "1F161823"), C1539540q3Z.LIZ(1.5f));
        TextView textView = holder.d;
        String strLIZJ = C1696306dq.LIZ().LIZJ();
        if (strLIZJ == null) {
            strLIZJ = "昵称";
        }
        textView.setText(strLIZJ);
        LiveRoundImageView liveRoundImageView2 = holder.c;
        boolean z2 = false;
        if (liveRoundImageView2 != null) {
            if (itemData.dressId > 0) {
                z = true;
            } else {
                z = false;
            }
            UtilityKotlinExtentionsKt.LJJIFFI(liveRoundImageView2, z);
        }
        TextView textView2 = holder.d;
        if (textView2 != null) {
            if (itemData.dressId > 0) {
                z2 = true;
            }
            UtilityKotlinExtentionsKt.LJJIFFI(textView2, z2);
        }
        TextView textView3 = holder.e;
        if (!C1020003s3.LIZIZ(itemData.dressName)) {
            str = itemData.dressName;
        } else {
            str = "默认";
        }
        textView3.setText(str);
        boolean zEquals = String.valueOf(itemData.dressId).equals(this.g);
        if (zEquals && !this.h) {
            LJIIIZ(10L, holder, itemData);
            this.h = true;
        }
        ImageView imageView2 = holder.f;
        Intrinsics.checkNotNullExpressionValue(imageView2, "<get-itemSkinSelectLayer>(...)");
        UtilityKotlinExtentionsKt.LJJIFFI(imageView2, zEquals);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(holder.itemView, new ATListenerS16S0310000_32(zEquals, this, itemData, holder, 1));
        holder.itemView.getWidth();
    }

    public final void LJIIIZ(long j, C1607960rpv c1607960rpv, VSMsgBoardDress vSMsgBoardDress) {
        int width;
        int height;
        RecyclerView.LayoutManager layoutManager;
        View itemView = c1607960rpv.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        Rect rect = new Rect();
        itemView.getGlobalVisibleRect(rect);
        RecyclerView recyclerView = this.c;
        if (recyclerView != null) {
            width = recyclerView.getWidth();
        } else {
            width = 0;
        }
        RecyclerView recyclerView2 = this.c;
        if (recyclerView2 != null) {
            height = recyclerView2.getHeight();
        } else {
            height = 0;
        }
        if (!rect.contains(0, 0, width, height)) {
            int iLJII = LJII(vSMsgBoardDress);
            RecyclerView recyclerView3 = this.c;
            if (recyclerView3 != null && (layoutManager = recyclerView3.getLayoutManager()) != null) {
                Context context = this.c.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C1608000rpz c1608000rpz = new C1608000rpz(context);
                c1608000rpz.LIZ = j;
                c1608000rpz.setTargetPosition(iLJII);
                layoutManager.startSmoothScroll(c1608000rpz);
            }
        }
    }

    public C1607930rps(OverScrollRecyclerView overScrollRecyclerView, InterfaceC1607800rpf interfaceC1607800rpf, AbstractC1607590rpK abstractC1607590rpK, InterfaceC1607890rpo interfaceC1607890rpo) {
        this.c = overScrollRecyclerView;
        this.d = interfaceC1607800rpf;
        this.e = abstractC1607590rpK;
        this.f = interfaceC1607890rpo;
    }
}
