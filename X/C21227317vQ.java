package X;

import Y.ACallableS430S0100000_43;
import android.os.FileObserver;
import bytedance.io.BdFileSystem;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.Single;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.17vQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21227317vQ implements InterfaceC21128017fP, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC21128017fP
    public final long LLJILJILJ() {
        return BdFileSystem.LJII(C1621630sBy.LJI());
    }

    @Override // X.InterfaceC21128017fP
    public final boolean LJLLILLLL(String dirPath) {
        Intrinsics.checkNotNullParameter(dirPath, "dirPath");
        return new File(dirPath).mkdirs();
    }

    @Override // X.InterfaceC21128017fP
    public final long LLIIJLIL(String fileOrDirPath) {
        Intrinsics.checkNotNullParameter(fileOrDirPath, "fileOrDirPath");
        return LIZLLL(new File(fileOrDirPath));
    }

    @Override // X.InterfaceC21128017fP
    public final void LJJIFFI(String path) throws IOException {
        Intrinsics.checkNotNullParameter(path, "path");
        try {
            new File(path).createNewFile();
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.rev1.pla.fil.im.FileServiceImpl", "createFileSync", "java/io/IOException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // X.InterfaceC21128017fP
    public final String LLJLILLLLZIIL(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        String name = new File(path).getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    @Override // X.InterfaceC21128017fP
    public final boolean r1(String fileOrDirPath) {
        Intrinsics.checkNotNullParameter(fileOrDirPath, "fileOrDirPath");
        try {
            return new File(fileOrDirPath).exists();
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.rev1.pla.fil.im.FileServiceImpl", "isFileExistSync", "java/io/IOException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.02iP] */
    @Override // X.InterfaceC21128017fP
    public final Single<String> readFile(final String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        Single<String> singleFromCallable = Single.fromCallable(new ACallableS430S0100000_43((C705402iP) new Function0() { // from class: X.02iP
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                File file = new File(path);
                Reader inputStreamReader = new InputStreamReader(new FileInputStream(file), Charsets.UTF_8);
                if (!(inputStreamReader instanceof BufferedReader)) {
                    inputStreamReader = new BufferedReader(inputStreamReader, 8192);
                }
                Throwable th = null;
                try {
                    String text = TextStreamsKt.readText(inputStreamReader);
                    CloseableKt.closeFinally(inputStreamReader, null);
                    return text;
                } finally {
                }
            }
        }, 3));
        Intrinsics.checkNotNullExpressionValue(singleFromCallable, "fromCallable(function)");
        return singleFromCallable;
    }

    public static long LIZLLL(File file) {
        long length;
        long j = 0;
        if (!file.exists()) {
            return 0L;
        }
        if (file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                return 0L;
            }
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    Intrinsics.checkNotNull(file2);
                    length = LIZLLL(file2);
                } else {
                    length = file2.length();
                }
                j += length;
            }
            return j;
        }
        return file.length();
    }

    @Override // X.InterfaceC21128017fP
    public final List<String> LJJI(String dirPath) {
        Intrinsics.checkNotNullParameter(dirPath, "dirPath");
        File[] fileArrListFiles = new File(dirPath).listFiles();
        if (fileArrListFiles != null) {
            ArrayList arrayList = new ArrayList(fileArrListFiles.length);
            for (File file : fileArrListFiles) {
                arrayList.add(file.getPath());
            }
            return arrayList;
        }
        return null;
    }

    @Override // X.InterfaceC21128017fP
    public final boolean LLLLII(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        File file = new File(path);
        if (file.isDirectory()) {
            return LIZ(file);
        }
        if (file.exists()) {
            if (file.isFile() && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file)) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final boolean LIZ(File file) {
        if (!file.exists()) {
            return true;
        }
        if (!file.isDirectory()) {
            return false;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null && fileArrListFiles.length != 0) {
            Iterator it = ArrayIteratorKt.iterator(fileArrListFiles);
            while (it.hasNext()) {
                File file2 = (File) it.next();
                if (file2.isFile()) {
                    if (!GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2)) {
                        return false;
                    }
                } else if (file2.isDirectory() && !LIZ(file2)) {
                    return false;
                }
            }
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.17fT] */
    @Override // X.InterfaceC21128017fP
    public final C21128317fS LJLJJI(final String path, final C21128217fR listener) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(listener, "listener");
        return new C21128317fS(new FileObserver(path) { // from class: X.17fT
            @Override // android.os.FileObserver
            public void onEvent(int i, String str) {
                listener.onEvent(i, str);
            }
        });
    }

    @Override // X.InterfaceC21128017fP
    public final Observable<Unit> r0(final String zipFilePath, final String outPath) {
        Intrinsics.checkNotNullParameter(zipFilePath, "zipFilePath");
        Intrinsics.checkNotNullParameter(outPath, "outPath");
        Observable<Unit> observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.0quT
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter emitter) throws IOException {
                String str = zipFilePath;
                String str2 = outPath;
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                try {
                    ZipInputStream zipInputStream = new ZipInputStream(new BufferedInputStream(new FileInputStream(str)));
                    while (true) {
                        ZipEntry nextEntry = zipInputStream.getNextEntry();
                        Intrinsics.checkNotNull(nextEntry);
                        if (nextEntry != null) {
                            String name = nextEntry.getName();
                            Intrinsics.checkNotNull(name);
                            if (!StringsKt__StringsKt.contains$default((CharSequence) name, (CharSequence) "../", false, 2, (Object) null)) {
                                if (nextEntry.isDirectory()) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(str2);
                                    sb.append(File.separator);
                                    sb.append(name);
                                    new File(StringBuilderCache.release(sb)).mkdirs();
                                } else {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append(str2);
                                    sb2.append(File.separator);
                                    sb2.append(name);
                                    File file = new File(StringBuilderCache.release(sb2));
                                    if (file.exists()) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                                    } else {
                                        file.getParentFile().mkdirs();
                                    }
                                    file.createNewFile();
                                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
                                    byte[] bArr = new byte[2048];
                                    while (true) {
                                        int i = zipInputStream.read(bArr);
                                        if (i == -1) {
                                            break;
                                        } else {
                                            bufferedOutputStream.write(bArr, 0, i);
                                        }
                                    }
                                    bufferedOutputStream.flush();
                                    bufferedOutputStream.close();
                                }
                            }
                        } else {
                            zipInputStream.close();
                            emitter.onNext(Unit.INSTANCE);
                            emitter.onComplete();
                            return;
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.rev1.pla.fil.im.FileServiceImpl", "unZipFolder$lambda$4", "java/lang/Exception", ProfileManager.VERSION);
                    emitter.onError(e);
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }
}
