package X;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.oplus.gallery.olive_editor.OLiveCreator;
import com.ss.android.vesdk.VEFileUtils;
import com.vivo.external_livephoto.VivoLivePhotoFactory;
import com.xiaomi.livephoto.MiLivePhotoInfo;
import com.xiaomi.livephoto.MiLivePhotoTools;
import java.io.File;
import java.io.FileInputStream;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wZ9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1789760wZ9 {
    public static final InterfaceC682990Qju LIZ;

    static {
        InterfaceC682990Qju c1a31;
        String lowerCase = Build.MANUFACTURER.trim().toLowerCase();
        if (!lowerCase.contains("oppo") && !lowerCase.contains("oneplus") && !lowerCase.contains("realme")) {
            if (lowerCase.contains("vivo")) {
                c1a31 = new InterfaceC682990Qju() { // from class: X.0wZ6
                    public InterfaceC1789740wZ7 LIZ;

                    @Override // X.InterfaceC682990Qju
                    public final boolean LIZIZ() {
                        InterfaceC1789740wZ7 interfaceC1789740wZ7 = this.LIZ;
                        if (interfaceC1789740wZ7 == null) {
                            return false;
                        }
                        return interfaceC1789740wZ7.isDeviceSupportLivePhoto();
                    }

                    @Override // X.InterfaceC682990Qju
                    public final boolean LIZLLL(String str) {
                        InterfaceC1789740wZ7 interfaceC1789740wZ7 = this.LIZ;
                        if (interfaceC1789740wZ7 == null) {
                            return false;
                        }
                        return interfaceC1789740wZ7.isLivePhoto(str);
                    }

                    @Override // X.InterfaceC682990Qju
                    public final boolean LJ(Uri uri) {
                        InterfaceC1789740wZ7 interfaceC1789740wZ7 = this.LIZ;
                        if (interfaceC1789740wZ7 == null) {
                            return false;
                        }
                        return interfaceC1789740wZ7.isLivePhoto(uri);
                    }

                    @Override // X.InterfaceC682990Qju
                    public final void setContext(Context context) {
                        try {
                            this.LIZ = VivoLivePhotoFactory.create(context);
                        } catch (InstantiationException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.ve.liv219.VEViLivephotoHelper", "setContext", "java/lang/InstantiationException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }

                    @Override // X.InterfaceC682990Qju
                    public final int LIZ(C683000Qjv c683000Qjv, String str) {
                        if (this.LIZ == null) {
                            return -1;
                        }
                        File file = new File(c683000Qjv.LIZ);
                        File file2 = new File(c683000Qjv.LIZIZ);
                        FileInputStream fileInputStream = new FileInputStream(file);
                        FileInputStream fileInputStream2 = new FileInputStream(file2);
                        this.LIZ.encode(VEFileUtils.getParentFilePath(str), VEFileUtils.getFileNameWithoutExtension(str), fileInputStream, fileInputStream2, c683000Qjv.LIZJ);
                        return 0;
                    }

                    public static C683000Qjv LJFF(C1789750wZ8 c1789750wZ8, String str) {
                        String str2;
                        if (c1789750wZ8 != null && (str2 = c1789750wZ8.LIZ) != null && c1789750wZ8.LIZIZ != null) {
                            if (!str2.equals(str)) {
                                VEFileUtils.copyFile(c1789750wZ8.LIZ, str);
                            }
                            C683000Qjv c683000Qjv = new C683000Qjv();
                            c683000Qjv.LIZJ = 0L;
                            c683000Qjv.LIZ = str;
                            c683000Qjv.LIZIZ = c1789750wZ8.LIZIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("after decode imagePath is ");
                            sb.append(c1789750wZ8.LIZ);
                            sb.append(" , videoPath is ");
                            sb.append(c1789750wZ8.LIZIZ);
                            C1765120vvP.LJI("VEViLivephotoHelper", StringBuilderCache.release(sb));
                            c683000Qjv.LIZJ = c1789750wZ8.LIZJ;
                            return c683000Qjv;
                        }
                        return null;
                    }

                    @Override // X.InterfaceC682990Qju
                    public final C683000Qjv LIZJ(Uri uri, Uri uri2, Uri uri3) {
                        if (this.LIZ == null) {
                            return null;
                        }
                        String path = uri2.getPath();
                        String path2 = uri3.getPath();
                        String parentFilePath = VEFileUtils.getParentFilePath(path2);
                        if (parentFilePath == null) {
                            C1765120vvP.LIZJ("VEViLivephotoHelper", "not the same path!");
                            return null;
                        }
                        return LJFF(this.LIZ.decode(uri, parentFilePath, VEFileUtils.getFileName(path2)), path);
                    }

                    @Override // X.InterfaceC682990Qju
                    public final C683000Qjv decode(String str, String str2, String str3) {
                        if (this.LIZ == null) {
                            return null;
                        }
                        String parentFilePath = VEFileUtils.getParentFilePath(str3);
                        if (parentFilePath == null) {
                            C1765120vvP.LIZJ("VEViLivephotoHelper", "not the same path!");
                            return null;
                        }
                        return LJFF(this.LIZ.decode(str, parentFilePath, VEFileUtils.getFileName(str3)), str2);
                    }
                };
            } else if (lowerCase.contains("xiaomi")) {
                c1a31 = new InterfaceC682990Qju() { // from class: X.0wZB
                    public Context LIZ;

                    @Override // X.InterfaceC682990Qju
                    public final boolean LIZIZ() {
                        return MiLivePhotoTools.isDeviceSupportLivePhoto();
                    }

                    @Override // X.InterfaceC682990Qju
                    public final void setContext(Context context) {
                        this.LIZ = context;
                    }

                    @Override // X.InterfaceC682990Qju
                    public final boolean LIZLLL(String str) {
                        return MiLivePhotoTools.isLivePhotoFile(str);
                    }

                    @Override // X.InterfaceC682990Qju
                    public final boolean LJ(Uri uri) {
                        return MiLivePhotoTools.isLivePhotoFile(this.LIZ, uri);
                    }

                    @Override // X.InterfaceC682990Qju
                    public final int LIZ(C683000Qjv c683000Qjv, String str) {
                        String str2;
                        String str3 = c683000Qjv.LIZ;
                        if (str3 != null && (str2 = c683000Qjv.LIZIZ) != null && MiLivePhotoTools.muxLivephoto(this.LIZ, str3, str2, c683000Qjv.LIZJ, str, false)) {
                            return 0;
                        }
                        return -1;
                    }

                    @Override // X.InterfaceC682990Qju
                    public final C683000Qjv decode(String str, String str2, String str3) {
                        MiLivePhotoInfo miLivePhotoInfoDecodeLivephoto = MiLivePhotoTools.decodeLivephoto(str, str2, str3);
                        if (miLivePhotoInfoDecodeLivephoto != null && miLivePhotoInfoDecodeLivephoto.getType() == 1) {
                            C683000Qjv c683000Qjv = new C683000Qjv();
                            c683000Qjv.LIZ = str2;
                            c683000Qjv.LIZIZ = str3;
                            c683000Qjv.LIZJ = miLivePhotoInfoDecodeLivephoto.getVideoPresentationTimestampUs();
                            return c683000Qjv;
                        }
                        return null;
                    }

                    @Override // X.InterfaceC682990Qju
                    public final C683000Qjv LIZJ(Uri uri, Uri uri2, Uri uri3) {
                        MiLivePhotoInfo miLivePhotoInfoDecodeLivephoto = MiLivePhotoTools.decodeLivephoto(this.LIZ, uri, uri2, uri3);
                        if (miLivePhotoInfoDecodeLivephoto != null && miLivePhotoInfoDecodeLivephoto.getType() == 1) {
                            C683000Qjv c683000Qjv = new C683000Qjv();
                            c683000Qjv.LIZ = uri2.getPath();
                            c683000Qjv.LIZIZ = uri3.getPath();
                            c683000Qjv.LIZJ = miLivePhotoInfoDecodeLivephoto.getVideoPresentationTimestampUs();
                            return c683000Qjv;
                        }
                        return null;
                    }
                };
            } else if (lowerCase.contains("honor")) {
                c1a31 = new C1789790wZC();
            } else if (lowerCase.contains("huawei")) {
                c1a31 = new C1789790wZC() { // from class: X.0wZA
                    public Context LIZIZ;

                    @Override // X.C1789790wZC, X.InterfaceC682990Qju
                    public final boolean LIZIZ() {
                        Context context = this.LIZIZ;
                        if (context == null || GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), "com.huawei.camerakit.impl", 0) == null) {
                            return false;
                        }
                        return true;
                    }

                    @Override // X.C1789790wZC, X.InterfaceC682990Qju
                    public final void setContext(Context context) {
                        this.LIZIZ = context;
                        this.LIZ = context;
                    }
                };
            } else {
                c1a31 = new C1A31();
            }
        } else {
            c1a31 = new InterfaceC682990Qju() { // from class: X.0wQz
                public Context LIZ;

                @Override // X.InterfaceC682990Qju
                public final boolean LIZIZ() {
                    Context context = this.LIZ;
                    InterfaceC1784740wR3.LIZ.getClass();
                    Intrinsics.checkNotNullParameter(context, "context");
                    PackageManager packageManager = context.getPackageManager();
                    if (packageManager == null) {
                        return false;
                    }
                    return packageManager.hasSystemFeature("oplus.software.gallery.olive");
                }

                @Override // X.InterfaceC682990Qju
                public final void setContext(Context context) {
                    this.LIZ = context;
                }

                @Override // X.InterfaceC682990Qju
                public final boolean LIZLLL(String str) {
                    return C1784720wR1.LIZIZ(this.LIZ, str).LIZIZ();
                }

                @Override // X.InterfaceC682990Qju
                public final boolean LJ(Uri uri) {
                    return C1784720wR1.LIZ(this.LIZ, uri).LIZIZ();
                }

                @Override // X.InterfaceC682990Qju
                public final int LIZ(C683000Qjv c683000Qjv, String str) {
                    VEFileUtils.copyFile(c683000Qjv.LIZ, str);
                    OLiveCreator oLiveCreatorCreate = OLiveCreator.CC.create(this.LIZ, str);
                    if (oLiveCreatorCreate == null) {
                        return -112;
                    }
                    oLiveCreatorCreate.setVideoData(new FileInputStream(c683000Qjv.LIZIZ), "video/mp4", c683000Qjv.LIZJ, "VESDK", true);
                    return 0;
                }

                @Override // X.InterfaceC682990Qju
                public final C683000Qjv decode(String str, String str2, String str3) {
                    return LJFF(C1784720wR1.LIZIZ(this.LIZ, str), str2, str3);
                }

                @Override // X.InterfaceC682990Qju
                public final C683000Qjv LIZJ(Uri uri, Uri uri2, Uri uri3) {
                    return LJFF(C1784720wR1.LIZ(this.LIZ, uri), uri2.getPath(), uri3.getPath());
                }

                /* JADX WARN: Removed duplicated region for block: B:58:0x0104  */
                /* JADX WARN: Removed duplicated region for block: B:67:0x011f  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public static X.C683000Qjv LJFF(X.C1784710wR0 r17, java.lang.String r18, java.lang.String r19) {
                    /*
                        Method dump skipped, instructions count: 687
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1784700wQz.LJFF(X.0wR0, java.lang.String, java.lang.String):X.0Qjv");
                }
            };
        }
        LIZ = c1a31;
    }
}
