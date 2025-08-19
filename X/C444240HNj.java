package X;

import android.util.Base64;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* renamed from: X.0HNj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C444240HNj {
    public static final String LIZ(String str) {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(Base64.decode(str, 0));
        StringBuilder sb = new StringBuilder();
        Reader inputStreamReader = new InputStreamReader(new GZIPInputStream(byteArrayInputStream), Charsets.UTF_8);
        if (!(inputStreamReader instanceof BufferedReader)) {
            inputStreamReader = new BufferedReader(inputStreamReader, 8192);
        }
        try {
            sb.append(TextStreamsKt.readText(inputStreamReader));
            CloseableKt.closeFinally(inputStreamReader, null);
            return new String(sb);
        } finally {
            th = th;
        }
    }

    public static final String LIZIZ(String str) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream, 32768);
        Charset charset = StandardCharsets.UTF_8;
        Intrinsics.checkExpressionValueIsNotNull(charset, "StandardCharsets.UTF_8");
        Writer outputStreamWriter = new OutputStreamWriter(gZIPOutputStream, charset);
        if (!(outputStreamWriter instanceof BufferedWriter)) {
            outputStreamWriter = new BufferedWriter(outputStreamWriter, 32768);
        }
        Throwable th = null;
        try {
            outputStreamWriter.write(str);
            CloseableKt.closeFinally(outputStreamWriter, null);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            Intrinsics.checkExpressionValueIsNotNull(byteArray, "bos.toByteArray()");
            String strEncodeToString = Base64.encodeToString(byteArray, 0);
            Intrinsics.checkExpressionValueIsNotNull(strEncodeToString, "Base64.encodeToString(bytes, Base64.DEFAULT)");
            return strEncodeToString;
        } finally {
        }
    }
}
