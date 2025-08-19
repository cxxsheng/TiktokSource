package X;

import Y.AObserverS256S0100000_26;
import android.os.SystemClock;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.text.presenter.BaseAiTextPresenter;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.text.viewmodel.AiTextRenderState;
import com.ss.android.ugc.aweme.search.ai.data.AiStatusRecordInfo;
import com.ss.android.ugc.aweme.search.ai.specificbiz.mob.SearchLoadingShowEvent;
import com.ss.android.ugc.aweme.search.ai.specificbiz.mob.SearchTextTimeEvent;
import com.ss.android.ugc.aweme.search.component.framework.viewmodel.ComponentAttachState;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hSv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1209300hSv<S> extends BaseAiTextPresenter<S> implements DefaultLifecycleObserver, ByteXGenericLifecycleObserver {
    public boolean h;
    public final AObserverS256S0100000_26 i;

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onDestroy(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onStop(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C1209560hTL Z() {
        C1209290hSu c1209290hSu = (C1209290hSu) this.b;
        if (c1209290hSu != null) {
            return c1209290hSu.d;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b0() {
        Map<String, Object> map;
        C1209560hTL c1209560hTLZ = Z();
        if (c1209560hTLZ != null && c1209560hTLZ.LIZLLL > 0) {
            SearchTextTimeEvent searchTextTimeEvent = new SearchTextTimeEvent();
            searchTextTimeEvent.LJJJLIIL(SystemClock.elapsedRealtime() - c1209560hTLZ.LIZLLL);
            C1209290hSu c1209290hSu = (C1209290hSu) this.b;
            Map<String, Object> map2 = null;
            if (c1209290hSu != null) {
                map = c1209290hSu.e;
            } else {
                map = null;
            }
            searchTextTimeEvent.LJJ(map, false);
            C1209290hSu c1209290hSu2 = (C1209290hSu) this.b;
            if (c1209290hSu2 != null) {
                map2 = c1209290hSu2.f;
            }
            searchTextTimeEvent.LJJIIZ(map2);
            searchTextTimeEvent.post();
            c1209560hTLZ.LIZLLL = -1L;
        }
    }

    @Override // com.ss.android.ugc.aweme.search.ai.commonbiz.component.text.presenter.BaseAiTextPresenter, com.ss.android.ugc.aweme.search.component.framework.presenter.BaseAiComponentPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        C1184790gpO<ComponentAttachState> c1184790gpO;
        super.onUnBind();
        getQContext().lifecycleOwner().getLifecycle().removeObserver(this);
        C1208590hRm c1208590hRm = (C1208590hRm) this.g.getValue();
        if (c1208590hRm != null && (c1184790gpO = c1208590hRm.a) != null) {
            c1184790gpO.removeObserver(this.i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c0() {
        InterfaceC1209350hT0 interfaceC1209350hT0;
        C1209290hSu c1209290hSu;
        InterfaceC1209350hT0 interfaceC1209350hT02;
        AiStatusRecordInfo aiStatusRecordInfoLIZ;
        Map<String, Object> map;
        InterfaceC1209350hT0 interfaceC1209350hT03;
        C1209290hSu c1209290hSu2 = (C1209290hSu) this.b;
        if (c1209290hSu2 != null && (interfaceC1209350hT0 = c1209290hSu2.i) != null && interfaceC1209350hT0.LIZIZ()) {
            C1209290hSu c1209290hSu3 = (C1209290hSu) this.b;
            if ((c1209290hSu3 == null || (interfaceC1209350hT03 = c1209290hSu3.i) == null || !Intrinsics.areEqual(interfaceC1209350hT03.LJFF(), Boolean.TRUE)) && (c1209290hSu = (C1209290hSu) this.b) != null && (interfaceC1209350hT02 = c1209290hSu.i) != null && (aiStatusRecordInfoLIZ = interfaceC1209350hT02.LIZ()) != null) {
                long ts_request_answer = aiStatusRecordInfoLIZ.getTs_request_answer();
                SearchLoadingShowEvent searchLoadingShowEvent = new SearchLoadingShowEvent();
                searchLoadingShowEvent.LJLJL("words_leave");
                searchLoadingShowEvent.LJJJLIIL(System.currentTimeMillis() - ts_request_answer);
                C1209290hSu c1209290hSu4 = (C1209290hSu) this.b;
                Map<String, Object> map2 = null;
                if (c1209290hSu4 != null) {
                    map = c1209290hSu4.e;
                } else {
                    map = null;
                }
                searchLoadingShowEvent.LJJ(map, false);
                C1209290hSu c1209290hSu5 = (C1209290hSu) this.b;
                if (c1209290hSu5 != null) {
                    map2 = c1209290hSu5.f;
                }
                searchLoadingShowEvent.LJJIIZ(map2);
                searchLoadingShowEvent.LJJI("leave_phase", "answer");
                searchLoadingShowEvent.post();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.search.ai.commonbiz.component.text.presenter.BaseAiTextPresenter, com.ss.android.ugc.aweme.search.component.framework.presenter.BaseAiComponentPresenter
    public final /* bridge */ /* synthetic */ void U(C1209290hSu c1209290hSu) {
        U(c1209290hSu);
    }

    @Override // com.ss.android.ugc.aweme.search.ai.commonbiz.component.text.presenter.BaseAiTextPresenter
    public final void Y(AiTextRenderState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        a0(state);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onPause(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.h = false;
        b0();
        c0();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1209300hSv(InterfaceC1208750hS2<S, C1209290hSu> modelProvider) {
        super(modelProvider);
        Intrinsics.checkNotNullParameter(modelProvider, "modelProvider");
        this.h = true;
        this.i = new AObserverS256S0100000_26(this, 40);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onResume(LifecycleOwner owner) {
        C1209560hTL c1209560hTLZ;
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.h = true;
        C1209560hTL c1209560hTLZ2 = Z();
        if (c1209560hTLZ2 != null && c1209560hTLZ2.LIZLLL == -1 && (c1209560hTLZ = Z()) != null) {
            c1209560hTLZ.LIZLLL = SystemClock.elapsedRealtime();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.search.ai.commonbiz.component.text.presenter.BaseAiTextPresenter
    /* renamed from: X */
    public final void U(C1209290hSu moduleModel) {
        boolean z;
        C1184790gpO<AiTextRenderState> c1184790gpO;
        C1209290hSu c1209290hSu;
        C1209560hTL c1209560hTL;
        AiStatusRecordInfo aiStatusRecordInfoLIZ;
        Map<String, Object> map;
        Map<String, Object> map2;
        InterfaceC1209350hT0 interfaceC1209350hT0;
        C1184790gpO<ComponentAttachState> c1184790gpO2;
        Intrinsics.checkNotNullParameter(moduleModel, "moduleModel");
        super.U(moduleModel);
        C1208590hRm c1208590hRm = (C1208590hRm) this.g.getValue();
        if (c1208590hRm != null && (c1184790gpO2 = c1208590hRm.a) != null) {
            c1184790gpO2.observe(getQContext().lifecycleOwner(), this.i);
        }
        getQContext().lifecycleOwner().getLifecycle().addObserver(this);
        C1209290hSu c1209290hSu2 = (C1209290hSu) this.b;
        if (c1209290hSu2 != null && (interfaceC1209350hT0 = c1209290hSu2.i) != null && interfaceC1209350hT0.LIZIZ()) {
            z = true;
        } else {
            z = false;
        }
        AiTextRenderState value = null;
        if (z && (c1209290hSu = (C1209290hSu) this.b) != null && ((c1209560hTL = c1209290hSu.d) == null || !c1209560hTL.LIZJ)) {
            C1209560hTL c1209560hTL2 = c1209290hSu.d;
            if (c1209560hTL2 != null) {
                c1209560hTL2.LIZJ = true;
            }
            InterfaceC1209350hT0 interfaceC1209350hT02 = c1209290hSu.i;
            if (interfaceC1209350hT02 != null && (aiStatusRecordInfoLIZ = interfaceC1209350hT02.LIZ()) != null) {
                long ts_request_answer = aiStatusRecordInfoLIZ.getTs_request_answer();
                SearchLoadingShowEvent searchLoadingShowEvent = new SearchLoadingShowEvent();
                searchLoadingShowEvent.LJJJLIIL(System.currentTimeMillis() - ts_request_answer);
                searchLoadingShowEvent.LJLJL("loading_play");
                C1209290hSu c1209290hSu3 = (C1209290hSu) this.b;
                if (c1209290hSu3 != null) {
                    map = c1209290hSu3.e;
                } else {
                    map = null;
                }
                searchLoadingShowEvent.LJJ(map, false);
                C1209290hSu c1209290hSu4 = (C1209290hSu) this.b;
                if (c1209290hSu4 != null) {
                    map2 = c1209290hSu4.f;
                } else {
                    map2 = null;
                }
                searchLoadingShowEvent.LJJIIZ(map2);
                searchLoadingShowEvent.post();
            }
        }
        C1208270hRG c1208270hRGW = W();
        if (c1208270hRGW != null && (c1184790gpO = c1208270hRGW.b) != null) {
            value = c1184790gpO.getValue();
        }
        a0(value);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0166  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a0(com.ss.android.ugc.aweme.search.ai.commonbiz.component.text.viewmodel.AiTextRenderState r9) {
        /*
            Method dump skipped, instructions count: 360
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1209300hSv.a0(com.ss.android.ugc.aweme.search.ai.commonbiz.component.text.viewmodel.AiTextRenderState):void");
    }
}
