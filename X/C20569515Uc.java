package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Uc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20569515Uc extends BaseMetricsEvent {
    public String a;
    public boolean b;

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String str;
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("comment_entrance", null, c330210CqG);
        appendParam("comment_module", null, c330210CqG);
        appendParam("page_name", null, c330210CqG);
        appendParam("from", this.a, c330210CqG);
        if (this.b) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        appendParam("is_multi_pic_mode", str, c330210CqG);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20569515Uc(String event) {
        super(event);
        Intrinsics.checkNotNullParameter(event, "event");
    }
}
