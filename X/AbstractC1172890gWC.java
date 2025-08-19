package X;

import Y.AObjectS164S0100000_26;
import Y.ATListenerS105S0101000_26;
import android.app.Activity;
import android.os.Handler;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.constraintlayout.widget.Guideline;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.presenter.prefetch.SearchFeedPrefetcher;
import com.ss.android.ugc.aweme.discover.viewmodel.InterceptTouchEventViewModel;
import com.ss.android.ugc.aweme.keyword.SearchEditTextViewModel;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.model.voice.VoiceSearchParams;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.aweme.search.voice.component.AbsVosComponent;
import com.ss.android.ugc.aweme.search.voice.component.VosComponentImpl;
import com.ss.android.ugc.aweme.search.voice.constant.TouchModeEnum;
import com.ss.android.ugc.aweme.search.voice.constant.VosSignalEnum;
import com.ss.android.ugc.aweme.search.voice.view.VosContainer;
import com.ss.android.ugc.aweme.search.voice.viewmodel.VosViewModel;
import com.ss.android.ugc.aweme.ui.SearchEditText;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutCertDataHelper;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS116S1300000_26;
import kotlin.jvm.internal.ALambdaS189S1200000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gWC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public abstract class AbstractC1172890gWC {
    public final AbsVosComponent LIZ;
    public final String LIZIZ;
    public final Lazy LIZJ;
    public final Handler LIZLLL;
    public final RunnableC1172870gWA LJ;
    public final RunnableC1172910gWE LJFF;
    public final long LJI;
    public boolean LJII;
    public final Lazy LJIIIIZZ;
    public boolean LJIIIZ;
    public final Lazy LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public final Lazy LJIILIIL;
    public final Lazy LJIILJJIL;
    public final ATListenerS105S0101000_26 LJIILL;
    public final ViewTreeObserverOnWindowFocusChangeListenerC1172930gWG LJIILLIIL;
    public final Lazy LJIIZILJ;
    public int LJIJ;

    public abstract InterfaceC1172770gW0 LJ();

    public abstract String LJFF();

    public abstract InterfaceC1172940gWH LJII();

    public abstract String LJIIIIZZ();

    public abstract String LJIIJ();

    public boolean LJIILIIL() {
        return false;
    }

    public void LJIILLIIL(int i, int i2) {
    }

    public void LJIIZILJ() {
    }

    public void LJIJ() {
    }

    public String LJI() {
        return this.LIZIZ;
    }

    public final FragmentActivity LIZLLL() {
        return this.LIZ.a.LIZ;
    }

    public final VosViewModel LJIIJJI() {
        return this.LIZ.LJIIIZ();
    }

    public final VosContainer LJIIIZ() {
        return (VosContainer) this.LJIIIIZZ.getValue();
    }

    public void LIZ() {
        InterfaceC1163310gGk interfaceC1163310gGkLJ;
        LJII().closePanel();
        LJIIJJI().u.setValue(Boolean.FALSE);
        C1172920gWF.LIZ(LJIIJJI().x, VosSignalEnum.CLOSE_PANEL);
        if (this.LJIIIZ && !LJIIJJI().o && (interfaceC1163310gGkLJ = this.LIZ.LJ()) != null) {
            interfaceC1163310gGkLJ.Ak1("vos_close_panel");
        }
        LJIIJJI().k = null;
    }

    public void LJIILJJIL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LJI());
        sb.append(" onAvailable");
        C1170050gRc.LIZJ(StringBuilderCache.release(sb));
        LJIIJJI().f12221m = LJFF();
        LJIIJJI().n = LJIIIIZZ();
        this.LJIIL = true;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(LJIIIZ(), this.LJIILL);
    }

    public void LJIJI() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LJI());
        sb.append(" onUnavailable");
        C1170050gRc.LIZJ(StringBuilderCache.release(sb));
        this.LJIIL = false;
        if (((VosComponentImpl) this.LIZ).AD()) {
            ((VosComponentImpl) this.LIZ).LJIL(false);
        }
        if (((VosComponentImpl) this.LIZ).zR()) {
            ((VosComponentImpl) this.LIZ).LJIIZILJ();
        }
    }

    public void LJIIL() {
        C1172920gWF.LIZIZ(LJIIJJI().w, this.LIZ.a.LIZIZ, new AObjectS164S0100000_26(this, 203));
        ((LiveData) ((InterceptTouchEventViewModel) this.LIZ.a.LJFF.getValue()).d.getValue()).observe(this.LIZ.a.LIZIZ, new C511090JuK(new ALambdaS910S0100000_26(this, 663)));
        ((SearchEditTextViewModel) this.LIZ.a.LJII.getValue()).Yk1().observe(this.LIZ.a.LIZIZ, new C511090JuK(new ALambdaS910S0100000_26(this, 664)));
    }

    public void onEditorActionEvent(int i) {
        if (i == 3 && ((VosComponentImpl) this.LIZ).zR()) {
            this.LJIIIZ = false;
        }
    }

    public final void LJIJJLI(int i) {
        if (this.LJIJ != i) {
            this.LJIJ = i;
            Object value = this.LJIIJ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((Guideline) value).setGuidelinePercent(-1.0f);
            Object value2 = this.LJIIJ.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            ((Guideline) value2).setGuidelineBegin(i);
        }
    }

    /* JADX WARN: Type inference failed for: r0v19, types: [X.0gWG] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0gWE] */
    public AbstractC1172890gWC(VosComponentImpl component) {
        int iIJ0;
        Intrinsics.checkNotNullParameter(component, "component");
        this.LIZ = component;
        this.LIZIZ = "VosUiModule";
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1092));
        this.LIZLLL = SearchTool.LJII();
        this.LJ = new RunnableC1172870gWA(this);
        this.LJFF = new Runnable() { // from class: X.0gWE
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJIIJJI().el1(TouchModeEnum.PRESS);
                C1172920gWF.LIZ(this.a.LJIIJJI().x, VosSignalEnum.CLICK_RESUME);
                this.a.LJII().LIZ();
            }
        };
        this.LJI = component.e.getPressInterval();
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1090));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1088));
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1087));
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1089));
        this.LJIILL = new ATListenerS105S0101000_26(this, 0);
        this.LJIILLIIL = new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: X.0gWG
            @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
            public final void onWindowFocusChanged(boolean z) {
                if (this.a.LJII().LIZIZ().getVisibility() == 0 && !z) {
                    C1172920gWF.LIZ(this.a.LJIIJJI().x, VosSignalEnum.NOT_FOCUSABLE);
                }
            }
        };
        this.LJIIZILJ = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1091));
        LJIIL();
        InterfaceC1163310gGk interfaceC1163310gGkLJ = component.LJ();
        if (interfaceC1163310gGkLJ != null && (iIJ0 = interfaceC1163310gGkLJ.iJ0()) > 0) {
            LJIJJLI(iIJ0);
        }
        InterfaceC1163310gGk interfaceC1163310gGkLJ2 = component.LJ();
        if (interfaceC1163310gGkLJ2 != null) {
            interfaceC1163310gGkLJ2.KI0(component.a.LIZIZ, new AObjectS164S0100000_26(this, 202));
        }
        if (C1163010gGG.LIZIZ(component.a.LIZIZ().a) && this.LJIJ == 0) {
            LJIJJLI((int) (ScreenUtils.getScreenHeight(component.a.LIZ) * 0.615d));
        }
    }

    public void LJIILL(VosSignalEnum signal) {
        String keyword;
        Intrinsics.checkNotNullParameter(signal, "signal");
        if (!this.LJIIL) {
        }
        switch (C1173090gWW.LIZ[signal.ordinal()]) {
            case 1:
                C1381930lxM.LIZIZ(LIZLLL());
                break;
            case 2:
                C1381930lxM.LIZIZ(LIZLLL());
                break;
            case 3:
                AbsVosComponent absVosComponent = this.LIZ;
                if (!absVosComponent.a.LIZIZ.isAdded()) {
                    ((VosComponentImpl) absVosComponent).LJIIZILJ();
                    break;
                } else {
                    String value = absVosComponent.LJIIIZ().y.getValue();
                    if (value != null) {
                        SearchResultParam searchResultParamLIZ = absVosComponent.LJIIIZ().r;
                        if (searchResultParamLIZ != null) {
                            keyword = searchResultParamLIZ.getKeyword();
                        } else {
                            keyword = null;
                        }
                        if (Intrinsics.areEqual(value, keyword)) {
                            absVosComponent.LJIIIZ().q = null;
                            absVosComponent.LJIIIZ().r = null;
                        } else {
                            if (searchResultParamLIZ != null) {
                                SearchFeedPrefetcher searchFeedPrefetcher = SearchFeedPrefetcher.LIZ;
                                String uniquePredictId = searchResultParamLIZ.getUniquePredictId();
                                Intrinsics.checkNotNullExpressionValue(uniquePredictId, "getUniquePredictId(...)");
                                SearchFeedPrefetcher.LIZJ(uniquePredictId, "diff");
                            }
                            searchResultParamLIZ = absVosComponent.LIZ(value);
                        }
                        searchResultParamLIZ.setEnterPageType(absVosComponent.LIZLLL().hl1());
                        if (absVosComponent.LIZIZ(searchResultParamLIZ)) {
                            C1162590gFa.LIZ(searchResultParamLIZ, absVosComponent.LIZLLL());
                            SearchFeedPrefetcher searchFeedPrefetcher2 = SearchFeedPrefetcher.LIZ;
                            String searchSource = searchResultParamLIZ.getSearchSource();
                            Intrinsics.checkNotNullExpressionValue(searchSource, "getSearchSource(...)");
                            searchFeedPrefetcher2.LJII(searchSource, searchResultParamLIZ);
                        }
                        if (absVosComponent.LJIIIZ().i > 0) {
                            searchResultParamLIZ.setVosDuration(absVosComponent.LJIIIZ().i);
                        }
                        searchResultParamLIZ.setVosSoftVad(absVosComponent.LJIIIZ().j);
                        absVosComponent.LJIIIZ().o = true;
                        C1182980gmT.LIZ.getClass();
                        C1182980gmT.LJIIJJI(19, null, null, 0L);
                        absVosComponent.a.LIZ().openVoiceSearch(searchResultParamLIZ);
                        ((VosComponentImpl) absVosComponent).LJIIZILJ();
                        break;
                    }
                }
                break;
            case 4:
                AbsVosComponent absVosComponent2 = this.LIZ;
                String str = absVosComponent2.LJIIIZ().q;
                if (str != null) {
                    String strLIZJ = C21579419Qn.LIZJ();
                    SearchResultParam searchResultParamLIZ2 = absVosComponent2.LIZ(str);
                    searchResultParamLIZ2.setUniquePredictId(strLIZJ);
                    searchResultParamLIZ2.setPrefetchType("vos_soft_vad");
                    Intrinsics.checkNotNull(searchResultParamLIZ2);
                    if (absVosComponent2.LIZIZ(searchResultParamLIZ2)) {
                        absVosComponent2.LJIIIZ().j = 1;
                        searchResultParamLIZ2.setEnterPageType(absVosComponent2.LIZLLL().hl1());
                        C1162590gFa.LIZ(searchResultParamLIZ2, absVosComponent2.LIZLLL());
                        SearchFeedPrefetcher.LIZ.LIZLLL(searchResultParamLIZ2, null);
                        absVosComponent2.LJIIIZ().r = searchResultParamLIZ2;
                        break;
                    }
                }
                break;
            case 5:
            case 6:
                C1381930lxM.LIZIZ(LIZLLL());
                break;
            case 7:
            case 8:
                if (LJIIJJI().s == TouchModeEnum.PRESS) {
                    C1381930lxM.LIZIZ(LIZLLL());
                    break;
                }
                break;
            case 9:
                ((VosComponentImpl) this.LIZ).LJIIZILJ();
                break;
        }
    }

    public final boolean LIZIZ(String str, boolean z) {
        boolean z2;
        InterfaceC1163310gGk interfaceC1163310gGkLJ;
        if (!LJIIJJI().p) {
            VosViewModel vosViewModelLJIIJJI = LJIIJJI();
            FragmentActivity activity = LIZLLL();
            vosViewModelLJIIJJI.getClass();
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (!EzPermission.isGranted(activity, "android.permission.RECORD_AUDIO")) {
                C1170050gRc.LIZJ("do not have voice permission");
                z2 = false;
            } else {
                z2 = true;
            }
            vosViewModelLJIIJJI.p = z2;
            if (!LJIIJJI().p) {
                if (this.LJII) {
                    return LJIIJJI().p;
                }
                this.LJII = true;
                if (!LJIILIIL() && (interfaceC1163310gGkLJ = this.LIZ.LJ()) != null) {
                    interfaceC1163310gGkLJ.E60("vos_request_perm");
                }
                final VoiceSearchParams voiceSearchParams = new VoiceSearchParams(this.LIZ.LJIIIZ().b, z, this.LIZ.getEnterFrom(), str, this.LIZ.LIZJ());
                VosViewModel vosViewModelLJIIJJI2 = LJIIJJI();
                final FragmentActivity activity2 = LIZLLL();
                final String voiceButtonPosition = LJIIJJI().c;
                final C1172900gWD callback = (C1172900gWD) this.LJIIZILJ.getValue();
                vosViewModelLJIIJJI2.getClass();
                Intrinsics.checkNotNullParameter(activity2, "activity");
                Intrinsics.checkNotNullParameter(voiceButtonPosition, "voiceButtonPosition");
                Intrinsics.checkNotNullParameter(callback, "callback");
                final C1175620gab c1175620gab = new C1175620gab(activity2);
                if (C776220UQf.LIZ()) {
                    RouteOutCertDataHelper.INSTANCE.notifyRouteOutCertId("91408386", (Map<String, ? extends Object>) null, (Activity) null, (Map<String, ? extends Object>) null);
                }
                EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(activity2, TokenCert.Companion.with("bpea-voice_search_request_permission"));
                ezPermissionRequestBuilderWith.permissions("android.permission.RECORD_AUDIO");
                ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.0gaZ
                    @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                    public final void onResult(boolean z3, List<String> list, List<String> list2) {
                        Intrinsics.checkNotNullParameter(list, "<unused var>");
                        Intrinsics.checkNotNullParameter(list2, "<unused var>");
                        C1175620gab c1175620gab2 = c1175620gab;
                        QmiHandler.removeCallbacksAndMessages2(c1175620gab2.LIZIZ, null);
                        if (c1175620gab2.LIZJ) {
                            c1175620gab2.LIZ.LIZJ();
                        }
                        c1175620gab2.LIZJ = false;
                        if (C776220UQf.LIZ()) {
                            RouteOutCertDataHelper.INSTANCE.removeNotifiedRouteOutCertId("91408386");
                        }
                        if (!z3) {
                            FragmentActivity fragmentActivity = activity2;
                            VoiceSearchParams voiceSearchParams2 = voiceSearchParams;
                            String voiceButtonPosition2 = voiceButtonPosition;
                            InterfaceC1175580gaX interfaceC1175580gaX = callback;
                            String str2 = voiceSearchParams2.LIZIZ;
                            String enterFrom = voiceSearchParams2.LIZLLL;
                            String str3 = voiceSearchParams2.LJ;
                            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                            Intrinsics.checkNotNullParameter(voiceButtonPosition2, "voiceButtonPosition");
                            EventMapBuilder eventMapBuilder = new EventMapBuilder();
                            eventMapBuilder.appendParam("btm", str2);
                            eventMapBuilder.appendParam("enter_from", enterFrom);
                            eventMapBuilder.appendParam("voice_button_position", voiceButtonPosition2);
                            eventMapBuilder.appendParamIfNotEmpty("enter_type", str3);
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("window_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.search.voice.constant.VoiceSearchEvent", "com.ss.android.ugc.aweme.search.voice.constant.VoiceSearchEvent", "onWindowShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
                            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(fragmentActivity);
                            duxAlertDialogBuilder.title(fragmentActivity.getString(R.string.__res_0x7f117a1b, AppContextManager.INSTANCE.getStringAppName()));
                            duxAlertDialogBuilder.message(fragmentActivity.getString(R.string.__res_0x7f117a1a));
                            String string = fragmentActivity.getString(R.string.__res_0x7f117a18);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            duxAlertDialogBuilder.positiveButton(string, new ALambdaS116S1300000_26(fragmentActivity, voiceSearchParams2, voiceButtonPosition2, interfaceC1175580gaX, 3));
                            String string2 = fragmentActivity.getString(R.string.__res_0x7f117a19);
                            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                            duxAlertDialogBuilder.negativeButton(string2, new ALambdaS189S1200000_26(voiceSearchParams2, voiceButtonPosition2, interfaceC1175580gaX, 2));
                            duxAlertDialogBuilder.show();
                            InterfaceC1175580gaX interfaceC1175580gaX2 = callback;
                            if (interfaceC1175580gaX2 != null) {
                                interfaceC1175580gaX2.LIZLLL(voiceSearchParams);
                                return;
                            }
                            return;
                        }
                        InterfaceC1175580gaX interfaceC1175580gaX3 = callback;
                        if (interfaceC1175580gaX3 == null) {
                            return;
                        }
                        interfaceC1175580gaX3.LIZIZ(voiceSearchParams);
                    }
                });
            }
        }
        return LJIIJJI().p;
    }

    public void LJIJJ(String str, boolean z) {
        boolean zIsKeyboardShowing;
        View viewIA0;
        LJIIJJI().k = str;
        if (z) {
            if (!LIZIZ(str, z)) {
                return;
            }
            C1172920gWF.LIZ(LJIIJJI().x, VosSignalEnum.TOUCH_DOWN);
            LJIIJJI().el1(TouchModeEnum.CLICK);
            C1172920gWF.LIZ(LJIIJJI().x, VosSignalEnum.CLICK_ENTRANCE);
        }
        InterfaceC1163310gGk interfaceC1163310gGkLJ = this.LIZ.LJ();
        if (interfaceC1163310gGkLJ != null) {
            zIsKeyboardShowing = interfaceC1163310gGkLJ.isKeyboardShowing();
        } else {
            zIsKeyboardShowing = false;
        }
        this.LJIIIZ = zIsKeyboardShowing;
        if (!LJIILIIL()) {
            InterfaceC1163310gGk interfaceC1163310gGkLJ2 = this.LIZ.LJ();
            if (interfaceC1163310gGkLJ2 != null) {
                interfaceC1163310gGkLJ2.RL("vos_open_panel");
            }
        } else {
            InterfaceC1163310gGk interfaceC1163310gGkLJ3 = this.LIZ.LJ();
            if (interfaceC1163310gGkLJ3 != null) {
                interfaceC1163310gGkLJ3.Ak1("vos_open_panel");
            }
        }
        InterfaceC1163310gGk interfaceC1163310gGkLJ4 = this.LIZ.LJ();
        if (interfaceC1163310gGkLJ4 != null && (viewIA0 = interfaceC1163310gGkLJ4.iA0()) != null && (viewIA0 instanceof SearchEditText)) {
            ((SearchEditText) viewIA0).LIZJ();
        }
        LJII().LIZJ();
        LJIIJJI().u.setValue(Boolean.TRUE);
        C1172920gWF.LIZ(LJIIJJI().x, VosSignalEnum.OPEN_PANEL);
    }
}
