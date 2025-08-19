package X;

import com.GlobalProxyLancet;
import com.bytedance.classroom.hostapi.foundation.IHostApp;
import com.bytedance.classroom.hostapi.foundation.base.IBaseHostApp;
import java.io.File;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0WxQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C844250WxQ {
    public static final File LIZ;

    static {
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(((IBaseHostApp) C0X0O.LIZLLL(Reflection.getOrCreateKotlinClass(IHostApp.class))).application()), "classroom");
        new File(new File(file, "material"), "resource");
        LIZ = new File(file, "note_temp");
    }
}
