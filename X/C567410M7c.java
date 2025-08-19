package X;

import com.GlobalProxyLancet;
import com.bytedance.creativex.mediaimport.repository.api.IMediaItem;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.time.TimeSource;
import kotlin.time.TimedValue;

/* renamed from: X.0M7c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C567410M7c extends C0M7Z {
    public final String LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getPath();

    @Override // X.C0M7Z
    public final void LIZIZ() {
    }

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
        long jM3480markNowz9LOYto = TimeSource.Monotonic.INSTANCE.m3480markNowz9LOYto();
        if (StringsKt__StringsJVMKt.startsWith$default(iMediaItem.getPath(), "content://", false, 2, null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZJ);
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
                zExists = C1900090zR6.LIZ(iMediaItem.getPath());
            } else {
                zExists = new File(iMediaItem.getPath()).exists();
            }
            if (!zExists) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("filter file path ");
                sb2.append(iMediaItem.getPath());
                sb2.append(" concatPath ");
                sb2.append(path);
                C566920M5f.LIZ(StringBuilderCache.release(sb2));
            }
        }
        return !((Boolean) new TimedValue(Boolean.valueOf(zExists), TimeSource.Monotonic.ValueTimeMark.m3485elapsedNowUwyO8pc(jM3480markNowz9LOYto), null).getValue()).booleanValue();
    }
}
