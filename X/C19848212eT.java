package X;

import com.ixigua.downloader.pojo.Task;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.12eT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19848212eT {
    public static C19848212eT LIZIZ;
    public final Map<Task, AsyncTaskC19848012eR> LIZ = new ConcurrentHashMap();

    public static C19848212eT LIZ() {
        if (LIZIZ == null) {
            synchronized (C19848212eT.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C19848212eT();
                }
            }
        }
        return LIZIZ;
    }
}
