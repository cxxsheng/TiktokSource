package X;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.net.Uri;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.facebook.cache.common.CacheKey;
import com.facebook.common.executors.CallerThreadExecutor;
import com.facebook.common.internal.ImmutableMap;
import com.facebook.common.internal.Preconditions;
import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.common.references.CloseableReference;
import com.facebook.imageformat.ImageFormat;
import com.facebook.imagepipeline.bitmaps.PlatformBitmapFactory;
import com.facebook.imagepipeline.cache.BufferedDiskCache;
import com.facebook.imagepipeline.cache.CacheKeyFactory;
import com.facebook.imagepipeline.cache.InstrumentedMemoryCache;
import com.facebook.imagepipeline.cache.MemoryCache;
import com.facebook.imagepipeline.core.ExecutorSupplier;
import com.facebook.imagepipeline.core.ImagePipelineFactory;
import com.facebook.imagepipeline.image.CloseableBitmap;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;
import com.facebook.imagepipeline.image.EncodedImage;
import com.facebook.imagepipeline.producers.Consumer;
import com.facebook.imagepipeline.producers.NetworkFetcher;
import com.facebook.imagepipeline.producers.ProducerContext;
import com.facebook.imagepipeline.producers.ProducerListener;
import com.facebook.imagepipeline.producers.ThreadHandoffProducerQueue;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.Postprocessor;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* renamed from: X.0z7d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1888020z7d {
    public final ContentResolver LIZ;
    public final Resources LIZIZ;
    public final AssetManager LIZJ;
    public final InterfaceC1889000z9D LIZLLL;
    public final InterfaceC1886110z4Y LJ;
    public final InterfaceC1887790z7G LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public final boolean LJIIIIZZ;
    public final ExecutorSupplier LJIIIZ;
    public final InterfaceC1888230z7y LJIIJ;
    public final BufferedDiskCache LJIIJJI;
    public final BufferedDiskCache LJIIL;
    public final HashMap<String, BufferedDiskCache> LJIILIIL;
    public final MemoryCache<CacheKey, PooledByteBuffer> LJIILJJIL;
    public final MemoryCache<CacheKey, CloseableImage> LJIILL;
    public final MemoryCache<CacheKey, Bitmap> LJIILLIIL;
    public final CacheKeyFactory LJIIZILJ;
    public final PlatformBitmapFactory LJIJ;
    public final int LJIJI;
    public final int LJIJJ;
    public final boolean LJIJJLI;
    public final int LJIL;
    public final boolean LJJ;

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0wcR] */
    public C1791800wcR newDataFetchProducer() {
        final InterfaceC1888230z7y interfaceC1888230z7y = this.LJIIJ;
        return new AbstractC1888200z7v(interfaceC1888230z7y) { // from class: X.0wcR
            @Override // X.AbstractC1888200z7v
            public final String LIZJ() {
                return "DataFetchProducer";
            }

            {
                CallerThreadExecutor callerThreadExecutor = CallerThreadExecutor.getInstance();
            }

            /* JADX WARN: Removed duplicated region for block: B:9:0x0053  */
            @Override // X.AbstractC1888200z7v
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final com.facebook.imagepipeline.image.EncodedImage LIZIZ(com.facebook.imagepipeline.request.ImageRequest r7) {
                /*
                    r6 = this;
                    android.net.Uri r0 = r7.getSourceUri()
                    java.lang.String r5 = r0.toString()
                    r0 = 5
                    r4 = 0
                    java.lang.String r1 = r5.substring(r4, r0)
                    java.lang.String r0 = "data:"
                    boolean r0 = r1.equals(r0)
                    com.facebook.common.internal.Preconditions.checkArgument(r0)
                    r0 = 44
                    int r2 = r5.indexOf(r0)
                    int r1 = r2 + 1
                    int r0 = r5.length()
                    java.lang.String r3 = r5.substring(r1, r0)
                    java.lang.String r2 = r5.substring(r4, r2)
                    java.lang.String r1 = ";"
                    boolean r0 = r2.contains(r1)
                    if (r0 == 0) goto L53
                    java.lang.String[] r1 = r2.split(r1)
                    int r0 = r1.length
                    int r0 = r0 + (-1)
                    r1 = r1[r0]
                    java.lang.String r0 = "base64"
                    boolean r0 = r1.equals(r0)
                    if (r0 == 0) goto L53
                    byte[] r0 = android.util.Base64.decode(r3, r4)
                L48:
                    java.io.ByteArrayInputStream r1 = new java.io.ByteArrayInputStream
                    r1.<init>(r0)
                    int r0 = r0.length
                    com.facebook.imagepipeline.image.EncodedImage r0 = r6.LIZ(r0, r1)
                    return r0
                L53:
                    java.lang.String r0 = android.net.Uri.decode(r3)
                    byte[] r0 = r0.getBytes()
                    goto L48
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1791800wcR.LIZIZ(com.facebook.imagepipeline.request.ImageRequest):com.facebook.imagepipeline.image.EncodedImage");
            }
        };
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.0wcT] */
    public C1791820wcT newLocalAssetFetchProducer() {
        final Executor executorForLocalStorageRead = this.LJIIIZ.forLocalStorageRead();
        final InterfaceC1888230z7y interfaceC1888230z7y = this.LJIIJ;
        final AssetManager assetManager = this.LIZJ;
        return new AbstractC1888200z7v(executorForLocalStorageRead, interfaceC1888230z7y, assetManager) { // from class: X.0wcT
            public final AssetManager LIZJ;

            @Override // X.AbstractC1888200z7v
            public final String LIZJ() {
                return "LocalAssetFetchProducer";
            }

            @Override // X.AbstractC1888200z7v
            public final EncodedImage LIZIZ(ImageRequest imageRequest) throws IOException {
                int length;
                InputStream inputStreamOpen = this.LIZJ.open(imageRequest.getSourceUri().getPath().substring(1), 2);
                AssetFileDescriptor assetFileDescriptorOpenFd = null;
                try {
                    assetFileDescriptorOpenFd = this.LIZJ.openFd(imageRequest.getSourceUri().getPath().substring(1));
                    length = (int) assetFileDescriptorOpenFd.getLength();
                    try {
                        assetFileDescriptorOpenFd.close();
                    } catch (IOException unused) {
                    }
                } catch (IOException unused2) {
                    if (assetFileDescriptorOpenFd != null) {
                        try {
                            assetFileDescriptorOpenFd.close();
                        } catch (IOException unused3) {
                        }
                    }
                    length = -1;
                } catch (Throwable th) {
                    if (assetFileDescriptorOpenFd != null) {
                        try {
                            assetFileDescriptorOpenFd.close();
                        } catch (IOException unused4) {
                        }
                    }
                    throw th;
                }
                return LIZ(length, inputStreamOpen);
            }

            {
                this.LIZJ = assetManager;
            }
        };
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.0wKK] */
    public C1780570wKK newLocalContentUriFetchProducer() {
        final Executor executorForLocalStorageRead = this.LJIIIZ.forLocalStorageRead();
        final InterfaceC1888230z7y interfaceC1888230z7y = this.LJIIJ;
        final ContentResolver contentResolver = this.LIZ;
        return new AbstractC1888200z7v(executorForLocalStorageRead, interfaceC1888230z7y, contentResolver) { // from class: X.0wKK
            public static final String[] LIZLLL = {"_id", "_data"};
            public final ContentResolver LIZJ;

            public static int LIZLLL(Cursor cursor) {
                if (HeliosOptimize.shouldSkip(104503, cursor)) {
                    return cursor.getColumnIndex("_data");
                }
                Object[] objArr = {"_data"};
                if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
                    return cursor.getColumnIndex("_data");
                }
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
                extraInfo.setHashTokenValue(215434750);
                extraInfo.psm = 0;
                Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
                if (resultPreInvoke.isIntercept()) {
                    heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                    return ((Integer) resultPreInvoke.getReturnValue()).intValue();
                }
                int columnIndex = cursor.getColumnIndex("_data");
                heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
                return columnIndex;
            }

            @Override // X.AbstractC1888200z7v
            public final String LIZJ() {
                return "LocalContentUriFetchProducer";
            }

            public final EncodedImage LJ(Uri uri) {
                Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(this.LIZJ, uri, LIZLLL, null, null, null);
                if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query == null) {
                    return null;
                }
                try {
                    if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getCount() == 0) {
                        return null;
                    }
                    cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToFirst();
                    String string = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(LIZLLL(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query));
                    if (string == null) {
                        return null;
                    }
                    return LIZ((int) new File(string).length(), new FileInputStream(string));
                } catch (FileNotFoundException unused) {
                    return null;
                } finally {
                    cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:22:0x00a0  */
            @Override // X.AbstractC1888200z7v
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final com.facebook.imagepipeline.image.EncodedImage LIZIZ(com.facebook.imagepipeline.request.ImageRequest r15) throws java.io.IOException {
                /*
                    r14 = this;
                    android.net.Uri r3 = r15.getSourceUri()
                    boolean r0 = com.facebook.common.util.UriUtil.isLocalContactUri(r3)
                    r2 = -1
                    if (r0 == 0) goto Lb9
                    java.lang.String r1 = r3.toString()
                    java.lang.String r0 = "/photo"
                    boolean r0 = r1.endsWith(r0)
                    if (r0 == 0) goto L22
                    android.content.ContentResolver r0 = r14.LIZJ
                    java.io.InputStream r0 = r0.openInputStream(r3)
                L1d:
                    com.facebook.imagepipeline.image.EncodedImage r0 = r14.LIZ(r2, r0)
                    return r0
                L22:
                    java.lang.String r1 = r3.toString()
                    java.lang.String r0 = "/display_photo"
                    boolean r0 = r1.endsWith(r0)
                    java.lang.String r4 = "Contact photo does not exist: "
                    if (r0 == 0) goto L3d
                    android.content.ContentResolver r1 = r14.LIZJ     // Catch: java.io.IOException -> La5
                    java.lang.String r0 = "r"
                    android.content.res.AssetFileDescriptor r0 = r1.openAssetFileDescriptor(r3, r0)     // Catch: java.io.IOException -> La5
                    java.io.FileInputStream r0 = r0.createInputStream()     // Catch: java.io.IOException -> La5
                    goto L1d
                L3d:
                    android.content.ContentResolver r5 = r14.LIZJ
                    java.lang.Class<android.provider.ContactsContract$Contacts> r0 = android.provider.ContactsContract.Contacts.class
                    r6 = 104502(0x19836, float:1.46438E-40)
                    boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r6, r0)
                    if (r0 != 0) goto La0
                    r0 = 2
                    java.lang.Object[] r11 = new java.lang.Object[r0]
                    r1 = 0
                    r11[r1] = r5
                    r0 = 1
                    r11[r0] = r3
                    java.lang.Class<android.provider.ContactsContract$Contacts> r0 = android.provider.ContactsContract.Contacts.class
                    boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r6, r0, r11)
                    if (r0 != 0) goto La0
                    com.bytedance.helios.statichook.api.HeliosApiHook r6 = new com.bytedance.helios.statichook.api.HeliosApiHook
                    r6.<init>()
                    com.bytedance.helios.statichook.api.ExtraInfo r13 = new com.bytedance.helios.statichook.api.ExtraInfo
                    java.lang.String r0 = "(Landroid/content/ContentResolver;Landroid/net/Uri;)Ljava/io/InputStream;"
                    r13.<init>(r1, r0)
                    r0 = 42843130(0x28dbbfa, float:2.0825981E-37)
                    r13.setHashTokenValue(r0)
                    r13.psm = r1
                    r7 = 104502(0x19836, float:1.46438E-40)
                    java.lang.String r8 = "android/provider/ContactsContract$Contacts"
                    java.lang.String r9 = "openContactPhotoInputStream"
                    java.lang.Class<android.provider.ContactsContract$Contacts> r10 = android.provider.ContactsContract.Contacts.class
                    java.lang.String r12 = "java.io.InputStream"
                    com.bytedance.helios.statichook.api.Result r1 = r6.preInvoke(r7, r8, r9, r10, r11, r12, r13)
                    boolean r0 = r1.isIntercept()
                    if (r0 == 0) goto La0
                    java.lang.Object r0 = r1.getReturnValue()
                    java.io.InputStream r0 = (java.io.InputStream) r0
                L8a:
                    if (r0 != 0) goto L1d
                    java.io.IOException r1 = new java.io.IOException
                    java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
                    r0.append(r4)
                    r0.append(r3)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
                    r1.<init>(r0)
                    throw r1
                La0:
                    java.io.InputStream r0 = android.provider.ContactsContract.Contacts.openContactPhotoInputStream(r5, r3)
                    goto L8a
                La5:
                    java.io.IOException r1 = new java.io.IOException
                    java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
                    r0.append(r4)
                    r0.append(r3)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
                    r1.<init>(r0)
                    throw r1
                Lb9:
                    boolean r0 = com.facebook.common.util.UriUtil.isLocalCameraUri(r3)
                    if (r0 == 0) goto Ld6
                    java.lang.String r1 = "getCameraImage"
                    java.lang.String r0 = "business"
                    boolean r1 = com.bytedance.timon.scenecontext.SceneContextTracker.push(r14, r1, r0)
                    com.facebook.imagepipeline.image.EncodedImage r0 = r14.LJ(r3)     // Catch: java.lang.Throwable -> Ld1
                    com.bytedance.timon.scenecontext.SceneContextTracker.pop(r1)
                    if (r0 == 0) goto Ld6
                    return r0
                Ld1:
                    r0 = move-exception
                    com.bytedance.timon.scenecontext.SceneContextTracker.pop(r1)
                    throw r0
                Ld6:
                    boolean r0 = X.C1889150z9S.isEnableFileProviderOpt()
                    if (r0 == 0) goto Lf1
                    android.content.ContentResolver r0 = r14.LIZJ
                    java.io.InputStream r1 = r0.openInputStream(r3)
                    int r0 = r1.available()
                    if (r0 <= 0) goto Lec
                    int r2 = r1.available()
                Lec:
                    com.facebook.imagepipeline.image.EncodedImage r0 = r14.LIZ(r2, r1)
                    return r0
                Lf1:
                    android.content.ContentResolver r0 = r14.LIZJ
                    java.io.InputStream r0 = r0.openInputStream(r3)
                    com.facebook.imagepipeline.image.EncodedImage r0 = r14.LIZ(r2, r0)
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1780570wKK.LIZIZ(com.facebook.imagepipeline.request.ImageRequest):com.facebook.imagepipeline.image.EncodedImage");
            }

            {
                this.LIZJ = contentResolver;
            }
        };
    }

    public C1780590wKM newLocalContentUriThumbnailFetchProducer() {
        return new C1780590wKM(this.LJIIIZ.forLocalStorageRead(), this.LJIIJ, this.LIZ);
    }

    public C1888090z7k newLocalContentUriThumbnailProducer() {
        return new C1888090z7k(this.LJIIIZ.forBackgroundTasks(), this.LIZ);
    }

    public C1888660z8f newLocalExifThumbnailProducer() {
        return new C1888660z8f(this.LJIIIZ.forLocalStorageRead(), this.LJIIJ, this.LIZ);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0wKO] */
    public C1780610wKO newLocalFileFetchProducer() {
        final Executor executorForLocalStorageRead = this.LJIIIZ.forLocalStorageRead();
        final InterfaceC1888230z7y interfaceC1888230z7y = this.LJIIJ;
        return new AbstractC1888200z7v(executorForLocalStorageRead, interfaceC1888230z7y) { // from class: X.0wKO
            @Override // X.AbstractC1888200z7v
            public final String LIZJ() {
                return "LocalFileFetchProducer";
            }

            @Override // X.AbstractC1888200z7v
            public final EncodedImage LIZIZ(ImageRequest imageRequest) {
                return LIZ((int) imageRequest.getSourceFile().length(), new FileInputStream(imageRequest.getSourceFile().toString()));
            }
        };
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.0wcS] */
    public C1791810wcS newLocalResourceFetchProducer() {
        final Executor executorForLocalStorageRead = this.LJIIIZ.forLocalStorageRead();
        final InterfaceC1888230z7y interfaceC1888230z7y = this.LJIIJ;
        final Resources resources = this.LIZIZ;
        return new AbstractC1888200z7v(executorForLocalStorageRead, interfaceC1888230z7y, resources) { // from class: X.0wcS
            public final Resources LIZJ;

            @Override // X.AbstractC1888200z7v
            public final String LIZJ() {
                return "LocalResourceFetchProducer";
            }

            @Override // X.AbstractC1888200z7v
            public final EncodedImage LIZIZ(ImageRequest imageRequest) throws Resources.NotFoundException, IOException {
                int length;
                InputStream inputStreamOpenRawResource = this.LIZJ.openRawResource(Integer.parseInt(imageRequest.getSourceUri().getPath().substring(1)));
                AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = null;
                try {
                    assetFileDescriptorOpenRawResourceFd = this.LIZJ.openRawResourceFd(Integer.parseInt(imageRequest.getSourceUri().getPath().substring(1)));
                    length = (int) assetFileDescriptorOpenRawResourceFd.getLength();
                    try {
                        assetFileDescriptorOpenRawResourceFd.close();
                    } catch (IOException unused) {
                    }
                } catch (Resources.NotFoundException unused2) {
                    if (assetFileDescriptorOpenRawResourceFd != null) {
                        try {
                            assetFileDescriptorOpenRawResourceFd.close();
                        } catch (IOException unused3) {
                        }
                    }
                    length = -1;
                } catch (Throwable th) {
                    if (assetFileDescriptorOpenRawResourceFd != null) {
                        try {
                            assetFileDescriptorOpenRawResourceFd.close();
                        } catch (IOException unused4) {
                        }
                    }
                    throw th;
                }
                return LIZ(length, inputStreamOpenRawResource);
            }

            {
                this.LIZJ = resources;
            }
        };
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.0wKL] */
    public C1780580wKL newQualifiedResourceFetchProducer() {
        final Executor executorForLocalStorageRead = this.LJIIIZ.forLocalStorageRead();
        final InterfaceC1888230z7y interfaceC1888230z7y = this.LJIIJ;
        final ContentResolver contentResolver = this.LIZ;
        return new AbstractC1888200z7v(executorForLocalStorageRead, interfaceC1888230z7y, contentResolver) { // from class: X.0wKL
            public final ContentResolver LIZJ;

            @Override // X.AbstractC1888200z7v
            public final String LIZJ() {
                return "QualifiedResourceFetchProducer";
            }

            @Override // X.AbstractC1888200z7v
            public final EncodedImage LIZIZ(ImageRequest imageRequest) {
                return LIZ(-1, this.LIZJ.openInputStream(imageRequest.getSourceUri()));
            }

            {
                this.LIZJ = contentResolver;
            }
        };
    }

    public C1888520z8R newLocalVideoThumbnailProducer() {
        return new C1888520z8R(this.LJIIIZ.forDecode(), this.LJIIIZ.forLocalStorageWrite(), this.LIZ);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0z7R] */
    public static C1887900z7R newAddImageTransformMetaDataProducer(final InterfaceC1887230z6M<EncodedImage> interfaceC1887230z6M) {
        return new InterfaceC1887230z6M<EncodedImage>(interfaceC1887230z6M) { // from class: X.0z7R
            public final InterfaceC1887230z6M<EncodedImage> LIZ;

            {
                this.LIZ = interfaceC1887230z6M;
            }

            @Override // X.InterfaceC1887230z6M
            public void produceResults(Consumer<EncodedImage> consumer, ProducerContext producerContext) {
                this.LIZ.produceResults(new AbstractC1887910z7S<EncodedImage, EncodedImage>(consumer) { // from class: X.0z7Q
                    @Override // X.AbstractC1887410z6e
                    public final void onNewResultImpl(Object obj, int i) throws IOException {
                        EncodedImage encodedImage = (EncodedImage) obj;
                        if (encodedImage == null) {
                            getConsumer().onNewResult(null, i);
                            return;
                        }
                        if (!EncodedImage.isMetaDataAvailable(encodedImage)) {
                            encodedImage.parseMetaData();
                        }
                        getConsumer().onNewResult(encodedImage, i);
                    }
                }, producerContext);
            }
        };
    }

    public static <T> C1887290z6S<T> newSwallowResultProducer(final InterfaceC1887230z6M<T> interfaceC1887230z6M) {
        return (C1887290z6S<T>) new InterfaceC1887230z6M<Void>(interfaceC1887230z6M) { // from class: X.0z6S
            public final InterfaceC1887230z6M<T> LIZ;

            {
                this.LIZ = interfaceC1887230z6M;
            }

            @Override // X.InterfaceC1887230z6M
            public void produceResults(Consumer<Void> consumer, ProducerContext producerContext) {
                this.LIZ.produceResults(new AbstractC1887910z7S<T, Void>(consumer) { // from class: X.0z6R
                    @Override // X.AbstractC1887410z6e
                    public final void onNewResultImpl(T t2, int i) {
                        if (AbstractC1887410z6e.isLast(i)) {
                            getConsumer().onNewResult(null, i);
                        }
                    }
                }, producerContext);
            }
        };
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0z6g] */
    public C1887430z6g newBitmapMemoryCacheKeyMultiplexProducer(final InterfaceC1887230z6M<CloseableReference<CloseableImage>> interfaceC1887230z6M) {
        final CacheKeyFactory cacheKeyFactory = this.LJIIZILJ;
        return new AbstractC1888420z8H<Pair<CacheKey, String>, CloseableReference<CloseableImage>>(cacheKeyFactory, interfaceC1887230z6M) { // from class: X.0z6g
            public final CacheKeyFactory LIZIZ;

            @Override // X.AbstractC1888420z8H
            public CloseableReference<CloseableImage> cloneOrNull(CloseableReference<CloseableImage> closeableReference) {
                return CloseableReference.cloneOrNull(closeableReference);
            }

            @Override // X.AbstractC1888420z8H
            public CloseableReference<CloseableImage> cloneResultOrNull(CloseableReference<CloseableImage> closeableReference) {
                if (closeableReference != null && closeableReference.get() != null) {
                    return CloseableReference.of(closeableReference.get().cloneOrNull());
                }
                return null;
            }

            @Override // X.AbstractC1888420z8H
            public ImageFormat getImageFormat(CloseableReference<CloseableImage> closeableReference) {
                if (closeableReference != null && closeableReference.get() != null) {
                    return closeableReference.get().getImageFormat();
                }
                return null;
            }

            @Override // X.AbstractC1888420z8H
            public final Pair<CacheKey, String> LIZIZ(ProducerContext producerContext) {
                String strValueOf;
                CacheKey bitmapCacheKey = this.LIZIZ.getBitmapCacheKey(producerContext.getImageRequest(), producerContext.getCallerContext());
                if (!producerContext.getImageRequest().isMultiplexerEnabled()) {
                    strValueOf = producerContext.getId();
                } else {
                    strValueOf = String.valueOf(producerContext.getLowestPermittedRequestLevel().getValue());
                }
                return Pair.create(bitmapCacheKey, strValueOf);
            }

            {
                super(interfaceC1887230z6M);
                this.LIZIZ = cacheKeyFactory;
            }
        };
    }

    public C1887460z6j newEncodedCacheKeyMultiplexProducer(InterfaceC1887230z6M<EncodedImage> interfaceC1887230z6M) {
        return new C1887460z6j(this.LJIIZILJ, interfaceC1887230z6M);
    }

    public C1887460z6j newResizedImageCacheKeyMultiplexProducer(final InterfaceC1887230z6M<EncodedImage> interfaceC1887230z6M) {
        final CacheKeyFactory cacheKeyFactory = this.LJIIZILJ;
        return new C1887460z6j(cacheKeyFactory, interfaceC1887230z6M) { // from class: X.0z6k
            public final CacheKeyFactory LIZJ;

            @Override // X.C1887460z6j, X.AbstractC1888420z8H
            public final /* bridge */ /* synthetic */ Pair<CacheKey, String> LIZIZ(ProducerContext producerContext) {
                return LIZIZ(producerContext);
            }

            @Override // X.C1887460z6j
            /* renamed from: LIZJ */
            public final Pair<CacheKey, String> LIZIZ(ProducerContext producerContext) {
                String strValueOf;
                CacheKey resizedImageCacheKey = this.LIZJ.getResizedImageCacheKey(producerContext.getImageRequest(), producerContext.getCallerContext());
                if (!producerContext.getImageRequest().isMultiplexerEnabled()) {
                    strValueOf = producerContext.getId();
                } else {
                    strValueOf = String.valueOf(producerContext.getLowestPermittedRequestLevel().getValue());
                }
                return Pair.create(resizedImageCacheKey, strValueOf);
            }

            {
                super(cacheKeyFactory, interfaceC1887230z6M);
                this.LIZJ = cacheKeyFactory;
            }
        };
    }

    public C1887830z7K newThumbnailBranchProducer(InterfaceC1887850z7M<EncodedImage>[] interfaceC1887850z7MArr) {
        return new C1887830z7K(interfaceC1887850z7MArr);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0z6d] */
    public C1887400z6d newBitmapMemoryCacheGetProducer(final InterfaceC1887230z6M<CloseableReference<CloseableImage>> interfaceC1887230z6M) {
        final MemoryCache<CacheKey, CloseableImage> memoryCache = this.LJIILL;
        final CacheKeyFactory cacheKeyFactory = this.LJIIZILJ;
        return new C1887380z6b(memoryCache, cacheKeyFactory, interfaceC1887230z6M) { // from class: X.0z6d
            @Override // X.C1887380z6b
            public final String LIZ() {
                return "BitmapMemoryCacheGetProducer";
            }

            @Override // X.C1887380z6b
            public final Consumer<CloseableReference<CloseableImage>> LIZIZ(Consumer<CloseableReference<CloseableImage>> consumer, CacheKey cacheKey, boolean z) {
                return consumer;
            }
        };
    }

    public C1887380z6b newBitmapMemoryCacheProducer(InterfaceC1887230z6M<CloseableReference<CloseableImage>> interfaceC1887230z6M) {
        return new C1887380z6b(this.LJIILL, this.LJIIZILJ, interfaceC1887230z6M);
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.0z6m] */
    public C1887490z6m newBitmapPrepareProducer(final InterfaceC1887230z6M<CloseableReference<CloseableImage>> interfaceC1887230z6M) {
        final int i = this.LJIJI;
        final int i2 = this.LJIJJ;
        final boolean z = this.LJIJJLI;
        return new InterfaceC1887230z6M<CloseableReference<CloseableImage>>(interfaceC1887230z6M, i, i2, z) { // from class: X.0z6m
            public final InterfaceC1887230z6M<CloseableReference<CloseableImage>> LIZ;
            public final int LIZIZ;
            public final int LIZJ;
            public final boolean LIZLLL;

            @Override // X.InterfaceC1887230z6M
            public void produceResults(Consumer<CloseableReference<CloseableImage>> consumer, ProducerContext producerContext) {
                if (producerContext.isPrefetch() && !this.LIZLLL) {
                    this.LIZ.produceResults(consumer, producerContext);
                } else {
                    this.LIZ.produceResults(new AbstractC1887910z7S<CloseableReference<CloseableImage>, CloseableReference<CloseableImage>>(consumer, this.LIZIZ, this.LIZJ) { // from class: X.0z6l
                        public final int LIZJ;
                        public final int LIZLLL;

                        @Override // X.AbstractC1887410z6e
                        public final void onNewResultImpl(Object obj, int i3) {
                            CloseableImage closeableImage;
                            Bitmap underlyingBitmap;
                            int rowBytes;
                            CloseableReference<CloseableImage> closeableReference = (CloseableReference) obj;
                            if (closeableReference != null && closeableReference.isValid() && (closeableImage = closeableReference.get()) != null && !closeableImage.isClosed() && (closeableImage instanceof CloseableStaticBitmap) && (underlyingBitmap = ((CloseableBitmap) closeableImage).getUnderlyingBitmap()) != null && (rowBytes = underlyingBitmap.getRowBytes() * underlyingBitmap.getHeight()) >= this.LIZJ && rowBytes <= this.LIZLLL) {
                                underlyingBitmap.prepareToDraw();
                            }
                            getConsumer().onNewResult(closeableReference, i3);
                        }

                        {
                            this.LIZJ = i;
                            this.LIZLLL = i;
                        }
                    }, producerContext);
                }
            }

            {
                boolean z2;
                if (i <= i2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                Preconditions.checkArgument(z2);
                Preconditions.checkNotNull(interfaceC1887230z6M);
                this.LIZ = interfaceC1887230z6M;
                this.LIZIZ = i;
                this.LIZJ = i2;
                this.LIZLLL = z;
            }
        };
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0z6h] */
    public C1887440z6h newEncodedMemoryCacheProducer(final InterfaceC1887230z6M<EncodedImage> interfaceC1887230z6M) {
        final MemoryCache<CacheKey, PooledByteBuffer> memoryCache = this.LJIILJJIL;
        final CacheKeyFactory cacheKeyFactory = this.LJIIZILJ;
        return new InterfaceC1887230z6M<EncodedImage>(memoryCache, cacheKeyFactory, interfaceC1887230z6M) { // from class: X.0z6h
            public final MemoryCache<CacheKey, PooledByteBuffer> LIZ;
            public final CacheKeyFactory LIZIZ;
            public final InterfaceC1887230z6M<EncodedImage> LIZJ;

            @Override // X.InterfaceC1887230z6M
            public void produceResults(final Consumer<EncodedImage> consumer, ProducerContext producerContext) {
                int iIntValue;
                int iIntValue2;
                Map<String, String> mapOf;
                boolean zIsTracing;
                C1141340fhJ sizeDeterminer;
                Pair<Integer, Integer> size;
                try {
                    if (C2399681Iq3.isTracing()) {
                        C2399681Iq3.beginSection("EncodedMemoryCacheProducer#produceResults");
                    }
                    String id = producerContext.getId();
                    ProducerListener listener = producerContext.getListener();
                    listener.onProducerStart(id, "EncodedMemoryCacheProducer");
                    ImageRequest imageRequest = producerContext.getImageRequest();
                    final CacheKey encodedCacheKey = this.LIZIZ.getEncodedCacheKey(imageRequest, producerContext.getCallerContext());
                    if (imageRequest != null && (sizeDeterminer = imageRequest.getSizeDeterminer()) != null && sizeDeterminer.getSize() != null && (size = sizeDeterminer.getSize()) != null) {
                        iIntValue2 = ((Integer) size.first).intValue();
                        iIntValue = ((Integer) size.second).intValue();
                    } else {
                        iIntValue = 0;
                        iIntValue2 = 0;
                    }
                    CloseableReference<PooledByteBuffer> closeableReference = this.LIZ.get(encodedCacheKey);
                    Map<String, String> mapOf2 = null;
                    try {
                        if (closeableReference != null) {
                            EncodedImage encodedImage = new EncodedImage(closeableReference);
                            if (imageRequest != null && imageRequest.getSourceUri() != null) {
                                encodedImage.setUri(imageRequest.getSourceUri().toString());
                            }
                            encodedImage.setViewWidth(iIntValue2);
                            encodedImage.setViewHeight(iIntValue);
                            try {
                                if (listener.requiresExtraMap(id)) {
                                    mapOf2 = ImmutableMap.of("cached_value_found", "true");
                                }
                                listener.onProducerFinishWithSuccess(id, "EncodedMemoryCacheProducer", mapOf2);
                                listener.onUltimateProducerReached(id, "EncodedMemoryCacheProducer", true);
                                consumer.onProgressUpdate(1.0f);
                                consumer.onNewResult(encodedImage, 1);
                                if (zIsTracing) {
                                    return;
                                } else {
                                    return;
                                }
                            } finally {
                                EncodedImage.closeSafely(encodedImage);
                            }
                        }
                        if (producerContext.getLowestPermittedRequestLevel().getValue() >= ImageRequest.RequestLevel.ENCODED_MEMORY_CACHE.getValue()) {
                            if (listener.requiresExtraMap(id)) {
                                mapOf = ImmutableMap.of("cached_value_found", "false");
                            } else {
                                mapOf = null;
                            }
                            listener.onProducerFinishWithSuccess(id, "EncodedMemoryCacheProducer", mapOf);
                            listener.onUltimateProducerReached(id, "EncodedMemoryCacheProducer", false);
                            consumer.onNewResult(null, 1);
                            if (C2399681Iq3.isTracing()) {
                                C2399681Iq3.endSection();
                                return;
                            }
                            return;
                        }
                        final boolean zIsMemoryCacheEnabled = producerContext.getImageRequest().isMemoryCacheEnabled();
                        final MemoryCache<CacheKey, PooledByteBuffer> memoryCache2 = this.LIZ;
                        AbstractC1887910z7S<EncodedImage, EncodedImage> abstractC1887910z7S = new AbstractC1887910z7S<EncodedImage, EncodedImage>(consumer, memoryCache2, encodedCacheKey, zIsMemoryCacheEnabled) { // from class: X.0z6i
                            public final MemoryCache<CacheKey, PooledByteBuffer> LIZJ;
                            public final CacheKey LIZLLL;
                            public final boolean LJ;

                            @Override // X.AbstractC1887410z6e
                            public void onNewResultImpl(EncodedImage encodedImage2, int i) {
                                CloseableReference<PooledByteBuffer> closeableReferenceCache;
                                boolean zIsTracing2;
                                try {
                                    if (C2399681Iq3.isTracing()) {
                                        C2399681Iq3.beginSection("EncodedMemoryCacheProducer#onNewResultImpl");
                                    }
                                    if (!AbstractC1887410z6e.isNotLast(i) && encodedImage2 != null && !AbstractC1887410z6e.statusHasAnyFlag(i, 10) && encodedImage2.getImageFormat() != ImageFormat.UNKNOWN) {
                                        CloseableReference<PooledByteBuffer> byteBufferRef = encodedImage2.getByteBufferRef();
                                        if (byteBufferRef != null) {
                                            try {
                                                if (this.LJ) {
                                                    closeableReferenceCache = this.LIZJ.cache(this.LIZLLL, byteBufferRef);
                                                } else {
                                                    closeableReferenceCache = null;
                                                }
                                                if (closeableReferenceCache != null) {
                                                    try {
                                                        EncodedImage encodedImage3 = new EncodedImage(closeableReferenceCache);
                                                        encodedImage3.copyMetaDataFrom(encodedImage2);
                                                        try {
                                                            getConsumer().onProgressUpdate(1.0f);
                                                            getConsumer().onNewResult(encodedImage3, i);
                                                            if (C2399681Iq3.isTracing()) {
                                                                C2399681Iq3.endSection();
                                                                return;
                                                            }
                                                            return;
                                                        } finally {
                                                            EncodedImage.closeSafely(encodedImage3);
                                                        }
                                                    } finally {
                                                        CloseableReference.closeSafely(closeableReferenceCache);
                                                    }
                                                }
                                            } finally {
                                                CloseableReference.closeSafely(byteBufferRef);
                                            }
                                        }
                                        getConsumer().onNewResult(encodedImage2, i);
                                        if (zIsTracing2) {
                                            return;
                                        } else {
                                            return;
                                        }
                                    }
                                    getConsumer().onNewResult(encodedImage2, i);
                                    if (C2399681Iq3.isTracing()) {
                                        C2399681Iq3.endSection();
                                    }
                                } finally {
                                    if (C2399681Iq3.isTracing()) {
                                        C2399681Iq3.endSection();
                                    }
                                }
                            }

                            {
                                this.LIZJ = memoryCache2;
                                this.LIZLLL = encodedCacheKey;
                                this.LJ = zIsMemoryCacheEnabled;
                            }
                        };
                        if (listener.requiresExtraMap(id)) {
                            mapOf2 = ImmutableMap.of("cached_value_found", "false");
                        }
                        listener.onProducerFinishWithSuccess(id, "EncodedMemoryCacheProducer", mapOf2);
                        this.LIZJ.produceResults(abstractC1887910z7S, producerContext);
                        if (C2399681Iq3.isTracing()) {
                            C2399681Iq3.endSection();
                        }
                    } finally {
                        CloseableReference.closeSafely(closeableReference);
                    }
                } finally {
                    if (C2399681Iq3.isTracing()) {
                        C2399681Iq3.endSection();
                    }
                }
            }

            {
                this.LIZ = memoryCache;
                this.LIZIZ = cacheKeyFactory;
                this.LIZJ = interfaceC1887230z6M;
            }
        };
    }

    public C1888590z8Y newNetworkFetchProducer(NetworkFetcher networkFetcher) {
        return new C1888590z8Y(this.LJIIJ, this.LIZLLL, networkFetcher);
    }

    public C1887570z6u newPartialDiskCacheProducer(InterfaceC1887230z6M<EncodedImage> interfaceC1887230z6M) {
        return new C1887570z6u(this.LJIIJJI, this.LJIIZILJ, this.LJIIJ, this.LIZLLL, interfaceC1887230z6M);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0z6U] */
    public C1887310z6U newPostprocessorBitmapMemoryCacheProducer(final InterfaceC1887230z6M<CloseableReference<CloseableImage>> interfaceC1887230z6M) {
        final MemoryCache<CacheKey, CloseableImage> memoryCache = this.LJIILL;
        final CacheKeyFactory cacheKeyFactory = this.LJIIZILJ;
        return new InterfaceC1887230z6M<CloseableReference<CloseableImage>>(memoryCache, cacheKeyFactory, interfaceC1887230z6M) { // from class: X.0z6U
            public final MemoryCache<CacheKey, CloseableImage> LIZ;
            public final InstrumentedMemoryCache LIZIZ;
            public final InstrumentedMemoryCache LIZJ;
            public final CacheKeyFactory LIZLLL;
            public final InterfaceC1887230z6M<CloseableReference<CloseableImage>> LJ;
            public boolean LJFF;

            @Override // X.InterfaceC1887230z6M
            public void produceResults(Consumer<CloseableReference<CloseableImage>> consumer, ProducerContext producerContext) {
                boolean z;
                CloseableReference<CloseableImage> closeableReference;
                InstrumentedMemoryCache instrumentedMemoryCache;
                InstrumentedMemoryCache instrumentedMemoryCache2;
                ProducerListener listener = producerContext.getListener();
                String id = producerContext.getId();
                ImageRequest imageRequest = producerContext.getImageRequest();
                Object callerContext = producerContext.getCallerContext();
                boolean z2 = true;
                if (producerContext.getImageRequest() != null && producerContext.getImageRequest().isOptPrefetch()) {
                    z = true;
                } else {
                    z = false;
                }
                this.LJFF = z;
                Postprocessor postprocessor = imageRequest.getPostprocessor();
                if (postprocessor != null && postprocessor.getPostprocessorCacheKey() != null) {
                    listener.onProducerStart(id, "PostprocessedBitmapMemoryCacheProducer");
                    CacheKey postprocessedBitmapCacheKey = this.LIZLLL.getPostprocessedBitmapCacheKey(imageRequest, callerContext);
                    Map<String, String> mapOf = null;
                    if ((!ImagePipelineFactory.getInstance().isEnableBigImgCache() || (instrumentedMemoryCache2 = this.LIZIZ) == null || (closeableReference = instrumentedMemoryCache2.get(postprocessedBitmapCacheKey)) == null) && (closeableReference = this.LIZ.get(postprocessedBitmapCacheKey)) == null && ImagePipelineFactory.getInstance().isSplitPrefetchCache() && (instrumentedMemoryCache = this.LIZJ) != null) {
                        closeableReference = instrumentedMemoryCache.get(postprocessedBitmapCacheKey);
                    }
                    if (closeableReference != null) {
                        if (listener.requiresExtraMap(id)) {
                            mapOf = ImmutableMap.of("cached_value_found", "true");
                        }
                        listener.onProducerFinishWithSuccess(id, "PostprocessedBitmapMemoryCacheProducer", mapOf);
                        listener.onUltimateProducerReached(id, "PostprocessedBitmapMemoryCacheProducer", true);
                        consumer.onProgressUpdate(1.0f);
                        consumer.onNewResult(closeableReference, 1);
                        closeableReference.close();
                        return;
                    }
                    boolean z3 = postprocessor instanceof InterfaceC1887360z6Z;
                    if (!producerContext.getImageRequest().isMemoryCacheEnabled() || ("SRPostProcessor".equalsIgnoreCase(postprocessor.getName()) && !C1889150z9S.isSaveAfterPostBitmap())) {
                        z2 = false;
                    }
                    AbstractC1887910z7S<CloseableReference<CloseableImage>, CloseableReference<CloseableImage>> abstractC1887910z7S = new AbstractC1887910z7S<CloseableReference<CloseableImage>, CloseableReference<CloseableImage>>(consumer, postprocessedBitmapCacheKey, z3, this.LIZ, z2, this.LJFF) { // from class: X.0z6T
                        public final CacheKey LIZJ;
                        public final boolean LIZLLL;
                        public final MemoryCache<CacheKey, CloseableImage> LJ;
                        public final InstrumentedMemoryCache LJFF;
                        public final InstrumentedMemoryCache LJI;
                        public final boolean LJII;
                        public final boolean LJIIIIZZ;

                        @Override // X.AbstractC1887410z6e
                        public final void onNewResultImpl(Object obj, int i) {
                            InstrumentedMemoryCache instrumentedMemoryCache3;
                            CloseableReference<CloseableImage> closeableReference2 = (CloseableReference) obj;
                            CloseableReference<CloseableImage> closeableReferenceCache = null;
                            if (closeableReference2 == null) {
                                if (AbstractC1887410z6e.isLast(i)) {
                                    getConsumer().onNewResult(null, i);
                                    return;
                                }
                                return;
                            }
                            if (AbstractC1887410z6e.isNotLast(i) && !this.LIZLLL) {
                                return;
                            }
                            if (this.LJII) {
                                if (this.LJIIIIZZ && ImagePipelineFactory.getInstance().isSplitPrefetchCache() && (instrumentedMemoryCache3 = this.LJI) != null) {
                                    closeableReferenceCache = instrumentedMemoryCache3.cache(this.LIZJ, closeableReference2);
                                } else if (ImagePipelineFactory.getInstance().isEnableBigImgCache() && closeableReference2.get() != null && closeableReference2.get().getSizeInBytes() > ImagePipelineFactory.getInstance().getBigImgSizeLimit()) {
                                    closeableReferenceCache = this.LJFF.cache(this.LIZJ, closeableReference2);
                                } else {
                                    closeableReferenceCache = this.LJ.cache(this.LIZJ, closeableReference2);
                                }
                            }
                            try {
                                getConsumer().onProgressUpdate(1.0f);
                                Consumer<CloseableReference<CloseableImage>> consumer2 = getConsumer();
                                if (closeableReferenceCache != null) {
                                    closeableReference2 = closeableReferenceCache;
                                }
                                consumer2.onNewResult(closeableReference2, i);
                            } finally {
                                CloseableReference.closeSafely(closeableReferenceCache);
                            }
                        }

                        {
                            InstrumentedMemoryCache<CacheKey, CloseableImage> bigImgBitmapMemoryCache;
                            this.LIZJ = postprocessedBitmapCacheKey;
                            this.LIZLLL = z3;
                            this.LJ = memoryCache;
                            if (ImagePipelineFactory.getInstance().isEnableBigImgCache()) {
                                bigImgBitmapMemoryCache = ImagePipelineFactory.getInstance().getBigImgBitmapMemoryCache();
                            } else {
                                bigImgBitmapMemoryCache = null;
                            }
                            this.LJFF = bigImgBitmapMemoryCache;
                            this.LJI = ImagePipelineFactory.getInstance().isSplitPrefetchCache() ? ImagePipelineFactory.getInstance().getPrefetchImgBitmapMemoryCache() : null;
                            this.LJII = z2;
                            this.LJIIIIZZ = z;
                        }
                    };
                    if (listener.requiresExtraMap(id)) {
                        mapOf = ImmutableMap.of("cached_value_found", "false");
                    }
                    listener.onProducerFinishWithSuccess(id, "PostprocessedBitmapMemoryCacheProducer", mapOf);
                    this.LJ.produceResults(abstractC1887910z7S, producerContext);
                    return;
                }
                this.LJ.produceResults(consumer, producerContext);
            }

            {
                InstrumentedMemoryCache<CacheKey, CloseableImage> bigImgBitmapMemoryCache;
                this.LIZ = memoryCache;
                if (ImagePipelineFactory.getInstance().isEnableBigImgCache()) {
                    bigImgBitmapMemoryCache = ImagePipelineFactory.getInstance().getBigImgBitmapMemoryCache();
                } else {
                    bigImgBitmapMemoryCache = null;
                }
                this.LIZIZ = bigImgBitmapMemoryCache;
                this.LIZJ = ImagePipelineFactory.getInstance().isSplitPrefetchCache() ? ImagePipelineFactory.getInstance().getPrefetchImgBitmapMemoryCache() : null;
                this.LIZLLL = cacheKeyFactory;
                this.LJ = interfaceC1887230z6M;
            }
        };
    }

    public C1887320z6V newPostprocessorProducer(InterfaceC1887230z6M<CloseableReference<CloseableImage>> interfaceC1887230z6M) {
        return new C1887320z6V(interfaceC1887230z6M, this.LJIJ, this.LJIIIZ.forBackgroundTasks());
    }

    public <T> C1888060z7h<T> newThrottlingProducer(InterfaceC1887230z6M<T> interfaceC1887230z6M) {
        return new C1888060z7h<>(5, this.LJIIIZ.forLightweightBackgroundTasks(), interfaceC1887230z6M);
    }

    public C1887780z7F newDecodeProducer(InterfaceC1887230z6M<EncodedImage> interfaceC1887230z6M) {
        return new C1887780z7F(this.LIZLLL, this.LJIIIZ.forDecode(), this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, interfaceC1887230z6M, this.LJIL, this.LJJ);
    }

    public C1887540z6r newDiskCacheReadProducer(InterfaceC1887230z6M<EncodedImage> interfaceC1887230z6M) {
        return new C1887540z6r(this.LJIIJJI, this.LJIIL, this.LJIILIIL, this.LJIIZILJ, interfaceC1887230z6M, this.LJIIJ);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0z6p] */
    public C1887520z6p newDiskCacheWriteProducer(final InterfaceC1887230z6M<EncodedImage> interfaceC1887230z6M) {
        final BufferedDiskCache bufferedDiskCache = this.LJIIJJI;
        final BufferedDiskCache bufferedDiskCache2 = this.LJIIL;
        final HashMap<String, BufferedDiskCache> map = this.LJIILIIL;
        final CacheKeyFactory cacheKeyFactory = this.LJIIZILJ;
        final InterfaceC1888230z7y interfaceC1888230z7y = this.LJIIJ;
        return new InterfaceC1887230z6M<EncodedImage>(bufferedDiskCache, bufferedDiskCache2, map, cacheKeyFactory, interfaceC1887230z6M, interfaceC1888230z7y) { // from class: X.0z6p
            public final BufferedDiskCache LIZ;
            public final BufferedDiskCache LIZIZ;
            public final HashMap<String, BufferedDiskCache> LIZJ;
            public final CacheKeyFactory LIZLLL;
            public final InterfaceC1887230z6M<EncodedImage> LJ;
            public final InterfaceC1888230z7y LJFF;

            @Override // X.InterfaceC1887230z6M
            public void produceResults(Consumer<EncodedImage> consumer, ProducerContext producerContext) {
                if (producerContext.getLowestPermittedRequestLevel().getValue() >= ImageRequest.RequestLevel.DISK_CACHE.getValue()) {
                    consumer.onNewResult(null, 1);
                } else {
                    this.LJ.produceResults(new AbstractC1887910z7S<EncodedImage, EncodedImage>(consumer, producerContext, this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, producerContext.getImageRequest().isDiskCacheEnabled(), this.LJFF) { // from class: X.0z6o
                        public final ProducerContext LIZJ;
                        public final BufferedDiskCache LIZLLL;
                        public final BufferedDiskCache LJ;
                        public final HashMap<String, BufferedDiskCache> LJFF;
                        public final CacheKeyFactory LJI;
                        public final boolean LJII;
                        public String LJIIIIZZ;
                        public final InterfaceC1888230z7y LJIIIZ;

                        public String getImageType() {
                            return this.LJIIIIZZ;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:29:0x0082 A[Catch: all -> 0x0159, TRY_LEAVE, TryCatch #3 {all -> 0x0159, blocks: (B:27:0x0070, B:29:0x0082, B:32:0x008d, B:35:0x0097, B:37:0x00c6, B:38:0x00ca, B:41:0x00d8, B:43:0x00f2, B:44:0x00f7, B:46:0x0126, B:47:0x012a, B:48:0x0135, B:50:0x013d, B:52:0x014b, B:53:0x014f), top: B:64:0x0070 }] */
                        /* JADX WARN: Removed duplicated region for block: B:32:0x008d A[Catch: all -> 0x0159, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x0159, blocks: (B:27:0x0070, B:29:0x0082, B:32:0x008d, B:35:0x0097, B:37:0x00c6, B:38:0x00ca, B:41:0x00d8, B:43:0x00f2, B:44:0x00f7, B:46:0x0126, B:47:0x012a, B:48:0x0135, B:50:0x013d, B:52:0x014b, B:53:0x014f), top: B:64:0x0070 }] */
                        @Override // X.AbstractC1887410z6e
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public void onNewResultImpl(com.facebook.imagepipeline.image.EncodedImage r12, int r13) throws java.lang.Throwable {
                            /*
                                Method dump skipped, instructions count: 358
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C1887510z6o.onNewResultImpl(com.facebook.imagepipeline.image.EncodedImage, int):void");
                        }

                        {
                            this.LIZJ = producerContext;
                            this.LIZLLL = bufferedDiskCache;
                            this.LJ = bufferedDiskCache;
                            this.LJFF = map;
                            this.LJI = cacheKeyFactory;
                            this.LJII = z;
                            this.LJIIIZ = interfaceC1888230z7y;
                        }
                    }, producerContext);
                }
            }

            {
                this.LIZ = bufferedDiskCache;
                this.LIZIZ = bufferedDiskCache2;
                this.LIZJ = map;
                this.LIZLLL = cacheKeyFactory;
                this.LJ = interfaceC1887230z6M;
                this.LJFF = interfaceC1888230z7y;
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0z6t] */
    public C1887560z6t newResizedImageDiskCacheReadProducer(final InterfaceC1887230z6M<EncodedImage> interfaceC1887230z6M) {
        final BufferedDiskCache bufferedDiskCache = this.LJIIJJI;
        final BufferedDiskCache bufferedDiskCache2 = this.LJIIL;
        final HashMap<String, BufferedDiskCache> map = this.LJIILIIL;
        final CacheKeyFactory cacheKeyFactory = this.LJIIZILJ;
        final InterfaceC1888230z7y interfaceC1888230z7y = this.LJIIJ;
        return new C1887540z6r(bufferedDiskCache, bufferedDiskCache2, map, cacheKeyFactory, interfaceC1887230z6M, interfaceC1888230z7y) { // from class: X.0z6t
            @Override // X.C1887540z6r
            public final boolean LIZJ(ProducerContext producerContext) {
                return producerContext.getImageRequest().isResizedImageDiskCacheActuallyEnabled();
            }

            @Override // X.C1887540z6r
            public final CacheKey LIZIZ(CacheKeyFactory cacheKeyFactory2, ProducerContext producerContext) {
                return cacheKeyFactory2.getResizedImageCacheKey(producerContext.getImageRequest(), producerContext.getCallerContext());
            }
        };
    }

    public static C1887810z7I newBranchOnSeparateImagesProducer(InterfaceC1887230z6M<EncodedImage> interfaceC1887230z6M, InterfaceC1887230z6M<EncodedImage> interfaceC1887230z6M2) {
        return new C1887810z7I(interfaceC1887230z6M, interfaceC1887230z6M2);
    }

    public <T> C1888150z7q<T> newBackgroundThreadHandoffProducer(InterfaceC1887230z6M<T> interfaceC1887230z6M, ThreadHandoffProducerQueue threadHandoffProducerQueue) {
        return new C1888150z7q<>(interfaceC1887230z6M, threadHandoffProducerQueue);
    }

    public C1888270z82 newResizeAndRotateProducer(InterfaceC1887230z6M<EncodedImage> interfaceC1887230z6M, boolean z, InterfaceC1888400z8F interfaceC1888400z8F) {
        return new C1888270z82(this.LJIIIZ.forBackgroundTasks(), this.LJIIJ, interfaceC1887230z6M, z, interfaceC1888400z8F);
    }

    public C1888260z81 newResizedImageDiskCacheWriteProducer(InterfaceC1887230z6M<EncodedImage> interfaceC1887230z6M, boolean z, InterfaceC1888400z8F interfaceC1888400z8F) {
        return new C1888260z81(this.LJIIIZ.forBackgroundTasks(), this.LJIIJ, interfaceC1887230z6M, z, interfaceC1888400z8F, this.LJIIJJI, this.LJIIL, this.LJIILIIL, this.LJIIZILJ);
    }

    public C1888020z7d(Context context, InterfaceC1889000z9D interfaceC1889000z9D, InterfaceC1886110z4Y interfaceC1886110z4Y, InterfaceC1887790z7G interfaceC1887790z7G, boolean z, boolean z2, boolean z3, ExecutorSupplier executorSupplier, InterfaceC1888230z7y interfaceC1888230z7y, MemoryCache<CacheKey, CloseableImage> memoryCache, MemoryCache<CacheKey, Bitmap> memoryCache2, MemoryCache<CacheKey, PooledByteBuffer> memoryCache3, BufferedDiskCache bufferedDiskCache, BufferedDiskCache bufferedDiskCache2, HashMap<String, BufferedDiskCache> map, CacheKeyFactory cacheKeyFactory, PlatformBitmapFactory platformBitmapFactory, int i, int i2, boolean z4, int i3, boolean z5) {
        this.LIZ = context.getApplicationContext().getContentResolver();
        this.LIZIZ = context.getApplicationContext().getResources();
        this.LIZJ = context.getApplicationContext().getAssets();
        this.LIZLLL = interfaceC1889000z9D;
        this.LJ = interfaceC1886110z4Y;
        this.LJFF = interfaceC1887790z7G;
        this.LJI = z;
        this.LJII = z2;
        this.LJIIIIZZ = z3;
        this.LJIIIZ = executorSupplier;
        this.LJIIJ = interfaceC1888230z7y;
        this.LJIILL = memoryCache;
        this.LJIILLIIL = memoryCache2;
        this.LJIILJJIL = memoryCache3;
        this.LJIIJJI = bufferedDiskCache;
        this.LJIIL = bufferedDiskCache2;
        this.LJIILIIL = map;
        this.LJIIZILJ = cacheKeyFactory;
        this.LJIJ = platformBitmapFactory;
        this.LJIJI = i;
        this.LJIJJ = i2;
        this.LJIJJLI = z4;
        this.LJIL = i3;
        this.LJJ = z5;
    }
}
