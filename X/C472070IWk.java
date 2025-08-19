package X;

import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.pkg.base.TTAPkgFile;
import com.bytedance.bdp.app.miniapp.pkg.base.TTAPkgInfo;
import com.bytedance.bdp.appbase.base.bdptask.BdpTrace;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.bdp.appbase.meta.impl.pkgloader.ttapkgdecoder.utils.DecryptUtil;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bdp.bdpbase.util.TmpBufPool;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0IWk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C472070IWk {
    public final C472010IWe LIZ;
    public final InterfaceC472080IWl LIZIZ;
    public Boolean LIZJ;
    public int LIZLLL;

    public final int LJFF() throws IOException {
        byte[] bArr = new byte[4];
        LJ(bArr);
        return ((bArr[3] & 255) << 24) | (bArr[0] & 255) | ((bArr[1] & 255) << 8) | ((bArr[2] & 255) << 16);
    }

    public final void LIZ() throws IOException, ErrorCodeEvent {
        boolean z = BdpTrace.ENABLE;
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZ.LIZJ);
            sb.append(" checkMagicString start");
            BdpTrace.appendTrace(StringBuilderCache.release(sb), null);
        }
        String strLJII = LJII(4);
        this.LIZLLL += 4;
        if (!Intrinsics.areEqual(strLJII, "TPKG")) {
            if (z) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.LIZ.LIZJ);
                sb2.append(" checkMagicString failed");
                BdpTrace.appendTrace(StringBuilderCache.release(sb2), null);
            }
            throw new ErrorCodeEvent(ErrorCode.DOWNLOAD.MAGIC_STRING_ERROR, "magic string \"TPKG\" check fail!", null, null);
        }
        if (z) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(this.LIZ.LIZJ);
            sb3.append(" checkMagicString success");
            BdpTrace.appendTrace(StringBuilderCache.release(sb3), null);
        }
    }

    public final void LJIIIIZZ() throws IOException {
        boolean z = BdpTrace.ENABLE;
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZ.LIZJ);
            sb.append(" readVersion start");
            BdpTrace.appendTrace(StringBuilderCache.release(sb), null);
        }
        int iLJFF = LJFF();
        this.LIZLLL += 4;
        this.LIZIZ.setVersion(iLJFF);
        if (z) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.LIZ.LIZJ);
            sb2.append(" readVersion end");
            BdpTrace.appendTrace(StringBuilderCache.release(sb2), null);
        }
    }

    public final TTAPkgInfo LJI() throws IOException {
        boolean z = BdpTrace.ENABLE;
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZ.LIZJ);
            sb.append(" readPkgInfo start");
            BdpTrace.appendTrace(StringBuilderCache.release(sb), null);
        }
        int iLJFF = LJFF();
        this.LIZLLL += 4;
        byte[] bArr = new byte[iLJFF];
        LJ(bArr);
        this.LIZLLL += iLJFF;
        int iLJFF2 = LJFF();
        this.LIZLLL += 4;
        TTAPkgInfo tTAPkgInfo = new TTAPkgInfo(bArr);
        byte[] keySeed = tTAPkgInfo.getKeySeed();
        if (keySeed == null) {
            BdpLogger.i("PkgDecoder", "keySeed is null");
            for (int i = 0; i < iLJFF2; i++) {
                int iLJFF3 = LJFF();
                this.LIZLLL += 4;
                String strLJII = LJII(iLJFF3);
                this.LIZLLL += iLJFF3;
                int iLJFF4 = LJFF();
                this.LIZLLL += 4;
                int iLJFF5 = LJFF();
                this.LIZLLL += 4;
                TTAPkgFile tTAPkgFile = new TTAPkgFile(strLJII, iLJFF4, iLJFF5);
                tTAPkgInfo.LIZIZ.put(tTAPkgFile.fileName, tTAPkgFile);
                tTAPkgInfo.LIZJ.add(tTAPkgFile);
            }
        } else {
            BdpLogger.i("PkgDecoder", "read encryptFileInfo");
            if (keySeed.length == 0) {
                if (z) {
                    BdpTrace.appendTrace("keySend is empty error!", null);
                }
                BdpLogger.e("PkgDecoder", "keySeed is empty");
            }
            for (int i2 = 0; i2 < iLJFF2; i2++) {
                int iLJFF6 = LJFF();
                this.LIZLLL += 4;
                int i3 = iLJFF6 + 8;
                byte[] bArr2 = new byte[i3];
                LJ(bArr2);
                this.LIZLLL += i3;
                byte[] bArrDecrypt = DecryptUtil.Decrypt(bArr2, keySeed);
                String fileName = DecryptUtil.bytesToString(bArrDecrypt, 0, iLJFF6);
                int iBytesToInt = DecryptUtil.bytesToInt(bArrDecrypt, iLJFF6);
                int iBytesToInt2 = DecryptUtil.bytesToInt(bArrDecrypt, iLJFF6 + 4);
                Intrinsics.checkNotNullExpressionValue(fileName, "fileName");
                TTAPkgFile tTAPkgFile2 = new TTAPkgFile(fileName, iBytesToInt, iBytesToInt2);
                tTAPkgInfo.LIZIZ.put(tTAPkgFile2.fileName, tTAPkgFile2);
                tTAPkgInfo.LIZJ.add(tTAPkgFile2);
            }
        }
        this.LIZIZ.LIZIZ(tTAPkgInfo);
        BdpLogger.i("PkgDecoder", "readTTPkgInfo success");
        return tTAPkgInfo;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v44, types: [X.0IWf] */
    public final void LIZLLL() throws Throwable {
        Exception exc;
        String string;
        String string2;
        synchronized (this) {
            if (this.LIZJ != null) {
                return;
            }
            this.LIZJ = Boolean.TRUE;
            if (BdpTrace.ENABLE) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZ.LIZJ);
                sb.append(" readDecoder");
                BdpTrace.appendTrace(StringBuilderCache.release(sb), null);
            }
            try {
                this.LIZIZ.start();
                this.LIZ.LIZJ();
                this.LIZIZ.LJ(this.LIZ.LIZIZ(), 0L);
                LIZ();
                LJIIIIZZ();
                this.LIZIZ.LJ(this.LIZ.LIZIZ(), this.LIZLLL);
                TTAPkgInfo tTAPkgInfoLJI = LJI();
                C472010IWe c472010IWe = this.LIZ;
                if (c472010IWe instanceof C472030IWg) {
                    IOUtils.close(c472010IWe.LIZJ());
                } else if (c472010IWe instanceof C472000IWd) {
                    LIZIZ(tTAPkgInfoLJI);
                    InputStream inputStreamLIZJ = this.LIZ.LIZJ();
                    byte[] bArrObtainBytes = TmpBufPool.obtainBytes(8192);
                    Intrinsics.checkNotNullExpressionValue(bArrObtainBytes, "obtainBytes(IOUtils.TMP_BUF_SIZE)");
                    int i = 0;
                    while (true) {
                        int i2 = inputStreamLIZJ.read(bArrObtainBytes, 0, bArrObtainBytes.length);
                        if (i2 <= 0) {
                            break;
                        } else {
                            i += i2;
                        }
                    }
                    TmpBufPool.recycleBytes(bArrObtainBytes);
                    if (i > 0) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("pkg read finish but residue:");
                        sb2.append(i);
                        BdpLogger.i("PkgDecoder", StringBuilderCache.release(sb2));
                    }
                    IOUtils.close(this.LIZ.LIZJ());
                    LIZJ((C472000IWd) this.LIZ);
                    this.LIZIZ.LIZ(new Runnable() { // from class: X.0IWf
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (!((C472000IWd) this.a.LIZ).LJI.exists()) {
                                C472010IWe c472010IWe2 = this.a.LIZ;
                                ((C472000IWd) c472010IWe2).LJFF.renameTo(((C472000IWd) c472010IWe2).LJI);
                            }
                        }
                    });
                }
                this.LIZIZ.LJ(this.LIZ.LIZIZ(), this.LIZ.LIZIZ());
                this.LIZIZ.LIZJ(null);
                this.LIZJ = Boolean.FALSE;
                string2 = "success";
                if (!BdpTrace.ENABLE) {
                    return;
                }
            } catch (Throwable th) {
                try {
                    CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.pk.ba.pkg3", "reaal", "java/lang/Throwable", ProfileManager.VERSION);
                    if (th instanceof Exception) {
                        exc = th;
                    } else {
                        exc = new Exception(th);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    exc = null;
                }
                try {
                    C472010IWe c472010IWe2 = this.LIZ;
                    if (c472010IWe2 instanceof C472000IWd) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(((C472000IWd) c472010IWe2).LJFF);
                    }
                    this.LIZIZ.LIZJ(exc);
                    this.LIZJ = Boolean.FALSE;
                    string2 = exc.toString();
                    if (string2 == null) {
                        string2 = "success";
                    }
                    if (!BdpTrace.ENABLE) {
                        return;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (exc == null) {
                        this.LIZIZ.LJ(this.LIZ.LIZIZ(), this.LIZ.LIZIZ());
                    }
                    this.LIZIZ.LIZJ(exc);
                    this.LIZJ = Boolean.FALSE;
                    if (exc == null || (string = exc.toString()) == null) {
                        string = "success";
                    }
                    if (BdpTrace.ENABLE) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(this.LIZ.LIZJ);
                        sb3.append(" decoderFinish ");
                        sb3.append(string);
                        BdpTrace.appendTrace(StringBuilderCache.release(sb3), null);
                    }
                    throw th;
                }
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(this.LIZ.LIZJ);
            sb4.append(" decoderFinish ");
            sb4.append(string2);
            BdpTrace.appendTrace(StringBuilderCache.release(sb4), null);
        }
    }

    public final void LJ(byte[] bArr) throws IOException {
        int length = bArr.length;
        int length2 = bArr.length;
        int i = 0;
        do {
            int i2 = this.LIZ.LIZJ().read(bArr, i, length2);
            if (i2 <= 0) {
                if (length2 > 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(this.LIZ.LIZJ);
                    sb.append(" readFully size:");
                    sb.append(bArr.length);
                    sb.append(" but only read:");
                    sb.append(i);
                    throw new IOException(StringBuilderCache.release(sb));
                }
                return;
            }
            i += i2;
            length2 = length - i;
        } while (length2 > 0);
    }

    public final String LJII(int i) throws IOException {
        byte[] bArrObtainBytes = TmpBufPool.obtainBytes(i);
        Intrinsics.checkNotNullExpressionValue(bArrObtainBytes, "obtainBytes(byteCount)");
        int i2 = i;
        int i3 = 0;
        while (true) {
            int i4 = this.LIZ.LIZJ().read(bArrObtainBytes, i3, i2);
            if (i4 <= 0) {
                if (i2 > 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(this.LIZ.LIZJ);
                    sb.append(" readBytes size:");
                    sb.append(i);
                    sb.append(" but only read:");
                    sb.append(i3);
                    throw new IOException(StringBuilderCache.release(sb));
                }
            } else {
                i3 += i4;
                i2 = i - i3;
                if (i2 <= 0) {
                    break;
                }
            }
        }
        Charset UTF_8 = StandardCharsets.UTF_8;
        Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
        String str = new String(bArrObtainBytes, 0, i, UTF_8);
        TmpBufPool.recycleBytes(bArrObtainBytes);
        return str;
    }

    public final void LIZJ(C472000IWd c472000IWd) {
        Boolean boolValueOf = null;
        try {
            String strFileMd5 = IOUtils.fileMd5(c472000IWd.LJFF);
            Intrinsics.checkNotNullExpressionValue(strFileMd5, "fileMd5(urlSourceInfo.tmpFile)");
            String str = c472000IWd.LJ;
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
            String lowerCase = str.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            Locale locale2 = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale2, "getDefault()");
            String lowerCase2 = strFileMd5.toLowerCase(locale2);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            if (StringsKt__StringsJVMKt.startsWith$default(lowerCase2, lowerCase, false, 2, null) && lowerCase.length() >= 7) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZ.LIZJ);
            sb.append(" md5 verify failed pkgInfoMd5:");
            sb.append(lowerCase);
            sb.append(" pkgMd5:");
            sb.append(lowerCase2);
            throw new Exception(StringBuilderCache.release(sb));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.pk.ba.pkg3", "fiver", "java/lang/Throwable", ProfileManager.VERSION);
            Object[] objArr = new Object[8];
            objArr[0] = " tmpFile exist:";
            objArr[1] = Boolean.valueOf(c472000IWd.LJFF.exists());
            objArr[2] = ";tmpFile parent exist:";
            File parentFile = c472000IWd.LJFF.getParentFile();
            if (parentFile != null) {
                boolValueOf = Boolean.valueOf(parentFile.exists());
            }
            objArr[3] = boolValueOf;
            objArr[4] = ";length:";
            objArr[5] = Long.valueOf(c472000IWd.LJFF.length());
            objArr[6] = ";fileVerify err:";
            objArr[7] = th;
            BdpLogger.i("PkgDecoder", objArr);
            throw th;
        }
    }

    public final void LIZIZ(TTAPkgInfo tTAPkgInfo) throws IOException, ErrorCodeEvent {
        byte[] bArr;
        Iterator<TTAPkgFile> it = tTAPkgInfo.LIZJ.iterator();
        while (it.hasNext()) {
            TTAPkgFile next = it.next();
            int i = 0;
            if (this.LIZLLL != next.LIZ) {
                if (BdpTrace.ENABLE) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("invalid offset, file name = ");
                    sb.append(next.fileName);
                    BdpTrace.appendTrace(StringBuilderCache.release(sb), null);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("invalid offset, file name = ");
                sb2.append(next.fileName);
                BdpLogger.e("PkgDecoder", StringBuilderCache.release(sb2));
                ErrorCode.DOWNLOAD download = ErrorCode.DOWNLOAD.PKG_FILE_OFFSET_WRONG;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("ByteHasRead = ");
                sb3.append(this.LIZLLL);
                sb3.append(", file = ");
                sb3.append(next);
                throw new ErrorCodeEvent(download, StringBuilderCache.release(sb3), null, null);
            }
            byte[] keySeed = tTAPkgInfo.getKeySeed();
            int i2 = -1;
            if (keySeed == null) {
                int i3 = next.size;
                bArr = new byte[i3];
                while (i < i3) {
                    int i4 = this.LIZ.LIZJ().read(bArr, i, i3 - i);
                    if (i4 != -1) {
                        i += i4;
                    } else {
                        ErrorCode.DOWNLOAD download2 = ErrorCode.DOWNLOAD.PKG_FILE_OFFSET_WRONG;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("EOF, ByteHasRead = ");
                        sb4.append(this.LIZLLL + i);
                        sb4.append(", file = ");
                        sb4.append(next);
                        throw new ErrorCodeEvent(download2, StringBuilderCache.release(sb4), null, null);
                    }
                }
                this.LIZLLL += i3;
            } else {
                Boolean boolIsIntrealEncFile = DecryptUtil.isIntrealEncFile(next.fileName);
                Intrinsics.checkNotNullExpressionValue(boolIsIntrealEncFile, "isIntrealEncFile(pkgFile.fileName)");
                if (boolIsIntrealEncFile.booleanValue()) {
                    int i5 = next.size;
                    bArr = new byte[i5];
                    int iIntValue = 0;
                    while (i < i5) {
                        int i6 = this.LIZ.LIZJ().read(bArr, i, i5 - i);
                        if (i6 != i2) {
                            i += i6;
                            int iIntValue2 = DecryptUtil.GRAIN_SIZE.intValue();
                            Integer INTERVAL = DecryptUtil.INTERVAL;
                            Intrinsics.checkNotNullExpressionValue(INTERVAL, "INTERVAL");
                            int iIntValue3 = iIntValue2 * INTERVAL.intValue();
                            while (iIntValue + iIntValue3 <= i - (i % iIntValue3)) {
                                Integer GRAIN_SIZE = DecryptUtil.GRAIN_SIZE;
                                Intrinsics.checkNotNullExpressionValue(GRAIN_SIZE, "GRAIN_SIZE");
                                DecryptUtil.Decrypt(bArr, iIntValue, GRAIN_SIZE.intValue(), keySeed);
                                int iIntValue4 = GRAIN_SIZE.intValue();
                                Integer INTERVAL2 = DecryptUtil.INTERVAL;
                                Intrinsics.checkNotNullExpressionValue(INTERVAL2, "INTERVAL");
                                iIntValue += iIntValue4 * INTERVAL2.intValue();
                            }
                            i2 = -1;
                        } else {
                            ErrorCode.DOWNLOAD download3 = ErrorCode.DOWNLOAD.PKG_FILE_OFFSET_WRONG;
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("EOF, ByteHasRead = ");
                            sb5.append(this.LIZLLL + i);
                            sb5.append(", file = ");
                            sb5.append(next);
                            throw new ErrorCodeEvent(download3, StringBuilderCache.release(sb5), null, null);
                        }
                    }
                    int i7 = i5 - iIntValue;
                    Integer GRAIN_SIZE2 = DecryptUtil.GRAIN_SIZE;
                    Intrinsics.checkNotNullExpressionValue(GRAIN_SIZE2, "GRAIN_SIZE");
                    if (i7 > GRAIN_SIZE2.intValue()) {
                        DecryptUtil.Decrypt(bArr, iIntValue, GRAIN_SIZE2.intValue(), keySeed);
                    } else {
                        DecryptUtil.Decrypt(bArr, iIntValue, i7, keySeed);
                    }
                    this.LIZLLL += i5;
                } else {
                    int i8 = next.size;
                    bArr = new byte[i8];
                    Integer headLength = DecryptUtil.HEAD_ENC_LENGTH;
                    Intrinsics.checkNotNullExpressionValue(headLength, "HEAD_ENC_LENGTH");
                    if (i8 < headLength.intValue()) {
                        headLength = Integer.valueOf(i8);
                    }
                    Intrinsics.checkNotNullExpressionValue(headLength, "headLength");
                    byte[] bArr2 = new byte[headLength.intValue()];
                    LJ(bArr2);
                    DecryptUtil.Decrypt(bArr2, headLength.intValue(), keySeed);
                    System.arraycopy(bArr2, 0, bArr, 0, headLength.intValue());
                    int iIntValue5 = headLength.intValue();
                    while (iIntValue5 < i8) {
                        int i9 = this.LIZ.LIZJ().read(bArr, iIntValue5, i8 - iIntValue5);
                        if (i9 != -1) {
                            iIntValue5 += i9;
                        } else {
                            ErrorCode.DOWNLOAD download4 = ErrorCode.DOWNLOAD.PKG_FILE_OFFSET_WRONG;
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("EOF, ByteHasRead = ");
                            sb6.append(this.LIZLLL + iIntValue5);
                            sb6.append(", file = ");
                            sb6.append(next);
                            throw new ErrorCodeEvent(download4, StringBuilderCache.release(sb6), null, null);
                        }
                    }
                    this.LIZLLL += i8;
                }
            }
            this.LIZIZ.LIZLLL(next, bArr);
            this.LIZIZ.LJ(this.LIZ.LIZIZ(), this.LIZLLL);
        }
    }

    public C472070IWk(C472010IWe sourceInfo, InterfaceC472080IWl decoderCallback) {
        Intrinsics.checkNotNullParameter(sourceInfo, "sourceInfo");
        Intrinsics.checkNotNullParameter(decoderCallback, "decoderCallback");
        this.LIZ = sourceInfo;
        this.LIZIZ = decoderCallback;
    }
}
