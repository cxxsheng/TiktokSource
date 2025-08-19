package com.bytedance.android.livesdk.interactivity.publicscreen.selectedmessage.strategy;

import X.AbstractC1587520rIx;
import X.AbstractC1588890rLA;
import X.C1577600r2x;
import X.C1588780rKz;
import X.C1588850rL6;
import X.C1588990rLK;
import X.C1589300rLp;
import X.C1621630sBy;
import X.InterfaceC1588860rL7;
import X.InterfaceC1588880rL9;
import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.message.ICommonChatMessage;
import com.bytedance.android.live.base.model.message.IPrivilegeScreenChatMessage;
import com.bytedance.android.live.base.model.message.IRoomMessage;
import com.bytedance.android.live.base.model.message.IScreenMessage;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.livesdk.chatroom.ui.NoMoreSpaceTextView;
import com.bytedance.android.livesdk.interactivity.api.base.utils.InteractivityOpt;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenStyleHelper;
import com.bytedance.android.livesdk.interactivity.textmessage.viewholder.TextMessageRenderViewHolder;
import com.bytedance.android.livesdk.interactivity.utils.PublicScreenMessageMonitor;
import com.bytedance.android.livesdk.message.model.IGiftMessage;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class SelectedMsgListAdapter extends RecyclerView.Adapter<AbstractC1588890rLA> {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 308));
    public List<? extends AbstractC1587520rIx<?>> b;
    public InterfaceC1588880rL9 c;
    public C1588990rLK d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<? extends AbstractC1587520rIx<?>> list = this.b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        new WeakReference(recyclerView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void unregisterAdapterDataObserver(RecyclerView.AdapterDataObserver observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        try {
            super.unregisterAdapterDataObserver(observer);
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.sel32.str.sel33", "unr1adadobs1", "java/lang/IllegalStateException", ProfileManager.VERSION);
            SafetyGuard.ensureNotReachHere(e, (String) null);
        }
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [X.0rKz] */
    public final C1588780rKz LLLLIL(ViewGroup viewGroup) {
        float f;
        final InterfaceC1588860rL7<AbstractC1587520rIx<?>> interfaceC1588860rL7LLJJIJI;
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        NoMoreSpaceTextView noMoreSpaceTextView = new NoMoreSpaceTextView(context);
        noMoreSpaceTextView.setMinimumHeight((int) C1621630sBy.LIZIZ(24.0f));
        float lineSpacingMultiplier = noMoreSpaceTextView.getLineSpacingMultiplier();
        if (PublicScreenStyleHelper.LJIILJJIL) {
            f = PublicScreenStyleHelper.LJI;
        } else {
            f = PublicScreenStyleHelper.LJFF;
        }
        noMoreSpaceTextView.setLineSpacing(f, lineSpacingMultiplier);
        noMoreSpaceTextView.setPadding(C1621630sBy.LIZJ(8.0f), C1621630sBy.LIZJ(3.0f), C1621630sBy.LIZJ(8.0f), C1621630sBy.LIZJ(3.0f));
        noMoreSpaceTextView.setTextIsSelectable(false);
        noMoreSpaceTextView.setTextAlignment(5);
        noMoreSpaceTextView.setGravity(16);
        noMoreSpaceTextView.setTextSize(C1621630sBy.LIZIZ(15.0f));
        noMoreSpaceTextView.setTypeface(Typeface.DEFAULT_BOLD);
        noMoreSpaceTextView.setId(R.id.text);
        SceneContextHookUtil.setViewInvokePoint(noMoreSpaceTextView, "com.bytedance.android.livesdk.interactivity.publicscreen.selectedmessage.strategy.SelectedMsgListAdapter.getTextMessageLayout()");
        RelativeLayout relativeLayout = new RelativeLayout(viewGroup.getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout, new ViewGroup.LayoutParams(-1, -2));
        relativeLayout.setId(R.id.cg);
        SceneContextHookUtil.setViewInvokePoint(relativeLayout, "com.bytedance.android.livesdk.interactivity.publicscreen.selectedmessage.strategy.SelectedMsgListAdapter.getTextMessageLayout()");
        relativeLayout.addView(noMoreSpaceTextView);
        relativeLayout.setFocusable(false);
        relativeLayout.setImportantForAccessibility(2);
        if (InteractivityOpt.LIZIZ) {
            relativeLayout.setLayerType(2, null);
        }
        if (relativeLayout.getLayoutParams() == null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout, new RecyclerView.LayoutParams(-1, -2));
        }
        final C1588850rL6 c1588850rL6 = new C1588850rL6(relativeLayout, noMoreSpaceTextView, noMoreSpaceTextView, null);
        InterfaceC1588880rL9 interfaceC1588880rL9 = this.c;
        if (interfaceC1588880rL9 == null || (interfaceC1588860rL7LLJJIJI = interfaceC1588880rL9.LLJJIJI()) == null) {
            interfaceC1588860rL7LLJJIJI = (InterfaceC1588860rL7) this.a.getValue();
        }
        final InterfaceC1588880rL9 interfaceC1588880rL92 = this.c;
        return new TextMessageRenderViewHolder(c1588850rL6, interfaceC1588860rL7LLJJIJI, interfaceC1588880rL92) { // from class: X.0rKz
            public final Map<String, String> o;

            @Override // com.bytedance.android.livesdk.interactivity.textmessage.viewholder.TextMessageRenderViewHolder
            public final void i2(AbstractC1587520rIx<?> message, C1589280rLn renderResult) {
                Intrinsics.checkNotNullParameter(message, "message");
                Intrinsics.checkNotNullParameter(renderResult, "renderResult");
            }

            @Override // com.bytedance.android.livesdk.interactivity.textmessage.viewholder.TextMessageRenderViewHolder
            public final void k2(AbstractC1587520rIx<?> abstractC1587520rIx) {
                if (abstractC1587520rIx != null) {
                    abstractC1587520rIx.LJJIIJZLJL = this.o;
                }
            }

            @Override // com.bytedance.android.livesdk.interactivity.textmessage.viewholder.TextMessageRenderViewHolder, X.AbstractC1588890rLA
            public final void h2(AbstractC1587520rIx<?> message, int i, C1588990rLK c1588990rLK) {
                Intrinsics.checkNotNullParameter(message, "message");
                super.h2(message, i, c1588990rLK);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c1588850rL6, interfaceC1588860rL7LLJJIJI, true, interfaceC1588880rL92);
                Intrinsics.checkNotNullParameter(c1588850rL6, "view");
                Intrinsics.checkNotNullParameter(interfaceC1588860rL7LLJJIJI, "processor");
                this.o = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("msg_show_area", "selected_msg"));
            }

            @Override // com.bytedance.android.livesdk.interactivity.textmessage.viewholder.TextMessageRenderViewHolder
            public final void j2(View view, AbstractC1587520rIx<?> message, boolean z) {
                int i;
                Intrinsics.checkNotNullParameter(message, "message");
                if (z) {
                    if (view != null) {
                        i = R.drawable.__res_0x7f08637c;
                    } else {
                        return;
                    }
                } else if (view == null) {
                    return;
                } else {
                    i = 0;
                }
                view.setBackgroundResource(i);
            }
        };
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 0) {
            return LLLLIL(parent);
        }
        return LLLLIL(parent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        AbstractC1587520rIx<?> abstractC1587520rIx;
        T t2;
        AbstractC1588890rLA holder = (AbstractC1588890rLA) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<? extends AbstractC1587520rIx<?>> list = this.b;
        if (list != null && (abstractC1587520rIx = list.get(i)) != null) {
            holder.getClass();
            C1588990rLK c1588990rLK = this.d;
            holder.a = abstractC1587520rIx;
            holder.h2(abstractC1587520rIx, i, c1588990rLK);
            PublicScreenMessageMonitor publicScreenMessageMonitor = PublicScreenMessageMonitor.LIZ;
            C1589300rLp c1589300rLp = (C1589300rLp) PublicScreenMessageMonitor.LJIL.getValue();
            c1589300rLp.getClass();
            if (c1589300rLp.LIZLLL && (t2 = abstractC1587520rIx.LIZIZ) != 0) {
                if (t2 instanceof ICommonChatMessage) {
                    c1589300rLp.LIZIZ++;
                    return;
                }
                if ((t2 instanceof IRoomMessage) && ((IRoomMessage) t2).isGiftTypeMessage()) {
                    c1589300rLp.LIZ++;
                    return;
                }
                if (!(t2 instanceof IGiftMessage) && !(t2 instanceof C1577600r2x)) {
                    if (!(t2 instanceof IScreenMessage) && !(t2 instanceof IPrivilegeScreenChatMessage)) {
                        return;
                    }
                    c1589300rLp.LIZJ++;
                    return;
                }
                c1589300rLp.LIZ++;
            }
        }
    }
}
