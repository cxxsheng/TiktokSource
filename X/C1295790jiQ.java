package X;

import android.content.Context;
import android.text.TextUtils;
import bytedance.io.BdFileSystem;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.effectmanager.common.utils.MD5Utils;
import com.ss.android.ugc.effectmanager.disklrucache.DiskLruCache;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jiQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1295790jiQ<T> {
    public final String LIZ;
    public final InterfaceC1295800jiR<T> LIZIZ;
    public final long LIZJ;
    public final Lazy LIZLLL;

    public final DiskLruCache LIZJ() {
        return (DiskLruCache) this.LIZLLL.getValue();
    }

    public final void LIZ() {
        try {
            LIZJ().delete();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(LIZJ().getDirectory());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.cut2.vef", "cle", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final boolean LJ(String key) {
        DiskLruCache.Snapshot snapshot;
        Intrinsics.checkNotNullParameter(key, "key");
        if (TextUtils.isEmpty(key) || (snapshot = LIZJ().get(MD5Utils.getMD5String(key))) == null) {
            return false;
        }
        snapshot.close();
        return true;
    }

    public final C1295830jiU<T> LIZIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (TextUtils.isEmpty(key)) {
            return null;
        }
        DiskLruCache.Snapshot snapshot = LIZJ().get(MD5Utils.getMD5String(key));
        if (snapshot == null) {
            return null;
        }
        try {
            InputStream inputStream = snapshot.getInputStream(0);
            Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
            C1295830jiU<T> c1295830jiULIZIZ = this.LIZIZ.LIZIZ(inputStream);
            inputStream.close();
            return c1295830jiULIZIZ;
        } finally {
            snapshot.close();
        }
    }

    public C1295790jiQ(Context context, String cacheDir, C1295820jiT cacheWriterAndReader) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cacheDir, "cacheDir");
        Intrinsics.checkNotNullParameter(cacheWriterAndReader, "cacheWriterAndReader");
        this.LIZ = cacheDir;
        this.LIZIZ = cacheWriterAndReader;
        long jLJII = BdFileSystem.LJII(context);
        long j = 52428800;
        if (jLJII <= 52428800) {
            j = 26214400;
            if (jLJII <= 26214400) {
                j = 13107200;
                if (jLJII <= 13107200) {
                    j = 10485760;
                }
            }
        }
        this.LIZJ = j;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, (C1295790jiQ<Object>) 217));
    }

    public final void LIZLLL(String key, C1295830jiU<T> videoFrameData, Function1<? super Boolean, Unit> onInsertFinish) throws IOException {
        OutputStream outputStreamNewOutputStream;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(videoFrameData, "videoFrameData");
        Intrinsics.checkNotNullParameter(onInsertFinish, "onInsertFinish");
        if (TextUtils.isEmpty(key)) {
            onInsertFinish.invoke(Boolean.FALSE);
            return;
        }
        DiskLruCache.Editor editorEdit = null;
        try {
            editorEdit = LIZJ().edit(MD5Utils.getMD5String(key));
            if (editorEdit != null && (outputStreamNewOutputStream = editorEdit.newOutputStream(0)) != null) {
                this.LIZIZ.LIZ(outputStreamNewOutputStream, videoFrameData);
                outputStreamNewOutputStream.flush();
                outputStreamNewOutputStream.close();
                editorEdit.commit();
                onInsertFinish.invoke(Boolean.TRUE);
                LIZJ().flush();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.cut2.vef", "ins", "java/lang/Exception", ProfileManager.VERSION);
            if (editorEdit != null) {
                try {
                    editorEdit.abort();
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.cut2.vef", "ins", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            onInsertFinish.invoke(Boolean.FALSE);
        }
    }
}
