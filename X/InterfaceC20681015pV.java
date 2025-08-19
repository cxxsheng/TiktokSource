package X;

import X.InterfaceC20669315nc;
import android.content.Context;

/* renamed from: X.15pV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public interface InterfaceC20681015pV<T extends InterfaceC20669315nc> {
    Context getContext();

    boolean isViewValid();

    void setGenerateFailState(Throwable th);

    void setGeneratedOKState();

    void setGeneratingState();

    void setPresenter(T t2);

    void showDummyTextToken(String str);

    void showTextToken(String str);
}
