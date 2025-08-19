package X;

import android.content.Intent;
import android.content.res.Resources;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionMainConfig;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEffectConfig;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipAIResultType;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipBottomStatus;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaPriority;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaType;
import com.ss.android.ugc.aweme.tools.infini.core.container.PermanentType;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAIStickerMobExtKt;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditLoadingUIComponent;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS361S0000000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0GLO, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GLO extends LogicComponent<C0GKW> implements InterfaceC680210QfQ, C0GKW, InterfaceC1882870yzK, InterfaceC762870TpS {
    public static final /* synthetic */ KProperty<Object>[] I;
    public final Lazy A;
    public final Lazy B;
    public final Lazy C;
    public final Lazy D;
    public final Lazy E;
    public final C0GLN F;
    public int G;
    public final C679470QeE H;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final int c;
    public final EditPageSlideEffectMobModel d;
    public final C0GLO e;
    public final C680150QfK f;
    public final Lazy g;
    public final C680160QfL h;
    public final C680160QfL i;
    public final C680160QfL j;
    public final C694510R5y<Pair<Integer, Boolean>> k;
    public final C694510R5y<Pair<Effect, Boolean>> l;

    /* renamed from: m, reason: collision with root package name */
    public final C680150QfK f1566m;
    public boolean n;
    public final boolean o;
    public int p;
    public final Lazy q;
    public boolean r;
    public final CopyOnWriteArrayList<SlipEffect.SlipAIResult> s;

    /* renamed from: t, reason: collision with root package name */
    public final HashMap<Integer, Integer> f1567t;
    public final Set<String> u;
    public boolean v;
    public final Set<Integer> w;
    public final CompositeDisposable x;
    public long y;
    public boolean z;

    @Override // X.InterfaceC762870TpS
    public final boolean LLLLIILLL(AbstractC1373430lje action, UIAreaManagerReason reason) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(reason, "reason");
        return false;
    }

    @Override // X.InterfaceC762870TpS
    public final boolean LLLLLZIL(AbstractC1373430lje action, UIAreaManagerReason reason) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(reason, "reason");
        return false;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "UnifyAIGCEditBottomSlideUIComponent";
    }

    @Override // X.InterfaceC762870TpS
    public final C679470QeE LLIFFJFJJ() {
        return this.H;
    }

    @Override // X.C0GKW
    public final C694510R5y TU0() {
        return this.k;
    }

    @Override // X.C0GKW
    public final C694510R5y fg0() {
        return this.l;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.e;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
    }

    public final CreationData getCreationData() {
        return (CreationData) this.f1566m.getValue(this, I[4]);
    }

    public final InfiniWindowsPreviewApi t0() {
        return (InfiniWindowsPreviewApi) this.f.getValue(this, I[0]);
    }

    public final C0GLR u0() {
        return (C0GLR) this.E.getValue();
    }

    public final InterfaceC767530Twy x0() {
        return (InterfaceC767530Twy) this.h.getValue(this, I[1]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        if (!this.x.isDisposed()) {
            this.x.dispose();
        }
    }

    @Override // X.C0GKW
    public final void Hm() {
        if (1 < this.s.size()) {
            SlipEffect.SlipAIResult slipAIResult = this.s.get(1);
            C0GLR c0glrU0 = u0();
            Intrinsics.checkNotNull(slipAIResult);
            c0glrU0.updateIndexedData(slipAIResult, 1);
            if (1 == this.p) {
                u0().updateSlideToolView(slipAIResult.getEffect(), false);
            }
        }
    }

    public final Effect getCurrentEffect() {
        InfiniPackData data;
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        InterfaceC741680SwN interfaceC741680SwN = (InterfaceC741680SwN) this.g.getValue();
        if (interfaceC741680SwN != null && (data = interfaceC741680SwN.getData()) != null && (editPageEffectData = data.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null) {
            return editPageSlideEffectMobModel.getEffect();
        }
        return null;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0GLO.class, "infiniWindowsPreviewApi", "getInfiniWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C0GLO.class, "uiAreaManager", "getUiAreaManager()Lcom/ss/android/ugc/aweme/tools/infini/core/container/UIAreaManagerApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C0GLO.class, "aiCreationQueueApi", "getAiCreationQueueApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/AICreationQueueApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C0GLO.class, "unifyLoadingApi", "getUnifyLoadingApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/UnifyAIGCEditLoadingUIComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C0GLO.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl5);
        I = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    @Override // X.C0GKW
    public final void lq(int i) {
        if ((!this.s.isEmpty()) && i >= 0 && i < this.s.size()) {
            this.p = i;
            C0GLR c0glrU0 = u0();
            CopyOnWriteArrayList<SlipEffect.SlipAIResult> copyOnWriteArrayList = this.s;
            c0glrU0.scrollGeneralEntrance(copyOnWriteArrayList, copyOnWriteArrayList.get(i), null, -1, false, false, "", false);
            u0().setCurrentChooseEffect(this.s.get(i));
        }
    }

    @Override // X.C0GKW
    public final void updateSlideToolView(Effect effect, boolean z) {
        u0().updateSlideToolView(effect, false);
    }

    @Override // X.C0GKW
    public final boolean af(int i, int i2, Intent intent) {
        return this.F.onActivityResult(i, i2, intent);
    }

    public C0GLO(ObjectContainer diContainer, AbstractC2274651Dts parentScene, C418320GLr initData) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(initData, "initData");
        this.a = parentScene;
        this.b = diContainer;
        this.c = R.id.i7g;
        this.d = initData.LIZ;
        this.e = this;
        this.f = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 406));
        this.h = C680170QfM.LIZIZ(diContainer, InterfaceC767530Twy.class);
        this.i = C680170QfM.LIZIZ(diContainer, InterfaceC418200GLf.class);
        this.j = C680170QfM.LIZIZ(diContainer, UnifyAIGCEditLoadingUIComponent.class);
        this.k = new C694510R5y<>();
        this.l = new C694510R5y<>();
        this.f1566m = C680170QfM.LIZ(diContainer, CreationData.class);
        this.o = true;
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 408));
        this.s = C0GKS.LIZIZ;
        this.f1567t = new HashMap<>();
        this.u = new LinkedHashSet();
        this.v = true;
        this.w = new LinkedHashSet();
        this.x = new CompositeDisposable();
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 344));
        this.B = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(765));
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 407));
        this.D = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 343));
        this.E = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 409));
        this.F = new C0GLN(this);
        this.H = new C679470QeE(AreaType.EDITOR_BOTTOM, PermanentType.DISABLE, AreaPriority.DEFAULT);
    }

    public final SlipEffect.SlipAIResult s0(SlipAIResultType slipAIResultType, String str, Effect effect) {
        boolean z;
        int i = this.G;
        this.G = i + 1;
        Effect effect2 = new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
        if (slipAIResultType == SlipAIResultType.EFFECT) {
            z = true;
        } else {
            z = false;
        }
        return new SlipEffect.SlipAIResult(i, slipAIResultType, effect2, "aigc", str, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0GKW
    public final void Cc(int i, String enterMethod, boolean z, boolean z2) throws Resources.NotFoundException {
        Boolean boolValueOf;
        List<C1373490ljk> listLIZIZ;
        Object first;
        C0U93 c0u93LIZIZ;
        Effect effect;
        Effect effect2;
        Effect effect3;
        C0U93 c0u93LIZIZ2;
        C0U93 c0u93LIZLLL;
        C1374920lm3 c1374920lm3LJ;
        Pair pair;
        C0U93 c0u93LIZLLL2;
        String effectId;
        Effect effect4;
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showSlideSlipStickerView show=");
        sb.append(z);
        sb.append("} imgCout=");
        sb.append(((Number) this.q.getValue()).intValue());
        sb.append(" new=");
        Effect currentEffect = getCurrentEffect();
        String effectId2 = null;
        if (currentEffect != null) {
            boolValueOf = Boolean.valueOf(C418540GMn.LJJJJIZL(currentEffect));
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        C1G59.LJII(c1776250wDM, "bottom_aigc_unify", StringBuilderCache.release(sb));
        if (((Boolean) this.B.getValue()).booleanValue()) {
            if (!this.a.isAdded((Scene) this.D.getValue())) {
                this.a.add(this.c, (Scene) this.D.getValue(), "bottom_aigc_unify");
            }
        } else if (!this.a.isAdded((Scene) this.A.getValue())) {
            this.a.add(this.c, (Scene) this.A.getValue(), "bottom_aigc_unify");
        }
        if (z && this.v) {
            this.v = false;
            int iIntValue = ((Number) this.q.getValue()).intValue();
            String draftDirFilePath = getCreationData().getEditorData().getPackData().get(0).getOriginDataList().get(0).getDraftDirFilePath();
            ArrayList arrayList = new ArrayList();
            if (this.o) {
                arrayList.add(s0(SlipAIResultType.ORIGINAL, draftDirFilePath, null));
            }
            if (!AigcUgcFusionMainConfig.LIZ()) {
                iIntValue--;
            }
            for (int i2 = 1; i2 < iIntValue; i2++) {
                arrayList.add(s0(SlipAIResultType.EFFECT, draftDirFilePath, null));
            }
            if (!AigcUgcFusionMainConfig.LIZ()) {
                arrayList.add(s0(SlipAIResultType.PLUS, null, null));
            }
            u0().changeSlipData(arrayList);
            C0GKS c0gks = C0GKS.LIZ;
            CopyOnWriteArrayList<SlipEffect.SlipAIResult> copyOnWriteArrayList = C0GKS.LIZIZ;
            copyOnWriteArrayList.clear();
            copyOnWriteArrayList.addAll(arrayList);
            c0gks.LIZJ();
            C1776250wDM c1776250wDM2 = C1776250wDM.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("setDefaultSlideData, imgCount=");
            sb2.append(((Number) this.q.getValue()).intValue());
            sb2.append(", slideData.size=");
            sb2.append(this.s.size());
            C1G59.LJII(c1776250wDM2, "bottom_aigc_unify", StringBuilderCache.release(sb2));
            lq(1);
            if (!this.n) {
                this.n = true;
                CreationData creationData = getCreationData();
                SlipEffect.SlipAIResult slipAIResult = (SlipEffect.SlipAIResult) CollectionsKt___CollectionsKt.getOrNull(this.s, 1);
                if (slipAIResult != null && (effect4 = slipAIResult.getEffect()) != null) {
                    effectId = effect4.getEffectId();
                } else {
                    effectId = null;
                }
                InfiniAIStickerMobExtKt.LJ(creationData, effectId, 1, false, false);
            }
        }
        C1776250wDM c1776250wDM3 = C1776250wDM.LIZIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("showSlideSlipStickerView show=");
        sb3.append(z);
        sb3.append(", uiAreaManager=");
        InterfaceC767530Twy interfaceC767530TwyX0 = x0();
        if (interfaceC767530TwyX0 != null && (c0u93LIZLLL2 = C768780Tyz.LIZLLL(interfaceC767530TwyX0)) != null) {
            listLIZIZ = c0u93LIZLLL2.LIZIZ();
        } else {
            listLIZIZ = null;
        }
        sb3.append(C768780Tyz.LIZJ(listLIZIZ));
        C1G59.LJII(c1776250wDM3, "bottom_aigc_unify", StringBuilderCache.release(sb3));
        InterfaceC767530Twy interfaceC767530TwyX02 = x0();
        if (interfaceC767530TwyX02 != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530TwyX02)) != null && (c1374920lm3LJ = c0u93LIZLLL.LJ()) != null && (pair = (Pair) c1374920lm3LJ.getValue()) != null) {
            first = pair.getFirst();
        } else {
            first = null;
        }
        boolean z3 = !Intrinsics.areEqual(first, C1373290ljQ.LIZ);
        if (z && z3 && !CreationReviewerExtKt.Z(getCreationData())) {
            InterfaceC767530Twy interfaceC767530TwyX03 = x0();
            if (interfaceC767530TwyX03 != null && (c0u93LIZIZ2 = C768780Tyz.LIZIZ(interfaceC767530TwyX03)) != null) {
                c0u93LIZIZ2.LJFF(new C1373390lja(InterfaceC418070GKs.class), UIAreaManagerReason.AICreation);
            }
            u0().showSlideSlip(false, i, SlipBottomStatus.HORIZONTAL, false, true, AFLambdaS305S0000000_9.get$arr$(630));
            try {
                u0().updateSlideToolView(this.s.get(this.p).getEffect(), false);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.ef.ai.bot.uni37", "sslsli4stiv", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            UnifyAIGCEffectConfig unifyAIGCEffectConfig = UnifyAIGCEffectConfig.LIZ;
            EditPageSlideEffectMobModel editPageSlideEffectMobModel = this.d;
            if (editPageSlideEffectMobModel != null && (effect3 = editPageSlideEffectMobModel.getEffect()) != null) {
                effectId2 = effect3.getEffectId();
            }
            if (UnifyAIGCEffectConfig.LJIJJLI(effectId2) && (effect = this.d.getEffect()) != null && C418540GMn.LJJIJIL(effect) && (effect2 = this.d.getEffect()) != null && C418540GMn.LJJJJIZL(effect2) && this.b.LIZLLL(EditSlideSlipBottomStickerApi.class)) {
                whenReadyOrThrowInternal(this.b, EditSlideSlipBottomStickerApi.class, new ALambdaS361S0000000_9(18));
            }
            t0().rV("aigcProp", true);
            return;
        }
        InterfaceC767530Twy interfaceC767530TwyX04 = x0();
        if (interfaceC767530TwyX04 != null && (c0u93LIZIZ = C768780Tyz.LIZIZ(interfaceC767530TwyX04)) != null) {
            c0u93LIZIZ.LJFF(new C1373250ljM(InterfaceC418070GKs.class), UIAreaManagerReason.AICreation);
        }
        u0().closeSlideSlip(i, SlipBottomStatus.GONE, AFLambdaS305S0000000_9.get$arr$(629), z2, true);
        t0().rV("aigcProp", false);
    }
}
