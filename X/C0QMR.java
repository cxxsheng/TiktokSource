package X;

import X.C0QMB;
import X.C0QMS;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.album.performance.PMob;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QMR, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QMR {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(final boolean z, final boolean z2, final boolean z3, final Long l) {
        PMob.LIZ("preview_first_frame", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.album.performance.AlbumPMob$previewFirstFrame$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String str;
                String str2;
                EventMapBuilder it = eventMapBuilder;
                Intrinsics.checkNotNullParameter(it, "it");
                if (z) {
                    str = UGCMonitor.TYPE_VIDEO;
                } else {
                    str = UGCMonitor.TYPE_PHOTO;
                }
                it.appendParam("content_type", str);
                if (z2) {
                    str2 = "enter";
                } else {
                    str2 = "scroll";
                }
                it.appendParam("open_type", str2);
                C0QMS.LIZ(it, z3);
                Long l2 = l;
                if (l2 != null) {
                    C0QMS.LIZIZ(it, l2);
                }
                it.appendParam("count", C0QMB.LIZ.getInt("album_media_count_key", 0));
                return Unit.INSTANCE;
            }
        });
    }

    @JvmStatic
    public static final void LIZ(final int i, final Exception exc, final boolean z, final int i2, final Long l) {
        PMob.LIZIZ("api", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.album.performance.AlbumPMob$fetchApi$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder it = eventMapBuilder;
                Intrinsics.checkNotNullParameter(it, "it");
                it.appendParam("media_type", i);
                Exception exc2 = exc;
                if (exc2 != null) {
                    it.appendParam("error_msg", exc2.toString());
                }
                C0QMS.LIZ(it, z);
                it.appendParam("count", i2);
                Long l2 = l;
                if (l2 != null) {
                    C0QMS.LIZIZ(it, l2);
                }
                it.appendParam("api_type", "album_system");
                return Unit.INSTANCE;
            }
        });
    }

    @JvmStatic
    public static final void LIZIZ(final boolean z, final int i, final long j, final long j2, final int i2, final float f, final String str, final int i3) {
        PMob.LIZ("scroll_content_show", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.album.performance.AlbumPMob$loadThumbnail$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String strValueOf;
                EventMapBuilder it = eventMapBuilder;
                Intrinsics.checkNotNullParameter(it, "it");
                C0QMS.LIZ(it, z);
                int i4 = i;
                if (i4 != 1) {
                    if (i4 != 4) {
                        strValueOf = String.valueOf(i4);
                    } else {
                        strValueOf = UGCMonitor.TYPE_VIDEO;
                    }
                } else {
                    strValueOf = UGCMonitor.TYPE_PHOTO;
                }
                it.appendParam("content_type", strValueOf);
                long j3 = j;
                long j4 = j2;
                long j5 = 0;
                if (j3 != 0) {
                    j5 = j4 - j3;
                }
                it.appendParam("duration", j5);
                it.appendParam("scroll_type", i2);
                it.appendParam("scroll_velocity", Float.valueOf(f));
                String str2 = str;
                if (str2 == null) {
                    str2 = "";
                }
                it.appendParam("enter_from", str2);
                it.appendParam("position", i3);
                it.appendParam("count", C0QMB.LIZ.getInt("album_media_count_key", 0));
                return Unit.INSTANCE;
            }
        });
    }
}
