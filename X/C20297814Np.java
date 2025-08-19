package X;

import com.ss.android.ugc.aweme.im.sdk.module.creatorfeedback.AudioRecordBarNew;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Np, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20297814Np<T> implements Callback {
    public final /* synthetic */ AudioRecordBarNew LIZ;

    public C20297814Np(AudioRecordBarNew audioRecordBarNew) {
        this.LIZ = audioRecordBarNew;
    }

    @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
    public final void run(Object obj) {
        Boolean bool = (Boolean) obj;
        AudioRecordBarNew audioRecordBarNew = this.LIZ;
        Intrinsics.checkNotNull(bool);
        audioRecordBarNew.a = bool.booleanValue();
    }
}
