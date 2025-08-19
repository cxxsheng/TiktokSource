package X;

import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.gamora.editor.v2.sticker.info.InfoStickerComponentV2$groupStickers$2;
import com.ss.android.ugc.gamora.editor.v2.sticker.info.InfoStickerEditorVEImpl;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.sticker.bubble.BubbleItemType;
import com.ss.android.ugc.tools.sticker.info.InfoStickerBizModel;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.ugc.android.editor.core.listener.ActionType;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0Sim, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C733250Sim extends LogicComponent<C0SZ4> implements C0SZ4, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] p;
    public final ObjectContainer a;
    public final InterfaceC734980SlZ b;
    public final C680150QfK c;
    public final C680160QfL d;
    public final C680160QfL e;
    public final Lazy f;
    public final Lazy g;
    public final String h;
    public final C733250Sim i;
    public final MutableLiveData<C733480Sj9> j;
    public final MutableLiveData<C733480Sj9> k;
    public final MutableLiveData<C733480Sj9> l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<C733480Sj9> f2230m;
    public final MutableLiveData<C733480Sj9> n;
    public final MutableLiveData<C733480Sj9> o;

    @Override // X.C0SZ4
    public final MutableLiveData AI0() {
        return this.o;
    }

    @Override // X.C0SZ4
    public final MutableLiveData Ig0() {
        return this.f2230m;
    }

    @Override // X.C0SZ4
    public final MutableLiveData TT() {
        return this.j;
    }

    @Override // X.C0SZ4
    public final MutableLiveData Ya0() {
        return this.k;
    }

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
        return this.h;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.C0SZ4
    public final MutableLiveData sZ0() {
        return this.l;
    }

    @Override // X.C0SZ4
    public final LiveData<C733480Sj9> su0() {
        return this.n;
    }

    public final EditStickerAdaptApi t0() {
        return (EditStickerAdaptApi) this.d.getValue(this, p[1]);
    }

    public final InterfaceC732660Shp u0() {
        return (InterfaceC732660Shp) this.c.getValue(this, p[0]);
    }

    public final InterfaceC733950Sju x0() {
        return u0().Xw0();
    }

    @Override // X.C0SZ4
    public final boolean L9() {
        C736360Snn c736360SnnLJIIIZ;
        InterfaceC733950Sju interfaceC733950SjuX0 = x0();
        if (interfaceC733950SjuX0 != null && (c736360SnnLJIIIZ = interfaceC733950SjuX0.LJIIIZ()) != null && c736360SnnLJIIIZ.LJIIIIZZ) {
            return true;
        }
        return false;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C733250Sim.class, "editStickerServiceApi", "getEditStickerServiceApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/service/EditStickerServiceApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C733250Sim.class, "editStickerApi", "getEditStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C733250Sim.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl3);
        p = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // X.C0SZ4
    public final List<C733480Sj9> b60() {
        List<BaseSticker> listLJLLI = x0().LJLLI();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJLLI) {
            if (obj instanceof C733480Sj9) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // X.C0SZ4
    public final void LJJJJZ() {
        List<BaseSticker> listLJJIIJZLJL = x0().LJJIIJZLJL(0);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJJIIJZLJL) {
            if (obj instanceof C733480Sj9) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Zn((C733480Sj9) it.next(), false);
        }
        List<BaseSticker> listLJJIIJZLJL2 = x0().LJJIIJZLJL(11);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listLJJIIJZLJL2) {
            if (obj2 instanceof C733480Sj9) {
                arrayList2.add(obj2);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            Zn((C733480Sj9) it2.next(), false);
        }
    }

    @Override // X.C0SZ4
    public final void qo() {
        List<BaseSticker> listLJJIIJZLJL = x0().LJJIIJZLJL(0);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJJIIJZLJL) {
            if (obj instanceof C733480Sj9) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Ly((C733480Sj9) it.next());
        }
        List<BaseSticker> listLJJIIJZLJL2 = x0().LJJIIJZLJL(11);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listLJJIIJZLJL2) {
            if (obj2 instanceof C733480Sj9) {
                arrayList2.add(obj2);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            Ly((C733480Sj9) it2.next());
        }
    }

    @Override // X.C0SZ4
    public final void Qr(C733480Sj9 sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        this.k.setValue(sticker);
    }

    @Override // X.C0SZ4
    public final void X11(C733480Sj9 sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        this.n.setValue(sticker);
    }

    @Override // X.C0SZ4
    public final void fT(C733480Sj9 sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        this.l.setValue(sticker);
    }

    @Override // X.C0SZ4
    public final void gg1(C733480Sj9 sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        this.j.setValue(sticker);
    }

    @Override // X.C0SZ4
    public final void xJ(C733480Sj9 sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        this.f2230m.setValue(sticker);
    }

    @Override // X.C0SZ4
    public final void Ly(C733480Sj9 sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        u0().M6(sticker.j).LJIILIIL(sticker);
    }

    @Override // X.C0SZ4
    public final void PK0(C733480Sj9 sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        this.b.LJII().invoke(sticker, Integer.valueOf(sticker.L.LIZIZ.getIndex()), sticker.L.LIZIZ.getStickerUuid(), sticker.j);
    }

    @Override // X.C0SZ4
    public final void ZB(C733480Sj9 sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        if (sticker.L.LIZIZ.isPin()) {
            int index = sticker.L.LIZIZ.getIndex();
            this.b.LJFF().invoke(Integer.valueOf(index), sticker.L.LIZIZ.getStickerUuid(), sticker.j);
            sticker.L.LIZIZ.setPin(false);
            sticker.f2231O.LJJIIZ().LJII();
        }
    }

    @Override // X.C0SZ4
    public final void LL0(C733480Sj9 sticker) {
        IEditPageEventsDelegate iEditPageEventsDelegateJy;
        InterfaceC732900SiD editor;
        IEditPageEventsDelegate iEditPageEventsDelegateJy2;
        InterfaceC732900SiD editor2;
        IEditPageEventsDelegate iEditPageEventsDelegateJy3;
        InterfaceC732900SiD editor3;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        EditStickerAdaptApi editStickerAdaptApiT0 = t0();
        if (editStickerAdaptApiT0 != null && (iEditPageEventsDelegateJy3 = editStickerAdaptApiT0.jy()) != null && (editor3 = iEditPageEventsDelegateJy3.getEditor()) != null) {
            editor3.LJII();
        }
        this.b.LIZJ().invoke(sticker, Integer.valueOf(sticker.L.LIZIZ.getIndex()), sticker.L.LIZIZ.getStickerUuid(), sticker.j);
        EditStickerAdaptApi editStickerAdaptApiT02 = t0();
        if (editStickerAdaptApiT02 != null && (iEditPageEventsDelegateJy2 = editStickerAdaptApiT02.jy()) != null && (editor2 = iEditPageEventsDelegateJy2.getEditor()) != null) {
            editor2.LJLLLLLL();
        }
        EditStickerAdaptApi editStickerAdaptApiT03 = t0();
        if (editStickerAdaptApiT03 != null && (iEditPageEventsDelegateJy = editStickerAdaptApiT03.jy()) != null && (editor = iEditPageEventsDelegateJy.getEditor()) != null) {
            editor.LJIIIZ(null, null, ActionType.MIRROR_INFO_STICKER.getNameId());
        }
    }

    @Override // X.C0SZ4
    public final void Mp(C733480Sj9 sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        List<BaseSticker> listLJJIIJZLJL = u0().M6(sticker.j).LJJIIJZLJL(sticker.LJJLI());
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJJIIJZLJL) {
            if (!Intrinsics.areEqual(obj, sticker)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((BaseSticker) it.next()).LJJJJJL().LJJI(sticker.LJJJJZI());
        }
    }

    @Override // X.C0SZ4
    public final C733480Sj9 g31(String str) {
        Object obj = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        List<BaseSticker> listLJLLI = x0().LJLLI();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : listLJLLI) {
            if (obj2 instanceof C733480Sj9) {
                arrayList.add(obj2);
            }
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((C733480Sj9) next).L.LIZIZ.getStickerUuid(), str)) {
                obj = next;
                break;
            }
        }
        return (C733480Sj9) obj;
    }

    @Override // X.C0SZ4
    public final void jO0(String str) {
        InterfaceC732660Shp interfaceC732660ShpU0 = u0();
        if (str == null) {
            str = "";
        }
        List<BaseSticker> listLJLLI = interfaceC732660ShpU0.M6(str).LJLLI();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJLLI) {
            if (obj instanceof C733480Sj9) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((C733480Sj9) next).L.LIZIZ.getInPixelTemplate()) {
                arrayList2.add(next);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            C733480Sj9 c733480Sj9 = (C733480Sj9) it2.next();
            StickerMobParams stickerMobParams = c733480Sj9.i;
            if (stickerMobParams != null) {
                stickerMobParams.setClearTemplate(true);
            }
            Ly(c733480Sj9);
        }
    }

    @Override // X.C0SZ4
    public final void lW0(C733480Sj9 sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        List<BaseSticker> listLJJIIJZLJL = u0().M6(sticker.j).LJJIIJZLJL(sticker.LJJLI());
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJJIIJZLJL) {
            if (!Intrinsics.areEqual(obj, sticker)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            BaseSticker baseSticker = (BaseSticker) it.next();
            baseSticker.LLFFF(sticker.LJIL());
            baseSticker.LLFII(sticker.LJJ());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00bc  */
    @Override // X.C0SZ4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void dN(X.C733480Sj9 r6) {
        /*
            r5 = this;
            java.lang.String r0 = "sticker"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi r0 = r5.t0()
            if (r0 == 0) goto L1a
            com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate r0 = r0.jy()
            if (r0 == 0) goto L1a
            X.0SiD r0 = r0.getEditor()
            if (r0 == 0) goto L1a
            r0.LJII()
        L1a:
            boolean r0 = X.C732820Si5.LIZIZ(r6)
            r4 = 0
            if (r0 == 0) goto La5
            com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi r0 = r5.t0()
            if (r0 == 0) goto Lbc
            X.0Sp3 r0 = r0.hf0()
            if (r0 == 0) goto Lbc
            X.0SiF r1 = r0.getInfoStickerEditApi()
            if (r1 == 0) goto Lbc
            android.app.Activity r0 = X.C2274291DtI.LJ(r5)
            X.0Sj9 r3 = r1.ze0(r0, r6)
        L3b:
            com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi r0 = r5.t0()
            if (r0 == 0) goto L50
            com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate r0 = r0.jy()
            if (r0 == 0) goto L50
            X.0SiD r0 = r0.getEditor()
            if (r0 == 0) goto L50
            r0.LJLLLLLL()
        L50:
            com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi r0 = r5.t0()
            if (r0 == 0) goto L6d
            com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate r0 = r0.jy()
            if (r0 == 0) goto L6d
            X.0SiD r2 = r0.getEditor()
            if (r2 == 0) goto L6d
            java.lang.String r1 = r6.j
            com.ss.ugc.android.editor.core.listener.ActionType r0 = com.ss.ugc.android.editor.core.listener.ActionType.COPY_INFO_STICKER
            java.lang.String r0 = r0.getNameId()
            r2.LJJLIIIJL(r1, r0)
        L6d:
            com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi r0 = r5.t0()
            if (r0 == 0) goto L87
            com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate r0 = r0.jy()
            if (r0 == 0) goto L87
            X.0SqY r0 = r0.LJIIIIZZ()
            if (r0 == 0) goto L87
            boolean r0 = r0.LIZIZ()
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r0)
        L87:
            boolean r0 = X.C759160TjT.LIZLLL(r4)
            if (r0 == 0) goto La4
            if (r3 == 0) goto La4
            com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi r0 = r5.t0()
            if (r0 == 0) goto La4
            com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate r0 = r0.jy()
            if (r0 == 0) goto La4
            X.0SqY r0 = r0.LJIIIIZZ()
            if (r0 == 0) goto La4
            r0.h2(r3)
        La4:
            return
        La5:
            com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi r0 = r5.t0()
            if (r0 == 0) goto Lbc
            X.0Sp3 r0 = r0.hf0()
            if (r0 == 0) goto Lbc
            X.0SiF r0 = r0.getInfoStickerEditApi()
            if (r0 == 0) goto Lbc
            X.0Sj9 r3 = r0.wG0(r6)
            goto L3b
        Lbc:
            r3 = r4
            goto L3b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C733250Sim.dN(X.0Sj9):void");
    }

    public C733250Sim(ObjectContainer diContainer, InfoStickerEditorVEImpl editor) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(editor, "editor");
        this.a = diContainer;
        this.b = editor;
        this.c = C680170QfM.LIZ(diContainer, InterfaceC732660Shp.class);
        this.d = C680170QfM.LIZIZ(diContainer, EditStickerAdaptApi.class);
        this.e = C680170QfM.LIZIZ(diContainer, CreationData.class);
        this.f = LazyKt__LazyJVMKt.lazy((InfoStickerComponentV2$groupStickers$2) new Function0<HashSet<Integer>>() { // from class: com.ss.android.ugc.gamora.editor.v2.sticker.info.InfoStickerComponentV2$groupStickers$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ HashSet<Integer> invoke() {
                HashSet<Integer> hashSet = new HashSet<>();
                hashSet.add(5);
                return hashSet;
            }
        });
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1160));
        this.h = "InfoStickerComponentV2";
        this.i = this;
        this.j = new MutableLiveData<>();
        this.k = new MutableLiveData<>();
        this.l = new MutableLiveData<>();
        this.f2230m = new MutableLiveData<>();
        this.n = new MutableLiveData<>();
        this.o = new MutableLiveData<>();
    }

    @Override // X.C0SZ4
    public final void O40(String str, String str2) {
        if (str != null) {
            InterfaceC732660Shp interfaceC732660ShpU0 = u0();
            if (str2 == null) {
                str2 = "";
            }
            List<BaseSticker> listLJLLI = interfaceC732660ShpU0.M6(str2).LJLLI();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLJLLI) {
                if (obj instanceof C733480Sj9) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (Intrinsics.areEqual(((C733480Sj9) next).L.LIZIZ.getStickerUuid(), str)) {
                    arrayList2.add(next);
                }
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                PK0((C733480Sj9) it2.next());
            }
        }
    }

    @Override // X.C0SZ4
    public final void Zp(String str, String str2) {
        if (str != null) {
            InterfaceC732660Shp interfaceC732660ShpU0 = u0();
            if (str2 == null) {
                str2 = "";
            }
            List<BaseSticker> listLJLLI = interfaceC732660ShpU0.M6(str2).LJLLI();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLJLLI) {
                if (obj instanceof C733480Sj9) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (Intrinsics.areEqual(((C733480Sj9) next).L.LIZIZ.getStickerUuid(), str)) {
                    arrayList2.add(next);
                }
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                Ly((C733480Sj9) it2.next());
            }
        }
    }

    @Override // X.C0SZ4
    public final void Zn(C733480Sj9 sticker, boolean z) {
        BaseShortVideoContext baseShortVideoContext;
        EditReportModel editReportModel;
        IEditPageEventsDelegate iEditPageEventsDelegateJy;
        InterfaceC732900SiD editor;
        IEditPageEventsDelegate iEditPageEventsDelegateJy2;
        InterfaceC732900SiD editor2;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        PK0(sticker);
        Ly(sticker);
        if (!z) {
            if (sticker.LJJLI() == 5) {
                EditStickerAdaptApi editStickerAdaptApiT0 = t0();
                if (editStickerAdaptApiT0 != null && (iEditPageEventsDelegateJy2 = editStickerAdaptApiT0.jy()) != null && (editor2 = iEditPageEventsDelegateJy2.getEditor()) != null) {
                    editor2.LJJLIIIJL(sticker.j, ActionType.DELETE_SUB_TILE_STICKER.getNameId());
                }
            } else {
                EditStickerAdaptApi editStickerAdaptApiT02 = t0();
                if (editStickerAdaptApiT02 != null && (iEditPageEventsDelegateJy = editStickerAdaptApiT02.jy()) != null && (editor = iEditPageEventsDelegateJy.getEditor()) != null) {
                    editor.LJJLIIIJL(sticker.j, ActionType.DELETE_INFO_STICKER.getNameId());
                }
            }
        }
        this.o.setValue(sticker);
        if (sticker.L.LIZIZ.getInPixelTemplate() && (baseShortVideoContext = (BaseShortVideoContext) this.e.getValue(this, p[2])) != null && (editReportModel = baseShortVideoContext.getEditReportModel()) != null) {
            editReportModel.setTemplateModelStickerEdited(Boolean.TRUE);
        }
        EditStickerAdaptApi editStickerAdaptApiT03 = t0();
        if (editStickerAdaptApiT03 != null) {
            editStickerAdaptApiT03.onStickerEvent(sticker, sticker.j, EditStickerAdaptApi.StickerEventType.STICKER_REMOVE);
        }
    }

    @Override // X.C0SZ4
    public final void Ai1(FragmentActivity context, List models, List features) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(models, "models");
        Intrinsics.checkNotNullParameter(features, "features");
        Iterator it = models.iterator();
        while (it.hasNext()) {
            C0SFO c0sfo = (C0SFO) it.next();
            if (c0sfo.LIZIZ.getInfoStickerType() == 11) {
                lc0(context, c0sfo.LIZ, c0sfo.LIZIZ, features, "");
            } else if (c0sfo.LIZIZ.getInfoStickerType() == 0) {
                AV(0, context, c0sfo.LIZ, c0sfo.LIZIZ, "", features);
            }
        }
    }

    @Override // X.C0SZ4
    public final C733480Sj9 lc0(Context context, C733290Siq c733290Siq, InfoStickerBizModel bizModel, List<? extends BubbleItemType> features, String curPackUuid) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bizModel, "bizModel");
        Intrinsics.checkNotNullParameter(features, "features");
        Intrinsics.checkNotNullParameter(curPackUuid, "curPackUuid");
        C733480Sj9 c733480Sj9S0 = s0(11, context, c733290Siq, bizModel, curPackUuid, features);
        u0().M6(curPackUuid).LJIJ(c733480Sj9S0);
        c733480Sj9S0.g = x0().LJJIIZI();
        return c733480Sj9S0;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00e9 A[PHI: r19 r21
      0x00e9: PHI (r19v1 int) = (r19v0 int), (r19v2 int) binds: [B:25:0x00e6, B:20:0x009e] A[DONT_GENERATE, DONT_INLINE]
      0x00e9: PHI (r21v1 int) = (r21v0 int), (r21v2 int) binds: [B:25:0x00e6, B:20:0x009e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.C0SZ4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C733480Sj9 AV(int r49, androidx.fragment.app.FragmentActivity r50, X.C733290Siq r51, com.ss.android.ugc.tools.sticker.info.InfoStickerBizModel r52, java.lang.String r53, java.util.List r54) {
        /*
            Method dump skipped, instructions count: 352
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C733250Sim.AV(int, androidx.fragment.app.FragmentActivity, X.0Siq, com.ss.android.ugc.tools.sticker.info.InfoStickerBizModel, java.lang.String, java.util.List):X.0Sj9");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x01c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C733480Sj9 s0(int r57, android.content.Context r58, X.C733290Siq r59, com.ss.android.ugc.tools.sticker.info.InfoStickerBizModel r60, java.lang.String r61, java.util.List r62) {
        /*
            Method dump skipped, instructions count: 481
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C733250Sim.s0(int, android.content.Context, X.0Siq, com.ss.android.ugc.tools.sticker.info.InfoStickerBizModel, java.lang.String, java.util.List):X.0Sj9");
    }
}
