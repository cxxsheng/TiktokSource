package X;

import O.O;
import Y.ACListenerS258S0000000_2;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.TextMessageTracer;
import com.bytedance.android.livesdk.interactivity.textmessage.viewholder.TextMessageRenderViewHolder;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rLB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1588900rLB extends RecyclerView.Adapter<AbstractC1588890rLA> {
    public LayoutInflater a;
    public List<AbstractC1587520rIx<?>> b;
    public InterfaceC1589440rM3 c;
    public final InterfaceC1385405Np d;
    public C1589640rMN e;
    public boolean f;
    public boolean g;
    public DataCenter i;
    public boolean h = true;
    public final ACListenerS258S0000000_2 j = new ACListenerS258S0000000_2(12);

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<AbstractC1587520rIx<?>> list = this.b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public final InterfaceC1588860rL7<AbstractC1587520rIx<?>> LLLLJI() {
        InterfaceC1588860rL7<AbstractC1587520rIx<?>> interfaceC1588860rL7;
        C1589640rMN c1589640rMN = this.e;
        if (c1589640rMN != null && (interfaceC1588860rL7 = c1589640rMN.LJIJ) != null) {
            return interfaceC1588860rL7;
        }
        return new C1588910rLC(new C1589030rLO(null, this.f, this.g));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        ((AbstractC1588890rLA) viewHolder).attachToWindow();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        ((AbstractC1588890rLA) viewHolder).detachFromWindow();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return this.b.get(i).LIZJ;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        new WeakReference(recyclerView);
    }

    public C1588900rLB(InterfaceC1385405Np interfaceC1385405Np) {
        this.d = interfaceC1385405Np;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void unregisterAdapterDataObserver(RecyclerView.AdapterDataObserver adapterDataObserver) {
        TextMessageTracer textMessageTracer = TextMessageTracer.LIZ;
        TextMessageTracer.LJJIFFI("on unregister adapter data observer for adapter");
        try {
            super.unregisterAdapterDataObserver(adapterDataObserver);
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.ada.mes53", "unr1adadobs1", "java/lang/IllegalStateException", ProfileManager.VERSION);
            TextMessageTracer textMessageTracer2 = TextMessageTracer.LIZ;
            TextMessageTracer.LJJIFFI(O.C("on error!  observer not resgisted ", e.getMessage()));
            SafetyGuard.ensureNotReachHere(e);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: LLLLL, reason: merged with bridge method [inline-methods] */
    public AbstractC1588890rLA onCreateViewHolder(int i, ViewGroup viewGroup) throws Throwable {
        if (i != 0) {
            if (i != 1) {
                if (i != 6) {
                    if (i != 7) {
                        if (i != 8) {
                            C1589610rMK.LIZ.LIZ(i);
                            C1588850rL6 c1588850rL6LIZ = C1589040rLP.LIZ(viewGroup.getContext());
                            TextMessageRenderViewHolder textMessageRenderViewHolder = new TextMessageRenderViewHolder(c1588850rL6LIZ, LLLLJI(), true, this.e, this.d);
                            InterfaceC1589330rLs interfaceC1589330rLs = c1588850rL6LIZ.LIZLLL;
                            if (interfaceC1589330rLs != null) {
                                interfaceC1589330rLs.setDispatchCallback(textMessageRenderViewHolder);
                            }
                            return textMessageRenderViewHolder;
                        }
                        int i2 = C1588940rLF.d;
                        return new C1588940rLF(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.a, R.layout.__res_0x7f0d4126, viewGroup, false), this.g, this.e);
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.a, R.layout.__res_0x7f0d4125, viewGroup, false);
                    RelativeLayout relativeLayout = new RelativeLayout(viewGroup.getContext());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout, new ViewGroup.LayoutParams(-1, -2));
                    relativeLayout.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    relativeLayout.setFocusable(true);
                    relativeLayout.setFocusableInTouchMode(true);
                    if (relativeLayout.getLayoutParams() == null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout, new RecyclerView.LayoutParams(-1, -2));
                    }
                    return new C1484920odT(relativeLayout, this.g, this.e, this.i);
                }
                InterfaceC1588860rL7<AbstractC1587520rIx<?>> interfaceC1588860rL7LLLLJI = LLLLJI();
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.a, R.layout.__res_0x7f0d3c9a, viewGroup, false);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2.getLayoutParams() == null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, new RecyclerView.LayoutParams(-1, -2));
                }
                return new C1588720rKt(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, interfaceC1588860rL7LLLLJI, this.e);
            }
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.a, R.layout.__res_0x7f0d4128, viewGroup, false);
            final ACListenerS258S0000000_2 aCListenerS258S0000000_2 = this.j;
            final C1589640rMN c1589640rMN = this.e;
            return new AbstractC1588890rLA(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, aCListenerS258S0000000_2, c1589640rMN) { // from class: X.0rKy
                public final ImageView b;
                public final ImageView c;
                public final TextView d;
                public final View e;
                public final View.OnClickListener f;
                public final InterfaceC1588880rL9 g;

                {
                    super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
                    this.b = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, R.id.icon);
                    this.c = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, R.id.r0c);
                    this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, R.id.content);
                    this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, R.id.se1);
                    this.f = aCListenerS258S0000000_2;
                    this.g = c1589640rMN;
                }

                @Override // X.AbstractC1588890rLA
                public final void h2(AbstractC1587520rIx<?> abstractC1587520rIx, int i3, C1588990rLK c1588990rLK) {
                    if (!(abstractC1587520rIx instanceof AbstractC1587930rJc)) {
                        return;
                    }
                    this.d.setAlpha(1.0f);
                    AbstractC1587930rJc abstractC1587930rJc = (AbstractC1587930rJc) abstractC1587520rIx;
                    abstractC1587930rJc.LJJJI();
                    abstractC1587930rJc.LJJJ();
                    ImageView imageView = this.b;
                    abstractC1587930rJc.LJJJ();
                    imageView.setImageResource(R.drawable.__res_0x7f086b42);
                    abstractC1587930rJc.LJJJJ();
                    if (!TextUtils.isEmpty(abstractC1587930rJc.LJJJIL())) {
                        this.d.setText(abstractC1587930rJc.LJJJIL());
                    } else {
                        this.d.setText("");
                    }
                    if (c1588990rLK != null) {
                        TextView textView = this.d;
                        Intrinsics.checkNotNullParameter(textView, "textView");
                        c1588990rLK.LIZ(textView, true);
                        ImageView imageView2 = this.b;
                        Intrinsics.checkNotNullParameter(imageView2, "imageView");
                        C1588990rLK.LIZIZ(c1588990rLK, imageView2);
                        ImageView imageView3 = this.c;
                        Intrinsics.checkNotNullParameter(imageView3, "imageView");
                        C1588990rLK.LIZIZ(c1588990rLK, imageView3);
                    }
                    C1588470rKU.LJFF(C1588470rKU.LIZ(false, abstractC1587930rJc, this.g), this.e);
                    abstractC1587930rJc.LJJJJ();
                    this.itemView.setTag(abstractC1587930rJc);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, this.f);
                }
            };
        }
        C1588850rL6 c1588850rL6LIZ2 = C1589040rLP.LIZ(viewGroup.getContext());
        TextMessageRenderViewHolder textMessageRenderViewHolder2 = new TextMessageRenderViewHolder(c1588850rL6LIZ2, LLLLJI(), true, this.e, this.d);
        InterfaceC1589330rLs interfaceC1589330rLs2 = c1588850rL6LIZ2.LIZLLL;
        if (interfaceC1589330rLs2 != null) {
            interfaceC1589330rLs2.setDispatchCallback(textMessageRenderViewHolder2);
        }
        return textMessageRenderViewHolder2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        InterfaceC1590650rO0 interfaceC1590650rO0;
        AbstractC1588890rLA abstractC1588890rLA = (AbstractC1588890rLA) viewHolder;
        InterfaceC1589440rM3 interfaceC1589440rM3 = this.c;
        if (interfaceC1589440rM3 != null && i == 4) {
            interfaceC1589440rM3.preload();
        }
        AbstractC1587520rIx<?> message = this.b.get(i);
        C1589610rMK c1589610rMK = C1589610rMK.LIZ;
        c1589610rMK.LJII(message);
        abstractC1588890rLA.getClass();
        LLLLIL(abstractC1588890rLA, message, i);
        View itemView = abstractC1588890rLA.itemView;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(message, "message");
        InterfaceC1590650rO0 interfaceC1590650rO02 = null;
        if (message instanceof C1588430rKQ) {
            interfaceC1590650rO0 = ((C1588430rKQ) message).LJJIJIIJI.LIZLLL;
        } else {
            interfaceC1590650rO0 = message.LJJIIJ;
        }
        if (interfaceC1590650rO0 != null) {
            if (interfaceC1590650rO0.getShowTimestamp() == null) {
                interfaceC1590650rO0.LIZJ(Long.valueOf(SystemClock.elapsedRealtime()));
            }
            interfaceC1590650rO02 = interfaceC1590650rO0;
        }
        itemView.setTag(R.id._1ci_res_0x7f0ab226, interfaceC1590650rO02);
        c1589610rMK.LIZLLL(message);
        if (this.h) {
            this.h = false;
            HashMap map = new HashMap();
            map.put("event_name", "ON_FIRST_MSG_SHOW");
            map.put("msg_id", Long.valueOf(message.LIZIZ.getMessageId()));
            map.put("method", message.LIZIZ.getMessageMethod());
            LiveTraceLogger.inst().LIZIZ("ttlive_msg", map);
        }
    }

    public void LLLLIL(AbstractC1588890rLA abstractC1588890rLA, AbstractC1587520rIx abstractC1587520rIx, int i) {
        C1588990rLK c1588990rLK = this.e.LJIIL;
        abstractC1588890rLA.a = abstractC1587520rIx;
        abstractC1588890rLA.h2(abstractC1587520rIx, i, c1588990rLK);
    }
}
