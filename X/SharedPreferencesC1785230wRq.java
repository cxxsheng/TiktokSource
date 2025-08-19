package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.monitor.BdpAppMonitor;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bdp.bdpbase.util.TmpBufPool;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.RandomAccessFile;
import java.io.StringWriter;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.spi.AbstractInterruptibleChannel;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0wRq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class SharedPreferencesC1785230wRq implements SharedPreferences {
    public static final ReadWriteLock f = new ReentrantReadWriteLock();
    public final File a;
    public final File b;
    public final File c;
    public final ByteBuffer d;
    public SharedPreferencesEditorC1785240wRr e;

    /* JADX WARN: Type inference failed for: r4v0, types: [X.0wRr] */
    @Override // android.content.SharedPreferences
    public final SharedPreferences.Editor edit() {
        if (this.e == null) {
            synchronized (SharedPreferencesC1785230wRq.class) {
                final File file = this.a;
                final File file2 = this.c;
                final File file3 = this.b;
                final ByteBuffer byteBuffer = this.d;
                this.e = new SharedPreferences.Editor(file, file2, file3, byteBuffer) { // from class: X.0wRr
                    public File LIZ;
                    public final File LIZIZ;
                    public final File LIZJ;
                    public final ByteBuffer LIZLLL;

                    @Override // android.content.SharedPreferences.Editor
                    public final void apply() {
                    }

                    @Override // android.content.SharedPreferences.Editor
                    public final boolean commit() {
                        return true;
                    }

                    @Override // android.content.SharedPreferences.Editor
                    public final SharedPreferences.Editor clear() throws Throwable {
                        RandomAccessFile randomAccessFile;
                        FileChannel channel;
                        ((ReentrantReadWriteLock) SharedPreferencesC1785230wRq.f).writeLock().lock();
                        try {
                            try {
                                randomAccessFile = new RandomAccessFile(this.LIZJ, "rw");
                            } catch (Throwable th) {
                                th = th;
                            }
                            try {
                                channel = randomAccessFile.getChannel();
                                try {
                                    channel.lock();
                                    SharedPreferencesC1785230wRq.LJ(this.LIZ, "");
                                    LIZIZ(this.LIZ, this.LIZIZ);
                                    this.LIZ = SharedPreferencesC1785230wRq.LIZ(this.LIZ.getPath(), true);
                                } catch (FileNotFoundException e) {
                                    e = e;
                                    CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.ut.pro8", "cle", "java/io/FileNotFoundException", ProfileManager.VERSION);
                                    BdpLogger.e("ProcessSafeKVStorage", e);
                                    BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 4, SharedPreferencesC1785230wRq.LIZIZ(e));
                                    try {
                                        channel.close();
                                        randomAccessFile.close();
                                    } catch (IOException | NullPointerException e2) {
                                        e = e2;
                                        CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.ut.pro8", "cle", "java/lang/NullPointerException", ProfileManager.VERSION);
                                        BdpLogger.e("ProcessSafeKVStorage", e);
                                        BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, SharedPreferencesC1785230wRq.LIZIZ(e));
                                        ((ReentrantReadWriteLock) SharedPreferencesC1785230wRq.f).writeLock().unlock();
                                        return this;
                                    }
                                    ((ReentrantReadWriteLock) SharedPreferencesC1785230wRq.f).writeLock().unlock();
                                    return this;
                                } catch (IOException e3) {
                                    e = e3;
                                    CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.ut.pro8", "cle", "java/io/IOException", ProfileManager.VERSION);
                                    BdpLogger.e("ProcessSafeKVStorage", e);
                                    BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, SharedPreferencesC1785230wRq.LIZIZ(e));
                                    try {
                                        channel.close();
                                        randomAccessFile.close();
                                    } catch (IOException | NullPointerException e4) {
                                        e = e4;
                                        CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.ut.pro8", "cle", "java/lang/NullPointerException", ProfileManager.VERSION);
                                        BdpLogger.e("ProcessSafeKVStorage", e);
                                        BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, SharedPreferencesC1785230wRq.LIZIZ(e));
                                        ((ReentrantReadWriteLock) SharedPreferencesC1785230wRq.f).writeLock().unlock();
                                        return this;
                                    }
                                    ((ReentrantReadWriteLock) SharedPreferencesC1785230wRq.f).writeLock().unlock();
                                    return this;
                                }
                                try {
                                    channel.close();
                                    randomAccessFile.close();
                                } catch (IOException | NullPointerException e5) {
                                    e = e5;
                                    CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.ut.pro8", "cle", "java/lang/NullPointerException", ProfileManager.VERSION);
                                    BdpLogger.e("ProcessSafeKVStorage", e);
                                    BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, SharedPreferencesC1785230wRq.LIZIZ(e));
                                    ((ReentrantReadWriteLock) SharedPreferencesC1785230wRq.f).writeLock().unlock();
                                    return this;
                                }
                            } catch (FileNotFoundException e6) {
                                e = e6;
                                channel = null;
                            } catch (IOException e7) {
                                e = e7;
                                channel = null;
                            } catch (Throwable th2) {
                                th = th2;
                                channel = null;
                                try {
                                    channel.close();
                                    randomAccessFile.close();
                                } catch (IOException | NullPointerException e8) {
                                    CatcherTrace.reportThrowable(e8, "c.b.bd.app.ba.ut.pro8", "cle", "java/lang/NullPointerException", ProfileManager.VERSION);
                                    BdpLogger.e("ProcessSafeKVStorage", e8);
                                    BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, SharedPreferencesC1785230wRq.LIZIZ(e8));
                                }
                                ((ReentrantReadWriteLock) SharedPreferencesC1785230wRq.f).writeLock().unlock();
                                throw th;
                            }
                        } catch (FileNotFoundException e9) {
                            e = e9;
                            randomAccessFile = null;
                            channel = null;
                        } catch (IOException e10) {
                            e = e10;
                            randomAccessFile = null;
                            channel = null;
                        } catch (Throwable th3) {
                            th = th3;
                            randomAccessFile = null;
                            channel = null;
                        }
                        ((ReentrantReadWriteLock) SharedPreferencesC1785230wRq.f).writeLock().unlock();
                        return this;
                    }

                    @Override // android.content.SharedPreferences.Editor
                    public final SharedPreferences.Editor remove(String str) throws Throwable {
                        RandomAccessFile randomAccessFile;
                        AbstractInterruptibleChannel abstractInterruptibleChannel;
                        FileChannel channel;
                        ((ReentrantReadWriteLock) SharedPreferencesC1785230wRq.f).writeLock().lock();
                        try {
                            try {
                                randomAccessFile = new RandomAccessFile(this.LIZJ, "rw");
                            } catch (Throwable th) {
                                th = th;
                            }
                            try {
                                channel = randomAccessFile.getChannel();
                                try {
                                    try {
                                        channel.lock();
                                        String strLIZLLL = SharedPreferencesC1785230wRq.LIZLLL(this.LIZIZ, this.LIZLLL);
                                        JSONObject jSONObject = new JSONObject();
                                        if (!TextUtils.isEmpty(strLIZLLL)) {
                                            try {
                                                jSONObject = new JSONObject(strLIZLLL);
                                            } catch (JSONException e) {
                                                CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.ut.pro8", "rem", "org/json/JSONException", ProfileManager.VERSION);
                                                BdpLogger.e("ProcessSafeKVStorage", e);
                                                if (SharedPreferencesC1785230wRq.LJ(this.LIZ, "")) {
                                                    LIZIZ(this.LIZ, this.LIZIZ);
                                                    this.LIZ = SharedPreferencesC1785230wRq.LIZ(this.LIZ.getPath(), true);
                                                }
                                                BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 7, SharedPreferencesC1785230wRq.LIZIZ(e));
                                            }
                                        }
                                        jSONObject.remove(str);
                                        if (SharedPreferencesC1785230wRq.LJ(this.LIZ, jSONObject.toString(2))) {
                                            LIZIZ(this.LIZ, this.LIZIZ);
                                            this.LIZ = SharedPreferencesC1785230wRq.LIZ(this.LIZ.getPath(), true);
                                        }
                                    } catch (JSONException e2) {
                                        e = e2;
                                        CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.ut.pro8", "rem", "java/io/IOException", ProfileManager.VERSION);
                                        BdpLogger.e("ProcessSafeKVStorage", e);
                                        BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, SharedPreferencesC1785230wRq.LIZIZ(e));
                                        try {
                                            channel.close();
                                            randomAccessFile.close();
                                        } catch (IOException | NullPointerException e3) {
                                            e = e3;
                                            CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.ut.pro8", "rem", "java/lang/NullPointerException", ProfileManager.VERSION);
                                            BdpLogger.e("ProcessSafeKVStorage", e);
                                            BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, SharedPreferencesC1785230wRq.LIZIZ(e));
                                            ((ReentrantReadWriteLock) SharedPreferencesC1785230wRq.f).writeLock().unlock();
                                            return this;
                                        }
                                        ((ReentrantReadWriteLock) SharedPreferencesC1785230wRq.f).writeLock().unlock();
                                        return this;
                                    }
                                } catch (FileNotFoundException e4) {
                                    e = e4;
                                    CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.ut.pro8", "rem", "java/io/FileNotFoundException", ProfileManager.VERSION);
                                    BdpLogger.e("ProcessSafeKVStorage", e);
                                    BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 4, SharedPreferencesC1785230wRq.LIZIZ(e));
                                    try {
                                        channel.close();
                                        randomAccessFile.close();
                                    } catch (IOException | NullPointerException e5) {
                                        e = e5;
                                        CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.ut.pro8", "rem", "java/lang/NullPointerException", ProfileManager.VERSION);
                                        BdpLogger.e("ProcessSafeKVStorage", e);
                                        BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, SharedPreferencesC1785230wRq.LIZIZ(e));
                                        ((ReentrantReadWriteLock) SharedPreferencesC1785230wRq.f).writeLock().unlock();
                                        return this;
                                    }
                                    ((ReentrantReadWriteLock) SharedPreferencesC1785230wRq.f).writeLock().unlock();
                                    return this;
                                } catch (IOException e6) {
                                    e = e6;
                                    CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.ut.pro8", "rem", "java/io/IOException", ProfileManager.VERSION);
                                    BdpLogger.e("ProcessSafeKVStorage", e);
                                    BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, SharedPreferencesC1785230wRq.LIZIZ(e));
                                    channel.close();
                                    randomAccessFile.close();
                                    ((ReentrantReadWriteLock) SharedPreferencesC1785230wRq.f).writeLock().unlock();
                                    return this;
                                }
                                try {
                                    channel.close();
                                    randomAccessFile.close();
                                } catch (IOException | NullPointerException e7) {
                                    e = e7;
                                    CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.ut.pro8", "rem", "java/lang/NullPointerException", ProfileManager.VERSION);
                                    BdpLogger.e("ProcessSafeKVStorage", e);
                                    BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, SharedPreferencesC1785230wRq.LIZIZ(e));
                                    ((ReentrantReadWriteLock) SharedPreferencesC1785230wRq.f).writeLock().unlock();
                                    return this;
                                }
                            } catch (FileNotFoundException e8) {
                                e = e8;
                                channel = null;
                            } catch (IOException e9) {
                                e = e9;
                                channel = null;
                                CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.ut.pro8", "rem", "java/io/IOException", ProfileManager.VERSION);
                                BdpLogger.e("ProcessSafeKVStorage", e);
                                BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, SharedPreferencesC1785230wRq.LIZIZ(e));
                                channel.close();
                                randomAccessFile.close();
                                ((ReentrantReadWriteLock) SharedPreferencesC1785230wRq.f).writeLock().unlock();
                                return this;
                            } catch (JSONException e10) {
                                e = e10;
                                channel = null;
                                CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.ut.pro8", "rem", "java/io/IOException", ProfileManager.VERSION);
                                BdpLogger.e("ProcessSafeKVStorage", e);
                                BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, SharedPreferencesC1785230wRq.LIZIZ(e));
                                channel.close();
                                randomAccessFile.close();
                                ((ReentrantReadWriteLock) SharedPreferencesC1785230wRq.f).writeLock().unlock();
                                return this;
                            } catch (Throwable th2) {
                                th = th2;
                                abstractInterruptibleChannel = null;
                                try {
                                    abstractInterruptibleChannel.close();
                                    randomAccessFile.close();
                                } catch (IOException | NullPointerException e11) {
                                    CatcherTrace.reportThrowable(e11, "c.b.bd.app.ba.ut.pro8", "rem", "java/lang/NullPointerException", ProfileManager.VERSION);
                                    BdpLogger.e("ProcessSafeKVStorage", e11);
                                    BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, SharedPreferencesC1785230wRq.LIZIZ(e11));
                                }
                                ((ReentrantReadWriteLock) SharedPreferencesC1785230wRq.f).writeLock().unlock();
                                throw th;
                            }
                        } catch (FileNotFoundException e12) {
                            e = e12;
                            randomAccessFile = null;
                            channel = null;
                        } catch (IOException e13) {
                            e = e13;
                            randomAccessFile = null;
                            channel = null;
                            CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.ut.pro8", "rem", "java/io/IOException", ProfileManager.VERSION);
                            BdpLogger.e("ProcessSafeKVStorage", e);
                            BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, SharedPreferencesC1785230wRq.LIZIZ(e));
                            channel.close();
                            randomAccessFile.close();
                            ((ReentrantReadWriteLock) SharedPreferencesC1785230wRq.f).writeLock().unlock();
                            return this;
                        } catch (JSONException e14) {
                            e = e14;
                            randomAccessFile = null;
                            channel = null;
                            CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.ut.pro8", "rem", "java/io/IOException", ProfileManager.VERSION);
                            BdpLogger.e("ProcessSafeKVStorage", e);
                            BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, SharedPreferencesC1785230wRq.LIZIZ(e));
                            channel.close();
                            randomAccessFile.close();
                            ((ReentrantReadWriteLock) SharedPreferencesC1785230wRq.f).writeLock().unlock();
                            return this;
                        } catch (Throwable th3) {
                            th = th3;
                            randomAccessFile = null;
                            abstractInterruptibleChannel = null;
                        }
                        ((ReentrantReadWriteLock) SharedPreferencesC1785230wRq.f).writeLock().unlock();
                        return this;
                    }

                    @Override // android.content.SharedPreferences.Editor
                    public final SharedPreferences.Editor putString(String str, String str2) throws Throwable {
                        LIZ(str, str2);
                        return this;
                    }

                    @Override // android.content.SharedPreferences.Editor
                    public final SharedPreferences.Editor putStringSet(String str, Set<String> set) throws Throwable {
                        LIZ(str, set);
                        return this;
                    }

                    @Override // android.content.SharedPreferences.Editor
                    public final SharedPreferences.Editor putBoolean(String str, boolean z) throws Throwable {
                        LIZ(str, Boolean.valueOf(z));
                        return this;
                    }

                    @Override // android.content.SharedPreferences.Editor
                    public final SharedPreferences.Editor putLong(String str, long j) throws Throwable {
                        LIZ(str, Long.valueOf(j));
                        return this;
                    }

                    @Override // android.content.SharedPreferences.Editor
                    public final SharedPreferences.Editor putFloat(String str, float f2) throws Throwable {
                        LIZ(str, Double.valueOf(f2));
                        return this;
                    }

                    @Override // android.content.SharedPreferences.Editor
                    public final SharedPreferences.Editor putInt(String str, int i) throws Throwable {
                        LIZ(str, Long.valueOf(i));
                        return this;
                    }

                    public static void LIZIZ(File file4, File file5) {
                        if (file4.renameTo(file5)) {
                            BdpLogger.d("ProcessSafeKVStorage", "Rename successfully without deleting.");
                        } else if (file5.exists() && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file5) && file4.renameTo(file5)) {
                            BdpLogger.d("ProcessSafeKVStorage", "Rename successfully with deleting.");
                        } else {
                            BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 6, null);
                        }
                    }

                    /* JADX WARN: Removed duplicated region for block: B:17:0x0081 A[Catch: JSONException -> 0x00dd, IOException -> 0x00df, FileNotFoundException -> 0x00e1, all -> 0x0185, TryCatch #2 {all -> 0x0185, blocks: (B:5:0x0028, B:8:0x0042, B:15:0x007b, B:17:0x0081, B:18:0x008c, B:20:0x0092, B:21:0x0098, B:23:0x009d, B:25:0x00ae, B:26:0x00b1, B:28:0x00be, B:24:0x00aa, B:10:0x0049, B:12:0x005d, B:13:0x0071, B:50:0x00f5, B:60:0x012d), top: B:79:0x0019 }] */
                    /* JADX WARN: Removed duplicated region for block: B:24:0x00aa A[Catch: JSONException -> 0x00dd, IOException -> 0x00df, FileNotFoundException -> 0x00e1, all -> 0x0185, TryCatch #2 {all -> 0x0185, blocks: (B:5:0x0028, B:8:0x0042, B:15:0x007b, B:17:0x0081, B:18:0x008c, B:20:0x0092, B:21:0x0098, B:23:0x009d, B:25:0x00ae, B:26:0x00b1, B:28:0x00be, B:24:0x00aa, B:10:0x0049, B:12:0x005d, B:13:0x0071, B:50:0x00f5, B:60:0x012d), top: B:79:0x0019 }] */
                    /* JADX WARN: Removed duplicated region for block: B:28:0x00be A[Catch: JSONException -> 0x00dd, IOException -> 0x00df, FileNotFoundException -> 0x00e1, all -> 0x0185, TRY_LEAVE, TryCatch #2 {all -> 0x0185, blocks: (B:5:0x0028, B:8:0x0042, B:15:0x007b, B:17:0x0081, B:18:0x008c, B:20:0x0092, B:21:0x0098, B:23:0x009d, B:25:0x00ae, B:26:0x00b1, B:28:0x00be, B:24:0x00aa, B:10:0x0049, B:12:0x005d, B:13:0x0071, B:50:0x00f5, B:60:0x012d), top: B:79:0x0019 }] */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final <T> void LIZ(java.lang.String r19, T r20) throws java.lang.Throwable {
                        /*
                            Method dump skipped, instructions count: 437
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.SharedPreferencesEditorC1785240wRr.LIZ(java.lang.String, java.lang.Object):void");
                    }

                    {
                        this.LIZ = file;
                        this.LIZIZ = file2;
                        this.LIZJ = file3;
                        this.LIZLLL = byteBuffer;
                    }
                };
            }
        }
        return this.e;
    }

    @Override // android.content.SharedPreferences
    public final Map<String, ?> getAll() throws Throwable {
        FileInputStream fileInputStream;
        FileChannel channel;
        ((ReentrantReadWriteLock) f).writeLock().lock();
        HashMap map = new HashMap();
        try {
            try {
                fileInputStream = new FileInputStream(this.b);
            } catch (Throwable th) {
                th = th;
                try {
                    abstractInterruptibleChannel.close();
                    fileInputStream.close();
                } catch (IOException | NullPointerException e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.ut.pro5", "gal", "java/lang/NullPointerException", ProfileManager.VERSION);
                    BdpLogger.e("ProcessSafeKVStorage", e);
                    BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, LIZIZ(e));
                }
                ((ReentrantReadWriteLock) f).writeLock().unlock();
                throw th;
            }
            try {
                channel = fileInputStream.getChannel();
                try {
                    channel.lock(0L, Long.MAX_VALUE, true);
                    String strLIZLLL = LIZLLL(this.c, this.d);
                    if (!TextUtils.isEmpty(strLIZLLL)) {
                        JSONObject jSONObject = new JSONObject(strLIZLLL);
                        Iterator<String> itKeys = jSONObject.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            Object obj = jSONObject.get(next);
                            if (obj instanceof JSONObject) {
                                HashSet hashSet = new HashSet();
                                Iterator<String> itKeys2 = ((JSONObject) obj).keys();
                                while (itKeys2.hasNext()) {
                                    hashSet.add(itKeys2.next());
                                }
                                map.put(next, hashSet);
                            } else {
                                map.put(next, obj);
                            }
                        }
                    }
                    try {
                        channel.close();
                        fileInputStream.close();
                    } catch (IOException | NullPointerException e2) {
                        e = e2;
                        CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.ut.pro5", "gal", "java/lang/NullPointerException", ProfileManager.VERSION);
                        BdpLogger.e("ProcessSafeKVStorage", e);
                        BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, LIZIZ(e));
                        ((ReentrantReadWriteLock) f).writeLock().unlock();
                        return map;
                    }
                } catch (FileNotFoundException e3) {
                    e = e3;
                    CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.ut.pro5", "gal", "java/io/FileNotFoundException", ProfileManager.VERSION);
                    BdpLogger.e("ProcessSafeKVStorage", e);
                    BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 4, LIZIZ(e));
                    try {
                        channel.close();
                        fileInputStream.close();
                    } catch (IOException | NullPointerException e4) {
                        e = e4;
                        CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.ut.pro5", "gal", "java/lang/NullPointerException", ProfileManager.VERSION);
                        BdpLogger.e("ProcessSafeKVStorage", e);
                        BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, LIZIZ(e));
                        ((ReentrantReadWriteLock) f).writeLock().unlock();
                        return map;
                    }
                    ((ReentrantReadWriteLock) f).writeLock().unlock();
                    return map;
                } catch (IOException e5) {
                    e = e5;
                    CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.ut.pro5", "gal", "java/io/IOException", ProfileManager.VERSION);
                    BdpLogger.e("ProcessSafeKVStorage", e);
                    BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, LIZIZ(e));
                    try {
                        channel.close();
                        fileInputStream.close();
                    } catch (IOException | NullPointerException e6) {
                        e = e6;
                        CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.ut.pro5", "gal", "java/lang/NullPointerException", ProfileManager.VERSION);
                        BdpLogger.e("ProcessSafeKVStorage", e);
                        BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, LIZIZ(e));
                        ((ReentrantReadWriteLock) f).writeLock().unlock();
                        return map;
                    }
                    ((ReentrantReadWriteLock) f).writeLock().unlock();
                    return map;
                } catch (JSONException e7) {
                    e = e7;
                    CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.ut.pro5", "gal", "java/io/IOException", ProfileManager.VERSION);
                    BdpLogger.e("ProcessSafeKVStorage", e);
                    BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, LIZIZ(e));
                    channel.close();
                    fileInputStream.close();
                    ((ReentrantReadWriteLock) f).writeLock().unlock();
                    return map;
                }
            } catch (FileNotFoundException e8) {
                e = e8;
                channel = null;
                CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.ut.pro5", "gal", "java/io/FileNotFoundException", ProfileManager.VERSION);
                BdpLogger.e("ProcessSafeKVStorage", e);
                BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 4, LIZIZ(e));
                channel.close();
                fileInputStream.close();
                ((ReentrantReadWriteLock) f).writeLock().unlock();
                return map;
            } catch (IOException e9) {
                e = e9;
                channel = null;
                CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.ut.pro5", "gal", "java/io/IOException", ProfileManager.VERSION);
                BdpLogger.e("ProcessSafeKVStorage", e);
                BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, LIZIZ(e));
                channel.close();
                fileInputStream.close();
                ((ReentrantReadWriteLock) f).writeLock().unlock();
                return map;
            } catch (JSONException e10) {
                e = e10;
                channel = null;
                CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.ut.pro5", "gal", "java/io/IOException", ProfileManager.VERSION);
                BdpLogger.e("ProcessSafeKVStorage", e);
                BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, LIZIZ(e));
                channel.close();
                fileInputStream.close();
                ((ReentrantReadWriteLock) f).writeLock().unlock();
                return map;
            } catch (Throwable th2) {
                th = th2;
                AbstractInterruptibleChannel abstractInterruptibleChannel = null;
                abstractInterruptibleChannel.close();
                fileInputStream.close();
                ((ReentrantReadWriteLock) f).writeLock().unlock();
                throw th;
            }
        } catch (FileNotFoundException e11) {
            e = e11;
            fileInputStream = null;
        } catch (IOException e12) {
            e = e12;
            fileInputStream = null;
            channel = null;
            CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.ut.pro5", "gal", "java/io/IOException", ProfileManager.VERSION);
            BdpLogger.e("ProcessSafeKVStorage", e);
            BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, LIZIZ(e));
            channel.close();
            fileInputStream.close();
            ((ReentrantReadWriteLock) f).writeLock().unlock();
            return map;
        } catch (JSONException e13) {
            e = e13;
            fileInputStream = null;
            channel = null;
            CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.ut.pro5", "gal", "java/io/IOException", ProfileManager.VERSION);
            BdpLogger.e("ProcessSafeKVStorage", e);
            BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, LIZIZ(e));
            channel.close();
            fileInputStream.close();
            ((ReentrantReadWriteLock) f).writeLock().unlock();
            return map;
        } catch (Throwable th3) {
            th = th3;
            fileInputStream = null;
        }
        ((ReentrantReadWriteLock) f).writeLock().unlock();
        return map;
    }

    @Override // android.content.SharedPreferences
    public final void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        BdpLogger.logOrThrow("ProcessSafeKVStorage", new UnsupportedOperationException("多进程KV存储不支持registerOnSharedPreferenceChangeListener方法"));
    }

    @Override // android.content.SharedPreferences
    public final void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        BdpLogger.logOrThrow("ProcessSafeKVStorage", new UnsupportedOperationException("多进程KV存储不支持unregisterOnSharedPreferenceChangeListener方法"));
    }

    public static JSONObject LIZIZ(Exception exc) throws JSONException {
        StringWriter stringWriter = new StringWriter();
        exc.printStackTrace(new PrintWriter(stringWriter));
        String string = stringWriter.toString();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("bdp_kv_err_msg", string);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.ut.pro5", "csdkmol", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0054  */
    @Override // android.content.SharedPreferences
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean contains(java.lang.String r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.SharedPreferencesC1785230wRq.contains(java.lang.String):boolean");
    }

    @Override // android.content.SharedPreferences
    public final String getString(String str, String str2) {
        return (String) LIZJ(str, str2, String.class);
    }

    @Override // android.content.SharedPreferences
    public final Set<String> getStringSet(String str, Set<String> set) {
        return (Set) LIZJ(str, set, Set.class);
    }

    @Override // android.content.SharedPreferences
    public final boolean getBoolean(String str, boolean z) {
        return ((Boolean) LIZJ(str, Boolean.valueOf(z), Boolean.class)).booleanValue();
    }

    @Override // android.content.SharedPreferences
    public final float getFloat(String str, float f2) {
        return (float) ((Double) LIZJ(str, Double.valueOf(f2), Double.class)).doubleValue();
    }

    @Override // android.content.SharedPreferences
    public final int getInt(String str, int i) {
        return (int) ((Long) LIZJ(str, Long.valueOf(i), Long.class)).longValue();
    }

    @Override // android.content.SharedPreferences
    public final long getLong(String str, long j) {
        return ((Long) LIZJ(str, Long.valueOf(j), Long.class)).longValue();
    }

    public static File LIZ(String str, boolean z) {
        File file = new File(str);
        try {
            if (!IOUtils.mkdirs(file.getParentFile())) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("createParentFile failed. file=");
                sb.append(file);
                BdpLogger.e("ProcessSafeKVStorage", StringBuilderCache.release(sb));
            }
            if (!z) {
                if (file.exists()) {
                    return file;
                }
            } else if (file.exists()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            }
            if (!file.createNewFile()) {
                BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 1, LIZIZ(new Exception("Unknown reason.")));
                return file;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.ut.pro5", "cfi", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("ProcessSafeKVStorage", e);
            BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 1, LIZIZ(e));
        }
        return file;
    }

    public SharedPreferencesC1785230wRq(Context context, String str) {
        context.getApplicationContext();
        this.d = ByteBuffer.allocateDirect(8192);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getAbsolutePath());
        String str2 = File.separator;
        sb.append(str2);
        sb.append("multi_process_sp");
        sb.append(str2);
        sb.append(str);
        sb.append(".tmp");
        this.a = LIZ(StringBuilderCache.release(sb), true);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getAbsolutePath());
        sb2.append(str2);
        sb2.append("multi_process_sp");
        sb2.append(str2);
        sb2.append(str);
        sb2.append(".json");
        this.c = LIZ(StringBuilderCache.release(sb2), false);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getAbsolutePath());
        sb3.append(str2);
        sb3.append("multi_process_sp");
        sb3.append(str2);
        sb3.append(str);
        sb3.append(".lock");
        this.b = LIZ(StringBuilderCache.release(sb3), true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v5 */
    public static String LIZLLL(File file, ByteBuffer byteBuffer) throws Throwable {
        FileInputStream fileInputStream;
        FileChannel channel;
        byte[] bArrObtainBytes;
        try {
            try {
                fileInputStream = new FileInputStream(file);
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e) {
            e = e;
            fileInputStream = null;
            channel = null;
        } catch (Throwable th2) {
            th = th2;
            fileInputStream = null;
            channel = null;
        }
        try {
            channel = fileInputStream.getChannel();
            try {
                channel.position(0L);
                bArrObtainBytes = TmpBufPool.obtainBytes((int) channel.size());
                int i = 0;
                while (true) {
                    try {
                        int i2 = channel.read(byteBuffer);
                        if (i2 != -1) {
                            byteBuffer.rewind();
                            byteBuffer.get(bArrObtainBytes, i, i2);
                            i += i2;
                            byteBuffer.clear();
                        } else {
                            String str = new String(bArrObtainBytes, 0, i, "utf-8");
                            TmpBufPool.recycleBytes(bArrObtainBytes);
                            try {
                                channel.close();
                                fileInputStream.close();
                                return str;
                            } catch (IOException | NullPointerException e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.bd.app.ba.ut.pro5", "reastrffi", "java/lang/NullPointerException", ProfileManager.VERSION);
                                BdpLogger.e("ProcessSafeKVStorage", e2);
                                BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, LIZIZ(e2));
                                return str;
                            }
                        }
                    } catch (Exception e3) {
                        e = e3;
                        CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.ut.pro5", "reastrffi", "java/lang/Exception", ProfileManager.VERSION);
                        BdpLogger.e("ProcessSafeKVStorage", e);
                        BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 2, LIZIZ(e));
                        TmpBufPool.recycleBytes(bArrObtainBytes);
                        try {
                            channel.close();
                            fileInputStream.close();
                            return "";
                        } catch (IOException | NullPointerException e4) {
                            CatcherTrace.reportThrowable(e4, "c.b.bd.app.ba.ut.pro5", "reastrffi", "java/lang/NullPointerException", ProfileManager.VERSION);
                            BdpLogger.e("ProcessSafeKVStorage", e4);
                            BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, LIZIZ(e4));
                            return "";
                        }
                    }
                }
            } catch (Exception e5) {
                e = e5;
                bArrObtainBytes = null;
            } catch (Throwable th3) {
                th = th3;
                file = 0;
                TmpBufPool.recycleBytes(file);
                try {
                    channel.close();
                    fileInputStream.close();
                    throw th;
                } catch (IOException | NullPointerException e6) {
                    CatcherTrace.reportThrowable(e6, "c.b.bd.app.ba.ut.pro5", "reastrffi", "java/lang/NullPointerException", ProfileManager.VERSION);
                    BdpLogger.e("ProcessSafeKVStorage", e6);
                    BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, LIZIZ(e6));
                    throw th;
                }
            }
        } catch (Exception e7) {
            e = e7;
            channel = null;
            bArrObtainBytes = null;
            CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.ut.pro5", "reastrffi", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("ProcessSafeKVStorage", e);
            BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 2, LIZIZ(e));
            TmpBufPool.recycleBytes(bArrObtainBytes);
            channel.close();
            fileInputStream.close();
            return "";
        } catch (Throwable th4) {
            th = th4;
            channel = null;
            file = 0;
            TmpBufPool.recycleBytes(file);
            channel.close();
            fileInputStream.close();
            throw th;
        }
    }

    public static boolean LJ(File file, String str) throws Throwable {
        FileChannel channel;
        RandomAccessFile randomAccessFile;
        try {
            randomAccessFile = new RandomAccessFile(file, "rw");
        } catch (IOException e) {
            e = e;
            channel = null;
            randomAccessFile = null;
        } catch (Throwable th) {
            th = th;
            channel = null;
            randomAccessFile = null;
        }
        try {
            channel = randomAccessFile.getChannel();
            try {
                try {
                    channel.position(0L);
                    ByteBuffer byteBufferWrap = ByteBuffer.wrap(str.getBytes(Charset.forName("utf-8")));
                    while (byteBufferWrap.remaining() > 0) {
                        channel.write(byteBufferWrap);
                    }
                    try {
                        channel.close();
                        randomAccessFile.close();
                        return true;
                    } catch (IOException | NullPointerException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.bd.app.ba.ut.pro5", "wrstrtfi", "java/lang/NullPointerException", ProfileManager.VERSION);
                        BdpLogger.e("ProcessSafeKVStorage", e2);
                        BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, LIZIZ(e2));
                        return true;
                    }
                } catch (IOException e3) {
                    e = e3;
                    CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.ut.pro5", "wrstrtfi", "java/io/IOException", ProfileManager.VERSION);
                    BdpLogger.e("ProcessSafeKVStorage", e);
                    BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 3, LIZIZ(e));
                    try {
                        channel.close();
                        randomAccessFile.close();
                        return false;
                    } catch (IOException | NullPointerException e4) {
                        CatcherTrace.reportThrowable(e4, "c.b.bd.app.ba.ut.pro5", "wrstrtfi", "java/lang/NullPointerException", ProfileManager.VERSION);
                        BdpLogger.e("ProcessSafeKVStorage", e4);
                        BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, LIZIZ(e4));
                        return false;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                try {
                    channel.close();
                    randomAccessFile.close();
                    throw th;
                } catch (IOException | NullPointerException e5) {
                    CatcherTrace.reportThrowable(e5, "c.b.bd.app.ba.ut.pro5", "wrstrtfi", "java/lang/NullPointerException", ProfileManager.VERSION);
                    BdpLogger.e("ProcessSafeKVStorage", e5);
                    BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, LIZIZ(e5));
                    throw th;
                }
            }
        } catch (IOException e6) {
            e = e6;
            channel = null;
        } catch (Throwable th3) {
            th = th3;
            channel = null;
            channel.close();
            randomAccessFile.close();
            throw th;
        }
    }

    public final <T> T LIZJ(String str, T t2, Class<T> cls) throws Throwable {
        FileInputStream fileInputStream;
        AbstractInterruptibleChannel abstractInterruptibleChannel;
        FileChannel channel;
        ((ReentrantReadWriteLock) f).writeLock().lock();
        try {
            try {
                fileInputStream = new FileInputStream(this.b);
            } catch (Throwable th) {
                th = th;
            }
        } catch (FileNotFoundException e) {
            e = e;
            fileInputStream = null;
            channel = null;
        } catch (IOException e2) {
            e = e2;
            fileInputStream = null;
            channel = null;
            CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.ut.pro5", "gt", "java/io/IOException", ProfileManager.VERSION);
            BdpLogger.e("ProcessSafeKVStorage", e);
            BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, LIZIZ(e));
            try {
                channel.close();
                fileInputStream.close();
            } catch (IOException | NullPointerException e3) {
                e = e3;
                CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.ut.pro5", "gt", "java/lang/NullPointerException", ProfileManager.VERSION);
                BdpLogger.e("ProcessSafeKVStorage", e);
                BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, LIZIZ(e));
                ((ReentrantReadWriteLock) f).writeLock().unlock();
                return t2;
            }
            ((ReentrantReadWriteLock) f).writeLock().unlock();
            return t2;
        } catch (JSONException e4) {
            e = e4;
            fileInputStream = null;
            channel = null;
            CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.ut.pro5", "gt", "java/io/IOException", ProfileManager.VERSION);
            BdpLogger.e("ProcessSafeKVStorage", e);
            BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, LIZIZ(e));
            channel.close();
            fileInputStream.close();
            ((ReentrantReadWriteLock) f).writeLock().unlock();
            return t2;
        } catch (Throwable th2) {
            th = th2;
            fileInputStream = null;
            abstractInterruptibleChannel = null;
        }
        try {
            channel = fileInputStream.getChannel();
            try {
                channel.lock(0L, Long.MAX_VALUE, true);
                String strLIZLLL = LIZLLL(this.c, this.d);
                if (!TextUtils.isEmpty(strLIZLLL)) {
                    JSONObject jSONObject = new JSONObject(strLIZLLL);
                    if (jSONObject.has(str)) {
                        Object obj = jSONObject.get(str);
                        if (cls == Set.class && (obj instanceof JSONObject)) {
                            HashSet hashSet = new HashSet();
                            Iterator<String> itKeys = ((JSONObject) obj).keys();
                            while (itKeys.hasNext()) {
                                hashSet.add(itKeys.next());
                            }
                            t2 = cls.cast(hashSet);
                        } else if (cls != Integer.class && cls != Long.class) {
                            if (cls.isInstance(obj)) {
                                t2 = cls.cast(obj);
                            }
                        } else if ((obj instanceof Integer) || (obj instanceof Long)) {
                            t2 = cls.cast(Long.valueOf(((Number) obj).longValue()));
                        }
                    }
                }
                try {
                    channel.close();
                    fileInputStream.close();
                } catch (IOException | NullPointerException e5) {
                    CatcherTrace.reportThrowable(e5, "c.b.bd.app.ba.ut.pro5", "gt", "java/lang/NullPointerException", ProfileManager.VERSION);
                    BdpLogger.e("ProcessSafeKVStorage", e5);
                    BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, LIZIZ(e5));
                }
                ((ReentrantReadWriteLock) f).writeLock().unlock();
                return t2;
            } catch (FileNotFoundException e6) {
                e = e6;
                CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.ut.pro5", "gt", "java/io/FileNotFoundException", ProfileManager.VERSION);
                BdpLogger.e("ProcessSafeKVStorage", e);
                BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 4, LIZIZ(e));
                try {
                    channel.close();
                    fileInputStream.close();
                } catch (IOException | NullPointerException e7) {
                    e = e7;
                    CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.ut.pro5", "gt", "java/lang/NullPointerException", ProfileManager.VERSION);
                    BdpLogger.e("ProcessSafeKVStorage", e);
                    BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, LIZIZ(e));
                    ((ReentrantReadWriteLock) f).writeLock().unlock();
                    return t2;
                }
                ((ReentrantReadWriteLock) f).writeLock().unlock();
                return t2;
            } catch (IOException e8) {
                e = e8;
                CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.ut.pro5", "gt", "java/io/IOException", ProfileManager.VERSION);
                BdpLogger.e("ProcessSafeKVStorage", e);
                BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, LIZIZ(e));
                channel.close();
                fileInputStream.close();
                ((ReentrantReadWriteLock) f).writeLock().unlock();
                return t2;
            } catch (JSONException e9) {
                e = e9;
                CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.ut.pro5", "gt", "java/io/IOException", ProfileManager.VERSION);
                BdpLogger.e("ProcessSafeKVStorage", e);
                BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, LIZIZ(e));
                channel.close();
                fileInputStream.close();
                ((ReentrantReadWriteLock) f).writeLock().unlock();
                return t2;
            }
        } catch (FileNotFoundException e10) {
            e = e10;
            channel = null;
        } catch (IOException e11) {
            e = e11;
            channel = null;
            CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.ut.pro5", "gt", "java/io/IOException", ProfileManager.VERSION);
            BdpLogger.e("ProcessSafeKVStorage", e);
            BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, LIZIZ(e));
            channel.close();
            fileInputStream.close();
            ((ReentrantReadWriteLock) f).writeLock().unlock();
            return t2;
        } catch (JSONException e12) {
            e = e12;
            channel = null;
            CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.ut.pro5", "gt", "java/io/IOException", ProfileManager.VERSION);
            BdpLogger.e("ProcessSafeKVStorage", e);
            BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, LIZIZ(e));
            channel.close();
            fileInputStream.close();
            ((ReentrantReadWriteLock) f).writeLock().unlock();
            return t2;
        } catch (Throwable th3) {
            th = th3;
            abstractInterruptibleChannel = null;
            try {
                abstractInterruptibleChannel.close();
                fileInputStream.close();
            } catch (IOException | NullPointerException e13) {
                CatcherTrace.reportThrowable(e13, "c.b.bd.app.ba.ut.pro5", "gt", "java/lang/NullPointerException", ProfileManager.VERSION);
                BdpLogger.e("ProcessSafeKVStorage", e13);
                BdpAppMonitor.statusRate(null, "bdp_multi_process_kv_error", 5, LIZIZ(e13));
            }
            ((ReentrantReadWriteLock) f).writeLock().unlock();
            throw th;
        }
    }
}
