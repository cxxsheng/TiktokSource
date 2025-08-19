package X;

import com.bytedance.creationkit.jni.NPApplyTarget;
import com.bytedance.creationkit.jni.NPError;
import com.bytedance.creationkit.jni.NPGenericTemplateApplyCallback;
import com.bytedance.creationkit.jni.TrackChangeInfo;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.template.Status;
import com.ss.android.ugc.aweme.sticker.template.TaskStatus;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.AppGenericTemplateService;
import java.util.ArrayList;
import kotlin.jvm.internal.ALambdaS311S0300000_37;
import kotlin.jvm.internal.ALambdaS562S0200000_37;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ytF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1879100ytF extends AbstractC1879070ytC {
    public final C1879060ytB LIZ;
    public final InterfaceC1879140ytJ LIZIZ;

    @Override // X.AbstractC1879070ytC
    public final C1879060ytB LIZIZ() {
        return this.LIZ;
    }

    @Override // X.AbstractC1879070ytC
    public final void LIZLLL() {
        TaskStatus taskStatus;
        String template_id;
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS562S0200000_37(this.LIZ.LIZIZ, this, 114));
        C2268221DjV.LIZ().LJJJLZIJ();
        AppGenericTemplateService appGenericTemplateService = AppGenericTemplateService.LIZ;
        C1879060ytB c1879060ytB = this.LIZ;
        appGenericTemplateService.LIZ(c1879060ytB.LIZIZ, c1879060ytB.LIZJ, new NPGenericTemplateApplyCallback() { // from class: X.0ytH
            @Override // com.bytedance.creationkit.jni.NPGenericTemplateApplyCallback
            public final void onDiffCompletion(ArrayList<TrackChangeInfo> arrayList) {
                InterfaceC1879140ytJ interfaceC1879140ytJ = this.LIZ.LIZIZ;
                if (interfaceC1879140ytJ != null) {
                    interfaceC1879140ytJ.LIZ(arrayList);
                }
            }

            @Override // com.bytedance.creationkit.jni.NPGenericTemplateApplyCallback
            public final void onFailure(NPError nPError) {
                InterfaceC1879140ytJ interfaceC1879140ytJ = this.LIZ.LIZIZ;
                if (interfaceC1879140ytJ != null) {
                    interfaceC1879140ytJ.LIZLLL(nPError);
                }
            }

            @Override // com.bytedance.creationkit.jni.NPGenericTemplateApplyCallback
            public final void onProgress(float f) {
                InterfaceC1879140ytJ interfaceC1879140ytJ = this.LIZ.LIZIZ;
                if (interfaceC1879140ytJ != null) {
                    interfaceC1879140ytJ.onProgress(f);
                }
            }

            @Override // com.bytedance.creationkit.jni.NPGenericTemplateApplyCallback
            public final void onSuccess(NPApplyTarget nPApplyTarget, ArrayList<TrackChangeInfo> arrayList) {
                InterfaceC1879140ytJ interfaceC1879140ytJ = this.LIZ.LIZIZ;
                if (interfaceC1879140ytJ != null) {
                    interfaceC1879140ytJ.LJ(nPApplyTarget, arrayList);
                }
            }
        }, this.LIZ.LJIIIIZZ);
        Status status = Status.APPLY_SUCCESS;
        GenericTemplate genericTemplate = this.LIZ.LIZIZ;
        if (genericTemplate.getTask() != null) {
            TaskStatus task = genericTemplate.getTask();
            Intrinsics.checkNotNull(task);
            taskStatus = TaskStatus.LIZ(task, 0L, false, status, false, false, null, 0L, false, null, 32759);
        } else {
            CKGenericTemplateModel genericTemplateModel = genericTemplate.getGenericTemplateModel();
            if (genericTemplateModel != null) {
                template_id = genericTemplateModel.getTemplate_id();
            } else {
                template_id = null;
            }
            taskStatus = new TaskStatus(0L, template_id, false, status, false, true, null, 0L, true, null, false, false, false, false, 0);
        }
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS311S0300000_37(new C1879150ytK(taskStatus, null, null), this.LIZ.LIZIZ, this, 39));
    }

    public C1879100ytF(C1879060ytB params, InterfaceC1879140ytJ interfaceC1879140ytJ) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = params;
        this.LIZIZ = interfaceC1879140ytJ;
    }

    @Override // X.AbstractC1879070ytC
    public final ArrayList<TrackChangeInfo> LJ(GenericTemplate genericTemplate, GenericTemplate genericTemplate2) {
        TaskStatus taskStatus;
        String template_id;
        GenericTemplate genericTemplate3 = genericTemplate;
        C2268221DjV.LIZ().LJJJLZIJ();
        AppGenericTemplateService appGenericTemplateService = AppGenericTemplateService.LIZ;
        if (genericTemplate3 == null) {
            genericTemplate3 = this.LIZ.LIZIZ;
        }
        ArrayList<TrackChangeInfo> arrayListLJIIJ = appGenericTemplateService.LJIIJ(genericTemplate3, genericTemplate2, this.LIZ.LIZJ);
        Status status = Status.REMOVE_SUCCESS;
        GenericTemplate genericTemplate4 = this.LIZ.LIZIZ;
        if (genericTemplate4.getTask() != null) {
            TaskStatus task = genericTemplate4.getTask();
            Intrinsics.checkNotNull(task);
            taskStatus = TaskStatus.LIZ(task, 0L, false, status, false, false, null, 0L, false, null, 32759);
        } else {
            CKGenericTemplateModel genericTemplateModel = genericTemplate4.getGenericTemplateModel();
            if (genericTemplateModel != null) {
                template_id = genericTemplateModel.getTemplate_id();
            } else {
                template_id = null;
            }
            taskStatus = new TaskStatus(0L, template_id, false, status, false, true, null, 0L, true, null, false, false, false, false, 0);
        }
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS311S0300000_37(new C1879250ytU(taskStatus), this.LIZ.LIZIZ, this, 39));
        return arrayListLJIIJ;
    }
}
