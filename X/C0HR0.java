package X;

import com.GlobalProxyLancet;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: X.0HR0, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HR0 {
    public static final Map<String, String> LIZ;
    public static final Pattern LIZIZ;

    static {
        HashMap map = new HashMap();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(C0HR0.class.getResourceAsStream("/org/commonmark/internal/util/entities.properties"), Charset.forName("UTF-8")));
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line != null) {
                        if (line.length() != 0) {
                            int iIndexOf = line.indexOf("=");
                            map.put(line.substring(0, iIndexOf), line.substring(iIndexOf + 1));
                        }
                    } else {
                        bufferedReader.close();
                        map.put("NewLine", "\n");
                        LIZ = map;
                        LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^&#[Xx]?");
                        return;
                    }
                } finally {
                }
            }
        } catch (IOException e) {
            throw new IllegalStateException("Failed reading data for HTML named character references", e);
        }
    }

    public static String LIZ(String str) throws NumberFormatException {
        int i;
        Matcher matcher = LIZIZ.matcher(str);
        if (matcher.find()) {
            if (matcher.end() == 2) {
                i = 10;
            } else {
                i = 16;
            }
            try {
                int i2 = Integer.parseInt(str.substring(matcher.end(), str.length() - 1), i);
                if (i2 == 0) {
                    return "�";
                }
                return new String(Character.toChars(i2));
            } catch (IllegalArgumentException unused) {
                return "�";
            }
        }
        String str2 = LIZ.get(str.substring(1, str.length() - 1));
        if (str2 != null) {
            return str2;
        }
        return str;
    }
}
