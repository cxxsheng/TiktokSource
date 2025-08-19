package X;

import android.content.Context;
import com.ss.android.ugc.aweme.wavepublish.infini.tasks.common.ShareMsgTask;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TlP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C760360TlP implements C0S6W {
    public static final C760390TlS LIZ = new Object() { // from class: X.0TlS
    };
    public static volatile C760360TlP LIZIZ;

    public final void LIZ(Context context, InterfaceC755910TeE param) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(param, "param");
        new ShareMsgTask(context).LJI(param);
    }
}
