package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS76S0400000_43;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipInputStream;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.17ta, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21215917ta implements InterfaceC21215817tZ<String> {
    public static C21246817yZ LIZIZ;
    public static C21216017tb LIZJ;
    public C21214017tH LIZ;

    public C21215917ta() {
        AwemePaasTargetUtilsKt.call(new AObjectS332S0100000_43(this, 410));
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.17td<java.lang.String>, X.17yZ] */
    @Override // X.InterfaceC21215817tZ
    public final InterfaceC21216217td<String> LIZ(C21215217tT c21215217tT, C1646290spk c1646290spk) {
        if (c21215217tT != null && !c21215217tT.LJ) {
            C21216017tb c21216017tb = LIZJ;
            if (c21216017tb != null) {
                return c21216017tb;
            }
            C21216017tb c21216017tb2 = new C21216017tb(this.LIZ.LIZIZ(c1646290spk.LIZ));
            LIZJ = c21216017tb2;
            return c21216017tb2;
        }
        C21246817yZ c21246817yZ = LIZIZ;
        if (c21246817yZ != null) {
            return c21246817yZ;
        }
        final C21216017tb c21216017tb3 = new C21216017tb(this.LIZ.LIZIZ(c1646290spk.LIZ));
        ?? r0 = new C21217217tn(c21216017tb3) { // from class: X.17yZ
            public final boolean c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c21216017tb3);
                Intrinsics.checkNotNullParameter(c21216017tb3, "mInputProducer");
                this.c = ((Number) C1646420spx.LJJIIJZLJL.getValue(null, C1646420spx.LIZ[28])).intValue() == 1;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v0, types: [T, java.lang.Object, java.lang.String] */
            @Override // X.InterfaceC21216117tc
            public final void LJFF(final C21215217tT request, String str) throws IOException {
                final String s = str;
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(s, "s");
                C21128117fQ c21128117fQ = (C21128117fQ) C1486800ogV.LIZ(C21128117fQ.class);
                if (c21128117fQ.LJIIJ().getEnable()) {
                    StringBuilder sb = StringBuilderCache.get();
                    String strLIZLLL = c21128117fQ.LIZLLL();
                    if (strLIZLLL == null) {
                        strLIZLLL = "";
                    }
                    sb.append(C604902Hk.LIZ(strLIZLLL));
                    sb.append(request.LIZJ);
                    String strRelease = StringBuilderCache.release(sb);
                    new File(strRelease).mkdirs();
                    if (this.c) {
                        ZipFile zipFile = new ZipFile(s);
                        Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                        while (enumerationEntries.hasMoreElements()) {
                            ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                            String name = zipEntryNextElement.getName();
                            if (!name.contains("../")) {
                                if (zipEntryNextElement.isDirectory()) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append(strRelease);
                                    sb2.append(File.separator);
                                    sb2.append(name);
                                    new File(StringBuilderCache.release(sb2)).mkdirs();
                                } else {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append(strRelease);
                                    sb3.append(File.separator);
                                    sb3.append(name);
                                    File file = new File(StringBuilderCache.release(sb3));
                                    if (file.exists()) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                                    } else {
                                        file.getParentFile().mkdirs();
                                    }
                                    file.createNewFile();
                                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
                                    byte[] bArr = new byte[2048];
                                    InputStream inputStream = zipFile.getInputStream(zipEntryNextElement);
                                    while (true) {
                                        int i = inputStream.read(bArr);
                                        if (i == -1) {
                                            break;
                                        } else {
                                            bufferedOutputStream.write(bArr, 0, i);
                                        }
                                    }
                                    bufferedOutputStream.flush();
                                    bufferedOutputStream.close();
                                    inputStream.close();
                                }
                            }
                        }
                        zipFile.close();
                    } else {
                        ZipInputStream zipInputStream = new ZipInputStream(new BufferedInputStream(new FileInputStream(s)));
                        while (true) {
                            ZipEntry nextEntry = zipInputStream.getNextEntry();
                            if (nextEntry == null) {
                                break;
                            }
                            String name2 = nextEntry.getName();
                            if (!name2.contains("../")) {
                                if (nextEntry.isDirectory()) {
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append(strRelease);
                                    sb4.append(File.separator);
                                    sb4.append(name2);
                                    new File(StringBuilderCache.release(sb4)).mkdirs();
                                } else {
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append(strRelease);
                                    sb5.append(File.separator);
                                    sb5.append(name2);
                                    File file2 = new File(StringBuilderCache.release(sb5));
                                    if (file2.exists()) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                                    } else {
                                        file2.getParentFile().mkdirs();
                                    }
                                    file2.createNewFile();
                                    BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(file2));
                                    byte[] bArr2 = new byte[2048];
                                    while (true) {
                                        int i2 = zipInputStream.read(bArr2);
                                        if (i2 == -1) {
                                            break;
                                        } else {
                                            bufferedOutputStream2.write(bArr2, 0, i2);
                                        }
                                    }
                                    bufferedOutputStream2.flush();
                                    bufferedOutputStream2.close();
                                }
                            }
                        }
                        zipInputStream.close();
                    }
                    InterfaceC21216117tc<String> interfaceC21216117tc = this.b;
                    if (interfaceC21216117tc != null) {
                        interfaceC21216117tc.LJFF(request, strRelease);
                    }
                    C0PPS.LIZIZ(new File(c21128117fQ.LIZ(request)));
                    return;
                }
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                ?? Substring = s.substring(0, StringsKt__StringsKt.lastIndexOf$default((CharSequence) s, "/", 0, false, 6, (Object) null));
                Intrinsics.checkNotNullExpressionValue(Substring, "substring(...)");
                objectRef.element = Substring;
                final InterfaceC21128017fP interfaceC21128017fP = (InterfaceC21128017fP) C1486800ogV.LIZ(InterfaceC21128017fP.class);
                interfaceC21128017fP.r0(s, (String) objectRef.element).subscribe(new AConsumerS130S0100000_43((Object) new Function1() { // from class: X.17to
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        C21217217tn c21217217tn = this;
                        C21215217tT c21215217tT2 = request;
                        Ref.ObjectRef objectRef2 = objectRef;
                        InterfaceC21128017fP interfaceC21128017fP2 = interfaceC21128017fP;
                        String str2 = s;
                        InterfaceC21216117tc<String> interfaceC21216117tc2 = c21217217tn.b;
                        if (interfaceC21216117tc2 != null) {
                            interfaceC21216117tc2.LJFF(c21215217tT2, objectRef2.element);
                        }
                        interfaceC21128017fP2.LLLLII(str2);
                        return Unit.INSTANCE;
                    }
                }, 283), new AConsumerS130S0100000_43((Object) new AObjectS76S0400000_43(request, this, interfaceC21128017fP, objectRef, 2), 284));
            }
        };
        LIZIZ = r0;
        return r0;
    }
}
