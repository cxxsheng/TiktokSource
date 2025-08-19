package X;

import Y.ACListenerS37S0200000_24;
import Y.ASListenerS15S0100000_24;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.service.IVideoSpeedService;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.layout.AbsRecallableMessageButton;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.layout.IMContactDescItemLayout;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.layout.IMContactLayout;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.share.socialpanel.adapter.AdFeedbackViewHolder;
import com.ss.android.ugc.aweme.share.socialpanel.dialog.SocialActionsPanelActionBar;
import com.ss.android.ugc.aweme.share.socialpanel.viewmodel.SocialActionsPanelVM;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0eBr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1083400eBr extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final InterfaceC1083820eCX a;
    public final LifecycleOwner b;
    public C1084050eCu c;
    public int d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.a.getViewModel().f).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        Object obj = ((ArrayList) this.a.getViewModel().f).get(i);
        if (obj instanceof C1083550eC6) {
            return 3;
        }
        if (obj instanceof C1083450eBw) {
            return 4;
        }
        if (obj instanceof C1083540eC5) {
            return 5;
        }
        if (obj instanceof C1083530eC4) {
            return 1;
        }
        if (obj instanceof C1083300eBh) {
            return 2;
        }
        if (obj instanceof C1083470eBy) {
            return 13;
        }
        if (obj instanceof C1083460eBx) {
            return 7;
        }
        if (obj instanceof C1083500eC1) {
            return 8;
        }
        if (obj instanceof C1083430eBu) {
            return 14;
        }
        return 0;
    }

    public C1083400eBr(InterfaceC1083820eCX mContentPanelCallback, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(mContentPanelCallback, "mContentPanelCallback");
        this.a = mContentPanelCallback;
        this.b = lifecycleOwner;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(final ViewGroup parent, int i) throws Throwable {
        int i2;
        String str;
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        if (i == 1) {
            i2 = R.layout.__res_0x7f0d3377;
        } else if (i == 2) {
            i2 = R.layout.__res_0x7f0d337e;
        } else if (i == 13) {
            i2 = R.layout.__res_0x7f0d337f;
        } else if (i == 4) {
            i2 = R.layout.__res_0x7f0d33b0;
        } else if (i == 3) {
            i2 = R.layout.__res_0x7f0d339d;
        } else if (i == 14) {
            i2 = R.layout.__res_0x7f0d337b;
        } else if (!C1083510eC2.LIZIZ() && C1083510eC2.LIZJ()) {
            i2 = R.layout.__res_0x7f0d3376;
        } else {
            i2 = R.layout.__res_0x7f0d3375;
        }
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, i2, parent, false);
        if (i != 13) {
            if (i != 14) {
                switch (i) {
                    case 0:
                        if (C1083510eC2.LIZIZ()) {
                            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                            return new C1083020eBF(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.a.getViewModel().n, this.a.getViewModel().o);
                        }
                        if (C1083510eC2.LIZJ()) {
                            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                            final InterfaceC1083010eBE interfaceC1083010eBE = this.a.getViewModel().n;
                            final Aweme aweme = this.a.getViewModel().b;
                            return new AbstractC1082970eBA(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, interfaceC1083010eBE, aweme) { // from class: X.0eBU
                                public final AbsRecallableMessageButton e;

                                @Override // X.AbstractC1082970eBA
                                public final void h2() {
                                    IMContact iMContact;
                                    AbsRecallableMessageButton absRecallableMessageButton = this.e;
                                    OptionAction optionAction = null;
                                    if (absRecallableMessageButton != null) {
                                        C1083310eBi c1083310eBi = this.b;
                                        if (c1083310eBi != null) {
                                            iMContact = c1083310eBi.a;
                                        } else {
                                            iMContact = null;
                                        }
                                        absRecallableMessageButton.setContact(iMContact);
                                    }
                                    AbsRecallableMessageButton absRecallableMessageButton2 = this.e;
                                    if (absRecallableMessageButton2 != null) {
                                        absRecallableMessageButton2.a = this.b;
                                    }
                                    IMContactDescItemLayout iMContactDescItemLayout = this.a;
                                    if (iMContactDescItemLayout != null) {
                                        C1083310eBi c1083310eBi2 = this.b;
                                        if (c1083310eBi2 != null) {
                                            optionAction = c1083310eBi2.b;
                                        }
                                        iMContactDescItemLayout.setOptionAction(optionAction);
                                    }
                                }

                                @Override // X.AbstractC1082970eBA
                                public final void j2(boolean z) {
                                    int i3;
                                    AbsRecallableMessageButton absRecallableMessageButton = this.e;
                                    if (absRecallableMessageButton != null) {
                                        if (z) {
                                            if (this.d) {
                                                i3 = 3;
                                            } else {
                                                i3 = 2;
                                            }
                                            absRecallableMessageButton.setStateDirectly(i3);
                                            this.a.LIZIZ();
                                            return;
                                        }
                                        absRecallableMessageButton.setStateDirectly(0);
                                    }
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                                    Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                                    AbsRecallableMessageButton absRecallableMessageButton = (AbsRecallableMessageButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.qst);
                                    this.e = absRecallableMessageButton;
                                    if (absRecallableMessageButton != null) {
                                        absRecallableMessageButton.setVisibility(0);
                                        absRecallableMessageButton.setFromNewSharePanel(true);
                                        absRecallableMessageButton.setAweme(aweme);
                                        absRecallableMessageButton.setSentDescResId(R.string.__res_0x7f118088);
                                        absRecallableMessageButton.setOnSendMessageTargetListener(interfaceC1083010eBE);
                                    }
                                }
                            };
                        }
                        if (C0MZA.LIZ()) {
                            C1084050eCu c1084050eCu = this.c;
                            if (c1084050eCu != null) {
                                str = c1084050eCu.LIZIZ;
                            } else {
                                str = null;
                            }
                            if (Intrinsics.areEqual(str, "inside_flashback")) {
                                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                                return new C1082960eB9(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.a.getViewModel().n);
                            }
                        }
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        return new AbstractC1082970eBA(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.a.getViewModel().n) { // from class: X.0eBD
                            @Override // X.AbstractC1082970eBA
                            public final void h2() {
                            }

                            @Override // X.AbstractC1082970eBA
                            public final void j2(boolean z) {
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.k45);
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                    C1362860lSb.LIZIZ(0.75f, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                                }
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.k45);
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS37S0200000_24(interfaceC1083010eBE, this, 89));
                                }
                            }
                        };
                    case 1:
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        return new C1361405Ej(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    case 2:
                        Context context = parent.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        return new C1083410eBs(context, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.a.getViewModel());
                    case 3:
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        final InterfaceC1083860eCb interfaceC1083860eCb = this.a.getViewModel().o;
                        Intrinsics.checkNotNull(interfaceC1083860eCb);
                        return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, interfaceC1083860eCb) { // from class: X.0eCh
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                                Intrinsics.checkNotNullParameter(interfaceC1083860eCb, "controlsCallback");
                                final SocialActionsPanelActionBar socialActionsPanelActionBar = (SocialActionsPanelActionBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.action_bar);
                                if (socialActionsPanelActionBar != null) {
                                    socialActionsPanelActionBar.f = interfaceC1083860eCb;
                                    C1083960eCl c1083960eCl = null;
                                    SocialActionsPanelVM viewModel = interfaceC1083860eCb.getViewModel();
                                    viewModel.cl1();
                                    socialActionsPanelActionBar.c = new C1083960eCl(socialActionsPanelActionBar);
                                    socialActionsPanelActionBar.d = new LinearLayoutManager(socialActionsPanelActionBar.a, 0, false);
                                    if (!socialActionsPanelActionBar.getVM().p && ((ArrayList) viewModel.i).size() < 5) {
                                        GridLayoutManager gridLayoutManager = new GridLayoutManager(socialActionsPanelActionBar.a, ((ArrayList) viewModel.i).size());
                                        socialActionsPanelActionBar.d = gridLayoutManager;
                                        socialActionsPanelActionBar.b.setLayoutManager(gridLayoutManager);
                                    }
                                    RecyclerView recyclerView = socialActionsPanelActionBar.b;
                                    LinearLayoutManager linearLayoutManager = socialActionsPanelActionBar.d;
                                    if (linearLayoutManager == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mActionLayoutManager");
                                        linearLayoutManager = null;
                                    }
                                    recyclerView.setLayoutManager(linearLayoutManager);
                                    C1083960eCl c1083960eCl2 = socialActionsPanelActionBar.c;
                                    if (c1083960eCl2 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mActionAdapter");
                                        c1083960eCl2 = null;
                                    }
                                    recyclerView.setAdapter(c1083960eCl2);
                                    recyclerView.addOnScrollListener(new ASListenerS15S0100000_24(socialActionsPanelActionBar, 13));
                                    C1083960eCl c1083960eCl3 = socialActionsPanelActionBar.c;
                                    if (c1083960eCl3 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mActionAdapter");
                                    } else {
                                        c1083960eCl = c1083960eCl3;
                                    }
                                    c1083960eCl.notifyDataSetChanged();
                                    TimonTransmit.android_view_View_postDelayed(socialActionsPanelActionBar, new Runnable() { // from class: X.0eCi
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            socialActionsPanelActionBar.LIZIZ();
                                        }
                                    }, 300L);
                                    interfaceC1083860eCb.onActionBarReady(socialActionsPanelActionBar);
                                }
                            }
                        };
                    case 4:
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        return new C1083440eBv(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    case 5:
                        InterfaceC1083820eCX interfaceC1083820eCX = this.a;
                        return new AdFeedbackViewHolder(parent, interfaceC1083820eCX, interfaceC1083820eCX.getViewModel().b, this.a.getViewModel().d);
                    case 6:
                        final Aweme aweme2 = this.a.getViewModel().b;
                        final ActionsManager actionsManager = this.a.getViewModel().d;
                        return new RecyclerView.ViewHolder(parent, aweme2, actionsManager) { // from class: X.0dua
                            /* JADX WARN: Illegal instructions before constructor call */
                            {
                                String str2;
                                Intrinsics.checkNotNullParameter(parent, "parent");
                                IVideoSpeedService iVideoSpeedService = C1072650duW.LIZ;
                                Context context2 = parent.getContext();
                                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                                ViewGroup.MarginLayoutParams marginLayoutParams = null;
                                if (actionsManager != null) {
                                    str2 = actionsManager.c;
                                } else {
                                    str2 = null;
                                }
                                View viewLIZ = C1072650duW.LIZ(context2, actionsManager, aweme2, str2);
                                ViewGroup.LayoutParams layoutParams = viewLIZ.getLayoutParams();
                                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                                    marginLayoutParams.topMargin = 0;
                                }
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLIZ, marginLayoutParams);
                                super(viewLIZ);
                            }
                        };
                    case 7:
                        final Aweme aweme3 = this.a.getViewModel().b;
                        final ActionsManager actionsManager2 = this.a.getViewModel().d;
                        return new RecyclerView.ViewHolder(parent, aweme3, actionsManager2) { // from class: X.0duZ
                            /* JADX WARN: Illegal instructions before constructor call */
                            {
                                String str2;
                                Intrinsics.checkNotNullParameter(parent, "parent");
                                IVideoSpeedService iVideoSpeedService = C1072650duW.LIZ;
                                Context context2 = parent.getContext();
                                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                                ViewGroup.MarginLayoutParams marginLayoutParams = null;
                                if (actionsManager2 != null) {
                                    str2 = actionsManager2.c;
                                } else {
                                    str2 = null;
                                }
                                View viewLIZIZ = C1072650duW.LIZIZ(context2, actionsManager2, aweme3, str2);
                                ViewGroup.LayoutParams layoutParams = viewLIZIZ.getLayoutParams();
                                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                                    marginLayoutParams.topMargin = 0;
                                }
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLIZIZ, marginLayoutParams);
                                super(viewLIZIZ);
                            }
                        };
                    case 8:
                        final ActionsManager actionsManager3 = this.a.getViewModel().d;
                        return new RecyclerView.ViewHolder(parent, actionsManager3) { // from class: X.0eBq
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                String str2;
                                super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3395, parent, false));
                                Intrinsics.checkNotNullParameter(parent, "parent");
                                IMContactLayout iMContactLayout = (IMContactLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.k51);
                                if (iMContactLayout != null) {
                                    iMContactLayout.setEnterfrom((actionsManager3 == null || (str2 = actionsManager3.c) == null) ? "unknown" : str2);
                                }
                            }
                        };
                    default:
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        return new AbstractC1082970eBA(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.a.getViewModel().n) { // from class: X.0eBD
                            @Override // X.AbstractC1082970eBA
                            public final void h2() {
                            }

                            @Override // X.AbstractC1082970eBA
                            public final void j2(boolean z) {
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.k45);
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                    C1362860lSb.LIZIZ(0.75f, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                                }
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.k45);
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS37S0200000_24(interfaceC1083010eBE, this, 89));
                                }
                            }
                        };
                }
            }
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new C1083420eBt(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1428705bm(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.a.getViewModel());
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0098  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r10, int r11) {
        /*
            Method dump skipped, instructions count: 722
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1083400eBr.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }
}
