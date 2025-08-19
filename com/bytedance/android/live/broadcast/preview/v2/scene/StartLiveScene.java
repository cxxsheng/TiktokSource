package com.bytedance.android.live.broadcast.preview.v2.scene;

import X.C0QJJ;
import X.C1444860nar;
import X.C1444870nas;
import X.C280670AsY;
import X.InterfaceC1302800jtj;
import X.InterfaceC1442040nWJ;
import X.InterfaceC1444510naI;
import X.InterfaceC1445020nb7;
import X.InterfaceC1445130nbI;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.broadcast.api.model.PreviewSourceParam;
import com.bytedance.android.live.broadcast.api.scope.global.IBroadcastInitService;
import com.bytedance.android.live.broadcast.preview.v2.corepath.PreviewPageCorePathWayManager;
import com.bytedance.android.live.broadcast.preview.v2.mediacore.VideoAudioEffectCoreManager;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.comp.base.AbsFragmentScene;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.init.LiveInitAssistant;
import com.bytedance.livesdk.init.LiveInitExecutorProxy;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class StartLiveScene extends AbsFragmentScene implements InterfaceC1442040nWJ {
    public final Fragment c;
    public final Lazy d;
    public final ViewModelCenter e;
    public final PreviewPageCorePathWayManager f;
    public final VideoAudioEffectCoreManager g;
    public final C1444860nar h;
    public C1444870nas i;
    public final C280670AsY j;
    public View k;
    public InterfaceC1302800jtj l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC1445130nbI f5631m;
    public boolean n;

    @Override // X.InterfaceC1445080nbD
    public final C280670AsY LIZIZ() {
        return this.j;
    }

    @Override // X.InterfaceC1445080nbD
    public final Fragment getFragment() {
        return this.c;
    }

    @Override // X.InterfaceC1445080nbD
    public final <T extends C0QJJ> T LIZJ() {
        C1444870nas c1444870nas = this.i;
        Intrinsics.checkNotNull(c1444870nas, "null cannot be cast to non-null type T of com.bytedance.android.live.broadcast.preview.v2.scene.StartLiveScene.getCurInitData");
        return c1444870nas;
    }

    public final C1444870nas LJ() {
        C1444870nas c1444870nas = this.i;
        Intrinsics.checkNotNull(c1444870nas, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.preview.v2.scene.StartLiveSceneInitData");
        return c1444870nas;
    }

    @Override // X.InterfaceC1445080nbD
    public final C0QJJ getInitData() {
        C1444870nas c1444870nas = this.i;
        Intrinsics.checkNotNull(c1444870nas, "null cannot be cast to non-null type com.bytedance.android.livesdk.comp.base.ISceneInitData");
        return c1444870nas;
    }

    @Override // X.InterfaceC1442040nWJ
    public final View LIZ() {
        View mRootView = getMRootView();
        if (!(mRootView instanceof ViewGroup)) {
            return null;
        }
        return mRootView;
    }

    @Override // com.bytedance.android.livesdk.comp.base.AbsFragmentScene, X.InterfaceC1445080nbD
    public final Context getContext() {
        Context context = super.getContext();
        if (context == null) {
            return this.c.getContext();
        }
        return context;
    }

    public final LiveMode LIZLLL() {
        InterfaceC1444510naI interfaceC1444510naI = (InterfaceC1444510naI) this.j.getAbility(InterfaceC1444510naI.class);
        if (interfaceC1444510naI != null) {
            return interfaceC1444510naI.Kx();
        }
        return null;
    }

    public final boolean LJFF() {
        PreviewSourceParam previewSourceParam = this.i.LJIIL;
        if (previewSourceParam != null) {
            return Intrinsics.areEqual(previewSourceParam.isDailyMode(), Boolean.TRUE);
        }
        return false;
    }

    @Override // X.InterfaceC1445080nbD
    public final <T extends InterfaceC1445020nb7> T getAbility(Class<T> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (T) this.j.getAbility(key);
    }

    public StartLiveScene(Fragment sceneContext) {
        Intrinsics.checkNotNullParameter(sceneContext, "sceneContext");
        this.c = sceneContext;
        LiveInitAssistant.INSTANCE.getClass();
        if (LiveInitAssistant.LJII.LIZIZ) {
            LiveInitExecutorProxy.INSTANCE.ensureLazy("StartLiveScene");
        }
        IBroadcastInitService iBroadcastInitService = (IBroadcastInitService) ServiceManager.getService(IBroadcastInitService.class);
        if (iBroadcastInitService != null) {
            iBroadcastInitService.start("StartLiveScene");
        }
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 208));
        this.e = new ViewModelCenter(sceneContext);
        this.f = new PreviewPageCorePathWayManager(this);
        this.g = new VideoAudioEffectCoreManager(this);
        this.h = new C1444860nar(this);
        this.i = new C1444870nas(null);
        this.j = new C280670AsY("StartLivePage");
    }
}
