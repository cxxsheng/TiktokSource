package X;

import com.GlobalProxyLancet;
import com.bytedance.creativex.mediaimport.repository.api.IMediaItem;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import java.io.File;
import kotlin.jvm.internal.ALambdaS138S1100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0M7i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C567470M7i implements InterfaceC567600M7v<InterfaceC568000M9j> {
    public static final C567470M7i LIZIZ = new C567470M7i();
    public static final String LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getPath();

    @Override // X.InterfaceC567600M7v
    public final boolean LIZ(InterfaceC568000M9j interfaceC568000M9j) {
        InterfaceC568000M9j interfaceC568000M9j2;
        String path;
        InterfaceC568000M9j data = interfaceC568000M9j;
        Intrinsics.checkNotNullParameter(data, "data");
        if (data instanceof IMediaItem) {
            interfaceC568000M9j2 = data;
        } else {
            interfaceC568000M9j2 = null;
        }
        if (interfaceC568000M9j2 == null) {
            return false;
        }
        IMediaItem iMediaItem = (IMediaItem) data;
        System.currentTimeMillis();
        if (StringsKt__StringsJVMKt.startsWith$default(iMediaItem.getPath(), "content://", false, 2, null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LIZJ);
            sb.append(File.separator);
            sb.append(iMediaItem.getRelativePath());
            sb.append(iMediaItem.getName());
            path = StringBuilderCache.release(sb);
            Intrinsics.checkNotNull(path);
        } else {
            path = iMediaItem.getPath();
        }
        boolean zExists = new File(path).exists();
        if (!zExists) {
            if (StringsKt__StringsJVMKt.startsWith$default(iMediaItem.getPath(), "content://", false, 2, null)) {
                zExists = FileAdapterUtils.LJIJJ(iMediaItem.getPath(), null);
            } else {
                zExists = new File(iMediaItem.getPath()).exists();
            }
            if (!zExists) {
                CreativeMonitorExperiment.LJII("event_album_query_file_not_exist_hit", new ALambdaS138S1100000_13(iMediaItem, path, 1));
            }
        }
        Boolean boolValueOf = Boolean.valueOf(zExists);
        System.currentTimeMillis();
        return !boolValueOf.booleanValue();
    }
}
