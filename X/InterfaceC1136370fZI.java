package X;

import com.bytedance.ug.sdk.luckybird.atomicservice.ILuckyAtomicService;
import com.bytedance.ug.sdk.luckybird.atomicservice.LuckyVideoPlayBehaviorEvent;
import com.bytedance.ug.sdk.luckybird.atomicservice.LuckyVideoPlayState;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0fZI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1136370fZI extends ILuckyAtomicService {
    void LIZ(Function1<? super LuckyVideoPlayBehaviorEvent, Unit> function1);

    void LIZIZ(Function2<? super LuckyVideoPlayState, ? super LuckyVideoPlayState, Unit> function2);

    void LIZLLL(Function2<? super LuckyVideoPlayState, ? super LuckyVideoPlayState, Unit> function2);

    void LJFF(Function1 function1);

    LuckyVideoPlayState getPlayState();
}
