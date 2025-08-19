package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.group.impl.open.schema.framework.OpenGroupSchemaAction;
import com.ss.android.ugc.aweme.im.group.impl.open.schema.framework.SchemaParams;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xjl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1834780xjl implements InterfaceC1833290xhM {
    public final /* synthetic */ String LIZ;
    public final /* synthetic */ SchemaParams LIZIZ;

    @Override // X.InterfaceC1833290xhM
    public final void onSuccess() {
        String str = this.LIZ;
        SchemaParams schemaParams = this.LIZIZ;
        C1833230xhG.LJ(schemaParams.bizLine, 1, str, schemaParams.bizScene, null);
    }

    @Override // X.InterfaceC1833290xhM
    public final void onError(String errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        String str = this.LIZ;
        SchemaParams schemaParams = this.LIZIZ;
        C1833230xhG.LJ(schemaParams.bizLine, 0, str, schemaParams.bizScene, errorMessage);
        C1834810xjo c1834810xjo = OpenGroupSchemaAction.Companion;
        IMLog2 iMLog2 = IMLog2.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onError: ");
        sb.append(errorMessage);
        String strRelease = StringBuilderCache.release(sb);
        c1834810xjo.getClass();
        C1834810xjo.LIZ(iMLog2, strRelease);
    }

    public C1834780xjl(String str, SchemaParams schemaParams) {
        this.LIZ = str;
        this.LIZIZ = schemaParams;
    }
}
