package com.bytedance.android.livesdk.ktvimpl.crossplatform.jsb;

import X.C0PAM;
import X.C0PBI;
import X.C0PBJ;
import X.C0PQL;
import X.C269790Ab0;
import X.C648360POl;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.google.gson.JsonObject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final /* synthetic */ class KtvJsbHandler$actionUpdateHandlers$1 extends FunctionReferenceImpl implements Function1<JsonObject, JsonObject> {
    public KtvJsbHandler$actionUpdateHandlers$1(Object obj) {
        super(1, obj, C0PBI.class, "playMusic", "playMusic(Lcom/google/gson/JsonObject;)Lcom/google/gson/JsonObject;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final JsonObject invoke(JsonObject p0) {
        MusicPanel musicPanelCl1;
        Intrinsics.checkNotNullParameter(p0, "p0");
        C0PBI c0pbi = (C0PBI) this.receiver;
        c0pbi.getClass();
        C0PAM.LIZ("KtvJsbHandler", "playMusic");
        JsonObject jsonObject = new JsonObject();
        C0PBJ c0pbjLIZIZ = c0pbi.LIZIZ();
        if (c0pbjLIZIZ != null) {
            c0pbjLIZIZ.resume();
        }
        int i = C648360POl.g;
        C648360POl c648360POlLIZ = C269790Ab0.LIZ();
        if (c648360POlLIZ != null) {
            musicPanelCl1 = c648360POlLIZ.cl1();
        } else {
            musicPanelCl1 = null;
        }
        C0PQL.LIZJ(musicPanelCl1);
        return jsonObject;
    }
}
