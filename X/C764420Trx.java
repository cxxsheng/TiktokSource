package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.editframe.InfiniEditFrameEventOptimize;
import com.ss.android.ugc.aweme.publish.EditorPerfOptSwitch;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewComponent;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS849S0100000_18;

/* renamed from: X.0Trx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C764420Trx implements InterfaceC764440Trz {
    public final /* synthetic */ InfiniWindowsPreviewComponent a;

    public final void LJFF() {
        InfiniWindowsPreviewComponent infiniWindowsPreviewComponent = this.a;
        if (infiniWindowsPreviewComponent.C1) {
            return;
        }
        infiniWindowsPreviewComponent.C1 = true;
        if (((Boolean) InfiniEditFrameEventOptimize.LIZ.getValue()).booleanValue()) {
            InfiniWindowsPreviewComponent infiniWindowsPreviewComponent2 = this.a;
            if (infiniWindowsPreviewComponent2.y1 < 1) {
                infiniWindowsPreviewComponent2.y1 = System.currentTimeMillis();
            }
            C0R9I.LIZIZ("[onTopNFrameRender] firstFrameEvent post");
            if (EditorPerfOptSwitch.LIZ().getEditPerfMobOpt()) {
                ThreadExtensionKt.LJFF(new ALambdaS849S0100000_18(this.a, 454));
            }
            C1395270mIs.LIZLLL(0L, new ALambdaS849S0100000_18(this.a, 455));
        }
        C0R9I.LIZIZ("[onTopNFrameRender] topNFrameRenderEvent post");
        this.a.u2.postValue(Long.valueOf(System.currentTimeMillis()));
    }

    public C764420Trx(InfiniWindowsPreviewComponent infiniWindowsPreviewComponent) {
        this.a = infiniWindowsPreviewComponent;
    }

    public final void LIZ(float f) {
        C0T5S c0t5sLIZ;
        MutableLiveData<C0T5S> mutableLiveData = this.a.v2;
        C0T5S value = mutableLiveData.getValue();
        if (value != null) {
            c0t5sLIZ = C0T5S.LIZ(value, f, 0, 0, 0.0f, 14);
        } else {
            c0t5sLIZ = null;
        }
        mutableLiveData.postValue(c0t5sLIZ);
    }

    public final void LIZIZ(int i) {
        C0T5S c0t5sLIZ;
        MutableLiveData<C0T5S> mutableLiveData = this.a.v2;
        C0T5S value = mutableLiveData.getValue();
        if (value != null) {
            c0t5sLIZ = C0T5S.LIZ(value, 0.0f, i, 0, 0.0f, 13);
        } else {
            c0t5sLIZ = null;
        }
        mutableLiveData.postValue(c0t5sLIZ);
    }

    public final void LIZJ(float f) {
        C0T5S c0t5sLIZ;
        MutableLiveData<C0T5S> mutableLiveData = this.a.v2;
        C0T5S value = mutableLiveData.getValue();
        if (value != null) {
            c0t5sLIZ = C0T5S.LIZ(value, 0.0f, 0, 0, f, 7);
        } else {
            c0t5sLIZ = null;
        }
        mutableLiveData.postValue(c0t5sLIZ);
    }

    public final void LIZLLL(int i) {
        C0T5S c0t5sLIZ;
        MutableLiveData<C0T5S> mutableLiveData = this.a.v2;
        C0T5S value = mutableLiveData.getValue();
        if (value != null) {
            c0t5sLIZ = C0T5S.LIZ(value, 0.0f, 0, i, 0.0f, 11);
        } else {
            c0t5sLIZ = null;
        }
        mutableLiveData.postValue(c0t5sLIZ);
    }

    public final void LJ(String str) {
        if (str == null) {
            return;
        }
        try {
            this.a.x2.postValue(GsonUtil.fromJson(str, C0U07.class));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.co.wi.inf143", "oreffp", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCommon
    public final void LLIIIL(int i, long j, float f, String str) {
        if (i != 4122) {
            if (i != 4373) {
                if (i != 4416) {
                    switch (i) {
                        case 4162:
                            LIZJ(f);
                            break;
                        case 4163:
                            LIZIZ((int) f);
                            break;
                        case 4164:
                            LIZLLL((int) f);
                            break;
                    }
                    return;
                }
                LJFF();
                return;
            }
            LJ(str);
            return;
        }
        LIZ(f);
    }
}
