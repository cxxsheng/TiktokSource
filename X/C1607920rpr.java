package X;

import Y.ATListenerS16S0310000_32;
import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.OverScrollRecyclerView;
import com.bytedance.android.livesdk.chatroom.msgboard.VSMsgBoardDress;
import com.bytedance.android.livesdk.chatroom.ui.VSInputPanelAttrs;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0rpr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1607920rpr extends AbstractC1607950rpu<VSMsgBoardDress, C1607970rpw> {
    public final InterfaceC1607880rpn c;
    public final AbstractC1607590rpK d;
    public final OverScrollRecyclerView e;
    public String f;
    public boolean g;

    @Override // X.C0XF0
    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
        DataCenter widgetDataCenter;
        VSInputPanelAttrs vSInputPanelAttrsLJIIZILJ;
        VSInputPanelAttrs vSInputPanelAttrsLJIIZILJ2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        AbstractC1607590rpK abstractC1607590rpK = this.d;
        Boolean boolValueOf = null;
        if (abstractC1607590rpK != null && (vSInputPanelAttrsLJIIZILJ2 = abstractC1607590rpK.LJIIZILJ()) != null) {
            widgetDataCenter = vSInputPanelAttrsLJIIZILJ2.getWidgetDataCenter();
        } else {
            widgetDataCenter = null;
        }
        AbstractC1607590rpK abstractC1607590rpK2 = this.d;
        if (abstractC1607590rpK2 != null && (vSInputPanelAttrsLJIIZILJ = abstractC1607590rpK2.LJIIZILJ()) != null) {
            boolValueOf = Boolean.valueOf(vSInputPanelAttrsLJIIZILJ.LJIILJJIL);
        }
        String strLJI = C1607570rpI.LJI(widgetDataCenter, boolValueOf);
        this.f = strLJI;
        if (TextUtils.isEmpty(strLJI)) {
            this.f = "0";
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d414f, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1607970rpw(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // X.AbstractC1607950rpu
    public final void LJIIIIZZ(View itemView, VSMsgBoardDress itemData) {
        DataCenter widgetDataCenter;
        VSInputPanelAttrs vSInputPanelAttrsLJIIZILJ;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        String strValueOf = String.valueOf(itemData.dressId);
        AbstractC1607590rpK abstractC1607590rpK = this.d;
        Map<String, String> mapLJIIJJI = null;
        if (abstractC1607590rpK != null && (vSInputPanelAttrsLJIIZILJ = abstractC1607590rpK.LJIIZILJ()) != null) {
            widgetDataCenter = vSInputPanelAttrsLJIIZILJ.getWidgetDataCenter();
        } else {
            widgetDataCenter = null;
        }
        boolean zLIZ = C1607570rpI.LIZ(widgetDataCenter, strValueOf);
        boolean z = true;
        if (itemData.paidType == 1) {
            z = false;
        }
        AbstractC1607590rpK abstractC1607590rpK2 = this.d;
        if (abstractC1607590rpK2 != null) {
            mapLJIIJJI = abstractC1607590rpK2.LJIIJJI();
            mapLJIIJJI.put("vs_medal_id", String.valueOf(itemData.dressId));
        }
        C1607620rpN.LIZLLL(zLIZ, false, z, mapLJIIJJI);
    }

    @Override // X.C0XF0
    public final void LIZIZ(RecyclerView.ViewHolder viewHolder, Object obj) {
        String str;
        final C1607970rpw holder = (C1607970rpw) viewHolder;
        final VSMsgBoardDress itemData = (VSMsgBoardDress) obj;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        if (this.a.getItemCount() != 0 && holder.getAdapterPosition() != -1) {
            View itemView = holder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            TimonTransmit.android_view_View_post(itemView, new RunnableC1607940rpt(this, itemData, itemView));
            ImageView imageView = holder.a;
            Intrinsics.checkNotNullExpressionValue(imageView, "<get-paidTagView>(...)");
            UtilityKotlinExtentionsKt.LJJIFFI(imageView, !itemData.isFree());
            LiveImageUtils.LJIILL(holder.b, itemData.dressImage, ImageView.ScaleType.CENTER_CROP);
            TextView textView = holder.c;
            if (!TextUtils.isEmpty(itemData.dressName)) {
                str = itemData.dressName;
            } else {
                str = "默认";
            }
            textView.setText(str);
            boolean zEquals = String.valueOf(itemData.dressId).equals(this.f);
            if (zEquals && !this.g) {
                TimonTransmit.android_view_View_post(holder.itemView, new Runnable() { // from class: X.0rpq
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (holder.getAdapterPosition() != -1) {
                            this.LJIIIZ(10L, holder, itemData);
                        }
                    }
                });
                this.g = true;
            }
            ImageView imageView2 = holder.d;
            Intrinsics.checkNotNullExpressionValue(imageView2, "<get-itemBadgeSelectLayer>(...)");
            UtilityKotlinExtentionsKt.LJJIFFI(imageView2, zEquals);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(holder.itemView, new ATListenerS16S0310000_32(zEquals, this, itemData, holder, 0));
            holder.itemView.getWidth();
        }
    }

    public C1607920rpr(InterfaceC1607880rpn listener, AbstractC1607590rpK abstractC1607590rpK, OverScrollRecyclerView overScrollRecyclerView) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.c = listener;
        this.d = abstractC1607590rpK;
        this.e = overScrollRecyclerView;
        this.f = "";
    }

    public final void LJIIIZ(long j, C1607970rpw c1607970rpw, VSMsgBoardDress vSMsgBoardDress) {
        int iLJII;
        int width;
        int height;
        OverScrollRecyclerView overScrollRecyclerView;
        RecyclerView.LayoutManager layoutManager;
        if (this.a.getItemCount() != 0 && c1607970rpw.getAdapterPosition() != -1 && (iLJII = LJII(vSMsgBoardDress)) >= 0 && iLJII < this.a.getItemCount()) {
            View itemView = c1607970rpw.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            Rect rect = new Rect();
            itemView.getGlobalVisibleRect(rect);
            OverScrollRecyclerView overScrollRecyclerView2 = this.e;
            if (overScrollRecyclerView2 != null) {
                width = overScrollRecyclerView2.getWidth();
            } else {
                width = 0;
            }
            OverScrollRecyclerView overScrollRecyclerView3 = this.e;
            if (overScrollRecyclerView3 != null) {
                height = overScrollRecyclerView3.getHeight();
            } else {
                height = 0;
            }
            if (!rect.contains(0, 0, width, height) && (overScrollRecyclerView = this.e) != null && (layoutManager = overScrollRecyclerView.getLayoutManager()) != null && iLJII < this.a.getItemCount()) {
                Context context = this.e.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C1608000rpz c1608000rpz = new C1608000rpz(context);
                c1608000rpz.LIZ = j;
                c1608000rpz.setTargetPosition(iLJII);
                layoutManager.startSmoothScroll(c1608000rpz);
            }
        }
    }
}
