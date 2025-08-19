package X;

import android.content.Context;
import android.os.Build;
import androidx.room.DatabaseConfiguration;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.ReadableByteChannel;
import java.util.concurrent.Callable;

/* renamed from: X.0wVa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1787550wVa implements SupportSQLiteOpenHelper, InterfaceC1787570wVc {
    public final Context a;
    public final String b;
    public final File c;
    public final Callable<InputStream> d;
    public final int e;
    public final SupportSQLiteOpenHelper f;
    public DatabaseConfiguration g;
    public boolean h;

    @Override // X.InterfaceC1787570wVc
    public final SupportSQLiteOpenHelper getDelegate() {
        return this.f;
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper
    public final String getDatabaseName() {
        return this.f.getDatabaseName();
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.f.close();
        this.h = false;
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper
    public final synchronized SupportSQLiteDatabase getReadableDatabase() {
        if (!this.h) {
            LIZIZ(false);
            this.h = true;
        }
        return this.f.getReadableDatabase();
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper
    public final synchronized SupportSQLiteDatabase getWritableDatabase() {
        if (!this.h) {
            LIZIZ(true);
            this.h = true;
        }
        return this.f.getWritableDatabase();
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper
    public final void setWriteAheadLoggingEnabled(boolean z) {
        this.f.setWriteAheadLoggingEnabled(z);
    }

    public final void LIZ(File file) throws IOException {
        ReadableByteChannel readableByteChannelNewChannel;
        if (this.b != null) {
            readableByteChannelNewChannel = Channels.newChannel(this.a.getAssets().open(this.b));
        } else if (this.c != null) {
            readableByteChannelNewChannel = new FileInputStream(this.c).getChannel();
        } else {
            Callable<InputStream> callable = this.d;
            if (callable != null) {
                try {
                    readableByteChannelNewChannel = Channels.newChannel(callable.call());
                } catch (Exception e) {
                    throw new IOException("inputStreamCallable exception on call", e);
                }
            } else {
                throw new IllegalStateException("copyFromAssetPath, copyFromFile and copyFromInputStream are all null!");
            }
        }
        File fileCreateTempFile = File.createTempFile("room-copy-helper", ".tmp", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(this.a));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_deleteOnExit(fileCreateTempFile);
        FileChannel fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_getChannel(new FileOutputStream(fileCreateTempFile));
        try {
            if (Build.VERSION.SDK_INT > 23) {
                fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel.transferFrom(readableByteChannelNewChannel, 0L, Long.MAX_VALUE);
            } else {
                InputStream inputStreamNewInputStream = Channels.newInputStream(readableByteChannelNewChannel);
                OutputStream outputStreamNewOutputStream = Channels.newOutputStream(fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel);
                byte[] bArr = new byte[4096];
                while (true) {
                    int i = inputStreamNewInputStream.read(bArr);
                    if (i <= 0) {
                        break;
                    } else {
                        outputStreamNewOutputStream.write(bArr, 0, i);
                    }
                }
            }
            fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel.force(false);
            readableByteChannelNewChannel.close();
            fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel.close();
            File parentFile = file.getParentFile();
            if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Failed to create directories for ");
                sb.append(file.getAbsolutePath());
                throw new IOException(StringBuilderCache.release(sb));
            }
            if (fileCreateTempFile.renameTo(file)) {
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Failed to move intermediate file (");
            sb2.append(fileCreateTempFile.getAbsolutePath());
            sb2.append(") to destination (");
            sb2.append(file.getAbsolutePath());
            sb2.append(").");
            throw new IOException(StringBuilderCache.release(sb2));
        } catch (Throwable th) {
            readableByteChannelNewChannel.close();
            fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel.close();
            throw th;
        }
    }

    public final void LIZIZ(boolean z) throws IOException {
        boolean z2;
        String databaseName = getDatabaseName();
        File databasePath = this.a.getDatabasePath(databaseName);
        DatabaseConfiguration databaseConfiguration = this.g;
        if (databaseConfiguration != null && !databaseConfiguration.multiInstanceInvalidation) {
            z2 = false;
        } else {
            z2 = true;
        }
        C446050HUi c446050HUi = new C446050HUi(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(this.a), databaseName, z2);
        try {
            c446050HUi.LIZIZ.lock();
            if (c446050HUi.LIZJ) {
                try {
                    FileChannel fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_getChannel(new FileOutputStream(c446050HUi.LIZ));
                    c446050HUi.LIZLLL = fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel;
                    fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel.lock();
                } catch (IOException e) {
                    throw new IllegalStateException("Unable to grab copy lock.", e);
                }
            }
            if (!databasePath.exists()) {
                try {
                    LIZ(databasePath);
                } catch (IOException e2) {
                    throw new RuntimeException("Unable to copy database file.", e2);
                }
            } else {
                if (this.g == null) {
                    return;
                }
                try {
                    int version = DBUtil.readVersion(databasePath);
                    int i = this.e;
                    if (version == i) {
                        return;
                    }
                    if (this.g.isMigrationRequired(version, i)) {
                        return;
                    }
                    if (this.a.deleteDatabase(databaseName)) {
                        try {
                            LIZ(databasePath);
                        } catch (IOException unused) {
                        }
                    }
                } catch (IOException unused2) {
                }
            }
        } finally {
            c446050HUi.LIZ();
        }
    }

    public C1787550wVa(Context context, String str, File file, Callable<InputStream> callable, int i, SupportSQLiteOpenHelper supportSQLiteOpenHelper) {
        this.a = context;
        this.b = str;
        this.c = file;
        this.d = callable;
        this.e = i;
        this.f = supportSQLiteOpenHelper;
    }
}
