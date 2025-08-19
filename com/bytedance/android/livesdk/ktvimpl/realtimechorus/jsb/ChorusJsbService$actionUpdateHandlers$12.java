package com.bytedance.android.livesdk.ktvimpl.realtimechorus.jsb;

import X.C0C8C;
import X.C0C8G;
import X.C0CBI;
import X.C0PAB;
import X.C0PAD;
import X.InterfaceC639450Ovs;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public /* synthetic */ class ChorusJsbService$actionUpdateHandlers$12 extends FunctionReferenceImpl implements Function1<JsonObject, JsonObject> {
    public ChorusJsbService$actionUpdateHandlers$12(Object obj) {
        super(1, obj, ChorusJsbService.class, "intiTuningInfo", "intiTuningInfo(Lcom/google/gson/JsonObject;)Lcom/google/gson/JsonObject;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final JsonObject invoke(JsonObject p0) {
        InterfaceC639450Ovs interfaceC639450OvsLJIIIZ;
        C0C8G c0c8g;
        C0CBI c0cbiLJLJLJ;
        Intrinsics.checkNotNullParameter(p0, "p0");
        ChorusJsbService chorusJsbService = (ChorusJsbService) this.receiver;
        C0C8C c0c8cLIZIZ = chorusJsbService.LIZIZ();
        if (c0c8cLIZIZ != null && (c0c8g = (C0C8G) c0c8cLIZIZ.getScopeServiceOrNullInMultiLinkRoom(C0C8G.class)) != null && (c0cbiLJLJLJ = c0c8g.LJLJLJ()) != null) {
            interfaceC639450OvsLJIIIZ = c0cbiLJLJLJ.LJIIIZ();
        } else {
            interfaceC639450OvsLJIIIZ = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("intiTuningInfo, liveStream: ");
        sb.append(interfaceC639450OvsLJIIIZ);
        C0PAB.LIZ(StringBuilderCache.release(sb));
        if (interfaceC639450OvsLJIIIZ != null) {
            C0PAD c0pad = chorusJsbService.LJI;
            if (c0pad != null) {
                c0pad.destroy();
            }
            C0PAD c0pad2 = chorusJsbService.LJI;
            if (c0pad2 != null) {
                c0pad2.LIZIZ(interfaceC639450OvsLJIIIZ);
            }
            C0PAD c0pad3 = chorusJsbService.LJI;
            if (c0pad3 != null) {
                c0pad3.LIZ();
            }
        }
        return new JsonObject();
    }
}
