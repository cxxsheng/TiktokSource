package X;

import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.tt.miniapp.event.Event;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JOW, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JOW {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final int i, final int i2, final int i3, final int i4, final long j, final String errorMsg, final String prevVersion, final String currentVersion) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(prevVersion, "prevVersion");
        Intrinsics.checkNotNullParameter(currentVersion, "currentVersion");
        Event.Builder builder = Event.builder("mp_diffpatch_result", null, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: X.0JOX
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public final void lazyParams() {
                kv("result", Integer.valueOf(i));
                kv("error_msg", errorMsg);
                kv("file_size", Long.valueOf(j));
                kv("prev_version", prevVersion);
                kv("current_version", currentVersion);
                kv("download_duration", Integer.valueOf(i2));
                kv("patch_duration", Integer.valueOf(i3));
                kv("total_duration", Integer.valueOf(i4));
            }
        });
        builder.flush();
    }
}
