package X;

import com.ss.android.ugc.aweme.sticker.types.ar.uploadpicsticker.data.UploadPicData;
import java.util.ArrayList;

/* renamed from: X.1FCK, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FCK implements C1FDF {
    public final /* synthetic */ C1FCH LIZ;
    public final /* synthetic */ int LIZIZ;

    @Override // X.C1FDF
    public final void onFailed() {
    }

    @Override // X.C1FDF
    public final void onSuccess() {
        C1FCH c1fch = this.LIZ;
        int i = this.LIZIZ;
        c1fch.f = (UploadPicData) ((ArrayList) c1fch.g).get(i);
        c1fch.notifyItemChanged(c1fch.d);
        c1fch.notifyItemChanged(i);
        c1fch.d = i;
    }

    public C1FCK(C1FCH c1fch, int i) {
        this.LIZ = c1fch;
        this.LIZIZ = i;
    }
}
