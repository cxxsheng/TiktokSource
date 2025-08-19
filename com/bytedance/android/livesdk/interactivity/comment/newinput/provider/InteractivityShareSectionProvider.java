package com.bytedance.android.livesdk.interactivity.comment.newinput.provider;

import X.AbstractC1581920r9v;
import X.AbstractC1582200rAN;
import X.C0XF0;
import X.C1581050r8W;
import X.C2133808Hl;
import X.C2582309xS;
import X.C269340AaH;
import X.C289910BHu;
import X.C791780Uuz;
import X.C849740XEz;
import X.InterfaceC1581070r8Y;
import X.InterfaceC1582650rB6;
import X.InterfaceC269330AaG;
import X.RunnableC1581400r95;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.interactivity.comment.newinput.framework.InputPanelSectionContainer;
import com.bytedance.android.livesdk.interactivity.comment.newinput.framework.InputSectionType;
import com.bytedance.android.livesdk.interactivity.comment.share.InteractivitySharePresenter;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.app.LiveCommonConstants;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import me.drakeet.multitype.Items;

/* loaded from: classes27.dex */
public final class InteractivityShareSectionProvider implements InterfaceC1582650rB6<InteractivityShareController, Object> {
    public static final String LIZLLL;
    public static final String LJ;
    public View LIZ;
    public AbstractC1582200rAN LIZIZ;
    public InteractivityShareController LIZJ;

    @Override // X.InterfaceC1582650rB6
    public final void LIZ() {
    }

    @Override // X.InterfaceC1582650rB6
    public final void LJFF() {
    }

    @Override // X.InterfaceC1582650rB6
    public final void LJI(boolean z) {
    }

    @Override // X.InterfaceC1582650rB6
    public final InputSectionType LIZIZ() {
        return InputSectionType.INTERACTIVITY_SHARE;
    }

    @Override // X.InterfaceC1582650rB6
    public final AbstractC1581920r9v LIZJ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1582650rB6
    public final void LIZLLL() {
        InteractivityShareController interactivityShareController = this.LIZJ;
        if (interactivityShareController != null) {
            MainThreadPostUtils.LIZLLL(interactivityShareController.h);
        }
    }

    public final class InteractivityShareController extends AbstractC1581920r9v implements InterfaceC269330AaG, InterfaceC1581070r8Y {
        public final RecyclerView c;
        public final ViewGroup d;
        public final HSImageView e;
        public final TextView f;
        public InteractivitySharePresenter g;
        public final RunnableC1581400r95 h;
        public boolean i;
        public final /* synthetic */ InteractivityShareSectionProvider j;

        @Override // X.InterfaceC269330AaG
        public final void bs() {
            UtilityKotlinExtentionsKt.LJIL(this.d);
            ImageLoader.LJIIJ(this.e, InteractivityShareSectionProvider.LIZLLL);
            UtilityKotlinExtentionsKt.LJIJI(this.c);
        }

        @Override // X.InterfaceC269330AaG
        public final void nS() {
            UtilityKotlinExtentionsKt.LJIL(this.d);
            ImageLoader.LJIIJ(this.e, InteractivityShareSectionProvider.LJ);
            UtilityKotlinExtentionsKt.LJIJI(this.c);
        }

        @Override // X.InterfaceC269330AaG
        public final void Ke(Items items) {
            Intrinsics.checkNotNullParameter(items, "items");
            UtilityKotlinExtentionsKt.LJIJI(this.d);
            C849740XEz c849740XEz = new C849740XEz(items);
            c849740XEz.LLLLJI(C2582309xS.class, new C1581050r8W(this));
            c849740XEz.LLLLJI(C269340AaH.class, new C0XF0<C269340AaH, C791780Uuz>() { // from class: X.0Uuy
                @Override // X.C0XF0
                public final void LIZIZ(RecyclerView.ViewHolder holder, C269340AaH item) {
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    Intrinsics.checkNotNullParameter(item, "item");
                }

                @Override // X.C0XF0
                public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                    Intrinsics.checkNotNullParameter(inflater, "inflater");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d4336, parent, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.0Uuz
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                            Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                        }
                    };
                }
            });
            this.c.setAdapter(c849740XEz);
            UtilityKotlinExtentionsKt.LJIL(this.c);
            if (this.i) {
                UtilityKotlinExtentionsKt.LJIL(this.f);
                PluginProperty<Integer> pluginProperty = C2133808Hl.LIZ;
                Integer numLIZ = pluginProperty.LIZ();
                if (numLIZ.intValue() < 3) {
                    C289910BHu.LJ(pluginProperty, Integer.valueOf(numLIZ.intValue() + 1));
                }
                MainThreadPostUtils.LIZJ(this.h, PageSessionHandleDelay.DEFAULT);
                this.i = false;
                return;
            }
            UtilityKotlinExtentionsKt.LJIJI(this.f);
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x0036  */
        @Override // X.InterfaceC1581070r8Y
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LJI(X.C2582309xS r9) {
            /*
                r8 = this;
                java.lang.String r0 = "item"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                com.bytedance.android.livesdk.interactivity.comment.newinput.provider.InteractivityShareSectionProvider r0 = r8.j
                X.0rAN r0 = r0.LIZIZ
                if (r0 == 0) goto La7
                android.content.Context r7 = r0.LJJIJL()
                if (r7 == 0) goto La7
                java.lang.String r0 = r9.LJFF
                if (r0 == 0) goto L97
                int r0 = r0.length()
                if (r0 == 0) goto L97
                java.lang.String r5 = r9.LJFF
                if (r5 == 0) goto L36
                r6 = 0
                android.net.Uri r2 = android.net.Uri.parse(r5)     // Catch: java.lang.Throwable -> L27
                if (r2 == 0) goto L34
                goto L44
            L27:
                r4 = move-exception
                java.lang.String r3 = "java/lang/Throwable"
                java.lang.String r2 = "1"
                java.lang.String r1 = "c.b.a.li.int.com4.new18.pro4.int134"
                java.lang.String r0 = "ismicappsc"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                r2 = r6
            L34:
                r1 = r6
                goto L48
            L36:
                java.lang.Class<com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler> r0 = com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler.class
                com.bytedance.android.live.base.IService r1 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
                com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler r1 = (com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler) r1
                java.lang.String r0 = r9.LJFF
                r1.handle(r7, r0)
                goto L69
            L44:
                java.lang.String r1 = r2.getHost()
            L48:
                java.lang.String r0 = "microapp"
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                if (r0 != 0) goto L5e
                if (r2 == 0) goto L56
                java.lang.String r6 = r2.getHost()
            L56:
                java.lang.String r0 = "microgame"
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
                if (r0 == 0) goto L36
            L5e:
                java.lang.Class<com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService> r0 = com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService.class
                com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
                com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService r0 = (com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService) r0
                r0.openMiniAppToShare(r5)
            L69:
                java.lang.String r0 = r9.LJIIJ
                if (r0 == 0) goto L89
                int r0 = r0.length()
                if (r0 == 0) goto L89
                com.bytedance.android.livesdk.interactivity.comment.share.InteractivityShareAppLogger r3 = com.bytedance.android.livesdk.interactivity.comment.share.InteractivityShareAppLogger.LIZ
                java.lang.String r2 = r9.LJIIJ
                java.lang.String r0 = "buttonTrackingEventName"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
                kotlin.jvm.internal.ALambdaS889S0100000_5 r1 = new kotlin.jvm.internal.ALambdaS889S0100000_5
                r0 = 113(0x71, float:1.58E-43)
                r1.<init>(r9, r0)
                r3.getClass()
                X.C1577000r1z.LIZ(r2, r1)
            L89:
                boolean r0 = r9.LJI
                if (r0 == 0) goto La7
                com.bytedance.android.livesdk.interactivity.comment.newinput.provider.InteractivityShareSectionProvider r0 = r8.j
                X.0rAN r0 = r0.LIZIZ
                if (r0 == 0) goto La7
                r0.LJJIII()
                return
            L97:
                com.bytedance.android.livesdk.interactivity.comment.share.InteractivitySharePresenter r0 = r8.g
                if (r0 == 0) goto L9e
                com.bytedance.android.livesdk.interactivity.comment.share.InteractivitySharePresenter.LJJJJLI(r9)
            L9e:
                com.bytedance.android.livesdk.interactivity.comment.newinput.provider.InteractivityShareSectionProvider r0 = r8.j
                X.0rAN r0 = r0.LIZIZ
                if (r0 == 0) goto La7
                r0.LJJIII()
            La7:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.comment.newinput.provider.InteractivityShareSectionProvider.InteractivityShareController.LJI(X.09xS):void");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Type inference failed for: r0v14, types: [X.0r95] */
        public InteractivityShareController(InteractivityShareSectionProvider interactivityShareSectionProvider, View view, AbstractC1582200rAN panelBridge) {
            boolean z;
            super(view, panelBridge);
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(panelBridge, "panelBridge");
            this.j = interactivityShareSectionProvider;
            this.c = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x36);
            this.d = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.heh);
            this.e = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f83);
            this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2u0_res_0x7f0abb59);
            this.h = new Runnable() { // from class: X.0r95
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    UtilityKotlinExtentionsKt.LJIJI(this.a.f);
                }
            };
            if (C2133808Hl.LIZ.LIZ().intValue() < 3) {
                z = true;
            } else {
                z = false;
            }
            this.i = z;
        }
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        LiveCommonConstants liveCommonConstants = LiveCommonConstants.INSTANCE;
        sb.append(liveCommonConstants.getObjectTosPath());
        sb.append("/obj/live-android/ttlive_video_search_empty.png");
        LIZLLL = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("https://");
        sb2.append(liveCommonConstants.getObjectTosPath());
        sb2.append("/obj/live-android/ttlive_video_search_error.png");
        LJ = StringBuilderCache.release(sb2);
    }

    @Override // X.InterfaceC1582650rB6
    public final void LJ() {
        InteractivitySharePresenter interactivitySharePresenter;
        View view = this.LIZ;
        if (view != null) {
            AbstractC1582200rAN abstractC1582200rAN = this.LIZIZ;
            int iLJJJIL = 0;
            if (abstractC1582200rAN != null && abstractC1582200rAN.LJJJIL() == 0) {
                int i = InputPanelSectionContainer.f6609m;
                iLJJJIL = InputPanelSectionContainer.f6609m;
            } else {
                AbstractC1582200rAN abstractC1582200rAN2 = this.LIZIZ;
                if (abstractC1582200rAN2 != null) {
                    iLJJJIL = abstractC1582200rAN2.LJJJIL();
                }
            }
            LayoutParamExtensionsKt.LJIIJ(view, iLJJJIL);
        }
        InteractivityShareController interactivityShareController = this.LIZJ;
        if (interactivityShareController != null && (interactivitySharePresenter = interactivityShareController.g) != null) {
            interactivitySharePresenter.LJJJJL();
        }
    }

    @Override // X.InterfaceC1582650rB6
    public final View LJII(AbstractC1582200rAN panelBridge) {
        Intrinsics.checkNotNullParameter(panelBridge, "panelBridge");
        FragmentActivity fragmentActivityLJJIJIIJIL = panelBridge.LJJIJIIJIL();
        if (fragmentActivityLJJIJIIJIL == null) {
            return null;
        }
        this.LIZIZ = panelBridge;
        View viewInflate = LayoutInflater.from(fragmentActivityLJJIJIIJIL).inflate(R.layout.__res_0x7f0d3bc9, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate);
        InteractivityShareController interactivityShareController = new InteractivityShareController(this, viewInflate, panelBridge);
        RecyclerView recyclerView = interactivityShareController.c;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        InteractivitySharePresenter interactivitySharePresenter = new InteractivitySharePresenter();
        interactivityShareController.g = interactivitySharePresenter;
        interactivitySharePresenter.attachView(interactivityShareController);
        this.LIZJ = interactivityShareController;
        this.LIZ = viewInflate;
        return viewInflate;
    }
}
