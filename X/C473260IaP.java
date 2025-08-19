package X;

import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.minigame.merge.miniapp.event.MiniAppEventSender;

/* renamed from: X.0IaP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C473260IaP {
    public final BdpAppEvent.Builder LIZ;

    public final void LIZ() {
        this.LIZ.flush(MiniAppEventSender.LIZ);
    }

    public final void LIZIZ(Object obj, String str) {
        this.LIZ.kv(str, obj);
    }

    public C473260IaP(String str, BdpAppContext bdpAppContext, SchemaInfo schemaInfo, MetaInfo metaInfo) {
        if (schemaInfo == null && bdpAppContext != null) {
            schemaInfo = bdpAppContext.getAppInfo().getSchemeInfo();
        }
        if (metaInfo == null && bdpAppContext != null) {
            metaInfo = bdpAppContext.getAppInfo().getMetaInfo();
        }
        BdpAppEvent.Builder builder = BdpAppEvent.builder(str, schemaInfo, metaInfo);
        this.LIZ = builder;
        builder.addKVJsonObject(C482950Iq2.LIZIZ(bdpAppContext, schemaInfo, metaInfo, null));
    }
}
