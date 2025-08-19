package X;

import android.content.Context;
import com.bytedance.locallife.tempo2.basic.PreloadMode;
import com.bytedance.locallife.tempo2.log.LogMonitor;
import com.bytedance.locallife.tempo2.tree.ProtoTree;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* renamed from: X.0yeB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public interface InterfaceC1869760yeB {
    void LIZ(Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> function2);

    void LIZIZ(String str);

    String LIZJ();

    void LIZLLL(ProtoTree protoTree);

    void LJ(C1533570ptw c1533570ptw);

    LogMonitor LJFF();

    PreloadMode LJI();

    ProtoTree LJII(String str);

    Context getContext();

    C1868900ycn getMetrics();
}
