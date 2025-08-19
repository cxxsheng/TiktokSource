package Y;

import X.C1884880z2Z;
import X.C20670515no;
import X.C20715015uz;
import X.C2222091BrI;
import X.InterfaceC1900860zSL;
import X.RunnableC1901080zSh;
import android.graphics.Bitmap;
import android.view.View;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.android.ug.UGPermissionsCert;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.common.internal.Preconditions;
import com.ss.android.agilelogger.ALog;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.upload.UploadFileTask;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public class AContinuationS682S0100000_37 implements Continuation {
    public final int $t;
    public Object l0;

    @Override // bolts.Continuation
    public /* bridge */ /* synthetic */ Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(task);
            case 1:
                return then$1(this, task);
            case 2:
                return then$2(this, task);
            case 3:
                return then$3(this, task);
            default:
                return null;
        }
    }

    public Void then$0(Task<Boolean> task) {
        boolean z;
        C1884880z2Z c1884880z2Z = (C1884880z2Z) this.l0;
        if (!task.isCancelled() && !task.isFaulted() && task.getResult().booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        c1884880z2Z.getClass();
        Preconditions.checkNotNull(boolValueOf);
        c1884880z2Z.LIZLLL(boolValueOf, true);
        return null;
    }

    public AContinuationS682S0100000_37(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object then$3(AContinuationS682S0100000_37 aContinuationS682S0100000_37, Task task) {
        if (task == null || !((Boolean) task.getResult()).booleanValue()) {
            C2222091BrI c2222091BrI = (C2222091BrI) aContinuationS682S0100000_37.l0;
            c2222091BrI.getClass();
            Worker.postMain(new RunnableC1901080zSh(c2222091BrI));
            ALog.i("LiveWallPaperHelper", "copyVideoThumbnail fail, copy video thumbnail fail");
            C20715015uz.LJIIIIZZ(1, "copy video thumbnail fail");
            return null;
        }
        return null;
    }

    public static final Object then$1(AContinuationS682S0100000_37 aContinuationS682S0100000_37, Task task) {
        View view = (View) aContinuationS682S0100000_37.l0;
        Bitmap bitmap = (Bitmap) task.getResult();
        String str = null;
        if (bitmap != null) {
            C20670515no.LIZIZ("saveViewSnapshotAsFile, saveBitmap");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(UGFileUtilsKt.getStorageDir("/share/orange", true));
            sb.append("/");
            sb.append(view.hashCode());
            sb.append("_");
            sb.append(System.currentTimeMillis());
            sb.append(".png");
            String strRelease = StringBuilderCache.release(sb);
            if (UGFileUtilsKt.saveBitmap(bitmap, strRelease, UGPermissionsCert.LIZ.getProviderQrcodeCert())) {
                str = strRelease;
            }
            if (!bitmap.isRecycled()) {
                bitmap.recycle();
            }
            return str;
        }
        C20670515no.LIZIZ("saveViewSnapshotAsFile, saveBitmap skip");
        return null;
    }

    public static final Object then$2(AContinuationS682S0100000_37 aContinuationS682S0100000_37, Task task) {
        String str;
        if (task.isCompleted() && task.getResult() != null && (str = ((UploadFileTask) task.getResult()).e) != null && str.length() != 0) {
            InterfaceC1900860zSL interfaceC1900860zSL = (InterfaceC1900860zSL) aContinuationS682S0100000_37.l0;
            if (interfaceC1900860zSL != null) {
                String str2 = ((UploadFileTask) task.getResult()).e;
                Intrinsics.checkNotNull(str2);
                interfaceC1900860zSL.onSuccess(str2);
                return Unit.INSTANCE;
            }
            return null;
        }
        InterfaceC1900860zSL interfaceC1900860zSL2 = (InterfaceC1900860zSL) aContinuationS682S0100000_37.l0;
        if (interfaceC1900860zSL2 != null) {
            interfaceC1900860zSL2.LIZ(task.getError());
            return Unit.INSTANCE;
        }
        return null;
    }
}
