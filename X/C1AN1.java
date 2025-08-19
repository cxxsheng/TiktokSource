package X;

import Y.ARunnableS382S0100000_46;
import android.text.Editable;
import com.ss.android.ugc.aweme.shortvideo.cut.videoedit.VideoEditView;
import t.TimonTransmit;

/* renamed from: X.1AN1, reason: invalid class name */
/* loaded from: classes42.dex */
public class C1AN1 extends C288270BBm {
    public final /* synthetic */ VideoEditView a;

    public C1AN1(VideoEditView videoEditView) {
        this.a = videoEditView;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        TimonTransmit.android_view_View_post(this.a.k, new ARunnableS382S0100000_46(this, 16));
    }
}
