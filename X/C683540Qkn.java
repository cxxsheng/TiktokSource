package X;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import androidx.collection.RenamedArrayMap;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.scan.permission.RecordPermissionMob;
import com.ss.android.ugc.aweme.shortvideo.scan.permission.ScanRecordPermissionStatus;
import com.ss.android.ugc.aweme.shortvideo.scan.record.ScanRecordRootScene;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS10S3100000_16;
import kotlin.jvm.internal.ALambdaS141S1100000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qkn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C683540Qkn extends LogicComponent<InterfaceC683530Qkm> implements InterfaceC680210QfQ, InterfaceC683530Qkm {
    public final ObjectContainer a;
    public final AbstractC2274651Dts b;
    public final int c;
    public C692910Qzu d;
    public InterfaceC428000Gjb e;
    public final MutableLiveData<ScanRecordPermissionStatus> f;
    public final MutableLiveData g;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC683530Qkm
    public final MutableLiveData L50() {
        return this.g;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC683530Qkm
    public final boolean BK() {
        InterfaceC428000Gjb interfaceC428000Gjb = this.e;
        if (interfaceC428000Gjb != null) {
            return interfaceC428000Gjb.isShowing();
        }
        return false;
    }

    @Override // X.InterfaceC683530Qkm
    public final void JE() {
        C692910Qzu c692910Qzu = this.d;
        if (c692910Qzu != null && this.b.isAdded(c692910Qzu)) {
            AbstractC2274651Dts abstractC2274651Dts = this.b;
            C692910Qzu c692910Qzu2 = this.d;
            if (c692910Qzu2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(Scene.SCENE_SERVICE);
                c692910Qzu2 = null;
            }
            abstractC2274651Dts.hide(c692910Qzu2);
        }
        this.f.setValue(ScanRecordPermissionStatus.ALL_GRANTED);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        Lazy lazy = RecordPermissionMob.LIZ;
        Activity context = C2274291DtI.LJ(this);
        Intrinsics.checkNotNullParameter(context, "context");
        CreativeMonitorExperiment.LJII("layer_permission_page", new ALambdaS10S3100000_16("enter_scan", context, null, ProfileManager.VERSION, 1));
        this.e = null;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
        Lazy lazy = RecordPermissionMob.LIZ;
        Context context = C2274291DtI.LJFF(this);
        C684050Qlc.LIZ.getClass();
        String enterFrom = C684050Qlc.LIZIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        CreativeMonitorExperiment.LJII("tool_performance_permission_status", new ALambdaS141S1100000_16(context, enterFrom, 33));
        if (s0().LIZIZ) {
            JE();
        }
    }

    public final C683240QkJ s0() {
        RenamedArrayMap renamedArrayMap = new RenamedArrayMap();
        boolean zLJ = CreativePermissionManager.LJ(39, C2274291DtI.LJ(this));
        renamedArrayMap.put("android.permission.CAMERA", Boolean.valueOf(zLJ));
        boolean z = true;
        if (!zLJ) {
            z = false;
        }
        return new C683240QkJ(renamedArrayMap, z);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        super.onCreate();
        if (!s0().LIZIZ) {
            if (this.d == null) {
                this.d = new C692910Qzu(this.a, this.f);
            }
            AbstractC2274651Dts abstractC2274651Dts = this.b;
            C692910Qzu c692910Qzu = this.d;
            C692910Qzu c692910Qzu2 = null;
            if (c692910Qzu == null) {
                Intrinsics.throwUninitializedPropertyAccessException(Scene.SCENE_SERVICE);
                c692910Qzu = null;
            }
            if (!abstractC2274651Dts.isAdded(c692910Qzu)) {
                AbstractC2274651Dts abstractC2274651Dts2 = this.b;
                int i = this.c;
                C692910Qzu c692910Qzu3 = this.d;
                if (c692910Qzu3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(Scene.SCENE_SERVICE);
                    c692910Qzu3 = null;
                }
                abstractC2274651Dts2.add(i, c692910Qzu3, "ScanPermission");
            }
            AbstractC2274651Dts abstractC2274651Dts3 = this.b;
            C692910Qzu c692910Qzu4 = this.d;
            if (c692910Qzu4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(Scene.SCENE_SERVICE);
            } else {
                c692910Qzu2 = c692910Qzu4;
            }
            abstractC2274651Dts3.show(c692910Qzu2);
        }
        Lazy lazy = RecordPermissionMob.LIZ;
        Context context = C2274291DtI.LJFF(this);
        C684050Qlc.LIZ.getClass();
        String enterFrom = C684050Qlc.LIZIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        CreativeMonitorExperiment.LJII("tool_performance_permission_status", new ALambdaS141S1100000_16(context, enterFrom, 33));
    }

    public C683540Qkn(ObjectContainer diContainer, ScanRecordRootScene parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.a = diContainer;
        this.b = parentScene;
        this.c = R.id.vo7;
        MutableLiveData<ScanRecordPermissionStatus> mutableLiveData = new MutableLiveData<>();
        this.f = mutableLiveData;
        this.g = mutableLiveData;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0211  */
    @Override // X.InterfaceC683530Qkm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void ib(java.lang.String r19, java.util.List r20) {
        /*
            Method dump skipped, instructions count: 546
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C683540Qkn.ib(java.lang.String, java.util.List):void");
    }
}
