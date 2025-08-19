package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.ml.llm.service.SmartClientLLMServiceImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ugc.android.clientai.lang.forward.ByteLangDeviceExecution;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13JI, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13JI implements Runnable {
    public CallbackRunnable _d_p;
    public final SmartInputData a;
    public final InterfaceC200001137c b;
    public final boolean c;
    public final long d;
    public boolean e;
    public boolean f;
    public boolean g;
    public ByteLangDeviceExecution h;
    public final long i;
    public final /* synthetic */ SmartClientLLMServiceImpl j;

    public final boolean LIZ() {
        if (!this.e && !this.f) {
            return false;
        }
        return true;
    }

    public final void LIZLLL() {
        ByteLangDeviceExecution byteLangDeviceExecution;
        if (!this.f && !this.e) {
            this.e = true;
            if (this.g && (byteLangDeviceExecution = this.h) != null) {
                byteLangDeviceExecution.LIZIZ().stopGen();
            }
            if (!this.f) {
                this.b.onResult(null);
            }
            this.f = true;
            C13JH c13jh = this.j.o;
            c13jh.getClass();
            C20011913Bq.LIZ(new C13JL(c13jh));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:179:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0497  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0017  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 1185
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C13JI.run():void");
    }

    public final boolean LIZIZ(String scene) {
        String string;
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (LIZ()) {
            return false;
        }
        Object objLIZ = this.a.LIZ("scene_model");
        if (objLIZ != null) {
            string = objLIZ.toString();
        } else {
            string = null;
        }
        return TextUtils.equals(string, scene);
    }

    public final boolean LIZJ(String scene, String groupName) {
        String string;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        if (LIZ()) {
            return false;
        }
        Object objLIZ = this.a.LIZ("scene_model");
        String string2 = null;
        if (objLIZ != null) {
            string = objLIZ.toString();
        } else {
            string = null;
        }
        Object objLIZ2 = this.a.LIZ("task_group_name");
        if (objLIZ2 != null) {
            string2 = objLIZ2.toString();
        }
        if (!TextUtils.equals(string, scene) || !TextUtils.equals(string2, groupName)) {
            return false;
        }
        return true;
    }

    public C13JI(SmartClientLLMServiceImpl smartClientLLMServiceImpl, SmartInputData extInputs, InterfaceC200001137c callback, boolean z, long j) {
        Intrinsics.checkNotNullParameter(extInputs, "extInputs");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.j = smartClientLLMServiceImpl;
        this.a = extInputs;
        this.b = callback;
        this.c = z;
        this.d = j;
        this.i = System.currentTimeMillis();
    }
}
