package X;

import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12EV, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12EV {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(EventMapBuilder builder, Aweme aweme) {
        long jLongValue;
        String logExtra;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        Long creativeId;
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.appendParam("if_dou", CommonAdDataBaseUtils.LJJJJL(aweme) ? 1 : 0);
        if (aweme != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (creativeId = awemeRawAdLIZIZ2.getCreativeId()) != null) {
            jLongValue = creativeId.longValue();
        } else {
            jLongValue = 0;
        }
        builder.appendParam("creation_id", jLongValue);
        if (aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (logExtra = awemeRawAdLIZIZ.getLogExtra()) == null) {
            logExtra = "";
        }
        builder.appendParam("label_id", logExtra);
    }

    public static String LIZIZ(Aweme aweme, String schema) {
        long jLongValue;
        String logExtra;
        String schema2;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        Long creativeId;
        Intrinsics.checkNotNullParameter(schema, "schema");
        SchemaInfo.Builder builder = new SchemaInfo.Builder(schema);
        builder.bdpLogField("if_dou", String.valueOf(CommonAdDataBaseUtils.LJJJJL(aweme) ? 1 : 0));
        if (aweme != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (creativeId = awemeRawAdLIZIZ2.getCreativeId()) != null) {
            jLongValue = creativeId.longValue();
        } else {
            jLongValue = 0;
        }
        builder.bdpLogField("value", String.valueOf(jLongValue));
        if (aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (logExtra = awemeRawAdLIZIZ.getLogExtra()) == null) {
            logExtra = "";
        }
        builder.bdpLogField("log_extra", logExtra);
        SchemaInfo schemaInfoBuild = builder.build();
        if (schemaInfoBuild != null && (schema2 = schemaInfoBuild.toSchema()) != null) {
            return schema2;
        }
        return schema;
    }
}
