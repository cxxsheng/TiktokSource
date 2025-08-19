package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.schema.SchemaChecker;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.event.origin.OriginHelper;
import org.json.JSONArray;

/* renamed from: X.0Its, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC485330Its implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ BdpAppContext a;
    public final /* synthetic */ SchemaInfo b;

    @Override // java.lang.Runnable
    public final void run() {
        String schema;
        C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_schema_assess", this.a, this.b, null);
        SchemaChecker schemaChecker = SchemaChecker.INSTANCE;
        c473260IaPLIZ.LIZ.kv("launch_from_check", schemaChecker.checkLaunchFrom(this.b).getValue());
        c473260IaPLIZ.LIZ.kv("ttid_check", schemaChecker.checkTTid(this.b).getValue());
        c473260IaPLIZ.LIZ.kv("scene_check", schemaChecker.checkScene(this.b).getValue());
        SchemaInfo schemaInfo = this.b;
        if (schemaInfo != null) {
            schema = schemaInfo.toSchema();
        } else {
            schema = "";
        }
        c473260IaPLIZ.LIZ.kv("schema_string", schema);
        c473260IaPLIZ.LIZ.addKVJsonObject(((OriginHelper) this.a.getService(OriginHelper.class)).getOriginJson());
        JSONArray jSONArrayLJII = C482310Ip0.LJII(this.a);
        if (jSONArrayLJII != null) {
            c473260IaPLIZ.LIZ.kv("plugins", jSONArrayLJII);
        }
        c473260IaPLIZ.LIZ();
    }

    public RunnableC485330Its(BdpAppContext bdpAppContext, SchemaInfo schemaInfo) {
        this.a = bdpAppContext;
        this.b = schemaInfo;
    }
}
