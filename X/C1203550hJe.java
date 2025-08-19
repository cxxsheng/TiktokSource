package X;

import Y.ACListenerS63S0100000_26;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAiInputHotZoneExperiment;
import com.ss.android.ugc.aweme.search.ai.EnterMobParams;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.input.SearchAIInputEditBar;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.input.panel.SearchAIPanelAlbum;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.input.panel.ShootExecutor;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiViewModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.core.StateType;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.inputpanel.AiInputPanelStateValue;
import com.ss.android.ugc.aweme.search.component.ui.event.AiInputButtonShowEvent;
import com.ss.android.ugc.aweme.search.component.ui.input.keyboard.opt.item.MultiTypeInputPanel;
import com.ss.android.ugc.aweme.search.component.ui.input.keyboard.opt.view.BottomAnimatorOpt;
import com.ss.android.ugc.aweme.search.component.ui.input.keyboard.opt.view.SoftInputResizeFuncLayoutView;
import com.ss.android.ugc.aweme.search.component.ui.utils.SearchAiFoldAndPadUtils;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hJe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1203550hJe {
    public final SoftInputResizeFuncLayoutView LIZ;
    public final SearchAIInputEditBar LIZIZ;
    public final FragmentActivity LIZJ;
    public MultiTypeInputPanel LIZLLL;
    public final C1203650hJo LJ;
    public final View LJFF;
    public final FrameLayout LJI;
    public final ImageView LJII;
    public final LinearLayout LJIIIIZZ;
    public boolean LJIIIZ;
    public final List<? extends C0L0L> LJIIJ;
    public Observer<C1I11> LJIIJJI;
    public final C1203580hJh LJIIL;

    public final SearchAiViewModel LIZIZ() {
        return C517580KBl.LIZ(this.LIZJ);
    }

    public final void LIZ() {
        InterfaceC1202680hIF interfaceC1202680hIFYk1;
        InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys0LJIILIIL;
        C1206890hP2 c1206890hP2;
        AbstractC1206910hP4 abstractC1206910hP4;
        if (!this.LJIIIZ) {
            return;
        }
        SearchAiViewModel searchAiViewModelLIZIZ = LIZIZ();
        if (searchAiViewModelLIZIZ != null && (interfaceC1202680hIFYk1 = searchAiViewModelLIZIZ.Yk1()) != null && (interfaceC891850Ys0LJIILIIL = interfaceC1202680hIFYk1.LJIILIIL()) != null && (c1206890hP2 = (C1206890hP2) interfaceC891850Ys0LJIILIIL.LLZLI(C1206890hP2.class)) != null && (abstractC1206910hP4 = (AbstractC1206910hP4) c1206890hP2.LIZ(StateType.INPUT_PANEL)) != null) {
            C775610UNw c775610UNw = new C775610UNw();
            c775610UNw.LIZ = AiInputPanelStateValue.DISMISS;
            abstractC1206910hP4.LIZIZ(c775610UNw);
        }
        this.LJIIIIZZ.setVisibility(8);
        this.LJII.setImageResource(R.drawable.__res_0x7f082934);
        this.LJIIIZ = false;
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        Observer<C1I11> observer = this.LJIIJJI;
        duxWindowAdaptManager.getClass();
        DuxWindowAdaptManager.LJIJJ(observer);
    }

    public final void LIZLLL() {
        String enterFrom;
        InterfaceC1202680hIF interfaceC1202680hIFYk1;
        InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys0LJIILIIL;
        C1206890hP2 c1206890hP2;
        AbstractC1206910hP4 abstractC1206910hP4;
        if (this.LJIIIZ) {
            return;
        }
        SearchAiViewModel searchAiViewModelLIZIZ = LIZIZ();
        if (searchAiViewModelLIZIZ != null && (interfaceC1202680hIFYk1 = searchAiViewModelLIZIZ.Yk1()) != null && (interfaceC891850Ys0LJIILIIL = interfaceC1202680hIFYk1.LJIILIIL()) != null && (c1206890hP2 = (C1206890hP2) interfaceC891850Ys0LJIILIIL.LLZLI(C1206890hP2.class)) != null && (abstractC1206910hP4 = (AbstractC1206910hP4) c1206890hP2.LIZ(StateType.INPUT_PANEL)) != null) {
            C775610UNw c775610UNw = new C775610UNw();
            c775610UNw.LIZ = AiInputPanelStateValue.EXPAND;
            abstractC1206910hP4.LIZIZ(c775610UNw);
        }
        this.LIZIZ.LJIILL.clearFocus();
        if (this.LIZLLL == null) {
            MultiTypeInputPanel multiTypeInputPanel = new MultiTypeInputPanel(this.LJIIIIZZ);
            this.LIZLLL = multiTypeInputPanel;
            this.LIZ.LIZIZ(multiTypeInputPanel.LIZ);
            this.LIZ.LIZ(2, this.LIZLLL);
        }
        this.LIZ.LJ(2, "showMultiPanel", false);
        List<? extends C0L0L> list = this.LJIIJ;
        if (list != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                C0L0L c0l0l = (C0L0L) it.next();
                c0l0l.getClass();
                AiInputButtonShowEvent aiInputButtonShowEvent = new AiInputButtonShowEvent();
                EnterMobParams enterMobParams = c0l0l.LIZIZ.LIZLLL;
                if (enterMobParams != null) {
                    enterFrom = enterMobParams.getEnterFrom();
                } else {
                    enterFrom = null;
                }
                aiInputButtonShowEvent.LJJIJIIJI(enterFrom);
                aiInputButtonShowEvent.LJLJLLL("ai_chat");
                aiInputButtonShowEvent.LJLL(c0l0l.LIZIZ.LIZJ);
                aiInputButtonShowEvent.post();
            }
        }
        this.LJII.setImageResource(R.drawable.__res_0x7f083221);
        this.LJIIIZ = true;
        if (SearchAiFoldAndPadUtils.LIZIZ() || SearchAiFoldAndPadUtils.LIZJ()) {
            DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
            LinearLayout linearLayout = this.LJIIIIZZ;
            InterfaceC1297170jke interfaceC1297170jke = new InterfaceC1297170jke() { // from class: X.0hKh
                @Override // X.InterfaceC1297170jke
                public final void onChange(C1I11 windowSizeUpdate) throws Resources.NotFoundException {
                    Intrinsics.checkNotNullParameter(windowSizeUpdate, "windowSizeUpdate");
                    this.LIZ.LIZJ(true);
                }
            };
            duxWindowAdaptManager.getClass();
            this.LJIIJJI = DuxWindowAdaptManager.LIZLLL(linearLayout, 3, false, interfaceC1297170jke);
        }
    }

    public final void LJ(int i) {
        SearchAiViewModel searchAiViewModelLIZIZ;
        MutableLiveData<Boolean> mutableLiveData;
        if (!C099T.LIZ() && (searchAiViewModelLIZIZ = LIZIZ()) != null && (mutableLiveData = searchAiViewModelLIZIZ.k) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
            this.LJI.setVisibility(8);
        } else {
            this.LJI.setVisibility(i);
        }
    }

    public final void LIZJ(boolean z) throws Resources.NotFoundException {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int screenWidth = ((UIUtils.getScreenWidth(AppContextManager.INSTANCE.getApplicationContext()) - (this.LIZJ.getResources().getDimensionPixelSize(R.dimen.__res_0x7f0709dd) * 2)) - (this.LIZJ.getResources().getDimensionPixelSize(R.dimen.__res_0x7f0709dc) * 4)) / 3;
        if (screenWidth < C938603ev.LIZ(8)) {
            screenWidth = this.LIZJ.getResources().getDimensionPixelSize(R.dimen.__res_0x7f0709db);
        }
        List<? extends C0L0L> list = this.LJIIJ;
        if (list != null) {
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C0L0L c0l0l = (C0L0L) obj;
                if (i % 4 > 0) {
                    ViewGroup.LayoutParams layoutParams = c0l0l.LIZJ.getLayoutParams();
                    if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                        marginLayoutParams.leftMargin = screenWidth;
                    }
                }
                if (!z) {
                    this.LJIIIIZZ.addView(c0l0l.LIZJ);
                }
                i = i2;
            }
        }
        if (z) {
            this.LJIIIIZZ.requestLayout();
        }
    }

    public C1203550hJe(View root, SoftInputResizeFuncLayoutView inputPanelView, final SearchAIInputEditBar inputEditBar, final FragmentActivity activity) throws Resources.NotFoundException {
        String enterFrom;
        String str;
        EnterMobParams enterMobParams;
        C1202560hI3 c1202560hI3;
        C1202560hI3 c1202560hI32;
        C1202560hI3 c1202560hI33;
        EnterMobParams enterMobParams2;
        FrameLayout.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(inputPanelView, "inputPanelView");
        Intrinsics.checkNotNullParameter(inputEditBar, "inputEditBar");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = inputPanelView;
        this.LIZIZ = inputEditBar;
        this.LIZJ = activity;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.lwm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        EditText editText = (EditText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LJ = new C1203650hJo(activity);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.w1u);
        this.LJFF = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.s1w);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.LJI = frameLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.s1v);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.LJII = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(inputPanelView, R.id._k_res_0x7f0a060b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        final LinearLayout linearLayout = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.LJIIIIZZ = linearLayout;
        InterfaceC1204310hKs interfaceC1204310hKs = new InterfaceC1204310hKs() { // from class: X.0hJg
            @Override // X.InterfaceC1204310hKs
            public final void LIZ(int i, boolean z) {
                List<InterfaceC1204310hKs> list = this.LIZ.LJIIL.LIZJ;
                if (list != null) {
                    Iterator<InterfaceC1204310hKs> it = list.iterator();
                    while (it.hasNext()) {
                        it.next().LIZ(i, z);
                    }
                }
            }

            @Override // X.InterfaceC1204310hKs
            public final void onPanelChange(int i, View view) {
                C1203580hJh c1203580hJh = this.LIZ.LJIIL;
                c1203580hJh.LIZ.setValue(Integer.valueOf(i));
                c1203580hJh.LIZIZ = i;
                List<InterfaceC1204310hKs> list = this.LIZ.LJIIL.LIZJ;
                if (list != null) {
                    Iterator it = ((ArrayList) list).iterator();
                    while (it.hasNext()) {
                        ((InterfaceC1204310hKs) it.next()).onPanelChange(i, view);
                    }
                }
            }
        };
        frameLayout.setVisibility(0);
        final EnterMobParams enterMobParams3 = null;
        if (SearchAiInputHotZoneExperiment.LIZ()) {
            ViewGroup.LayoutParams layoutParams2 = linearLayout.getLayoutParams();
            if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                layoutParams.topMargin = (int) C938603ev.LIZ(0);
            }
        }
        AiInputButtonShowEvent aiInputButtonShowEvent = new AiInputButtonShowEvent();
        SearchAiViewModel searchAiViewModelLIZIZ = LIZIZ();
        if (searchAiViewModelLIZIZ != null && (c1202560hI33 = searchAiViewModelLIZIZ.a) != null && (enterMobParams2 = c1202560hI33.LIZ) != null) {
            enterFrom = enterMobParams2.getEnterFrom();
        } else {
            enterFrom = null;
        }
        aiInputButtonShowEvent.LJJIJIIJI(enterFrom);
        if (LIZIZ() != null) {
            str = "ai_chat";
        } else {
            str = null;
        }
        aiInputButtonShowEvent.LJLJLLL(str);
        aiInputButtonShowEvent.LJLL("plus_sign");
        aiInputButtonShowEvent.post();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS63S0100000_26(this, 40));
        ArrayList arrayList = new ArrayList();
        SearchAiViewModel searchAiViewModelLIZIZ2 = LIZIZ();
        if (searchAiViewModelLIZIZ2 != null && (c1202560hI32 = searchAiViewModelLIZIZ2.a) != null) {
            enterMobParams = c1202560hI32.LIZ;
        } else {
            enterMobParams = null;
        }
        arrayList.add(new SearchAIPanelAlbum(linearLayout, inputEditBar, activity, enterMobParams));
        SearchAiViewModel searchAiViewModelLIZIZ3 = LIZIZ();
        if (searchAiViewModelLIZIZ3 != null && (c1202560hI3 = searchAiViewModelLIZIZ3.a) != null) {
            enterMobParams3 = c1202560hI3.LIZ;
        }
        arrayList.add(new C0L0L(linearLayout, inputEditBar, activity, enterMobParams3) { // from class: X.0KKO
            public final ShootExecutor LIZLLL;

            @Override // X.C0L0L
            public final void LIZ() {
                this.LIZLLL.LIZ();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(linearLayout, activity, new C0L0M(R.drawable.__res_0x7f0825e7, R.string.__res_0x7f117835, "shoot", enterMobParams3));
                Intrinsics.checkNotNullParameter(linearLayout, "panelView");
                Intrinsics.checkNotNullParameter(inputEditBar, "inputEditBar");
                Intrinsics.checkNotNullParameter(activity, "activity");
                this.LIZLLL = new ShootExecutor(activity);
            }
        });
        this.LJIIJ = arrayList;
        LIZJ(false);
        inputPanelView.LIZJ(new C0ZCT(), interfaceC1204310hKs, BottomAnimatorOpt.LIZ());
        inputPanelView.LIZ(-1, new C1204330hKu());
        inputPanelView.LIZ(-2, new C1203660hJp());
        InterfaceC1204840hLj interfaceC1204840hLj = new InterfaceC1204840hLj() { // from class: X.0hJl
            @Override // X.InterfaceC1204840hLj
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC1204840hLj
            public final boolean LIZ() {
                C1203650hJo c1203650hJo = this.LIZ.LJ;
                if (c1203650hJo.LIZIZ == null) {
                    c1203650hJo.LIZIZ = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(c1203650hJo.LIZ.getWindow(), R.id.cj);
                }
                RecyclerView recyclerView = c1203650hJo.LIZIZ;
                if (recyclerView != null && recyclerView.getLayoutManager() != null) {
                    return false;
                }
                return true;
            }
        };
        C1204760hLb c1204760hLb = inputPanelView.a;
        c1204760hLb.LIZJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        c1204760hLb.LIZ = interfaceC1204840hLj;
        C1204760hLb c1204760hLb2 = inputPanelView.a;
        c1204760hLb2.getClass();
        c1204760hLb2.LIZIZ = inputPanelView;
        inputPanelView.setEditText(editText);
        this.LJIIL = new C1203580hJh(this);
    }
}
