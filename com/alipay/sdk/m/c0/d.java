package com.alipay.sdk.m.c0;

import O.O;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public final class d {
    public static String a = "";
    public static String b = "";
    public static String c = "";

    public static synchronized void a(String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        a(arrayList);
    }

    public static synchronized void a(String str, String str2, String str3) {
        a = str;
        b = str2;
        c = str3;
    }

    public static synchronized void a(Throwable th) {
        String string;
        ArrayList arrayList = new ArrayList();
        if (th != null) {
            StringWriter stringWriter = new StringWriter();
            th.printStackTrace(new PrintWriter(stringWriter));
            string = stringWriter.toString();
        } else {
            string = "";
        }
        arrayList.add(string);
        a(arrayList);
    }

    public static synchronized void a(List<String> list) {
        if (com.alipay.sdk.m.z.a.a(b) || com.alipay.sdk.m.z.a.a(c)) {
            return;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(c);
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            stringBuffer.append(O.C(", ", it.next()));
        }
        stringBuffer.append("\n");
        try {
            File file = new File(a);
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(a, b);
            if (!file2.exists()) {
                file2.createNewFile();
            }
            FileWriter fileWriter = ((long) stringBuffer.length()) + file2.length() <= 51200 ? new FileWriter(file2, true) : new FileWriter(file2);
            fileWriter.write(stringBuffer.toString());
            fileWriter.flush();
            fileWriter.close();
        } catch (Exception unused) {
        }
    }
}
