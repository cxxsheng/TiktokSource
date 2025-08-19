package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.log.MiraLogger;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import java.util.Iterator;
import java.util.LinkedList;

/* renamed from: X.1Fl9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2320201Fl9 {
    public static final String LIZJ;
    public static volatile C2320201Fl9 LIZLLL;
    public final LinkedList<C2320321FlL> LIZ = new LinkedList<>();
    public final Context LIZIZ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("morpheus-");
        sb.append(C2320201Fl9.class.getSimpleName());
        LIZJ = StringBuilderCache.release(sb);
    }

    public C2320201Fl9(Context context) {
        this.LIZIZ = context;
    }

    public static C2320201Fl9 LIZJ(Context context) {
        if (LIZLLL == null) {
            synchronized (C2320201Fl9.class) {
                if (LIZLLL == null) {
                    LIZLLL = new C2320201Fl9(context);
                }
            }
        }
        return LIZLLL;
    }

    public final void LIZ(Integer num) {
        Iterator<C2320321FlL> it = this.LIZ.iterator();
        while (it.hasNext()) {
            if (it.next().LIZ == num.intValue()) {
                return;
            }
        }
        this.LIZ.add(new C2320321FlL(num.intValue()));
        Downloader.getInstance(this.LIZIZ).pause(num.intValue());
    }

    public final void LIZIZ(Integer num) {
        Iterator<C2320321FlL> it = this.LIZ.iterator();
        while (it.hasNext()) {
            C2320321FlL next = it.next();
            if (next.LIZ == num.intValue()) {
                next.LIZIZ = true;
                String str = LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("doResume resumeLock: id=");
                sb.append(num);
                MiraLogger.LIZ(str, StringBuilderCache.release(sb));
                return;
            }
        }
        String str2 = LIZJ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("doResume : id=");
        sb2.append(num);
        MiraLogger.LIZ(str2, StringBuilderCache.release(sb2));
        Downloader.getInstance(this.LIZIZ).resume(num.intValue());
    }
}
