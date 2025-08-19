package X;

import com.bytedance.ies.im.core.client.StrangerBoxModelImpl;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.IMError;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0yNt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final /* synthetic */ class C1859660yNt implements Function0 {
    public final /* synthetic */ C1859640yNr a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ C1859660yNt(C1859640yNr c1859640yNr, boolean z) {
        this.a = c1859640yNr;
        this.b = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String str;
        C1859640yNr c1859640yNr = this.a;
        boolean z = this.b;
        c1859640yNr.getClass();
        StrangerBoxModelImpl strangerBoxModelImplLIZ = C1860330yOy.LIZ();
        IRequestListener<Boolean> iRequestListener = new IRequestListener<Boolean>() { // from class: X.0yIT
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(Boolean bool) {
                IMKevaConfig.get().getUidKeva().storeLong("stranger_box_last_msg_ts", 0L);
                C1853530yE0.LIZLLL();
            }
        };
        strangerBoxModelImplLIZ.getClass();
        C20433614qh.LJIJJ().LLILII(iRequestListener);
        if (z) {
            str = "slide_left";
        } else {
            str = "click";
        }
        C1859610yNo.LIZJ(new C1859620yNp("chat_delete_click", str, "inner_message", "", "陌生人消息", "", "", false, true, false, null));
        return null;
    }
}
