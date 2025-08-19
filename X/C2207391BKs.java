package X;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2EntryEasyQuitExp;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BKs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2207391BKs {
    public static final void LIZ(EventMapBuilder eventMapBuilder) {
        Keva keva;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        if (C2EntryEasyQuitExp.LIZ() && (keva = C1BL6.LIZJ.LIZ) != null && keva.getBoolean("c2_show_easy_close", false)) {
            eventMapBuilder.appendParam("if_newui_hide", 1);
        }
    }
}
