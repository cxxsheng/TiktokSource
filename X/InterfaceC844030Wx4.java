package X;

import android.content.Context;
import android.graphics.Bitmap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0Wx4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public interface InterfaceC844030Wx4 {
    void LIZ(long j);

    void LIZIZ(Context context, Function1<? super Bitmap, Unit> function1);

    void LIZJ(InterfaceC2362161HRz interfaceC2362161HRz);

    void LIZLLL(InterfaceC2362161HRz interfaceC2362161HRz);

    Long getCurrentVideoPosition();

    boolean isPlaying();

    void pause();

    void resume();

    void setLoop(boolean z);
}
