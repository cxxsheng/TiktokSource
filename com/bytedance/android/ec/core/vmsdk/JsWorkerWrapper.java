package com.bytedance.android.ec.core.vmsdk;

import X.C1533730puC;
import com.bytedance.android.ec.local.api.IECLocalService;
import com.bytedance.android.ec.sdk.helper.ECLocalService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vmsdk.worker.IWorkerCallback;
import com.bytedance.vmsdk.worker.JsWorker;
import com.xiaomi.mipush.sdk.Constants;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;
import org.json.JSONException;

/* loaded from: classes26.dex */
public class JsWorkerWrapper {
    public final JsWorker LIZ;
    public final String LIZIZ;
    public final CopyOnWriteArrayList<Pair<String, String>> LIZJ;
    public final AtomicBoolean LIZLLL;
    public final AtomicBoolean LJ;
    public volatile boolean LJFF;
    public volatile boolean LJI;

    static {
        new Object() { // from class: X.0CQ1
        };
    }

    public final void LIZJ() {
        while (!this.LIZJ.isEmpty()) {
            try {
                Pair<String, String> pairRemove = this.LIZJ.remove(0);
                String first = pairRemove.getFirst();
                if (Intrinsics.areEqual(first, "script")) {
                    LIZ(pairRemove.getSecond());
                } else if (Intrinsics.areEqual(first, "msg")) {
                    LJ(pairRemove.getSecond());
                }
            } catch (ArrayIndexOutOfBoundsException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.vms.jsw3", "exems", "java/lang/ArrayIndexOutOfBoundsException", ProfileManager.VERSION);
            }
        }
    }

    public final void LIZ(String script) {
        Intrinsics.checkNotNullParameter(script, "script");
        this.LIZ.evaluateJavaScript(script);
    }

    public final void LIZIZ(String script) {
        Intrinsics.checkNotNullParameter(script, "script");
        if (LIZLLL("script", script)) {
            return;
        }
        LIZ(script);
    }

    public final void LJFF(final Function1<? super String, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ.setOnErrorCallback(new IWorkerCallback() { // from class: com.bytedance.android.ec.core.vmsdk.JsWorkerWrapper$setOnErrorCallBack$1
            @Override // com.bytedance.vmsdk.worker.IWorkerCallback
            public final void execute(String str) {
                IECLocalService eCLocalService = ECLocalService.INSTANCE.getInstance();
                if (eCLocalService != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("\n                [");
                    sb.append(this.LIZ.LIZIZ);
                    sb.append("] JS 脚本执行异常\n                ");
                    sb.append(str);
                    sb.append("\n            ");
                    IECLocalService.DefaultImpls.reportErrorMsg$default(eCLocalService, "EC_JS_WORKER_ERROR", StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb)), null, null, null, 28, null);
                }
                Function1<String, Unit> function1 = callback;
                Intrinsics.checkNotNull(str);
                function1.invoke(str);
            }
        });
    }

    public final void LJ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (LIZLLL("msg", msg)) {
            return;
        }
        this.LIZ.postMessage(msg);
    }

    public final boolean LIZLLL(String str, String str2) {
        if (!this.LJFF) {
            this.LIZJ.add(TuplesKt.to(str, str2));
            return true;
        }
        LIZJ();
        return false;
    }

    public JsWorkerWrapper(JsWorker jsWorker, String name) {
        Intrinsics.checkNotNullParameter(jsWorker, "jsWorker");
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = jsWorker;
        this.LIZIZ = name;
        this.LIZJ = new CopyOnWriteArrayList<>();
        jsWorker.setOnErrorCallback(new IWorkerCallback() { // from class: com.bytedance.android.ec.core.vmsdk.JsWorkerWrapper.1
            @Override // com.bytedance.vmsdk.worker.IWorkerCallback
            public final void execute(String str) throws JSONException {
                IECLocalService eCLocalService = ECLocalService.INSTANCE.getInstance();
                if (eCLocalService != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("\n                [");
                    sb.append(JsWorkerWrapper.this.LIZIZ);
                    sb.append("] JS 脚本执行异常\n                ");
                    sb.append(str);
                    sb.append("\n            ");
                    IECLocalService.DefaultImpls.reportErrorMsg$default(eCLocalService, "EC_JS_WORKER_ERROR", StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb)), null, null, null, 28, null);
                }
                C1533730puC c1533730puC = C1533730puC.LIZ;
                String str2 = JsWorkerWrapper.this.LIZIZ;
                c1533730puC.getClass();
                C1533730puC.LIZ(null, null, str, str2, null);
            }
        });
        this.LIZLLL = new AtomicBoolean(false);
        this.LJ = new AtomicBoolean(false);
    }

    public final void executeJsFunction(String name, String... params) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(params, "params");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(name);
        sb.append('(');
        sb.append(ArraysKt___ArraysKt.joinToString$default(params, Constants.ACCEPT_TIME_SEPARATOR_SP, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (JsWorkerWrapper$executeJsFunction$script$1) new Function1<String, CharSequence>() { // from class: com.bytedance.android.ec.core.vmsdk.JsWorkerWrapper$executeJsFunction$script$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ CharSequence invoke(String str) {
                String it = str;
                Intrinsics.checkNotNullParameter(it, "it");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append('\"');
                StringBuilder sb3 = new StringBuilder();
                char[] charArray = it.toCharArray();
                Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
                for (char c : charArray) {
                    if (c != '\"') {
                        if (c != '\\') {
                            sb3.append(c);
                        } else {
                            sb3.append("\\\\");
                        }
                    } else {
                        sb3.append("\\\"");
                    }
                }
                String string = sb3.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                sb2.append(string);
                sb2.append('\"');
                return StringBuilderCache.release(sb2);
            }
        }, 30, (Object) null));
        sb.append(')');
        String strRelease = StringBuilderCache.release(sb);
        if (LIZLLL("script", strRelease)) {
            return;
        }
        LIZ(strRelease);
    }
}
