package X;

import android.app.Activity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLECommit;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords;
import com.ss.android.ugc.aweme.tools.infini.core.undo.UndoRedoApi;
import com.ss.android.ugc.aweme.tools.infini.subtitle.work.InfiniSubtitleDataComponent;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0S4a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C719490S4a implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680160QfL f;
    public NLECommit g;
    public NLECommit h;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final EditStickerAdaptApi LIZLLL() {
        return (EditStickerAdaptApi) this.b.getValue(this, i[0]);
    }

    public final InfiniSubtitleDataComponent LJ() {
        return (InfiniSubtitleDataComponent) this.c.getValue(this, i[1]);
    }

    public final C719530S4e LJFF() {
        return (C719530S4e) this.d.getValue(this, i[2]);
    }

    public final void LJIIJ() {
        try {
            InterfaceC732920SiF infoStickerEditApi = LIZLLL().hf0().getInfoStickerEditApi();
            if (infoStickerEditApi != null) {
                infoStickerEditApi.rH(null);
            }
        } catch (ConcurrentModificationException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.sub9.wor19.inf164", "remsub2", "java/util/ConcurrentModificationException", ProfileManager.VERSION);
            CreativeMonitorExperiment.LIZLLL(e, 2, null);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C719490S4a.class, "editStickerApiV2", "getEditStickerApiV2()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C719490S4a.class, "infiniSubtitleDataApi", "getInfiniSubtitleDataApi()Lcom/ss/android/ugc/aweme/tools/infini/subtitle/work/InfiniSubtitleDataComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C719490S4a.class, "subtitleEditor", "getSubtitleEditor()Lcom/ss/android/ugc/aweme/tools/infini/subtitle/work/SubtitleEditor;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C719490S4a.class, "advanceApi", "getAdvanceApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/InfiniAdvanceEditorApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C719490S4a.class, "activity", "getActivity()Landroid/app/Activity;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(C719490S4a.class, "undoApi", "getUndoApi()Lcom/ss/android/ugc/aweme/tools/infini/core/undo/UndoRedoApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        i = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    public final void LIZJ() {
        this.h = LJ().x0().getEditor().LIZ.LJII().LIZLLL();
        LJ().x0().getEditor().LIZ.LJFF();
        this.g = LJ().x0().getEditor().LIZ.LJII().LIZLLL();
    }

    public final void LJI() {
        if (this.g == null) {
            return;
        }
        InterfaceC741680SwN interfaceC741680SwNX0 = LJ().x0();
        NLEModel nLEModelLJJJJ = NLEModel.LJJJJ(interfaceC741680SwNX0.getEditor().LIZ.LJIIIZ().getStage());
        NLEEditor nLEEditor = interfaceC741680SwNX0.getEditor().LIZ;
        NLECommit nLECommit = this.g;
        Intrinsics.checkNotNull(nLECommit);
        nLEEditor.LJIIJ(nLECommit.getUUID());
        NLEModel nLEModelLJJJJ2 = NLEModel.LJJJJ(interfaceC741680SwNX0.getEditor().LIZ.LJIIIZ().getStage());
        UndoRedoApi undoRedoApi = (UndoRedoApi) this.f.getValue(this, i[5]);
        if (undoRedoApi != null) {
            Intrinsics.checkNotNull(nLEModelLJJJJ);
            Intrinsics.checkNotNull(nLEModelLJJJJ2);
            undoRedoApi.Ew(nLEModelLJJJJ, nLEModelLJJJJ2);
        }
        this.g = null;
    }

    public final void LJIIIIZZ() {
        Object next;
        InfoStickerModel infoStickerModelT0 = LJ().t0();
        int iLIZIZ = LJFF().LIZIZ();
        List<StickerItemModel> listS0 = LJ().s0();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listS0) {
            if (((StickerItemModel) obj).isSubtitle()) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            StickerItemModel stickerItemModel = (StickerItemModel) it.next();
            C719530S4e c719530S4eLJFF = LJFF();
            String uuid = stickerItemModel.uuid;
            Intrinsics.checkNotNullExpressionValue(uuid, "uuid");
            c719530S4eLJFF.LIZ(uuid);
        }
        List<StickerItemModel> listS02 = LJ().s0();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listS02) {
            if (((StickerItemModel) obj2).isSubtitle()) {
                arrayList2.add(obj2);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (true) {
            if (it2.hasNext()) {
                next = it2.next();
                StickerItemModel stickerItemModel2 = (StickerItemModel) next;
                if (stickerItemModel2.startTime <= iLIZIZ && iLIZIZ <= stickerItemModel2.endTime) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        StickerItemModel stickerItemModel3 = (StickerItemModel) next;
        if (stickerItemModel3 != null) {
            InterfaceC732920SiF infoStickerEditApi = LIZLLL().hf0().getInfoStickerEditApi();
            if (infoStickerEditApi != null) {
                String uuid2 = LJ().x0().getData().getUuid();
                String str = stickerItemModel3.uuid;
                int i2 = infoStickerModelT0.mColor;
                int i3 = infoStickerModelT0.mBgMode;
                int i4 = infoStickerModelT0.mAlign;
                String str2 = infoStickerModelT0.mFontType;
                infoStickerEditApi.Qg0(uuid2, new C0S4N(128, Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), str, infoStickerModelT0.mFontId, str2, infoStickerModelT0.mFontPath));
            }
            LJFF().LJII();
        }
    }

    public C719490S4a(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, EditStickerAdaptApi.class);
        this.c = C680170QfM.LIZ(diContainer, InfiniSubtitleDataComponent.class);
        this.d = C680170QfM.LIZ(diContainer, C719530S4e.class);
        C680170QfM.LIZIZ(diContainer, C0SPH.class);
        this.e = C680170QfM.LIZ(diContainer, Activity.class);
        this.f = C680170QfM.LIZIZ(diContainer, UndoRedoApi.class);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0143  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords r18) {
        /*
            Method dump skipped, instructions count: 474
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C719490S4a.LJIIIZ(com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords):void");
    }

    public final void LIZ(Activity activity, List<UtteranceWithWords> list) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(list, "list");
        ConcurrentHashMap<String, StickerItemModel> concurrentHashMap = C716340Rwb.LIZIZ;
        concurrentHashMap.clear();
        LIZIZ(list, 1.0f, -1.0f);
        LJFF().LJII();
        InfiniSubtitleDataComponent infiniSubtitleDataComponentLJ = LJ();
        if (infiniSubtitleDataComponentLJ.f == null) {
            Intrinsics.throwUninitializedPropertyAccessException("infoStickerModel");
        }
        InfoStickerModel infoStickerModel = infiniSubtitleDataComponentLJ.f;
        if (infoStickerModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("infoStickerModel");
            infoStickerModel = null;
        }
        if (infoStickerModel.hasSubtitle()) {
            int iLJIIJJI = LJ().x0().getEditor().LJIILJJIL().LIZ().LJIIJJI(new C727830Sa2(new WeakReference(activity), LJ().t0(), concurrentHashMap), false);
            C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setInfoStickerBufferCallback ret=");
            sb.append(iLJIIJJI);
            C1G59.LIZJ(c1776250wDM, StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00e1, code lost:
    
        r5.add(r6);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(java.util.List<com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords> r13, java.util.List<java.lang.String> r14) {
        /*
            Method dump skipped, instructions count: 415
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C719490S4a.LJII(java.util.List, java.util.List):void");
    }

    public final void LIZIZ(List<UtteranceWithWords> list, float f, float f2) {
        List<StickerItemModel> listJt;
        Intrinsics.checkNotNullParameter(list, "list");
        InterfaceC732920SiF infoStickerEditApi = LIZLLL().hf0().getInfoStickerEditApi();
        if (infoStickerEditApi != null && (listJt = infoStickerEditApi.Jt(f2, null, list)) != null) {
            for (StickerItemModel stickerItemModel : listJt) {
                LJ().t0().addSticker(stickerItemModel);
                C716340Rwb.LIZIZ.put(stickerItemModel.uuid, stickerItemModel);
            }
        }
    }
}
