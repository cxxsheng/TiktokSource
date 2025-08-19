package X;

import Y.AObjectS293S0100000_50;
import android.content.res.Resources;
import android.os.SystemClock;
import android.widget.ImageView;
import androidx.lifecycle.LiveData;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.android.material.tabs.TabLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.infini.infini.sticker.ReadTextModel;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate;
import com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import com.ss.android.ugc.gamora.editor.sticker.read.ReadTextEffectScene;
import com.ss.android.ugc.gamora.editor.sticker.read.categorypanel.ReadTextPageRecyclerViewAdapter;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FGW, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FGW extends LogicComponent<InterfaceC737250SpE> implements InterfaceC737250SpE, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public final ObjectContainer a;
    public final AbstractC2274651Dts b;
    public final int c;
    public ReadTextEffectScene d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final C694510R5y<Boolean> h;
    public final C1FGW i;
    public InterfaceC734580Skv j;
    public final String k;
    public final C692300Qyv<Boolean> l;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.i;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.k;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.InterfaceC737250SpE
    public final C694510R5y j90() {
        return this.h;
    }

    @Override // X.InterfaceC737250SpE
    public final C692300Qyv vn() {
        return this.l;
    }

    @Override // X.InterfaceC737250SpE
    public final void Zy() {
        ReadTextEffectScene readTextEffectScene = this.d;
        if (readTextEffectScene != null) {
            readTextEffectScene.Zy();
        }
    }

    @Override // X.InterfaceC737250SpE
    public final boolean aa() {
        if (this.d != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC737250SpE
    public final void hide() {
        ReadTextEffectScene readTextEffectScene = this.d;
        if (readTextEffectScene != null) {
            readTextEffectScene.LLLIIIIL();
        }
    }

    @Override // X.InterfaceC737250SpE
    public final Boolean Nj1() {
        ReadTextEffectScene readTextEffectScene = this.d;
        if (readTextEffectScene != null) {
            return Boolean.valueOf(readTextEffectScene.f);
        }
        return null;
    }

    @Override // X.InterfaceC737250SpE
    public final Boolean aG0() {
        ReadTextEffectScene readTextEffectScene = this.d;
        if (readTextEffectScene != null) {
            return Boolean.valueOf(readTextEffectScene.l);
        }
        return null;
    }

    public final EditStickerAdaptApi s0() {
        return (EditStickerAdaptApi) this.g.getValue();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        IEditDataDelegate iEditDataDelegateLIZLLL;
        Set<ReadTextModel> setLL;
        super.onDestroy();
        try {
            Unit unit = null;
            IEditPageEventsDelegate iEditPageEventsDelegate = (IEditPageEventsDelegate) this.a.LJIILIIL(null, IEditPageEventsDelegate.class);
            if (iEditPageEventsDelegate != null && (iEditDataDelegateLIZLLL = iEditPageEventsDelegate.LIZLLL()) != null && (setLL = iEditDataDelegateLIZLLL.LL()) != null) {
                setLL.clear();
                unit = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.st.tex8.rea4.ReadTextEffectComponent", "odes", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // X.InterfaceC737250SpE
    public final void Mf() throws Resources.NotFoundException {
        List<Scene> sceneList = this.b.getSceneList();
        if (sceneList != null) {
            for (Scene scene : sceneList) {
                if (scene instanceof ReadTextEffectScene) {
                    ReadTextEffectScene readTextEffectScene = (ReadTextEffectScene) scene;
                    this.d = readTextEffectScene;
                    u0(readTextEffectScene, readTextEffectScene.k, null);
                    this.h.LJI(Boolean.TRUE);
                    return;
                }
            }
        }
        ReadTextEffectScene readTextEffectScene2 = new ReadTextEffectScene((IEditPageEventsDelegate) this.f.getValue(), s0(), this.l, ((IEditPageEventsDelegate) this.f.getValue()).LJI());
        this.b.add(this.c, readTextEffectScene2, "ReadTextEffectScene");
        u0(readTextEffectScene2, readTextEffectScene2.k, null);
        this.h.LJI(Boolean.TRUE);
        this.d = readTextEffectScene2;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        C694510R5y c694510R5yRt0;
        C694510R5y c694510R5yRi0;
        C694510R5y c694510R5yTI;
        super.onCreate();
        EditStickerAdaptApi editStickerAdaptApiS0 = s0();
        if (editStickerAdaptApiS0 != null && (c694510R5yTI = editStickerAdaptApiS0.TI()) != null) {
            c694510R5yTI.observe(this, new AObjectS293S0100000_50(this, 2));
        }
        EditStickerAdaptApi editStickerAdaptApiS02 = s0();
        if (editStickerAdaptApiS02 != null && (c694510R5yRi0 = editStickerAdaptApiS02.Ri0()) != null) {
            c694510R5yRi0.observe(this, new AObjectS293S0100000_50(this, 3));
        }
        EditStickerAdaptApi editStickerAdaptApiS03 = s0();
        if (editStickerAdaptApiS03 != null && (c694510R5yRt0 = editStickerAdaptApiS03.Rt0()) != null) {
            c694510R5yRt0.observe(this, new AObjectS293S0100000_50(this, 4));
        }
    }

    @Override // X.InterfaceC737250SpE
    public final void Yb0(Function1<? super TextStickerV2, Unit> function1) {
        ReadTextEffectScene readTextEffectScene = this.d;
        if (readTextEffectScene != null) {
            readTextEffectScene.C2 = function1;
        }
    }

    @Override // X.InterfaceC737250SpE
    public final void ZB0(boolean z) {
        ReadTextEffectScene readTextEffectScene = this.d;
        if (readTextEffectScene != null) {
            readTextEffectScene.l = z;
        }
    }

    @Override // X.InterfaceC737250SpE
    public final void bN(InterfaceC734580Skv interfaceC734580Skv) {
        ReadTextEffectScene readTextEffectScene = this.d;
        if (readTextEffectScene != null) {
            List<String> list = ReadTextEffectScene.T2;
            readTextEffectScene.ef0(interfaceC734580Skv, false, true, true, null);
        }
    }

    @Override // X.InterfaceC737250SpE
    public final void u8(ImageView imageView) {
        ReadTextEffectScene readTextEffectScene = this.d;
        if (readTextEffectScene != null && imageView != null) {
            readTextEffectScene.H1 = imageView;
        }
    }

    @Override // X.InterfaceC737250SpE
    public final void LO(InterfaceC734580Skv sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        this.j = sticker;
        ReadTextEffectScene readTextEffectScene = this.d;
        if (readTextEffectScene != null) {
            u0(readTextEffectScene, sticker, null);
            ReadTextEffectScene readTextEffectScene2 = this.d;
            if (readTextEffectScene2 != null) {
                readTextEffectScene2.LLLLZIL(sticker);
            }
        }
    }

    @Override // X.InterfaceC737250SpE
    public final boolean tL0(InterfaceC734580Skv sticker) {
        InterfaceC734580Skv interfaceC734580Skv;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        ReadTextEffectScene readTextEffectScene = this.d;
        if (readTextEffectScene != null) {
            interfaceC734580Skv = readTextEffectScene.k;
        } else {
            interfaceC734580Skv = null;
        }
        return Intrinsics.areEqual(interfaceC734580Skv, sticker);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC737250SpE
    public final void l20(InterfaceC734580Skv sticker) {
        BaseSticker baseSticker;
        String str;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        ReadTextEffectScene readTextEffectScene = this.d;
        if (readTextEffectScene != null) {
            List<String> list = ReadTextEffectScene.T2;
            if (ABManager.getInstance().getBooleanValue(true, "AWETtsChallengeHashtag", 31744, false)) {
                readTextEffectScene.LLLZ(sticker.LIZJ().getVoiceEffectId(), sticker.LIZJ().getTtsChallenges());
                if (readTextEffectScene.LLJLLIL() && (str = (String) CollectionsKt___CollectionsKt.getOrNull(readTextEffectScene.u1, 0)) != null) {
                    readTextEffectScene.LLJJIJIL(str);
                }
            }
            String str2 = null;
            if ((sticker instanceof BaseSticker) && (baseSticker = (BaseSticker) sticker) != null) {
                str2 = baseSticker.j;
            }
            readTextEffectScene.LLLZIL(str2, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void t0(C1FGW c1fgw) {
        LiveData<Function0<InterfaceC733950Sju>> liveDataCe;
        Function0<InterfaceC733950Sju> value;
        InterfaceC733950Sju interfaceC733950SjuInvoke;
        List<BaseSticker> listLJLLI;
        IEditPageEventsDelegate iEditPageEventsDelegateJy;
        IPreviewApiDelegate iPreviewApiDelegateLJIIJJI;
        InterfaceC734580Skv interfaceC734580Skv;
        C1FGX c1fgxLIZJ;
        ReadTextEffectScene readTextEffectScene;
        EditStickerAdaptApi editStickerAdaptApiS0 = c1fgw.s0();
        if (editStickerAdaptApiS0 != null && (liveDataCe = editStickerAdaptApiS0.ce()) != null && (value = liveDataCe.getValue()) != null && (interfaceC733950SjuInvoke = value.invoke()) != null && (listLJLLI = interfaceC733950SjuInvoke.LJLLI()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLJLLI) {
                if ((obj instanceof TextStickerV2) || (obj instanceof C733600SjL)) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                BaseSticker baseSticker = (BaseSticker) it.next();
                EditStickerAdaptApi editStickerAdaptApiS02 = c1fgw.s0();
                if (editStickerAdaptApiS02 != null && (iEditPageEventsDelegateJy = editStickerAdaptApiS02.jy()) != null && (iPreviewApiDelegateLJIIJJI = iEditPageEventsDelegateJy.LJIIJJI()) != null && iPreviewApiDelegateLJIIJJI.yd(baseSticker.j) && (((baseSticker instanceof TextStickerV2) && ((TextStickerV2) baseSticker).LLIILII().LIZIZ.getHasReadTextAudio()) || ((baseSticker instanceof C733600SjL) && ((C733600SjL) baseSticker).L.LIZIZ.getHasReadTextAudio()))) {
                    if ((baseSticker instanceof InterfaceC734580Skv) && (interfaceC734580Skv = (InterfaceC734580Skv) baseSticker) != null && (c1fgxLIZJ = interfaceC734580Skv.LIZJ()) != null && (readTextEffectScene = c1fgw.d) != null) {
                        readTextEffectScene.LLLLLLLLLL(c1fgxLIZJ, C744300T1l.LJIIZILJ(c1fgxLIZJ.getReadTextList()), c1fgxLIZJ.getSpeakerID(), 2, c1fgxLIZJ.getVoiceEffectId(), c1fgxLIZJ.getTtsChallenges(), Boolean.valueOf(c1fgxLIZJ.isSelfTone()));
                    }
                }
            }
        }
    }

    public C1FGW(ObjectContainer diContainer, AbstractC2274651Dts pScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(pScene, "pScene");
        this.a = diContainer;
        this.b = pScene;
        this.c = R.id.vgu;
        this.e = GamoraAlsExtKt.LIZ(this, InterfaceC727360SYh.class);
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 300));
        this.g = GamoraAlsExtKt.LIZIZ(this, EditStickerAdaptApi.class);
        this.h = new C694510R5y<>();
        this.i = this;
        this.k = "ReadTextEffectComponent";
        this.l = new C692300Qyv<>(Boolean.FALSE);
    }

    @Override // X.InterfaceC737250SpE
    public final void p30(Effect effect, boolean z) throws Resources.NotFoundException {
        List<C1FGE> list;
        List<C1FGE> list2;
        PagerAdapter adapter;
        String name;
        C1FGF c1fgf;
        ReadTextPageRecyclerViewAdapter readTextPageRecyclerViewAdapter;
        EffectCategoryResponse effectCategoryResponse;
        TabLayout.Tab tabAt;
        C1FGF c1fgfLJJ;
        List<C1FGE> listLIZ;
        EffectCategoryResponse effectCategoryResponse2;
        EffectCategoryResponse effectCategoryResponse3;
        List<Effect> totalEffects;
        List mutableList;
        List<? extends EffectCategoryResponse> list3;
        EffectCategoryResponse effectCategoryResponse4;
        List mutableList2;
        List mutableList3;
        Intrinsics.checkNotNullParameter(effect, "effect");
        ReadTextEffectScene readTextEffectScene = this.d;
        if (readTextEffectScene != null) {
            ArrayList arrayList = new ArrayList();
            C1FGG.LIZIZ(effect, arrayList, 0);
            List<C1FGE> list4 = readTextEffectScene.v;
            PagerAdapter adapter2 = null;
            if (list4 != null && (mutableList3 = CollectionsKt___CollectionsKt.toMutableList((Collection) list4)) != null) {
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (!mutableList3.contains(next)) {
                        arrayList2.add(next);
                    }
                }
                mutableList3.addAll(0, arrayList2);
                list = CollectionsKt___CollectionsKt.toList(mutableList3);
            } else {
                list = null;
            }
            readTextEffectScene.v = list;
            List<C1FGE> list5 = readTextEffectScene.r;
            if (list5 != null && (mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) list5)) != null) {
                ArrayList arrayList3 = new ArrayList();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    if (!mutableList2.contains(next2)) {
                        arrayList3.add(next2);
                    }
                }
                mutableList2.addAll(0, arrayList3);
                list2 = CollectionsKt___CollectionsKt.toList(mutableList2);
            } else {
                list2 = null;
            }
            readTextEffectScene.r = list2;
            List<? extends EffectCategoryResponse> list6 = readTextEffectScene.s;
            if (list6 != null && (effectCategoryResponse3 = list6.get(0)) != null && (totalEffects = effectCategoryResponse3.getTotalEffects()) != null && (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) totalEffects)) != null) {
                ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    arrayList4.add(((C744200T1b) it3.next()).LIZ);
                }
                ArrayList arrayList5 = new ArrayList();
                Iterator it4 = arrayList4.iterator();
                while (it4.hasNext()) {
                    Object next3 = it4.next();
                    if (!mutableList.contains(next3)) {
                        arrayList5.add(next3);
                    }
                }
                mutableList.addAll(0, arrayList5);
                List<? extends Effect> list7 = CollectionsKt___CollectionsKt.toList(mutableList);
                if (list7 != null && (list3 = readTextEffectScene.s) != null && (effectCategoryResponse4 = list3.get(0)) != null) {
                    effectCategoryResponse4.setTotalEffects(list7);
                }
            }
            ViewPager viewPager = readTextEffectScene.f13874Y;
            if (viewPager != null) {
                adapter = viewPager.getAdapter();
            } else {
                adapter = null;
            }
            C1FGH c1fgh = (C1FGH) adapter;
            if (c1fgh != null && (c1fgfLJJ = c1fgh.LJJ(1)) != null) {
                List<? extends EffectCategoryResponse> list8 = readTextEffectScene.s;
                if (list8 != null && (effectCategoryResponse2 = list8.get(0)) != null) {
                    listLIZ = C1FGG.LIZ(effectCategoryResponse2);
                } else {
                    listLIZ = null;
                }
                c1fgfLJJ.LIZJ(listLIZ);
            }
            if (z) {
                ViewPager viewPager2 = readTextEffectScene.f13874Y;
                if (viewPager2 != null) {
                    viewPager2.setCurrentItem(1);
                }
                TabLayout tabLayout = readTextEffectScene.Z;
                if (tabLayout != null && (tabAt = tabLayout.getTabAt(1)) != null) {
                    tabAt.select();
                }
                List<? extends EffectCategoryResponse> list9 = readTextEffectScene.s;
                if (list9 != null && (effectCategoryResponse = list9.get(0)) != null) {
                    name = effectCategoryResponse.getName();
                } else {
                    name = null;
                }
                readTextEffectScene.C = String.valueOf(name);
                ViewPager viewPager3 = readTextEffectScene.f13874Y;
                if (viewPager3 != null) {
                    adapter2 = viewPager3.getAdapter();
                }
                C1FGH c1fgh2 = (C1FGH) adapter2;
                if (c1fgh2 != null && (c1fgf = c1fgh2.n) != null && (readTextPageRecyclerViewAdapter = c1fgf.o) != null) {
                    readTextPageRecyclerViewAdapter.LLLLIL(0, false);
                }
            }
        }
    }

    public final void u0(ReadTextEffectScene readTextEffectScene, final InterfaceC734580Skv interfaceC734580Skv, final Function0<Unit> function0) {
        InterfaceC2308161FGh interfaceC2308161FGh = new InterfaceC2308161FGh() { // from class: X.0Skz
            @Override // X.InterfaceC2308161FGh
            public final void O7() {
                InterfaceC738050SqW interfaceC738050SqW;
                if (function0 == null) {
                    InterfaceC727360SYh interfaceC727360SYh = (InterfaceC727360SYh) this.e.getValue();
                    InterfaceC734580Skv interfaceC734580Skv2 = interfaceC734580Skv;
                    if (interfaceC734580Skv2 instanceof InterfaceC738050SqW) {
                        interfaceC738050SqW = (InterfaceC738050SqW) interfaceC734580Skv2;
                    } else {
                        interfaceC738050SqW = null;
                    }
                    interfaceC727360SYh.cw0(interfaceC738050SqW, new C737920SqJ(SystemClock.elapsedRealtime(), C734610Sky.LIZIZ), null);
                }
            }

            @Override // X.InterfaceC2308161FGh
            public final void P7() {
                BaseSticker baseSticker;
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
                Object obj = interfaceC734580Skv;
                if ((obj instanceof BaseSticker) && (baseSticker = (BaseSticker) obj) != null) {
                    String str = baseSticker.j;
                    if (str == null) {
                        str = "";
                    }
                    EditStickerAdaptApi editStickerAdaptApiS0 = this.s0();
                    if (editStickerAdaptApiS0 != null) {
                        editStickerAdaptApiS0.onStickerEvent(baseSticker, str, EditStickerAdaptApi.StickerEventType.READ_TEXT);
                    }
                }
            }

            @Override // X.InterfaceC2308161FGh
            public final void N7(boolean z) {
                ((InterfaceC727360SYh) this.e.getValue()).lK(z);
            }
        };
        readTextEffectScene.getClass();
        readTextEffectScene.p1 = interfaceC2308161FGh;
    }

    @Override // X.InterfaceC737250SpE
    public final void Rf(boolean z, InterfaceC734580Skv sticker, String text) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(text, "text");
        ReadTextEffectScene readTextEffectScene = this.d;
        if (readTextEffectScene != null) {
            InterfaceC734580Skv interfaceC734580Skv = this.j;
            if (interfaceC734580Skv != null) {
                Intrinsics.checkNotNull(interfaceC734580Skv);
                this.j = null;
                sticker = interfaceC734580Skv;
            }
            readTextEffectScene.P1 = false;
            readTextEffectScene.T1 = false;
            u0(readTextEffectScene, sticker, null);
            readTextEffectScene.Rf(z, sticker, text);
        }
        this.l.LJFF(Boolean.TRUE);
    }

    @Override // X.InterfaceC737250SpE
    public final void tC0(String text, String speakerId, String filePath) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(speakerId, "speakerId");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        ReadTextEffectScene readTextEffectScene = this.d;
        if (readTextEffectScene != null) {
            readTextEffectScene.LLLLLZ(new C1882720yz5(text, speakerId, null, readTextEffectScene.LLLIILIL(null)), filePath);
        }
    }

    @Override // X.InterfaceC737250SpE
    public final void WS(InterfaceC734580Skv sticker, String text, boolean z, boolean z2, Function0 callback) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ReadTextEffectScene readTextEffectScene = this.d;
        if (readTextEffectScene != null) {
            InterfaceC734580Skv interfaceC734580Skv = this.j;
            if (interfaceC734580Skv != null) {
                Intrinsics.checkNotNull(interfaceC734580Skv);
                this.j = null;
                sticker = interfaceC734580Skv;
            }
            u0(readTextEffectScene, sticker, callback);
            readTextEffectScene.P1 = true;
            readTextEffectScene.V1 = z2;
            readTextEffectScene.T1 = z;
            readTextEffectScene.Rf(true, sticker, text);
        }
        this.l.LJFF(Boolean.TRUE);
    }

    @Override // X.InterfaceC737250SpE
    public final void ef0(InterfaceC734580Skv interfaceC734580Skv, boolean z, boolean z2, boolean z3, InterfaceC2308151FGg interfaceC2308151FGg) {
        C418520GMl c418520GMl = C418520GMl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[ReadText] ReadTextEffectComponent.onTextChanged: ");
        sb.append(interfaceC734580Skv);
        C1G59.LJIILIIL(c418520GMl, StringBuilderCache.release(sb));
        ReadTextEffectScene readTextEffectScene = this.d;
        if (readTextEffectScene != null) {
            readTextEffectScene.ef0(interfaceC734580Skv, z, z2, z3, interfaceC2308151FGg);
        }
    }
}
