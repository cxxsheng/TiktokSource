package X;

import com.bytedance.dux.panel.DuxBasicPanel;
import com.ss.android.ugc.aweme.im.business.cleanstoragepage.model.AttachmentType;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0567, reason: invalid class name */
/* loaded from: classes23.dex */
public final class AnonymousClass0567 {
    public final AttachmentType LIZ;
    public final Function1<AttachmentType, Unit> LIZIZ;
    public int LIZJ;
    public DuxBasicPanel LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    public AnonymousClass0567(AttachmentType initSelectedType, Function1<? super AttachmentType, Unit> callback) {
        Intrinsics.checkNotNullParameter(initSelectedType, "initSelectedType");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = initSelectedType;
        this.LIZIZ = callback;
    }
}
