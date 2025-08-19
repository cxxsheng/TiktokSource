package com.bef.effectsdk.text;

import android.graphics.Typeface;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.util.Hashtable;
import java.util.LinkedList;

/* loaded from: classes41.dex */
public class FontCache {
    public static Hashtable<String, Typeface> fontCache = new Hashtable<>();
    public static LinkedList<String> lruQueue = new LinkedList<>();

    public static synchronized Typeface getFromFile(String str, String str2) {
        Typeface typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FILE_");
        sb.append(str);
        sb.append("_");
        sb.append(str2);
        String strRelease = StringBuilderCache.release(sb);
        typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile = fontCache.get(strRelease);
        if (typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile == null) {
            try {
                typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile = GlobalProxyLancet.com_bytedance_sysoptimizer_TypeFaceLancet_createFromFile(new File(str, str2));
                if (lruQueue.size() >= 32) {
                    fontCache.remove(lruQueue.removeLast());
                    System.gc();
                }
                fontCache.put(strRelease, typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile);
                lruQueue.addFirst(strRelease);
            } catch (Exception unused) {
                return null;
            }
        } else {
            lruQueue.remove(strRelease);
            lruQueue.addFirst(strRelease);
        }
        return typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile;
    }

    public static synchronized Typeface getFromSystem(String str, int i) {
        Typeface typefaceCreate;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SYSTEM_");
        sb.append(str);
        sb.append("_");
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        typefaceCreate = fontCache.get(strRelease);
        if (typefaceCreate == null) {
            try {
                typefaceCreate = Typeface.create(str, i);
                if (lruQueue.size() >= 32) {
                    fontCache.remove(lruQueue.removeLast());
                    System.gc();
                }
                fontCache.put(strRelease, typefaceCreate);
                lruQueue.addFirst(strRelease);
            } catch (Exception unused) {
                return null;
            }
        } else {
            lruQueue.remove(strRelease);
            lruQueue.addFirst(strRelease);
        }
        return typefaceCreate;
    }
}
