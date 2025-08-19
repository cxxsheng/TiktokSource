package com.bytedance.android.ecom.bcm.track.impl.monitor;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes37.dex */
public interface ContentParser {
    public static final Companion LIZ = Companion.LIZIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZIZ = new Companion();
        public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(16));
    }

    JsonElement LIZ(TypedOutput typedOutput, String str);

    boolean accept(String str);

    public static final class Form implements ContentParser {
        public static final Form LIZIZ = new Form();

        public final /* bridge */ /* synthetic */ JsonElement LIZIZ(String str) {
            return LIZJ(str);
        }

        @Override // com.bytedance.android.ecom.bcm.track.impl.monitor.ContentParser
        public final boolean accept(String str) {
            return StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "application/x-www-form-urlencoded", false, 2, (Object) null);
        }

        public static JsonObject LIZJ(String str) {
            String strDecode;
            JsonObject jsonObject = new JsonObject();
            for (List list : SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence(StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"&"}, false, 0, 6, (Object) null)), (ContentParser$Form$process$1) new Function1<String, List<? extends String>>() { // from class: com.bytedance.android.ecom.bcm.track.impl.monitor.ContentParser$Form$process$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ List<? extends String> invoke(String str2) {
                    return StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{"="}, false, 0, 6, (Object) null);
                }
            })) {
                String str2 = (String) CollectionsKt___CollectionsKt.getOrNull(list, 1);
                if (str2 != null && (strDecode = URLDecoder.decode(str2, "UTF-8")) != null) {
                    String str3 = (String) list.get(0);
                    try {
                        ContentParser.LIZ.getClass();
                        jsonObject.add(str3, ((JsonParser) Companion.LIZ.getValue()).parse(strDecode));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.eco.bc.tr.im.mon.con107", "pr", "java/lang/Exception", ProfileManager.VERSION);
                        jsonObject.addProperty(str3, strDecode);
                    }
                }
            }
            return jsonObject;
        }

        @Override // com.bytedance.android.ecom.bcm.track.impl.monitor.ContentParser
        public final JsonElement LIZ(TypedOutput typedOutput, String str) throws UnsupportedEncodingException {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            typedOutput.writeTo(byteArrayOutputStream);
            String string = byteArrayOutputStream.toString(str);
            Intrinsics.checkExpressionValueIsNotNull(string, "output.toString(charsetName)");
            return LIZIZ(string);
        }
    }
}
