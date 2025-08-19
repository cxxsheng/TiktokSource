package com.aweme.android.bytenn.llm.jni;

import X.C13JG;
import X.C13JM;
import X.C20031313Jc;
import com.bytedance.memoryx.StringBuilderCache;
import com.ugc.android.clientai.lang.model.engine.ILangEngineReflect;
import com.ugc.android.clientai.lang.model.engine.LangEngineCallback;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes36.dex */
public final class ByteNNLLMLoader implements ILangEngineReflect {
    public static final C20031313Jc Companion = new Object() { // from class: X.13Jc
    };
    public static final Object jniLockObject = new Object();
    public LLMNative llmNative;
    public final String name = "ByteNN-LLM";

    @Override // com.ugc.android.clientai.lang.model.engine.ILangEngineReflect
    public String getName() {
        return this.name;
    }

    @Override // com.ugc.android.clientai.lang.model.engine.ILangEngineReflect
    public boolean resetChat() {
        boolean z;
        synchronized (jniLockObject) {
            LLMNative lLMNative = this.llmNative;
            z = false;
            if (lLMNative != null) {
                if (lLMNative.nativeResetChat() == 0) {
                    z = true;
                }
            }
        }
        return z;
    }

    @Override // com.ugc.android.clientai.lang.model.engine.ILangEngineReflect
    public boolean stopGen() {
        boolean z;
        synchronized (jniLockObject) {
            LLMNative lLMNative = this.llmNative;
            z = false;
            if (lLMNative != null) {
                if (lLMNative.nativeStop() == 0) {
                    z = true;
                }
            }
        }
        return z;
    }

    @Override // com.ugc.android.clientai.lang.model.engine.ILangEngineReflect
    public boolean unloadModel() {
        boolean z;
        synchronized (jniLockObject) {
            LLMNative lLMNative = this.llmNative;
            z = false;
            if (lLMNative != null) {
                if (lLMNative.nativeRelease() == 0) {
                    z = true;
                }
            }
        }
        return z;
    }

    @Override // com.ugc.android.clientai.lang.model.engine.ILangEngineReflect
    public boolean init(C13JG model) {
        boolean z;
        Intrinsics.checkNotNullParameter(model, "model");
        synchronized (jniLockObject) {
            LLMNative lLMNative = new LLMNative();
            this.llmNative = lLMNative;
            boolean zLoadLibrary = lLMNative.loadLibrary();
            z = true;
            if (!zLoadLibrary) {
                z = false;
            }
        }
        return z;
    }

    @Override // com.ugc.android.clientai.lang.model.engine.ILangEngineReflect
    public Pair<Boolean, String> loadModel(C13JG parameter) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load model isLibEnvReady:");
        LLMNative lLMNative = this.llmNative;
        Integer numValueOf = null;
        if (lLMNative != null) {
            boolValueOf = Boolean.valueOf(lLMNative.isLibEnvReady());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        StringBuilderCache.release(sb);
        synchronized (jniLockObject) {
            Set<String> set = parameter.LIZJ;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set, 10));
            Iterator<T> it = set.iterator();
            while (it.hasNext()) {
                arrayList.add(new File((String) it.next()));
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                if (((File) next).exists()) {
                    arrayList2.add(next);
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10)), 16));
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                File file = (File) it3.next();
                String name = file.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                Pair pair = TuplesKt.to(CollectionsKt___CollectionsKt.first(StringsKt__StringsKt.split$default((CharSequence) name, new String[]{"."}, false, 0, 6, (Object) null)), file.getAbsolutePath());
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
            LLMNative lLMNative2 = this.llmNative;
            if (lLMNative2 != null) {
                lLMNative2.setPromptCache(linkedHashMap);
            }
            File file2 = parameter.LIZ;
            if (file2 != null && file2.exists()) {
                Map<String, String> mapLIZIZ = parameter.LIZIZ();
                LLMNative lLMNative3 = this.llmNative;
                if (lLMNative3 != null && (numValueOf = Integer.valueOf(lLMNative3.nativeLoad(mapLIZIZ))) != null && numValueOf.intValue() == 0) {
                    return new Pair<>(Boolean.TRUE, String.valueOf(numValueOf));
                }
                return new Pair<>(Boolean.FALSE, String.valueOf(numValueOf));
            }
            return new Pair<>(Boolean.FALSE, "-999");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    @Override // com.ugc.android.clientai.lang.model.engine.ILangEngineReflect
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String genText(X.C13JM r4, com.ugc.android.clientai.lang.model.engine.LangEnginePerfCallback r5) {
        /*
            r3 = this;
            java.lang.String r0 = "param"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.util.Map r2 = r4.LIZIZ()
            java.lang.Object r1 = com.aweme.android.bytenn.llm.jni.ByteNNLLMLoader.jniLockObject
            monitor-enter(r1)
            com.aweme.android.bytenn.llm.jni.LLMNative r0 = r3.llmNative     // Catch: java.lang.Throwable -> L1a
            if (r0 == 0) goto L16
            java.lang.String r0 = r0.nativeGenerate(r2, r5)     // Catch: java.lang.Throwable -> L1a
            if (r0 != 0) goto L18
        L16:
            java.lang.String r0 = "?"
        L18:
            monitor-exit(r1)
            return r0
        L1a:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aweme.android.bytenn.llm.jni.ByteNNLLMLoader.genText(X.13JM, com.ugc.android.clientai.lang.model.engine.LangEnginePerfCallback):java.lang.String");
    }

    @Override // com.ugc.android.clientai.lang.model.engine.ILangEngineReflect
    public void chat(String message, String systemPrompt, LangEngineCallback callback) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(systemPrompt, "systemPrompt");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Map<String, String> mapLIZIZ = new C13JM(message, systemPrompt, 4).LIZIZ();
        synchronized (jniLockObject) {
            LLMNative lLMNative = this.llmNative;
            if (lLMNative != null) {
                lLMNative.nativeChatAsync(mapLIZIZ, callback);
            }
        }
    }
}
