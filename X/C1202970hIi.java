package X;

import android.graphics.Bitmap;
import android.net.Uri;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.event.CloseHalfChatEvent;
import com.ss.android.ugc.aweme.search.ai.EnterMobParams;
import com.ss.android.ugc.aweme.search.ai.module.DispatchTouchEventFrameLayout;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.input.SearchAIInputEditBar;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.input.SearchAIInputImageModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.share.SearchAiShareService;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.sug.SearchAiSug;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.SearchAiChatFragment;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.AiPageState;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.AiTTSViewModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiViewModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.data.AiDataHolderViewModel;
import com.ss.android.ugc.aweme.search.component.ui.event.SearchAiPageClickEvent;
import com.ss.android.ugc.aweme.search.component.ui.event.Type;
import defpackage.v2;
import java.lang.ref.SoftReference;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.0hIi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1202970hIi extends FrameLayout implements InterfaceC1204170hKe {
    public final FragmentActivity a;
    public C1202560hI3 b;
    public SearchAiChatFragment c;
    public final Lazy d;
    public final Lazy e;
    public SearchAIInputEditBar f;
    public final SearchAiSug g;
    public final C1206640hOd h;
    public final DispatchTouchEventFrameLayout i;
    public final DispatchTouchEventFrameLayout j;
    public final SearchAiShareService k;
    public SearchAIInputEditBar l;

    /* renamed from: m, reason: collision with root package name */
    public final AbstractC1203350hJK f3066m;
    public final boolean n;
    public C1204770hLc o;

    @Deprecated(message = "inputBar")
    public static /* synthetic */ void getEditBar$annotations() {
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onCloseHalfChatEventEvent(CloseHalfChatEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    @Override // X.InterfaceC1204170hKe
    public InterfaceC1204290hKq getInputEditBar() {
        return this.l;
    }

    public final C1202560hI3 getPageConfig() {
        return this.b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    private final C1200530hEm getPageConfigVM() {
        return C895680YyB.LIZ(this.a);
    }

    private final C1204250hKm getPerformanceVM() {
        return C895690YyC.LIZ(this.a);
    }

    private final AiTTSViewModel getTtsViewModel() {
        return C1190700gyv.LIZ(this.a);
    }

    public final C1203130hIy getOperationVM() {
        return C897720Z3n.LIZ(this.a);
    }

    public final C1201570hGS getQueryViewModel() {
        return C0KIM.LIZ(this.a);
    }

    public final SearchAiViewModel getViewModel() {
        return C517580KBl.LIZ(this.a);
    }

    @Override // X.InterfaceC1204170hKe
    public InterfaceC1204520hLD getAiTTS() {
        AiTTSViewModel ttsViewModel = getTtsViewModel();
        if (ttsViewModel != null) {
            return ttsViewModel.a;
        }
        return null;
    }

    public final AiDataHolderViewModel getDataHolderViewModel() {
        return (AiDataHolderViewModel) this.e.getValue();
    }

    public final C1203740hJx getPageSwitchVM() {
        return (C1203740hJx) this.d.getValue();
    }

    public final void LIZIZ() {
        AiPageState value;
        SearchAiViewModel viewModel;
        MutableLiveData<AiPageState> mutableLiveData;
        MutableLiveData<AiPageState> mutableLiveData2;
        SearchAiViewModel viewModel2 = getViewModel();
        if (viewModel2 != null && (mutableLiveData2 = viewModel2.g) != null) {
            value = mutableLiveData2.getValue();
        } else {
            value = null;
        }
        AiPageState aiPageState = AiPageState.CHAT;
        if (value != aiPageState && (viewModel = getViewModel()) != null && (mutableLiveData = viewModel.g) != null) {
            mutableLiveData.setValue(aiPageState);
        }
    }

    public final void LIZJ(C1202560hI3 pageConfig) {
        boolean z;
        Intrinsics.checkNotNullParameter(pageConfig, "pageConfig");
        this.b = pageConfig;
        SearchAiViewModel viewModel = getViewModel();
        if (viewModel != null) {
            viewModel.a = pageConfig;
        }
        SearchAiViewModel viewModel2 = getViewModel();
        if (viewModel2 != null) {
            C1200530hEm pageConfigVM = getPageConfigVM();
            if (pageConfigVM != null) {
                z = pageConfigVM.c;
            } else {
                z = false;
            }
            viewModel2.cl1(pageConfig, z, getQueryViewModel());
        }
        SearchAIInputEditBar searchAIInputEditBar = this.f;
        if (searchAIInputEditBar != null) {
            searchAIInputEditBar.LJIIL();
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.ui.SearchAiPage", "com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_ui_SearchAiPage_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(String str) {
        String enterFromSecond;
        String enterMethod;
        String enterType;
        String groupId;
        MutableLiveData<AiPageState> mutableLiveData;
        AiPageState value;
        C1202560hI3 c1202560hI3Yk1;
        EnterMobParams enterMobParams;
        C1202560hI3 c1202560hI3Yk12;
        EnterMobParams enterMobParams2;
        C1202560hI3 c1202560hI3Yk13;
        EnterMobParams enterMobParams3;
        C1202560hI3 c1202560hI3Yk14;
        EnterMobParams enterMobParams4;
        SearchAiPageClickEvent searchAiPageClickEvent = new SearchAiPageClickEvent();
        searchAiPageClickEvent.LJJIJIIJI(this.b.LIZ.getEnterFrom());
        C1200530hEm pageConfigVM = getPageConfigVM();
        String str2 = null;
        if (pageConfigVM != null && (c1202560hI3Yk14 = pageConfigVM.Yk1()) != null && (enterMobParams4 = c1202560hI3Yk14.LIZ) != null) {
            enterFromSecond = enterMobParams4.getEnterFromSecond();
        } else {
            enterFromSecond = null;
        }
        searchAiPageClickEvent.LJJJLL(enterFromSecond);
        C1200530hEm pageConfigVM2 = getPageConfigVM();
        if (pageConfigVM2 != null && (c1202560hI3Yk13 = pageConfigVM2.Yk1()) != null && (enterMobParams3 = c1202560hI3Yk13.LIZ) != null) {
            enterMethod = enterMobParams3.getEnterMethod();
        } else {
            enterMethod = null;
        }
        searchAiPageClickEvent.LJJJLZIJ(enterMethod);
        C1200530hEm pageConfigVM3 = getPageConfigVM();
        if (pageConfigVM3 != null && (c1202560hI3Yk12 = pageConfigVM3.Yk1()) != null && (enterMobParams2 = c1202560hI3Yk12.LIZ) != null) {
            enterType = enterMobParams2.getEnterType();
        } else {
            enterType = null;
        }
        searchAiPageClickEvent.LJJJZ(enterType);
        C1200530hEm pageConfigVM4 = getPageConfigVM();
        if (pageConfigVM4 != null && (c1202560hI3Yk1 = pageConfigVM4.Yk1()) != null && (enterMobParams = c1202560hI3Yk1.LIZ) != null) {
            groupId = enterMobParams.getGroupId();
        } else {
            groupId = null;
        }
        searchAiPageClickEvent.LJJIJIL(groupId);
        searchAiPageClickEvent.LJLJL(str);
        SearchAiViewModel viewModel = getViewModel();
        if (viewModel != null && (mutableLiveData = viewModel.g) != null && (value = mutableLiveData.getValue()) != null && C1203030hIo.LIZ[value.ordinal()] == 1) {
            searchAiPageClickEvent.LJLJLLL("ai_chat");
            C1201570hGS queryViewModel = getQueryViewModel();
            if (queryViewModel != null) {
                str2 = queryViewModel.c;
            }
            searchAiPageClickEvent.LJJZ(str2);
        }
        searchAiPageClickEvent.post();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onShootConfirmEvent(C1202800hIR event) {
        SearchAIInputImageModule searchAIInputImageModuleLJIIIIZZ;
        String str;
        Intrinsics.checkNotNullParameter(event, "event");
        SearchAiViewModel viewModel = getViewModel();
        if (viewModel != null) {
            viewModel.A = event.LIZJ;
        }
        if (event.LIZLLL == null) {
            SearchAIInputEditBar searchAIInputEditBar = this.f;
            if (searchAIInputEditBar != null) {
                searchAIInputEditBar.LJJIFFI(null);
            }
            SoftReference<Bitmap> softReference = event.LIZIZ;
            if (softReference != null) {
                Bitmap bitmap = softReference.get();
                SearchAIInputEditBar searchAIInputEditBar2 = this.f;
                if (searchAIInputEditBar2 != null) {
                    searchAIInputEditBar2.LJJ(bitmap);
                    return;
                }
                return;
            }
            SearchAIInputEditBar searchAIInputEditBar3 = this.f;
            if (searchAIInputEditBar3 == null) {
                return;
            }
            searchAIInputEditBar3.LJJ((Bitmap) new SoftReference(C1218180hhF.LJII(Uri.parse(event.LIZ))).get());
            return;
        }
        SearchAiViewModel viewModel2 = getViewModel();
        if (viewModel2 != null) {
            viewModel2.z = "high_frequency_word";
        }
        C1200360hEV c1200360hEV = new C1200360hEV(event.LIZIZ, null);
        C1201570hGS queryViewModel = getQueryViewModel();
        if (queryViewModel != null) {
            String str2 = event.LIZLLL;
            SearchAIInputEditBar searchAIInputEditBar4 = this.f;
            String str3 = "ai_pic_text_search";
            if (searchAIInputEditBar4 != null && (searchAIInputImageModuleLJIIIIZZ = searchAIInputEditBar4.LJIIIIZZ()) != null && (str = searchAIInputImageModuleLJIIIIZZ.LJIIJ) != null) {
                str3 = str;
            }
            queryViewModel.Yk1(new C1197360h9f(str2, str3, Type.Image, null, null, c1200360hEV, null, null, false, null, false, null, 3800), false, true);
        }
        SearchAIInputEditBar searchAIInputEditBar5 = this.f;
        if (searchAIInputEditBar5 == null) {
            return;
        }
        searchAIInputEditBar5.LJIJ(true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0682  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1202970hIi(com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.SearchAiActivity r28, X.C1202560hI3 r29) {
        /*
            Method dump skipped, instructions count: 1712
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1202970hIi.<init>(com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.SearchAiActivity, X.0hI3):void");
    }
}
