package X;

import com.bytedance.ies.nle.editor_jni.INLEPlayer;
import com.bytedance.ies.nle.editor_jni.NLEPlayerState;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.beauty.BeautyParams;
import com.ss.android.ugc.aweme.tools.infini.beauty.business.InfiniBeautyContext;
import com.ss.android.ugc.aweme.tools.infini.beauty.data.InfiniBeautySourceManager;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mDY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1391970mDY {
    public final InfiniBeautyContext LIZ;
    public final InfiniBeautySourceManager LIZIZ;
    public final InfiniWindowsPreviewApi LIZJ;

    public final INLEPlayer LIZLLL() {
        return this.LIZJ.r5().getEditor().LJIJJ.invoke().LJIIJ();
    }

    public final void LJ() {
        if (LIZLLL().state() == NLEPlayerState.PAUSED || LIZLLL().state() == NLEPlayerState.SEEKING) {
            LIZLLL().LLIL();
        }
    }

    public final void LIZIZ() {
        C698360RKt c698360RKtLIZ = this.LIZ.LIZ();
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) C1391630mD0.LIZLLL(c698360RKtLIZ)).iterator();
        while (it.hasNext()) {
            arrayList.addAll(LIZJ((C1391640mD1) it.next()));
        }
        LJFF(arrayList);
    }

    public final void LJII(List<C1391640mD1> beautyItemList) {
        Intrinsics.checkNotNullParameter(beautyItemList, "beautyItemList");
        ArrayList arrayList = new ArrayList();
        Iterator<C1391640mD1> it = beautyItemList.iterator();
        while (it.hasNext()) {
            arrayList.addAll(LIZJ(it.next()));
        }
        LJI(CollectionsKt__CollectionsKt.emptyList(), arrayList);
    }

    public final void LIZ(List<C1391640mD1> beautyItemList) {
        Intrinsics.checkNotNullParameter(beautyItemList, "beautyItemList");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (C1391640mD1 c1391640mD1 : beautyItemList) {
            C1391640mD1 c1391640mD12 = c1391640mD1;
            if (!c1391640mD12.LJIIJJI() && this.LIZIZ.LIZIZ(c1391640mD12)) {
                arrayList2.add(c1391640mD1);
            }
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList.addAll(LIZJ((C1391640mD1) it.next()));
        }
        LJFF(arrayList);
    }

    public final void LJFF(List<C700880RUl> list) {
        float fFloatValue;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList.addAll(this.LIZJ.r5().getEditor().LJ().LJJLIIIJJI());
        for (C700880RUl c700880RUl : list) {
            BeautyParams beautyParams = new BeautyParams();
            String str = c700880RUl.LJ;
            Float f = c700880RUl.LJFF;
            if (f != null) {
                fFloatValue = f.floatValue();
            } else {
                fFloatValue = 0.0f;
            }
            beautyParams.setTag(new C712260Rq1(str, fFloatValue, 0.0f));
            beautyParams.setResourcePath(c700880RUl.LIZ);
            beautyParams.setEffectId(c700880RUl.LIZJ);
            arrayList2.add(beautyParams);
        }
        this.LIZJ.r5().getEditor().LJ().LJJIJ(arrayList, arrayList2);
        LJ();
    }

    public final List<C700880RUl> LIZJ(C1391640mD1 c1391640mD1) {
        ArrayList arrayList = new ArrayList();
        if (!c1391640mD1.LJIIZILJ()) {
            InfiniBeautySourceManager infiniBeautySourceManager = this.LIZIZ;
            infiniBeautySourceManager.getClass();
            if (infiniBeautySourceManager.LIZJ().LJ(c1391640mD1) && c1391640mD1.LJIIJ()) {
                String str = "";
                if (c1391640mD1.LJIILJJIL()) {
                    String unzipPath = c1391640mD1.LIZ.getUnzipPath();
                    String extra = c1391640mD1.LIZ.getExtra();
                    if (extra != null) {
                        str = extra;
                    }
                    arrayList.add(new C700880RUl(unzipPath, str, c1391640mD1.LIZ.getEffectId(), c1391640mD1.LIZ.getResourceId()));
                } else {
                    List<C1392110mDm> listLIZ = c1391640mD1.LIZLLL.LIZ();
                    if (listLIZ != null) {
                        for (C1392110mDm c1392110mDm : listLIZ) {
                            float fLIZIZ = C1392210mDw.LIZIZ(c1392110mDm, c1391640mD1.LJ.LJII.LIZIZ);
                            String unzipPath2 = c1391640mD1.LIZ.getUnzipPath();
                            String extra2 = c1391640mD1.LIZ.getExtra();
                            if (extra2 == null) {
                                extra2 = "";
                            }
                            arrayList.add(new C700880RUl(unzipPath2, extra2, c1391640mD1.LIZ.getEffectId(), c1391640mD1.LIZ.getResourceId(), c1392110mDm.LJFF(), Float.valueOf(fLIZIZ / 100.0f)));
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    public final void LJI(List<C700880RUl> list, List<C700880RUl> list2) {
        float fFloatValue;
        float fFloatValue2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (C700880RUl c700880RUl : list) {
            BeautyParams beautyParams = new BeautyParams();
            String str = c700880RUl.LJ;
            Float f = c700880RUl.LJFF;
            if (f != null) {
                fFloatValue2 = f.floatValue();
            } else {
                fFloatValue2 = 0.0f;
            }
            beautyParams.setTag(new C712260Rq1(str, fFloatValue2, 0.0f));
            beautyParams.setResourcePath(c700880RUl.LIZ);
            beautyParams.setEffectId(c700880RUl.LIZJ);
            arrayList.add(beautyParams);
        }
        for (C700880RUl c700880RUl2 : list2) {
            BeautyParams beautyParams2 = new BeautyParams();
            String str2 = c700880RUl2.LJ;
            Float f2 = c700880RUl2.LJFF;
            if (f2 != null) {
                fFloatValue = f2.floatValue();
            } else {
                fFloatValue = 0.0f;
            }
            beautyParams2.setTag(new C712260Rq1(str2, fFloatValue, 0.0f));
            beautyParams2.setResourcePath(c700880RUl2.LIZ);
            beautyParams2.setEffectId(c700880RUl2.LIZJ);
            arrayList2.add(beautyParams2);
        }
        this.LIZJ.r5().getEditor().LJ().LJJIJ(arrayList, arrayList2);
        LJ();
    }

    public C1391970mDY(InfiniBeautyContext beautyContext, InfiniBeautySourceManager beautySourceManager, InfiniWindowsPreviewApi windowsPreviewApi) {
        Intrinsics.checkNotNullParameter(beautyContext, "beautyContext");
        Intrinsics.checkNotNullParameter(beautySourceManager, "beautySourceManager");
        Intrinsics.checkNotNullParameter(windowsPreviewApi, "windowsPreviewApi");
        this.LIZ = beautyContext;
        this.LIZIZ = beautySourceManager;
        this.LIZJ = windowsPreviewApi;
    }
}
