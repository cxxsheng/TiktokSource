package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.middle.render.TextRender;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fty, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2325671Fty {
    public final InterfaceC2325641Ftv LIZ;
    public final TextRender LIZIZ;
    public final C212603181u LIZJ;
    public final String LIZLLL;
    public final Function0<Long> LJ;
    public final TransmitHandler LJFF;

    public C2325671Fty(InterfaceC2325641Ftv taskDepend, TextRender textRender, C212603181u data, String str, Function0<Long> snowFlakeId) {
        Intrinsics.checkNotNullParameter(taskDepend, "taskDepend");
        Intrinsics.checkNotNullParameter(textRender, "textRender");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(snowFlakeId, "snowFlakeId");
        this.LIZ = taskDepend;
        this.LIZIZ = textRender;
        this.LIZJ = data;
        this.LIZLLL = str;
        this.LJ = snowFlakeId;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "MessageSugRenderAITask_<init>_handler");
        this.LJFF = transmitHandler;
    }
}
