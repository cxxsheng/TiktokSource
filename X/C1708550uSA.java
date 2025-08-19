package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatListStillServiceLogic;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS507S0200000_34;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uSA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1708550uSA {
    public static Unit LIZJ(RecyclerView recyclerView) {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        C1710570uVQ c1710570uVQ;
        BasicViewHolder basicViewHolder;
        C1702080uHj c1702080uHj;
        int iLJJJI = 0;
        if (recyclerView != null) {
            viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(0);
        } else {
            viewHolderFindViewHolderForAdapterPosition = null;
        }
        if (!(viewHolderFindViewHolderForAdapterPosition instanceof C1702830uIw) || (c1710570uVQ = (C1710570uVQ) viewHolderFindViewHolderForAdapterPosition) == null) {
            return null;
        }
        AbstractViewOnClickListenerC1702500uIP<C0MXR<?>> abstractViewOnClickListenerC1702500uIP = c1710570uVQ.c;
        if (abstractViewOnClickListenerC1702500uIP != null) {
            if ((abstractViewOnClickListenerC1702500uIP instanceof BasicViewHolder) && (basicViewHolder = (BasicViewHolder) abstractViewOnClickListenerC1702500uIP) != null) {
                int iC3 = basicViewHolder.c3(null, false);
                RecyclerView.LayoutParams layoutParams = basicViewHolder.Q;
                if (layoutParams != null) {
                    ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = iC3;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(basicViewHolder.itemView, layoutParams);
                }
                T t2 = basicViewHolder.v2;
                if (t2 != 0 && (c1702080uHj = t2.LIZLLL) != null) {
                    c1702080uHj.LJJJJIZL = iC3;
                }
            }
        } else {
            CellInteract cellInteract = c1710570uVQ.f3699t;
            if (cellInteract != null) {
                iLJJJI = cellInteract.LJJJI(null, false);
            }
            View view = c1710570uVQ.itemView;
            if (view != null) {
                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                if (layoutParams2 != null) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
                    marginLayoutParams.topMargin = iLJJJI;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static void LIZ(View myView, InterfaceC1708560uSB interfaceC1708560uSB) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        interfaceC1708560uSB.getMyState().observe(interfaceC1708560uSB.getOwner(), new C514790K0s(new ALambdaS507S0200000_34(myView, (View) interfaceC1708560uSB, (InterfaceC1708560uSB<C1708580uSD>) 57)));
    }

    public static void LIZIZ(View myView, InterfaceC1708560uSB interfaceC1708560uSB) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        ChatListStillServiceLogic chatStillServiceLogic = interfaceC1708560uSB.getChatStillServiceLogic();
        if (chatStillServiceLogic != null) {
            chatStillServiceLogic.c = null;
            chatStillServiceLogic.d = null;
        }
        ViewTreeObserver.OnGlobalLayoutListener globalLayoutListener = interfaceC1708560uSB.getGlobalLayoutListener();
        if (globalLayoutListener != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(myView.getViewTreeObserver(), globalLayoutListener);
            interfaceC1708560uSB.setGlobalLayoutListener(null);
        }
    }
}
