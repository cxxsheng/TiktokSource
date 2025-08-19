package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.netx.NetX;
import com.bytedance.frameworks.baselib.netx.chunk.NetXChunk;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import com.squareup.wire.ProtoAdapter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jar, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1291100jar extends NetXChunk {
    @Override // com.bytedance.frameworks.baselib.netx.chunk.NetXChunk
    public final Gson getDefaultGson() {
        return NetX.INSTANCE.getNetXConfig().gson();
    }

    @Override // com.bytedance.frameworks.baselib.netx.chunk.NetXChunk
    public final <R> R pbConvert(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) ProtoAdapter.get(type).decode(getData());
    }

    @Override // com.bytedance.frameworks.baselib.netx.chunk.NetXChunk
    public final <R> R gsonConvert(Gson gson, Class<R> clazz) throws IOException {
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        TypeAdapter adapter = gson.getAdapter(TypeToken.get((Class) clazz));
        InputStreamReader inputStreamReader = new InputStreamReader(getData(), getCharset());
        try {
            R r = (R) adapter.com_squareup_wire_ByteStringTypeAdapter__read$___twin___(gson.newJsonReader(inputStreamReader));
            try {
                inputStreamReader.close();
                return r;
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.fr.bas.netx.chu.PbJSonComposeChunk", "gscon1", "java/io/IOException", ProfileManager.VERSION);
                return r;
            }
        } catch (Throwable th) {
            try {
                inputStreamReader.close();
                throw th;
            } catch (IOException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.fr.bas.netx.chu.PbJSonComposeChunk", "gscon1", "java/io/IOException", ProfileManager.VERSION);
                throw th;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1291100jar(int i, InputStream originStream, String str, Map<String, Object> extra) {
        super(i, originStream, str, extra);
        Intrinsics.checkNotNullParameter(originStream, "originStream");
        Intrinsics.checkNotNullParameter(extra, "extra");
    }
}
