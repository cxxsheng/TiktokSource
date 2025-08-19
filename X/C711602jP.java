package X;

import com.bytedance.apm6.util.ListUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.02jP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C711602jP {
    public static void LIZIZ(File file, BufferedWriter bufferedWriter, List<String> list) throws IOException {
        HashMap map = new HashMap();
        bufferedWriter.write("{");
        bufferedWriter.newLine();
        File[] fileArrListFiles = file.listFiles();
        for (int i = 0; i < fileArrListFiles.length; i++) {
            map.clear();
            LIZ(fileArrListFiles[i], map, list);
            if (!map.keySet().isEmpty()) {
                LIZJ(map, 1, bufferedWriter);
                if (i + 1 < fileArrListFiles.length) {
                    bufferedWriter.write(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
        }
        bufferedWriter.write("}");
        bufferedWriter.flush();
    }

    public static void LIZ(File file, HashMap<String, Object> map, List<String> list) {
        String name;
        if (file.getName().startsWith(".")) {
            return;
        }
        if (!ListUtils.LIZIZ(list)) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                if (file.getAbsolutePath().startsWith((String) it.next())) {
                    StringBuilder sb = new StringBuilder();
                    for (int i = 0; i < file.getName().length(); i++) {
                        sb.append("*");
                    }
                    name = sb.toString();
                }
            }
            name = file.getName();
        } else {
            name = file.getName();
        }
        if (file.isFile()) {
            map.put(name, Long.valueOf(file.length()));
        }
        if (file.isDirectory()) {
            HashMap map2 = new HashMap();
            map.put(name, map2);
            for (String str : file.list()) {
                LIZ(new File(file, str), map2, list);
            }
        }
    }

    public static void LIZJ(HashMap<String, Object> map, int i, BufferedWriter bufferedWriter) throws IOException {
        int size = map.keySet().size();
        int i2 = 0;
        for (String str : map.keySet()) {
            Object obj = map.get(str);
            i2++;
            if (obj instanceof Long) {
                for (int i3 = 0; i3 < i + 1; i3++) {
                    bufferedWriter.write("\t");
                }
                bufferedWriter.write(String.format("\"%s\": %d", str.replaceAll("\n", ""), Long.valueOf(((Long) obj).longValue())));
                if (i2 < size) {
                    bufferedWriter.write(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                bufferedWriter.newLine();
            } else {
                for (int i4 = 0; i4 < i; i4++) {
                    bufferedWriter.write("\t");
                }
                bufferedWriter.write(String.format("\"%s\": {", str.replaceAll("\n", "")));
                bufferedWriter.newLine();
                int i5 = i + 1;
                LIZJ((HashMap) obj, i5, bufferedWriter);
                for (int i6 = 0; i6 < i5; i6++) {
                    bufferedWriter.write("\t");
                }
                bufferedWriter.write("}");
                if (i2 < size) {
                    bufferedWriter.write(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                bufferedWriter.newLine();
            }
        }
    }
}
