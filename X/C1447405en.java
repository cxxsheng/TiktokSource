package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.im.business.cleanstoragepage.ChatCleanStorageActivity;
import com.ss.android.ugc.aweme.im.business.cleanstoragepage.model.AttachmentType;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05en, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1447405en implements InterfaceC1447305em {
    public final List<C1433305cW> LIZ;
    public final AttachmentType LIZIZ;
    public final FragmentActivity LIZJ;

    /* JADX WARN: Removed duplicated region for block: B:37:0x011e A[PHI: r16
      0x011e: PHI (r16v1 java.lang.String) = (r16v0 java.lang.String), (r16v5 java.lang.String) binds: [B:34:0x010c, B:36:0x011c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r2v20, types: [T, androidx.fragment.app.DialogFragment, com.bytedance.dux.panel.DuxBasicPanel] */
    @Override // X.InterfaceC1447305em
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(kotlin.jvm.functions.Function2<? super java.lang.Long, ? super java.lang.String, kotlin.Unit> r33) {
        /*
            Method dump skipped, instructions count: 405
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1447405en.LIZ(kotlin.jvm.functions.Function2):void");
    }

    public C1447405en(List selectedListWithAttachment, AttachmentType currentSelectedType, ChatCleanStorageActivity context) {
        Intrinsics.checkNotNullParameter(selectedListWithAttachment, "selectedListWithAttachment");
        Intrinsics.checkNotNullParameter(currentSelectedType, "currentSelectedType");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = selectedListWithAttachment;
        this.LIZIZ = currentSelectedType;
        this.LIZJ = context;
    }
}
