package X;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.ies.bullet.core.common.Scenes;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IReleasable;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0plP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1528280plP implements IReleasable {
    public final Scenes a;
    public final String b;
    public final String c;
    public final KitType d;
    public final String e;
    public final SchemaModelUnion f;
    public Context g;
    public final ContextProviderFactory h;
    public final Map<String, Object> i;

    @Override // com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
        this.g = null;
        ContextProviderFactory contextProviderFactory = this.h;
        if (contextProviderFactory != null) {
            contextProviderFactory.removeAll();
        }
    }

    public C1528280plP(Scenes scenes, String sessionId, String bid, Bundle bundle, String originSchema, KitType kitType, SchemaModelUnion schemaModelUnion) {
        Intrinsics.checkNotNullParameter(scenes, "scenes");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(originSchema, "originSchema");
        Intrinsics.checkNotNullParameter(kitType, "kitType");
        Intrinsics.checkNotNullParameter(schemaModelUnion, "schemaModelUnion");
        this.h = new ContextProviderFactory();
        this.i = new LinkedHashMap();
        this.a = scenes;
        this.b = sessionId;
        this.c = bid;
        this.e = originSchema;
        this.d = kitType;
        this.f = schemaModelUnion;
    }
}
