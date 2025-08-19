package X;

import android.content.Context;
import android.graphics.RectF;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.als.LogicComponent;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.editSticker.text.VETextStickerPerformer;
import com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate;
import com.ss.android.ugc.aweme.sticker.text2.helper.TextStickerCallbackV2;
import com.ss.android.ugc.aweme.sticker.text2.helper.TextTemplateStickerCallback;
import com.ss.android.ugc.aweme.sticker.text2.interact.InteractTextStickerRenderV2;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.sticker.text.TextStickerModel;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import com.ss.ugc.android.editor.core.listener.ActionType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;

/* renamed from: X.0SjQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C733650SjQ extends LogicComponent<InterfaceC734140SkD> implements InterfaceC734140SkD, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] u;
    public final ObjectContainer a;
    public final Function1<C733670SjS, C733670SjS> b;
    public final C733650SjQ c;
    public final int d;
    public final int e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final C680160QfL j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f2235m;
    public final Lazy n;
    public final Lazy o;
    public boolean p;
    public VETextStickerPerformer q;
    public final Lazy r;
    public final String s;

    /* renamed from: t, reason: collision with root package name */
    public final MutableLiveData<Unit> f2236t;

    @Override // X.InterfaceC734140SkD
    public final void yI0(TextStickerV2 sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
    }

    @Override // X.InterfaceC734140SkD
    public final MutableLiveData C51() {
        return this.f2236t;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.c;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.s;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.InterfaceC734140SkD
    public final void iS0() {
        this.f2236t.setValue(Unit.INSTANCE);
    }

    public final C733670SjS t0() {
        return (C733670SjS) this.k.getValue();
    }

    public final EditStickerAdaptApi u0() {
        return (EditStickerAdaptApi) this.i.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C733650SjQ.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        u = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.InterfaceC734140SkD
    public final boolean Ke() {
        if ((!Bu0(null).isEmpty()) || this.q != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC734140SkD
    public final void l50() {
        Iterator it = ((ArrayList) TG()).iterator();
        while (it.hasNext()) {
            x0((C733600SjL) it.next(), 0);
        }
    }

    @Override // X.InterfaceC734140SkD
    public final void LJJJJZ() {
        Iterator<TextStickerV2> it = Bu0(null).iterator();
        while (it.hasNext()) {
            d8(it.next());
        }
        Iterator it2 = ((ArrayList) TG()).iterator();
        while (it2.hasNext()) {
            o71((C733600SjL) it2.next(), 0);
        }
    }

    @Override // X.InterfaceC734140SkD
    public final List<C733600SjL> TG() {
        List<BaseSticker> listLJJIIJZLJL = t0().LIZIZ.invoke("").LJJIIJZLJL(this.e);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJJIIJZLJL) {
            if (obj instanceof C733600SjL) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // X.InterfaceC734140SkD
    public final boolean Qe() {
        if (!this.f2235m) {
            List<TextStickerV2> listBu0 = Bu0(null);
            if (!listBu0.isEmpty()) {
                Iterator<TextStickerV2> it = listBu0.iterator();
                while (it.hasNext()) {
                    if (it.next().F) {
                    }
                }
            }
            ArrayList arrayList = (ArrayList) TG();
            if (!arrayList.isEmpty()) {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    if (((BaseSticker) it2.next()).F) {
                        return true;
                    }
                }
                return false;
            }
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC734140SkD
    public final void jg1() {
        List<C733600SjL> listTG = TG();
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) listTG).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((C733600SjL) next).L.LIZIZ.getInPixelTemplate()) {
                arrayList.add(next);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            C733600SjL c733600SjL = (C733600SjL) it2.next();
            StickerMobParams stickerMobParams = c733600SjL.i;
            if (stickerMobParams != null) {
                stickerMobParams.setClearTemplate(true);
            }
            InterfaceC734300SkT interfaceC734300SkT = (InterfaceC734300SkT) this.h.getValue();
            if (interfaceC734300SkT != null) {
                interfaceC734300SkT.jS(c733600SjL);
            }
            x0(c733600SjL, 0);
        }
    }

    @Override // X.InterfaceC734140SkD
    public final boolean nL0() {
        List<TextStickerV2> listBu0 = Bu0(null);
        if (!listBu0.isEmpty()) {
            Iterator<TextStickerV2> it = listBu0.iterator();
            while (it.hasNext()) {
                if (it.next().LLIILII().LIZIZ.getHasReadTextAudio()) {
                    return true;
                }
            }
        }
        ArrayList arrayList = (ArrayList) TG();
        if (!arrayList.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (((C733600SjL) it2.next()).L.LIZIZ.getHasReadTextAudio()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC734140SkD
    public final void Wd0(boolean z) {
        this.f2235m = z;
    }

    @Override // X.InterfaceC734140SkD
    public final void uk1(TextStickerV2 sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        if (C0SDL.LIZ()) {
            this.f2236t.setValue(Unit.INSTANCE);
        }
        boolean z = sticker.F;
    }

    @Override // X.InterfaceC734140SkD
    public final TextStickerV2 Bg(TextStickerV2 sticker) {
        InterfaceC733870Sjm interfaceC733870SjmHT0;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        sticker.F = true;
        sticker.f14098Y.LJJIII().LJIIJJI();
        InterfaceC727360SYh interfaceC727360SYh = (InterfaceC727360SYh) this.g.getValue();
        if (interfaceC727360SYh != null) {
            interfaceC727360SYh.Hv(sticker);
        }
        EditStickerAdaptApi editStickerAdaptApiU0 = u0();
        if (editStickerAdaptApiU0 != null && (interfaceC733870SjmHT0 = editStickerAdaptApiU0.hT0()) != null) {
            interfaceC733870SjmHT0.LIZIZ(sticker, EditStickerAdaptApi.StickerEventType.STICKER_UPDATE);
        }
        return sticker;
    }

    @Override // X.InterfaceC734140SkD
    public final List<TextStickerV2> Bu0(Integer num) {
        int iIntValue;
        InterfaceC733950Sju interfaceC733950SjuInvoke = t0().LIZIZ.invoke("");
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = this.d;
        }
        List<BaseSticker> listLJJIIJZLJL = interfaceC733950SjuInvoke.LJJIIJZLJL(iIntValue);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJJIIJZLJL) {
            if (obj instanceof TextStickerV2) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // X.InterfaceC734140SkD
    public final List<C733600SjL> Ou(String packUuid) {
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        List<BaseSticker> listLJJIIJZLJL = t0().LIZIZ.invoke(packUuid).LJJIIJZLJL(this.e);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJJIIJZLJL) {
            if (obj instanceof C733600SjL) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // X.InterfaceC734140SkD
    public final C733600SjL Wi1(C733600SjL sticker) {
        InterfaceC733880Sjn interfaceC733880SjnX60;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        sticker.LLILII();
        InterfaceC727360SYh interfaceC727360SYh = (InterfaceC727360SYh) this.g.getValue();
        if (interfaceC727360SYh != null) {
            interfaceC727360SYh.Hv(sticker);
        }
        EditStickerAdaptApi editStickerAdaptApiU0 = u0();
        if (editStickerAdaptApiU0 != null && (interfaceC733880SjnX60 = editStickerAdaptApiU0.x60()) != null) {
            interfaceC733880SjnX60.LIZJ(sticker, EditStickerAdaptApi.StickerEventType.STICKER_UPDATE);
        }
        return sticker;
    }

    @Override // X.InterfaceC734140SkD
    public final void Xa0(TextStickerModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (model.getUseVERender() && !this.p) {
            this.p = true;
            InterfaceC739630St4 interfaceC739630St4 = (InterfaceC739630St4) this.r.getValue();
            if (interfaceC739630St4 != null) {
                VETextStickerPerformer vETextStickerPerformer = new VETextStickerPerformer((Context) this.l.getValue(), model);
                interfaceC739630St4.H0(vETextStickerPerformer);
                vETextStickerPerformer.LJFF();
                this.q = vETextStickerPerformer;
            }
            this.f2235m = true;
        }
    }

    @Override // X.InterfaceC734140SkD
    public final void d8(TextStickerV2 textStickerV2) {
        if (textStickerV2 == null) {
            return;
        }
        InterfaceC734300SkT interfaceC734300SkT = (InterfaceC734300SkT) this.h.getValue();
        if (interfaceC734300SkT != null) {
            interfaceC734300SkT.jS(textStickerV2);
        }
        t0().LIZIZ.invoke(textStickerV2.j).LJIIZILJ(textStickerV2);
        this.f2235m = true;
    }

    @Override // X.InterfaceC734140SkD
    public final StickerItemModel cO0(Function1<? super String, String> resizeCallback) {
        int startTime;
        int iIntValue;
        Intrinsics.checkNotNullParameter(resizeCallback, "resizeCallback");
        VETextStickerPerformer vETextStickerPerformer = this.q;
        if (vETextStickerPerformer == null) {
            return null;
        }
        TextStickerModel textStickerModel = vETextStickerPerformer.LIZ;
        String json = GsonProtectorUtils.toJson(CukaieManifest.LJ(), C734130SkC.LIZJ(textStickerModel));
        if (textStickerModel.hasTimeData()) {
            startTime = textStickerModel.getStartTime();
        } else {
            startTime = 0;
        }
        if (textStickerModel.hasTimeData()) {
            iIntValue = textStickerModel.getEndTime();
        } else {
            iIntValue = t0().LIZLLL.invoke(null).intValue();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("text_sticker_");
        sb.append(0);
        String strRelease = StringBuilderCache.release(sb);
        String str = vETextStickerPerformer.LJ;
        if (str == null) {
            str = "";
        }
        StickerItemModel stickerItemModel = new StickerItemModel(strRelease, resizeCallback.invoke(str), json, 0, false, startTime, iIntValue, C737390SpS.LIZ(20));
        stickerItemModel.isImageStickerLayer = false;
        stickerItemModel.normalizedWidth = textStickerModel.getNormalizedWidth();
        stickerItemModel.normalizedHeight = textStickerModel.getNormalizedHeight();
        stickerItemModel.currentOffsetX = textStickerModel.getCenterX();
        stickerItemModel.currentOffsetY = textStickerModel.getCenterY();
        stickerItemModel.scale = textStickerModel.getScale();
        stickerItemModel.rotateAngle = textStickerModel.getRotation();
        stickerItemModel.uiStartTime = textStickerModel.getUiStartTime();
        stickerItemModel.uiEndTime = textStickerModel.getUiEndTime();
        return stickerItemModel;
    }

    @Override // X.InterfaceC734140SkD
    public final void ip(C733600SjL c733600SjL) {
        String uuid;
        InterfaceC733660SjR interfaceC733660SjR;
        List<C732290ShE> list;
        C732290ShE c732290ShE;
        TextTemplateStickerModel textTemplateStickerModel;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextStickerComponent [removeTextTemplateStickerFromEditor]: sticker = ");
        sb.append(c733600SjL);
        sb.append(" uuid = ");
        String str = null;
        if (c733600SjL != null && (c732290ShE = c733600SjL.L) != null && (textTemplateStickerModel = c732290ShE.LIZIZ) != null) {
            uuid = textTemplateStickerModel.getUuid();
        } else {
            uuid = null;
        }
        sb.append(uuid);
        sb.append(" packUuid = ");
        if (c733600SjL != null) {
            str = c733600SjL.j;
        }
        sb.append(str);
        StringBuilderCache.release(sb);
        if (c733600SjL == null || (interfaceC733660SjR = (InterfaceC733660SjR) this.f.getValue()) == null) {
            return;
        }
        if (c733600SjL instanceof C733610SjM) {
            InterfaceC732900SiD interfaceC732900SiDInvoke = t0().LJII.invoke();
            if (interfaceC732900SiDInvoke != null) {
                interfaceC732900SiDInvoke.LLFF(c733600SjL.j);
            }
            C733610SjM c733610SjM = (C733610SjM) c733600SjL;
            if (c733610SjM != null && (list = c733610SjM.V0) != null) {
                for (C732290ShE c732290ShE2 : list) {
                    interfaceC733660SjR.LJII().invoke(Integer.valueOf(c732290ShE2.LIZIZ.getIndex()), c732290ShE2.LIZIZ, c733600SjL.j);
                }
            }
            C733610SjM c733610SjM2 = (C733610SjM) c733600SjL;
            c733610SjM2.V0.clear();
            List<BaseSticker> listLJJIIJZLJL = t0().LIZIZ.invoke(c733610SjM2.j).LJJIIJZLJL(this.e);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLJJIIJZLJL) {
                if (obj instanceof C733600SjL) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (C733590SjK.LIZIZ(((C733600SjL) next).L.LIZIZ)) {
                    arrayList2.add(next);
                }
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                C733600SjL c733600SjL2 = (C733600SjL) it2.next();
                interfaceC733660SjR.LJII().invoke(Integer.valueOf(c733600SjL2.L.LIZIZ.getIndex()), c733600SjL2.L.LIZIZ, c733600SjL2.j);
                x0(c733600SjL2, 0);
            }
            interfaceC733660SjR.LJIILJJIL();
        } else {
            interfaceC733660SjR.LJII().invoke(Integer.valueOf(c733600SjL.L.LIZIZ.getIndex()), c733600SjL.L.LIZIZ, c733600SjL.j);
        }
        this.f2235m = true;
    }

    @Override // X.InterfaceC734140SkD
    public final void mI(TextStickerV2 textStickerV2, boolean z) {
        textStickerV2.LLIIIZ(z);
    }

    @Override // X.InterfaceC734140SkD
    public final void t11(TextStickerV2 textStickerV2, boolean z) {
        textStickerV2.w = z;
    }

    @Override // X.InterfaceC734140SkD
    public final void VF0(C733600SjL c733600SjL, boolean z) {
        if (c733600SjL == null) {
            return;
        }
        c733600SjL.w = z;
    }

    public final void x0(C733600SjL c733600SjL, int i) {
        InterfaceC733950Sju interfaceC733950SjuM6;
        if (c733600SjL == null) {
            return;
        }
        EditStickerAdaptApi editStickerAdaptApiU0 = u0();
        if (editStickerAdaptApiU0 != null && (interfaceC733950SjuM6 = editStickerAdaptApiU0.M6(c733600SjL.j)) != null) {
            interfaceC733950SjuM6.LJJIL(c733600SjL, i);
        }
        this.f2235m = true;
    }

    @Override // X.InterfaceC734140SkD
    public final List YE(Integer num, String packUuid) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        InterfaceC733950Sju interfaceC733950SjuInvoke = t0().LIZIZ.invoke(packUuid);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = this.d;
        }
        List<BaseSticker> listLJJIIJZLJL = interfaceC733950SjuInvoke.LJJIIJZLJL(iIntValue);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJJIIJZLJL) {
            if (obj instanceof TextStickerV2) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // X.InterfaceC734140SkD
    public final void o71(C733600SjL c733600SjL, int i) {
        EditReportModel editReportModel;
        BaseShortVideoContext baseShortVideoContext = (BaseShortVideoContext) this.j.getValue(this, u[0]);
        if (baseShortVideoContext != null && (editReportModel = baseShortVideoContext.getEditReportModel()) != null) {
            editReportModel.setTemplateModelStickerEdited(Boolean.TRUE);
        }
        if (c733600SjL == null) {
            return;
        }
        InterfaceC734300SkT interfaceC734300SkT = (InterfaceC734300SkT) this.h.getValue();
        if (interfaceC734300SkT != null) {
            interfaceC734300SkT.jS(c733600SjL);
        }
        x0(c733600SjL, i);
        ip(c733600SjL);
        EditStickerAdaptApi editStickerAdaptApiU0 = u0();
        if (editStickerAdaptApiU0 != null) {
            editStickerAdaptApiU0.onStickerEvent(c733600SjL, c733600SjL.j, EditStickerAdaptApi.StickerEventType.STICKER_REMOVE);
        }
    }

    @Override // X.InterfaceC734140SkD
    public final void p41(TextStickerV2 textStickerV2, int i) {
        if (textStickerV2 == null) {
            return;
        }
        InterfaceC734300SkT interfaceC734300SkT = (InterfaceC734300SkT) this.h.getValue();
        if (interfaceC734300SkT != null) {
            interfaceC734300SkT.jS(textStickerV2);
        }
        t0().LIZIZ.invoke(textStickerV2.j).LJJIL(textStickerV2, i);
        this.f2235m = true;
    }

    public C733650SjQ(Function1 pComponentConfig, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(pComponentConfig, "pComponentConfig");
        this.a = diContainer;
        this.b = pComponentConfig;
        this.c = this;
        this.d = 2;
        this.e = 23;
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 266));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 265));
        this.h = GamoraAlsExtKt.LIZIZ(this, InterfaceC734300SkT.class);
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 263));
        this.j = new C680160QfL(diContainer.LJIILJJIL(CreationData.class));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 260));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 261));
        this.n = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(170));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 264));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 256));
        this.s = "TextStickerComponent";
        this.f2236t = new MutableLiveData<>();
    }

    @Override // X.InterfaceC734140SkD
    public final void r61(C732290ShE model, C733610SjM sticker) {
        Function3<Integer, TextTemplateStickerModel, String, Unit> function3LJII;
        EditReportModel editReportModel;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(model, "model");
        BaseShortVideoContext baseShortVideoContext = (BaseShortVideoContext) this.j.getValue(this, u[0]);
        if (baseShortVideoContext != null && (editReportModel = baseShortVideoContext.getEditReportModel()) != null) {
            editReportModel.setTemplateModelStickerEdited(Boolean.TRUE);
        }
        sticker.getClass();
        sticker.V0.remove(model);
        InterfaceC733660SjR interfaceC733660SjR = (InterfaceC733660SjR) this.f.getValue();
        if (interfaceC733660SjR != null && (function3LJII = interfaceC733660SjR.LJII()) != null) {
            function3LJII.invoke(Integer.valueOf(model.LIZIZ.getIndex()), model.LIZIZ, sticker.j);
        }
        InterfaceC733660SjR interfaceC733660SjR2 = (InterfaceC733660SjR) this.f.getValue();
        if (interfaceC733660SjR2 != null) {
            interfaceC733660SjR2.LJIIIZ(null, null, ActionType.DELETE_SUB_TILE_STICKER.getNameId());
        }
        if (sticker.V0.isEmpty()) {
            InterfaceC734300SkT interfaceC734300SkT = (InterfaceC734300SkT) this.h.getValue();
            if (interfaceC734300SkT != null) {
                interfaceC734300SkT.jS(sticker);
            }
            x0(sticker, 0);
            EditStickerAdaptApi editStickerAdaptApiU0 = u0();
            if (editStickerAdaptApiU0 != null) {
                editStickerAdaptApiU0.onStickerEvent(sticker, sticker.j, EditStickerAdaptApi.StickerEventType.STICKER_REMOVE);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0055  */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List s0(com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel r8, java.lang.String r9) {
        /*
            r7 = this;
            r6 = 1
            r5 = 0
            if (r8 == 0) goto L55
            boolean r0 = X.C733590SjK.LIZ(r8)
            if (r0 != r6) goto L49
            r0 = 2
            X.0Smh[] r1 = new X.InterfaceC735680Smh[r0]
            X.0SjW r0 = new X.0SjW
            r0.<init>()
            r1[r5] = r0
            X.0SjV r0 = new X.0SjV
            r0.<init>()
            r1[r6] = r0
            java.util.List r4 = kotlin.collections.CollectionsKt.mutableListOf(r1)
        L1f:
            if (r8 == 0) goto Lde
            boolean r0 = r8.getEditable()
            if (r0 != 0) goto Lde
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r3 = r4.iterator()
        L30:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto Ldd
            java.lang.Object r2 = r3.next()
            r0 = r2
            X.0Smh r0 = (X.InterfaceC735680Smh) r0
            com.ss.android.ugc.tools.sticker.bubble.BubbleItemType r1 = r0.getItemType()
            com.ss.android.ugc.tools.sticker.bubble.BubbleItemType r0 = com.ss.android.ugc.tools.sticker.bubble.BubbleItemType.EDIT
            if (r1 == r0) goto L30
            r5.add(r2)
            goto L30
        L49:
            boolean r0 = X.C733590SjK.LIZJ(r8)
            if (r0 != r6) goto L55
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            goto L1f
        L55:
            X.0SjS r0 = r7.t0()
            kotlin.jvm.functions.Function1<java.lang.String, java.util.List<com.ss.android.ugc.tools.sticker.bubble.BubbleItemType>> r0 = r0.LJ
            java.lang.Object r0 = r0.invoke(r9)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r0.iterator()
        L6a:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L8b
            java.lang.Object r1 = r2.next()
            com.ss.android.ugc.tools.sticker.bubble.BubbleItemType r0 = com.ss.android.ugc.tools.sticker.bubble.BubbleItemType.SET_TIME_RANGE
            if (r1 != r0) goto L87
            if (r8 == 0) goto L87
            boolean r0 = r8.getInPixelTemplate()
            if (r0 != r6) goto L87
            boolean r0 = com.ss.android.ugc.aweme.template.ExtensionKt.LJIIJ()
            if (r0 == 0) goto L87
            goto L6a
        L87:
            r3.add(r1)
            goto L6a
        L8b:
            kotlin.jvm.internal.ALambdaS848S0100000_17 r1 = new kotlin.jvm.internal.ALambdaS848S0100000_17
            r0 = 262(0x106, float:3.67E-43)
            r1.<init>(r7, r0)
            java.util.List r3 = X.C733790Sje.LIZIZ(r3, r1)
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            com.bytedance.ies.abmock.ABManager r2 = com.bytedance.ies.abmock.ABManager.getInstance()
            r1 = 31744(0x7c00, float:4.4483E-41)
            java.lang.String r0 = "AWEABTestTextReadingEntranceName"
            boolean r0 = r2.getBooleanValue(r6, r0, r1, r5)
            if (r0 == 0) goto Ld8
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            java.util.Iterator r3 = r3.iterator()
        Laf:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L1f
            java.lang.Object r2 = r3.next()
            X.0Smh r2 = (X.InterfaceC735680Smh) r2
            com.ss.android.ugc.tools.sticker.bubble.BubbleItemType r1 = r2.getItemType()
            com.ss.android.ugc.tools.sticker.bubble.BubbleItemType r0 = com.ss.android.ugc.tools.sticker.bubble.BubbleItemType.READ_TEXT
            if (r1 != r0) goto Ld4
            X.0SjT r1 = new X.0SjT
            r0 = 169(0xa9, float:2.37E-43)
            kotlin.jvm.internal.AFLambdaS315S0000000_17 r0 = kotlin.jvm.internal.AFLambdaS315S0000000_17.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS315S0000000_17 r0 = (kotlin.jvm.internal.AFLambdaS315S0000000_17) r0
            r1.<init>(r0)
            r4.add(r1)
            goto Laf
        Ld4:
            r4.add(r2)
            goto Laf
        Ld8:
            r4.addAll(r3)
            goto L1f
        Ldd:
            return r5
        Lde:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C733650SjQ.s0(com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel, java.lang.String):java.util.List");
    }

    @Override // X.InterfaceC741650SwK
    public final boolean sP(RectF videoRect, InfoStickerModel infoStickerModel) {
        Intrinsics.checkNotNullParameter(videoRect, "videoRect");
        for (TextStickerV2 textStickerV2 : Bu0(null)) {
            RectF rectFLIZ = C726540SVd.LIZ(textStickerV2.LJJJJJ());
            if (rectFLIZ.top < videoRect.top || rectFLIZ.bottom > videoRect.bottom) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[TextStickerComponentConfig:stickerOutsideVideo] getAllTextStickers true: ");
                sb.append(textStickerV2);
                C737430SpW.LIZ(StringBuilderCache.release(sb));
                return true;
            }
        }
        Iterator it = ((ArrayList) TG()).iterator();
        while (it.hasNext()) {
            BaseSticker baseSticker = (BaseSticker) it.next();
            RectF rectFLIZ2 = C726540SVd.LIZ(baseSticker.LJJJJJ());
            if (rectFLIZ2.top < videoRect.top || rectFLIZ2.bottom > videoRect.bottom) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[TextStickerComponentConfig:stickerOutsideVideo] getAllTextTemplateStickers true: ");
                sb2.append(baseSticker);
                C737430SpW.LIZ(StringBuilderCache.release(sb2));
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC734140SkD
    public final TextStickerV2 yk(Function1 condition, String packUuid, Integer num) {
        int iIntValue;
        Object next;
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        Intrinsics.checkNotNullParameter(condition, "condition");
        InterfaceC733950Sju interfaceC733950SjuInvoke = t0().LIZIZ.invoke(packUuid);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = this.d;
        }
        Sequence sequenceFilter = SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(interfaceC733950SjuInvoke.LJJIIJZLJL(iIntValue)), AFLambdaS373S0000000_17.get$arr$(78));
        Intrinsics.checkNotNull(sequenceFilter, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>");
        Iterator it = sequenceFilter.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((Boolean) condition.invoke(next)).booleanValue()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (TextStickerV2) next;
    }

    @Override // X.InterfaceC734140SkD
    public final C733600SjL Un(TextTemplateStickerModel model, String str, Function1<? super C733290Siq, C733290Siq> config) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        Boolean boolValueOf;
        boolean z5;
        boolean z6;
        EditStickerAdaptApi.StickerEnvironmentConfig stickerEnvironmentConfigF41;
        String str2;
        EditStickerAdaptApi.StickerEnvironmentConfig stickerEnvironmentConfigF412;
        IEditPageEventsDelegate iEditPageEventsDelegateJy;
        InterfaceC738070SqY interfaceC738070SqYLJIIIIZZ;
        EditStickerAdaptApi.StickerEnvironmentConfig stickerEnvironmentConfigF413;
        EditStickerAdaptApi.StickerEnvironmentConfig stickerEnvironmentConfigF414;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(config, "config");
        List listS0 = s0(model, str);
        int iIntValue = t0().LIZLLL.invoke(str).intValue();
        if (C733590SjK.LIZ(model) && !C3072010x.LIZ()) {
            z = false;
        } else {
            z = true;
        }
        if (C733590SjK.LIZ(model) && !C3072010x.LIZ()) {
            z2 = false;
        } else {
            z2 = true;
        }
        boolean inPixelTemplate = model.getInPixelTemplate();
        int layer = model.getLayer();
        if (!inPixelTemplate) {
            if (layer == 40001) {
                layer = 4;
            } else {
                layer = C733620SjN.LIZ;
            }
        }
        boolean z7 = t0().LJI;
        EditStickerAdaptApi editStickerAdaptApiU0 = u0();
        if (editStickerAdaptApiU0 != null && (stickerEnvironmentConfigF414 = editStickerAdaptApiU0.F41()) != null && stickerEnvironmentConfigF414.LIZ()) {
            z3 = false;
        } else {
            z3 = true;
        }
        EditStickerAdaptApi editStickerAdaptApiU02 = u0();
        if (editStickerAdaptApiU02 != null && (stickerEnvironmentConfigF413 = editStickerAdaptApiU02.F41()) != null && stickerEnvironmentConfigF413.LIZ()) {
            z4 = false;
        } else {
            z4 = true;
        }
        EditStickerAdaptApi editStickerAdaptApiU03 = u0();
        EditStickerAdaptApi.StickerEnvironmentConfig.PageType pageType = null;
        if (editStickerAdaptApiU03 != null && (iEditPageEventsDelegateJy = editStickerAdaptApiU03.jy()) != null && (interfaceC738070SqYLJIIIIZZ = iEditPageEventsDelegateJy.LJIIIIZZ()) != null) {
            boolValueOf = Boolean.valueOf(interfaceC738070SqYLJIIIIZZ.LIZIZ());
        } else {
            boolValueOf = null;
        }
        C733290Siq c733290SiqInvoke = config.invoke(new C733290Siq(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, iIntValue, 0, iIntValue, layer, 0, false, false, false, false, false, false, false, z7, false, z, z2, false, null, listS0, false, 0L, z3, z4, C759160TjT.LIZLLL(boolValueOf), false, 0, -872628225, 1990));
        InterfaceC733660SjR interfaceC733660SjR = (InterfaceC733660SjR) this.f.getValue();
        if (interfaceC733660SjR == null) {
            return null;
        }
        if (model.getLayer() == 40001) {
            z5 = true;
        } else {
            z5 = false;
        }
        model.setFromTextPanel(z5);
        EditStickerAdaptApi editStickerAdaptApiU04 = u0();
        if (editStickerAdaptApiU04 != null && (stickerEnvironmentConfigF412 = editStickerAdaptApiU04.F41()) != null) {
            pageType = stickerEnvironmentConfigF412.LIZ;
        }
        if (pageType == EditStickerAdaptApi.StickerEnvironmentConfig.PageType.VIDEO_EDIT_PAGE) {
            if (!C733590SjK.LIZIZ(model)) {
                z6 = true;
                c733290SiqInvoke.LIZIZ(MapsKt__MapsKt.hashMapOf(TuplesKt.to(C733270Sio.LIZ, CollectionsKt__CollectionsJVMKt.listOf(C735890Sn2.LIZ))));
            } else {
                z6 = true;
            }
        } else {
            z6 = true;
            if (C733590SjK.LIZIZ(model)) {
                C731450Sfs c731450Sfs = C731450Sfs.LIZ;
                C735890Sn2 c735890Sn2 = C735890Sn2.LIZ;
                C735900Sn3 c735900Sn3 = C735900Sn3.LIZ;
                C735930Sn6 c735930Sn6 = C735930Sn6.LIZ;
                c733290SiqInvoke.LIZIZ(MapsKt__MapsKt.hashMapOf(TuplesKt.to(c731450Sfs, CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC735860Smz[]{c735890Sn2, c735900Sn3, c735930Sn6})), TuplesKt.to(C727480SYt.LIZ, CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC735860Smz[]{c735890Sn2, c735900Sn3, c735930Sn6}))));
            } else {
                EditStickerAdaptApi editStickerAdaptApiU05 = u0();
                if (editStickerAdaptApiU05 != null && (stickerEnvironmentConfigF41 = editStickerAdaptApiU05.F41()) != null && stickerEnvironmentConfigF41.LIZ()) {
                    c733290SiqInvoke.LIZIZ(MapsKt__MapsKt.hashMapOf(TuplesKt.to(C733260Sin.LIZ, CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC735860Smz[]{C735890Sn2.LIZ, C735900Sn3.LIZ, C735930Sn6.LIZ}))));
                } else {
                    C731450Sfs c731450Sfs2 = C731450Sfs.LIZ;
                    C735890Sn2 c735890Sn22 = C735890Sn2.LIZ;
                    C735900Sn3 c735900Sn32 = C735900Sn3.LIZ;
                    C735930Sn6 c735930Sn62 = C735930Sn6.LIZ;
                    c733290SiqInvoke.LIZIZ(MapsKt__MapsKt.hashMapOf(TuplesKt.to(c731450Sfs2, CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC735860Smz[]{c735890Sn22, c735900Sn32, c735930Sn62})), TuplesKt.to(C733270Sio.LIZ, CollectionsKt__CollectionsJVMKt.listOf(c735890Sn22)), TuplesKt.to(C733280Sip.LIZ, CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC735860Smz[]{c735890Sn22, C735870Sn0.LIZ})), TuplesKt.to(C727480SYt.LIZ, CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC735860Smz[]{c735890Sn22, c735900Sn32, C735880Sn1.LIZ, c735930Sn62}))));
                }
            }
        }
        Context context = (Context) this.l.getValue();
        int i = this.e;
        C732290ShE c732290ShE = new C732290ShE(c733290SiqInvoke, model);
        TextTemplateStickerCallback textTemplateStickerCallback = new TextTemplateStickerCallback((C738060SqX) this.n.getValue(), this.a);
        Function1<String, InterfaceC733950Sju> function1 = t0().LIZIZ;
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        C733600SjL c733600SjL = new C733600SjL(context, i, c732290ShE, interfaceC733660SjR, textTemplateStickerCallback, function1.invoke(str2).LJJIIZI());
        if (model.getCreateTimeStamp() > 0) {
            c733600SjL.p = model.getCreateTimeStamp();
        }
        c733600SjL.D = model.getTimeRangeType();
        if (model.isUseNewTextTemplate()) {
            c733600SjL.LLIIIILZ(model.getStartTime());
            c733600SjL.LLI(model.getEndTime());
        }
        if (C733590SjK.LIZIZ(model)) {
            c733600SjL.T = z6;
        }
        c733600SjL.LLIIIILZ(model.getStartTime());
        c733600SjL.LLI(model.getEndTime());
        t0().LIZIZ.invoke(str).LJIJ(c733600SjL);
        this.f2235m = z6;
        InterfaceC727360SYh interfaceC727360SYh = (InterfaceC727360SYh) this.g.getValue();
        if (interfaceC727360SYh != null) {
            interfaceC727360SYh.Hv(c733600SjL);
        }
        return c733600SjL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0207  */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v18 */
    @Override // X.InterfaceC734140SkD
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C733600SjL g30(com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel r51, java.lang.String r52, kotlin.jvm.functions.Function1<? super X.C733290Siq, X.C733290Siq> r53) {
        /*
            Method dump skipped, instructions count: 637
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C733650SjQ.g30(com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel, java.lang.String, kotlin.jvm.functions.Function1):X.0SjL");
    }

    @Override // X.InterfaceC734140SkD
    public final TextStickerV2 lG(TextStickerModel model, String str, Function1<? super C733290Siq, C733290Siq> config) {
        float scale;
        float scale2;
        long j;
        EditStickerAdaptApi.StickerEnvironmentConfig.PageType pageType;
        boolean z;
        boolean z2;
        EditStickerAdaptApi.StickerEnvironmentConfig stickerEnvironmentConfigF41;
        EditStickerAdaptApi.StickerEnvironmentConfig stickerEnvironmentConfigF412;
        int iIntValue;
        String str2;
        boolean z3;
        IEditPageEventsDelegate iEditPageEventsDelegateJy;
        IEditDataDelegate iEditDataDelegateLIZLLL;
        IEditDataDelegate iEditDataDelegateLIZLLL2;
        InterfaceC737310SpK interfaceC737310SpKLJLLILLLL;
        InterfaceC737310SpK interfaceC737310SpKLJLLILLLL2;
        String str3;
        EditStickerAdaptApi.StickerEnvironmentConfig stickerEnvironmentConfigF413;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(config, "config");
        List listS0 = s0(null, str);
        float normalizedCenterX = model.getNormalizedCenterX();
        float normalizedCenterY = model.getNormalizedCenterY();
        float scale3 = model.getScale();
        float rotation = model.getRotation();
        int startTime = model.getStartTime();
        int endTime = model.getEndTime();
        int uiStartTime = model.getUiStartTime();
        int uiEndTime = model.getUiEndTime();
        boolean z4 = !model.isDisallowEdit();
        boolean z5 = !model.isDisallowAllInteraction();
        boolean deletable = model.getDeletable();
        if (!model.getEnableScale()) {
            scale = model.getScale();
        } else {
            scale = 0.0f;
        }
        if (!model.getEnableScale()) {
            scale2 = model.getScale();
        } else {
            scale2 = 0.0f;
        }
        boolean enableRotate = model.getEnableRotate();
        boolean enablePan = model.getEnablePan();
        boolean enablePan2 = model.getEnablePan();
        boolean enableScale = model.getEnableScale();
        C01IV c01iv = (C01IV) ABManager.getInstance().getValueSafely(true, "AWEBubbleShowAutomaticallyABFile", 31744, C01IV.class, C01IW.LIZ);
        if (c01iv != null && c01iv.LIZ()) {
            j = 5000;
        } else {
            j = PageSessionHandleDelay.DEFAULT;
        }
        C733290Siq c733290SiqInvoke = config.invoke(new C733290Siq(normalizedCenterX, normalizedCenterY, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, rotation, scale3, scale, scale2, 0.0f, 0, startTime, endTime, uiStartTime, uiEndTime, 6, 0, z5, false, z4, deletable, false, false, false, t0().LJI, false, enableRotate, enablePan, enablePan2, null, listS0, enableScale, j, false, false, false, false, model.getClickAction(), -1953228676, 1016));
        EditStickerAdaptApi editStickerAdaptApiU0 = u0();
        if (editStickerAdaptApiU0 != null && (stickerEnvironmentConfigF413 = editStickerAdaptApiU0.F41()) != null) {
            pageType = stickerEnvironmentConfigF413.LIZ;
        } else {
            pageType = null;
        }
        if (pageType == EditStickerAdaptApi.StickerEnvironmentConfig.PageType.VIDEO_EDIT_PAGE) {
            z = true;
            c733290SiqInvoke.LIZIZ(MapsKt__MapsKt.hashMapOf(TuplesKt.to(C733270Sio.LIZ, CollectionsKt__CollectionsJVMKt.listOf(C735890Sn2.LIZ))));
        } else {
            z = true;
            EditStickerAdaptApi editStickerAdaptApiU02 = u0();
            if (editStickerAdaptApiU02 != null && (stickerEnvironmentConfigF412 = editStickerAdaptApiU02.F41()) != null && stickerEnvironmentConfigF412.LIZ()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                c733290SiqInvoke.LIZIZ(MapsKt__MapsKt.hashMapOf(TuplesKt.to(C733260Sin.LIZ, CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC735860Smz[]{C735890Sn2.LIZ, C735900Sn3.LIZ, C735930Sn6.LIZ}))));
            } else {
                EditStickerAdaptApi editStickerAdaptApiU03 = u0();
                if (editStickerAdaptApiU03 != null && (stickerEnvironmentConfigF41 = editStickerAdaptApiU03.F41()) != null && stickerEnvironmentConfigF41.LIZ()) {
                    c733290SiqInvoke.LIZIZ(MapsKt__MapsKt.hashMapOf(TuplesKt.to(C733260Sin.LIZ, CollectionsKt__CollectionsJVMKt.listOf(C735890Sn2.LIZ))));
                } else {
                    C731450Sfs c731450Sfs = C731450Sfs.LIZ;
                    C735890Sn2 c735890Sn2 = C735890Sn2.LIZ;
                    C735900Sn3 c735900Sn3 = C735900Sn3.LIZ;
                    C735930Sn6 c735930Sn6 = C735930Sn6.LIZ;
                    c733290SiqInvoke.LIZIZ(MapsKt__MapsKt.hashMapOf(TuplesKt.to(c731450Sfs, CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC735860Smz[]{c735890Sn2, c735900Sn3, c735930Sn6})), TuplesKt.to(C733270Sio.LIZ, CollectionsKt__CollectionsJVMKt.listOf(c735890Sn2)), TuplesKt.to(C733280Sip.LIZ, CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC735860Smz[]{c735890Sn2, C735870Sn0.LIZ})), TuplesKt.to(C727480SYt.LIZ, CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC735860Smz[]{c735890Sn2, c735900Sn3, C735880Sn1.LIZ, c735930Sn6}))));
                }
            }
        }
        C0SFP c0sfp = new C0SFP(c733290SiqInvoke, model);
        Context context = (Context) this.l.getValue();
        Integer textStickerType = model.getTextStickerType();
        if (textStickerType != null) {
            iIntValue = textStickerType.intValue();
        } else {
            iIntValue = this.d;
        }
        TextStickerCallbackV2 textStickerCallbackV2 = (TextStickerCallbackV2) this.o.getValue();
        C733690SjU c733690SjU = new C733690SjU();
        InterfaceC733770Sjc interfaceC733770SjcInvoke = t0().LJIIIZ.invoke();
        Function1<String, InterfaceC733950Sju> function1 = t0().LIZIZ;
        String str4 = "";
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        TextStickerV2 textStickerV2 = new TextStickerV2(context, iIntValue, c0sfp, textStickerCallbackV2, c733690SjU, interfaceC733770SjcInvoke, function1.invoke(str2).LJJIIZI());
        if (t0().LJFF) {
            Context context2 = (Context) this.l.getValue();
            InterfaceC733770Sjc interfaceC733770SjcInvoke2 = t0().LJIIIZ.invoke();
            Function1<String, InterfaceC733950Sju> function12 = t0().LIZIZ;
            if (str == null) {
                str3 = "";
            } else {
                str3 = str;
            }
            InteractTextStickerRenderV2 interactTextStickerRenderV2 = new InteractTextStickerRenderV2(context2, textStickerV2, interfaceC733770SjcInvoke2, function12.invoke(str3).LJJIIZI());
            textStickerV2.f14098Y = interactTextStickerRenderV2;
            interactTextStickerRenderV2.LIZLLL = new C733760Sjb(textStickerV2);
        }
        if (model.getCreateTimeStamp() > 0) {
            textStickerV2.p = model.getCreateTimeStamp();
        }
        EditStickerAdaptApi editStickerAdaptApi = (EditStickerAdaptApi) this.a.LJIILIIL(null, EditStickerAdaptApi.class);
        if ((editStickerAdaptApi != null && (iEditPageEventsDelegateJy = editStickerAdaptApi.jy()) != null && (((iEditDataDelegateLIZLLL = iEditPageEventsDelegateJy.LIZLLL()) != null && (interfaceC737310SpKLJLLILLLL2 = iEditDataDelegateLIZLLL.LJLLILLLL()) != null && interfaceC737310SpKLJLLILLLL2.LJIIIZ() == z) || ((iEditDataDelegateLIZLLL2 = iEditPageEventsDelegateJy.LIZLLL()) != null && (interfaceC737310SpKLJLLILLLL = iEditDataDelegateLIZLLL2.LJLLILLLL()) != null && interfaceC737310SpKLJLLILLLL.LJIIJJI() == z))) || model.getNeedBoarderLine()) {
            z3 = true;
        } else {
            z3 = false;
        }
        textStickerV2.o = z3;
        textStickerV2.D = model.getTimeRangeType();
        textStickerV2.E = model.getHasEditTime();
        textStickerV2.LLIIIZ(c733290SiqInvoke.LJJ);
        Function1<String, InterfaceC733950Sju> function13 = t0().LIZIZ;
        if (str != null) {
            str4 = str;
        }
        function13.invoke(str4).LJIJ(textStickerV2);
        this.f2235m = z;
        InterfaceC727360SYh interfaceC727360SYh = (InterfaceC727360SYh) this.g.getValue();
        if (interfaceC727360SYh != null) {
            interfaceC727360SYh.Hv(textStickerV2);
        }
        return textStickerV2;
    }
}
