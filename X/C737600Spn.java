package X;

import android.content.Context;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractTrackPage;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.NormalTrackTimeStamp;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate;
import com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.List;
import kotlin.Lazy;
import kotlin.Triple;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0Spn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C737600Spn extends LogicComponent<InterfaceC737590Spm> implements InterfaceC737590Spm, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final Lazy d;
    public final Lazy e;
    public final C680150QfK f;
    public final C737600Spn g;
    public final String h;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.g;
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

    public final IEditPageEventsDelegate jy() {
        return (IEditPageEventsDelegate) this.b.getValue(this, i[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C737600Spn.class, "eventsDelegate", "getEventsDelegate()Lcom/ss/android/ugc/aweme/sticker/delegate/IEditPageEventsDelegate;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C737600Spn.class, "editData", "getEditData()Lcom/ss/android/ugc/aweme/sticker/delegate/IEditDataDelegate;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C737600Spn.class, "previewApiDelegate", "getPreviewApiDelegate()Lcom/ss/android/ugc/aweme/sticker/delegate/IPreviewApiDelegate;", 0);
        Reflection.property1(propertyReference1Impl3);
        i = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x007e  */
    @Override // X.InterfaceC737590Spm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJJJJLIIL() {
        /*
            r8 = this;
            java.lang.String r6 = "project"
            com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate r0 = r8.jy()
            com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate r0 = r0.LIZLLL()
            com.ss.android.ugc.aweme.comment.model.CommentVideoModel r4 = r0.getCommentVideoModel()
            if (r4 != 0) goto L11
            return
        L11:
            int r1 = r4.getReplyAwemeVersion()
            r0 = 2
            if (r1 != r0) goto L19
            return
        L19:
            int r1 = r4.getType()
            r0 = 5
            if (r1 != r0) goto L21
            return
        L21:
            com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate r0 = r8.jy()
            com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate r0 = r0.LIZLLL()
            X.0SpP r0 = r0.LJZ()
            com.ss.android.ugc.aweme.shortvideo.infini.infini.sticker.InfiniProjectStickerData r0 = r0.LJIIL()
            r7 = 0
            if (r0 == 0) goto L38
            com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct r7 = r0.getReplyStickerStruct()
        L38:
            com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate r0 = r8.jy()
            com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate r0 = r0.LIZLLL()
            X.0SpP r0 = r0.LJZ()
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackStickerData r0 = r0.LIZLLL(r6)
            if (r0 == 0) goto L7e
            com.ss.android.ugc.aweme.sticker.model.InteractStickerData r0 = r0.getInteractStickerData()
            if (r0 == 0) goto L7e
            java.util.List r0 = r0.getPluginStickerStructs()
            if (r0 == 0) goto L7e
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r3 = r0.iterator()
        L5f:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L9f
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct r0 = (com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct) r0
            int r1 = r0.getType()
            int r0 = X.C739670St8.LIZ(r4)
            int r0 = X.C737390SpS.LIZIZ(r0)
            if (r1 != r0) goto L5f
            r5.add(r2)
            goto L5f
        L7e:
            if (r7 != 0) goto Laf
            android.app.Activity r3 = X.C2274291DtI.LJ(r8)
            boolean r0 = r4.getDeleted()
            if (r0 != 0) goto Lae
            kotlin.Lazy r0 = r8.d
            java.lang.Object r2 = r0.getValue()
            X.0Spl r2 = (X.InterfaceC737580Spl) r2
            if (r2 == 0) goto Lae
            kotlin.jvm.internal.ALambdaS901S0100000_17 r1 = new kotlin.jvm.internal.ALambdaS901S0100000_17
            r0 = 939(0x3ab, float:1.316E-42)
            r1.<init>(r8, r0)
            r2.pd0(r3, r4, r1)
            return
        L9f:
            boolean r0 = r5.isEmpty()
            if (r0 != 0) goto L7e
            if (r7 != 0) goto Laf
            android.app.Activity r0 = X.C2274291DtI.LJ(r8)
            r8.s0(r0, r6, r5)
        Lae:
            return
        Laf:
            java.util.List r1 = kotlin.collections.CollectionsKt.listOf(r7)
            android.app.Activity r0 = X.C2274291DtI.LJ(r8)
            r8.s0(r0, r6, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C737600Spn.LLJJJJLIIL():void");
    }

    public C737600Spn(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, IEditPageEventsDelegate.class);
        this.c = C680170QfM.LIZ(diContainer, IEditDataDelegate.class);
        this.d = GamoraAlsExtKt.LIZIZ(this, InterfaceC737580Spl.class);
        this.e = GamoraAlsExtKt.LIZ(this, EditStickerAdaptApi.class);
        this.f = C680170QfM.LIZ(diContainer, IPreviewApiDelegate.class);
        this.g = this;
        this.h = "ReplyStickerRestoreComponent";
    }

    @Override // X.InterfaceC737590Spm
    public final void LJIIZILJ(Context context) {
        InterfaceC737580Spl interfaceC737580Spl;
        Intrinsics.checkNotNullParameter(context, "context");
        CommentVideoModel commentVideoModel = jy().LIZLLL().getCommentVideoModel();
        if (commentVideoModel == null || commentVideoModel.getReplyAwemeVersion() == 2 || commentVideoModel.getType() == 5) {
            return;
        }
        List<InteractStickerStruct> listLJIIJJI = C0TMS.LJIIJJI(jy().LIZLLL().mo829if(), C737390SpS.LIZIZ(C739670St8.LIZ(commentVideoModel)), InteractTrackPage.TRACK_PAGE_EDIT);
        boolean z = true;
        if (listLJIIJJI != null && !listLJIIJJI.isEmpty()) {
            C680150QfK c680150QfK = this.c;
            KProperty<?>[] kPropertyArr = i;
            if (((IEditDataDelegate) c680150QfK.getValue(this, kPropertyArr[1])).getShortVideoContext().getEditContextModel().getEnableOptimizedRatioMask() != 1) {
                z = false;
            }
            Triple<Integer, Integer, int[]> previewInfo = ((IPreviewApiDelegate) this.f.getValue(this, kPropertyArr[2])).getPreviewInfo();
            previewInfo.getFirst().intValue();
            previewInfo.getSecond().intValue();
            NormalTrackTimeStamp normalTrackTimeStampLJFF = C0TMS.LJFF(listLJIIJJI.get(0), z);
            InterfaceC737580Spl interfaceC737580Spl2 = (InterfaceC737580Spl) this.d.getValue();
            if (interfaceC737580Spl2 != null) {
                interfaceC737580Spl2.pd0(context, commentVideoModel, new ALambdaS490S0200000_17(normalTrackTimeStampLJFF, this, 469));
                return;
            }
            return;
        }
        if (commentVideoModel.getDeleted() || (interfaceC737580Spl = (InterfaceC737580Spl) this.d.getValue()) == null) {
            return;
        }
        interfaceC737580Spl.pd0(context, commentVideoModel, new ALambdaS901S0100000_17(this, 939));
    }

    public final void s0(Context context, String str, List list) {
        CommentVideoModel commentVideoModel;
        boolean z = true;
        if (list == null || list.isEmpty() || (commentVideoModel = jy().LIZLLL().getCommentVideoModel()) == null) {
            return;
        }
        C680150QfK c680150QfK = this.c;
        KProperty<?>[] kPropertyArr = i;
        if (((IEditDataDelegate) c680150QfK.getValue(this, kPropertyArr[1])).getShortVideoContext().getEditContextModel().getEnableOptimizedRatioMask() != 1) {
            z = false;
        }
        Triple<Integer, Integer, int[]> previewInfo = ((IPreviewApiDelegate) this.f.getValue(this, kPropertyArr[2])).getPreviewInfo();
        previewInfo.getFirst().intValue();
        previewInfo.getSecond().intValue();
        NormalTrackTimeStamp normalTrackTimeStampLJFF = C0TMS.LJFF((InteractStickerStruct) list.get(0), z);
        InterfaceC737580Spl interfaceC737580Spl = (InterfaceC737580Spl) this.d.getValue();
        if (interfaceC737580Spl != null) {
            interfaceC737580Spl.pd0(context, commentVideoModel, new ALambdaS901S0100000_17(normalTrackTimeStampLJFF, 940));
        }
    }
}
