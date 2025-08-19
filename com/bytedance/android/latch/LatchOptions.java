package com.bytedance.android.latch;

import X.AbstractC1537740q0f;
import X.C1536940pzN;
import X.InterfaceC1536930pzM;
import X.InterfaceC1537310pzy;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class LatchOptions {
    public final ScriptContentLoader LIZ;
    public InterfaceC1537310pzy LIZIZ;
    public Set<String> LIZJ;
    public boolean LIZLLL;

    public interface ScriptContentLoader {
        void LIZ(Context context, AbstractC1537740q0f abstractC1537740q0f, Function2<? super String, ? super Source, Unit> function2);

        public enum Source {
            OFFLINE(0),
            CDN(1);

            public final int value;

            public final int getValue() {
                return this.value;
            }

            Source(int i) {
                this.value = i;
            }
        }
    }

    public LatchOptions(ScriptContentLoader scriptContentLoader) {
        Intrinsics.checkNotNullParameter(scriptContentLoader, "scriptContentLoader");
        this.LIZ = scriptContentLoader;
        this.LIZIZ = new InterfaceC1537310pzy() { // from class: X.0pzL
            @Override // X.InterfaceC1537310pzy
            public final void LIZ(int i, long j, String pageUrl) {
                Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
            }

            @Override // X.InterfaceC1537310pzy
            public final void LIZIZ(int i, String pageUrl, String message, Map extra) {
                Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
                Intrinsics.checkNotNullParameter(message, "message");
                Intrinsics.checkNotNullParameter(extra, "extra");
            }
        };
        this.LIZJ = SetsKt__SetsKt.emptySet();
    }

    public static void LIZ(boolean z) {
        if (z) {
            try {
                Field field = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.latch.devtool.LatchDebuggerImpl").getField("INSTANCE");
                field.setAccessible(true);
                C1536940pzN c1536940pzN = InterfaceC1536930pzM.LIZ;
                Object obj = field.get(null);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.latch.internal.debug.ILatchDebugger");
                c1536940pzN.getClass();
                C1536940pzN.LIZIZ = (InterfaceC1536930pzM) obj;
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.lat.lat7", "sede", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }
}
