package X;

import com.facebook.drawee.backends.pipeline.info.ImageOriginListener;
import com.facebook.imagepipeline.listener.BaseRequestListener;

/* renamed from: X.0z3w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1885730z3w extends BaseRequestListener {
    public String LIZ;
    public final ImageOriginListener LIZIZ;

    public C1885730z3w(String str, ImageOriginListener imageOriginListener) {
        this.LIZIZ = imageOriginListener;
        this.LIZ = str;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00af  */
    @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.producers.ProducerListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onUltimateProducerReached(java.lang.String r5, java.lang.String r6, boolean r7) {
        /*
            r4 = this;
            com.facebook.drawee.backends.pipeline.info.ImageOriginListener r3 = r4.LIZIZ
            if (r3 == 0) goto L14
            java.lang.String r2 = r4.LIZ
            r6.getClass()
            int r0 = r6.hashCode()
            r1 = 1
            switch(r0) {
                case -1917159454: goto L15;
                case -1914072202: goto L1e;
                case -1683996557: goto L27;
                case -1579985851: goto L30;
                case -1307634203: goto L39;
                case -1224383234: goto L43;
                case 473552259: goto L4d;
                case 656304759: goto L56;
                case 752843298: goto L5f;
                case 957714404: goto L68;
                case 1019542023: goto L71;
                case 1023071510: goto L7a;
                case 1721672898: goto L85;
                case 1793127518: goto L8e;
                case 2109593398: goto L98;
                case 2113652014: goto La5;
                default: goto L11;
            }
        L11:
            r3.onImageLoaded(r2, r1, r7)
        L14:
            return
        L15:
            java.lang.String r0 = "QualifiedResourceFetchProducer"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto Laf
            goto L11
        L1e:
            java.lang.String r0 = "BitmapMemoryCacheGetProducer"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto L83
            goto L11
        L27:
            java.lang.String r0 = "LocalResourceFetchProducer"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto Laf
            goto L11
        L30:
            java.lang.String r0 = "LocalFileFetchProducer"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto Laf
            goto L11
        L39:
            java.lang.String r0 = "EncodedMemoryCacheProducer"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L11
            r1 = 4
            goto L11
        L43:
            java.lang.String r0 = "NetworkFetchProducer"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L11
            r1 = 2
            goto L11
        L4d:
            java.lang.String r0 = "VideoThumbnailProducer"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto Laf
            goto L11
        L56:
            java.lang.String r0 = "DiskCacheProducer"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto La2
            goto L11
        L5f:
            java.lang.String r0 = "LocalThumbnailBitmapProducer"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto Laf
            goto L11
        L68:
            java.lang.String r0 = "BitmapMemoryCacheProducer"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto L83
            goto L11
        L71:
            java.lang.String r0 = "LocalAssetFetchProducer"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto Laf
            goto L11
        L7a:
            java.lang.String r0 = "PostprocessedBitmapMemoryCacheProducer"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto L83
            goto L11
        L83:
            r1 = 5
            goto L11
        L85:
            java.lang.String r0 = "DataFetchProducer"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto Laf
            goto L11
        L8e:
            java.lang.String r0 = "LocalContentUriThumbnailFetchProducer"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto Laf
            goto L11
        L98:
            java.lang.String r0 = "PartialDiskCacheProducer"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto La2
            goto L11
        La2:
            r1 = 3
            goto L11
        La5:
            java.lang.String r0 = "LocalContentUriFetchProducer"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto Laf
            goto L11
        Laf:
            r1 = 6
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1885730z3w.onUltimateProducerReached(java.lang.String, java.lang.String, boolean):void");
    }
}
